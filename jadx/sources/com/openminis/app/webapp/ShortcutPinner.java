package com.openminis.app.webapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.openminis.app.R;
import com.openminis.app.data.db.WebAppShortcutEntity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShortcutPinner.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/webapp/ShortcutPinner;", "", "<init>", "()V", "pin", "", "context", "Landroid/content/Context;", "shortcut", "Lcom/openminis/app/data/db/WebAppShortcutEntity;", "iconBitmap", "Landroid/graphics/Bitmap;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortcutPinner {
    public static final int $stable = 0;
    public static final ShortcutPinner INSTANCE = new ShortcutPinner();

    private ShortcutPinner() {
    }

    public final boolean pin(Context context, WebAppShortcutEntity shortcut, Bitmap iconBitmap) {
        IconCompat icon;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortcut, "shortcut");
        if (!ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            Toast.makeText(context, R.string.webapp_pin_unsupported, 1).show();
            return false;
        }
        if (iconBitmap == null) {
            icon = IconCompat.createWithResource(context, R.mipmap.ic_launcher);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithResource(...)");
        } else {
            icon = IconCompat.createWithAdaptiveBitmap(iconBitmap);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithAdaptiveBitmap(...)");
        }
        Intent launchIntent = new Intent(context, (Class<?>) WebAppActivity.class);
        launchIntent.setAction(WebAppActivity.ACTION_OPEN_WEBAPP);
        launchIntent.putExtra(WebAppActivity.EXTRA_SHORTCUT_ID, shortcut.getId());
        launchIntent.addFlags(268468224);
        ShortcutInfoCompat info = new ShortcutInfoCompat.Builder(context, "webapp_" + shortcut.getId()).setShortLabel(shortcut.getTitle()).setLongLabel(shortcut.getTitle()).setIcon(icon).setIntent(launchIntent).build();
        Intrinsics.checkNotNullExpressionValue(info, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShortcutPinner shortcutPinner = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ShortcutManagerCompat.requestPinShortcut(context, info, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            Toast.makeText(context, R.string.webapp_pin_failed, 1).show();
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }
}
