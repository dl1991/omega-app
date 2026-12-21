package com.openminis.app.debug;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.ComposerHintCarouselKt;
import com.openminis.app.ui.chat.ContextUsageHint;
import com.openminis.app.ui.chat.DebugUsageHint;
import com.openminis.app.ui.chat.UsageHintPage;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UsageHintDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/debug/UsageHintDebugMethods;", "", "<init>", "()V", "show", "Lorg/json/JSONObject;", "context", "Landroid/content/Context;", "params", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageHintDebugMethods {
    public static final int $stable = 0;
    public static final UsageHintDebugMethods INSTANCE = new UsageHintDebugMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.UsageHintDebugMethods$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageHintDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.UsageHintDebugMethods", f = "UsageHintDebugMethods.kt", i = {0}, l = {44}, m = "show", n = {"sessionId"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsageHintDebugMethods.this.show(null, null, (Continuation) this);
        }
    }

    private UsageHintDebugMethods() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object show(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        DebugUsageHint.Quota quota;
        Object objWithContext;
        String sessionId;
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
                MinisApp applicationContext = context.getApplicationContext();
                MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
                if (app == null) {
                    throw new RPCException(-32000, "Application is not MinisApp");
                }
                ChatViewModelStore store = ChatViewModelStore.INSTANCE;
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String activeSessionId = strOptString;
                if (activeSessionId == null && (activeSessionId = store.getActiveSessionId()) == null) {
                    throw new RPCException(-32000, "No chat is on screen (activeSessionId is null) and no sessionId was given");
                }
                String sessionId2 = activeSessionId;
                int percent = params.optInt("percent", 75);
                int window = params.optInt("windowTokens", 200000);
                String quotaMode = params.optString("quota", "sample");
                String strOptString2 = params.optString("quotaText", "");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                String custom = strOptString2;
                if (custom != null) {
                    String strOptString3 = params.optString("quotaHighlight", "");
                    if (strOptString3.length() == 0) {
                        strOptString3 = null;
                    }
                    quota = new DebugUsageHint.Quota(custom, strOptString3, DebugUsageHint.INSTANCE.tierOf(params.optString("quotaTier", "normal")));
                } else {
                    quota = (Intrinsics.areEqual(quotaMode, "none") || Intrinsics.areEqual(quotaMode, "live")) ? null : DebugUsageHint.Quota.copy$default(DebugUsageHint.INSTANCE.getSAMPLE_QUOTA(), (String) null, (String) null, DebugUsageHint.INSTANCE.tierOf(params.optString("quotaTier", "normal")), 3, (Object) null);
                }
                CoroutineContext main = Dispatchers.getMain();
                UsageHintDebugMethods$show$hint$1 usageHintDebugMethods$show$hint$1 = new UsageHintDebugMethods$show$hint$1(store, sessionId2, app, percent, window, quota, quotaMode, null);
                anonymousClass1.L$0 = sessionId2;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(main, usageHintDebugMethods$show$hint$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId = sessionId2;
                break;
                break;
            case 1:
                sessionId = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ContextUsageHint hint = (ContextUsageHint) objWithContext;
        if (hint == null) {
            throw new RPCException(-32000, "refused (not a DEV_TOOLS build)");
        }
        JSONObject $this$show_u24lambda_u244 = new JSONObject();
        $this$show_u24lambda_u244.put("ok", true);
        $this$show_u24lambda_u244.put("sessionId", sessionId);
        $this$show_u24lambda_u244.put("generation", hint.getGeneration());
        $this$show_u24lambda_u244.put("tier", hint.getTier().name());
        $this$show_u24lambda_u244.put("highlights", new JSONArray((Collection) hint.getHighlights()));
        Object quotaText = hint.getQuotaText();
        if (quotaText == null) {
            quotaText = JSONObject.NULL;
        }
        $this$show_u24lambda_u244.put("quotaText", quotaText);
        $this$show_u24lambda_u244.put("quotaTier", hint.getQuotaTier().name());
        Iterable $this$map$iv = ComposerHintCarouselKt.pages(hint);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UsageHintPage it = (UsageHintPage) item$iv$iv;
            destination$iv$iv.add(it.name());
        }
        $this$show_u24lambda_u244.put("pages", new JSONArray(destination$iv$iv));
        $this$show_u24lambda_u244.put("note", "Shown only while the composer is empty; typing retires it. Each call is a new generation (3 new rounds).");
        return $this$show_u24lambda_u244;
    }
}
