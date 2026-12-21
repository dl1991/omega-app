package com.openminis.app.config;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MinisConfigPermissionStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/config/MinisConfigPermissionStore;", "", "<init>", "()V", "PREFS", "", "KEY", "DEFAULT_ENABLED", "", "prefs", "Landroid/content/SharedPreferences;", "_enabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "enabled", "Lkotlinx/coroutines/flow/StateFlow;", "getEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "isEnabled", "()Z", "init", "", "context", "Landroid/content/Context;", "setEnabled", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisConfigPermissionStore {
    private static final boolean DEFAULT_ENABLED = true;
    private static final String KEY = "minis_config_enabled";
    private static final String PREFS = "minis_config_permission";
    private static SharedPreferences prefs;
    public static final MinisConfigPermissionStore INSTANCE = new MinisConfigPermissionStore();
    private static final MutableStateFlow<Boolean> _enabled = StateFlowKt.MutableStateFlow(true);
    private static final StateFlow<Boolean> enabled = FlowKt.asStateFlow(_enabled);
    public static final int $stable = 8;

    private MinisConfigPermissionStore() {
    }

    public final StateFlow<Boolean> getEnabled() {
        return enabled;
    }

    public final boolean isEnabled() {
        return _enabled.getValue().booleanValue();
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        SharedPreferences p = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        prefs = p;
        _enabled.setValue(Boolean.valueOf(p.contains(KEY) ? p.getBoolean(KEY, true) : true));
    }

    public final void setEnabled(boolean value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(KEY, value)) != null) {
            editorPutBoolean.apply();
        }
        _enabled.setValue(Boolean.valueOf(value));
    }
}
