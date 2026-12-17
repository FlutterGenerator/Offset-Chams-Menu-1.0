#ifndef TESTER_HOOKS_H
#define TESTER_HOOKS_H

// Offset Hooking / Void Hooking / Field Offset Hooking
// Included from Main.cpp after Utils.h and Macros.h (needs activeLib).

#include <atomic>
#include <string>
#include <cstdio>
#include <cstring>
#include <cstdint>

namespace tester {

enum Type { BOOL_T, INT_T, FLOAT_T };

// One slot per collapse in the menu
struct Slot {
    std::string offsetText, updateText; // typed by the user (UI thread only)
    int value = 0;                      // Int/Float value or selected bool
    // read by the game thread
    std::atomic<bool> on{false};
    std::atomic<int> live{0};
    std::atomic<uintptr_t> target{0};   // method address, or field offset
    std::atomic<uintptr_t> update{0};   // Update() address
};

enum SlotId {
    RET_BOOL, RET_INT, RET_FLOAT,       // Offset Hooking
    VOID_BOOL, VOID_INT, VOID_FLOAT,    // Void Hooking
    FIELD_BOOL, FIELD_INT, FIELD_FLOAT, // Field Offset Hooking
    SLOT_COUNT
};

static Slot slots[SLOT_COUNT];

// Inline hooks cannot be removed, so every new address takes a new proxy.
// Turning a switch OFF makes the proxy just call the original function.
#define POOL 8

enum Kind { K_NONE, K_RET_BOOL, K_RET_INT, K_RET_FLOAT, K_VOID_BOOL, K_UPDATE };

struct Used { uintptr_t addr; Kind kind; int index; };
static Used used[POOL * 5];
static int usedCount = 0;
static int nextIndex[6] = {0};

static void *orig[6][POOL];
static std::atomic<uintptr_t> hooked[6][POOL]; // address served by each proxy

// 8 pointer-sized args so the original gets its arguments unchanged
#define ARGS void *a, void *b, void *c, void *d, void *e, void *f, void *g, void *h
#define PASS a, b, c, d, e, f, g, h

// ---- Offset Hooking: replace the return value ----
template<typename R, int SLOT, int KIND, int N>
R retProxy(ARGS) {
    Slot &s = slots[SLOT];
    R result = ((R (*)(ARGS)) orig[KIND][N])(PASS);
    if (s.on && s.target == hooked[KIND][N]) {
        int v = s.live;
        return (R) v;
    }
    return result;
}

// ---- Void Hooking (Bool): void Method(this, bool value) ----
template<int N>
void voidBoolProxy(void *self, bool arg, void *c, void *d, void *e, void *f, void *g, void *h) {
    Slot &s = slots[VOID_BOOL];
    if (s.on && s.target == hooked[K_VOID_BOOL][N]) arg = s.live != 0;
    ((void (*)(void *, bool, void *, void *, void *, void *, void *, void *))
            orig[K_VOID_BOOL][N])(self, arg, c, d, e, f, g, h);
}

// ---- Update(): Void Int/Float and all Field slots ----
// One Update hook is shared by every slot that uses the same Update offset.
static void runUpdateSlots(void *self, uintptr_t updateAddr) {
    for (int id = VOID_INT; id < SLOT_COUNT; id++) {
        Slot &s = slots[id];
        if (!s.on || s.update != updateAddr) continue;
        uintptr_t target = s.target;
        int v = s.live;
        switch (id) {
            case VOID_INT: // void Method(this, int value, MethodInfo*)
                ((void (*)(void *, int, void *)) target)(self, v, nullptr);
                break;
            case VOID_FLOAT: // void Method(this, float value, MethodInfo*)
                ((void (*)(void *, float, void *)) target)(self, (float) v, nullptr);
                break;
            case FIELD_BOOL:
                *(bool *) ((char *) self + target) = v != 0;
                break;
            case FIELD_INT:
                *(int *) ((char *) self + target) = v;
                break;
            case FIELD_FLOAT:
                *(float *) ((char *) self + target) = (float) v;
                break;
            default:
                break;
        }
    }
}

template<int N>
void updateProxy(ARGS) {
    if (a != nullptr) runUpdateSlots(a, hooked[K_UPDATE][N]);
    ((void (*)(ARGS)) orig[K_UPDATE][N])(PASS);
}

#define LIST8(...) { P(0), P(1), P(2), P(3), P(4), P(5), P(6), P(7) }

static void *proxyFor(Kind kind, int n) {
#define P(i) (void *) &retProxy<bool, RET_BOOL, K_RET_BOOL, i>
    static void *rb[POOL] = LIST8();
#undef P
#define P(i) (void *) &retProxy<int, RET_INT, K_RET_INT, i>
    static void *ri[POOL] = LIST8();
#undef P
#define P(i) (void *) &retProxy<float, RET_FLOAT, K_RET_FLOAT, i>
    static void *rf[POOL] = LIST8();
#undef P
#define P(i) (void *) &voidBoolProxy<i>
    static void *vb[POOL] = LIST8();
#undef P
#define P(i) (void *) &updateProxy<i>
    static void *up[POOL] = LIST8();
#undef P
    switch (kind) {
        case K_RET_BOOL: return rb[n];
        case K_RET_INT: return ri[n];
        case K_RET_FLOAT: return rf[n];
        case K_VOID_BOOL: return vb[n];
        case K_UPDATE: return up[n];
        default: return nullptr;
    }
}

// A wrong offset would crash the app, so the address must be inside
// an executable mapping of the selected lib.
static bool isCodeAddress(uintptr_t address, const char *lib) {
    FILE *fp = fopen("/proc/self/maps", "rt");
    if (!fp) return false;
    char line[1024];
    bool ok = false;
    while (fgets(line, sizeof(line), fp)) {
        unsigned long long start, end;
        char perms[5] = {0};
        if (sscanf(line, "%llx-%llx %4s", &start, &end, perms) != 3) continue;
        if (address >= start && address < end) {
            ok = strchr(perms, 'x') != nullptr && strstr(line, lib) != nullptr;
            break;
        }
    }
    fclose(fp);
    return ok;
}

// Hex text -> absolute address in activeLib. Returns 0 on error.
static uintptr_t resolveCode(const std::string &text, const char **error) {
    if (activeLib.empty() || !isLibraryLoaded(activeLib.c_str())) {
        *error = "Set a loaded lib in Settings first";
        return 0;
    }
    uintptr_t offset = string2Offset(text.c_str());
    if (offset == 0) {
        *error = "Enter a valid offset";
        return 0;
    }
    uintptr_t base = findLibrary(activeLib.c_str());
    // bit 0 marks a Thumb function on ARMv7
    if (base == 0 || !isCodeAddress((base + offset) & ~(uintptr_t) 1, activeLib.c_str())) {
        *error = "Offset is not inside the lib code";
        return 0;
    }
    return base + offset;
}

static bool installHook(uintptr_t address, Kind kind, const char **error) {
    for (int i = 0; i < usedCount; i++) {
        if (used[i].addr == address) {
            if (used[i].kind == kind) return true; // reuse
            *error = "Offset is already hooked as another type";
            return false;
        }
    }
    int n = nextIndex[kind];
    if (n >= POOL) {
        *error = "Hook limit reached, restart the app";
        return false;
    }
    hooked[kind][n] = address;
    orig[kind][n] = nullptr;
#if defined(__aarch64__)
    A64HookFunction((void *) address, proxyFor(kind, n), &orig[kind][n]);
#else
    MSHookFunction((void *) address, proxyFor(kind, n), &orig[kind][n]);
#endif
    if (orig[kind][n] == nullptr) {
        *error = "Hook failed";
        return false;
    }
    used[usedCount++] = {address, kind, n};
    nextIndex[kind]++;
    return true;
}

// Returns nullptr on success, otherwise the error text
static const char *enableSlot(int id) {
    Slot &s = slots[id];
    const char *error = nullptr;
    s.on = false;
    s.live = s.value;

    if (id <= VOID_BOOL) {
        uintptr_t address = resolveCode(s.offsetText, &error);
        if (!address) return error;
        Kind kind = id == RET_BOOL ? K_RET_BOOL : id == RET_INT ? K_RET_INT :
                    id == RET_FLOAT ? K_RET_FLOAT : K_VOID_BOOL;
        s.target = address; // must be set before the hook goes live
        if (!installHook(address, kind, &error)) return error;
    } else {
        uintptr_t update = resolveCode(s.updateText, &error);
        if (!update) return error;
        uintptr_t target;
        if (id >= FIELD_BOOL) {
            target = string2Offset(s.offsetText.c_str());
            if (target == 0 || target > 0xFFFF || (id != FIELD_BOOL && target % 4 != 0))
                return "Enter a valid field offset";
        } else {
            target = resolveCode(s.offsetText, &error);
            if (!target) return error;
            if (target == update) return "Offset and Update must be different";
        }
        s.target = target;
        s.update = update;
        if (!installHook(update, K_UPDATE, &error)) return error;
    }
    s.on = true;
    return nullptr;
}

static void disableAll() {
    for (int i = 0; i < SLOT_COUNT; i++) slots[i].on = false;
}

// ---- Feature numbers ----
enum Field { F_OFFSET, F_VALUE, F_UPDATE, F_SELECT, F_HOOK };
struct Feature { int num; SlotId slot; Field field; };

static const Feature features[] = {
        {6, RET_BOOL, F_OFFSET}, {7, RET_BOOL, F_SELECT}, {8, RET_BOOL, F_HOOK},
        {9, RET_INT, F_OFFSET}, {10, RET_INT, F_VALUE}, {11, RET_INT, F_HOOK},
        {12, RET_FLOAT, F_OFFSET}, {13, RET_FLOAT, F_VALUE}, {14, RET_FLOAT, F_HOOK},
        {15, VOID_BOOL, F_OFFSET}, {16, VOID_BOOL, F_SELECT}, {17, VOID_BOOL, F_HOOK},
        {18, VOID_INT, F_OFFSET}, {19, VOID_INT, F_VALUE}, {20, VOID_INT, F_UPDATE}, {21, VOID_INT, F_HOOK},
        {22, VOID_FLOAT, F_OFFSET}, {23, VOID_FLOAT, F_VALUE}, {24, VOID_FLOAT, F_UPDATE}, {25, VOID_FLOAT, F_HOOK},
        {26, FIELD_BOOL, F_OFFSET}, {27, FIELD_BOOL, F_UPDATE}, {28, FIELD_BOOL, F_SELECT}, {29, FIELD_BOOL, F_HOOK},
        {30, FIELD_INT, F_OFFSET}, {31, FIELD_INT, F_VALUE}, {32, FIELD_INT, F_UPDATE}, {33, FIELD_INT, F_HOOK},
        {34, FIELD_FLOAT, F_OFFSET}, {35, FIELD_FLOAT, F_VALUE}, {36, FIELD_FLOAT, F_UPDATE}, {37, FIELD_FLOAT, F_HOOK},
};

static const Feature *findFeature(int num) {
    for (const Feature &f : features)
        if (f.num == num) return &f;
    return nullptr;
}

// Returns an error text to show, or nullptr
static const char *handle(const Feature &f, int value, bool checked, const char *text) {
    Slot &s = slots[f.slot];
    switch (f.field) {
        case F_OFFSET:
        case F_UPDATE:
            if (text) {
                (f.field == F_OFFSET ? s.offsetText : s.updateText) = text;
                s.on = false; // switch the hook off and on to apply a new offset
            }
            break;
        case F_VALUE:
            s.value = value;
            s.live = value;
            break;
        case F_SELECT:
            s.value = checked;
            s.live = checked;
            break;
        case F_HOOK:
            if (checked) return enableSlot(f.slot);
            s.on = false;
            break;
    }
    return nullptr;
}

} // namespace tester

#endif
