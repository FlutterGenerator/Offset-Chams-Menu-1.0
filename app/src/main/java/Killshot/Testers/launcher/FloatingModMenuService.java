package Killshot.Testers.launcher;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Service;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.provider.Settings;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;

public class FloatingModMenuService extends Service {
    public static final String TAG = "Mod_Menu";
    Button closeBtn;
    TextView floatingbox;
    GradientDrawable gdtabChecked;
    GradientDrawable gdtabUnchecked;
    private Handler handlers;
    Button hideBtn;
    LinearLayout.LayoutParams layoutParams;
    LinearLayout lin1;
    LinearLayout lin2;
    LinearLayout lin3;
    LinearLayout lin4;
    LinearLayout line0;
    LinearLayout line1;
    LinearLayout line2;
    LinearLayout line3;
    LinearLayout line4;
    LinearLayout line5;
    LinearLayout linh;
    LinearLayout linx;
    LinearLayout mCollapse;
    RelativeLayout mCollapsed;
    LinearLayout mCollapseds;
    LinearLayout mExpanded;
    LinearLayout mExpandeds;
    LinearLayout mOtherList;
    RelativeLayout mRootContainer;
    LinearLayout mSettings;
    LinearLayout mVisualsList;
    LinearLayout mVisualsSettingsList;
    WindowManager mWindowManager;
    LinearLayout mbox;
    LinearLayout mguide;
    LinearLayout mlib;
    LinearLayout mpass;
    WindowManager.LayoutParams params;
    WindowManager.LayoutParams params1;
    LinearLayout patches;
    FrameLayout rootFrame;
    LinearLayout.LayoutParams scrlLL;
    LinearLayout.LayoutParams scrlLL2;
    LinearLayout.LayoutParams scrlLL3;
    LinearLayout.LayoutParams scrlLLExpanded;
    LinearLayout.LayoutParams scrlLLExpanded2;
    LinearLayout.LayoutParams scrlLLExpanded3;
    ScrollView scrollView;
    ScrollView scrollView2;
    ScrollView scrollView3;
    ScrollView scrollView4;
    ScrollView scrollView5;
    HorizontalScrollView scrollh;
    ScrollView scrolllogin;
    ScrollView scrollx;
    ImageView startimage;
    boolean stopChecking;
    TextView tab1;
    TextView tab2;
    TextView tab3;
    TextView tab4;
    TextView tab5;
    LinearLayout tablayout;
    TextView title;
    TextView title2;
    RelativeLayout titleText;
    int TEXT_COLOR = Color.parseColor("#FFFFFF");
    int TEXT_COLOR_2 = Color.parseColor("#FFFFFF");
    int TEXT_COLOR_3 = Color.parseColor("#000000");
    int BTN_COLOR = Color.parseColor("#1C262D");
    int MENU_BG_COLOR = Color.parseColor("#A3000000");
    int MENU_FEATURE_BG_COLOR = Color.parseColor("#A3000000");
    int MENU_WIDTH = 240;
    int MENU_HEIGHT = 208;
    int BOX_WIDTH = 200;
    int BOX_HEIGHT = 150;
    int Tab_Width = 100;
    int Tab_Height = 50;
    float BOX_CORNER = 10.0f;
    float BOX_ALPHA = 20.0f;
    int min = 0;
    int max = 255;
    float MENU_CORNER = 5.0f;
    int ICON_SIZE = 60;
    float ICON_ALPHA = 10.7f;
    int ToggleON = -16777216;
    int ToggleOFF = -1;
    int BtnON = Color.parseColor("#1b5e20");
    int BtnOFF = Color.parseColor("#7f0000");
    int CategoryBG = Color.parseColor("#FFFFFF");
    int SeekBarColor = Color.parseColor("#80CBC4");
    int SeekBarProgressColor = Color.parseColor("#80CBC4");
    int CheckBoxColor = Color.parseColor("#80CBC4");
    int RadioColor = Color.parseColor("#FFFFFF");
    String NumberTxtColor = "#FFFFFF";
    String url = "http://t.me/Gamer_Killshot5";
    String url1 = "https://t.me/gamerkillshotchannel";
    String url2 = "https://t.me/gamerkillshotzone";
    int ColorStroke_Checked = Color.parseColor("#FFFFFF");
    int ColorBG_Checked = Color.parseColor("#A3000000");
    int unColorBG_Checked = Color.parseColor("#63F8F8F8");
    int CurrenttabIndex = 1;
    boolean vipdata = false;
    private int frameCount = 0;
    private long startTime = 0;

    native String Eyeclose();

    native String Eyeopen();

    native String Icon();

    native String IconWebViewData();

    native String[] boxlist();

    native String[] getFeatureList();

    native String manualTitle();

    native String manualText();

    native boolean isGameLibLoaded();

    native String[] otherList();

    native String[] passcodelist();

    native void setHeadingText(TextView textView);

    native void setTitleText(TextView textView);

    native void setVipText(TextView textView);

    native String[] settingsList();

    native String[] visualsList();

    native String[] visualsSettingsList();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Preferences.context = this;
        initFloating();
        final Handler handler = new Handler();
        handler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                Thread();
                handler.postDelayed(this, 1000);
            }
        });
    }

    private void initFloating() {
        LinearLayout.LayoutParams layoutParams;
        this.rootFrame = new FrameLayout(this);
        this.rootFrame.setOnTouchListener(onTouchListener());
        this.mRootContainer = new RelativeLayout(this);
        this.mCollapsed = new RelativeLayout(this);
        this.mCollapsed.setVisibility(0);
        this.mCollapsed.setAlpha(this.ICON_ALPHA);
        this.mExpanded = new LinearLayout(this);
        this.mExpanded.setVisibility(8);
        this.mExpanded.setBackgroundColor(this.MENU_BG_COLOR);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setPadding(3, 3, 3, 3);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(dp(this.MENU_WIDTH), -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.MENU_CORNER);
        gradientDrawable.setColor(this.MENU_BG_COLOR);
        gradientDrawable.setStroke(3, Color.parseColor("#FFFFFF"));
        this.mExpanded.setBackground(gradientDrawable);
        this.floatingbox = new TextView(this);
        this.floatingbox.setEllipsize(TextUtils.TruncateAt.END);
        this.floatingbox.setSingleLine(false);
        this.floatingbox.setTypeface(Typeface.SERIF, 1);
        this.floatingbox.setGravity(17);
        this.floatingbox.setTextColor(this.TEXT_COLOR_2);
        this.floatingbox.setAlpha(this.BOX_ALPHA);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(this.MENU_BG_COLOR);
        gradientDrawable2.setSize(this.BOX_WIDTH, this.BOX_HEIGHT);
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable2.setStroke(2, Color.parseColor("#FFFFFF"));
        gradientDrawable2.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
        this.floatingbox.setElevation(0.0f);
        this.floatingbox.setBackground(gradientDrawable2);
        this.floatingbox.setOnTouchListener(onTouchedListener());
        new Handler().postDelayed(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                if (!isGameLibLoaded()) {
                    floatingbox.setText("lib is not loaded");
                    return;
                }
                frameCount = 0;
                frameCount = frameCount + 1;
                startTime = System.currentTimeMillis();
                floatingbox.setText(new StringBuffer().append("fps: ").append(frameCount / ((System.currentTimeMillis() - startTime) / 1000.0d)).toString());
            }
        }, 500);
        this.startimage = new ImageView(this);
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, this.ICON_SIZE, getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(Icon(), 0);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.startimage.setOnTouchListener(onTouchListener());
        this.startimage.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mCollapsed.setVisibility(8);
                mExpanded.setVisibility(0);
            }
        });
        WebView webView = new WebView(this);
        webView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension2 = (int) TypedValue.applyDimension(1, this.ICON_SIZE, getResources().getDisplayMetrics());
        webView.getLayoutParams().height = applyDimension2;
        webView.getLayoutParams().width = applyDimension2;
        webView.loadData(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<html>").append("<head></head>").toString()).append("<body style=\"margin: 0; padding: 0\">").toString()).append("<img src=\"").toString()).append(IconWebViewData()).toString()).append("\" width=\"").toString()).append(this.ICON_SIZE).toString()).append("\" height=\"").toString()).append(this.ICON_SIZE).toString()).append("\" >").toString()).append("</body>").toString()).append("</html>").toString(), "text/html", "utf-8");
        webView.setBackgroundColor(0);
        webView.setAlpha(this.ICON_ALPHA);
        webView.setOnTouchListener(onTouchListener());
        TextView textView = new TextView(this);
        textView.setText(Build.VERSION.SDK_INT >= 23 ? "✯" : "🔧");
        textView.setTextColor(this.TEXT_COLOR);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(20.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        textView.setLayoutParams(layoutParams2);
        textView.setPadding(dp(8), 0, dp(4), 0); // bigger touch area for the star
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ManualDialog.show(FloatingModMenuService.this);
            }
        });
        this.lin1 = new LinearLayout(this);
        this.lin1.setBackgroundColor(this.MENU_BG_COLOR);
        this.lin1.setOrientation(1);
        this.lin1.setLayoutParams(new LinearLayout.LayoutParams(-2, dp(this.MENU_HEIGHT)));
        this.lin2 = new LinearLayout(this);
        this.lin2.setVisibility(8);
        this.lin2.setBackgroundColor(this.MENU_BG_COLOR);
        this.lin2.setOrientation(1);
        this.lin2.setLayoutParams(new LinearLayout.LayoutParams(-2, dp(this.MENU_HEIGHT)));
        this.mVisualsList = new LinearLayout(this);
        this.mVisualsList.setOrientation(1);
        featureList(visualsList(), this.mVisualsList);
        this.mVisualsSettingsList = new LinearLayout(this);
        this.mVisualsSettingsList.setOrientation(1);
        featureList(visualsSettingsList(), this.mVisualsSettingsList);
        this.mOtherList = new LinearLayout(this);
        this.mOtherList.setOrientation(1);
        featureList(otherList(), this.mOtherList);
        this.mbox = new LinearLayout(this);
        this.mbox.setOrientation(1);
        featureList(boxlist(), this.mbox);
        this.mSettings = new LinearLayout(this);
        this.mSettings.setOrientation(1);
        featureList(settingsList(), this.mSettings);
        this.titleText = new RelativeLayout(this);
        this.titleText.setPadding(10, 5, 10, 5);
        this.titleText.setVerticalGravity(16);
        this.title = new TextView(this);
        this.title.setTextColor(this.TEXT_COLOR);
        this.title.setTextSize(18.0f);
        this.title.setGravity(17);
        this.title.setTypeface(Typeface.SERIF);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(14);
        this.title.setLayoutParams(layoutParams3);
        setTitleText(this.title);
        this.title2 = new TextView(this);
        this.title2.setTextColor(this.TEXT_COLOR);
        this.title2.setTextSize(18.0f);
        this.title2.setGravity(17);
        this.title2.setTypeface(Typeface.SERIF);
        new RelativeLayout.LayoutParams(-2, -2).addRule(14);
        this.title2.setLayoutParams(layoutParams3);
        setVipText(this.title2);
        TextView textView2 = new TextView(this);
        textView2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView2.setMarqueeRepeatLimit(-1);
        textView2.setSingleLine(true);
        textView2.setSelected(true);
        textView2.setTextColor(this.TEXT_COLOR);
        textView2.setTextSize(10.0f);
        textView2.setGravity(17);
        textView2.setPadding(0, 0, 0, 5);
        setHeadingText(textView2);
        this.scrollView = new ScrollView(this);
        this.scrlLL = new LinearLayout.LayoutParams(-1, -2);
        this.scrlLLExpanded = new LinearLayout.LayoutParams(this.mExpanded.getLayoutParams());
        this.scrlLLExpanded.weight = 1.0f;
        ScrollView scrollView = this.scrollView;
        if (Preferences.isExpanded) {
            layoutParams = this.scrlLLExpanded;
        } else {
            layoutParams = this.scrlLL;
        }
        scrollView.setLayoutParams(layoutParams);
        this.scrollView.setBackgroundColor(this.MENU_FEATURE_BG_COLOR);
        this.patches = new LinearLayout(this);
        this.patches.setOrientation(1);
        this.scrollView2 = new ScrollView(this);
        this.scrollView2.setLayoutParams(new LinearLayout.LayoutParams(dp(this.MENU_WIDTH), -2));
        this.scrollView2.setBackgroundColor(this.MENU_FEATURE_BG_COLOR);
        this.scrollView3 = new ScrollView(this);
        this.scrollView3.setLayoutParams(new LinearLayout.LayoutParams(dp(this.MENU_WIDTH), -2));
        this.scrollView3.setBackgroundColor(this.MENU_FEATURE_BG_COLOR);
        this.linh = new LinearLayout(this);
        this.linh.setOrientation(1);
        this.linh.setPadding(5, 0, 5, 0);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setPadding(-1, 2, -1, 1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setBackgroundColor(-1);
        linearLayout2.setPadding(-1, 2, -1, 1);
        this.scrollh = new HorizontalScrollView(this);
        this.scrollh.setEnabled(true);
        this.scrollh.setHorizontalScrollBarEnabled(false);
        this.layoutParams = new LinearLayout.LayoutParams(-2, -1);
        this.layoutParams.setMargins(5, 2, 5, 2);
        this.linh = new LinearLayout(this);
        this.linh.setOrientation(1);
        this.linh.setPadding(5, 0, 5, 0);
        this.line0 = new LinearLayout(this);
        this.line0.setBackgroundColor(-1);
        this.line0.setLayoutParams(this.layoutParams);
        this.line0.setPadding(2, 5, 1, 5);
        this.line1 = new LinearLayout(this);
        this.line1.setBackgroundColor(-1);
        this.line1.setLayoutParams(this.layoutParams);
        this.line1.setPadding(2, 5, 1, 5);
        this.line2 = new LinearLayout(this);
        this.line2.setBackgroundColor(-1);
        this.line2.setLayoutParams(this.layoutParams);
        this.line2.setPadding(2, 5, 1, 5);
        this.line3 = new LinearLayout(this);
        this.line3.setBackgroundColor(-1);
        this.line3.setLayoutParams(this.layoutParams);
        this.line3.setPadding(2, 5, 1, 5);
        this.line4 = new LinearLayout(this);
        this.line4.setBackgroundColor(-1);
        this.line4.setLayoutParams(this.layoutParams);
        this.line4.setPadding(2, 5, 1, 5);
        this.line5 = new LinearLayout(this);
        this.line5.setBackgroundColor(-1);
        this.line5.setLayoutParams(this.layoutParams);
        this.line5.setPadding(2, 5, 1, 5);
        this.gdtabChecked = new GradientDrawable();
        this.gdtabChecked.setColor(this.ColorBG_Checked);
        this.gdtabChecked.setSize(this.Tab_Width, this.Tab_Height);
        this.gdtabChecked.setStroke(3, this.ColorStroke_Checked);
        this.gdtabUnchecked = new GradientDrawable();
        this.gdtabUnchecked.setSize(this.Tab_Width, this.Tab_Height);
        this.gdtabChecked.setColor(this.unColorBG_Checked);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams4.setMargins(-2, 5, -2, 5);
        this.tablayout = new LinearLayout(this);
        this.tablayout.setOrientation(0);
        this.tab1 = new TextView(this);
        this.tab1.setText("Offset\nPatching");
        this.tab1.setTextColor(Color.parseColor("#ffffff"));
        this.tab1.setTextSize(10.0f);
        this.tab1.setTypeface(Typeface.DEFAULT_BOLD);
        this.tab1.setGravity(17);
        this.tab1.setLayoutParams(layoutParams4);
        this.tab1.setPadding(30, 15, 30, 15);
        this.tab1.setBackground(this.gdtabChecked);
        this.tab2 = new TextView(this);
        this.tab2.setText("Offset\nHooking");
        this.tab2.setTextColor(Color.parseColor("#ffffff"));
        this.tab2.setTextSize(10.0f);
        this.tab2.setTypeface(Typeface.DEFAULT_BOLD);
        this.tab2.setGravity(17);
        this.tab2.setLayoutParams(layoutParams4);
        this.tab2.setPadding(30, 15, 30, 15);
        this.tab2.setBackground(this.gdtabUnchecked);
        this.tab3 = new TextView(this);
        this.tab3.setText("Void\nHooking");
        this.tab3.setTextColor(Color.parseColor("#ffffff"));
        this.tab3.setTextSize(10.0f);
        this.tab3.setTypeface(Typeface.DEFAULT_BOLD);
        this.tab3.setGravity(17);
        this.tab3.setLayoutParams(layoutParams4);
        this.tab3.setPadding(30, 15, 30, 15);
        this.tab3.setBackground(this.gdtabUnchecked);
        this.tab4 = new TextView(this);
        this.tab4.setText("Field Offset\nHooking");
        this.tab4.setTextColor(Color.parseColor("#ffffff"));
        this.tab4.setTextSize(10.0f);
        this.tab4.setTypeface(Typeface.DEFAULT_BOLD);
        this.tab4.setGravity(17);
        this.tab4.setLayoutParams(layoutParams4);
        this.tab4.setPadding(30, 15, 30, 15);
        this.tab4.setBackground(this.gdtabUnchecked);
        this.tab5 = new TextView(this);
        this.tab5.setText("Box\nSettings");
        this.tab5.setTextColor(Color.parseColor("#ffffff"));
        this.tab5.setTextSize(10.0f);
        this.tab5.setTypeface(Typeface.DEFAULT_BOLD);
        this.tab5.setGravity(17);
        this.tab5.setLayoutParams(layoutParams4);
        this.tab5.setPadding(30, 15, 30, 15);
        this.tab5.setBackground(this.gdtabUnchecked);
        this.tab1.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CurrenttabIndex = 1;
                TabLayout(1, view);
            }
        });
        this.tab2.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CurrenttabIndex = 2;
                TabLayout(2, view);
            }
        });
        this.tab3.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CurrenttabIndex = 3;
                TabLayout(3, view);
            }
        });
        this.tab4.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CurrenttabIndex = 4;
                TabLayout(4, view);
            }
        });
        this.tab5.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CurrenttabIndex = 5;
                TabLayout(5, view);
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setPadding(0, 0, 0, 0);
        relativeLayout.setVerticalGravity(17);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(9);
        this.hideBtn = new Button(this);
        this.hideBtn.setLayoutParams(layoutParams5);
        this.hideBtn.setBackgroundColor(0);
        this.hideBtn.setText("SETTINGS");
        this.hideBtn.setTextColor(this.TEXT_COLOR);
        this.hideBtn.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadii(new float[]{0, 0, 30, 30, 0, 0, 10, 10});
        gradientDrawable3.setColor(Color.parseColor("#000000"));
        gradientDrawable3.setStroke(3, -1);
        this.hideBtn.setBackground(gradientDrawable3);
        this.hideBtn.setOnClickListener(new View.OnClickListener() {
            boolean settingsOpen;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    this.settingsOpen = !this.settingsOpen;
                    if (this.settingsOpen) {
                        hideBtn.setText("CLOSE");
                        lin1.setVisibility(8);
                        lin2.setVisibility(0);
                    } else {
                        hideBtn.setText("SETTINGS");
                        lin1.setVisibility(0);
                        lin2.setVisibility(8);
                    }
                } catch (IllegalStateException e) {
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        this.closeBtn = new Button(this);
        this.closeBtn.setLayoutParams(layoutParams6);
        this.closeBtn.setBackgroundColor(0);
        this.closeBtn.setText("MINIMIZE");
        this.closeBtn.setTextColor(this.TEXT_COLOR);
        this.closeBtn.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadii(new float[]{30, 30, 0, 0, 10, 10, 0, 0});
        gradientDrawable4.setColor(Color.parseColor("#000000"));
        gradientDrawable4.setStroke(3, -1);
        this.closeBtn.setBackground(gradientDrawable4);
        this.closeBtn.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mCollapsed.setVisibility(0);
                mCollapsed.setAlpha(ICON_ALPHA);
                mExpanded.setVisibility(8);
            }
        });
        this.params = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 8, -3);
        this.params.gravity = 51;
        this.params.x = 40;
        this.params.y = 120;
        this.params1 = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 8, -3);
        this.params1.gravity = 51;
        this.params1.x = 250;
        this.params1.y = 100;
        this.rootFrame.addView(this.mRootContainer);
        this.mRootContainer.addView(this.mCollapsed);
        this.mRootContainer.addView(this.mExpanded);
        if (IconWebViewData() == null) {
            this.mCollapsed.addView(this.startimage);
        } else {
            this.mCollapsed.addView(webView);
        }
        this.titleText.addView(this.title);
        this.titleText.addView(textView);
        this.mExpanded.addView(this.titleText);
        this.mExpanded.addView(textView2);
        this.linh.addView(linearLayout);
        this.linh.addView(this.scrollh);
        this.tablayout.addView(this.line0);
        this.tablayout.addView(this.tab1);
        this.tablayout.addView(this.line1);
        this.tablayout.addView(this.tab2);
        this.tablayout.addView(this.line2);
        this.tablayout.addView(this.tab3);
        this.tablayout.addView(this.line3);
        this.tablayout.addView(this.tab4);
        this.tablayout.addView(this.line4);
        this.tablayout.addView(this.tab5);
        this.tablayout.addView(this.line5);
        this.scrollh.addView(this.tablayout);
        this.linh.addView(linearLayout2);
        this.scrollView2.addView(this.linh);
        this.scrollView.addView(this.patches);
        this.lin1.addView(this.scrollView2);
        this.lin1.addView(this.scrollView);
        this.mExpanded.addView(this.lin1);
        this.scrollView3.addView(this.mSettings);
        this.lin2.addView(this.scrollView3);
        this.mExpanded.addView(this.lin2);
        relativeLayout.addView(this.hideBtn);
        relativeLayout.addView(this.closeBtn);
        this.mExpanded.addView(relativeLayout);
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.rootFrame, this.params);
        this.mWindowManager.addView(this.floatingbox, this.params1);
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            boolean viewLoaded = false;

            @Override // java.lang.Runnable
            public void run() {
                if (Preferences.loadPref && !isGameLibLoaded() && !stopChecking) {
                    if (!this.viewLoaded) {
                        patches.addView(Category("Save preferences was been enabled. Waiting for game lib to be loaded...\n\nForce load menu may not apply mods instantly. You would need to reactivate them again"));
                        patches.addView(Button(-100, "Force load menu"));
                        this.viewLoaded = true;
                    }
                    handler.postDelayed(this, 600);
                    return;
                }
                patches.removeAllViews();
                featureList(getFeatureList(), patches);
            }
        }, 500);
    }

    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener() {
                    final View collapsedView;
                    final View expandedView;
                    private float initialTouchX;
                    private float initialTouchY;
                    private int initialX;
                    private int initialY;

            {
                this.collapsedView = mCollapsed;
                this.expandedView = mExpanded;
            }

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        switch (motionEvent.getAction()) {
                            case 0:
                                this.initialX = params.x;
                                this.initialY = params.y;
                                this.initialTouchX = motionEvent.getRawX();
                                this.initialTouchY = motionEvent.getRawY();
                                return true;
                            case 1:
                                int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                                int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                                mExpanded.setAlpha(1.0f);
                                mCollapsed.setAlpha(1.0f);
                                if (rawX < 10 && rawY < 10 && isViewCollapsed()) {
                                    try {
                                        this.collapsedView.setVisibility(8);
                                        this.expandedView.setVisibility(0);
                                    } catch (NullPointerException e) {
                                    }
                                }
                                return true;
                            case 2:
                                mExpanded.setAlpha(0.5f);
                                mCollapsed.setAlpha(0.5f);
                                params.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                                params.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                                mWindowManager.updateViewLayout(rootFrame, params);
                                return true;
                            default:
                                return false;
                        }
                    }

        };
    }

    private View.OnTouchListener onTouchedListener() {
        return new View.OnTouchListener() {
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        this.initialX = params1.x;
                        this.initialY = params1.y;
                        this.initialTouchX = motionEvent.getRawX();
                        this.initialTouchY = motionEvent.getRawY();
                        return true;
                    case 1:
                        params1.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                        params1.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                        floatingbox.setAlpha(1.0f);
                        return true;
                    case 2:
                        floatingbox.setAlpha(0.5f);
                        params1.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                        params1.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                        mWindowManager.updateViewLayout(floatingbox, params1);
                        return true;
                    default:
                        return false;
                }
            }

        };
    }

    private void featureList(String[] strArr, LinearLayout linearLayout) {
        int parseInt;
        int i = 0;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            boolean z = false;
            String str = strArr[i2];
            if (str.contains("True_")) {
                z = true;
                str = str.replaceFirst("True_", "");
            }
            LinearLayout linearLayout2 = linearLayout;
            if (str.contains("CollapseAdd_")) {
                linearLayout2 = this.mCollapse;
                str = str.replaceFirst("CollapseAdd_", "");
            }
            String[] split = str.split("_");
            if (TextUtils.isDigitsOnly(split[0]) || split[0].matches("-[0-9]*")) {
                parseInt = Integer.parseInt(split[0]);
                str = str.replaceFirst(new StringBuffer().append(split[0]).append("_").toString(), "");
                i++;
            } else {
                parseInt = i2 - i;
            }
            String[] split2 = str.split("_");
            String str2 = split2[0];
            if (str2.equals("Toggle")) {
                linearLayout2.addView(Switch(parseInt, split2[1], z));
            } else if (str2.equals("SeekBar")) {
                linearLayout2.addView(SeekBar(parseInt, split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3])));
            } else if (str2.equals("Button")) {
                linearLayout2.addView(Button(parseInt, split2[1]));
            } else if (str2.equals("ButtonOnOff")) {
                linearLayout2.addView(ButtonOnOff(parseInt, split2[1], z));
            } else if (str2.equals("Spinner")) {
                linearLayout2.addView(RichTextView(split2[1]));
                linearLayout2.addView(Spinner(parseInt, split2[1], split2[2]));
            } else if (str2.equals("InputText")) {
                linearLayout2.addView(TextField(parseInt, split2[1], false, 0));
            } else if (str2.equals("InputValue")) {
                if (split2.length == 3) {
                    linearLayout2.addView(TextField(parseInt, split2[2], true, Integer.parseInt(split2[1])));
                }
                if (split2.length == 2) {
                    linearLayout2.addView(TextField(parseInt, split2[1], true, 0));
                }
            } else if (str2.equals("CheckBox")) {
                linearLayout2.addView(CheckBox(parseInt, split2[1], z));
            } else if (str2.equals("RadioButton")) {
                linearLayout2.addView(RadioButton(parseInt, split2[1], split2[2]));
            } else if (str2.equals("Collapse")) {
                Collapse(linearLayout2, split2[1]);
                i++;
            } else if (str2.equals("ButtonLink")) {
                i++;
                linearLayout2.addView(ButtonLink(split2[1], split2[2]));
            } else if (str2.equals("Category")) {
                i++;
                linearLayout2.addView(Category(split2[1]));
            } else if (str2.equals("RichTextView")) {
                i++;
                linearLayout2.addView(RichTextView(split2[1]));
            } else if (str2.equals("RichWebView")) {
                i++;
                linearLayout2.addView(RichWebView(split2[1]));
            } else if (str2.equals("Devic")) {
                i++;
                linearLayout2.addView(Devic(split2[1]));
            } else if (str2.equals("ID")) {
                i++;
                linearLayout2.addView(Device(split2[1]));
            }
        }
    }

    private void TabLayout(int i, View view) {
        switch (i) {
            case 1:
                this.scrollView.removeAllViews();
                this.scrollView.addView(this.patches);
                this.tab1.setBackground(this.gdtabChecked);
                this.tab2.setBackground(this.gdtabUnchecked);
                this.tab3.setBackground(this.gdtabUnchecked);
                this.tab4.setBackground(this.gdtabUnchecked);
                this.tab5.setBackground(this.gdtabUnchecked);
                break;
            case 2:
                this.scrollView.removeAllViews();
                this.scrollView.addView(this.mVisualsList);
                this.scrollView.scrollTo(0, 0);
                this.tab1.setBackground(this.gdtabUnchecked);
                this.tab2.setBackground(this.gdtabChecked);
                this.tab3.setBackground(this.gdtabUnchecked);
                this.tab4.setBackground(this.gdtabUnchecked);
                this.tab5.setBackground(this.gdtabUnchecked);
                break;
            case 3:
                this.scrollView.removeAllViews();
                this.scrollView.addView(this.mVisualsSettingsList);
                this.scrollView.scrollTo(0, 0);
                this.tab1.setBackground(this.gdtabUnchecked);
                this.tab2.setBackground(this.gdtabUnchecked);
                this.tab3.setBackground(this.gdtabChecked);
                this.tab4.setBackground(this.gdtabUnchecked);
                this.tab5.setBackground(this.gdtabUnchecked);
                break;
            case 4:
                this.scrollView.removeAllViews();
                this.scrollView.addView(this.mOtherList);
                this.scrollView.scrollTo(0, 0);
                this.tab1.setBackground(this.gdtabUnchecked);
                this.tab2.setBackground(this.gdtabUnchecked);
                this.tab3.setBackground(this.gdtabUnchecked);
                this.tab4.setBackground(this.gdtabChecked);
                this.tab5.setBackground(this.gdtabUnchecked);
                break;
            case 5:
                this.scrollView.removeAllViews();
                this.scrollView.addView(this.mbox);
                this.scrollView.scrollTo(0, 0);
                this.tab1.setBackground(this.gdtabUnchecked);
                this.tab2.setBackground(this.gdtabUnchecked);
                this.tab3.setBackground(this.gdtabUnchecked);
                this.tab4.setBackground(this.gdtabUnchecked);
                this.tab5.setBackground(this.gdtabChecked);
                break;
        }
    }

    private View Switch(int i, final String str, boolean z) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadii(new float[]{0, 0, 10, 10, 0, 0, 10, 10});
        gradientDrawable.setStroke(4, Color.parseColor("#ffffff"));
        TextView textView = new TextView(this);
        textView.setText("✯");
        textView.setTextColor(this.TEXT_COLOR);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setSize(dp(20), dp(20));
        gradientDrawable2.setShape(1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setSize(dp(45), dp(20));
        gradientDrawable3.setCornerRadius(100);
        if (z) {
            gradientDrawable2.setStroke(3, Color.parseColor("#FFFFFF"));
            gradientDrawable2.setColor(-16777216);
            gradientDrawable3.setStroke(3, Color.parseColor("#FFFFFF"));
            gradientDrawable3.setColor(-16777216);
        } else {
            gradientDrawable2.setStroke(3, -16777216);
            gradientDrawable2.setColor(Color.parseColor("#C5FFFFFF"));
            gradientDrawable3.setStroke(3, -16777216);
            gradientDrawable3.setColor(Color.parseColor("#C5FFFFFF"));
        }
        final Switch r13 = new Switch(this);
        r13.setText(str);
        r13.setTextColor(this.TEXT_COLOR_2);
        r13.setPadding(10, 10, 20, 10);
        r13.setThumbDrawable(gradientDrawable2);
        r13.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r13.setTrackDrawable(gradientDrawable3);
        r13.setChecked(Preferences.loadPrefBool(str, i, z));
        final int featNum = i;
        final GradientDrawable GD_THUMB = gradientDrawable2;
        final GradientDrawable GD_TRACK = gradientDrawable3;
        r13.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Preferences.changeFeatureBool(str, featNum, z);
                if (z) {
                    GD_THUMB.setStroke(3, Color.parseColor("#FFFFFF"));
                    GD_THUMB.setColor(-16777216);
                    GD_TRACK.setStroke(3, Color.parseColor("#FFFFFF"));
                    GD_TRACK.setColor(-16777216);
                } else {
                    GD_THUMB.setStroke(3, -16777216);
                    GD_THUMB.setColor(Color.parseColor("#C5FFFFFF"));
                    GD_TRACK.setStroke(3, -16777216);
                    GD_TRACK.setColor(Color.parseColor("#C5FFFFFF"));
                }
                switch (featNum) {
                    case -3:
                        if (z) {
                            final AlertDialog create = new AlertDialog.Builder(getApplicationContext(), 2).create();
                            if (Build.VERSION.SDK_INT >= 19) {
                                ((Window) Objects.requireNonNull(create.getWindow())).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                            }
                            create.setMessage("Enable Storage Permission?");
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(Color.parseColor("#000000"));
                            gradientDrawable.setStroke(3, -1);
                            gradientDrawable.setCornerRadius(5);
                            LinearLayout linearLayout = new LinearLayout(getApplicationContext());
                            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(dp(7000), dp(200)));
                            linearLayout.setPadding(5, 5, 5, 5);
                            linearLayout.setOrientation(1);
                            linearLayout.setBackground(gradientDrawable);
                            create.setButton("YES", new DialogInterface.OnClickListener() {
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    try {
                                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                        intent.setData(Uri.fromParts("package", getPackageName(), (String) null));
                                        intent.setFlags(268435456);
                                        startActivity(intent);
                                    } catch (Exception e) {
                                        Toast.makeText(getApplicationContext(), e.toString(), 1).show();
                                    }
                                }
                            });
                            create.setButton2("NO", new DialogInterface.OnClickListener() {
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    r13.setChecked(false);
                                    create.dismiss();
                                }
                            });
                            create.setView(linearLayout);
                            create.show();
                            break;
                        }
                        break;
                    case -2:
                        if (z) {
                            vipdata = true;
                            break;
                        } else {
                            vipdata = false;
                            break;
                        }
                    case -1:
                        Preferences.with(r13.getContext()).writeBoolean(-1, z);
                        if (!z) {
                            Preferences.with(r13.getContext()).clear();
                            break;
                        }
                        break;
                    case 7:
                        if (z) {
                            r13.setText("Select Bool -> true");
                            break;
                        } else {
                            r13.setText("Select Bool -> false");
                            break;
                        }
                    case 16:
                        if (z) {
                            r13.setText("Select Bool -> true");
                            break;
                        } else {
                            r13.setText("Select Bool -> false");
                            break;
                        }
                    case 28:
                        if (z) {
                            r13.setText("Select Bool -> true");
                            break;
                        } else {
                            r13.setText("Select Bool -> false");
                            break;
                        }
                    case 50:
                        if (z) {
                            mWindowManager.addView(floatingbox, params1);
                            break;
                        } else {
                            mWindowManager.removeView(floatingbox);
                            break;
                        }
                    case 60:
                        if (z) {
                            BOX_ALPHA = 10.0f;
                            break;
                        } else {
                            BOX_ALPHA = 20.0f;
                            break;
                        }
                    case 70:
                        if (z) {
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setColor(MENU_BG_COLOR);
                            gradientDrawable2.setSize(100, 50);
                            gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                            gradientDrawable2.setStroke(2, Color.parseColor("#FFFFFF"));
                            gradientDrawable2.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
                            floatingbox.setElevation(0.0f);
                            floatingbox.setBackground(gradientDrawable2);
                            break;
                        } else {
                            GradientDrawable gradientDrawable3 = new GradientDrawable();
                            gradientDrawable3.setColor(MENU_BG_COLOR);
                            gradientDrawable3.setSize(BOX_WIDTH, BOX_HEIGHT);
                            gradientDrawable3.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                            gradientDrawable3.setStroke(2, Color.parseColor("#FFFFFF"));
                            gradientDrawable3.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
                            floatingbox.setElevation(0.0f);
                            floatingbox.setBackground(gradientDrawable3);
                            break;
                        }
                    case 80:
                        if (z) {
                            GradientDrawable gradientDrawable4 = new GradientDrawable();
                            gradientDrawable4.setColor(MENU_BG_COLOR);
                            gradientDrawable4.setSize(300, 200);
                            gradientDrawable4.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                            gradientDrawable4.setStroke(2, Color.parseColor("#FFFFFF"));
                            gradientDrawable4.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
                            floatingbox.setElevation(0.0f);
                            floatingbox.setBackground(gradientDrawable4);
                            break;
                        } else {
                            GradientDrawable gradientDrawable5 = new GradientDrawable();
                            gradientDrawable5.setColor(MENU_BG_COLOR);
                            gradientDrawable5.setSize(BOX_WIDTH, BOX_HEIGHT);
                            gradientDrawable5.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                            gradientDrawable5.setStroke(2, Color.parseColor("#FFFFFF"));
                            gradientDrawable5.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
                            floatingbox.setElevation(0.0f);
                            floatingbox.setBackground(gradientDrawable5);
                            break;
                        }
                }
            }
        });
        linearLayout.addView(r13);
        return linearLayout;
    }

    private View SeekBar(int i, String str, int i2, int i3) {
        int loadPrefInt = Preferences.loadPrefInt(str, i);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(10, 5, 0, 5);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        final TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(" -> <font color='").toString()).append("#FFFFFF").toString()).append("'>").toString()).append("DEFAULT").toString()));
        textView.setTextColor(this.TEXT_COLOR_2);
        SeekBar seekBar = new SeekBar(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setStroke(dp(2), Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadius(15.0f);
        gradientDrawable.setSize(dp(20), dp(20));
        seekBar.setThumb(gradientDrawable);
        seekBar.getProgressDrawable().setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
        seekBar.setPadding(25, 10, 35, 10);
        seekBar.setMax(i3);
        if (Build.VERSION.SDK_INT >= 26) {
            seekBar.setMin(i2);
        }
        seekBar.setProgress(loadPrefInt == 0 ? i2 : loadPrefInt);
        final int min = i2;
        final String featName = str;
        final int featNum = i;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int i2;
                seekBar.setProgress(i < min ? min : i);
                String str = featName;
                int i3 = featNum;
                if (i < min) {
                    i2 = min;
                } else {
                    i2 = i;
                }
                Preferences.changeFeatureInt(str, i3, i2);
                if (i == 0) {
                    textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> <font color='").toString()).append("'>").toString()).append("DEFAULT").toString()));
                } else {
                    textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> <font color='").toString()).append("'>").toString()).append(i < min ? min : i).toString()).append("x").toString()));
                }
                switch (featNum) {
                    case -500:
                        MENU_HEIGHT = ((i + 20) * 2) + 50;
                        ICON_ALPHA = (i + 1) / 10.0f;
                        if (i == 8) {
                            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> ").toString()).append((i + 1) * 10).toString()).append("% [DEFAULT]").toString()));
                            break;
                        } else {
                            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> ").toString()).append((i + 1) * 10).toString()).append("%").toString()));
                            break;
                        }
                    case -400:
                        startimage.getLayoutParams().height = ((i + 10) * 2) + 50;
                        startimage.getLayoutParams().width = ((i + 10) * 2) + 50;
                        if (i == 18) {
                            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> ").toString()).append(i + 10).toString()).append("% [DEFAULT]").toString()));
                            break;
                        } else {
                            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(featName).append(" -> ").toString()).append(i + 10).toString()).append("%").toString()));
                            break;
                        }
                }
            }
        });
        linearLayout.addView(textView);
        linearLayout.addView(seekBar);
        return linearLayout;
    }

    private View Button(final int i, final String str) {
        Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(7, 5, 7, 5);
        button.setLayoutParams(layoutParams);
        button.setTextColor(this.TEXT_COLOR_2);
        button.setAllCaps(false);
        button.setText(Html.fromHtml(str));
        button.setBackgroundColor(this.BTN_COLOR);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{30, 30, 0, 0, 30, 30, 0, 0});
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setStroke(3, -1);
        button.setBackground(gradientDrawable);
        button.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                switch (i) {
                    case -100:
                        stopChecking = true;
                        break;
                    case -7:
                        System.exit(1);
                        break;
                    case -5:
                        try {
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.SEND");
                            intent.putExtra("android.intent.extra.TEXT", "Hi Guys, I have the offset tester of gamer killshot\nDownload Link: https://t.me/gamerkillshotchannel");
                            intent.setType("text/plain");
                            intent.setFlags(268435456);
                            Intent.createChooser(intent, "Share via");
                            startActivity(intent);
                            break;
                        } catch (Exception e) {
                            Toast.makeText(getApplicationContext(), e.toString(), 0).show();
                            break;
                        }
                    case 90:
                        frameCount = 0;
                        break;
                    case 100:
                        frameCount = frameCount + 1;
                        break;
                }
                Preferences.changeFeatureInt(str, i, 0);
            }
        });
        return button;
    }

    private View ButtonLink(String str, final String str2) {
        Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(7, 5, 7, 5);
        button.setLayoutParams(layoutParams);
        button.setAllCaps(false);
        button.setTextColor(this.TEXT_COLOR_2);
        button.setText(Html.fromHtml(str));
        button.setBackgroundColor(this.BTN_COLOR);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{30, 30, 0, 0, 30, 30, 0, 0});
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setStroke(3, -1);
        button.setBackground(gradientDrawable);
        button.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.setData(Uri.parse(str2));
                startActivity(intent);
            }
        });
        return button;
    }

    private View ButtonOnOff(final int i, String str, boolean z) {
        boolean z2;
        final Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(7, 5, 7, 5);
        button.setLayoutParams(layoutParams);
        button.setTextColor(this.TEXT_COLOR_2);
        button.setAllCaps(false);
        final String replace = str.replace("OnOff_", "");
        if (Preferences.loadPrefBool(str, i, z)) {
            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": ON").toString()));
            button.setBackgroundColor(this.BtnON);
            z2 = false;
        } else {
            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": OFF").toString()));
            button.setBackgroundColor(this.BtnOFF);
            z2 = true;
        }
        button.setOnClickListener(new View.OnClickListener() {
                    boolean isOn;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Preferences.changeFeatureBool(replace, i, this.isOn);
                        if (this.isOn) {
                            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": ON").toString()));
                            button.setBackgroundColor(BtnON);
                            this.isOn = false;
                        } else {
                            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": OFF").toString()));
                            button.setBackgroundColor(BtnOFF);
                            this.isOn = true;
                        }
                    }
        });
        return button;
    }

    private View Spinner(int i, String str, String str2) {
        Log.d(TAG, new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("spinner ").append(i).toString()).append(" ").toString()).append(str).toString()).append(" ").toString()).append(str2).toString());
        LinkedList linkedList = new LinkedList(Arrays.asList(str2.split(",")));
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(7, 2, 7, 5);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(this.BTN_COLOR);
        linearLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{30, 30, 0, 0, 30, 30, 0, 0});
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setStroke(3, -1);
        linearLayout.setBackground(gradientDrawable);
        final Spinner spinner = new Spinner(this, 1);
        spinner.setLayoutParams(layoutParams);
        spinner.getBackground().setColorFilter(1, PorterDuff.Mode.SRC_ATOP);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, linkedList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setSelection(Preferences.loadPrefInt(str, i));
        final int featNum = i;
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                Preferences.changeFeatureInt(spinner.getSelectedItem().toString(), featNum, i);
                ((TextView) adapterView.getChildAt(0)).setTextColor(TEXT_COLOR_2);
            }
        });
        linearLayout.addView(spinner);
        return linearLayout;
    }

    private View TextField(int i, final String str, boolean z, final int i2) {
        final EditTextString editTextString = new EditTextString();
        final EditTextNum editTextNum = new EditTextNum();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(20, 10, 15, 10);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setPadding(20, 10, 10, 10);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(5, -1);
        gradientDrawable.setCornerRadii(new float[]{30.0f, 30.0f, 0.0f, 0.0f, 30.0f, 30.0f, 0.0f, 0.0f});
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this);
        textView.setTextColor(-1);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setGravity(3);
        textView.setPadding(10, 0, 0, 5);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        final TextView textView2 = new TextView(this);
        textView2.setText("-> ");
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setGravity(3);
        textView2.setPadding(10, 0, 0, 5);
        final ImageView imageView = new ImageView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(30), dp(30));
        layoutParams2.gravity = 80;
        imageView.setLayoutParams(layoutParams2);
        imageView.setPadding(dp(4), dp(4), dp(4), dp(4));
        final byte[] decode = Base64.decode(Eyeopen(), 0);
        final byte[] decode2 = Base64.decode(Eyeclose(), 0);
        imageView.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        imageView.setOnClickListener(new View.OnClickListener() {
            boolean settingsOpens;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    this.settingsOpens = !this.settingsOpens;
                    if (this.settingsOpens) {
                        imageView.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
                        textView2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        imageView.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
                        textView2.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    }
                } catch (IllegalStateException e) {
                }
            }
        });
        Button button = new Button(this);
        if (z) {
            int loadPrefInt = Preferences.loadPrefInt(str, i);
            editTextNum.setNum(loadPrefInt == 0 ? 1 : loadPrefInt);
            textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("-> <font color='").append(this.NumberTxtColor).toString()).append("'>").toString()).append("DEFAULT").toString()).append("</font>").toString()));
        } else {
            String loadPrefString = Preferences.loadPrefString(str, i);
            editTextString.setString(loadPrefString == "" ? "" : loadPrefString);
            textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("-> <font color='").append(this.NumberTxtColor).toString()).append("'>").toString()).append("DEFAULT").toString()).append("</font>").toString()));
        }
        button.setAllCaps(false);
        button.setText("ENTER");
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-16777216);
        gradientDrawable2.setCornerRadii(new float[]{30.0f, 30.0f, 0.0f, 0.0f, 30.0f, 30.0f, 0.0f, 0.0f});
        gradientDrawable2.setStroke(3, -1);
        button.setBackground(gradientDrawable2);
        button.setTextColor(-1);
        final boolean numOnly = z;
        final TextView capturedTextView2 = textView2;
        final int featNum = i;
        button.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (vipdata) {
                    final AlertDialog create = new AlertDialog.Builder(getApplicationContext(), 2).create();
                    if (Build.VERSION.SDK_INT >= 19) {
                        ((Window) Objects.requireNonNull(create.getWindow())).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                    }
                    create.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override // android.content.DialogInterface.OnCancelListener
                        public void onCancel(DialogInterface dialogInterface) {
                                            ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE)).toggleSoftInput(1, 0);
                        }
                    });
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(Color.parseColor("#000000"));
                    gradientDrawable.setStroke(3, -1);
                    gradientDrawable.setCornerRadius(10);
                    gradientDrawable.setSize(50, 20);
                    gradientDrawable.setCornerRadii(new float[]{0, 0, 0, 0, 0, 0, 0, 0});
                    LinearLayout linearLayout = new LinearLayout(getApplicationContext());
                    linearLayout.setLayoutParams(new LinearLayout.LayoutParams(dp(7000), dp(200)));
                    linearLayout.setPadding(3, 3, 3, 3);
                    linearLayout.setOrientation(1);
                    linearLayout.setBackground(gradientDrawable);
                    TextView textView = new TextView(getApplicationContext());
                    textView.setGravity(17);
                    textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<u>").append(str).toString()).append("</u>").toString()));
                    textView.setTextColor(-1);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                    textView.setTextSize(20.0f);
                    TextView textView2 = new TextView(getApplicationContext());
                    textView2.setText("Tap \"SET VALUE\" to apply changes || Tap outside to cancel");
                    if (i2 != 0) {
                        textView2.setText(new StringBuffer().append("Tap \"SET VALUE\"to apply changes || Tap outside to cancel\nMax value: ").append(i2).toString());
                    }
                    textView2.setTextColor(-1);
                    final EditText editText = new EditText(getApplicationContext());
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.parseColor("#000000"));
                    gradientDrawable2.setStroke(1, -1);
                    gradientDrawable2.setCornerRadii(new float[]{120, 120, 120, 120, 120, 120, 120, 120});
                    editText.setBackgroundDrawable(gradientDrawable2);
                    editText.setTextColor(-1);
                    if (numOnly) {
                        editText.setInputType(2);
                        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789-"));
                        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
                        editText.setHint("WRITE VALUE");
                    } else {
                        editText.setText("WRITE TEXT");
                        editText.setText(editTextString.getString());
                    }
                    editText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override // android.view.View.OnFocusChangeListener
                        public void onFocusChange(View view, boolean z) {
                                            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                            if (z) {
                                inputMethodManager.toggleSoftInput(2, 1);
                            } else {
                                inputMethodManager.toggleSoftInput(1, 0);
                            }
                        }
                    });
                    editText.requestFocus();
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setStroke(1, -1);
                    gradientDrawable3.setColor(-16777216);
                    gradientDrawable3.setCornerRadii(new float[]{40, 40, 0, 0, 40, 40, 0, 0});
                    Button button = new Button(getApplicationContext());
                    button.setTextColor(-1);
                    button.setText("SET VALUE");
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    layoutParams.setMargins(7, 5, 7, 5);
                    button.setLayoutParams(layoutParams);
                    button.setBackgroundDrawable(gradientDrawable3);
                    button.setOnClickListener(new View.OnClickListener() {
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            int i;
                            if (numOnly) {
                                try {
                                    i = Integer.parseInt(TextUtils.isEmpty(editText.getText().toString()) ? "0" : editText.getText().toString());
                                    if (i2 != 0 && i >= i2) {
                                        i = i2;
                                    }
                                } catch (NumberFormatException e) {
                                    i = 2147483640;
                                }
                                editTextNum.setNum(i);
                                capturedTextView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("-> <font color='").append(NumberTxtColor).toString()).append("'>").toString()).append(i).toString()).append("</font>").toString()));
                                create.dismiss();
                                Preferences.changeFeatureInt(str, featNum, i);
                            } else {
                                String editable = editText.getText().toString();
                                editTextString.setString(editText.getText().toString());
                                capturedTextView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("-> <font color='").append(NumberTxtColor).toString()).append("'>").toString()).append(editable).toString()).append("</font>").toString()));
                                create.dismiss();
                                Preferences.changeFeatureString(str, featNum, editable);
                            }
                            editText.setFocusable(false);
                        }
                    });
                    linearLayout.addView(textView);
                    linearLayout.addView(textView2);
                    linearLayout.addView(editText);
                    linearLayout.addView(button);
                    create.setView(linearLayout);
                    create.show();
                    return;
                }
                final AlertDialog create2 = new AlertDialog.Builder(getApplicationContext(), 2).create();
                if (Build.VERSION.SDK_INT >= 19) {
                    ((Window) Objects.requireNonNull(create2.getWindow())).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                }
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setColor(Color.parseColor("#000000"));
                gradientDrawable4.setStroke(4, -1);
                LinearLayout linearLayout2 = new LinearLayout(getApplicationContext());
                linearLayout2.setPadding(5, 5, 5, 5);
                linearLayout2.setOrientation(1);
                linearLayout2.setBackground(gradientDrawable4);
                LinearLayout linearLayout3 = new LinearLayout(getApplicationContext());
                linearLayout3.setPadding(5, 5, 5, 5);
                linearLayout3.setOrientation(1);
                TextView textView3 = new TextView(getApplicationContext());
                textView3.setText(Html.fromHtml("<u>Unlock Menu</u>"));
                textView3.setTextColor(-1);
                textView3.setTextSize(20);
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
                textView3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                TextView textView4 = new TextView(getApplicationContext());
                textView4.setTextSize(15.0f);
                textView4.setText("");
                TextView textView5 = new TextView(getApplicationContext());
                textView5.setText(Html.fromHtml("This menu feature is for vip users only please get vip to unlock all features.<br>Tap on <u>unlock menu</u> to message me on how to unlock it<br><br><br>"));
                textView5.setTextColor(-1);
                textView5.setTextIsSelectable(true);
                Button button2 = new Button(getApplicationContext());
                button2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                button2.setBackgroundColor(0);
                button2.setText("CLOSE");
                button2.setTextColor(-1);
                button2.setOnClickListener(new View.OnClickListener() {
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        create2.dismiss();
                    }
                });
                Button button3 = new Button(getApplicationContext());
                button3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                button3.setBackgroundColor(0);
                button3.setText("Unock Menu");
                button3.setTextColor(-1);
                button3.setOnClickListener(new View.OnClickListener() {
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setFlags(268435456);
                        intent.setData(Uri.parse(url1));
                        startActivity(intent);
                    }
                });
                GradientDrawable gradientDrawable5 = new GradientDrawable();
                gradientDrawable5.setColor(-16777216);
                gradientDrawable5.setStroke(4, -1);
                gradientDrawable5.setCornerRadii(new float[]{30.0f, 30.0f, 0.0f, 0.0f, 30.0f, 30.0f, 0.0f, 0.0f});
                button2.setBackgroundDrawable(gradientDrawable5);
                button3.setBackgroundDrawable(gradientDrawable5);
                linearLayout2.addView(textView3);
                linearLayout3.addView(textView5);
                linearLayout2.addView(linearLayout3);
                linearLayout2.addView(button3);
                linearLayout2.addView(textView4);
                linearLayout2.addView(button2);
                create2.setView(linearLayout2);
                create2.show();
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        layoutParams3.gravity = 8388611;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setLayoutParams(layoutParams3);
        linearLayout4.setGravity(8388611);
        linearLayout2.addView(textView);
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3);
        linearLayout4.addView(linearLayout2);
        linearLayout.addView(linearLayout4);
        linearLayout.addView(imageView);
        linearLayout.addView(button);
        return linearLayout;
    }

    private View CheckBox(final int i, final String str, boolean z) {
        final CheckBox checkBox = new CheckBox(this);
        checkBox.setText(str);
        checkBox.setTextColor(this.TEXT_COLOR_2);
        if (Build.VERSION.SDK_INT >= 21) {
            checkBox.setButtonTintList(ColorStateList.valueOf(this.CheckBoxColor));
        }
        checkBox.setChecked(Preferences.loadPrefBool(str, i, z));
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (checkBox.isChecked()) {
                    Preferences.changeFeatureBool(str, i, z);
                } else {
                    Preferences.changeFeatureBool(str, i, z);
                }
            }
        });
        return checkBox;
    }

    private View RadioButton(final int i, final String str, String str2) {
        LinkedList linkedList = new LinkedList(Arrays.asList(str2.split(",")));
        final TextView textView = new TextView(this);
        textView.setText(new StringBuffer().append(str).append(":").toString());
        textView.setTextColor(this.TEXT_COLOR_2);
        final RadioGroup radioGroup = new RadioGroup(this);
        radioGroup.setPadding(10, 5, 10, 5);
        radioGroup.setOrientation(1);
        radioGroup.addView(textView);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{30, 30, 30, 30, 30, 30, 30, 30});
        gradientDrawable.setStroke(3, -1);
        radioGroup.setBackground(gradientDrawable);
        for (int i2 = 0; i2 < linkedList.size(); i2++) {
            final RadioButton radioButton = new RadioButton(this);
            final String radioName = (String) linkedList.get(i2);
            View.OnClickListener radioClickListener = new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(NumberTxtColor).toString()).append("'>").toString()).append(radioName).toString()));
                    Preferences.changeFeatureInt(str, i, radioGroup.indexOfChild(radioButton));
                }

            };
            System.out.println((String) linkedList.get(i2));
            radioButton.setText((String) linkedList.get(i2));
            radioButton.setTextColor(-3355444);
            if (Build.VERSION.SDK_INT >= 21) {
                radioButton.setButtonTintList(ColorStateList.valueOf(this.RadioColor));
            }
            radioButton.setOnClickListener(radioClickListener);
            radioGroup.addView(radioButton);
        }
        int loadPrefInt = Preferences.loadPrefInt(str, i);
        if (loadPrefInt > 0) {
            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.NumberTxtColor).toString()).append("'>").toString()).append((String) linkedList.get(loadPrefInt - 1)).toString()));
            ((RadioButton) radioGroup.getChildAt(loadPrefInt)).setChecked(true);
        }
        return radioGroup;
    }

    private void Collapse(LinearLayout linearLayout, final String str) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 5, 0, 0);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setVerticalGravity(16);
        linearLayout2.setOrientation(1);
        final LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setVerticalGravity(16);
        linearLayout3.setPadding(0, 5, 0, 5);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackgroundColor(Color.parseColor("#00000000"));
        linearLayout3.setVisibility(8);
        this.mCollapse = linearLayout3;
        final TextView textView = new TextView(this);
        textView.setBackgroundColor(this.CategoryBG);
        textView.setText(new StringBuffer().append(new StringBuffer().append("▽ ").append(str).toString()).append(" ▽").toString());
        textView.setGravity(17);
        textView.setTextColor(this.TEXT_COLOR_3);
        textView.setTypeface((Typeface) null, 1);
        textView.setPadding(0, 10, 0, 10);
        textView.setOnClickListener(new View.OnClickListener() {
            boolean isChecked;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean z = !this.isChecked;
                this.isChecked = z;
                if (z) {
                    linearLayout3.setVisibility(0);
                    textView.setText(new StringBuffer().append(new StringBuffer().append("△ ").append(str).toString()).append(" △").toString());
                } else {
                    linearLayout3.setVisibility(8);
                    textView.setText(new StringBuffer().append(new StringBuffer().append("▽ ").append(str).toString()).append(" ▽").toString());
                }
            }
        });
        linearLayout2.addView(textView);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
    }

    private View Category(String str) {
        TextView textView = new TextView(this);
        textView.setBackgroundColor(this.CategoryBG);
        textView.setText(Html.fromHtml(str));
        textView.setGravity(17);
        textView.setTextColor(this.TEXT_COLOR_3);
        textView.setTypeface((Typeface) null, 1);
        textView.setPadding(0, 2, 0, 2);
        return textView;
    }

    private View RichTextView(String str) {
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(str));
        textView.setTextColor(this.TEXT_COLOR_2);
        textView.setPadding(10, 5, 10, 5);
        return textView;
    }

    private View RichWebView(String str) {
        WebView webView = new WebView(this);
        webView.loadData(str, "text/html", "utf-8");
        webView.setBackgroundColor(0);
        webView.setPadding(0, 5, 0, 5);
        return webView;
    }

    private View Devic(String str) {
        TextView textView = new TextView(this);
        String str2 = Build.MODEL;
        String str3 = Build.BRAND;
        String str4 = Build.VERSION.SDK;
        String str5 = Build.CPU_ABI;
        String str6 = Build.ID;
        textView.setText(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(" • Model-> ").append(str2).toString()).append("\n • Device-> ").toString()).append(str3).toString()).append("\n • API -> ").toString()).append(str4).toString()).append("\n • UUID-> ").toString()).append(Settings.Secure.getString(getContentResolver(), "android_id")).toString()).append("\n\n • Packeg Name -> Killshot.Testers").toString()).append("\n • Architecture -> ").toString()).append(str5).toString()).append("\n • Phone name -> ").toString()).append(str6).toString()).append("\n • Serial number -> ").toString()).append(Build.SERIAL).toString());
        textView.setTextColor(this.TEXT_COLOR_2);
        textView.setTextIsSelectable(true);
        textView.setPadding(4, 2, 4, 2);
        return textView;
    }

    private View Device(String str) {
        final TextView textView = new TextView(this);
        textView.setText(new StringBuffer().append("Your User ID -> YY").append(Base64.encodeToString(Build.DISPLAY.getBytes(), 0)).toString());
        textView.setTextIsSelectable(true);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Toast.makeText(view.getContext(), "COPIED TO CLIPBOARD", 1).show();
                Context applicationContext = getApplicationContext();
                getApplicationContext();
                ((ClipboardManager) applicationContext.getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("Copied", textView.getText().toString()));
            }
        });
        textView.setTextColor(this.TEXT_COLOR_2);
        textView.setPadding(4, 2, 4, 2);
        return textView;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    private boolean isViewCollapsed() {
        return this.rootFrame == null || this.mCollapsed.getVisibility() == 0;
    }

    private int convertDipToPixels(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int dp(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    private boolean isNotInGame() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance != 100;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (this.rootFrame != null) {
            this.mWindowManager.removeView(this.rootFrame);
            this.mWindowManager.removeView(this.floatingbox);
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        stopSelf();
    }

    private void Thread() {
        if (this.rootFrame != null) {
            if (!isNotInGame()) {
                this.rootFrame.setVisibility(0);
            } else {
                this.rootFrame.setVisibility(0);
            }
        }
    }

    private class EditTextString {
        private String text;

        public void setString(String str) {
            this.text = str;
        }

        public String getString() {
            return this.text;
        }
    }

    private class EditTextNum {
        private int val;

        public void setNum(int i) {
            this.val = i;
        }

        public int getNum() {
            return this.val;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return (IBinder) null;
    }
}
