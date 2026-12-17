package Killshot.Testers;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

public class MainActivity extends Activity {
    public String GameActivity = "com.unity3d.player.UnityPlayerActivity";
    public boolean hasLaunched = false;
    LinearLayout linear;

    static {
        System.loadLibrary("GamerKillshot");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        LinearLayout[] linearLayoutArr = {(LinearLayout) findViewById(R.id.layout1), (LinearLayout) findViewById(R.id.layout2), (LinearLayout) findViewById(R.id.layout3), (LinearLayout) findViewById(R.id.layout4)};
        for (int i = 0; i < 4; i++) {
            TextView textView = (TextView) linearLayoutArr[i].findViewById(R.id.subtitle);
            TextView textView2 = (TextView) linearLayoutArr[i].findViewById(R.id.textheading);
            final TextView textView3 = (TextView) linearLayoutArr[i].findViewById(R.id.textcode);
            final TextView textView4 = (TextView) linearLayoutArr[i].findViewById(R.id.btncopy);
            switch (i) {
                case 0:
                    textView.setText("1. System Floating Window Permission (Add the below code in AndroidManifest.xml)");
                    textView2.setText("Floating Permission");
                    textView3.setText("<uses-permission android:name=\"android.permission.SYSTEM_ALERT_WINDOW\"/>");
                    break;
                case 1:
                    textView.setText("2. Write External Storage Permission (Add the below code in AndroidManifest.xml)");
                    textView2.setText("Storage Permission");
                    textView3.setText("<uses-permission android:name=\"android.permission.WRITE_EXTERNAL_STORAGE\"/>");
                    break;
                case 2:
                    textView.setText("3. Service of Mod Menu (Add the below code above the end of </application> tag in AndroidManifest.xml)");
                    textView2.setText("Service Permission");
                    textView3.setText("<service\nandroid:name=\"Killshot.Testers.launcher.FloatingModMenuService\"\nandroid:enabled=\"true\"\nandroid:exported=\"false\"\nandroid:stopWithTask=\"true\">\n</service>");
                    break;
                case 3:
                    textView.setText("4. Mainactivity of Game (Search \"onCreate\" methods (Don't use quotes \" \") then paste the below code inside the onCreate method)");
                    textView2.setText("MainActivity Text");
                    textView3.setText("invoke-static {p0}, LKillshot/Testers/MainActivity;->Start(Landroid/content/Context;)V");
                    break;
            }
            textView4.setOnClickListener(new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText((CharSequence) null, textView3.getText()));
                    textView4.setText("✓ Copied!");
                    new Handler().postDelayed(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            textView4.setText("❏ Copy Code");
                        }
                    }, 2000);
                    Toast.makeText(MainActivity.this, "Text Copied To ClipBoard".toString(), 0).show();
                }
            });
        }
        Start(this);
        if (!this.hasLaunched) {
            try {
                startActivity(new Intent(this, Class.forName(this.GameActivity)));
                this.hasLaunched = true;
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    private GradientDrawable gdnew(int i, int i2, int i3, int i4, int i5) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{i2, i2, i3, i3, i4, i4, i5, i5});
        return gradientDrawable;
    }

    public static void Start(final Context context) {
        String format = new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
        Log.d("timeStamp", format);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2027, 12, 1);
        gregorianCalendar.add(7, 0);
        if (Integer.parseInt(format) >= Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(gregorianCalendar.getTime()))) {
            final AlertDialog create = new AlertDialog.Builder(context.getApplicationContext(), 2).create();
            if (Build.VERSION.SDK_INT >= 19) {
                ((Window) Objects.requireNonNull(create.getWindow())).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#000000"));
            gradientDrawable.setStroke(4, -1);
            LinearLayout linearLayout = new LinearLayout(context.getApplicationContext());
            linearLayout.setPadding(5, 5, 5, 5);
            linearLayout.setOrientation(1);
            linearLayout.setBackground(gradientDrawable);
            LinearLayout linearLayout2 = new LinearLayout(context.getApplicationContext());
            linearLayout2.setPadding(5, 5, 5, 5);
            linearLayout2.setOrientation(1);
            TextView textView = new TextView(context.getApplicationContext());
            textView.setText(Html.fromHtml("<u>Expired Menu</u>"));
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setTextSize(20);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            TextView textView2 = new TextView(context.getApplicationContext());
            textView2.setTextSize(15.0f);
            textView2.setText("");
            TextView textView3 = new TextView(context.getApplicationContext());
            textView3.setText(Html.fromHtml("This Menu has reached or passed it expring date on the <u>2023 DECEMBER 01</u> please download the updated version in my telegram channel<br>Tap on <b>Update Application</b> to update it or copy the link here <u>https://t.me/gamerkillshotchannel</u>"));
            textView3.setTextColor(-1);
            textView3.setTextIsSelectable(true);
            Button button = new Button(context.getApplicationContext());
            button.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            button.setBackgroundColor(0);
            button.setText("Exit Application");
            button.setTextColor(-1);
            button.setOnClickListener(new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    create.dismiss();
                    System.exit(1);
                }
            });
            Button button2 = new Button(context.getApplicationContext());
            button2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            button2.setBackgroundColor(0);
            button2.setText("Update Application");
            button2.setTextColor(-1);
            button2.setOnClickListener(new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String str = "https://t.me/gamerkillshotchannel";
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(""));
                    intent.setData(Uri.parse(str));
                    context.startActivity(intent);
                }
            });
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(-16777216);
            gradientDrawable2.setStroke(4, -1);
            gradientDrawable2.setCornerRadii(new float[]{30.0f, 30.0f, 0.0f, 0.0f, 30.0f, 30.0f, 0.0f, 0.0f});
            button.setBackgroundDrawable(gradientDrawable2);
            button2.setBackgroundDrawable(gradientDrawable2);
            linearLayout.addView(textView);
            linearLayout2.addView(textView3);
            linearLayout.addView(linearLayout2);
            linearLayout.addView(button2);
            linearLayout.addView(textView2);
            linearLayout.addView(button);
            create.setView(linearLayout);
            create.show();
        } else {
            try {
                context.startService(new Intent(context, Class.forName("Killshot.Testers.launcher.FloatingModMenuService")));
            } catch (ClassNotFoundException e) {
                throw new NoClassDefFoundError(e.getMessage());
            }
        }
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(context)) {
            Toast.makeText(context.getApplicationContext(), "Overlay permission is required in order to show mod menu. Restart the game after you allow permission", 1).show();
            Toast.makeText(context.getApplicationContext(), "Overlay permission is required in order to show mod menu. Restart the game after you allow permission", 1).show();
            context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(new StringBuffer().append("package:").append(context.getPackageName()).toString())));
            new Handler().postDelayed(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    System.exit(1);
                }
            }, 5000);
            return;
        }
        new Handler().postDelayed(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 500);
    }
}
