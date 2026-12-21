package com.openminis.app.debug;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.InputAttachment;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: HeadlessChatRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003HIJB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0002J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u0006J\"\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u0018J4\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u001cJb\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020*0!H\u0086@¢\u0006\u0002\u0010+J8\u0010,\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u0010.J>\u0010/\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u00102JD\u00103\u001a\u0002042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00105\u001a\u00020&H\u0086@¢\u0006\u0002\u00106J\u001e\u00107\u001a\u0002082\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0018J\u001e\u00109\u001a\u00020&2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0018J2\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060;2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u0002082\u0006\u0010\r\u001a\u00020\u0006J9\u0010?\u001a\u0004\u0018\u00010\u00062\u0006\u0010@\u001a\u00020\u00062\u0018\u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060;0!2\u0006\u0010B\u001a\u00020CH\u0000¢\u0006\u0002\bDJ\u0017\u0010E\u001a\u0004\u0018\u00010\u00062\u0006\u0010F\u001a\u00020\u0006H\u0000¢\u0006\u0002\bGR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/openminis/app/debug/HeadlessChatRunner;", "", "<init>", "()V", "providers", "", "", "Lcom/openminis/app/debug/HeadlessChatRunner$Cached;", "app", "Lcom/openminis/app/MinisApp;", "context", "Landroid/content/Context;", "liveCached", "sessionId", "providerFor", "Landroidx/lifecycle/ViewModelProvider;", "kind", "Lcom/openminis/app/ui/chat/ChatViewModelStore$PoolKind;", "viewModel", "Lcom/openminis/app/ui/chat/ChatViewModel;", "viewModelFor", "existingViewModel", "ensureSession", "modelId", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyModelOverride", "modelEntryId", "modelGroupId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prompt", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", "text", "attachments", "", "Lcom/openminis/app/ui/chat/InputAttachment;", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "wait", "", "timeoutMs", "", "prefill", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;ZJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "messageId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rerunFromToolBlock", "assistantMessageId", "blockId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compact", "Lcom/openminis/app/debug/HeadlessChatRunner$CompactResult;", "includesBoundary", "(Landroid/content/Context;Ljava/lang/String;ZJLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revertCompact", "", "cancel", "selectModel", "Lkotlin/Pair;", "entryId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forget", "responseTextFor", "sentText", "rows", "fromIndex", "", "responseTextFor$app_githubDebug", "extractText", "partsJson", "extractText$app_githubDebug", "Cached", "PromptResult", "CompactResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeadlessChatRunner {
    public static final HeadlessChatRunner INSTANCE = new HeadlessChatRunner();
    private static final Map<String, Cached> providers = new LinkedHashMap();
    public static final int $stable = 8;

    private HeadlessChatRunner() {
    }

    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/debug/HeadlessChatRunner$Cached;", "", "store", "Landroidx/lifecycle/ViewModelStore;", "provider", "Landroidx/lifecycle/ViewModelProvider;", "<init>", "(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider;)V", "getStore", "()Landroidx/lifecycle/ViewModelStore;", "getProvider", "()Landroidx/lifecycle/ViewModelProvider;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Cached {
        private final ViewModelProvider provider;
        private final ViewModelStore store;

        public Cached(ViewModelStore store, ViewModelProvider provider) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.store = store;
            this.provider = provider;
        }

        public final ViewModelProvider getProvider() {
            return this.provider;
        }

        public final ViewModelStore getStore() {
            return this.store;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MinisApp app(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp;
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized Cached liveCached(String sessionId) {
        Cached cached = providers.get(sessionId);
        if (cached == null) {
            return null;
        }
        if (ChatViewModelStore.INSTANCE.isLiveStore(sessionId, cached.getStore())) {
            return cached;
        }
        providers.remove(sessionId);
        return null;
    }

    static /* synthetic */ ViewModelProvider providerFor$default(HeadlessChatRunner headlessChatRunner, Context context, String str, ChatViewModelStore.PoolKind poolKind, int i, Object obj) {
        if ((i & 4) != 0) {
            poolKind = ChatViewModelStore.PoolKind.NORMAL;
        }
        return headlessChatRunner.providerFor(context, str, poolKind);
    }

    private final synchronized ViewModelProvider providerFor(Context context, String sessionId, ChatViewModelStore.PoolKind kind) {
        Cached it = liveCached(sessionId);
        if (it != null) {
            return it.getProvider();
        }
        MinisApp app = app(context);
        ViewModelStoreOwner owner = ChatViewModelStore.INSTANCE.ownerFor(sessionId, kind);
        ChatViewModel.Companion companion = ChatViewModel.Companion;
        ChatRepository chatRepository = app.getChatRepository();
        ProviderRepository providerRepository = app.getProviderRepository();
        Context applicationContext = app.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ViewModelProvider provider = new ViewModelProvider(owner, companion.factory(sessionId, chatRepository, providerRepository, applicationContext, app.getMemoryRepository(), app.getSkillRepository(), app.getMcpRepository()));
        providers.put(sessionId, new Cached(owner.getViewModelStore(), provider));
        return provider;
    }

    static /* synthetic */ ChatViewModel viewModel$default(HeadlessChatRunner headlessChatRunner, Context context, String str, ChatViewModelStore.PoolKind poolKind, int i, Object obj) {
        if ((i & 4) != 0) {
            poolKind = ChatViewModelStore.PoolKind.NORMAL;
        }
        return headlessChatRunner.viewModel(context, str, poolKind);
    }

    private final ChatViewModel viewModel(Context context, String sessionId, ChatViewModelStore.PoolKind kind) {
        return providerFor(context, sessionId, kind).get(ChatViewModel.class);
    }

    public static /* synthetic */ ChatViewModel viewModelFor$default(HeadlessChatRunner headlessChatRunner, Context context, String str, ChatViewModelStore.PoolKind poolKind, int i, Object obj) {
        if ((i & 4) != 0) {
            poolKind = ChatViewModelStore.PoolKind.NORMAL;
        }
        return headlessChatRunner.viewModelFor(context, str, poolKind);
    }

    public final ChatViewModel viewModelFor(Context context, String sessionId, ChatViewModelStore.PoolKind kind) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return viewModel(context, sessionId, kind);
    }

    public final ChatViewModel existingViewModel(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return ChatViewModelStore.INSTANCE.existing(sessionId);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$ensureSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$ensureSession$2", f = "HeadlessChatRunner.kt", i = {0, 1}, l = {146, 148}, m = "invokeSuspend", n = {"app", "s"}, s = {"L$0", "L$0"})
    static final class C00582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $modelId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00582(Context context, String str, Continuation<? super C00582> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$modelId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00582(this.$context, this.$modelId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0055 A[PHI: r2
          0x0055: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v11 java.lang.String) binds: [B:9:0x0031, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0093 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0094  */
        public final Object invokeSuspend(Object $result) throws RPCException {
            String resolvedModel;
            MinisApp app;
            LLMModel baseModel;
            ChatSessionEntity s;
            ChatSessionEntity s2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MinisApp app2 = HeadlessChatRunner.INSTANCE.app(this.$context);
                    String id = this.$modelId;
                    if (id != null) {
                        resolvedModel = id;
                    } else {
                        ModelEntry modelEntry = (ModelEntry) CollectionsKt.firstOrNull(app2.getProviderRepository().allVisibleEntries());
                        id = (modelEntry == null || (baseModel = modelEntry.getBaseModel()) == null) ? null : baseModel.getId();
                        if (id == null) {
                            resolvedModel = "unknown";
                        } else {
                            resolvedModel = id;
                        }
                    }
                    this.L$0 = app2;
                    this.label = 1;
                    Object objCreateSession$default = ChatRepository.createSession$default(app2.getChatRepository(), resolvedModel, (String) null, false, (String) null, (String) null, (Continuation) this, 28, (Object) null);
                    if (objCreateSession$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCreateSession$default;
                    app = app2;
                    s = (ChatSessionEntity) $result;
                    this.L$0 = s;
                    this.label = 2;
                    if (app.getChatRepository().getDao$app_githubDebug().updateSource(s.getId(), "debug", (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s2 = s;
                    return s2.getId();
                case 1:
                    MinisApp app3 = (MinisApp) this.L$0;
                    ResultKt.throwOnFailure($result);
                    app = app3;
                    s = (ChatSessionEntity) $result;
                    this.L$0 = s;
                    this.label = 2;
                    if (app.getChatRepository().getDao$app_githubDebug().updateSource(s.getId(), "debug", (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s2 = s;
                    return s2.getId();
                case 2:
                    s2 = (ChatSessionEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return s2.getId();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object ensureSession$default(HeadlessChatRunner headlessChatRunner, Context context, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return headlessChatRunner.ensureSession(context, str, continuation);
    }

    public final Object ensureSession(Context context, String modelId, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00582(context, modelId, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$applyModelOverride$2, reason: invalid class name */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$applyModelOverride$2", f = "HeadlessChatRunner.kt", i = {0, 1}, l = {195, 206}, m = "invokeSuspend", n = {"entry", "group"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $modelEntryId;
        final /* synthetic */ String $modelGroupId;
        final /* synthetic */ String $sessionId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Context context, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$modelEntryId = str;
            this.$modelGroupId = str2;
            this.$context = context;
            this.$sessionId = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$modelEntryId, this.$modelGroupId, this.$context, this.$sessionId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:105:0x022b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:106:0x022c  */
        /* JADX WARN: Code duplicated, block: B:109:0x0233  */
        /* JADX WARN: Code duplicated, block: B:118:0x010e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:? A[LOOP:2: B:55:0x00f2->B:119:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x01e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:125:? A[LOOP:4: B:89:0x01cc->B:125:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:63:0x0115  */
        /* JADX WARN: Code duplicated, block: B:65:0x011c  */
        /* JADX WARN: Code duplicated, block: B:67:0x0152 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:68:0x0153  */
        /* JADX WARN: Code duplicated, block: B:71:0x015e  */
        /* JADX WARN: Code duplicated, block: B:73:0x0166  */
        /* JADX WARN: Code duplicated, block: B:75:0x016e  */
        /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:88:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:91:0x01d2  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object $result) throws RPCException {
            Object element$iv;
            ModelGroup group;
            String firstMemberId;
            ModelEntry modelEntry;
            String resolvedModelId;
            String groupBinding;
            ModelGroup group2;
            LLMModel baseModel;
            ModelEntry it;
            ModelGroup it2;
            Object element$iv2;
            ModelEntry entry;
            ProviderInstance instance;
            String binding;
            ModelEntry entry2;
            ProviderInstance it3;
            ModelEntry it4;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$modelEntryId != null && this.$modelGroupId != null) {
                        throw new RPCException(-32602, "modelEntryId and modelGroupId are mutually exclusive");
                    }
                    MinisApp app = HeadlessChatRunner.INSTANCE.app(this.$context);
                    ProviderConfig cfg = (ProviderConfig) app.getProviderRepository().getConfig().getValue();
                    String gid = this.$modelGroupId;
                    Object obj = null;
                    if (gid == null) {
                        if (this.$modelEntryId == null && (gid = cfg.getDefaultPrimaryGroupId()) != null) {
                            Iterable $this$any$iv = cfg.getModelGroups();
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                z = false;
                            } else {
                                Iterator it5 = $this$any$iv.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        Object element$iv3 = it5.next();
                                        ModelGroup it6 = (ModelGroup) element$iv3;
                                        if (Intrinsics.areEqual(it6.getId(), gid)) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (!z) {
                                gid = null;
                            }
                        } else {
                            gid = null;
                        }
                    }
                    String resolvedGroupId = gid;
                    if (this.$modelEntryId == null && resolvedGroupId == null) {
                        return null;
                    }
                    if (this.$modelEntryId == null) {
                        Iterable $this$firstOrNull$iv = cfg.getModelGroups();
                        Iterator it7 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it7.hasNext()) {
                                element$iv = it7.next();
                                it2 = (ModelGroup) element$iv;
                            } else {
                                element$iv = null;
                            }
                            group = (ModelGroup) element$iv;
                            if (group != null) {
                                throw new RPCException(-32602, "Group not found: " + resolvedGroupId);
                            }
                            firstMemberId = (String) CollectionsKt.firstOrNull(group.getMemberEntryIds());
                            if (firstMemberId != null) {
                                Iterable $this$firstOrNull$iv2 = cfg.getModelEntries();
                                for (Object element$iv4 : $this$firstOrNull$iv2) {
                                    it = (ModelEntry) element$iv4;
                                    if (Intrinsics.areEqual(it.getId(), firstMemberId)) {
                                        obj = element$iv4;
                                        obj = (ModelEntry) obj;
                                    }
                                }
                                obj = (ModelEntry) obj;
                            }
                            modelEntry = obj;
                            if (modelEntry != 0 || (baseModel = modelEntry.getBaseModel()) == null || (resolvedModelId = baseModel.getId()) == null) {
                                resolvedModelId = "";
                            }
                            groupBinding = "{\"type\":\"group\",\"groupId\":\"" + group.getId() + "\"}";
                            this.L$0 = group;
                            this.label = 2;
                            if (app.getChatRepository().updateSessionBinding(this.$sessionId, groupBinding, resolvedModelId, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            group2 = group;
                            return group2.getName();
                        } while (!Intrinsics.areEqual(it2.getId(), resolvedGroupId));
                        group = (ModelGroup) element$iv;
                        if (group != null) {
                            throw new RPCException(-32602, "Group not found: " + resolvedGroupId);
                        }
                        firstMemberId = (String) CollectionsKt.firstOrNull(group.getMemberEntryIds());
                        if (firstMemberId != null) {
                            Iterable $this$firstOrNull$iv3 = cfg.getModelEntries();
                            while (r11.hasNext()) {
                                it = (ModelEntry) element$iv4;
                                if (Intrinsics.areEqual(it.getId(), firstMemberId)) {
                                    obj = element$iv4;
                                    obj = (ModelEntry) obj;
                                }
                            }
                            obj = (ModelEntry) obj;
                        }
                        modelEntry = obj;
                        if (modelEntry != 0) {
                            resolvedModelId = "";
                        } else {
                            resolvedModelId = "";
                        }
                        groupBinding = "{\"type\":\"group\",\"groupId\":\"" + group.getId() + "\"}";
                        this.L$0 = group;
                        this.label = 2;
                        if (app.getChatRepository().updateSessionBinding(this.$sessionId, groupBinding, resolvedModelId, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        group2 = group;
                        return group2.getName();
                    }
                    Iterable $this$firstOrNull$iv4 = cfg.getModelEntries();
                    String str = this.$modelEntryId;
                    Iterator it8 = $this$firstOrNull$iv4.iterator();
                    do {
                        if (it8.hasNext()) {
                            element$iv2 = it8.next();
                            it4 = (ModelEntry) element$iv2;
                        } else {
                            element$iv2 = null;
                        }
                        entry = (ModelEntry) element$iv2;
                        if (entry != null) {
                            throw new RPCException(-32602, "Entry not found: " + this.$modelEntryId);
                        }
                        Iterable $this$firstOrNull$iv5 = cfg.getInstances();
                        for (Object element$iv5 : $this$firstOrNull$iv5) {
                            it3 = (ProviderInstance) element$iv5;
                            if (Intrinsics.areEqual(it3.getId(), entry.getProviderInstanceId())) {
                                obj = element$iv5;
                                instance = (ProviderInstance) obj;
                                if (instance != null) {
                                    throw new RPCException(-32602, "Provider instance for entry not found");
                                }
                                if (instance.isEnabled()) {
                                    throw new RPCException(-32602, "Provider instance is disabled");
                                }
                                binding = "{\"type\":\"entry\",\"entryId\":\"" + entry.getId() + "\"}";
                                this.L$0 = entry;
                                this.label = 1;
                                if (app.getChatRepository().updateSessionBinding(this.$sessionId, binding, entry.getBaseModel().getId(), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                entry2 = entry;
                                return entry2.getModel().getDisplayName();
                            }
                        }
                        instance = (ProviderInstance) obj;
                        if (instance != null) {
                            throw new RPCException(-32602, "Provider instance for entry not found");
                        }
                        if (instance.isEnabled()) {
                            throw new RPCException(-32602, "Provider instance is disabled");
                        }
                        binding = "{\"type\":\"entry\",\"entryId\":\"" + entry.getId() + "\"}";
                        this.L$0 = entry;
                        this.label = 1;
                        if (app.getChatRepository().updateSessionBinding(this.$sessionId, binding, entry.getBaseModel().getId(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        entry2 = entry;
                        return entry2.getModel().getDisplayName();
                    } while (!Intrinsics.areEqual(it4.getId(), str));
                    entry = (ModelEntry) element$iv2;
                    if (entry != null) {
                        throw new RPCException(-32602, "Entry not found: " + this.$modelEntryId);
                    }
                    Iterable $this$firstOrNull$iv6 = cfg.getInstances();
                    while (r11.hasNext()) {
                        it3 = (ProviderInstance) element$iv5;
                        if (Intrinsics.areEqual(it3.getId(), entry.getProviderInstanceId())) {
                            obj = element$iv5;
                            instance = (ProviderInstance) obj;
                            if (instance != null) {
                                throw new RPCException(-32602, "Provider instance for entry not found");
                            }
                            if (instance.isEnabled()) {
                                throw new RPCException(-32602, "Provider instance is disabled");
                            }
                            binding = "{\"type\":\"entry\",\"entryId\":\"" + entry.getId() + "\"}";
                            this.L$0 = entry;
                            this.label = 1;
                            if (app.getChatRepository().updateSessionBinding(this.$sessionId, binding, entry.getBaseModel().getId(), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            entry2 = entry;
                            return entry2.getModel().getDisplayName();
                        }
                    }
                    instance = (ProviderInstance) obj;
                    if (instance != null) {
                        throw new RPCException(-32602, "Provider instance for entry not found");
                    }
                    if (instance.isEnabled()) {
                        throw new RPCException(-32602, "Provider instance is disabled");
                    }
                    binding = "{\"type\":\"entry\",\"entryId\":\"" + entry.getId() + "\"}";
                    this.L$0 = entry;
                    this.label = 1;
                    if (app.getChatRepository().updateSessionBinding(this.$sessionId, binding, entry.getBaseModel().getId(), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    entry2 = entry;
                    return entry2.getModel().getDisplayName();
                case 1:
                    entry2 = (ModelEntry) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return entry2.getModel().getDisplayName();
                case 2:
                    group2 = (ModelGroup) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return group2.getName();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object applyModelOverride(Context context, String sessionId, String modelEntryId, String modelGroupId, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(modelEntryId, modelGroupId, context, sessionId, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$prompt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$prompt$2", f = "HeadlessChatRunner.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    static final class C00592 extends SuspendLambda implements Function1<Continuation<? super PromptResult>, Object> {
        final /* synthetic */ List<InputAttachment> $attachments;
        final /* synthetic */ Context $context;
        final /* synthetic */ List<PrefilledToolCall> $prefill;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ String $text;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ boolean $wait;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00592(Context context, String str, ThinkingLevel thinkingLevel, String str2, List<PrefilledToolCall> list, List<InputAttachment> list2, boolean z, long j, Continuation<? super C00592> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$sessionId = str;
            this.$thinkingLevel = thinkingLevel;
            this.$text = str2;
            this.$prefill = list;
            this.$attachments = list2;
            this.$wait = z;
            this.$timeoutMs = j;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C00592(this.$context, this.$sessionId, this.$thinkingLevel, this.$text, this.$prefill, this.$attachments, this.$wait, this.$timeoutMs, continuation);
        }

        public final Object invoke(Continuation<? super PromptResult> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$prompt$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HeadlessChatRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$prompt$2$1", f = "HeadlessChatRunner.kt", i = {0, 1, 2, 3, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT}, l = {252, 271, 290, 305, 325}, m = "invokeSuspend", n = {"vm", "vm", "vm", "rowsBeforeSubmit", "rowsBeforeSubmit", "finished"}, s = {"L$0", "L$0", "L$0", "I$0", "I$0", "I$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PromptResult>, Object> {
            final /* synthetic */ List<InputAttachment> $attachments;
            final /* synthetic */ Context $context;
            final /* synthetic */ List<PrefilledToolCall> $prefill;
            final /* synthetic */ String $sessionId;
            final /* synthetic */ String $text;
            final /* synthetic */ ThinkingLevel $thinkingLevel;
            final /* synthetic */ long $timeoutMs;
            final /* synthetic */ boolean $wait;
            int I$0;
            int I$1;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, String str, ThinkingLevel thinkingLevel, String str2, List<PrefilledToolCall> list, List<InputAttachment> list2, boolean z, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$sessionId = str;
                this.$thinkingLevel = thinkingLevel;
                this.$text = str2;
                this.$prefill = list;
                this.$attachments = list2;
                this.$wait = z;
                this.$timeoutMs = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$context, this.$sessionId, this.$thinkingLevel, this.$text, this.$prefill, this.$attachments, this.$wait, this.$timeoutMs, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PromptResult> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x00a2 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
            /* JADX WARN: Code duplicated, block: B:23:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:25:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:27:0x00cc  */
            /* JADX WARN: Code duplicated, block: B:29:0x00ec A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:31:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:34:0x0104  */
            /* JADX WARN: Code duplicated, block: B:36:0x011b  */
            /* JADX WARN: Code duplicated, block: B:38:0x011f  */
            /* JADX WARN: Code duplicated, block: B:40:0x0123  */
            /* JADX WARN: Code duplicated, block: B:41:0x0127  */
            /* JADX WARN: Code duplicated, block: B:44:0x0138  */
            /* JADX WARN: Code duplicated, block: B:46:0x0151 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:47:0x0152  */
            /* JADX WARN: Code duplicated, block: B:50:0x015b  */
            /* JADX WARN: Code duplicated, block: B:51:0x0160  */
            /* JADX WARN: Code duplicated, block: B:54:0x0184 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:55:0x0185  */
            /* JADX WARN: Code duplicated, block: B:59:0x01a8 A[LOOP:0: B:57:0x01a2->B:59:0x01a8, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:62:0x01cd  */
            /* JADX WARN: Code duplicated, block: B:63:0x01d0  */
            /* JADX WARN: Code duplicated, block: B:66:0x01d7  */
            /* JADX WARN: Code duplicated, block: B:67:0x01da  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v10 */
            /* JADX WARN: Type inference failed for: r5v12 */
            /* JADX WARN: Type inference failed for: r5v14 */
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                ChatViewModel chatViewModelViewModel$default;
                Object objWithContext;
                Object obj3;
                Object obj4;
                ChatViewModel chatViewModel;
                int size;
                Object objLoadMessages;
                ChatViewModel.SubmitOutcome.Rejected rejectedSubmitPrompt$app_githubDebug;
                Object objWithTimeoutOrNull;
                int i;
                String str;
                Boolean bool;
                boolean zBooleanValue;
                Object objLoadMessages2;
                Object obj5;
                ?? r5;
                ArrayList arrayList;
                String str2;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        chatViewModelViewModel$default = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                        if (this.$thinkingLevel != null) {
                            this.L$0 = chatViewModelViewModel$default;
                            this.label = 1;
                            if (BuildersKt.withContext(Dispatchers.getDefault(), new C00041(chatViewModelViewModel$default, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            chatViewModelViewModel$default.setThinkingLevel(this.$thinkingLevel);
                        }
                        this.L$0 = chatViewModelViewModel$default;
                        this.label = 2;
                        objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$prompt$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ChatViewModel chatViewModel2 = chatViewModelViewModel$default;
                        obj3 = obj2;
                        obj4 = objWithContext;
                        chatViewModel = chatViewModel2;
                        if (((String) obj4) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, 0, null, 24, null);
                        }
                        if (ScheduledTaskMarker.Companion.isMarkerText(this.$text)) {
                            this.L$0 = chatViewModel;
                            this.label = 3;
                            objLoadMessages = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            size = ((List) objLoadMessages).size();
                        } else {
                            size = -1;
                        }
                        rejectedSubmitPrompt$app_githubDebug = chatViewModel.submitPrompt$app_githubDebug(this.$text, this.$prefill, this.$attachments);
                        if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Rejected) {
                            return new PromptResult("Rejected", rejectedSubmitPrompt$app_githubDebug.getReason(), false, 0, null, 24, null);
                        }
                        if (!this.$wait) {
                            if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Queued) {
                                str = "Queued";
                            } else {
                                str = "Running";
                            }
                            return new PromptResult(str, null, false, 0, null, 24, null);
                        }
                        this.L$0 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$prompt$2$1$finished$1(rejectedSubmitPrompt$app_githubDebug, chatViewModel, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = size;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages2 = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objLoadMessages2;
                        r5 = zBooleanValue;
                        HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                        String str3 = this.$text;
                        List<MessageEntity> list = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (MessageEntity messageEntity : list) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug = headlessChatRunner.responseTextFor$app_githubDebug(str3, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str4 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str4, strResponseTextFor$app_githubDebug, z, 0, null, 24, null);
                    case 1:
                        obj2 = obj;
                        chatViewModelViewModel$default = (ChatViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj2);
                        chatViewModelViewModel$default.setThinkingLevel(this.$thinkingLevel);
                        this.L$0 = chatViewModelViewModel$default;
                        this.label = 2;
                        objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$prompt$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ChatViewModel chatViewModel3 = chatViewModelViewModel$default;
                        obj3 = obj2;
                        obj4 = objWithContext;
                        chatViewModel = chatViewModel3;
                        if (((String) obj4) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, 0, null, 24, null);
                        }
                        if (ScheduledTaskMarker.Companion.isMarkerText(this.$text)) {
                            this.L$0 = chatViewModel;
                            this.label = 3;
                            objLoadMessages = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            size = ((List) objLoadMessages).size();
                        } else {
                            size = -1;
                        }
                        rejectedSubmitPrompt$app_githubDebug = chatViewModel.submitPrompt$app_githubDebug(this.$text, this.$prefill, this.$attachments);
                        if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Rejected) {
                            return new PromptResult("Rejected", rejectedSubmitPrompt$app_githubDebug.getReason(), false, 0, null, 24, null);
                        }
                        if (!this.$wait) {
                            if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Queued) {
                                str = "Queued";
                            } else {
                                str = "Running";
                            }
                            return new PromptResult(str, null, false, 0, null, 24, null);
                        }
                        this.L$0 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$prompt$2$1$finished$1(rejectedSubmitPrompt$app_githubDebug, chatViewModel, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = size;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages2 = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objLoadMessages2;
                        r5 = zBooleanValue;
                        HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                        String str5 = this.$text;
                        List<MessageEntity> list2 = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        while (r12.hasNext()) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug2 = headlessChatRunner2.responseTextFor$app_githubDebug(str5, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str6 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str6, strResponseTextFor$app_githubDebug2, z, 0, null, 24, null);
                    case 2:
                        obj4 = obj;
                        ChatViewModel chatViewModel4 = (ChatViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj4);
                        chatViewModel = chatViewModel4;
                        obj3 = obj4;
                        if (((String) obj4) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, 0, null, 24, null);
                        }
                        if (ScheduledTaskMarker.Companion.isMarkerText(this.$text)) {
                            this.L$0 = chatViewModel;
                            this.label = 3;
                            objLoadMessages = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            size = ((List) objLoadMessages).size();
                        } else {
                            size = -1;
                        }
                        rejectedSubmitPrompt$app_githubDebug = chatViewModel.submitPrompt$app_githubDebug(this.$text, this.$prefill, this.$attachments);
                        if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Rejected) {
                            return new PromptResult("Rejected", rejectedSubmitPrompt$app_githubDebug.getReason(), false, 0, null, 24, null);
                        }
                        if (!this.$wait) {
                            if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Queued) {
                                str = "Queued";
                            } else {
                                str = "Running";
                            }
                            return new PromptResult(str, null, false, 0, null, 24, null);
                        }
                        this.L$0 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$prompt$2$1$finished$1(rejectedSubmitPrompt$app_githubDebug, chatViewModel, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = size;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages2 = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objLoadMessages2;
                        r5 = zBooleanValue;
                        HeadlessChatRunner headlessChatRunner3 = HeadlessChatRunner.INSTANCE;
                        String str7 = this.$text;
                        List<MessageEntity> list3 = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        while (r12.hasNext()) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug3 = headlessChatRunner3.responseTextFor$app_githubDebug(str7, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str8 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str8, strResponseTextFor$app_githubDebug3, z, 0, null, 24, null);
                    case 3:
                        objLoadMessages = obj;
                        ChatViewModel chatViewModel5 = (ChatViewModel) this.L$0;
                        ResultKt.throwOnFailure(objLoadMessages);
                        chatViewModel = chatViewModel5;
                        obj3 = objLoadMessages;
                        size = ((List) objLoadMessages).size();
                        rejectedSubmitPrompt$app_githubDebug = chatViewModel.submitPrompt$app_githubDebug(this.$text, this.$prefill, this.$attachments);
                        if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Rejected) {
                            return new PromptResult("Rejected", rejectedSubmitPrompt$app_githubDebug.getReason(), false, 0, null, 24, null);
                        }
                        if (!this.$wait) {
                            if (rejectedSubmitPrompt$app_githubDebug instanceof ChatViewModel.SubmitOutcome.Queued) {
                                str = "Queued";
                            } else {
                                str = "Running";
                            }
                            return new PromptResult(str, null, false, 0, null, 24, null);
                        }
                        this.L$0 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$prompt$2$1$finished$1(rejectedSubmitPrompt$app_githubDebug, chatViewModel, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = size;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages2 = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objLoadMessages2;
                        r5 = zBooleanValue;
                        HeadlessChatRunner headlessChatRunner4 = HeadlessChatRunner.INSTANCE;
                        String str9 = this.$text;
                        List<MessageEntity> list4 = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                        while (r12.hasNext()) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug4 = headlessChatRunner4.responseTextFor$app_githubDebug(str9, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str10 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str10, strResponseTextFor$app_githubDebug4, z, 0, null, 24, null);
                    case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                        int i2 = this.I$0;
                        ResultKt.throwOnFailure(obj);
                        i = i2;
                        objWithTimeoutOrNull = obj;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages2 = HeadlessChatRunner.INSTANCE.app(this.$context).getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objLoadMessages2;
                        r5 = zBooleanValue;
                        HeadlessChatRunner headlessChatRunner5 = HeadlessChatRunner.INSTANCE;
                        String str11 = this.$text;
                        List<MessageEntity> list5 = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        while (r12.hasNext()) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug5 = headlessChatRunner5.responseTextFor$app_githubDebug(str11, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str12 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str12, strResponseTextFor$app_githubDebug5, z, 0, null, 24, null);
                    case 5:
                        obj5 = obj;
                        int i3 = this.I$1;
                        int i4 = this.I$0;
                        ResultKt.throwOnFailure(obj5);
                        i = i4;
                        r5 = i3;
                        HeadlessChatRunner headlessChatRunner6 = HeadlessChatRunner.INSTANCE;
                        String str13 = this.$text;
                        List<MessageEntity> list6 = (List) obj5;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                        while (r12.hasNext()) {
                            arrayList.add(TuplesKt.to(messageEntity.getRole(), messageEntity.getPartsJson()));
                        }
                        String strResponseTextFor$app_githubDebug6 = headlessChatRunner6.responseTextFor$app_githubDebug(str13, arrayList, i);
                        if (r5 != 0) {
                            str2 = "Completed";
                        } else {
                            str2 = "Timeout";
                        }
                        String str14 = str2;
                        if (r5 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str14, strResponseTextFor$app_githubDebug6, z, 0, null, 24, null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: HeadlessChatRunner.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1", f = "HeadlessChatRunner.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
            static final class C00041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                final /* synthetic */ ChatViewModel $vm;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00041(ChatViewModel chatViewModel, Continuation<? super C00041> continuation) {
                    super(2, continuation);
                    this.$vm = chatViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00041(this.$vm, continuation);
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: HeadlessChatRunner.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1$1", f = "HeadlessChatRunner.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
                static final class C00051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                    final /* synthetic */ ChatViewModel $vm;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00051(ChatViewModel chatViewModel, Continuation<? super C00051> continuation) {
                        super(2, continuation);
                        this.$vm = chatViewModel;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C00051(this.$vm, continuation);
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$prompt$2$1$1$1$1", f = "HeadlessChatRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00061 extends SuspendLambda implements Function2<String, Continuation<? super Boolean>, Object> {
                        /* synthetic */ Object L$0;
                        int label;

                        C00061(Continuation<? super C00061> continuation) {
                            super(2, continuation);
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            Continuation<Unit> c00061 = new C00061(continuation);
                            c00061.L$0 = obj;
                            return c00061;
                        }

                        public final Object invoke(String str, Continuation<? super Boolean> continuation) {
                            return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    String it = (String) this.L$0;
                                    return Boxing.boxBoolean(it != null);
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                Object objFirst = FlowKt.first(this.$vm.getActiveEntryId(), new C00061(null), (Continuation) this);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objFirst;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                return $result;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }

                public final Object invokeSuspend(Object $result) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(3000L, new C00051(this.$vm, null), (Continuation) this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objWithTimeoutOrNull;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            return $result;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$context, this.$sessionId, this.$thinkingLevel, this.$text, this.$prefill, this.$attachments, this.$wait, this.$timeoutMs, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object prompt(Context context, String sessionId, String text, List<InputAttachment> list, ThinkingLevel thinkingLevel, boolean wait, long timeoutMs, List<PrefilledToolCall> list2, Continuation<? super PromptResult> continuation) {
        return ChatViewModelStore.INSTANCE.holdingForSend(sessionId, new C00592(context, sessionId, thinkingLevel, text, list2, list, wait, timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$retry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$retry$2", f = "HeadlessChatRunner.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
    static final class C00612 extends SuspendLambda implements Function1<Continuation<? super PromptResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $messageId;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ boolean $wait;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00612(Context context, String str, String str2, boolean z, long j, Continuation<? super C00612> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$sessionId = str;
            this.$messageId = str2;
            this.$wait = z;
            this.$timeoutMs = j;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C00612(this.$context, this.$sessionId, this.$messageId, this.$wait, this.$timeoutMs, continuation);
        }

        public final Object invoke(Continuation<? super PromptResult> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$retry$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HeadlessChatRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$retry$2$1", f = "HeadlessChatRunner.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT}, l = {346, 351, 359, 383, 389}, m = "invokeSuspend", n = {"app", "vm", "app", "vm", "targetMsgId", "app", "vm", "targetMsgId", "deletedCount", "app", "targetMsgId", "deletedCount", "targetMsgId", "deletedCount", "finished"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "I$0", "I$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PromptResult>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $messageId;
            final /* synthetic */ String $sessionId;
            final /* synthetic */ long $timeoutMs;
            final /* synthetic */ boolean $wait;
            int I$0;
            int I$1;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, String str, String str2, boolean z, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$sessionId = str;
                this.$messageId = str2;
                this.$wait = z;
                this.$timeoutMs = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$context, this.$sessionId, this.$messageId, this.$wait, this.$timeoutMs, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PromptResult> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:101:0x00e4 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:20:0x00d1  */
            /* JADX WARN: Code duplicated, block: B:26:0x00e9  */
            /* JADX WARN: Code duplicated, block: B:38:0x0130  */
            /* JADX WARN: Code duplicated, block: B:45:0x014b  */
            /* JADX WARN: Code duplicated, block: B:47:0x0156  */
            /* JADX WARN: Code duplicated, block: B:49:0x0181 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:50:0x0182  */
            /* JADX WARN: Code duplicated, block: B:53:0x0189  */
            /* JADX WARN: Code duplicated, block: B:55:0x019c  */
            /* JADX WARN: Code duplicated, block: B:57:0x01a3  */
            /* JADX WARN: Code duplicated, block: B:59:0x01b5  */
            /* JADX WARN: Code duplicated, block: B:61:0x01d2 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:62:0x01d3  */
            /* JADX WARN: Code duplicated, block: B:65:0x01de  */
            /* JADX WARN: Code duplicated, block: B:66:0x01e3  */
            /* JADX WARN: Code duplicated, block: B:69:0x0203 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:70:0x0204  */
            /* JADX WARN: Code duplicated, block: B:74:0x0217  */
            /* JADX WARN: Code duplicated, block: B:80:0x0231  */
            /* JADX WARN: Code duplicated, block: B:81:0x023e  */
            /* JADX WARN: Code duplicated, block: B:84:0x0243  */
            /* JADX WARN: Code duplicated, block: B:85:0x0246  */
            /* JADX WARN: Code duplicated, block: B:88:0x024c  */
            /* JADX WARN: Code duplicated, block: B:89:0x024e  */
            /* JADX WARN: Code duplicated, block: B:92:0x0258  */
            /* JADX WARN: Code duplicated, block: B:94:0x0262  */
            /* JADX WARN: Code duplicated, block: B:96:0x022c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:99:0x0146 A[SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v16 */
            /* JADX WARN: Type inference failed for: r3v18 */
            /* JADX WARN: Type inference failed for: r3v20 */
            public final Object invokeSuspend(Object obj) throws RPCException {
                MinisApp minisAppApp;
                ChatViewModel chatViewModelViewModel$default;
                Object obj2;
                Object obj3;
                MinisApp minisApp;
                ChatViewModel chatViewModel;
                Object obj4;
                Object obj5;
                String str;
                ListIterator listIterator;
                Object objPrevious;
                MessageEntity messageEntity;
                String id;
                List list;
                Iterator it;
                Object next;
                MessageEntity messageEntity2;
                int size;
                Object objWithContext;
                String str2;
                ChatViewModel chatViewModel2;
                MinisApp minisApp2;
                Object objWithTimeoutOrNull;
                MinisApp minisApp3;
                Object obj6;
                int i;
                Boolean bool;
                boolean zBooleanValue;
                Object objLoadMessages;
                Object obj7;
                ?? r3;
                ListIterator listIterator2;
                Object objPrevious2;
                MessageEntity messageEntity3;
                String strExtractText$app_githubDebug;
                String str3;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object obj8 = obj;
                        minisAppApp = HeadlessChatRunner.INSTANCE.app(this.$context);
                        chatViewModelViewModel$default = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                        String str4 = this.$messageId;
                        if (str4 == null) {
                            String str5 = this.$sessionId;
                            ChatDao dao$app_githubDebug = minisAppApp.getChatRepository().getDao$app_githubDebug();
                            this.L$0 = minisAppApp;
                            this.L$1 = chatViewModelViewModel$default;
                            this.label = 1;
                            Object objLoadMessages2 = dao$app_githubDebug.loadMessages(str5, this);
                            if (objLoadMessages2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj8;
                            obj3 = objLoadMessages2;
                            minisApp = minisAppApp;
                            chatViewModel = chatViewModelViewModel$default;
                            List list2 = (List) obj3;
                            listIterator = list2.listIterator(list2.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                } else {
                                    objPrevious = null;
                                }
                                messageEntity = (MessageEntity) objPrevious;
                                if (messageEntity != null || (id = messageEntity.getId()) == null) {
                                    throw new RPCException(-32602, "Session has no user messages");
                                }
                                chatViewModelViewModel$default = chatViewModel;
                                minisAppApp = minisApp;
                                str4 = id;
                                obj8 = obj2;
                            } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "user"));
                            messageEntity = (MessageEntity) objPrevious;
                            if (messageEntity != null) {
                            }
                            throw new RPCException(-32602, "Session has no user messages");
                        }
                        String str6 = str4;
                        this.L$0 = minisAppApp;
                        this.L$1 = chatViewModelViewModel$default;
                        this.L$2 = str6;
                        this.label = 2;
                        Object objLoadMessages3 = minisAppApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = obj8;
                        obj5 = objLoadMessages3;
                        str = str6;
                        list = (List) obj5;
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            messageEntity2 = (MessageEntity) next;
                            if (messageEntity2 != null) {
                                throw new RPCException(-32602, "Message not found in session");
                            }
                            if (Intrinsics.areEqual(messageEntity2.getRole(), "user")) {
                                throw new RPCException(-32602, "Target is not a user message");
                            }
                            size = (list.size() - list.indexOf(messageEntity2)) - 1;
                            this.L$0 = minisAppApp;
                            this.L$1 = chatViewModelViewModel$default;
                            this.L$2 = str;
                            this.I$0 = size;
                            this.label = 3;
                            objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$retry$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = str;
                            chatViewModel2 = chatViewModelViewModel$default;
                            minisApp2 = minisAppApp;
                            if (((String) objWithContext) == null) {
                                return new PromptResult("Error", "no_provider_resolved_in_5s", false, size, str2);
                            }
                            chatViewModel2.retryFromMessage(str2);
                            if (!this.$wait) {
                                return new PromptResult("Retrying", null, false, size, str2);
                            }
                            this.L$0 = minisApp2;
                            this.L$1 = str2;
                            this.L$2 = null;
                            this.I$0 = size;
                            this.label = 4;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$retry$2$1$finished$1(chatViewModel2, null), (Continuation) this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            minisApp3 = minisApp2;
                            int i2 = size;
                            obj6 = objWithTimeoutOrNull;
                            i = i2;
                            bool = (Boolean) obj6;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            this.L$0 = str2;
                            this.L$1 = null;
                            this.I$0 = i;
                            this.I$1 = zBooleanValue ? 1 : 0;
                            this.label = 5;
                            objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj7 = objLoadMessages;
                            r3 = zBooleanValue;
                            List list3 = (List) obj7;
                            listIterator2 = list3.listIterator(list3.size());
                            do {
                                if (listIterator2.hasPrevious()) {
                                    objPrevious2 = listIterator2.previous();
                                } else {
                                    objPrevious2 = null;
                                }
                                messageEntity3 = (MessageEntity) objPrevious2;
                                if (messageEntity3 != null) {
                                    strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                                } else {
                                    strExtractText$app_githubDebug = null;
                                }
                                if (r3 != 0) {
                                    str3 = "Completed";
                                } else {
                                    str3 = "Timeout";
                                }
                                String str7 = str3;
                                if (r3 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return new PromptResult(str7, strExtractText$app_githubDebug, z, i, str2);
                            } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str8 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str8, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) next).getId(), str));
                        messageEntity2 = (MessageEntity) next;
                        if (messageEntity2 != null) {
                            throw new RPCException(-32602, "Message not found in session");
                        }
                        if (Intrinsics.areEqual(messageEntity2.getRole(), "user")) {
                            throw new RPCException(-32602, "Target is not a user message");
                        }
                        size = (list.size() - list.indexOf(messageEntity2)) - 1;
                        this.L$0 = minisAppApp;
                        this.L$1 = chatViewModelViewModel$default;
                        this.L$2 = str;
                        this.I$0 = size;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$retry$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        chatViewModel2 = chatViewModelViewModel$default;
                        minisApp2 = minisAppApp;
                        if (((String) objWithContext) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, size, str2);
                        }
                        chatViewModel2.retryFromMessage(str2);
                        if (!this.$wait) {
                            return new PromptResult("Retrying", null, false, size, str2);
                        }
                        this.L$0 = minisApp2;
                        this.L$1 = str2;
                        this.L$2 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$retry$2$1$finished$1(chatViewModel2, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        minisApp3 = minisApp2;
                        int i3 = size;
                        obj6 = objWithTimeoutOrNull;
                        i = i3;
                        bool = (Boolean) obj6;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.L$0 = str2;
                        this.L$1 = null;
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = objLoadMessages;
                        r3 = zBooleanValue;
                        List list4 = (List) obj7;
                        listIterator2 = list4.listIterator(list4.size());
                        do {
                            if (listIterator2.hasPrevious()) {
                                objPrevious2 = listIterator2.previous();
                            } else {
                                objPrevious2 = null;
                            }
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str9 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str9, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                        messageEntity3 = (MessageEntity) objPrevious2;
                        if (messageEntity3 != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r3 != 0) {
                            str3 = "Completed";
                        } else {
                            str3 = "Timeout";
                        }
                        String str10 = str3;
                        if (r3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str10, strExtractText$app_githubDebug, z, i, str2);
                    case 1:
                        obj3 = obj;
                        ChatViewModel chatViewModel3 = (ChatViewModel) this.L$1;
                        MinisApp minisApp4 = (MinisApp) this.L$0;
                        ResultKt.throwOnFailure(obj3);
                        minisApp = minisApp4;
                        chatViewModel = chatViewModel3;
                        obj2 = obj3;
                        List list5 = (List) obj3;
                        listIterator = list5.listIterator(list5.size());
                        do {
                            if (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                            } else {
                                objPrevious = null;
                            }
                            messageEntity = (MessageEntity) objPrevious;
                            if (messageEntity != null) {
                                break;
                            }
                            throw new RPCException(-32602, "Session has no user messages");
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "user"));
                        messageEntity = (MessageEntity) objPrevious;
                        if (messageEntity != null) {
                            break;
                        }
                        throw new RPCException(-32602, "Session has no user messages");
                    case 2:
                        obj5 = obj;
                        str = (String) this.L$2;
                        chatViewModelViewModel$default = (ChatViewModel) this.L$1;
                        minisAppApp = (MinisApp) this.L$0;
                        ResultKt.throwOnFailure(obj5);
                        obj4 = obj5;
                        list = (List) obj5;
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            messageEntity2 = (MessageEntity) next;
                            if (messageEntity2 != null) {
                                throw new RPCException(-32602, "Message not found in session");
                            }
                            if (Intrinsics.areEqual(messageEntity2.getRole(), "user")) {
                                throw new RPCException(-32602, "Target is not a user message");
                            }
                            size = (list.size() - list.indexOf(messageEntity2)) - 1;
                            this.L$0 = minisAppApp;
                            this.L$1 = chatViewModelViewModel$default;
                            this.L$2 = str;
                            this.I$0 = size;
                            this.label = 3;
                            objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$retry$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = str;
                            chatViewModel2 = chatViewModelViewModel$default;
                            minisApp2 = minisAppApp;
                            if (((String) objWithContext) == null) {
                                return new PromptResult("Error", "no_provider_resolved_in_5s", false, size, str2);
                            }
                            chatViewModel2.retryFromMessage(str2);
                            if (!this.$wait) {
                                return new PromptResult("Retrying", null, false, size, str2);
                            }
                            this.L$0 = minisApp2;
                            this.L$1 = str2;
                            this.L$2 = null;
                            this.I$0 = size;
                            this.label = 4;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$retry$2$1$finished$1(chatViewModel2, null), (Continuation) this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            minisApp3 = minisApp2;
                            int i4 = size;
                            obj6 = objWithTimeoutOrNull;
                            i = i4;
                            bool = (Boolean) obj6;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            this.L$0 = str2;
                            this.L$1 = null;
                            this.I$0 = i;
                            this.I$1 = zBooleanValue ? 1 : 0;
                            this.label = 5;
                            objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj7 = objLoadMessages;
                            r3 = zBooleanValue;
                            List list6 = (List) obj7;
                            listIterator2 = list6.listIterator(list6.size());
                            do {
                                if (listIterator2.hasPrevious()) {
                                    objPrevious2 = listIterator2.previous();
                                } else {
                                    objPrevious2 = null;
                                }
                                messageEntity3 = (MessageEntity) objPrevious2;
                                if (messageEntity3 != null) {
                                    strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                                } else {
                                    strExtractText$app_githubDebug = null;
                                }
                                if (r3 != 0) {
                                    str3 = "Completed";
                                } else {
                                    str3 = "Timeout";
                                }
                                String str11 = str3;
                                if (r3 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return new PromptResult(str11, strExtractText$app_githubDebug, z, i, str2);
                            } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str12 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str12, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) next).getId(), str));
                        messageEntity2 = (MessageEntity) next;
                        if (messageEntity2 != null) {
                            throw new RPCException(-32602, "Message not found in session");
                        }
                        if (Intrinsics.areEqual(messageEntity2.getRole(), "user")) {
                            throw new RPCException(-32602, "Target is not a user message");
                        }
                        size = (list.size() - list.indexOf(messageEntity2)) - 1;
                        this.L$0 = minisAppApp;
                        this.L$1 = chatViewModelViewModel$default;
                        this.L$2 = str;
                        this.I$0 = size;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$retry$2$1$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        chatViewModel2 = chatViewModelViewModel$default;
                        minisApp2 = minisAppApp;
                        if (((String) objWithContext) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, size, str2);
                        }
                        chatViewModel2.retryFromMessage(str2);
                        if (!this.$wait) {
                            return new PromptResult("Retrying", null, false, size, str2);
                        }
                        this.L$0 = minisApp2;
                        this.L$1 = str2;
                        this.L$2 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$retry$2$1$finished$1(chatViewModel2, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        minisApp3 = minisApp2;
                        int i5 = size;
                        obj6 = objWithTimeoutOrNull;
                        i = i5;
                        bool = (Boolean) obj6;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.L$0 = str2;
                        this.L$1 = null;
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = objLoadMessages;
                        r3 = zBooleanValue;
                        List list7 = (List) obj7;
                        listIterator2 = list7.listIterator(list7.size());
                        do {
                            if (listIterator2.hasPrevious()) {
                                objPrevious2 = listIterator2.previous();
                            } else {
                                objPrevious2 = null;
                            }
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str13 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str13, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                        messageEntity3 = (MessageEntity) objPrevious2;
                        if (messageEntity3 != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r3 != 0) {
                            str3 = "Completed";
                        } else {
                            str3 = "Timeout";
                        }
                        String str14 = str3;
                        if (r3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str14, strExtractText$app_githubDebug, z, i, str2);
                    case 3:
                        objWithContext = obj;
                        size = this.I$0;
                        str2 = (String) this.L$2;
                        chatViewModel2 = (ChatViewModel) this.L$1;
                        MinisApp minisApp5 = (MinisApp) this.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        obj4 = objWithContext;
                        minisApp2 = minisApp5;
                        if (((String) objWithContext) == null) {
                            return new PromptResult("Error", "no_provider_resolved_in_5s", false, size, str2);
                        }
                        chatViewModel2.retryFromMessage(str2);
                        if (!this.$wait) {
                            return new PromptResult("Retrying", null, false, size, str2);
                        }
                        this.L$0 = minisApp2;
                        this.L$1 = str2;
                        this.L$2 = null;
                        this.I$0 = size;
                        this.label = 4;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$retry$2$1$finished$1(chatViewModel2, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        minisApp3 = minisApp2;
                        int i6 = size;
                        obj6 = objWithTimeoutOrNull;
                        i = i6;
                        bool = (Boolean) obj6;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.L$0 = str2;
                        this.L$1 = null;
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = objLoadMessages;
                        r3 = zBooleanValue;
                        List list8 = (List) obj7;
                        listIterator2 = list8.listIterator(list8.size());
                        do {
                            if (listIterator2.hasPrevious()) {
                                objPrevious2 = listIterator2.previous();
                            } else {
                                objPrevious2 = null;
                            }
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str15 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str15, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                        messageEntity3 = (MessageEntity) objPrevious2;
                        if (messageEntity3 != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r3 != 0) {
                            str3 = "Completed";
                        } else {
                            str3 = "Timeout";
                        }
                        String str16 = str3;
                        if (r3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str16, strExtractText$app_githubDebug, z, i, str2);
                    case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                        int i7 = this.I$0;
                        str2 = (String) this.L$1;
                        minisApp3 = (MinisApp) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i7;
                        obj6 = obj;
                        bool = (Boolean) obj6;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.L$0 = str2;
                        this.L$1 = null;
                        this.I$0 = i;
                        this.I$1 = zBooleanValue ? 1 : 0;
                        this.label = 5;
                        objLoadMessages = minisApp3.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                        if (objLoadMessages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = objLoadMessages;
                        r3 = zBooleanValue;
                        List list9 = (List) obj7;
                        listIterator2 = list9.listIterator(list9.size());
                        do {
                            if (listIterator2.hasPrevious()) {
                                objPrevious2 = listIterator2.previous();
                            } else {
                                objPrevious2 = null;
                            }
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str17 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str17, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                        messageEntity3 = (MessageEntity) objPrevious2;
                        if (messageEntity3 != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r3 != 0) {
                            str3 = "Completed";
                        } else {
                            str3 = "Timeout";
                        }
                        String str18 = str3;
                        if (r3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str18, strExtractText$app_githubDebug, z, i, str2);
                    case 5:
                        obj7 = obj;
                        int i8 = this.I$1;
                        int i9 = this.I$0;
                        str2 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj7);
                        i = i9;
                        r3 = i8;
                        List list10 = (List) obj7;
                        listIterator2 = list10.listIterator(list10.size());
                        do {
                            if (listIterator2.hasPrevious()) {
                                objPrevious2 = listIterator2.previous();
                            } else {
                                objPrevious2 = null;
                            }
                            messageEntity3 = (MessageEntity) objPrevious2;
                            if (messageEntity3 != null) {
                                strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                            } else {
                                strExtractText$app_githubDebug = null;
                            }
                            if (r3 != 0) {
                                str3 = "Completed";
                            } else {
                                str3 = "Timeout";
                            }
                            String str19 = str3;
                            if (r3 == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new PromptResult(str19, strExtractText$app_githubDebug, z, i, str2);
                        } while (!Intrinsics.areEqual(((MessageEntity) objPrevious2).getRole(), "assistant"));
                        messageEntity3 = (MessageEntity) objPrevious2;
                        if (messageEntity3 != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity3.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r3 != 0) {
                            str3 = "Completed";
                        } else {
                            str3 = "Timeout";
                        }
                        String str110 = str3;
                        if (r3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str110, strExtractText$app_githubDebug, z, i, str2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$context, this.$sessionId, this.$messageId, this.$wait, this.$timeoutMs, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object retry(Context context, String sessionId, String messageId, boolean wait, long timeoutMs, Continuation<? super PromptResult> continuation) {
        return ChatViewModelStore.INSTANCE.holdingForSend(sessionId, new C00612(context, sessionId, messageId, wait, timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$rerunFromToolBlock$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$rerunFromToolBlock$2", f = "HeadlessChatRunner.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {421, 433, 459, 463}, m = "invokeSuspend", n = {"app", "vm", "app", "vm", "app", "before", "before", "finished"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "I$0", "I$0", "I$1"})
    static final class C00602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PromptResult>, Object> {
        final /* synthetic */ String $assistantMessageId;
        final /* synthetic */ String $blockId;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ boolean $wait;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00602(Context context, String str, String str2, String str3, boolean z, long j, Continuation<? super C00602> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$sessionId = str;
            this.$assistantMessageId = str2;
            this.$blockId = str3;
            this.$wait = z;
            this.$timeoutMs = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00602(this.$context, this.$sessionId, this.$assistantMessageId, this.$blockId, this.$wait, this.$timeoutMs, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PromptResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0098  */
        /* JADX WARN: Code duplicated, block: B:18:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:20:0x00c5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:26:0x00de  */
        /* JADX WARN: Code duplicated, block: B:28:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:30:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:32:0x0107  */
        /* JADX WARN: Code duplicated, block: B:34:0x0122 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0123  */
        /* JADX WARN: Code duplicated, block: B:38:0x012c  */
        /* JADX WARN: Code duplicated, block: B:39:0x0131  */
        /* JADX WARN: Code duplicated, block: B:42:0x014f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x0150  */
        /* JADX WARN: Code duplicated, block: B:47:0x0163  */
        /* JADX WARN: Code duplicated, block: B:53:0x017e  */
        /* JADX WARN: Code duplicated, block: B:54:0x0181  */
        /* JADX WARN: Code duplicated, block: B:57:0x0186  */
        /* JADX WARN: Code duplicated, block: B:58:0x0194  */
        /* JADX WARN: Code duplicated, block: B:60:0x0197  */
        /* JADX WARN: Code duplicated, block: B:61:0x0199  */
        /* JADX WARN: Code duplicated, block: B:65:0x0178 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v20 */
        /* JADX WARN: Type inference failed for: r7v21 */
        /* JADX WARN: Type inference failed for: r7v23 */
        public final Object invokeSuspend(Object obj) throws RPCException {
            Object obj2;
            Object obj3;
            MinisApp minisApp;
            ChatViewModel chatViewModel;
            Object objLoadMessages;
            int size;
            String strAssistantMessageIdForToolBlock;
            Object objWithTimeoutOrNull;
            int i;
            Boolean bool;
            boolean zBooleanValue;
            Object objLoadMessages2;
            Object obj4;
            ?? r7;
            ListIterator listIterator;
            Object objPrevious;
            MessageEntity messageEntity;
            String str;
            String strExtractText$app_githubDebug;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MinisApp minisAppApp = HeadlessChatRunner.INSTANCE.app(this.$context);
                    ChatViewModel chatViewModelViewModel$default = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                    this.L$0 = minisAppApp;
                    this.L$1 = chatViewModelViewModel$default;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$rerunFromToolBlock$2$ready$1(chatViewModelViewModel$default, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    obj3 = objWithContext;
                    minisApp = minisAppApp;
                    chatViewModel = chatViewModelViewModel$default;
                    if (((String) obj3) == null) {
                        return new PromptResult("Error", "no_provider_resolved_in_5s", false, 0, this.$assistantMessageId);
                    }
                    this.L$0 = minisApp;
                    this.L$1 = chatViewModel;
                    this.label = 2;
                    objLoadMessages = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    size = ((List) objLoadMessages).size();
                    strAssistantMessageIdForToolBlock = chatViewModel.assistantMessageIdForToolBlock(this.$blockId);
                    if (strAssistantMessageIdForToolBlock == null) {
                        strAssistantMessageIdForToolBlock = this.$assistantMessageId;
                    }
                    if (!chatViewModel.rerunFromToolBlock(strAssistantMessageIdForToolBlock, this.$blockId)) {
                        return new PromptResult("Error", "rerun_rejected (streaming / not_found / not_tool_block)", false, 0, this.$assistantMessageId);
                    }
                    if (!this.$wait) {
                        return new PromptResult("Rerunning", null, false, 0, this.$assistantMessageId);
                    }
                    this.L$0 = minisApp;
                    this.L$1 = null;
                    this.I$0 = size;
                    this.label = 3;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$rerunFromToolBlock$2$finished$1(chatViewModel, null), (Continuation) this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = size;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    this.L$0 = null;
                    this.I$0 = i;
                    this.I$1 = zBooleanValue ? 1 : 0;
                    this.label = 4;
                    objLoadMessages2 = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = objLoadMessages2;
                    r7 = zBooleanValue;
                    List list = (List) obj4;
                    listIterator = list.listIterator(list.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        } else {
                            objPrevious = null;
                        }
                        messageEntity = (MessageEntity) objPrevious;
                        if (r7 != 0) {
                            str = "Completed";
                        } else {
                            str = "Timeout";
                        }
                        String str2 = str;
                        if (messageEntity != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r7 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str2, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list.size(), 0), this.$assistantMessageId);
                    } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "assistant"));
                    messageEntity = (MessageEntity) objPrevious;
                    if (r7 != 0) {
                        str = "Completed";
                    } else {
                        str = "Timeout";
                    }
                    String str3 = str;
                    if (messageEntity != null) {
                        strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                    } else {
                        strExtractText$app_githubDebug = null;
                    }
                    if (r7 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new PromptResult(str3, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list.size(), 0), this.$assistantMessageId);
                case 1:
                    obj3 = obj;
                    ChatViewModel chatViewModel2 = (ChatViewModel) this.L$1;
                    MinisApp minisApp2 = (MinisApp) this.L$0;
                    ResultKt.throwOnFailure(obj3);
                    minisApp = minisApp2;
                    chatViewModel = chatViewModel2;
                    obj2 = obj3;
                    if (((String) obj3) == null) {
                        return new PromptResult("Error", "no_provider_resolved_in_5s", false, 0, this.$assistantMessageId);
                    }
                    this.L$0 = minisApp;
                    this.L$1 = chatViewModel;
                    this.label = 2;
                    objLoadMessages = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    size = ((List) objLoadMessages).size();
                    strAssistantMessageIdForToolBlock = chatViewModel.assistantMessageIdForToolBlock(this.$blockId);
                    if (strAssistantMessageIdForToolBlock == null) {
                        strAssistantMessageIdForToolBlock = this.$assistantMessageId;
                    }
                    if (!chatViewModel.rerunFromToolBlock(strAssistantMessageIdForToolBlock, this.$blockId)) {
                        return new PromptResult("Error", "rerun_rejected (streaming / not_found / not_tool_block)", false, 0, this.$assistantMessageId);
                    }
                    if (!this.$wait) {
                        return new PromptResult("Rerunning", null, false, 0, this.$assistantMessageId);
                    }
                    this.L$0 = minisApp;
                    this.L$1 = null;
                    this.I$0 = size;
                    this.label = 3;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$rerunFromToolBlock$2$finished$1(chatViewModel, null), (Continuation) this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = size;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    this.L$0 = null;
                    this.I$0 = i;
                    this.I$1 = zBooleanValue ? 1 : 0;
                    this.label = 4;
                    objLoadMessages2 = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = objLoadMessages2;
                    r7 = zBooleanValue;
                    List list2 = (List) obj4;
                    listIterator = list2.listIterator(list2.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        } else {
                            objPrevious = null;
                        }
                        messageEntity = (MessageEntity) objPrevious;
                        if (r7 != 0) {
                            str = "Completed";
                        } else {
                            str = "Timeout";
                        }
                        String str4 = str;
                        if (messageEntity != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r7 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str4, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list2.size(), 0), this.$assistantMessageId);
                    } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "assistant"));
                    messageEntity = (MessageEntity) objPrevious;
                    if (r7 != 0) {
                        str = "Completed";
                    } else {
                        str = "Timeout";
                    }
                    String str5 = str;
                    if (messageEntity != null) {
                        strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                    } else {
                        strExtractText$app_githubDebug = null;
                    }
                    if (r7 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new PromptResult(str5, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list2.size(), 0), this.$assistantMessageId);
                case 2:
                    objLoadMessages = obj;
                    ChatViewModel chatViewModel3 = (ChatViewModel) this.L$1;
                    MinisApp minisApp3 = (MinisApp) this.L$0;
                    ResultKt.throwOnFailure(objLoadMessages);
                    minisApp = minisApp3;
                    chatViewModel = chatViewModel3;
                    obj2 = objLoadMessages;
                    size = ((List) objLoadMessages).size();
                    strAssistantMessageIdForToolBlock = chatViewModel.assistantMessageIdForToolBlock(this.$blockId);
                    if (strAssistantMessageIdForToolBlock == null) {
                        strAssistantMessageIdForToolBlock = this.$assistantMessageId;
                    }
                    if (!chatViewModel.rerunFromToolBlock(strAssistantMessageIdForToolBlock, this.$blockId)) {
                        return new PromptResult("Error", "rerun_rejected (streaming / not_found / not_tool_block)", false, 0, this.$assistantMessageId);
                    }
                    if (!this.$wait) {
                        return new PromptResult("Rerunning", null, false, 0, this.$assistantMessageId);
                    }
                    this.L$0 = minisApp;
                    this.L$1 = null;
                    this.I$0 = size;
                    this.label = 3;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new HeadlessChatRunner$rerunFromToolBlock$2$finished$1(chatViewModel, null), (Continuation) this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = size;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    this.L$0 = null;
                    this.I$0 = i;
                    this.I$1 = zBooleanValue ? 1 : 0;
                    this.label = 4;
                    objLoadMessages2 = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = objLoadMessages2;
                    r7 = zBooleanValue;
                    List list3 = (List) obj4;
                    listIterator = list3.listIterator(list3.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        } else {
                            objPrevious = null;
                        }
                        messageEntity = (MessageEntity) objPrevious;
                        if (r7 != 0) {
                            str = "Completed";
                        } else {
                            str = "Timeout";
                        }
                        String str6 = str;
                        if (messageEntity != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r7 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str6, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list3.size(), 0), this.$assistantMessageId);
                    } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "assistant"));
                    messageEntity = (MessageEntity) objPrevious;
                    if (r7 != 0) {
                        str = "Completed";
                    } else {
                        str = "Timeout";
                    }
                    String str7 = str;
                    if (messageEntity != null) {
                        strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                    } else {
                        strExtractText$app_githubDebug = null;
                    }
                    if (r7 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new PromptResult(str7, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list3.size(), 0), this.$assistantMessageId);
                case 3:
                    i = this.I$0;
                    MinisApp minisApp4 = (MinisApp) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    minisApp = minisApp4;
                    objWithTimeoutOrNull = obj;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    this.L$0 = null;
                    this.I$0 = i;
                    this.I$1 = zBooleanValue ? 1 : 0;
                    this.label = 4;
                    objLoadMessages2 = minisApp.getChatRepository().getDao$app_githubDebug().loadMessages(this.$sessionId, (Continuation) this);
                    if (objLoadMessages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = objLoadMessages2;
                    r7 = zBooleanValue;
                    List list4 = (List) obj4;
                    listIterator = list4.listIterator(list4.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        } else {
                            objPrevious = null;
                        }
                        messageEntity = (MessageEntity) objPrevious;
                        if (r7 != 0) {
                            str = "Completed";
                        } else {
                            str = "Timeout";
                        }
                        String str8 = str;
                        if (messageEntity != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r7 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str8, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list4.size(), 0), this.$assistantMessageId);
                    } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "assistant"));
                    messageEntity = (MessageEntity) objPrevious;
                    if (r7 != 0) {
                        str = "Completed";
                    } else {
                        str = "Timeout";
                    }
                    String str9 = str;
                    if (messageEntity != null) {
                        strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                    } else {
                        strExtractText$app_githubDebug = null;
                    }
                    if (r7 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new PromptResult(str9, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list4.size(), 0), this.$assistantMessageId);
                case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                    obj4 = obj;
                    int i2 = this.I$1;
                    i = this.I$0;
                    ResultKt.throwOnFailure(obj4);
                    r7 = i2;
                    List list5 = (List) obj4;
                    listIterator = list5.listIterator(list5.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        } else {
                            objPrevious = null;
                        }
                        messageEntity = (MessageEntity) objPrevious;
                        if (r7 != 0) {
                            str = "Completed";
                        } else {
                            str = "Timeout";
                        }
                        String str10 = str;
                        if (messageEntity != null) {
                            strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                        } else {
                            strExtractText$app_githubDebug = null;
                        }
                        if (r7 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new PromptResult(str10, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list5.size(), 0), this.$assistantMessageId);
                    } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "assistant"));
                    messageEntity = (MessageEntity) objPrevious;
                    if (r7 != 0) {
                        str = "Completed";
                    } else {
                        str = "Timeout";
                    }
                    String str11 = str;
                    if (messageEntity != null) {
                        strExtractText$app_githubDebug = HeadlessChatRunner.INSTANCE.extractText$app_githubDebug(messageEntity.getPartsJson());
                    } else {
                        strExtractText$app_githubDebug = null;
                    }
                    if (r7 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new PromptResult(str11, strExtractText$app_githubDebug, z, RangesKt.coerceAtLeast(i - list5.size(), 0), this.$assistantMessageId);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object rerunFromToolBlock(Context context, String sessionId, String assistantMessageId, String blockId, boolean wait, long timeoutMs, Continuation<? super PromptResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C00602(context, sessionId, assistantMessageId, blockId, wait, timeoutMs, null), continuation);
    }

    public static /* synthetic */ Object compact$default(HeadlessChatRunner headlessChatRunner, Context context, String str, boolean z, long j, String str2, boolean z2, Continuation continuation, int i, Object obj) {
        String str3;
        boolean z3;
        if ((i & 16) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        if ((i & 32) == 0) {
            z3 = z2;
        } else {
            z3 = true;
        }
        return headlessChatRunner.compact(context, str, z, j, str3, z3, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$compact$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/debug/HeadlessChatRunner$CompactResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$compact$2", f = "HeadlessChatRunner.kt", i = {0, 1, 1, 2, 2}, l = {497, 546, 560}, m = "invokeSuspend", n = {"vm", "vm", "priorSummary", "vm", "priorSummary"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    static final class C00572 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CompactResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $includesBoundary;
        final /* synthetic */ String $messageId;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ boolean $wait;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00572(Context context, String str, String str2, boolean z, boolean z2, long j, Continuation<? super C00572> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$sessionId = str;
            this.$messageId = str2;
            this.$includesBoundary = z;
            this.$wait = z2;
            this.$timeoutMs = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00572(this.$context, this.$sessionId, this.$messageId, this.$includesBoundary, this.$wait, this.$timeoutMs, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CompactResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:17:0x007e  */
        /* JADX WARN: Code duplicated, block: B:19:0x008e  */
        /* JADX WARN: Code duplicated, block: B:21:0x009a  */
        /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00df  */
        /* JADX WARN: Code duplicated, block: B:35:0x00fc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:39:0x010d  */
        /* JADX WARN: Code duplicated, block: B:41:0x0124  */
        /* JADX WARN: Code duplicated, block: B:43:0x0143 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x0144  */
        /* JADX WARN: Code duplicated, block: B:47:0x015b  */
        /* JADX WARN: Code duplicated, block: B:49:0x0160  */
        /* JADX WARN: Code duplicated, block: B:53:0x0169  */
        /* JADX WARN: Code duplicated, block: B:55:0x016c  */
        /* JADX WARN: Code duplicated, block: B:56:0x016e  */
        /* JADX WARN: Code duplicated, block: B:59:0x0174  */
        /* JADX WARN: Code duplicated, block: B:60:0x0177  */
        /* JADX WARN: Code duplicated, block: B:67:0x0181  */
        public final Object invokeSuspend(Object $result) {
            ChatViewModel vm;
            String ready;
            String priorSummary;
            Object objWithContext;
            String priorSummary2;
            ChatViewModel vm2;
            Boolean flippedOn;
            String priorSummary3;
            boolean finished;
            String newSummary;
            boolean changed;
            String str;
            String str2;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ChatViewModel vm3 = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                    this.L$0 = vm3;
                    this.label = 1;
                    Object objWithContext2 = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$ready$1(vm3, null), (Continuation) this);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext2;
                    vm = vm3;
                    ready = (String) $result;
                    if (ready == null) {
                        return new CompactResult("Error", null, false, "no_provider_resolved_in_5s");
                    }
                    if (((Boolean) vm.isStreaming().getValue()).booleanValue()) {
                        return new CompactResult("Error", null, false, "stream_in_progress");
                    }
                    if (((Boolean) vm.isCompacting().getValue()).booleanValue()) {
                        return new CompactResult("Error", null, false, "compact_already_in_progress");
                    }
                    priorSummary = (String) vm.getCompactSummary().getValue();
                    if (this.$messageId != null) {
                        vm.compactBefore(this.$messageId, this.$includesBoundary);
                    } else {
                        vm.runCompactNow();
                    }
                    if (!this.$wait) {
                        return new CompactResult("Running", null, false, null);
                    }
                    this.L$0 = vm;
                    this.L$1 = priorSummary;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$flippedOn$1(vm, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ChatViewModel chatViewModel = vm;
                    priorSummary2 = priorSummary;
                    $result = objWithContext;
                    vm2 = chatViewModel;
                    flippedOn = (Boolean) $result;
                    if (!Intrinsics.areEqual(flippedOn, Boxing.boxBoolean(true))) {
                        return new CompactResult("NoOp", (String) vm2.getCompactSummary().getValue(), false, "compact_skipped_no_change");
                    }
                    this.L$0 = vm2;
                    this.L$1 = priorSummary2;
                    this.label = 3;
                    $result = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$finished$1(this.$timeoutMs, vm2, null), (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    priorSummary3 = priorSummary2;
                    finished = ((Boolean) $result).booleanValue();
                    newSummary = (String) vm2.getCompactSummary().getValue();
                    if (Intrinsics.areEqual(newSummary, priorSummary3)) {
                        changed = false;
                    } else {
                        str2 = newSummary;
                        if (str2 != null || StringsKt.isBlank(str2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            changed = false;
                        } else {
                            changed = true;
                        }
                    }
                    if (finished) {
                        str = "Completed";
                        if (changed) {
                        }
                    } else {
                        str = "Timeout";
                    }
                    return new CompactResult(str, newSummary, finished ? false : true, null);
                case 1:
                    ChatViewModel vm4 = (ChatViewModel) this.L$0;
                    ResultKt.throwOnFailure($result);
                    vm = vm4;
                    ready = (String) $result;
                    if (ready == null) {
                        return new CompactResult("Error", null, false, "no_provider_resolved_in_5s");
                    }
                    if (((Boolean) vm.isStreaming().getValue()).booleanValue()) {
                        return new CompactResult("Error", null, false, "stream_in_progress");
                    }
                    if (((Boolean) vm.isCompacting().getValue()).booleanValue()) {
                        return new CompactResult("Error", null, false, "compact_already_in_progress");
                    }
                    priorSummary = (String) vm.getCompactSummary().getValue();
                    if (this.$messageId != null) {
                        vm.compactBefore(this.$messageId, this.$includesBoundary);
                    } else {
                        vm.runCompactNow();
                    }
                    if (!this.$wait) {
                        return new CompactResult("Running", null, false, null);
                    }
                    this.L$0 = vm;
                    this.L$1 = priorSummary;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$flippedOn$1(vm, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ChatViewModel chatViewModel2 = vm;
                    priorSummary2 = priorSummary;
                    $result = objWithContext;
                    vm2 = chatViewModel2;
                    flippedOn = (Boolean) $result;
                    if (!Intrinsics.areEqual(flippedOn, Boxing.boxBoolean(true))) {
                        return new CompactResult("NoOp", (String) vm2.getCompactSummary().getValue(), false, "compact_skipped_no_change");
                    }
                    this.L$0 = vm2;
                    this.L$1 = priorSummary2;
                    this.label = 3;
                    $result = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$finished$1(this.$timeoutMs, vm2, null), (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    priorSummary3 = priorSummary2;
                    finished = ((Boolean) $result).booleanValue();
                    newSummary = (String) vm2.getCompactSummary().getValue();
                    if (Intrinsics.areEqual(newSummary, priorSummary3)) {
                        changed = false;
                    } else {
                        str2 = newSummary;
                        if (str2 != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (z) {
                            changed = true;
                        } else {
                            changed = false;
                        }
                    }
                    if (finished) {
                        str = "Timeout";
                    } else {
                        str = "Completed";
                        if (changed) {
                        }
                    }
                    return new CompactResult(str, newSummary, finished ? false : true, null);
                case 2:
                    String priorSummary4 = (String) this.L$1;
                    ChatViewModel vm5 = (ChatViewModel) this.L$0;
                    ResultKt.throwOnFailure($result);
                    vm2 = vm5;
                    priorSummary2 = priorSummary4;
                    flippedOn = (Boolean) $result;
                    if (!Intrinsics.areEqual(flippedOn, Boxing.boxBoolean(true))) {
                        return new CompactResult("NoOp", (String) vm2.getCompactSummary().getValue(), false, "compact_skipped_no_change");
                    }
                    this.L$0 = vm2;
                    this.L$1 = priorSummary2;
                    this.label = 3;
                    $result = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$compact$2$finished$1(this.$timeoutMs, vm2, null), (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    priorSummary3 = priorSummary2;
                    finished = ((Boolean) $result).booleanValue();
                    newSummary = (String) vm2.getCompactSummary().getValue();
                    if (Intrinsics.areEqual(newSummary, priorSummary3)) {
                        changed = false;
                    } else {
                        str2 = newSummary;
                        if (str2 != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (z) {
                            changed = true;
                        } else {
                            changed = false;
                        }
                    }
                    if (finished) {
                        str = "Timeout";
                    } else {
                        str = "Completed";
                        if (changed) {
                        }
                    }
                    return new CompactResult(str, newSummary, finished ? false : true, null);
                case 3:
                    priorSummary3 = (String) this.L$1;
                    ChatViewModel vm6 = (ChatViewModel) this.L$0;
                    ResultKt.throwOnFailure($result);
                    vm2 = vm6;
                    finished = ((Boolean) $result).booleanValue();
                    newSummary = (String) vm2.getCompactSummary().getValue();
                    if (Intrinsics.areEqual(newSummary, priorSummary3)) {
                        changed = false;
                    } else {
                        str2 = newSummary;
                        if (str2 != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (z) {
                            changed = true;
                        } else {
                            changed = false;
                        }
                    }
                    if (finished) {
                        str = "Timeout";
                    } else {
                        str = "Completed";
                        if (changed) {
                        }
                    }
                    return new CompactResult(str, newSummary, finished ? false : true, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object compact(Context context, String sessionId, boolean wait, long timeoutMs, String messageId, boolean includesBoundary, Continuation<? super CompactResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C00572(context, sessionId, messageId, includesBoundary, wait, timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$revertCompact$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$revertCompact$2", f = "HeadlessChatRunner.kt", i = {0}, l = {587}, m = "invokeSuspend", n = {"vm"}, s = {"L$0"})
    static final class C00622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $sessionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00622(Context context, String str, Continuation<? super C00622> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$sessionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00622(this.$context, this.$sessionId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws RPCException {
            ChatViewModel vm;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    vm = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                    this.L$0 = vm;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new HeadlessChatRunner$revertCompact$2$ready$1(vm, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                case 1:
                    ChatViewModel vm2 = (ChatViewModel) this.L$0;
                    ResultKt.throwOnFailure($result);
                    vm = vm2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String ready = (String) $result;
            if (ready == null) {
                throw new RPCException(-32000, "Session VM did not resolve a provider within 5s");
            }
            vm.revertCompact();
            return Unit.INSTANCE;
        }
    }

    public final Object revertCompact(Context context, String sessionId, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C00622(context, sessionId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$cancel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$cancel$2", f = "HeadlessChatRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00562(String str, Continuation<? super C00562> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00562(this.$sessionId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Cached cached = HeadlessChatRunner.INSTANCE.liveCached(this.$sessionId);
                    if (cached == null) {
                        return Boxing.boxBoolean(false);
                    }
                    ChatViewModel vm = cached.getProvider().get(ChatViewModel.class);
                    boolean wasRunning = ((Boolean) vm.isStreaming().getValue()).booleanValue();
                    if (wasRunning) {
                        ChatViewModel.cancelStream$default(vm, false, 1, (Object) null);
                    }
                    return Boxing.boxBoolean(wasRunning);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object cancel(Context context, String sessionId, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C00562(sessionId, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.HeadlessChatRunner$selectModel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.HeadlessChatRunner$selectModel$2", f = "HeadlessChatRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $entryId;
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00632(Context context, String str, String str2, Continuation<? super C00632> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$sessionId = str;
            this.$entryId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00632(this.$context, this.$sessionId, this.$entryId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ChatViewModel vm = HeadlessChatRunner.viewModel$default(HeadlessChatRunner.INSTANCE, this.$context, this.$sessionId, null, 4, null);
                    vm.selectEntry(this.$entryId);
                    return TuplesKt.to(vm.getModelName().getValue(), ((ThinkingLevel) vm.getThinkingLevel().getValue()).name());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object selectModel(Context context, String sessionId, String entryId, Continuation<? super Pair<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C00632(context, sessionId, entryId, null), continuation);
    }

    public final synchronized void forget(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        providers.remove(sessionId);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    public final String responseTextFor$app_githubDebug(String sentText, final List<Pair<String, String>> rows, int fromIndex) {
        Object element$iv;
        boolean z;
        ScheduledTaskMarker scheduledTaskMarker;
        Intrinsics.checkNotNullParameter(sentText, "sentText");
        Intrinsics.checkNotNullParameter(rows, "rows");
        ScheduledTaskMarker marker = ScheduledTaskMarker.Companion.parse(sentText);
        if (marker == null || fromIndex < 0) {
            ListIterator<Pair<String, String>> listIterator = rows.listIterator(rows.size());
            do {
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = listIterator.previous();
            } while (!Intrinsics.areEqual(((Pair) element$iv).getFirst(), "assistant"));
            Pair<String, String> pair = (Pair) element$iv;
            if (pair != null) {
                return INSTANCE.extractText$app_githubDebug((String) pair.getSecond());
            }
            return null;
        }
        Iterable $this$lastOrNull$iv = RangesKt.until(fromIndex, rows.size());
        Object last$iv = null;
        for (Object element$iv2 : $this$lastOrNull$iv) {
            int i = ((Number) element$iv2).intValue();
            if (Intrinsics.areEqual(rows.get(i).getFirst(), "user")) {
                String it = INSTANCE.extractText$app_githubDebug((String) rows.get(i).getSecond());
                String taskId = (it == null || (scheduledTaskMarker = ScheduledTaskMarker.Companion.parse(it)) == null) ? null : scheduledTaskMarker.getTaskId();
                if (Intrinsics.areEqual(taskId, marker.getTaskId())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                last$iv = element$iv2;
            }
        }
        Integer num = (Integer) last$iv;
        if (num == null) {
            return null;
        }
        int envelopeIdx = num.intValue();
        return (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(envelopeIdx + 1, rows.size())), new Function1() { // from class: com.openminis.app.debug.HeadlessChatRunner$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HeadlessChatRunner.responseTextFor$lambda$5(rows, ((Integer) obj).intValue()));
            }
        }), new Function1() { // from class: com.openminis.app.debug.HeadlessChatRunner$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return HeadlessChatRunner.responseTextFor$lambda$7(rows, ((Integer) obj).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean responseTextFor$lambda$5(List $rows, int it) {
        return Intrinsics.areEqual(((Pair) $rows.get(it)).getFirst(), "assistant");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String responseTextFor$lambda$7(List $rows, int it) {
        String t = INSTANCE.extractText$app_githubDebug((String) ((Pair) $rows.get(it)).getSecond());
        if (t == null || StringsKt.isBlank(t)) {
            return null;
        }
        return t;
    }

    public final String extractText$app_githubDebug(String partsJson) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        String str = null;
        try {
            JSONArray arr = new JSONArray(partsJson);
            StringBuilder sb = new StringBuilder();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && Intrinsics.areEqual(o.optString("type"), "text")) {
                    sb.append(o.optString("value", ""));
                }
            }
            String string = sb.toString();
            if (string.length() == 0) {
                string = null;
            }
            return string;
        } catch (Exception e) {
            String str2 = partsJson;
            if (!(str2.length() == 0)) {
                str = str2;
            }
            return str;
        }
    }

    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", "", "status", "", "responseText", "timedOut", "", "deletedMessageCount", "", "retriedMessageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getResponseText", "getTimedOut", "()Z", "getDeletedMessageCount", "()I", "getRetriedMessageId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PromptResult {
        public static final int $stable = 0;
        private final int deletedMessageCount;
        private final String responseText;
        private final String retriedMessageId;
        private final String status;
        private final boolean timedOut;

        public static /* synthetic */ PromptResult copy$default(PromptResult promptResult, String str, String str2, boolean z, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = promptResult.status;
            }
            if ((i2 & 2) != 0) {
                str2 = promptResult.responseText;
            }
            String str4 = str2;
            if ((i2 & 4) != 0) {
                z = promptResult.timedOut;
            }
            boolean z2 = z;
            if ((i2 & 8) != 0) {
                i = promptResult.deletedMessageCount;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str3 = promptResult.retriedMessageId;
            }
            return promptResult.copy(str, str4, z2, i3, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResponseText() {
            return this.responseText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTimedOut() {
            return this.timedOut;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDeletedMessageCount() {
            return this.deletedMessageCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRetriedMessageId() {
            return this.retriedMessageId;
        }

        public final PromptResult copy(String status, String responseText, boolean timedOut, int deletedMessageCount, String retriedMessageId) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new PromptResult(status, responseText, timedOut, deletedMessageCount, retriedMessageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromptResult)) {
                return false;
            }
            PromptResult promptResult = (PromptResult) other;
            return Intrinsics.areEqual(this.status, promptResult.status) && Intrinsics.areEqual(this.responseText, promptResult.responseText) && this.timedOut == promptResult.timedOut && this.deletedMessageCount == promptResult.deletedMessageCount && Intrinsics.areEqual(this.retriedMessageId, promptResult.retriedMessageId);
        }

        public int hashCode() {
            return (((((((this.status.hashCode() * 31) + (this.responseText == null ? 0 : this.responseText.hashCode())) * 31) + Boolean.hashCode(this.timedOut)) * 31) + Integer.hashCode(this.deletedMessageCount)) * 31) + (this.retriedMessageId != null ? this.retriedMessageId.hashCode() : 0);
        }

        public String toString() {
            return "PromptResult(status=" + this.status + ", responseText=" + this.responseText + ", timedOut=" + this.timedOut + ", deletedMessageCount=" + this.deletedMessageCount + ", retriedMessageId=" + this.retriedMessageId + ")";
        }

        public PromptResult(String status, String responseText, boolean timedOut, int deletedMessageCount, String retriedMessageId) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.responseText = responseText;
            this.timedOut = timedOut;
            this.deletedMessageCount = deletedMessageCount;
            this.retriedMessageId = retriedMessageId;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PromptResult(String str, String str2, boolean z, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            int i3;
            String str4;
            if ((i2 & 8) == 0) {
                i3 = i;
            } else {
                i3 = 0;
            }
            if ((i2 & 16) == 0) {
                str4 = str3;
            } else {
                str4 = null;
            }
            this(str, str2, z, i3, str4);
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getResponseText() {
            return this.responseText;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final int getDeletedMessageCount() {
            return this.deletedMessageCount;
        }

        public final String getRetriedMessageId() {
            return this.retriedMessageId;
        }
    }

    /* JADX INFO: compiled from: HeadlessChatRunner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/debug/HeadlessChatRunner$CompactResult;", "", "status", "", "summary", "timedOut", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getSummary", "getTimedOut", "()Z", "getError", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CompactResult {
        public static final int $stable = 0;
        private final String error;
        private final String status;
        private final String summary;
        private final boolean timedOut;

        public static /* synthetic */ CompactResult copy$default(CompactResult compactResult, String str, String str2, boolean z, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = compactResult.status;
            }
            if ((i & 2) != 0) {
                str2 = compactResult.summary;
            }
            if ((i & 4) != 0) {
                z = compactResult.timedOut;
            }
            if ((i & 8) != 0) {
                str3 = compactResult.error;
            }
            return compactResult.copy(str, str2, z, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTimedOut() {
            return this.timedOut;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final CompactResult copy(String status, String summary, boolean timedOut, String error) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new CompactResult(status, summary, timedOut, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompactResult)) {
                return false;
            }
            CompactResult compactResult = (CompactResult) other;
            return Intrinsics.areEqual(this.status, compactResult.status) && Intrinsics.areEqual(this.summary, compactResult.summary) && this.timedOut == compactResult.timedOut && Intrinsics.areEqual(this.error, compactResult.error);
        }

        public int hashCode() {
            return (((((this.status.hashCode() * 31) + (this.summary == null ? 0 : this.summary.hashCode())) * 31) + Boolean.hashCode(this.timedOut)) * 31) + (this.error != null ? this.error.hashCode() : 0);
        }

        public String toString() {
            return "CompactResult(status=" + this.status + ", summary=" + this.summary + ", timedOut=" + this.timedOut + ", error=" + this.error + ")";
        }

        public CompactResult(String status, String summary, boolean timedOut, String error) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.summary = summary;
            this.timedOut = timedOut;
            this.error = error;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final String getError() {
            return this.error;
        }
    }
}
