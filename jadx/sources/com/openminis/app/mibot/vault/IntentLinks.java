package com.openminis.app.mibot.vault;

import com.google.android.gms.common.internal.ImagesContract;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/vault/IntentLinks;", "", "<init>", "()V", "fallback", "", ImagesContract.URL, "isGoogleLogin", "", "host", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntentLinks {
    public static final int $stable = 0;
    public static final IntentLinks INSTANCE = new IntentLinks();

    private IntentLinks() {
    }

    public final String fallback(String url) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = true;
        if (!StringsKt.startsWith(url, "intent:", true)) {
            return null;
        }
        String frag = StringsKt.substringAfter(url, "#Intent;", "");
        for (String part : StringsKt.split$default((CharSequence) frag, new char[]{';'}, false, 0, 6, (Object) null)) {
            if (StringsKt.startsWith$default(part, "S.browser_fallback_url=", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    IntentLinks intentLinks = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(URLDecoder.decode(StringsKt.substringAfter$default(part, '=', (String) null, 2, (Object) null), ACRAConstants.UTF8));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                String v = (String) objM13175constructorimpl;
                if (v == null) {
                    return null;
                }
                if (!StringsKt.startsWith$default(v, "https://", false, 2, (Object) null) && !StringsKt.startsWith$default(v, "http://", false, 2, (Object) null)) {
                    z = false;
                }
                if (z) {
                    return v;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean isGoogleLogin(String host) {
        if (host != null) {
            return Intrinsics.areEqual(host, "accounts.google.com") || StringsKt.endsWith$default(host, ".accounts.google.com", false, 2, (Object) null);
        }
        return false;
    }
}
