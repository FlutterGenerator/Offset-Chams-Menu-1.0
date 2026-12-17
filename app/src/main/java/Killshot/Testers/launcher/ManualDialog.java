package Killshot.Testers.launcher;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/** Window that opens when the star in the menu title is pressed. */
class ManualDialog {
    static void show(final FloatingModMenuService service) {
        try {
            final AlertDialog dialog = new AlertDialog.Builder(service, AlertDialog.THEME_HOLO_DARK).create();
            Window window = dialog.getWindow();
            window.setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);

            LinearLayout root = new LinearLayout(service);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setPadding(5, 5, 5, 5);
            root.setBackground(box(0, 0, 0, 0));

            TextView title = new TextView(service);
            title.setText(service.manualTitle());
            title.setTextColor(Color.WHITE);
            title.setTextSize(20);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            root.addView(title);

            // Only the text scrolls (height 0 + weight 1), so the buttons stay visible
            ScrollView scroll = new ScrollView(service);
            TextView text = new TextView(service);
            text.setText(Html.fromHtml(service.manualText()));
            text.setTextColor(Color.WHITE);
            text.setPadding(5, 5, 5, 5);
            scroll.addView(text);
            root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

            root.addView(linkButton(service, dialog, "Telegram Channel", service.url1), spaced(service));
            root.addView(linkButton(service, dialog, "Telegram Me", service.url), spaced(service));
            root.addView(linkButton(service, dialog, "Telegram Group", service.url2), spaced(service));

            RelativeLayout bottom = new RelativeLayout(service);

            Button vip = button(service, "VIP", box(0, 30, 0, 0));
            vip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Add the VIP title only once (a second addView would crash)
                    if (service.title2.getParent() == null) {
                        service.titleText.removeView(service.title);
                        service.titleText.addView(service.title2);
                    }
                    service.vipdata = true;
                    dialog.dismiss();
                }
            });
            RelativeLayout.LayoutParams left = new RelativeLayout.LayoutParams(-2, -2);
            left.addRule(RelativeLayout.ALIGN_PARENT_LEFT);
            bottom.addView(vip, left);

            Button close = button(service, "CLOSE", box(30, 0, 0, 0));
            close.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });
            RelativeLayout.LayoutParams right = new RelativeLayout.LayoutParams(-2, -2);
            right.addRule(RelativeLayout.ALIGN_PARENT_RIGHT);
            bottom.addView(close, right);
            root.addView(bottom);

            dialog.setView(root, 0, 0, 0, 0);
            dialog.show();
        } catch (Throwable e) { // Throwable: also catches UnsatisfiedLinkError from the native text
            Log.e(FloatingModMenuService.TAG, "ManualDialog failed", e);
            Toast.makeText(service, "Manual: " + e, Toast.LENGTH_LONG).show();
        }
    }

    private static Button linkButton(final Context context, final AlertDialog dialog, String label, final String url) {
        // top-left, top-right, bottom-right, bottom-left
        Button button = button(context, label, box(30, 0, 30, 0));
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    // Required when starting an activity from a Service
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                    dialog.dismiss();
                } catch (Exception e) {
                    Toast.makeText(context, e.toString(), Toast.LENGTH_LONG).show();
                }
            }
        });
        return button;
    }

    private static Button button(Context context, String label, GradientDrawable background) {
        Button button = new Button(context);
        button.setText(label);
        button.setTextColor(Color.WHITE);
        button.setBackground(background);
        return button;
    }

    private static LinearLayout.LayoutParams spaced(Context context) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        int gap = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 4,
                context.getResources().getDisplayMetrics());
        params.setMargins(5, gap, 5, gap);
        return params;
    }

    private static GradientDrawable box(float tl, float tr, float br, float bl) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(Color.BLACK);
        d.setStroke(4, Color.WHITE);
        d.setCornerRadii(new float[]{tl, tl, tr, tr, br, br, bl, bl});
        return d;
    }
}
