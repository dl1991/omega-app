package com.openminis.app.provider;

import android.os.Build;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.logging.AppLogger;
import java.net.URI;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.Collection;
import java.util.Iterator;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TlsFailure.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/provider/TlsFailure;", "", "<init>", "()V", "classify", "Lcom/openminis/app/provider/TlsFailure$Kind;", "error", "", "toLLMError", "Lcom/openminis/app/data/model/LLMError;", "baseUrl", "", "hostOf", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TlsFailure {
    public static final int $stable = 0;
    public static final TlsFailure INSTANCE = new TlsFailure();

    private TlsFailure() {
    }

    /* JADX INFO: compiled from: TlsFailure.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/TlsFailure$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "UNTRUSTED", "EXPIRED_OR_CLOCK", "HOSTNAME_MISMATCH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        UNTRUSTED,
        EXPIRED_OR_CLOCK,
        HOSTNAME_MISMATCH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable classify$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Throwable c = it.getCause();
        if (c != it) {
            return c;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0104  */
    public final Kind classify(Throwable error) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(error, "error");
        Iterable chain = SequencesKt.toList(SequencesKt.take(SequencesKt.generateSequence(error, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.openminis.app.provider.TlsFailure$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TlsFailure.classify$lambda$1((Throwable) obj);
            }
        }), 12));
        Iterable $this$none$iv = chain;
        boolean z5 = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Throwable it2 = (Throwable) element$iv;
                    if ((it2 instanceof SSLException) || (it2 instanceof CertificateException)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Iterable $this$any$iv = chain;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv2 = it3.next();
                    Throwable it4 = (Throwable) element$iv2;
                    if ((it4 instanceof CertificateExpiredException) || (it4 instanceof CertificateNotYetValidException)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return Kind.EXPIRED_OR_CLOCK;
        }
        Iterable $this$any$iv2 = chain;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it5 = $this$any$iv2.iterator();
            while (true) {
                if (it5.hasNext()) {
                    Object element$iv3 = it5.next();
                    if (((Throwable) element$iv3) instanceof SSLPeerUnverifiedException) {
                        z3 = true;
                        break;
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        if (z3) {
            return Kind.HOSTNAME_MISMATCH;
        }
        Iterable $this$any$iv3 = chain;
        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
            z5 = false;
        } else {
            for (Object element$iv4 : $this$any$iv3) {
                Throwable it6 = (Throwable) element$iv4;
                if (it6 instanceof CertPathValidatorException) {
                    z4 = true;
                } else {
                    String message = it6.getMessage();
                    if (message != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "Trust anchor for certification path not found", false, 2, (Object) null)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                }
            }
            z5 = false;
        }
        if (!z5) {
            return null;
        }
        return Kind.UNTRUSTED;
    }

    public final LLMError toLLMError(Throwable error, String baseUrl) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Kind kind = classify(error);
        if (kind == null) {
            return null;
        }
        String host = hostOf(baseUrl);
        Throwable root = (Throwable) SequencesKt.last(SequencesKt.take(SequencesKt.generateSequence(error, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.openminis.app.provider.TlsFailure$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TlsFailure.toLLMError$lambda$7((Throwable) obj);
            }
        }), 12));
        AppLogger.INSTANCE.warning("TLS", "[TLS] certificate rejected host=" + host + " kind=" + kind + " sdk=" + Build.VERSION.SDK_INT + " top=" + error.getClass().getSimpleName() + ": " + error.getMessage() + " root=" + root.getClass().getSimpleName() + ": " + root.getMessage());
        return new LLMError.CertificateError(host, kind, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable toLLMError$lambda$7(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Throwable c = it.getCause();
        if (c != it) {
            return c;
        }
        return null;
    }

    public final String hostOf(String baseUrl) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        try {
            Result.Companion companion = Result.INSTANCE;
            TlsFailure tlsFailure = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) baseUrl).toString()).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String it = (String) objM13175constructorimpl;
        if (it != null) {
            String str = StringsKt.isBlank(it) ? null : it;
            if (str != null) {
                return str;
            }
        }
        return baseUrl;
    }
}
