package com.openminis.app.terminal;

import android.net.Uri;
import androidx.webkit.ProxyConfig;
import com.openminis.app.ui.navigation.Routes;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MinisOpenUrlBroker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\fJ\u0010\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/terminal/MinisOpenUrlBroker;", "", "<init>", "()V", "_pendingUrl", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroid/net/Uri;", "pendingUrl", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingUrl", "()Lkotlinx/coroutines/flow/StateFlow;", "_toolSheetVisible", "", "toolSheetVisible", "getToolSheetVisible", "_terminalVisible", "terminalVisible", "getTerminalVisible", "offer", "", "uri", "uriString", "", "consume", "setToolSheetVisible", "visible", "setTerminalVisible", "isSupportedScheme", "scheme", "isWebScheme", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisOpenUrlBroker {
    public static final MinisOpenUrlBroker INSTANCE = new MinisOpenUrlBroker();
    private static final MutableStateFlow<Uri> _pendingUrl = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Uri> pendingUrl = FlowKt.asStateFlow(_pendingUrl);
    private static final MutableStateFlow<Boolean> _toolSheetVisible = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> toolSheetVisible = FlowKt.asStateFlow(_toolSheetVisible);
    private static final MutableStateFlow<Boolean> _terminalVisible = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> terminalVisible = FlowKt.asStateFlow(_terminalVisible);
    public static final int $stable = 8;

    private MinisOpenUrlBroker() {
    }

    public final StateFlow<Uri> getPendingUrl() {
        return pendingUrl;
    }

    public final StateFlow<Boolean> getToolSheetVisible() {
        return toolSheetVisible;
    }

    public final StateFlow<Boolean> getTerminalVisible() {
        return terminalVisible;
    }

    public final void offer(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        _pendingUrl.setValue(uri);
    }

    public final void offer(String uriString) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        try {
            Result.Companion companion = Result.INSTANCE;
            MinisOpenUrlBroker minisOpenUrlBroker = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(uriString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Uri parsed = (Uri) objM13175constructorimpl;
        if (parsed != null && isSupportedScheme(parsed.getScheme())) {
            _pendingUrl.setValue(parsed);
        }
    }

    public final void consume() {
        _pendingUrl.setValue(null);
    }

    public final void setToolSheetVisible(boolean visible) {
        _toolSheetVisible.setValue(Boolean.valueOf(visible));
    }

    public final void setTerminalVisible(boolean visible) {
        _terminalVisible.setValue(Boolean.valueOf(visible));
    }

    public final boolean isSupportedScheme(String scheme) {
        if (scheme != null) {
            String s = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s != null) {
                return Intrinsics.areEqual(s, ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(s, ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(s, Routes.ABOUT) || Intrinsics.areEqual(s, "minis");
            }
        }
        return false;
    }

    public final boolean isWebScheme(String scheme) {
        if (scheme != null) {
            String s = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s != null) {
                return Intrinsics.areEqual(s, ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(s, ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(s, Routes.ABOUT);
            }
        }
        return false;
    }
}
