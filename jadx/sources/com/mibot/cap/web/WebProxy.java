package com.mibot.cap.web;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewFeature;
import com.mibot.core.net.LocalHosts;
import com.mibot.core.net.NetProxy;
import com.mibot.core.net.ProxyAddress;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: WebProxy.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/web/WebProxy;", "", "<init>", "()V", "TAG", "", "overridden", "", "mode", "Lcom/mibot/cap/web/WebProxy$Mode;", "address", "Lcom/mibot/core/net/ProxyAddress;", "supported", "rules", "", "apply", "", "context", "Landroid/content/Context;", "applyNow", "credentialsFor", "Lkotlin/Pair;", "host", "Mode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebProxy {
    private static final String TAG = "MikaWebProxy";
    private static volatile boolean overridden;
    public static final WebProxy INSTANCE = new WebProxy();
    public static final int $stable = 8;

    private WebProxy() {
    }

    /* JADX INFO: compiled from: WebProxy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/WebProxy$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "Applied", "Unsupported", "SocksWithCredentials", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        Off,
        Applied,
        Unsupported,
        SocksWithCredentials;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    public final Mode mode(ProxyAddress address, boolean supported) {
        if (address == null) {
            return Mode.Off;
        }
        if (supported) {
            return (address.getSocks() && address.getHasCredentials()) ? Mode.SocksWithCredentials : Mode.Applied;
        }
        return Mode.Unsupported;
    }

    public final List<String> rules(ProxyAddress address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String host = StringsKt.contains$default((CharSequence) address.getHost(), AbstractJsonLexerKt.COLON, false, 2, (Object) null) ? "[" + address.getHost() + "]" : address.getHost();
        return address.getSocks() ? CollectionsKt.listOf((Object[]) new String[]{"socks5://" + host + ":" + address.getPort(), "socks://" + host + ":" + address.getPort()}) : CollectionsKt.listOf("http://" + host + ":" + address.getPort());
    }

    public final boolean supported() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebProxy webProxy = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final Mode mode() {
        ProxyAddress it = NetProxy.INSTANCE.getShared().current();
        return INSTANCE.mode(it, it != null && INSTANCE.supported());
    }

    public final void apply(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final ProxyAddress address = NetProxy.INSTANCE.getShared().current();
        if (address != null || overridden) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mibot.cap.web.WebProxy$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    WebProxy.apply$lambda$4(address);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void apply$lambda$4(ProxyAddress $address) {
        Object objM13175constructorimpl;
        WebProxy $this$apply_u24lambda_u244_u24lambda_u242 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            $this$apply_u24lambda_u244_u24lambda_u242.applyNow($address);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "proxy override failed: " + it.getClass().getSimpleName());
        }
    }

    private final void applyNow(ProxyAddress address) {
        Object objM13175constructorimpl;
        if (supported()) {
            ProxyController controller = ProxyController.getInstance();
            Intrinsics.checkNotNullExpressionValue(controller, "getInstance(...)");
            if (mode(address, true) != Mode.Applied || address == null) {
                if (overridden) {
                    controller.clearProxyOverride(new Executor() { // from class: com.mibot.cap.web.WebProxy$$ExternalSyntheticLambda0
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            runnable.run();
                        }
                    }, new Runnable() { // from class: com.mibot.cap.web.WebProxy$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebProxy.applyNow$lambda$6();
                        }
                    });
                }
                overridden = false;
                return;
            }
            for (String rule : rules(address)) {
                ProxyConfig.Builder $this$applyNow_u24lambda_u248 = new ProxyConfig.Builder().addProxyRule(rule).bypassSimpleHostnames();
                Iterable $this$forEach$iv = LocalHosts.INSTANCE.getBYPASS_RULES();
                for (Object element$iv : $this$forEach$iv) {
                    String it = (String) element$iv;
                    $this$applyNow_u24lambda_u248.addBypassRule(it);
                }
                ProxyConfig config = $this$applyNow_u24lambda_u248.build();
                Intrinsics.checkNotNullExpressionValue(config, "build(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    WebProxy webProxy = this;
                    controller.setProxyOverride(config, new Executor() { // from class: com.mibot.cap.web.WebProxy$$ExternalSyntheticLambda2
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            runnable.run();
                        }
                    }, new Runnable() { // from class: com.mibot.cap.web.WebProxy$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebProxy.applyNow$lambda$11$lambda$10();
                        }
                    });
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                boolean ok = Result.m13182isSuccessimpl(objM13175constructorimpl);
                if (ok) {
                    overridden = true;
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyNow$lambda$6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyNow$lambda$11$lambda$10() {
    }

    public final Pair<String, String> credentialsFor(String host) {
        ProxyAddress p = NetProxy.INSTANCE.getShared().current();
        if (p == null || p.getSocks() || !p.getHasCredentials() || host == null || !StringsKt.equals(StringsKt.removeSurrounding(host, (CharSequence) "[", (CharSequence) "]"), p.getHost(), true)) {
            return null;
        }
        return TuplesKt.to(p.getUser(), p.getPassword());
    }
}
