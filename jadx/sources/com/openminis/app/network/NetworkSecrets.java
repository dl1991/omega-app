package com.openminis.app.network;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.util.EncryptedPrefsFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/network/NetworkSecrets;", "", "<init>", "()V", "FILE", "", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", HintConstants.AUTOFILL_HINT_PASSWORD, "proxyId", "setPassword", "", "remove", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkSecrets {
    public static final int $stable = 0;
    private static final String FILE = "minis_network_secrets";
    public static final NetworkSecrets INSTANCE = new NetworkSecrets();

    private NetworkSecrets() {
    }

    private final SharedPreferences prefs(Context context) {
        EncryptedPrefsFactory encryptedPrefsFactory = EncryptedPrefsFactory.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return encryptedPrefsFactory.safeCreate(applicationContext, FILE);
    }

    public final String password(Context context, String proxyId) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxyId, "proxyId");
        try {
            Result.Companion companion = Result.INSTANCE;
            NetworkSecrets $this$password_u24lambda_u240 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$password_u24lambda_u240.prefs(context).getString("proxy." + proxyId, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return str == null ? "" : str;
    }

    public final void setPassword(Context context, String proxyId, String password) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxyId, "proxyId");
        Intrinsics.checkNotNullParameter(password, "password");
        try {
            Result.Companion companion = Result.INSTANCE;
            NetworkSecrets $this$setPassword_u24lambda_u241 = this;
            SharedPreferences.Editor e = $this$setPassword_u24lambda_u241.prefs(context).edit();
            if (password.length() == 0) {
                e.remove("proxy." + proxyId);
            } else {
                e.putString("proxy." + proxyId, password);
            }
            e.apply();
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error(TailscaleLoginFlow.TAG, "[Net][Proxy] could not store the password for a proxy: " + it.getClass().getSimpleName());
        }
    }

    public final void remove(Context context, String proxyId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxyId, "proxyId");
        setPassword(context, proxyId, "");
    }
}
