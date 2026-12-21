package com.openminis.app.ui.preview;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.openminis.app.MainActivity;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.text.BreakIterator;
import java.util.Locale;
import java.util.function.IntPredicate;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: WebPreviewShortcut.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/preview/WebPreviewShortcut;", "", "<init>", "()V", "pin", "", "context", "Landroid/content/Context;", "sessionId", "", "url", "title", "favicon", "Landroid/graphics/Bitmap;", "TAG", "generateMonogramBitmap", "label", "seed", "firstGrapheme", "s", "MONOGRAM_PALETTE", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebPreviewShortcut {
    private static final String TAG = "WebPreviewShortcut";
    public static final WebPreviewShortcut INSTANCE = new WebPreviewShortcut();
    private static final int[] MONOGRAM_PALETTE = {-14708737, -13318311, -24822, -47814, -5287202, -53931, -10827526, -13312, -16729964, -38037, -9675545, -2002859};
    public static final int $stable = 8;

    private WebPreviewShortcut() {
    }

    public final void pin(Context context, String sessionId, String url, String title, Bitmap favicon) {
        IconCompat icon;
        IconCompat iconCompatCreateWithBitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        if (!StringsKt.startsWith$default(url, "file://", false, 2, (Object) null)) {
            AppLogger.INSTANCE.warning(TAG, "refuse to pin non-file URL: " + StringsKt.take(url, 80));
            return;
        }
        if (StringsKt.isBlank(sessionId)) {
            AppLogger.INSTANCE.warning(TAG, "pin: empty sessionId");
            return;
        }
        if (!ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            Toast.makeText(context, context.getString(R.string.webpreview_pin_to_home_unsupported), 0).show();
            return;
        }
        String absPath = Uri.parse(url).getPath();
        if (absPath == null) {
            absPath = "";
        }
        if (StringsKt.isBlank(absPath)) {
            AppLogger.INSTANCE.warning(TAG, "pin: empty path in " + url);
            return;
        }
        String it = StringsKt.removePrefix(absPath, "/var/minis");
        if (!StringsKt.startsWith$default(it, "/", false, 2, (Object) null)) {
            it = "/" + it;
        }
        String resourcePath = it;
        String shortcutId = "html_preview_" + UStringsKt.toString-V7xB4Y4(UInt.constructor-impl((sessionId + resourcePath).hashCode()), 16);
        Uri deepLink = new Uri.Builder().scheme("minis").authority("session").path("/" + sessionId + resourcePath).appendQueryParameter("title", title).build();
        Intent launchIntent = new Intent("android.intent.action.VIEW", deepLink);
        launchIntent.setClass(context, MainActivity.class);
        launchIntent.addFlags(335544320);
        String str = title;
        if (StringsKt.isBlank(str)) {
            String nameWithoutExtension = FilesKt.getNameWithoutExtension(new File(absPath));
            if (StringsKt.isBlank(nameWithoutExtension)) {
                nameWithoutExtension = "Mini app";
            }
            str = nameWithoutExtension;
        }
        String shortLabel = str;
        if (favicon == null || (iconCompatCreateWithBitmap = IconCompat.createWithBitmap(favicon)) == null) {
            icon = IconCompat.createWithBitmap(generateMonogramBitmap(shortLabel, shortcutId));
            Intrinsics.checkNotNullExpressionValue(icon, "createWithBitmap(...)");
        } else {
            icon = iconCompatCreateWithBitmap;
        }
        ShortcutInfoCompat info = new ShortcutInfoCompat.Builder(context, shortcutId).setShortLabel(StringsKt.take(shortLabel, 20)).setLongLabel(StringsKt.take(shortLabel, 40)).setIcon(icon).setIntent(launchIntent).build();
        Intrinsics.checkNotNullExpressionValue(info, "build(...)");
        boolean ok = ShortcutManagerCompat.requestPinShortcut(context, info, (IntentSender) null);
        AppLogger.INSTANCE.info(TAG, "pin shortcut id=" + shortcutId + " requested=" + ok);
        if (ok) {
            Toast.makeText(context, context.getString(R.string.webpreview_pin_to_home_requested), 0).show();
        }
    }

    private final Bitmap generateMonogramBitmap(String label, String seed) {
        String display;
        Typeface typefaceCreate;
        Bitmap bmp = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas canvas = new Canvas(bmp);
        int color = MONOGRAM_PALETTE[Integer.remainderUnsigned(UInt.constructor-impl(seed.hashCode()), UInt.constructor-impl(MONOGRAM_PALETTE.length))];
        Paint bgPaint = new Paint();
        bgPaint.setAntiAlias(true);
        bgPaint.setColor(color);
        bgPaint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(192 / 2.0f, 192 / 2.0f, 192 / 2.0f, bgPaint);
        String strFirstGrapheme = firstGrapheme(label);
        boolean isEmoji = strFirstGrapheme.codePoints().anyMatch(new IntPredicate() { // from class: com.openminis.app.ui.preview.WebPreviewShortcut$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return WebPreviewShortcut.generateMonogramBitmap$lambda$6(i);
            }
        });
        if (isEmoji) {
            display = strFirstGrapheme;
        } else {
            display = strFirstGrapheme.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(display, "toUpperCase(...)");
        }
        Paint $this$generateMonogramBitmap_u24lambda_u247 = new Paint();
        $this$generateMonogramBitmap_u24lambda_u247.setAntiAlias(true);
        $this$generateMonogramBitmap_u24lambda_u247.setColor(isEmoji ? -16777216 : -1);
        $this$generateMonogramBitmap_u24lambda_u247.setTextAlign(Paint.Align.CENTER);
        $this$generateMonogramBitmap_u24lambda_u247.setTextSize(192 * (isEmoji ? 0.62f : 0.55f));
        if (isEmoji) {
            typefaceCreate = Typeface.DEFAULT;
        } else {
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 1);
        }
        $this$generateMonogramBitmap_u24lambda_u247.setTypeface(typefaceCreate);
        Paint.FontMetrics fm = $this$generateMonogramBitmap_u24lambda_u247.getFontMetrics();
        float baselineY = (192 / 2.0f) - ((fm.ascent + fm.descent) / 2.0f);
        canvas.drawText(display, 192 / 2.0f, baselineY, $this$generateMonogramBitmap_u24lambda_u247);
        return bmp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean generateMonogramBitmap$lambda$6(int cp) {
        if (127744 <= cp && cp < 128512) {
            return true;
        }
        if (128512 <= cp && cp < 128592) {
            return true;
        }
        if (128640 <= cp && cp < 128768) {
            return true;
        }
        if (129280 <= cp && cp < 129536) {
            return true;
        }
        if (129648 <= cp && cp < 129792) {
            return true;
        }
        if (9728 <= cp && cp < 9984) {
            return true;
        }
        return 9984 <= cp && cp < 10176;
    }

    private final String firstGrapheme(String s) {
        String trimmed = StringsKt.trimStart(s).toString();
        if (trimmed.length() == 0) {
            return "M";
        }
        BreakIterator bi = BreakIterator.getCharacterInstance();
        bi.setText(trimmed);
        int end = bi.next();
        if (end == -1 || end <= 0) {
            return StringsKt.take(trimmed, 1);
        }
        String strSubstring = trimmed.substring(0, end);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
