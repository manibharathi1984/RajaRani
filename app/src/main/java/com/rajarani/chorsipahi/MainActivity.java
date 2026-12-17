package com.rajarani.chorsipahi;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int plum = Color.rgb(31, 10, 52);
    private final int deep = Color.rgb(19, 6, 35);
    private final int gold = Color.rgb(244, 194, 79);
    private final int paleGold = Color.rgb(255, 226, 153);
    private final int ivory = Color.rgb(255, 246, 226);
    private int playerCount = 3;
    private LinearLayout root;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(deep);
        getWindow().setNavigationBarColor(deep);
        showHome();
    }

    private GradientDrawable shape(int color, int strokeColor, int strokeWidth, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        if (strokeWidth > 0) d.setStroke(strokeWidth, strokeColor);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.create("serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER_HORIZONTAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER);
        return l;
    }

    private void base(String title) {
        root = column();
        root.setPadding(22, 24, 22, 24);
        root.setBackground(new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{plum, deep, Color.rgb(42, 12, 61)}
        ));
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);
        setContentView(scroll);
    }

    private void addSpace(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    private void addBrand() {
        TextView crest = text("✦  ROYAL EDITION  ✦", 12, paleGold, true);
        crest.setLetterSpacing(0.16f);
        root.addView(crest, new LinearLayout.LayoutParams(-1, 34));
        addSpace(root, 8);
        TextView title = text("RAJA RANI", 34, gold, true);
        title.setLetterSpacing(0.08f);
        root.addView(title, new LinearLayout.LayoutParams(-1, 48));
        TextView sub = text("CHOR SIPAHI", 15, ivory, true);
        sub.setLetterSpacing(0.28f);
        root.addView(sub, new LinearLayout.LayoutParams(-1, 28));
    }

    private TextView panel(String label) {
        TextView v = text(label, 16, ivory, true);
        v.setPadding(14, 16, 14, 16);
        v.setBackground(shape(Color.argb(65, 8, 3, 18), gold, 2, 24));
        return v;
    }

    private Button action(String label, boolean primary) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(16);
        b.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        b.setTextColor(primary ? deep : paleGold);
        b.setBackground(shape(primary ? gold : Color.argb(35, 255, 255, 255),
                              primary ? paleGold : gold, 2, 50));
        b.setElevation(primary ? 8 : 2);
        return b;
    }

    private void showHome() {
        base("Home");
        addBrand();
        addSpace(root, 24);

        TextView hero = panel("👑     🕵️     🚓\n\nTHE ROYAL MYSTERY BEGINS");
        hero.setTextSize(19);
        hero.setPadding(12, 30, 12, 30);
        root.addView(hero, new LinearLayout.LayoutParams(-1, 190));
        ScaleAnimation pulse = new ScaleAnimation(0.985f, 1.015f, 0.985f, 1.015f,
                Animation.RELATIVE_TO_SELF, .5f, Animation.RELATIVE_TO_SELF, .5f);
        pulse.setDuration(1800);
        pulse.setRepeatMode(Animation.REVERSE);
        pulse.setRepeatCount(Animation.INFINITE);
        hero.startAnimation(pulse);

        addSpace(root, 24);
        root.addView(text("CHOOSE PLAYERS", 13, paleGold, true),
                new LinearLayout.LayoutParams(-1, 28));
        addSpace(root, 8);
        LinearLayout countRow = row();
        Button minus = action("−", false);
        Button plus = action("+", false);
        TextView count = text(String.valueOf(playerCount), 28, gold, true);
        countRow.addView(minus, new LinearLayout.LayoutParams(64, 54));
        countRow.addView(count, new LinearLayout.LayoutParams(100, 54));
        countRow.addView(plus, new LinearLayout.LayoutParams(64, 54));
        root.addView(countRow);
        minus.setOnClickListener(v -> {
            if (playerCount > 3) playerCount--;
            count.setText(String.valueOf(playerCount));
        });
        plus.setOnClickListener(v -> {
            if (playerCount < 8) playerCount++;
            count.setText(String.valueOf(playerCount));
        });

        addSpace(root, 22);
        Button create = action("CREATE ROOM", true);
        root.addView(create, new LinearLayout.LayoutParams(-1, 58));
        create.setOnClickListener(v -> showLobbyPreview());

        addSpace(root, 12);
        Button join = action("JOIN WITH ROOM CODE", false);
        root.addView(join, new LinearLayout.LayoutParams(-1, 56));
        join.setOnClickListener(v -> showJoin());

        addSpace(root, 24);
        root.addView(text("3–8 PLAYERS  •  PLAY TOGETHER", 11, paleGold, true),
                new LinearLayout.LayoutParams(-1, 24));
    }

    private void showJoin() {
        base("Join room");
        addBrand();
        addSpace(root, 34);
        root.addView(panel("JOIN YOUR FRIENDS"), new LinearLayout.LayoutParams(-1, 72));
        addSpace(root, 22);
        EditText code = new EditText(this);
        code.setSingleLine(true);
        code.setHint("Enter room code");
        code.setHintTextColor(Color.LTGRAY);
        code.setTextColor(ivory);
        code.setGravity(Gravity.CENTER);
        code.setTextSize(18);
        code.setLetterSpacing(0.18f);
        code.setBackground(shape(Color.argb(45, 255, 255, 255), gold, 2, 18));
        root.addView(code, new LinearLayout.LayoutParams(-1, 58));
        addSpace(root, 16);
        Button join = action("JOIN ROOM", true);
        root.addView(join, new LinearLayout.LayoutParams(-1, 56));
        join.setOnClickListener(v -> Toast.makeText(this,
                "Online room connection will be added in the multiplayer phase.",
                Toast.LENGTH_LONG).show());
        addSpace(root, 12);
        Button back = action("BACK", false);
        root.addView(back, new LinearLayout.LayoutParams(-1, 52));
        back.setOnClickListener(v -> showHome());
    }

    private void showLobbyPreview() {
        base("Room lobby");
        addBrand();
        addSpace(root, 22);
        root.addView(panel("ROOM LOBBY  •  UI PREVIEW"),
                new LinearLayout.LayoutParams(-1, 72));
        addSpace(root, 10);
        root.addView(text("PLAYER SEATS", 13, paleGold, true),
                new LinearLayout.LayoutParams(-1, 30));
        for (int i = 1; i <= playerCount; i++) {
            TextView seat = text("✦   PLAYER " + i + "                 WAITING",
                    14, ivory, true);
            seat.setGravity(Gravity.CENTER_VERTICAL);
            seat.setPadding(18, 0, 18, 0);
            seat.setBackground(shape(Color.argb(45, 255, 255, 255), gold, 1, 16));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, 52);
            lp.setMargins(0, 5, 0, 5);
            root.addView(seat, lp);
        }
        addSpace(root, 14);
        TextView note = text("This is a visual preview. Live room codes, player syncing and private role delivery are not connected yet.",
                13, paleGold, false);
        note.setPadding(10, 14, 10, 14);
        root.addView(note);
        addSpace(root, 12);
        Button back = action("BACK TO HOME", true);
        root.addView(back, new LinearLayout.LayoutParams(-1, 56));
        back.setOnClickListener(v -> showHome());
    }
}
