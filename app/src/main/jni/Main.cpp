#include <list>
#include <string>
#include <vector>
#include <string.h>
#include <pthread.h>
#include <cstring>
#include <jni.h>
#include <unistd.h>
#include <fstream>
#include <iostream>
#include <dlfcn.h>
#include "Includes/Logger.h"
#include "Includes/obfuscate.h"
#include "Includes/Utils.h"

#include "KittyMemory/MemoryPatch.h"
#include "And64InlineHook/And64InlineHook.hpp"
#include "Menu.h"

//Target lib here
#define targetLibName OBFUSCATE("libFileA.so")

#include "Includes/Macros.h"

// fancy struct for patches for kittyMemory
struct My_Patches {
    // let's assume we have patches for these functions for whatever game
    // like show in miniMap boolean function
    MemoryPatch ;
    // etc...
} hexPatches;

// Values typed in the Offset Patching tab
std::string patchOffsetText, patchHexText;

// Settings -> Define lib: "Input Lib" is applied by the "Set Lib" button
std::string inputLibText, activeLib;
MemoryPatch testerPatch;
bool testerPatched = false;

void restoreTesterPatch() {
    if (testerPatched && testerPatch.Restore()) {
        testerPatched = false;
    }
}

#include "Hooks.h"

// we will run our hacks in a new thread so our while loop doesn't block process main thread
void *hack_thread(void *) {
    LOGI(OBFUSCATE("pthread created"));

    //Check if target lib is loaded
    do {
        sleep(1);
    } while (!isLibraryLoaded(targetLibName));

    //Anti-lib rename
    /*
    do {
        sleep(1);
    } while (!isLibraryLoaded("libYOURNAME.so"));*/

    LOGI(OBFUSCATE("%s has been loaded"), (const char *) targetLibName);

#if defined(__aarch64__) //To compile this code for arm64 lib only. Do not worry about greyed out highlighting code, it still works
    // New way to patch hex via KittyMemory without need to  specify len. Spaces or without spaces are fine
    // ARM64 assembly example
    // MOV X0, #0x0 = 00 00 80 D2
    // RET = C0 03 5F D6

#else //To compile this code for armv7 lib only.
    // New way to patch hex via KittyMemory without need to specify len. Spaces or without spaces are fine
    // ARMv7 assembly example
    // MOV R0, #0x0 = 00 00 A0 E3
    // BX LR = 1E FF 2F E1

    LOGI(OBFUSCATE("Done"));
#endif

    return NULL;
}

//JNI calls
extern "C" {

// Do not change or translate the first text unless you know what you are doing
// Assigning feature numbers is optional. Without it, it will automatically count for you, starting from 0
// Assigned feature numbers can be like any numbers 1,3,200,10... instead in order 0,1,2,3,4,5...
// ButtonLink, Category, RichTextView and RichWebView is not counted. They can't have feature number assigned
// Toggle, ButtonOnOff and Checkbox can be switched on by default, if you add True_. Example: CheckBox_True_The Check Box
// To learn HTML, go to this page: https://www.w3schools.com/

JNIEXPORT jobjectArray
JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_getFeatureList(JNIEnv *env, jobject context) {
    jobjectArray ret;

    //Toasts added here so it's harder to remove it
    MakeToast(env, context, OBFUSCATE("Modded by GamerKillshot"), Toast::LENGTH_LONG);

    const char *features[] = {
            OBFUSCATE("Category_Offset Patching"),   //Not counted
            OBFUSCATE("InputText_Write Offset"),      //featNum 0
            OBFUSCATE("InputText_Write Replace Hex"), //featNum 1
            OBFUSCATE("2_Button_Patch Offset"),
            OBFUSCATE("3_Button_Restore Offset")
    };

    //Now you dont have to manually update the number everytime;
    int Total_Feature = (sizeof features / sizeof features[0]);
    ret = (jobjectArray)
            env->NewObjectArray(Total_Feature, env->FindClass(OBFUSCATE("java/lang/String")),
                                env->NewStringUTF(""));

    for (int i = 0; i < Total_Feature; i++)
        env->SetObjectArrayElement(ret, i, env->NewStringUTF(features[i]));

    pthread_t ptid;
    pthread_create(&ptid, NULL, antiLeech, NULL);

    return (ret);
}

JNIEXPORT void JNICALL
Java_Killshot_Testers_launcher_Preferences_Changes(JNIEnv *env, jclass clazz, jobject obj,
                                        jint featNum, jstring featName, jint value,
                                        jboolean boolean, jstring str) {

    LOGD(OBFUSCATE("Feature name: %d - %s | Value: = %d | Bool: = %d | Text: = %s"), featNum,
         env->GetStringUTFChars(featName, 0), value,
         boolean, str != NULL ? env->GetStringUTFChars(str, 0) : "");

    //BE CAREFUL NOT TO ACCIDENTLY REMOVE break;

    // Buttons (str is NULL for these)
    if (featNum == 5) {
        if (inputLibText.empty()) {
            MakeToast(env, obj, OBFUSCATE("Enter a lib name first"), Toast::LENGTH_SHORT);
            return;
        }
        tester::disableAll();
        restoreTesterPatch(); // do not leave a patch in the previous lib
        if (testerPatched) return;
        activeLib = inputLibText;
        isGameLibLoaded = false;
        bool loaded = isLibraryLoaded(activeLib.c_str());
        MakeToast(env, obj, loaded ? "Lib set and loaded" : "Lib set, but it is not loaded",
                  Toast::LENGTH_SHORT);
        return;
    }
    if (featNum == 2) {
        if (activeLib.empty() || patchOffsetText.empty() || patchHexText.empty() ||
            !isLibraryLoaded(activeLib.c_str())) {
            LOGE(OBFUSCATE("Patch skipped: enter offset and hex, and load the target lib first"));
            return;
        }
        restoreTesterPatch(); // restore the previous patch so original bytes are not lost
        if (testerPatched) return;
        testerPatch = MemoryPatch::createWithHex(activeLib.c_str(),
                                                 string2Offset(patchOffsetText.c_str()),
                                                 patchHexText);
        testerPatched = testerPatch.isValid() && testerPatch.Modify();
        if (!testerPatched) LOGE(OBFUSCATE("Patch failed"));
        return;
    }
    if (featNum == 3) {
        restoreTesterPatch();
        return;
    }

    // Offset / Void / Field hooking tabs (6..37)
    if (const tester::Feature *feature = tester::findFeature(featNum)) {
        const char *input = str != NULL ? env->GetStringUTFChars(str, 0) : NULL;
        const char *error = tester::handle(*feature, value, boolean, input);
        if (input != NULL) env->ReleaseStringUTFChars(str, input);
        if (error != NULL) MakeToast(env, obj, error, Toast::LENGTH_SHORT);
        return;
    }

    if (str == NULL) return;
    const char *text = env->GetStringUTFChars(str, 0);

    switch (featNum) {
        case 0:
            patchOffsetText = text;
            break;
        case 1:
            patchHexText = text;
            break;
        case 4:
            inputLibText = text;
            break;
    }

    env->ReleaseStringUTFChars(str, text);
}
}

//No need to use JNI_OnLoad, since we don't use JNIEnv
//We do this to hide OnLoad from disassembler
__attribute__((constructor))
void lib_main() {
    // Create a new thread so it does not block the main thread, means the game would not freeze
    pthread_t ptid;
    pthread_create(&ptid, NULL, hack_thread, NULL);
}

/*
JNIEXPORT jint JNICALL
JNI_OnLoad(JavaVM *vm, void *reserved) {
    JNIEnv *globalEnv;
    vm->GetEnv((void **) &globalEnv, JNI_VERSION_1_6);
    return JNI_VERSION_1_6;
}
 */
