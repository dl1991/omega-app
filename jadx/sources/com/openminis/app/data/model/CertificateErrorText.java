package com.openminis.app.data.model;

import com.openminis.app.provider.TlsFailure;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LLMError.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/model/CertificateErrorText;", "", "<init>", "()V", "resolver", "Lkotlin/Function2;", "Lcom/openminis/app/provider/TlsFailure$Kind;", "", "getResolver", "()Lkotlin/jvm/functions/Function2;", "setResolver", "(Lkotlin/jvm/functions/Function2;)V", "describe", "kind", "host", "english", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CertificateErrorText {
    private static volatile Function2<? super TlsFailure.Kind, ? super String, String> resolver;
    public static final CertificateErrorText INSTANCE = new CertificateErrorText();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TlsFailure.Kind.values().length];
            try {
                iArr[TlsFailure.Kind.UNTRUSTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TlsFailure.Kind.EXPIRED_OR_CLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TlsFailure.Kind.HOSTNAME_MISMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CertificateErrorText() {
    }

    public final Function2<TlsFailure.Kind, String, String> getResolver() {
        return resolver;
    }

    public final void setResolver(Function2<? super TlsFailure.Kind, ? super String, String> function2) {
        resolver = function2;
    }

    public final String describe(TlsFailure.Kind kind, String host) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            Result.Companion companion = Result.INSTANCE;
            CertificateErrorText certificateErrorText = this;
            Function2<? super TlsFailure.Kind, ? super String, String> function2 = resolver;
            objM13175constructorimpl = Result.m13175constructorimpl(function2 != null ? function2.invoke(kind, host) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return str == null ? english(kind, host) : str;
    }

    public final String english(TlsFailure.Kind kind, String host) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(host, "host");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return "Couldn't verify the security certificate of " + host + " (no trusted root). Common causes: a proxy, VPN or packet-capture app re-signing HTTPS (official model services only trust system certificates), a self-hosted or relay endpoint with a self-signed certificate or a missing intermediate certificate, or a network that intercepts HTTPS. Turn off the capture tool or proxy and retry, or check that endpoint's certificate setup.";
            case 2:
                return "The certificate of " + host + " is expired or not yet valid. Check that this phone's date and time are correct (turn on automatic time); if they are, the service's certificate has expired.";
            case 3:
                return host + " answered with a certificate for a different name, so the connection is probably being intercepted (a public Wi-Fi sign-in page, the carrier, or a proxy). Switch networks or turn off the proxy and retry.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
