// ABI of the compiled library, chosen automatically at build time
#if defined(__aarch64__)
#define ABI_NAME "arm64-v8a"
#elif defined(__arm__)
#define ABI_NAME "armeabi-v7a"
#elif defined(__x86_64__)
#define ABI_NAME "x86_64"
#elif defined(__i386__)
#define ABI_NAME "x86"
#else
#define ABI_NAME "unknown"
#endif

bool titleValid, headingValid, iconValid, settingsValid, isLeeched;

void *antiLeech(void *) {
    sleep(20);

    if (!titleValid || !headingValid || !iconValid || !settingsValid) {
        int *p = 0;
        *p = 0;
    }
    return NULL;
}

void setText(JNIEnv *env, jobject obj, const char* text){
    //https://stackoverflow.com/a/33627640/3763113
    //A little JNI calls here. You really really need a great knowledge if you want to play with JNI stuff
    //Html.fromHtml("");
    jclass html = (*env).FindClass(OBFUSCATE("android/text/Html"));
    jmethodID fromHtml = (*env).GetStaticMethodID(html, OBFUSCATE("fromHtml"), OBFUSCATE("(Ljava/lang/String;)Landroid/text/Spanned;"));

    //setText("");
    jclass textView = (*env).FindClass(OBFUSCATE("android/widget/TextView"));
    jmethodID setText = (*env).GetMethodID(textView, OBFUSCATE("setText"), OBFUSCATE("(Ljava/lang/CharSequence;)V"));

    //Java string
    jstring jstr = (*env).NewStringUTF(text);
    (*env).CallVoidMethod(obj, setText,  (*env).CallStaticObjectMethod(html, fromHtml, jstr));
}

extern "C" {
JNIEXPORT void JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_setTitleText(JNIEnv *env, jobject thiz, jobject obj) {
    setText(env, obj, OBFUSCATE("<b>Gamer Killshot[FREE]</b>"));

    titleValid = true;
}

JNIEXPORT void JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_setHeadingText(JNIEnv *env, jobject thiz, jobject obj) {
    setText(env, obj, OBFUSCATE("<b>Offset Tester and Chams Dumper V9 (90) [" ABI_NAME "] by gamer killshot</b>"));

    headingValid = true;
}

JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_Icon(JNIEnv *env, jobject thiz) {
    iconValid = true;

    //Use https://www.base64encode.org/ to encode your image to base64
    return env->NewStringUTF(
            OBFUSCATE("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"));
}

JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_IconWebViewData(JNIEnv *env, jobject thiz) {
    iconValid = true;
    //WebView support GIF animation. Upload your image or GIF on imgur.com or other sites

    // From internet (Requires android.permission.INTERNET)
    // return env->NewStringUTF(OBFUSCATE("https://i.imgur.com/SujJ85j.gif"));

    // Base64 html:
    // return env->NewStringUTF("data:image/png;base64, <encoded base64 here>");

    // To disable it, return NULL. It will use normal image above:
    // return NULL

    //return env->NewStringUTF(OBFUSCATE_KEY("https://i.imgur.com/SujJ85j.gif", 'u'));
    return NULL;
}

JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_settingsList(JNIEnv *env, jobject activityObject) {
    jobjectArray ret;

    const char *features[] = {
            OBFUSCATE("Category_Settings"),
            OBFUSCATE("-1_Toggle_Save feature preferences"),
            OBFUSCATE("-3_Toggle_Storage Permission"),
            OBFUSCATE("Category_Define lib"),
            OBFUSCATE("4_InputText_Input Lib"),
            OBFUSCATE("Devic_Info"),
            OBFUSCATE("ID_User"),
            OBFUSCATE("5_Button_Set Lib"),
            OBFUSCATE("Category_Share"),
            OBFUSCATE("-5_Button_Share Tester"),
            OBFUSCATE("Category_Icon"),
            OBFUSCATE("-400_SeekBar_Icon Size_0_30"),
            OBFUSCATE("-500_SeekBar_Icon Opacity_0_9"),
            OBFUSCATE("Category_Menu"),
            OBFUSCATE("-7_Button_Shut Down")
    };

    int Total_Feature = (sizeof features /
                         sizeof features[0]); //Now you dont have to manually update the number everytime;
    ret = (jobjectArray)
            env->NewObjectArray(Total_Feature, env->FindClass(OBFUSCATE("java/lang/String")),
                                env->NewStringUTF(""));
    int i;
    for (i = 0; i < Total_Feature; i++)
        env->SetObjectArrayElement(ret, i, env->NewStringUTF(features[i]));

    settingsValid = true;

    return (ret);
}
}

// Stubs for native methods declared in FloatingModMenuService.java. Fill in the lists later.
static jobjectArray toList(JNIEnv *env, const char *const *items, int count) {
    jobjectArray ret = env->NewObjectArray(count, env->FindClass(OBFUSCATE("java/lang/String")), NULL);
    for (int i = 0; i < count; i++) {
        jstring item = env->NewStringUTF(items[i]);
        env->SetObjectArrayElement(ret, i, item);
        env->DeleteLocalRef(item);
    }
    return ret;
}

static jobjectArray emptyList(JNIEnv *env) {
    return env->NewObjectArray(0, env->FindClass(OBFUSCATE("java/lang/String")), NULL);
}

extern "C" {
JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_boxlist(JNIEnv *env, jobject thiz) {
    const char *items[] = {
            "Category_Box Settings",
            "50_Toggle_True_Enable Floating Box",
            "60_Toggle_Box Opacity",
            "70_Toggle_Reduce Box Size",
            "80_Toggle_Increase Box Size",
            "Category_Fps Counter",
            "90_Button_Reset Fps Counter",
            "100_Button_Add 1 to Fps"
    };
    return toList(env, items, sizeof(items) / sizeof(items[0]));
}

JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_otherList(JNIEnv *env, jobject thiz) {
    const char *items[] = {
            "Collapse_Field Bool Data Type",
            "CollapseAdd_26_InputText_Write Offset",
            "CollapseAdd_27_InputText_Write Update",
            "CollapseAdd_28_Toggle_Select Bool -> false",
            "CollapseAdd_29_Toggle_Hook Field Bool",
            "Collapse_Field Int Data Type",
            "CollapseAdd_30_InputText_Write Offset",
            "CollapseAdd_31_InputValue_Hooking Value",
            "CollapseAdd_32_InputText_Write Update",
            "CollapseAdd_33_Toggle_Hook Field Int",
            "Collapse_Field Float Data Type",
            "CollapseAdd_34_InputText_Write Offset",
            "CollapseAdd_35_InputValue_Hooking Value",
            "CollapseAdd_36_InputText_Write Update",
            "CollapseAdd_37_Toggle_Hook Field Float"
    };
    return toList(env, items, sizeof(items) / sizeof(items[0]));
}

JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_passcodelist(JNIEnv *env, jobject thiz) {
    return emptyList(env);
}

JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_visualsList(JNIEnv *env, jobject thiz) {
    const char *items[] = {
            "Collapse_Bool Data Type",
            "CollapseAdd_6_InputText_Write Offset",
            "CollapseAdd_7_Toggle_Select Bool -> false",
            "CollapseAdd_8_Toggle_Hook Bool",
            "Collapse_Int Data Type",
            "CollapseAdd_9_InputText_Write Offset",
            "CollapseAdd_10_InputValue_Hooking Value",
            "CollapseAdd_11_Toggle_Hook Int",
            "Collapse_Float Data Type",
            "CollapseAdd_12_InputText_Write Offset",
            "CollapseAdd_13_InputValue_Hooking Value",
            "CollapseAdd_14_Toggle_Hook Float"
    };
    return toList(env, items, sizeof(items) / sizeof(items[0]));
}

JNIEXPORT jobjectArray JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_visualsSettingsList(JNIEnv *env, jobject thiz) {
    const char *items[] = {
            "Collapse_Void Bool Data Type",
            "CollapseAdd_15_InputText_Write Offset",
            "CollapseAdd_16_Toggle_Select Bool -> false",
            "CollapseAdd_17_Toggle_Hook Void Bool",
            "Collapse_Void Int Data Type",
            "CollapseAdd_18_InputText_Write Offset",
            "CollapseAdd_19_InputValue_Hooking Value",
            "CollapseAdd_20_InputText_Write Update",
            "CollapseAdd_21_Toggle_Hook Void Int",
            "Collapse_Void Float Data Type",
            "CollapseAdd_22_InputText_Write Offset",
            "CollapseAdd_23_InputValue_Hooking Value",
            "CollapseAdd_24_InputText_Write Update",
            "CollapseAdd_25_Toggle_Hook Void Float"
    };
    return toList(env, items, sizeof(items) / sizeof(items[0]));
}

JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_Eyeopen(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF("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");
}

JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_Eyeclose(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF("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");
}

JNIEXPORT void JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_setVipText(JNIEnv *env, jobject thiz, jobject textView) {
    setText(env, textView, OBFUSCATE("<b>VIP</b>"));
}

// ManualDialog texts (shown when the star in the menu title is pressed)
JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_manualTitle(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("Offset Tester and Chams Dumper Manual"));
}

JNIEXPORT jstring JNICALL
Java_Killshot_Testers_launcher_FloatingModMenuService_manualText(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE(
            "Target Lib must be given before testing to prevent any crash<br><br>"
            "Offset Patching is used by adding offset and replace hex in the required place and patch the offset<br><br>"
            "Offset Hooking is used by applying offset and enter any value you want but add a high value so you can notice it<br><br>"
            "Call Void works like offset hooking except you don't need to add any value there<br><br>"
            "Void Hooking works like offset hooking except this time you need to add update offset<br><br>"
            "Disable Void is used to shut down any offset of any feature in games when added<br><br>"
            "Field Offset Hooking works like void hooking but for only field offset<br><br>"
            "Tap on <b>VIP</b> to unlock full features of the menu<br><br>"
            "The floating box shows the fps (frame rate per second) in every game automatically once the game lib is loaded<br><br><br>"
            "The menu has a login system that protect some function from interfreing with another. Therefore everytime the menu is being to used enter the login key which will be provided in copy button<br><br><br><br>"
            "<b>Contact me using any of the button links below</b>"));
}
}
