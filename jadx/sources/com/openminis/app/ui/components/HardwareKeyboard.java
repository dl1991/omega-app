package com.openminis.app.ui.components;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.InputDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HardwareKeyboard.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/components/HardwareKeyboard;", "", "<init>", "()V", "qualifies", "", "keyboardType", "", "isVirtual", "isExternal", "sourcesIncludeKeyboard", "isAttached", "context", "Landroid/content/Context;", "configuration", "Landroid/content/res/Configuration;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HardwareKeyboard {
    public static final int $stable = 0;
    public static final HardwareKeyboard INSTANCE = new HardwareKeyboard();

    private HardwareKeyboard() {
    }

    public final boolean qualifies(int keyboardType, boolean isVirtual, boolean isExternal, boolean sourcesIncludeKeyboard) {
        return sourcesIncludeKeyboard && keyboardType == 2 && !isVirtual && isExternal;
    }

    public final boolean isAttached(Context context, Configuration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (Build.VERSION.SDK_INT < 29) {
            return configuration.keyboard == 2 && configuration.hardKeyboardHidden == 1;
        }
        if (configuration.hardKeyboardHidden == 2) {
            return false;
        }
        int[] ids = InputDevice.getDeviceIds();
        for (int id : ids) {
            InputDevice d = InputDevice.getDevice(id);
            if (d != null) {
                boolean hasKeyboardSource = (d.getSources() & 257) == 257;
                if (qualifies(d.getKeyboardType(), d.isVirtual(), d.isExternal(), hasKeyboardSource)) {
                    return true;
                }
            }
        }
        return false;
    }
}
