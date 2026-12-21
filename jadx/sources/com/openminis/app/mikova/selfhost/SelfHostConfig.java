package com.openminis.app.mikova.selfhost;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SelfHostConfig.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\nH\u0002J\u001c\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/openminis/app/mikova/selfhost/SelfHostConfig;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/mikova/selfhost/SelfHostState;", "config", "Lkotlinx/coroutines/flow/StateFlow;", "getConfig", "()Lkotlinx/coroutines/flow/StateFlow;", "load", "persist", "", "transform", "Lkotlin/Function1;", "setEnabled", "on", "", "setServerUrl", ImagesContract.URL, "", "setApiKey", "key", "clearApiKey", "apiKey", "testConnection", "Lcom/openminis/app/mikova/selfhost/SelfHostTestResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfHostConfig {
    private static final String FILE = "mikova_selfhost";
    private static final String K_ENABLED = "enabled";
    private static final String K_KEY = "api_key";
    private static final String K_URL = "server_url";
    private static volatile SelfHostConfig shared;
    private final StateFlow<SelfHostState> config;
    private final SharedPreferences prefs;
    private final MutableStateFlow<SelfHostState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SelfHostConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EncryptedPrefsFactory encryptedPrefsFactory = EncryptedPrefsFactory.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.prefs = encryptedPrefsFactory.safeCreate(applicationContext, "mikova_selfhost");
        this.state = StateFlowKt.MutableStateFlow(load());
        this.config = FlowKt.asStateFlow(this.state);
    }

    public final StateFlow<SelfHostState> getConfig() {
        return this.config;
    }

    private final SelfHostState load() {
        boolean z = this.prefs.getBoolean(K_ENABLED, false);
        String string = this.prefs.getString(K_URL, "");
        if (string == null) {
            string = "";
        }
        String string2 = this.prefs.getString(K_KEY, "");
        return new SelfHostState(z, string, !(string2 == null || string2.length() == 0));
    }

    private final void persist(Function1<? super SelfHostState, SelfHostState> transform) {
        SelfHostState next = transform.invoke(this.state.getValue());
        this.state.setValue(next);
        this.prefs.edit().putBoolean(K_ENABLED, next.getEnabled()).putString(K_URL, next.getServerUrl()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfHostState setEnabled$lambda$0(boolean $on, SelfHostState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SelfHostState.copy$default(it, $on, null, false, 6, null);
    }

    public final void setEnabled(final boolean on) {
        persist(new Function1() { // from class: com.openminis.app.mikova.selfhost.SelfHostConfig$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfHostConfig.setEnabled$lambda$0(on, (SelfHostState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfHostState setServerUrl$lambda$1(String $url, SelfHostState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SelfHostState.copy$default(it, false, StringsKt.trim((CharSequence) $url).toString(), false, 5, null);
    }

    public final void setServerUrl(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        persist(new Function1() { // from class: com.openminis.app.mikova.selfhost.SelfHostConfig$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfHostConfig.setServerUrl$lambda$1(url, (SelfHostState) obj);
            }
        });
    }

    public final void setApiKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putString(K_KEY, StringsKt.trim((CharSequence) key).toString()).apply();
        this.state.setValue(SelfHostState.copy$default(this.state.getValue(), false, null, !StringsKt.isBlank(key), 3, null));
    }

    public final void clearApiKey() {
        this.prefs.edit().remove(K_KEY).apply();
        this.state.setValue(SelfHostState.copy$default(this.state.getValue(), false, null, false, 3, null));
    }

    public final String apiKey() {
        String string = this.prefs.getString(K_KEY, "");
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.selfhost.SelfHostConfig$testConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelfHostConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mikova/selfhost/SelfHostTestResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.selfhost.SelfHostConfig$testConnection$2", f = "SelfHostConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfHostTestResult>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfHostConfig.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfHostTestResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SelfHostTestResult selfHostTestResult;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String raw = StringsKt.trim((CharSequence) ((SelfHostState) SelfHostConfig.this.state.getValue()).getServerUrl()).toString();
                    if (StringsKt.isBlank(raw)) {
                        return new SelfHostTestResult(false, "请先填写服务器地址", 0L);
                    }
                    String str = null;
                    if (!StringsKt.startsWith$default(raw, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(raw, "https://", false, 2, (Object) null)) {
                        raw = "https://" + raw;
                    }
                    long t0 = System.currentTimeMillis();
                    HttpURLConnection conn = null;
                    try {
                        try {
                            URLConnection uRLConnectionOpenConnection = new URL(raw).openConnection();
                            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                            HttpURLConnection $this$invokeSuspend_u24lambda_u240 = (HttpURLConnection) uRLConnectionOpenConnection;
                            SelfHostConfig selfHostConfig = SelfHostConfig.this;
                            $this$invokeSuspend_u24lambda_u240.setRequestMethod(ShareTarget.METHOD_GET);
                            $this$invokeSuspend_u24lambda_u240.setConnectTimeout(8000);
                            $this$invokeSuspend_u24lambda_u240.setReadTimeout(8000);
                            $this$invokeSuspend_u24lambda_u240.setRequestProperty(HttpHeaders.ACCEPT, "application/json");
                            String key = selfHostConfig.apiKey();
                            if (!StringsKt.isBlank(key)) {
                                $this$invokeSuspend_u24lambda_u240.setRequestProperty(HttpHeaders.AUTHORIZATION, "Bearer " + key);
                            }
                            conn = $this$invokeSuspend_u24lambda_u240;
                            int code = conn.getResponseCode();
                            long ms = System.currentTimeMillis() - t0;
                            if (200 <= code && code < 300) {
                                selfHostTestResult = new SelfHostTestResult(true, "连接成功 · HTTP " + code, ms);
                            } else {
                                InputStream errorStream = conn.getErrorStream();
                                if (errorStream != null) {
                                    Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                    try {
                                        BufferedReader it = bufferedReader;
                                        String text = TextStreamsKt.readText(it);
                                        CloseableKt.closeFinally(bufferedReader, null);
                                        str = text;
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(bufferedReader, th);
                                            throw th2;
                                        }
                                    }
                                }
                                if (str == null) {
                                    str = "";
                                }
                                String body = StringsKt.take(str, 120);
                                selfHostTestResult = new SelfHostTestResult(false, StringsKt.trim((CharSequence) ("HTTP " + code + StringUtils.SPACE + body)).toString(), ms);
                            }
                        } catch (Exception e) {
                            selfHostTestResult = new SelfHostTestResult(false, StringsKt.take(e.getClass().getSimpleName() + ": " + e.getMessage(), 160), System.currentTimeMillis() - t0);
                            if (0 != 0) {
                            }
                            return selfHostTestResult;
                        }
                        conn.disconnect();
                        return selfHostTestResult;
                    } catch (Throwable th3) {
                        if (0 != 0) {
                            conn.disconnect();
                        }
                        throw th3;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object testConnection(Continuation<? super SelfHostTestResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: compiled from: SelfHostConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/mikova/selfhost/SelfHostConfig$Companion;", "", "<init>", "()V", "FILE", "", "K_ENABLED", "K_URL", "K_KEY", WebAppShortcutRepository.SCOPE_SHARED, "Lcom/openminis/app/mikova/selfhost/SelfHostConfig;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SelfHostConfig shared(Context context) {
            SelfHostConfig it;
            Intrinsics.checkNotNullParameter(context, "context");
            SelfHostConfig selfHostConfig = SelfHostConfig.shared;
            if (selfHostConfig == null) {
                synchronized (this) {
                    it = SelfHostConfig.shared;
                    if (it == null) {
                        it = new SelfHostConfig(context);
                        Companion companion = SelfHostConfig.INSTANCE;
                        SelfHostConfig.shared = it;
                    }
                }
                return it;
            }
            return selfHostConfig;
        }
    }
}
