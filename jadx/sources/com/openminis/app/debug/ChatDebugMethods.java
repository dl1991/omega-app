package com.openminis.app.debug;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.service.SessionActivityTracker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ \u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u0016\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/debug/ChatDebugMethods;", "", "<init>", "()V", "chat", "Lcom/openminis/app/data/repository/ChatRepository;", "context", "Landroid/content/Context;", "provider", "Lcom/openminis/app/data/repository/ProviderRepository;", "sessionsList", "Lorg/json/JSONObject;", "params", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionsGet", "messagesList", "messageToJson", "m", "Lcom/openminis/app/data/db/MessageEntity;", "includeTools", "", "includeReasoning", "sessionsUsage", "modelsList", "resolveModelDisplay", "", "repo", "modelId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatDebugMethods {
    public static final int $stable = 0;
    public static final ChatDebugMethods INSTANCE = new ChatDebugMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatDebugMethods$messagesList$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatDebugMethods", f = "ChatDebugMethods.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {115, 116}, m = "messagesList", n = {"this", "sessionId", "rolesFilter", "repo", "limit", "offset", "includeTools", "includeReasoning", "this", "sessionId", "rolesFilter", "limit", "offset", "includeTools", "includeReasoning"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0", "Z$1", "L$0", "L$1", "L$2", "I$0", "I$1", "Z$0", "Z$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDebugMethods.this.messagesList(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatDebugMethods$sessionsGet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatDebugMethods", f = "ChatDebugMethods.kt", i = {0, 0, 0, 0, 1, 1}, l = {78, 81}, m = "sessionsGet", n = {"this", "context", "sessionId", "repo", "session", "provRepo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class C00251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00251(Continuation<? super C00251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDebugMethods.this.sessionsGet(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatDebugMethods$sessionsList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatDebugMethods", f = "ChatDebugMethods.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {35, 44}, m = "sessionsList", n = {"this", "context", "repo", "limit", "includeEmpty", "this", "repo", "arr", "emitted", "provRepo", "session", "limit", "includeEmpty"}, s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "Z$0"})
    static final class C00261 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00261(Continuation<? super C00261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDebugMethods.this.sessionsList(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatDebugMethods$sessionsUsage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatDebugMethods", f = "ChatDebugMethods.kt", i = {0, 0, 0, 1, 1}, l = {176, 177}, m = "sessionsUsage", n = {"sessionId", "repo", "perTurn", "sessionId", "perTurn"}, s = {"L$0", "L$1", "Z$0", "L$0", "Z$0"})
    static final class C00271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00271(Continuation<? super C00271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDebugMethods.this.sessionsUsage(null, null, (Continuation) this);
        }
    }

    private ChatDebugMethods() {
    }

    private final ChatRepository chat(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp.getChatRepository();
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    private final ProviderRepository provider(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp.getProviderRepository();
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:28:0x0105 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x0111  */
    /* JADX WARN: Code duplicated, block: B:33:0x0137  */
    /* JADX WARN: Code duplicated, block: B:36:0x0152  */
    /* JADX WARN: Code duplicated, block: B:39:0x017e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0180  */
    /* JADX WARN: Code duplicated, block: B:43:0x018c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0199  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00fb -> B:26:0x0101). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object sessionsList(android.content.Context r19, org.json.JSONObject r20, kotlin.coroutines.Continuation<? super org.json.JSONObject> r21) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.debug.ChatDebugMethods.sessionsList(android.content.Context, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:42:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sessionsGet(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00251 c00251;
        ChatDebugMethods chatDebugMethods;
        Context context2;
        String sessionId;
        ChatRepository repo;
        Object session;
        ChatSessionEntity session2;
        ProviderRepository provRepo;
        Object objLoadMessages;
        ChatSessionEntity session3;
        Object title;
        Object source;
        Object category;
        if (continuation instanceof C00251) {
            c00251 = (C00251) continuation;
            if ((c00251.label & Integer.MIN_VALUE) != 0) {
                c00251.label -= Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(continuation);
            }
        } else {
            c00251 = new C00251(continuation);
        }
        Object $result = c00251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatDebugMethods = this;
                context2 = context;
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                repo = chatDebugMethods.chat(context2);
                ChatDao dao$app_githubDebug = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00251.L$0 = chatDebugMethods;
                c00251.L$1 = context2;
                c00251.L$2 = sessionId;
                c00251.L$3 = repo;
                c00251.label = 1;
                session = dao$app_githubDebug.getSession(sessionId, c00251);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                session2 = (ChatSessionEntity) session;
                if (session2 != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                provRepo = chatDebugMethods.provider(context2);
                ChatDao dao$app_githubDebug2 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00251.L$0 = session2;
                c00251.L$1 = provRepo;
                c00251.L$2 = null;
                c00251.L$3 = null;
                c00251.label = 2;
                objLoadMessages = dao$app_githubDebug2.loadMessages(sessionId, c00251);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                session3 = session2;
                List msgs = (List) objLoadMessages;
                JSONObject $this$sessionsGet_u24lambda_u243 = new JSONObject();
                $this$sessionsGet_u24lambda_u243.put("id", session3.getId());
                title = session3.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u243.put("title", title);
                $this$sessionsGet_u24lambda_u243.put("modelId", session3.getModelId());
                $this$sessionsGet_u24lambda_u243.put("modelName", INSTANCE.resolveModelDisplay(provRepo, session3.getModelId()));
                source = session3.getSource();
                if (source == null) {
                    source = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u243.put("source", source);
                $this$sessionsGet_u24lambda_u243.put("isRunning", SessionActivityTracker.INSTANCE.isProcessing(session3.getId()));
                $this$sessionsGet_u24lambda_u243.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(session3.getId()));
                $this$sessionsGet_u24lambda_u243.put("memoryEnabled", session3.getMemoryEnabled() == 1);
                category = session3.getCategory();
                if (category == null) {
                    category = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u243.put("category", category);
                $this$sessionsGet_u24lambda_u243.put("messageCount", msgs.size());
                $this$sessionsGet_u24lambda_u243.put("createdAt", session3.getCreatedAt());
                $this$sessionsGet_u24lambda_u243.put("updatedAt", session3.getUpdatedAt());
                return $this$sessionsGet_u24lambda_u243;
            case 1:
                repo = (ChatRepository) c00251.L$3;
                sessionId = (String) c00251.L$2;
                context2 = (Context) c00251.L$1;
                chatDebugMethods = (ChatDebugMethods) c00251.L$0;
                ResultKt.throwOnFailure($result);
                session = $result;
                session2 = (ChatSessionEntity) session;
                if (session2 != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                provRepo = chatDebugMethods.provider(context2);
                ChatDao dao$app_githubDebug3 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00251.L$0 = session2;
                c00251.L$1 = provRepo;
                c00251.L$2 = null;
                c00251.L$3 = null;
                c00251.label = 2;
                objLoadMessages = dao$app_githubDebug3.loadMessages(sessionId, c00251);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                session3 = session2;
                List msgs2 = (List) objLoadMessages;
                JSONObject $this$sessionsGet_u24lambda_u244 = new JSONObject();
                $this$sessionsGet_u24lambda_u244.put("id", session3.getId());
                title = session3.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u244.put("title", title);
                $this$sessionsGet_u24lambda_u244.put("modelId", session3.getModelId());
                $this$sessionsGet_u24lambda_u244.put("modelName", INSTANCE.resolveModelDisplay(provRepo, session3.getModelId()));
                source = session3.getSource();
                if (source == null) {
                    source = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u244.put("source", source);
                $this$sessionsGet_u24lambda_u244.put("isRunning", SessionActivityTracker.INSTANCE.isProcessing(session3.getId()));
                $this$sessionsGet_u24lambda_u244.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(session3.getId()));
                $this$sessionsGet_u24lambda_u244.put("memoryEnabled", session3.getMemoryEnabled() == 1);
                category = session3.getCategory();
                if (category == null) {
                    category = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u244.put("category", category);
                $this$sessionsGet_u24lambda_u244.put("messageCount", msgs2.size());
                $this$sessionsGet_u24lambda_u244.put("createdAt", session3.getCreatedAt());
                $this$sessionsGet_u24lambda_u244.put("updatedAt", session3.getUpdatedAt());
                return $this$sessionsGet_u24lambda_u244;
            case 2:
                ProviderRepository provRepo2 = (ProviderRepository) c00251.L$1;
                session3 = (ChatSessionEntity) c00251.L$0;
                ResultKt.throwOnFailure($result);
                provRepo = provRepo2;
                objLoadMessages = $result;
                List msgs3 = (List) objLoadMessages;
                JSONObject $this$sessionsGet_u24lambda_u245 = new JSONObject();
                $this$sessionsGet_u24lambda_u245.put("id", session3.getId());
                title = session3.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u245.put("title", title);
                $this$sessionsGet_u24lambda_u245.put("modelId", session3.getModelId());
                $this$sessionsGet_u24lambda_u245.put("modelName", INSTANCE.resolveModelDisplay(provRepo, session3.getModelId()));
                source = session3.getSource();
                if (source == null) {
                    source = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u245.put("source", source);
                $this$sessionsGet_u24lambda_u245.put("isRunning", SessionActivityTracker.INSTANCE.isProcessing(session3.getId()));
                $this$sessionsGet_u24lambda_u245.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(session3.getId()));
                $this$sessionsGet_u24lambda_u245.put("memoryEnabled", session3.getMemoryEnabled() == 1);
                category = session3.getCategory();
                if (category == null) {
                    category = JSONObject.NULL;
                }
                $this$sessionsGet_u24lambda_u245.put("category", category);
                $this$sessionsGet_u24lambda_u245.put("messageCount", msgs3.size());
                $this$sessionsGet_u24lambda_u245.put("createdAt", session3.getCreatedAt());
                $this$sessionsGet_u24lambda_u245.put("updatedAt", session3.getUpdatedAt());
                return $this$sessionsGet_u24lambda_u245;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x019d  */
    /* JADX WARN: Code duplicated, block: B:50:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01db  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0216  */
    /* JADX WARN: Code duplicated, block: B:68:0x021e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0220  */
    /* JADX WARN: Code duplicated, block: B:73:0x024c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object messagesList(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        Set it;
        boolean includeTools;
        Object session;
        Set rolesFilter;
        ChatRepository repo;
        int limit;
        String sessionId;
        ChatDebugMethods chatDebugMethods;
        boolean includeTools2;
        int offset;
        Object objLoadMessages;
        boolean includeReasoning;
        boolean includeReasoning2;
        List filtered;
        JSONArray arr;
        boolean z;
        Collection destination$iv$iv;
        MessageEntity it2;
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
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String sessionId2 = strOptString;
                int limit2 = RangesKt.coerceIn(params.optInt("limit", 200), 1, 1000);
                int offset2 = RangesKt.coerceAtLeast(params.optInt("offset", 0), 0);
                JSONArray rolesArr = params.optJSONArray("roles");
                if (rolesArr != null) {
                    Iterable $this$map$iv = RangesKt.until(0, rolesArr.length());
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    IntIterator it3 = $this$map$iv.iterator();
                    while (it3.hasNext()) {
                        int item$iv$iv = it3.nextInt();
                        destination$iv$iv2.add(rolesArr.optString(item$iv$iv));
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv2;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        String it4 = (String) element$iv$iv;
                        Intrinsics.checkNotNull(it4);
                        if (it4.length() > 0) {
                            destination$iv$iv3.add(element$iv$iv);
                        }
                    }
                    it = CollectionsKt.toSet((List) destination$iv$iv3);
                    if (!(!it.isEmpty())) {
                        it = null;
                    }
                } else {
                    it = null;
                }
                includeTools = params.optBoolean("includeTools", true);
                boolean includeReasoning3 = params.optBoolean("includeReasoning", false);
                ChatRepository repo2 = chat(context);
                ChatDao dao$app_githubDebug = repo2.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = sessionId2;
                anonymousClass1.L$2 = it;
                anonymousClass1.L$3 = repo2;
                anonymousClass1.I$0 = limit2;
                anonymousClass1.I$1 = offset2;
                anonymousClass1.Z$0 = includeTools;
                anonymousClass1.Z$1 = includeReasoning3;
                anonymousClass1.label = 1;
                session = dao$app_githubDebug.getSession(sessionId2, anonymousClass1);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rolesFilter = it;
                repo = repo2;
                limit = limit2;
                sessionId = sessionId2;
                chatDebugMethods = this;
                includeTools2 = includeReasoning3;
                offset = offset2;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug2 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                anonymousClass1.L$0 = chatDebugMethods;
                anonymousClass1.L$1 = sessionId;
                anonymousClass1.L$2 = rolesFilter;
                anonymousClass1.L$3 = null;
                anonymousClass1.I$0 = limit;
                anonymousClass1.I$1 = offset;
                anonymousClass1.Z$0 = includeTools;
                anonymousClass1.Z$1 = includeTools2;
                anonymousClass1.label = 2;
                objLoadMessages = dao$app_githubDebug2.loadMessages(sessionId, anonymousClass1);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                includeReasoning = includeTools2;
                includeReasoning2 = includeTools;
                filtered = (List) objLoadMessages;
                if (rolesFilter != null) {
                    List $this$filterTo$iv$iv2 = filtered;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                        it2 = (MessageEntity) element$iv$iv2;
                        if (rolesFilter.contains(it2.getRole())) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    filtered = (List) destination$iv$iv;
                }
                List<MessageEntity> sliced = CollectionsKt.take(CollectionsKt.drop(filtered, offset), limit);
                arr = new JSONArray();
                for (MessageEntity m : sliced) {
                    if (includeReasoning2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arr.put(chatDebugMethods.messageToJson(m, z, includeReasoning));
                }
                JSONObject $this$messagesList_u24lambda_u249 = new JSONObject();
                $this$messagesList_u24lambda_u249.put("sessionId", sessionId);
                $this$messagesList_u24lambda_u249.put("totalCount", filtered.size());
                $this$messagesList_u24lambda_u249.put("count", arr.length());
                $this$messagesList_u24lambda_u249.put("messages", arr);
                return $this$messagesList_u24lambda_u249;
            case 1:
                includeTools2 = anonymousClass1.Z$1;
                boolean includeTools3 = anonymousClass1.Z$0;
                int offset3 = anonymousClass1.I$1;
                int limit3 = anonymousClass1.I$0;
                ChatRepository repo3 = (ChatRepository) anonymousClass1.L$3;
                Set rolesFilter2 = (Set) anonymousClass1.L$2;
                String sessionId3 = (String) anonymousClass1.L$1;
                ChatDebugMethods chatDebugMethods2 = (ChatDebugMethods) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                repo = repo3;
                session = $result;
                sessionId = sessionId3;
                offset = offset3;
                chatDebugMethods = chatDebugMethods2;
                limit = limit3;
                includeTools = includeTools3;
                rolesFilter = rolesFilter2;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug3 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                anonymousClass1.L$0 = chatDebugMethods;
                anonymousClass1.L$1 = sessionId;
                anonymousClass1.L$2 = rolesFilter;
                anonymousClass1.L$3 = null;
                anonymousClass1.I$0 = limit;
                anonymousClass1.I$1 = offset;
                anonymousClass1.Z$0 = includeTools;
                anonymousClass1.Z$1 = includeTools2;
                anonymousClass1.label = 2;
                objLoadMessages = dao$app_githubDebug3.loadMessages(sessionId, anonymousClass1);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                includeReasoning = includeTools2;
                includeReasoning2 = includeTools;
                filtered = (List) objLoadMessages;
                if (rolesFilter != null) {
                    List $this$filterTo$iv$iv3 = filtered;
                    destination$iv$iv = new ArrayList();
                    while (r16.hasNext()) {
                        it2 = (MessageEntity) element$iv$iv2;
                        if (rolesFilter.contains(it2.getRole())) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    filtered = (List) destination$iv$iv;
                }
                List<MessageEntity> sliced2 = CollectionsKt.take(CollectionsKt.drop(filtered, offset), limit);
                arr = new JSONArray();
                while (r9.hasNext()) {
                    if (includeReasoning2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arr.put(chatDebugMethods.messageToJson(m, z, includeReasoning));
                }
                JSONObject $this$messagesList_u24lambda_u2410 = new JSONObject();
                $this$messagesList_u24lambda_u2410.put("sessionId", sessionId);
                $this$messagesList_u24lambda_u2410.put("totalCount", filtered.size());
                $this$messagesList_u24lambda_u2410.put("count", arr.length());
                $this$messagesList_u24lambda_u2410.put("messages", arr);
                return $this$messagesList_u24lambda_u2410;
            case 2:
                includeReasoning = anonymousClass1.Z$1;
                includeReasoning2 = anonymousClass1.Z$0;
                offset = anonymousClass1.I$1;
                limit = anonymousClass1.I$0;
                rolesFilter = (Set) anonymousClass1.L$2;
                sessionId = (String) anonymousClass1.L$1;
                chatDebugMethods = (ChatDebugMethods) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objLoadMessages = $result;
                filtered = (List) objLoadMessages;
                if (rolesFilter != null) {
                    List $this$filterTo$iv$iv4 = filtered;
                    destination$iv$iv = new ArrayList();
                    while (r16.hasNext()) {
                        it2 = (MessageEntity) element$iv$iv2;
                        if (rolesFilter.contains(it2.getRole())) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    filtered = (List) destination$iv$iv;
                }
                List<MessageEntity> sliced3 = CollectionsKt.take(CollectionsKt.drop(filtered, offset), limit);
                arr = new JSONArray();
                while (r9.hasNext()) {
                    if (includeReasoning2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arr.put(chatDebugMethods.messageToJson(m, z, includeReasoning));
                }
                JSONObject $this$messagesList_u24lambda_u2411 = new JSONObject();
                $this$messagesList_u24lambda_u2411.put("sessionId", sessionId);
                $this$messagesList_u24lambda_u2411.put("totalCount", filtered.size());
                $this$messagesList_u24lambda_u2411.put("count", arr.length());
                $this$messagesList_u24lambda_u2411.put("messages", arr);
                return $this$messagesList_u24lambda_u2411;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:84:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final JSONObject messageToJson(MessageEntity m, boolean includeTools, boolean includeReasoning) throws JSONException {
        JSONArray parts;
        Object jSONObject;
        String strOptString;
        JSONObject obj = new JSONObject();
        obj.put("id", m.getId());
        obj.put("role", m.getRole());
        obj.put("createdAt", m.getCreatedAt());
        try {
            parts = new JSONArray(m.getPartsJson());
        } catch (Exception e) {
            parts = null;
        }
        if (parts != null) {
            obj.put("parts", parts);
            StringBuilder sb = new StringBuilder();
            JSONArray tools = new JSONArray();
            JSONArray attachments = new JSONArray();
            int length = parts.length();
            for (int i = 0; i < length; i++) {
                JSONObject p = parts.optJSONObject(i);
                if (p != null && (strOptString = p.optString("type")) != null) {
                    switch (strOptString.hashCode()) {
                        case -1963501277:
                            if (strOptString.equals("attachment")) {
                                attachments.put(p);
                            }
                            break;
                        case -983248288:
                            if (strOptString.equals("tool_use")) {
                                if (includeTools) {
                                    tools.put(p);
                                }
                            }
                            break;
                        case -416479067:
                            if (strOptString.equals("tool_call")) {
                                if (includeTools) {
                                    tools.put(p);
                                }
                            }
                            break;
                        case -371072860:
                            if (strOptString.equals("tool_result") && includeTools) {
                                tools.put(p);
                            }
                            break;
                        case 3143036:
                            if (strOptString.equals("file")) {
                                attachments.put(p);
                            }
                            break;
                        case 3556653:
                            if (strOptString.equals("text")) {
                                sb.append(p.optString("value", ""));
                            }
                            break;
                        case 100313435:
                            if (strOptString.equals("image")) {
                                attachments.put(p);
                            }
                            break;
                    }
                }
            }
            if (sb.length() > 0) {
                obj.put("content", sb.toString());
            }
            if (tools.length() > 0) {
                obj.put("toolCalls", tools);
            }
            if (attachments.length() > 0) {
                obj.put("attachments", attachments);
            }
        } else {
            obj.put("content", m.getPartsJson());
        }
        String it = m.getTokenUsage();
        if (it != null) {
            try {
                jSONObject = new JSONObject(it);
            } catch (Exception e2) {
                jSONObject = it;
            }
            obj.put("tokenUsage", jSONObject);
        }
        if (includeReasoning) {
            Object reasoningContent = m.getReasoningContent();
            if (reasoningContent == null) {
                reasoningContent = JSONObject.NULL;
            }
            obj.put("reasoningContent", reasoningContent);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object sessionsUsage(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00271 c00271;
        ChatRepository repo;
        boolean perTurn;
        Object obj;
        String sessionId;
        Object objLoadMessages;
        Ref.LongRef totalIn;
        Ref.LongRef totalOut;
        Ref.LongRef totalCacheCreate;
        Ref.LongRef totalCacheRead;
        Ref.LongRef totalReasoning;
        Ref.IntRef turnCount;
        JSONArray turnsArr;
        Iterator it;
        boolean perTurn2;
        Object turnsArr2;
        JSONObject $this$sessionsUsage_u24lambda_u2415;
        MessageEntity m;
        String raw;
        Ref.IntRef turnCount2;
        JSONArray turnsArr3;
        Ref.LongRef totalCacheRead2;
        Ref.LongRef totalReasoning2;
        long ti;
        boolean perTurn3;
        long to;
        Ref.LongRef totalCacheCreate2;
        long tcc;
        long tcr;
        long tr;
        Ref.LongRef totalIn2;
        if (continuation instanceof C00271) {
            c00271 = (C00271) continuation;
            if ((c00271.label & Integer.MIN_VALUE) != 0) {
                c00271.label -= Integer.MIN_VALUE;
            } else {
                c00271 = new C00271(continuation);
            }
        } else {
            c00271 = new C00271(continuation);
        }
        C00271 c00272 = c00271;
        Object $result = c00272.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str = "sessionId";
        switch (c00272.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String sessionId2 = strOptString;
                boolean perTurn4 = params.optBoolean("perTurn", false);
                ChatRepository repo2 = chat(context);
                ChatDao dao$app_githubDebug = repo2.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00272.L$0 = sessionId2;
                c00272.L$1 = repo2;
                c00272.Z$0 = perTurn4;
                c00272.label = 1;
                Object session = dao$app_githubDebug.getSession(sessionId2, c00272);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                repo = repo2;
                perTurn = perTurn4;
                obj = session;
                sessionId = sessionId2;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug2 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00272.L$0 = sessionId;
                c00272.L$1 = null;
                c00272.Z$0 = perTurn;
                c00272.label = 2;
                objLoadMessages = dao$app_githubDebug2.loadMessages(sessionId, c00272);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List msgs = (List) objLoadMessages;
                totalIn = new Ref.LongRef();
                totalOut = new Ref.LongRef();
                totalCacheCreate = new Ref.LongRef();
                totalCacheRead = new Ref.LongRef();
                totalReasoning = new Ref.LongRef();
                turnCount = new Ref.IntRef();
                turnsArr = new JSONArray();
                it = msgs.iterator();
                while (true) {
                    c00272 = c00272;
                    $result = $result;
                    if (it.hasNext()) {
                        m = (MessageEntity) it.next();
                        str = str;
                        sessionId = sessionId;
                        if (Intrinsics.areEqual(m.getRole(), "assistant")) {
                            raw = m.getTokenUsage();
                            if (raw != null) {
                                try {
                                    JSONObject usage = new JSONObject(raw);
                                    turnCount2 = turnCount;
                                    turnsArr3 = turnsArr;
                                    totalCacheRead2 = totalCacheRead;
                                    totalReasoning2 = totalReasoning;
                                    ti = usage.optLong("inputTokens", usage.optLong("input_tokens", 0L));
                                    perTurn3 = perTurn;
                                    to = usage.optLong("outputTokens", usage.optLong("output_tokens", 0L));
                                    totalCacheCreate2 = totalCacheCreate;
                                    tcc = usage.optLong("cacheCreationTokens", usage.optLong("cache_creation_tokens", 0L));
                                    tcr = usage.optLong("cacheReadTokens", usage.optLong("cache_read_tokens", usage.optLong("prompt_cache_hit_tokens", 0L)));
                                    tr = usage.optLong("reasoningTokens", usage.optLong("reasoning_tokens", 0L));
                                    totalIn.element += ti;
                                    totalOut.element += to;
                                    totalIn2 = totalIn;
                                    totalCacheCreate2.element += tcc;
                                    totalCacheRead2.element += tcr;
                                    totalReasoning2.element += tr;
                                    turnCount2.element++;
                                    if (!perTurn3) {
                                        turnsArr = turnsArr3;
                                        totalIn = totalIn2;
                                        totalCacheCreate = totalCacheCreate2;
                                        perTurn = perTurn3;
                                        totalCacheRead = totalCacheRead2;
                                        turnCount = turnCount2;
                                        totalReasoning = totalReasoning2;
                                    } else {
                                        JSONObject $this$sessionsUsage_u24lambda_u2413 = new JSONObject();
                                        $this$sessionsUsage_u24lambda_u2413.put("messageId", m.getId());
                                        $this$sessionsUsage_u24lambda_u2413.put("createdAt", m.getCreatedAt());
                                        $this$sessionsUsage_u24lambda_u2413.put("inputTokens", ti);
                                        $this$sessionsUsage_u24lambda_u2413.put("outputTokens", to);
                                        $this$sessionsUsage_u24lambda_u2413.put("cacheCreationTokens", tcc);
                                        $this$sessionsUsage_u24lambda_u2413.put("cacheReadTokens", tcr);
                                        $this$sessionsUsage_u24lambda_u2413.put("reasoningTokens", tr);
                                        turnsArr3.put($this$sessionsUsage_u24lambda_u2413);
                                        turnsArr = turnsArr3;
                                        totalIn = totalIn2;
                                        totalCacheCreate = totalCacheCreate2;
                                        perTurn = perTurn3;
                                        totalCacheRead = totalCacheRead2;
                                        turnCount = turnCount2;
                                        totalReasoning = totalReasoning2;
                                    }
                                } catch (Exception e) {
                                    turnsArr = turnsArr;
                                    totalIn = totalIn;
                                    totalCacheCreate = totalCacheCreate;
                                    perTurn = perTurn;
                                    totalCacheRead = totalCacheRead;
                                    turnCount = turnCount;
                                    totalReasoning = totalReasoning;
                                }
                            }
                        } else {
                            totalIn = totalIn;
                        }
                    } else {
                        perTurn2 = perTurn;
                        Ref.LongRef totalIn3 = totalIn;
                        turnsArr2 = turnsArr;
                        JSONObject $this$sessionsUsage_u24lambda_u2414 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2414.put("inputTokens", totalIn3.element);
                        $this$sessionsUsage_u24lambda_u2414.put("outputTokens", totalOut.element);
                        $this$sessionsUsage_u24lambda_u2414.put("cacheCreationTokens", totalCacheCreate.element);
                        $this$sessionsUsage_u24lambda_u2414.put("cacheReadTokens", totalCacheRead.element);
                        $this$sessionsUsage_u24lambda_u2414.put("reasoningTokens", totalReasoning.element);
                        $this$sessionsUsage_u24lambda_u2414.put("turnCount", turnCount.element);
                        $this$sessionsUsage_u24lambda_u2415 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2415.put(str, sessionId);
                        $this$sessionsUsage_u24lambda_u2415.put("totals", $this$sessionsUsage_u24lambda_u2414);
                        if (perTurn2) {
                            $this$sessionsUsage_u24lambda_u2415.put("turns", turnsArr2);
                        }
                        return $this$sessionsUsage_u24lambda_u2415;
                    }
                }
                break;
            case 1:
                perTurn = c00272.Z$0;
                repo = (ChatRepository) c00272.L$1;
                sessionId = (String) c00272.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug3 = repo.getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00272.L$0 = sessionId;
                c00272.L$1 = null;
                c00272.Z$0 = perTurn;
                c00272.label = 2;
                objLoadMessages = dao$app_githubDebug3.loadMessages(sessionId, c00272);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List msgs2 = (List) objLoadMessages;
                totalIn = new Ref.LongRef();
                totalOut = new Ref.LongRef();
                totalCacheCreate = new Ref.LongRef();
                totalCacheRead = new Ref.LongRef();
                totalReasoning = new Ref.LongRef();
                turnCount = new Ref.IntRef();
                turnsArr = new JSONArray();
                it = msgs2.iterator();
                while (true) {
                    c00272 = c00272;
                    $result = $result;
                    if (it.hasNext()) {
                        m = (MessageEntity) it.next();
                        str = str;
                        sessionId = sessionId;
                        if (Intrinsics.areEqual(m.getRole(), "assistant")) {
                            raw = m.getTokenUsage();
                            if (raw != null) {
                                JSONObject usage2 = new JSONObject(raw);
                                turnCount2 = turnCount;
                                turnsArr3 = turnsArr;
                                totalCacheRead2 = totalCacheRead;
                                totalReasoning2 = totalReasoning;
                                ti = usage2.optLong("inputTokens", usage2.optLong("input_tokens", 0L));
                                perTurn3 = perTurn;
                                to = usage2.optLong("outputTokens", usage2.optLong("output_tokens", 0L));
                                totalCacheCreate2 = totalCacheCreate;
                                tcc = usage2.optLong("cacheCreationTokens", usage2.optLong("cache_creation_tokens", 0L));
                                tcr = usage2.optLong("cacheReadTokens", usage2.optLong("cache_read_tokens", usage2.optLong("prompt_cache_hit_tokens", 0L)));
                                tr = usage2.optLong("reasoningTokens", usage2.optLong("reasoning_tokens", 0L));
                                totalIn.element += ti;
                                totalOut.element += to;
                                totalIn2 = totalIn;
                                totalCacheCreate2.element += tcc;
                                totalCacheRead2.element += tcr;
                                totalReasoning2.element += tr;
                                turnCount2.element++;
                                if (!perTurn3) {
                                    turnsArr = turnsArr3;
                                    totalIn = totalIn2;
                                    totalCacheCreate = totalCacheCreate2;
                                    perTurn = perTurn3;
                                    totalCacheRead = totalCacheRead2;
                                    turnCount = turnCount2;
                                    totalReasoning = totalReasoning2;
                                } else {
                                    JSONObject $this$sessionsUsage_u24lambda_u2416 = new JSONObject();
                                    $this$sessionsUsage_u24lambda_u2416.put("messageId", m.getId());
                                    $this$sessionsUsage_u24lambda_u2416.put("createdAt", m.getCreatedAt());
                                    $this$sessionsUsage_u24lambda_u2416.put("inputTokens", ti);
                                    $this$sessionsUsage_u24lambda_u2416.put("outputTokens", to);
                                    $this$sessionsUsage_u24lambda_u2416.put("cacheCreationTokens", tcc);
                                    $this$sessionsUsage_u24lambda_u2416.put("cacheReadTokens", tcr);
                                    $this$sessionsUsage_u24lambda_u2416.put("reasoningTokens", tr);
                                    turnsArr3.put($this$sessionsUsage_u24lambda_u2416);
                                    turnsArr = turnsArr3;
                                    totalIn = totalIn2;
                                    totalCacheCreate = totalCacheCreate2;
                                    perTurn = perTurn3;
                                    totalCacheRead = totalCacheRead2;
                                    turnCount = turnCount2;
                                    totalReasoning = totalReasoning2;
                                }
                            }
                        } else {
                            totalIn = totalIn;
                        }
                    } else {
                        perTurn2 = perTurn;
                        Ref.LongRef totalIn4 = totalIn;
                        turnsArr2 = turnsArr;
                        JSONObject $this$sessionsUsage_u24lambda_u2417 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2417.put("inputTokens", totalIn4.element);
                        $this$sessionsUsage_u24lambda_u2417.put("outputTokens", totalOut.element);
                        $this$sessionsUsage_u24lambda_u2417.put("cacheCreationTokens", totalCacheCreate.element);
                        $this$sessionsUsage_u24lambda_u2417.put("cacheReadTokens", totalCacheRead.element);
                        $this$sessionsUsage_u24lambda_u2417.put("reasoningTokens", totalReasoning.element);
                        $this$sessionsUsage_u24lambda_u2417.put("turnCount", turnCount.element);
                        $this$sessionsUsage_u24lambda_u2415 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2415.put(str, sessionId);
                        $this$sessionsUsage_u24lambda_u2415.put("totals", $this$sessionsUsage_u24lambda_u2417);
                        if (perTurn2) {
                            $this$sessionsUsage_u24lambda_u2415.put("turns", turnsArr2);
                        }
                        return $this$sessionsUsage_u24lambda_u2415;
                    }
                }
                break;
            case 2:
                boolean perTurn5 = c00272.Z$0;
                String sessionId3 = (String) c00272.L$0;
                ResultKt.throwOnFailure($result);
                objLoadMessages = $result;
                sessionId = sessionId3;
                perTurn = perTurn5;
                List msgs3 = (List) objLoadMessages;
                totalIn = new Ref.LongRef();
                totalOut = new Ref.LongRef();
                totalCacheCreate = new Ref.LongRef();
                totalCacheRead = new Ref.LongRef();
                totalReasoning = new Ref.LongRef();
                turnCount = new Ref.IntRef();
                turnsArr = new JSONArray();
                it = msgs3.iterator();
                while (true) {
                    c00272 = c00272;
                    $result = $result;
                    if (it.hasNext()) {
                        m = (MessageEntity) it.next();
                        str = str;
                        sessionId = sessionId;
                        if (Intrinsics.areEqual(m.getRole(), "assistant")) {
                            raw = m.getTokenUsage();
                            if (raw != null) {
                                JSONObject usage3 = new JSONObject(raw);
                                turnCount2 = turnCount;
                                turnsArr3 = turnsArr;
                                totalCacheRead2 = totalCacheRead;
                                totalReasoning2 = totalReasoning;
                                ti = usage3.optLong("inputTokens", usage3.optLong("input_tokens", 0L));
                                perTurn3 = perTurn;
                                to = usage3.optLong("outputTokens", usage3.optLong("output_tokens", 0L));
                                totalCacheCreate2 = totalCacheCreate;
                                tcc = usage3.optLong("cacheCreationTokens", usage3.optLong("cache_creation_tokens", 0L));
                                tcr = usage3.optLong("cacheReadTokens", usage3.optLong("cache_read_tokens", usage3.optLong("prompt_cache_hit_tokens", 0L)));
                                tr = usage3.optLong("reasoningTokens", usage3.optLong("reasoning_tokens", 0L));
                                totalIn.element += ti;
                                totalOut.element += to;
                                totalIn2 = totalIn;
                                totalCacheCreate2.element += tcc;
                                totalCacheRead2.element += tcr;
                                totalReasoning2.element += tr;
                                turnCount2.element++;
                                if (!perTurn3) {
                                    turnsArr = turnsArr3;
                                    totalIn = totalIn2;
                                    totalCacheCreate = totalCacheCreate2;
                                    perTurn = perTurn3;
                                    totalCacheRead = totalCacheRead2;
                                    turnCount = turnCount2;
                                    totalReasoning = totalReasoning2;
                                } else {
                                    JSONObject $this$sessionsUsage_u24lambda_u2418 = new JSONObject();
                                    $this$sessionsUsage_u24lambda_u2418.put("messageId", m.getId());
                                    $this$sessionsUsage_u24lambda_u2418.put("createdAt", m.getCreatedAt());
                                    $this$sessionsUsage_u24lambda_u2418.put("inputTokens", ti);
                                    $this$sessionsUsage_u24lambda_u2418.put("outputTokens", to);
                                    $this$sessionsUsage_u24lambda_u2418.put("cacheCreationTokens", tcc);
                                    $this$sessionsUsage_u24lambda_u2418.put("cacheReadTokens", tcr);
                                    $this$sessionsUsage_u24lambda_u2418.put("reasoningTokens", tr);
                                    turnsArr3.put($this$sessionsUsage_u24lambda_u2418);
                                    turnsArr = turnsArr3;
                                    totalIn = totalIn2;
                                    totalCacheCreate = totalCacheCreate2;
                                    perTurn = perTurn3;
                                    totalCacheRead = totalCacheRead2;
                                    turnCount = turnCount2;
                                    totalReasoning = totalReasoning2;
                                }
                            }
                        } else {
                            totalIn = totalIn;
                        }
                    } else {
                        perTurn2 = perTurn;
                        Ref.LongRef totalIn5 = totalIn;
                        turnsArr2 = turnsArr;
                        JSONObject $this$sessionsUsage_u24lambda_u2419 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2419.put("inputTokens", totalIn5.element);
                        $this$sessionsUsage_u24lambda_u2419.put("outputTokens", totalOut.element);
                        $this$sessionsUsage_u24lambda_u2419.put("cacheCreationTokens", totalCacheCreate.element);
                        $this$sessionsUsage_u24lambda_u2419.put("cacheReadTokens", totalCacheRead.element);
                        $this$sessionsUsage_u24lambda_u2419.put("reasoningTokens", totalReasoning.element);
                        $this$sessionsUsage_u24lambda_u2419.put("turnCount", turnCount.element);
                        $this$sessionsUsage_u24lambda_u2415 = new JSONObject();
                        $this$sessionsUsage_u24lambda_u2415.put(str, sessionId);
                        $this$sessionsUsage_u24lambda_u2415.put("totals", $this$sessionsUsage_u24lambda_u2419);
                        if (perTurn2) {
                            $this$sessionsUsage_u24lambda_u2415.put("turns", turnsArr2);
                        }
                        return $this$sessionsUsage_u24lambda_u2415;
                    }
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final JSONObject modelsList(Context context, JSONObject params) throws JSONException {
        Object next;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean includeHidden = params.optBoolean("includeHidden", false);
        boolean includeDisabled = params.optBoolean("includeDisabled", false);
        ProviderConfig cfg = (ProviderConfig) provider(context).getConfig().getValue();
        Iterable $this$filter$iv = cfg.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it2 = (ProviderInstance) element$iv$iv;
            if (it2.isEnabled() || includeDisabled) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it3 = (ProviderInstance) item$iv$iv;
            destination$iv$iv2.add(it3.getId());
        }
        Set enabledIds = CollectionsKt.toSet((List) destination$iv$iv2);
        JSONArray entriesArr = new JSONArray();
        for (ModelEntry entry : cfg.getModelEntries()) {
            if (enabledIds.contains(entry.getProviderInstanceId()) && (includeHidden || !entry.isHidden())) {
                Iterator it4 = cfg.getInstances().iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    it = (ProviderInstance) next;
                } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
                ProviderInstance inst = (ProviderInstance) next;
                if (inst != null) {
                    LLMModel effective = entry.getModel();
                    List inputs = effective.getInputModalities();
                    if (inputs == null) {
                        inputs = CollectionsKt.emptyList();
                    }
                    JSONObject $this$modelsList_u24lambda_u2419 = new JSONObject();
                    $this$modelsList_u24lambda_u2419.put("id", entry.getId());
                    $this$modelsList_u24lambda_u2419.put("modelId", effective.getId());
                    $this$modelsList_u24lambda_u2419.put("modelName", effective.getDisplayName());
                    $this$modelsList_u24lambda_u2419.put("providerInstanceId", inst.getId());
                    $this$modelsList_u24lambda_u2419.put("providerInstanceName", inst.getLabel());
                    $this$modelsList_u24lambda_u2419.put("providerType", inst.getProviderType().name());
                    Object supportsReasoning = effective.getSupportsReasoning();
                    if (supportsReasoning == null) {
                        supportsReasoning = JSONObject.NULL;
                    }
                    $this$modelsList_u24lambda_u2419.put("supportsReasoning", supportsReasoning);
                    $this$modelsList_u24lambda_u2419.put("supportsImages", inputs.contains("image"));
                    $this$modelsList_u24lambda_u2419.put("supportsVideo", inputs.contains("video"));
                    $this$modelsList_u24lambda_u2419.put("supportsAudio", inputs.contains("audio"));
                    $this$modelsList_u24lambda_u2419.put("supportsPDF", inputs.contains("pdf"));
                    Object contextWindow = effective.getContextWindow();
                    if (contextWindow == null) {
                        contextWindow = JSONObject.NULL;
                    }
                    $this$modelsList_u24lambda_u2419.put("contextWindow", contextWindow);
                    Object maxOutputTokens = effective.getMaxOutputTokens();
                    if (maxOutputTokens == null) {
                        maxOutputTokens = JSONObject.NULL;
                    }
                    $this$modelsList_u24lambda_u2419.put("maxOutputTokens", maxOutputTokens);
                    $this$modelsList_u24lambda_u2419.put("hidden", entry.isHidden());
                    entriesArr.put($this$modelsList_u24lambda_u2419);
                }
            }
        }
        JSONArray groupsArr = new JSONArray();
        for (ModelGroup group : cfg.getModelGroups()) {
            JSONArray ids = new JSONArray();
            for (Object obj : group.getMemberEntryIds()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                String memberId = (String) obj;
                ids.put(memberId);
            }
            JSONObject $this$modelsList_u24lambda_u2420 = new JSONObject();
            $this$modelsList_u24lambda_u2420.put("id", group.getId());
            $this$modelsList_u24lambda_u2420.put("name", group.getName());
            $this$modelsList_u24lambda_u2420.put("strategy", group.getStrategy().name());
            $this$modelsList_u24lambda_u2420.put("isDefault", Intrinsics.areEqual(group.getId(), cfg.getDefaultPrimaryGroupId()));
            $this$modelsList_u24lambda_u2420.put("memberEntryIds", ids);
            groupsArr.put($this$modelsList_u24lambda_u2420);
        }
        JSONObject $this$modelsList_u24lambda_u2421 = new JSONObject();
        Object defaultPrimaryGroupId = cfg.getDefaultPrimaryGroupId();
        if (defaultPrimaryGroupId == null) {
            defaultPrimaryGroupId = JSONObject.NULL;
        }
        $this$modelsList_u24lambda_u2421.put("defaultGroupId", defaultPrimaryGroupId);
        $this$modelsList_u24lambda_u2421.put("groupCount", groupsArr.length());
        $this$modelsList_u24lambda_u2421.put("entryCount", entriesArr.length());
        $this$modelsList_u24lambda_u2421.put("groups", groupsArr);
        $this$modelsList_u24lambda_u2421.put("entries", entriesArr);
        return $this$modelsList_u24lambda_u2421;
    }

    private final String resolveModelDisplay(ProviderRepository repo, String modelId) {
        Object element$iv;
        ModelEntry it;
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        Iterable $this$firstOrNull$iv = cfg.getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!(Intrinsics.areEqual(it.getBaseModel().getId(), modelId) || Intrinsics.areEqual(it.getId(), modelId)));
        ModelEntry entry = (ModelEntry) element$iv;
        return entry == null ? modelId : entry.getModel().getDisplayName();
    }
}
