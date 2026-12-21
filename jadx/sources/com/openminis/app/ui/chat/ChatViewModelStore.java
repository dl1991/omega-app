package com.openminis.app.ui.chat;

import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.service.SessionActivityTracker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModelStore.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003defB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0005J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0014\u001a\u00020\u0005J:\u0010$\u001a\u0002H%\"\u0004\b\u0000\u0010%2\u0006\u0010\u0014\u001a\u00020\u00052\u001c\u0010&\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0(\u0012\u0006\u0012\u0004\u0018\u00010\u00010'H\u0086@¢\u0006\u0002\u0010)J\u0015\u0010*\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010+J\u001a\u0010,\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\fH\u0007J\u0012\u0010/\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u00100\u001a\u00020\"2\u0006\u0010.\u001a\u00020\fH\u0002J\u0006\u00101\u001a\u00020\u000eJ\u0010\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020\u0005H\u0002J\u000e\u00104\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u00109\u001a\u00020\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u000e\u0010:\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005J\u001c\u0010I\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010\u00052\b\u0010K\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010I\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u0005H\u0002J5\u0010M\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001bH\u0000¢\u0006\u0002\bSJ\u001e\u0010T\u001a\u00020\u00052\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u0005J\u0010\u0010U\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020\u0005H\u0002J\u0016\u0010V\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u001bJ\u000e\u0010X\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010Y\u001a\u00020\"2\u0006\u0010Z\u001a\u00020?H\u0002J\u0010\u0010[\u001a\u00020\"2\u0006\u0010L\u001a\u00020\u0005H\u0002J\r\u0010\\\u001a\u00020\"H\u0000¢\u0006\u0002\b]J\u000e\u0010a\u001a\u00020\"2\u0006\u0010b\u001a\u00020`J\u0010\u0010c\u001a\u0004\u0018\u00010`2\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u00106\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b7\u00108R\u000e\u0010>\u001a\u00020?X\u0080T¢\u0006\u0002\n\u0000R \u0010@\u001a\b\u0012\u0004\u0012\u00020?0!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020F0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020?X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/openminis/app/ui/chat/ChatViewModelStore;", "", "<init>", "()V", "TAG", "", "stores", "Ljava/util/LinkedHashMap;", "Landroidx/lifecycle/ViewModelStore;", "Lkotlin/collections/LinkedHashMap;", "poolKinds", "", "Lcom/openminis/app/ui/chat/ChatViewModelStore$PoolKind;", "MAX_CACHED_NORMAL", "", "MAX_CACHED_CHILD", "aliases", "aliasGeneration", "Landroidx/compose/runtime/MutableIntState;", "resolveKey", "sessionId", "resolvePersistedId", "existing", "Lcom/openminis/app/ui/chat/ChatViewModel;", "viewModelIn", "store", "isLiveStore", "", "busyKeys", "", "viewers", "Ljava/util/concurrent/ConcurrentHashMap;", "holdWhileViewed", "Lkotlin/Function0;", "", "pendingSends", "holdingForSend", "T", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rememberPersistedId", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ownerFor", "Landroidx/lifecycle/ViewModelStoreOwner;", "kind", "poolSize", "trimToCapacity", "handleMemoryPressure", "dropStoreKeepingChildTag", "key", "release", "activeSessionIdInternal", "activeSessionId", "getActiveSessionId", "()Ljava/lang/String;", "setActiveSession", "clearActiveSession", "rename", "fromSessionId", "toSessionId", "PARKED_DRAFT_LIFETIME_MS", "", "parkedDraftClock", "getParkedDraftClock$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setParkedDraftClock$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "parkedDrafts", "Lcom/openminis/app/ui/chat/ChatViewModelStore$ParkedDraft;", "newChatDraftIds", "", "draftSlotKey", "groupId", "folderId", "draftId", "isUnsentDraft", "isDraft", "realSessionId", "text", "hasAttachments", "busy", "isUnsentDraft$app_githubDebug", "newChatDraftId", "isResumableDraft", "parkDraftIfUnsent", "hasUnsentDraft", "unparkDraft", "purgeExpiredDrafts", "now", "forgetDraft", "clearParkedDraftsForTest", "clearParkedDraftsForTest$app_githubDebug", "STASH_TTL_MS", "pendingTransfer", "Lcom/openminis/app/ui/chat/ChatViewModelStore$PendingTransfer;", "stashPendingTransfer", "transfer", "consumePendingTransfer", "PoolKind", "ParkedDraft", "PendingTransfer", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatViewModelStore {
    public static final int MAX_CACHED_CHILD = 6;
    public static final int MAX_CACHED_NORMAL = 8;
    public static final long PARKED_DRAFT_LIFETIME_MS = 900000;
    private static final long STASH_TTL_MS = 300000;
    private static final String TAG = "ChatVMStore";
    private static volatile String activeSessionIdInternal;
    private static volatile PendingTransfer pendingTransfer;
    public static final ChatViewModelStore INSTANCE = new ChatViewModelStore();
    private static final LinkedHashMap<String, ViewModelStore> stores = new LinkedHashMap<>();
    private static final Map<String, PoolKind> poolKinds = new LinkedHashMap();
    private static final Map<String, String> aliases = new LinkedHashMap();
    private static final MutableIntState aliasGeneration = SnapshotIntStateKt.mutableIntStateOf(0);
    private static final ConcurrentHashMap<String, Integer> viewers = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Integer> pendingSends = new ConcurrentHashMap<>();
    private static volatile Function0<Long> parkedDraftClock = new Function0() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda3
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    };
    private static final Map<String, ParkedDraft> parkedDrafts = new LinkedHashMap();
    private static final Set<String> newChatDraftIds = new LinkedHashSet();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PoolKind.values().length];
            try {
                iArr[PoolKind.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PoolKind.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModelStore$holdingForSend$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModelStore", f = "ChatViewModelStore.kt", i = {0}, l = {304}, m = "holdingForSend", n = {"key"}, s = {"L$0"})
    static final class C01321<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01321(Continuation<? super C01321> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatViewModelStore.this.holdingForSend(null, null, (Continuation) this);
        }
    }

    private ChatViewModelStore() {
    }

    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/ChatViewModelStore$PoolKind;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "CHILD", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum PoolKind {
        NORMAL,
        CHILD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<PoolKind> getEntries() {
            return $ENTRIES;
        }
    }

    private final String resolveKey(String sessionId) {
        String str = aliases.get(sessionId);
        return str == null ? sessionId : str;
    }

    public final synchronized String resolvePersistedId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return resolveKey(sessionId);
    }

    public final synchronized ChatViewModel existing(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ViewModelStore store = stores.get(resolveKey(sessionId));
        if (store == null) {
            return null;
        }
        return viewModelIn(store);
    }

    private final ChatViewModel viewModelIn(ViewModelStore store) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ChatViewModelStore chatViewModelStore = this;
            obj = Result.constructor-impl((ChatViewModel) new ViewModelProvider(store, new ViewModelProvider.Factory() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$viewModelIn$1$1
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    throw new IllegalStateException("no existing view model");
                }
            }, (CreationExtras) null, 4, (DefaultConstructorMarker) null).get(ChatViewModel.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (ChatViewModel) obj;
    }

    public final synchronized boolean isLiveStore(String sessionId, ViewModelStore store) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(store, "store");
        return stores.get(resolveKey(sessionId)) == store;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    private final Set<String> busyKeys() {
        Object obj;
        Object obj2;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            ChatViewModelStore $this$busyKeys_u24lambda_u242 = this;
            Iterable $this$map$iv = (Iterable) SessionActivityTracker.INSTANCE.getActiveSessions().getValue();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add($this$busyKeys_u24lambda_u242.resolveKey(it));
            }
            obj = Result.constructor-impl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List tracked = (List) obj;
        Iterable iterableEntrySet = stores.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$filter$iv = iterableEntrySet;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Map.Entry entry = (Map.Entry) element$iv$iv;
            Intrinsics.checkNotNull(entry);
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            ViewModelStore store = (ViewModelStore) value;
            ChatViewModelStore $this$busyKeys_u24lambda_u244_u24lambda_u243 = INSTANCE;
            try {
                Result.Companion companion3 = Result.Companion;
                ChatViewModel chatViewModelViewModelIn = $this$busyKeys_u24lambda_u244_u24lambda_u243.viewModelIn(store);
                if (chatViewModelViewModelIn != null) {
                    z = true;
                    if (!chatViewModelViewModelIn.hasWorkInFlight()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            if (((Boolean) obj2).booleanValue()) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Map.Entry it2 = (Map.Entry) item$iv$iv2;
            destination$iv$iv3.add((String) it2.getKey());
        }
        List inFlight = (List) destination$iv$iv3;
        List listPlus = CollectionsKt.plus(tracked, inFlight);
        Set<String> setKeySet = pendingSends.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List listPlus2 = CollectionsKt.plus(listPlus, setKeySet);
        Set<String> setKeySet2 = viewers.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        return CollectionsKt.toSet(CollectionsKt.plus(listPlus2, setKeySet2));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModelStore$holdWhileViewed$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, Integer.TYPE, "plus", "plus(I)I", 0);
        }

        public final Integer invoke(int p0, int p1) {
            return Integer.valueOf(p0 + p1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        }
    }

    public final Function0<Unit> holdWhileViewed(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        final String key = resolveKey(sessionId);
        ConcurrentHashMap<String, Integer> concurrentHashMap = viewers;
        final AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        concurrentHashMap.merge(key, 1, new BiFunction() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda9
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ChatViewModelStore.holdWhileViewed$lambda$6(anonymousClass1, obj, obj2);
            }
        });
        final Ref.BooleanRef released = new Ref.BooleanRef();
        return new Function0() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda10
            public final Object invoke() {
                return ChatViewModelStore.holdWhileViewed$lambda$9(released, key);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdWhileViewed$lambda$6(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit holdWhileViewed$lambda$9(Ref.BooleanRef $released, String $key) {
        if (!$released.element) {
            $released.element = true;
            ConcurrentHashMap<String, Integer> concurrentHashMap = viewers;
            final Function2 function2 = new Function2() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return ChatViewModelStore.holdWhileViewed$lambda$9$lambda$7((String) obj, (Integer) obj2);
                }
            };
            concurrentHashMap.computeIfPresent($key, new BiFunction() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda8
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return ChatViewModelStore.holdWhileViewed$lambda$9$lambda$8(function2, obj, obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdWhileViewed$lambda$9$lambda$7(String str, Integer n) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.intValue() <= 1) {
            return null;
        }
        return Integer.valueOf(n.intValue() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdWhileViewed$lambda$9$lambda$8(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object holdingForSend(String key, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C01321 c01321;
        Object objInvoke;
        if (continuation instanceof C01321) {
            c01321 = (C01321) continuation;
            if ((c01321.label & Integer.MIN_VALUE) != 0) {
                c01321.label -= Integer.MIN_VALUE;
            } else {
                c01321 = new C01321(continuation);
            }
        } else {
            c01321 = new C01321(continuation);
        }
        Object $result = c01321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c01321.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    key = resolveKey(key);
                    ConcurrentHashMap<String, Integer> concurrentHashMap = pendingSends;
                    Integer numBoxInt = Boxing.boxInt(1);
                    final AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
                    concurrentHashMap.merge(key, numBoxInt, new BiFunction() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda4
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return ChatViewModelStore.holdingForSend$lambda$10(anonymousClass2, obj, obj2);
                        }
                    });
                    c01321.L$0 = key;
                    c01321.label = 1;
                    objInvoke = function1.invoke(c01321);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    key = (String) c01321.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ConcurrentHashMap<String, Integer> concurrentHashMap2 = pendingSends;
            final Function2 function2 = new Function2() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ChatViewModelStore.holdingForSend$lambda$11((String) obj, (Integer) obj2);
                }
            };
            concurrentHashMap2.computeIfPresent(key, new BiFunction() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda6
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return ChatViewModelStore.holdingForSend$lambda$12(function2, obj, obj2);
                }
            });
            return objInvoke;
        } catch (Throwable th) {
            ConcurrentHashMap<String, Integer> concurrentHashMap3 = pendingSends;
            final Function2 function3 = new Function2() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ChatViewModelStore.holdingForSend$lambda$11((String) obj, (Integer) obj2);
                }
            };
            concurrentHashMap3.computeIfPresent(key, new BiFunction() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda6
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return ChatViewModelStore.holdingForSend$lambda$12(function3, obj, obj2);
                }
            });
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModelStore$holdingForSend$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, Integer.TYPE, "plus", "plus(I)I", 0);
        }

        public final Integer invoke(int p0, int p1) {
            return Integer.valueOf(p0 + p1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdingForSend$lambda$10(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdingForSend$lambda$11(String str, Integer n) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.intValue() <= 1) {
            return null;
        }
        return Integer.valueOf(n.intValue() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer holdingForSend$lambda$12(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    public final String rememberPersistedId(String sessionId, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        $composer.startReplaceGroup(-985568913);
        ComposerKt.sourceInformation($composer, "C(rememberPersistedId)320@15884L77:ChatViewModelStore.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-985568913, $changed, -1, "com.openminis.app.ui.chat.ChatViewModelStore.rememberPersistedId (ChatViewModelStore.kt:318)");
        }
        int generation = aliasGeneration.getIntValue();
        $composer.startReplaceGroup(-50775417);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatViewModelStore.kt#9igjgp");
        boolean invalid$iv = (((($changed & 14) ^ 6) > 4 && $composer.changed(sessionId)) || ($changed & 6) == 4) | $composer.changed(generation);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = INSTANCE.resolveKey(sessionId);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        String str = (String) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    public static /* synthetic */ ViewModelStoreOwner ownerFor$default(ChatViewModelStore chatViewModelStore, String str, PoolKind poolKind, int i, Object obj) {
        if ((i & 2) != 0) {
            poolKind = PoolKind.NORMAL;
        }
        return chatViewModelStore.ownerFor(str, poolKind);
    }

    public final synchronized ViewModelStoreOwner ownerFor(String sessionId, PoolKind kind) {
        ViewModelStore store;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String key = resolveKey(sessionId);
        ViewModelStore existing = stores.remove(key);
        if (existing != null) {
            store = existing;
        } else {
            poolKinds.putIfAbsent(key, kind);
            Log.d(TAG, "allocate store for " + key + " kind=" + poolKinds.get(key) + " (total=" + (stores.size() + 1) + ", pool=" + (poolSize(poolKinds.get(key)) + 1) + ")");
            store = new ViewModelStore();
        }
        stores.put(key, store);
        PoolKind poolKind = poolKinds.get(key);
        if (poolKind == null) {
            poolKind = PoolKind.NORMAL;
        }
        trimToCapacity(poolKind);
        return new ViewModelStoreOwner(store) { // from class: com.openminis.app.ui.chat.ChatViewModelStore.ownerFor.1
            private final ViewModelStore viewModelStore;

            {
                this.viewModelStore = store;
            }

            public ViewModelStore getViewModelStore() {
                return this.viewModelStore;
            }
        };
    }

    public final ViewModelStoreOwner ownerFor(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return ownerFor$default(this, sessionId, null, 2, null);
    }

    private final int poolSize(PoolKind kind) {
        if (kind == null) {
            return 0;
        }
        Iterable iterableKeySet = stores.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$count$iv = iterableKeySet;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            String it = (String) element$iv;
            PoolKind poolKind = poolKinds.get(it);
            if (poolKind == null) {
                poolKind = PoolKind.NORMAL;
            }
            if ((poolKind == kind) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trimToCapacity(PoolKind kind) throws NoWhenBranchMatchedException {
        int cap;
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                cap = 8;
                break;
            case 2:
                cap = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Iterable iterableKeySet = stores.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$filter$iv = iterableKeySet;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                Object element$iv$iv = it.next();
                PoolKind poolKind = poolKinds.get((String) element$iv$iv);
                if (poolKind == null) {
                    poolKind = PoolKind.NORMAL;
                }
                if (poolKind == kind) {
                    destination$iv$iv.add(element$iv$iv);
                }
            } else {
                List inPool = (List) destination$iv$iv;
                if (inPool.size() <= cap) {
                    return;
                }
                Set<String> setBusyKeys = busyKeys();
                String it2 = activeSessionIdInternal;
                String it3 = it2 != null ? INSTANCE.resolveKey(it2) : null;
                String justInserted = (String) CollectionsKt.lastOrNull(inPool);
                List $this$filter$iv2 = inPool;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    String it4 = (String) element$iv$iv2;
                    if ((Intrinsics.areEqual(it4, it3) || Intrinsics.areEqual(it4, justInserted) || setBusyKeys.contains(it4)) ? false : true) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                List<String> evictable = (List) destination$iv$iv2;
                int overflow = inPool.size() - cap;
                for (String key : evictable) {
                    if (overflow > 0) {
                        dropStoreKeepingChildTag(key);
                        overflow--;
                        Log.d(TAG, "evict store for " + key + " kind=" + kind + " (lru, remaining=" + stores.size() + ", pool=" + poolSize(kind) + ")");
                    } else {
                        return;
                    }
                }
                return;
            }
        }
    }

    public final synchronized int handleMemoryPressure() {
        if (stores.isEmpty()) {
            return 0;
        }
        Set<String> setBusyKeys = busyKeys();
        String it = activeSessionIdInternal;
        String onScreen = it != null ? INSTANCE.resolveKey(it) : null;
        Iterable iterableKeySet = stores.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$filter$iv = iterableKeySet;
        Collection destination$iv$iv = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (Intrinsics.areEqual(it3, onScreen) || setBusyKeys.contains(it3)) {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<String> evictable = (List) destination$iv$iv;
        for (String key : evictable) {
            dropStoreKeepingChildTag(key);
        }
        if (!evictable.isEmpty()) {
            Log.d(TAG, "memory pressure: released " + evictable.size() + " store(s), remaining=" + stores.size() + " (kept onScreen=" + (onScreen != null) + " busy=" + setBusyKeys.size() + ")");
        }
        return evictable.size();
    }

    private final void dropStoreKeepingChildTag(String key) {
        ViewModelStore viewModelStoreRemove = stores.remove(key);
        if (viewModelStoreRemove != null) {
            viewModelStoreRemove.clear();
        }
        if (poolKinds.get(key) != PoolKind.CHILD) {
            poolKinds.remove(key);
        }
        forgetDraft(key);
    }

    public final synchronized void release(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        final String key = resolveKey(sessionId);
        CollectionsKt.removeAll(aliases.entrySet(), new Function1() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ChatViewModelStore.release$lambda$20(key, (Map.Entry) obj));
            }
        });
        MutableIntState mutableIntState = aliasGeneration;
        mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
        poolKinds.remove(key);
        forgetDraft(key);
        ViewModelStore it = stores.remove(key);
        if (it != null) {
            it.clear();
            Log.d(TAG, "release store for " + key + " (remaining=" + stores.size() + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean release$lambda$20(String $key, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getValue(), $key);
    }

    public final String getActiveSessionId() {
        String it = activeSessionIdInternal;
        if (it != null) {
            return INSTANCE.resolveKey(it);
        }
        return null;
    }

    public final synchronized void setActiveSession(String sessionId) {
        activeSessionIdInternal = sessionId;
    }

    public final synchronized void clearActiveSession(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        String current = activeSessionIdInternal;
        if (current == null) {
            return;
        }
        if (Intrinsics.areEqual(resolveKey(current), resolveKey(sessionId))) {
            activeSessionIdInternal = null;
        }
    }

    public final synchronized void rename(String fromSessionId, String toSessionId) {
        Intrinsics.checkNotNullParameter(fromSessionId, "fromSessionId");
        Intrinsics.checkNotNullParameter(toSessionId, "toSessionId");
        if (Intrinsics.areEqual(fromSessionId, toSessionId)) {
            return;
        }
        ViewModelStore store = stores.remove(fromSessionId);
        if (store != null) {
            stores.put(toSessionId, store);
        }
        PoolKind it = poolKinds.remove(fromSessionId);
        if (it != null) {
            poolKinds.put(toSessionId, it);
        }
        forgetDraft(fromSessionId);
        aliases.put(fromSessionId, toSessionId);
        MutableIntState mutableIntState = aliasGeneration;
        mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
        Log.d(TAG, "rename store " + fromSessionId + " -> " + toSessionId + " (alias kept)");
    }

    public final Function0<Long> getParkedDraftClock$app_githubDebug() {
        return parkedDraftClock;
    }

    public final void setParkedDraftClock$app_githubDebug(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        parkedDraftClock = function0;
    }

    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/ChatViewModelStore$ParkedDraft;", "", "draftId", "", "parkedAtMs", "", "<init>", "(Ljava/lang/String;J)V", "getDraftId", "()Ljava/lang/String;", "getParkedAtMs", "()J", "component1", "component2", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final /* data */ class ParkedDraft {
        private final String draftId;
        private final long parkedAtMs;

        public static /* synthetic */ ParkedDraft copy$default(ParkedDraft parkedDraft, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parkedDraft.draftId;
            }
            if ((i & 2) != 0) {
                j = parkedDraft.parkedAtMs;
            }
            return parkedDraft.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDraftId() {
            return this.draftId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getParkedAtMs() {
            return this.parkedAtMs;
        }

        public final ParkedDraft copy(String draftId, long parkedAtMs) {
            Intrinsics.checkNotNullParameter(draftId, "draftId");
            return new ParkedDraft(draftId, parkedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParkedDraft)) {
                return false;
            }
            ParkedDraft parkedDraft = (ParkedDraft) other;
            return Intrinsics.areEqual(this.draftId, parkedDraft.draftId) && this.parkedAtMs == parkedDraft.parkedAtMs;
        }

        public int hashCode() {
            return (this.draftId.hashCode() * 31) + Long.hashCode(this.parkedAtMs);
        }

        public String toString() {
            return "ParkedDraft(draftId=" + this.draftId + ", parkedAtMs=" + this.parkedAtMs + ")";
        }

        public ParkedDraft(String draftId, long parkedAtMs) {
            Intrinsics.checkNotNullParameter(draftId, "draftId");
            this.draftId = draftId;
            this.parkedAtMs = parkedAtMs;
        }

        public final String getDraftId() {
            return this.draftId;
        }

        public final long getParkedAtMs() {
            return this.parkedAtMs;
        }
    }

    private final String draftSlotKey(String groupId, String folderId) {
        return "grp=" + (groupId == null ? "" : groupId) + "|fld=" + (folderId != null ? folderId : "");
    }

    private final String draftSlotKey(String draftId) {
        return draftSlotKey(StringsKt.substringBefore$default(StringsKt.substringAfter(draftId, "__grp__", ""), "__fld__", (String) null, 2, (Object) null), StringsKt.substringBefore$default(StringsKt.substringAfter(draftId, "__fld__", ""), "__grp__", (String) null, 2, (Object) null));
    }

    public final boolean isUnsentDraft$app_githubDebug(boolean isDraft, String realSessionId, String text, boolean hasAttachments, boolean busy) {
        Intrinsics.checkNotNullParameter(realSessionId, "realSessionId");
        Intrinsics.checkNotNullParameter(text, "text");
        if (isDraft) {
            if (!(realSessionId.length() == 0) || busy) {
                return false;
            }
            return !StringsKt.isBlank(text) || hasAttachments;
        }
        return false;
    }

    public static /* synthetic */ String newChatDraftId$default(ChatViewModelStore chatViewModelStore, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return chatViewModelStore.newChatDraftId(str, str2);
    }

    public final synchronized String newChatDraftId(String groupId, String folderId) {
        String key = draftSlotKey(groupId, folderId);
        purgeExpiredDrafts(((Number) parkedDraftClock.invoke()).longValue());
        ParkedDraft parked = parkedDrafts.remove(key);
        if (parked != null && INSTANCE.isResumableDraft(parked.getDraftId())) {
            Log.d(TAG, "newChatDraftId: resuming parked draft " + parked.getDraftId() + " slot=" + key);
            return parked.getDraftId();
        }
        String id = "__new__" + UUID.randomUUID();
        if (groupId != null) {
            id = id + "__grp__" + groupId;
        }
        if (folderId != null) {
            id = id + "__fld__" + folderId;
        }
        newChatDraftIds.add(id);
        return id;
    }

    private final boolean isResumableDraft(String draftId) {
        ViewModelStore store;
        if (aliases.containsKey(draftId) || (store = stores.get(draftId)) == null) {
            return false;
        }
        ChatViewModel chatViewModelViewModelIn = viewModelIn(store);
        if (chatViewModelViewModelIn != null) {
            return chatViewModelViewModelIn.getHasUnsentDraft();
        }
        return true;
    }

    public final synchronized void parkDraftIfUnsent(String sessionId, boolean hasUnsentDraft) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (newChatDraftIds.contains(sessionId)) {
            long now = ((Number) parkedDraftClock.invoke()).longValue();
            purgeExpiredDrafts(now);
            String key = draftSlotKey(sessionId);
            boolean keep = hasUnsentDraft && stores.containsKey(sessionId) && !aliases.containsKey(sessionId);
            if (keep) {
                parkedDrafts.put(key, new ParkedDraft(sessionId, now));
                Log.d(TAG, "parkDraft " + sessionId + " slot=" + key + " keptFor=900s");
            } else {
                ParkedDraft parkedDraft = parkedDrafts.get(key);
                if (Intrinsics.areEqual(parkedDraft != null ? parkedDraft.getDraftId() : null, sessionId)) {
                    parkedDrafts.remove(key);
                }
            }
        }
    }

    public final synchronized void unparkDraft(final String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        purgeExpiredDrafts(((Number) parkedDraftClock.invoke()).longValue());
        CollectionsKt.removeAll(parkedDrafts.entrySet(), new Function1() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ChatViewModelStore.unparkDraft$lambda$26(sessionId, (Map.Entry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unparkDraft$lambda$26(String $sessionId, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((ParkedDraft) it.getValue()).getDraftId(), $sessionId);
    }

    private final void purgeExpiredDrafts(long now) {
        Map<String, ParkedDraft> map = parkedDrafts;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, ParkedDraft> entry : map.entrySet()) {
            if (now - entry.getValue().getParkedAtMs() > 900000) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap expired = result$iv;
        if (expired.isEmpty()) {
            return;
        }
        Iterable $this$forEach$iv = expired.keySet();
        for (Object element$iv : $this$forEach$iv) {
            parkedDrafts.remove((String) element$iv);
        }
        Set<String> setBusyKeys = busyKeys();
        String it = activeSessionIdInternal;
        String it2 = it != null ? INSTANCE.resolveKey(it) : null;
        for (ParkedDraft draft : expired.values()) {
            String id = draft.getDraftId();
            if (!Intrinsics.areEqual(id, it2) && !setBusyKeys.contains(id) && !aliases.containsKey(id)) {
                dropStoreKeepingChildTag(id);
            }
        }
        Log.d(TAG, "purgeExpiredDrafts: dropped " + expired.size() + " parked draft(s)");
    }

    private final void forgetDraft(final String draftId) {
        if (newChatDraftIds.remove(draftId)) {
            CollectionsKt.removeAll(parkedDrafts.entrySet(), new Function1() { // from class: com.openminis.app.ui.chat.ChatViewModelStore$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ChatViewModelStore.forgetDraft$lambda$30(draftId, (Map.Entry) obj));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forgetDraft$lambda$30(String $draftId, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((ParkedDraft) it.getValue()).getDraftId(), $draftId);
    }

    public final synchronized void clearParkedDraftsForTest$app_githubDebug() {
        parkedDrafts.clear();
        newChatDraftIds.clear();
    }

    /* JADX INFO: compiled from: ChatViewModelStore.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/ChatViewModelStore$PendingTransfer;", "", "inputText", "", "attachments", "", "Lcom/openminis/app/ui/chat/InputAttachment;", "targetId", "stashedAtMs", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V", "getInputText", "()Ljava/lang/String;", "getAttachments", "()Ljava/util/List;", "getTargetId", "getStashedAtMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class PendingTransfer {
        public static final int $stable = 8;
        private final List<InputAttachment> attachments;
        private final String inputText;
        private final long stashedAtMs;
        private final String targetId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingTransfer copy$default(PendingTransfer pendingTransfer, String str, List list, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingTransfer.inputText;
            }
            if ((i & 2) != 0) {
                list = pendingTransfer.attachments;
            }
            List list2 = list;
            if ((i & 4) != 0) {
                str2 = pendingTransfer.targetId;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                j = pendingTransfer.stashedAtMs;
            }
            return pendingTransfer.copy(str, list2, str3, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputText() {
            return this.inputText;
        }

        public final List<InputAttachment> component2() {
            return this.attachments;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTargetId() {
            return this.targetId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getStashedAtMs() {
            return this.stashedAtMs;
        }

        public final PendingTransfer copy(String inputText, List<InputAttachment> attachments, String targetId, long stashedAtMs) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(targetId, "targetId");
            return new PendingTransfer(inputText, attachments, targetId, stashedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingTransfer)) {
                return false;
            }
            PendingTransfer pendingTransfer = (PendingTransfer) other;
            return Intrinsics.areEqual(this.inputText, pendingTransfer.inputText) && Intrinsics.areEqual(this.attachments, pendingTransfer.attachments) && Intrinsics.areEqual(this.targetId, pendingTransfer.targetId) && this.stashedAtMs == pendingTransfer.stashedAtMs;
        }

        public int hashCode() {
            return (((((this.inputText.hashCode() * 31) + this.attachments.hashCode()) * 31) + this.targetId.hashCode()) * 31) + Long.hashCode(this.stashedAtMs);
        }

        public String toString() {
            return "PendingTransfer(inputText=" + this.inputText + ", attachments=" + this.attachments + ", targetId=" + this.targetId + ", stashedAtMs=" + this.stashedAtMs + ")";
        }

        public PendingTransfer(String inputText, List<InputAttachment> list, String targetId, long stashedAtMs) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            Intrinsics.checkNotNullParameter(list, "attachments");
            Intrinsics.checkNotNullParameter(targetId, "targetId");
            this.inputText = inputText;
            this.attachments = list;
            this.targetId = targetId;
            this.stashedAtMs = stashedAtMs;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PendingTransfer(String str, List list, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            long jCurrentTimeMillis;
            if ((i & 8) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            this(str, list, str2, jCurrentTimeMillis);
        }

        public final String getInputText() {
            return this.inputText;
        }

        public final List<InputAttachment> getAttachments() {
            return this.attachments;
        }

        public final String getTargetId() {
            return this.targetId;
        }

        public final long getStashedAtMs() {
            return this.stashedAtMs;
        }
    }

    public final void stashPendingTransfer(PendingTransfer transfer) {
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        pendingTransfer = transfer;
        Log.d(TAG, "stashPendingTransfer: target=" + transfer.getTargetId() + " text=" + transfer.getInputText().length() + "ch attachments=" + transfer.getAttachments().size());
    }

    public final PendingTransfer consumePendingTransfer(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        PendingTransfer t = pendingTransfer;
        if (t == null) {
            return null;
        }
        if (System.currentTimeMillis() - t.getStashedAtMs() > 300000) {
            pendingTransfer = null;
            Log.d(TAG, "consumePendingTransfer: dropping stale stash (target=" + t.getTargetId() + ")");
            return null;
        }
        if (!Intrinsics.areEqual(resolveKey(t.getTargetId()), resolveKey(sessionId))) {
            Log.d(TAG, "consumePendingTransfer: session=" + sessionId + " is not target=" + t.getTargetId() + ", leaving stash");
            return null;
        }
        pendingTransfer = null;
        Log.d(TAG, "consumePendingTransfer: target=" + t.getTargetId() + " text=" + t.getInputText().length() + "ch attachments=" + t.getAttachments().size());
        return t;
    }
}
