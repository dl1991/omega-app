package com.openminis.app.mibot.vault;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.auth.OAuthCallbackError;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: OAuthPkce.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002&'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010!J \u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/openminis/app/mibot/vault/OAuthPkce;", "", "<init>", "()V", "TAG", "", "DEEP_LINK", "callbacks", "Lkotlinx/coroutines/channels/Channel;", "Lcom/openminis/app/mibot/vault/Pkce$Callback;", "activeDeepLink", RemoteStatus.CANCELLED, "", "resumes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "onDeepLink", "uri", "Landroid/net/Uri;", "cancel", "", "run", KnowledgeIndex.APP, "Landroid/content/Context;", "r", "Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;", "onStep", "Lkotlin/Function1;", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchange", ImagesContract.URL, "code", "verifier", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tc", "ctx", "zh", "en", "Failed", "Cancelled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthPkce {
    public static final String DEEP_LINK = "mibot://openrouter-callback";
    private static final String TAG = "MibotOAuthPkce";
    private static volatile String activeDeepLink;
    private static volatile boolean cancelled;
    public static final OAuthPkce INSTANCE = new OAuthPkce();
    private static final Channel<Pkce.Callback> callbacks = ChannelKt.Channel$default(8, null, null, 6, null);
    private static final MutableStateFlow<Integer> resumes = StateFlowKt.MutableStateFlow(0);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.OAuthPkce$exchange$1, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.OAuthPkce", f = "OAuthPkce.kt", i = {}, l = {140}, m = "exchange", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OAuthPkce.this.exchange(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.OAuthPkce$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.OAuthPkce", f = "OAuthPkce.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {78, 113, ConfigOffloadHandler.EXIT_USER_REJECTED, 129, 130, 136, 136}, m = "run", n = {"this", KnowledgeIndex.APP, "r", "onStep", "authUrl", "exchangeUrl", "deepLink", "label", "kinds", "attempts", "obs", "this", KnowledgeIndex.APP, "r", "onStep", "authUrl", "exchangeUrl", "deepLink", "label", "kinds", "attempts", "server", "obs", "got", "verifier", "t0", "kindIdx", "resumesAtLaunch", "cameBackAt", "this", KnowledgeIndex.APP, "r", "onStep", "authUrl", "exchangeUrl", "deepLink", "label", "kinds", "attempts", "server", "obs", "got", "verifier", "t0", "kindIdx", "this", KnowledgeIndex.APP, "r", "exchangeUrl", "obs", "got", "verifier", "this", KnowledgeIndex.APP, "r", "obs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "I$1", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3"})
    static final class C16381 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C16381(Continuation<? super C16381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OAuthPkce.this.run(null, null, null, this);
        }
    }

    private OAuthPkce() {
    }

    public final boolean onDeepLink(Uri uri) {
        String u;
        if (uri == null || (u = uri.toString()) == null) {
            return false;
        }
        Pkce pkce = Pkce.INSTANCE;
        String str = activeDeepLink;
        if (str == null) {
            str = DEEP_LINK;
        }
        Pkce.Callback cb = pkce.parseCallback(u, str);
        if (cb == null) {
            return false;
        }
        if (activeDeepLink == null) {
            Log.w(TAG, "callback with no flow running (app restarted?) — ignored");
            return true;
        }
        callbacks.mo14678trySendJP2dKIU(cb);
        return true;
    }

    public final void cancel() {
        cancelled = true;
    }

    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mibot/vault/OAuthPkce$Failed;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/mibot/vault/OAuthPkce$Cancelled;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Cancelled extends Exception {
        public static final int $stable = 0;

        public Cancelled() {
            super(RemoteStatus.CANCELLED);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x04d7 A[Catch: all -> 0x074b, TRY_LEAVE, TryCatch #7 {all -> 0x074b, blocks: (B:103:0x04d3, B:105:0x04d7), top: B:256:0x04d3 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:116:0x0535 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0536  */
    /* JADX WARN: Code duplicated, block: B:138:0x0609 A[Catch: all -> 0x06a8, TryCatch #5 {all -> 0x06a8, blocks: (B:130:0x05c1, B:132:0x05c7, B:136:0x05d6, B:127:0x056f, B:128:0x05b6, B:138:0x0609, B:140:0x0623, B:144:0x0633, B:145:0x0659), top: B:252:0x05c1 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0623 A[Catch: all -> 0x06a8, TryCatch #5 {all -> 0x06a8, blocks: (B:130:0x05c1, B:132:0x05c7, B:136:0x05d6, B:127:0x056f, B:128:0x05b6, B:138:0x0609, B:140:0x0623, B:144:0x0633, B:145:0x0659), top: B:252:0x05c1 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0686 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x0688 A[PHI: r5 r22 r25 r26 r44 r45
      0x0688: PHI (r5v7 java.lang.String) = (r5v4 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String), (r5v12 java.lang.String) binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]
      0x0688: PHI (r22v4 java.lang.String) = (r22v2 java.lang.String), (r22v2 java.lang.String), (r22v2 java.lang.String), (r5v2 java.lang.String) binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]
      0x0688: PHI (r25v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r25v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r25v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r25v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r7v6 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]
      0x0688: PHI (r26v3 java.lang.String) = (r26v2 java.lang.String), (r26v2 java.lang.String), (r26v2 java.lang.String), (r8v6 java.lang.String) binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]
      0x0688: PHI (r44v7 java.lang.String) = (r44v6 java.lang.String), (r44v6 java.lang.String), (r44v6 java.lang.String), (r3v2 java.lang.String) binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]
      0x0688: PHI (r45v3 java.lang.Object) = (r45v2 java.lang.Object), (r45v2 java.lang.Object), (r45v2 java.lang.Object), (r4v15 java.lang.Object) binds: [B:149:0x0686, B:141:0x062b, B:147:0x0663, B:136:0x05d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x0727 A[Catch: all -> 0x073d, TryCatch #17 {all -> 0x073d, blocks: (B:164:0x070d, B:165:0x0716, B:168:0x0727, B:169:0x073c), top: B:276:0x04d5 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0840  */
    /* JADX WARN: Code duplicated, block: B:197:0x0869  */
    /* JADX WARN: Code duplicated, block: B:199:0x0879 A[Catch: all -> 0x087f, TRY_LEAVE, TryCatch #18 {all -> 0x087f, blocks: (B:88:0x03aa, B:91:0x03c7, B:92:0x03cc, B:192:0x084c, B:193:0x0859, B:199:0x0879), top: B:277:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:209:0x08cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:210:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:213:0x0900 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x0901  */
    /* JADX WARN: Code duplicated, block: B:224:0x0958 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:225:0x0959  */
    /* JADX WARN: Code duplicated, block: B:256:0x04d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0373  */
    /* JADX WARN: Code duplicated, block: B:84:0x037b A[Catch: all -> 0x085a, TRY_LEAVE, TryCatch #15 {all -> 0x085a, blocks: (B:82:0x0375, B:84:0x037b), top: B:272:0x0375 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x03c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x03c7 A[Catch: all -> 0x087f, TryCatch #18 {all -> 0x087f, blocks: (B:88:0x03aa, B:91:0x03c7, B:92:0x03cc, B:192:0x084c, B:193:0x0859, B:199:0x0879), top: B:277:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0423  */
    /* JADX WARN: Code duplicated, block: B:98:0x044a A[Catch: all -> 0x0827, TryCatch #4 {all -> 0x0827, blocks: (B:94:0x0400, B:96:0x042e, B:98:0x044a, B:100:0x045b, B:99:0x0453), top: B:250:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0453 A[Catch: all -> 0x0827, TryCatch #4 {all -> 0x0827, blocks: (B:94:0x0400, B:96:0x042e, B:98:0x044a, B:100:0x045b, B:99:0x0453), top: B:250:0x0400 }] */
    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25221. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:138:0x0609, B:120:0x0552], limit reached: 284 */
    /* JADX WARN: Type inference failed for: r10v14, names: [kinds], types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v23, names: [obs], types: [androidx.lifecycle.LifecycleEventObserver] */
    /* JADX WARN: Type inference failed for: r10v24, names: [obs], types: [androidx.lifecycle.LifecycleEventObserver] */
    /* JADX WARN: Type inference failed for: r10v27, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r11v31, names: [t0], types: [long] */
    /* JADX WARN: Type inference failed for: r11v34, names: [t0], types: [long] */
    /* JADX WARN: Type inference failed for: r11v35, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v40, names: [r], types: [com.openminis.app.mibot.vault.KeyRecipes$Recipe] */
    /* JADX WARN: Type inference failed for: r1v49, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v10, names: [kinds], types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v16, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r20v28, names: [attempts], types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r20v9, names: [kinds], types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v12, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v15, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r23v16, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r23v2, names: [onStep], types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r23v22 */
    /* JADX WARN: Type inference failed for: r23v3, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7, names: [server], types: [boolean, com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v47, names: [obs], types: [androidx.lifecycle.LifecycleEventObserver] */
    /* JADX WARN: Type inference failed for: r7v48, names: [obs], types: [androidx.lifecycle.LifecycleEventObserver] */
    /* JADX WARN: Type inference failed for: r7v51, names: [obs], types: [androidx.lifecycle.LifecycleEventObserver] */
    /* JADX WARN: Type inference failed for: r7v52, names: [server], types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x0633 -> B:102:0x04d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0688 -> B:102:0x04d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x07c3 -> B:183:0x07e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x0804 -> B:80:0x0371). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(android.content.Context r42, com.openminis.app.mibot.vault.KeyRecipes.Recipe r43, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r44, kotlin.coroutines.Continuation<? super java.lang.String> r45) {
        /*
            Method dump skipped, instruction units count: 2522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.vault.OAuthPkce.run(android.content.Context, com.openminis.app.mibot.vault.KeyRecipes$Recipe, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.OAuthPkce$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.OAuthPkce$run$2", f = "OAuthPkce.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LifecycleEventObserver $obs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16392(LifecycleEventObserver lifecycleEventObserver, Continuation<? super C16392> continuation) {
            super(2, continuation);
            this.$obs = lifecycleEventObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16392(this.$obs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this.$obs);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$8(LifecycleOwner lifecycleOwner, Lifecycle.Event e) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e == Lifecycle.Event.ON_START) {
            resumes.setValue(Integer.valueOf(resumes.getValue().intValue() + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$11(OAuthCallbackError err) {
        Intrinsics.checkNotNullParameter(err, "err");
        Channel<Pkce.Callback> channel = callbacks;
        String description = err.getDescription();
        if (description == null) {
            description = err.getError();
        }
        channel.mo14678trySendJP2dKIU(new Pkce.Callback(null, null, description));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$12(String c, String st) {
        Intrinsics.checkNotNullParameter(c, "c");
        callbacks.mo14678trySendJP2dKIU(new Pkce.Callback(c, st, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.OAuthPkce$run$3, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.OAuthPkce$run$3", f = "OAuthPkce.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LifecycleEventObserver $obs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(LifecycleEventObserver lifecycleEventObserver, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$obs = lifecycleEventObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$obs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver(this.$obs);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.OAuthPkce$exchange$2, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthPkce.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.OAuthPkce$exchange$2", f = "OAuthPkce.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $url;
        final /* synthetic */ String $verifier;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$code = str2;
            this.$verifier = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.$code, this.$verifier, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String text;
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    URLConnection uRLConnectionOpenConnection = new URL(this.$url).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                    conn.setRequestMethod(ShareTarget.METHOD_POST);
                    conn.setDoOutput(true);
                    conn.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
                    conn.setReadTimeout(20000);
                    conn.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                    conn.setRequestProperty("HTTP-Referer", "https://github.com/dl1991/OpenMinis");
                    conn.setRequestProperty("X-Title", OpenRouterAuth.KEY_LABEL);
                    try {
                        OutputStream outputStream = conn.getOutputStream();
                        try {
                            OutputStream it = outputStream;
                            String string = Pkce.INSTANCE.exchangeBody(this.$code, this.$verifier).toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            byte[] bytes = string.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            it.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            Object obj2 = null;
                            CloseableKt.closeFinally(outputStream, null);
                            int rc = conn.getResponseCode();
                            InputStream inputStream = 200 <= rc && rc < 300 ? conn.getInputStream() : conn.getErrorStream();
                            if (inputStream != null) {
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                try {
                                    BufferedReader it2 = bufferedReader;
                                    text = TextStreamsKt.readText(it2);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                text = null;
                            }
                            String str = "";
                            if (text == null) {
                                text = "";
                            }
                            String body = text;
                            if (!(200 <= rc && rc < 300)) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(body).optJSONObject("error");
                                    objM13175constructorimpl = Result.m13175constructorimpl(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null);
                                    break;
                                } catch (Throwable th3) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                }
                                if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    obj2 = objM13175constructorimpl;
                                }
                                String str2 = (String) obj2;
                                if (str2 != null) {
                                    str = str2;
                                }
                                String msg = str;
                                throw new Failed(StringsKt.trim((CharSequence) ("OpenRouter HTTP " + rc + StringUtils.SPACE + StringsKt.take(msg, 80))).toString());
                            }
                            String string2 = new JSONObject(body).getString("key");
                            conn.disconnect();
                            return string2;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(outputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        conn.disconnect();
                        throw th6;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object exchange(String url, String code, String verifier, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(url, code, verifier, null);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    private final String tc(Context ctx, String zh, String en) {
        return LangKt.tc(ctx, zh, en);
    }
}
