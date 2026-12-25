package com.omega.ext.avatar;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.GridLayout;
import android.widget.LinearLayout;

import com.omega.ext.ui.Ui;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;

/**
 * 形象库（P02b）：V1 毛毡几何 / V2 长绒小怪 / V3 毛毡小怪 + 我上传的。点一下预览（弹一下），「用这只」返回。
 * 上传用系统照片选择器（不要存储权限），裁成正方形存本机 filesDir/omega/avatars/custom/。
 * 「描述生成」需要主人配置的图像模型，接口未定前不内置（见 docs/TODO）。
 */
public class LibraryActivity extends Activity {
    private static final int PICK_IMAGE = 11;
    private String selected;
    private AvatarView preview;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        LinearLayout body = Ui.page(this, "形象库", null);
        preview = new AvatarView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(Ui.dp(this, 128), Ui.dp(this, 128));
        lp.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        preview.setLayoutParams(lp);
        if (selected != null) preview.setAvatar(selected);
        body.addView(preview);
        String[] names = {"毛毡几何 · 最克制", "长绒小怪 · 最可爱", "毛毡小怪 · 带小配件"};
        for (int s = 0; s < 3; s++) {
            body.addView(Ui.section(this, names[s]));
            body.addView(grid(AvatarLib.keys(this, AvatarLib.STYLES[s])));
        }
        List<String> custom = AvatarLib.keys(this, "custom");
        body.addView(Ui.section(this, "我上传的"));
        if (!custom.isEmpty()) body.addView(grid(custom));
        body.addView(Ui.button(this, "上传图片", false, v -> {
            Intent i = new Intent(MediaStore.ACTION_PICK_IMAGES);
            if (android.os.Build.VERSION.SDK_INT < 33) i = new Intent(Intent.ACTION_GET_CONTENT).setType("image/*");
            startActivityForResult(i, PICK_IMAGE);
        }));
        body.addView(Ui.button(this, "用这只", true, v -> {
            if (selected == null) { Ui.toast(this, "先点一只"); return; }
            setResult(RESULT_OK, new Intent().putExtra("key", selected));
            finish();
        }));
    }

    private GridLayout grid(List<String> keys) {
        GridLayout g = new GridLayout(this);
        g.setColumnCount(5);
        g.setPadding(Ui.dp(this, 10), 0, Ui.dp(this, 10), 0);
        int cell = (getResources().getDisplayMetrics().widthPixels - Ui.dp(this, 20)) / 5;
        for (final String k : keys) {
            AvatarView a = new AvatarView(this).setAvatar(k).setGlowEnabled(false);
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = cell;
            p.height = cell;
            a.setLayoutParams(p);
            a.setOnClickListener(v -> {
                selected = k;
                preview.setAvatar(k);
                preview.setState("done");
                preview.postDelayed(() -> preview.setState("idle"), 700);
            });
            g.addView(a);
        }
        return g;
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        if (req != PICK_IMAGE || res != RESULT_OK || data == null || data.getData() == null) return;
        try (InputStream in = getContentResolver().openInputStream(data.getData())) {
            Bitmap src = BitmapFactory.decodeStream(in);
            int s = Math.min(src.getWidth(), src.getHeight());
            Bitmap sq = Bitmap.createBitmap(src, (src.getWidth() - s) / 2, (src.getHeight() - s) / 2, s, s);
            Bitmap out = Bitmap.createScaledBitmap(sq, 512, 512, true);
            String name = "u" + System.currentTimeMillis();
            try (FileOutputStream o = new FileOutputStream(new File(AvatarLib.customDir(this), name + ".png"))) {
                out.compress(Bitmap.CompressFormat.PNG, 100, o);
            }
            selected = "custom/" + name;
            build();
        } catch (Exception e) {
            Ui.toast(this, "这张图读不了");
        }
    }

}
