package com.openminis.app.provider;

import android.os.Build;
import com.openminis.app.config.readable.ReadableCore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAgentOverride.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/provider/MinisUserAgent;", "", "<init>", "()V", "DEFAULT", "", "getDEFAULT", "()Ljava/lang/String;", "DEFAULT$delegate", "Lkotlin/Lazy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisUserAgent {
    public static final MinisUserAgent INSTANCE = new MinisUserAgent();

    /* JADX INFO: renamed from: DEFAULT$delegate, reason: from kotlin metadata */
    private static final Lazy DEFAULT = LazyKt.lazy(new Function0() { // from class: com.openminis.app.provider.MinisUserAgent$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisUserAgent.DEFAULT_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private MinisUserAgent() {
    }

    public final String getDEFAULT() {
        return (String) DEFAULT.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DEFAULT_delegate$lambda$1() {
        String release = Build.VERSION.RELEASE;
        String str = "unknown";
        if (release == null) {
            release = "unknown";
        }
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "unknown";
        }
        String string = StringsKt.trim((CharSequence) str2).toString();
        if (!(string.length() == 0)) {
            str = string;
        }
        String model = str;
        return "OmegaBot/1.0.8 (Android " + release + ReadableCore.clauseSeparatorKey + model + ")";
    }
}
