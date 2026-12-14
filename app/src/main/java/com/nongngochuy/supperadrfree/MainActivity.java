
package com.nongngochuy.supperadrfree;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.provider.Settings;

public class MainActivity extends Activity {

    LinearLayout layout;
    int purple = Color.rgb(170,70,255);
    int white = Color.WHITE;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(10,10,15));
        getWindow().setNavigationBarColor(Color.BLACK);
        login();
    }

    void login() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(30,50,30,30);
        box.setBackgroundColor(Color.rgb(10,10,16));

        TextView title = text("SUPPER ADR FREE",28);
        title.setTextColor(purple);
        title.setGravity(Gravity.CENTER);

        EditText key = new EditText(this);
        key.setHint("Nhập mã đăng nhập");
        key.setTextColor(white);
        key.setHintTextColor(Color.GRAY);

        Button enter = button("ĐĂNG NHẬP");

        box.addView(title);
        box.addView(key);
        box.addView(enter);
        setContentView(box);

        enter.setOnClickListener(v -> {
            if(key.getText().toString().equals("SupperAdrFree")) {
                home();
            } else {
                Toast.makeText(this,"Sai mã đăng nhập!",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    TextView text(String s, int size) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(white);
        t.setPadding(12,15,12,15);
        return t;
    }

    Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(white);
        b.setBackgroundTintList(
            ColorStateList.valueOf(purple));
        return b;
    }

    void home() {
        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(18,20,18,20);
        layout.setBackgroundColor(Color.rgb(10,10,16));

        layout.addView(text("SUPPER ADR FREE",26));
        layout.addView(text("GAMING CONTROL PANEL",14));

        add("AI SENSITIVITY", () -> sensitivity());
        add("CROSSHAIR STUDIO", () -> crosshair());
        add("TOUCH SETTINGS", () ->
            startActivity(new Intent(Settings.ACTION_SETTINGS)));
        add("DEVICE DETECT", () -> device());
        add("HZ / FPS INFO", () -> hz());
        add("GAME CENTER", () -> games());

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }

    void add(String name, Runnable action) {
        Button b = button(name);
        layout.addView(b);
        b.setOnClickListener(v -> action.run());
    }

    void page(String title) {
        layout.removeAllViews();

        TextView back = text("‹ TRỞ VỀ",18);
        layout.addView(back);
        back.setOnClickListener(v -> home());

        layout.addView(text(title,24));
    }

    void sensitivity() {
        page("SENSITIVITY");

        layout.addView(text(
            "Gợi ý tham khảo, chưa kết nối AI trực tuyến.",14));

        layout.addView(text("General: 90",18));
        layout.addView(text("Red Dot: 85",18));
        layout.addView(text("Scope 2X: 80",18));
        layout.addView(text("Scope 4X: 75",18));
        layout.addView(text("Sniper: 50",18));
    }

    void crosshair() {
        page("CROSSHAIR STUDIO");

        TextView aim = text("+",70);
        aim.setTextColor(purple);
        aim.setGravity(Gravity.CENTER);
        layout.addView(aim);

        layout.addView(text(
            "Tâm ngắm xem trước trong ứng dụng.",14));
    }

    void device() {
        page("DEVICE DETECT");

        layout.addView(text(
            "Hãng: " + Build.MANUFACTURER,18));

        layout.addView(text(
            "Thiết bị: " + Build.MODEL,18));

        layout.addView(text(
            "Android: " + Build.VERSION.RELEASE,18));

        layout.addView(text(
            "SDK: " + Build.VERSION.SDK_INT,18));
    }

    void hz() {
        page("HZ / FPS INFO");

        float refresh = getWindowManager()
            .getDefaultDisplay().getRefreshRate();

        layout.addView(text(
            "Tần số quét: " + refresh + " Hz",18));

        layout.addView(text(
            "Không đảm bảo tăng FPS thực tế.",14));
    }

    void games() {
        page("GAME CENTER");

        layout.addView(text(
            "Danh sách ứng dụng có thể mở:",14));

        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        for(ResolveInfo info :
            getPackageManager().queryIntentActivities(intent,0)) {

            String name = info.loadLabel(
                getPackageManager()).toString();

            String pkg = info.activityInfo.packageName;

            Button b = button("🎮 " + name);
            layout.addView(b);

            b.setOnClickListener(v -> {
                Intent launch = getPackageManager()
                    .getLaunchIntentForPackage(pkg);

                if(launch != null) {
                    startActivity(launch);
                }
            });
        }
    }
}
