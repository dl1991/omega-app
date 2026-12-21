package com.openminis.app.ui.glass;

import android.content.Context;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.MinisApp;
import com.openminis.app.crash.CrashFrequencyDetector;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.navigation.ChatSplitScaffoldKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: GlassNavigation.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/glass/GlassChatTarget;", "", "<init>", "()V", "lastShown", "", "getLastShown", "()Ljava/lang/String;", "setLastShown", "(Ljava/lang/String;)V", "listIsHome", "", "getListIsHome", "()Z", "setListIsHome", "(Z)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope$app_githubDebug", "()Lkotlinx/coroutines/CoroutineScope;", "resolve", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassChatTarget {
    private static volatile String lastShown;
    private static volatile boolean listIsHome;
    public static final GlassChatTarget INSTANCE = new GlassChatTarget();
    private static final CoroutineScope scope = CoroutineScopeKt.MainScope();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.GlassChatTarget$resolve$1, reason: invalid class name */
    /* JADX INFO: compiled from: GlassNavigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.glass.GlassChatTarget", f = "GlassNavigation.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {67, 77}, m = "resolve", n = {"this", "context", KnowledgeIndex.APP, "chats", "id", KnowledgeIndex.APP, "forceFresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlassChatTarget.this.resolve(null, this);
        }
    }

    private GlassChatTarget() {
    }

    public final String getLastShown() {
        return lastShown;
    }

    public final void setLastShown(String str) {
        lastShown = str;
    }

    public final boolean getListIsHome() {
        return listIsHome;
    }

    public final void setListIsHome(boolean z) {
        listIsHome = z;
    }

    public final CoroutineScope getScope$app_githubDebug() {
        return scope;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x0172  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:0x018d  */
    /* JADX WARN: Code duplicated, block: B:93:0x018f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0198  */
    public final Object resolve(Context context, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM13175constructorimpl;
        GlassChatTarget glassChatTarget;
        Context context2;
        MinisApp app;
        ChatRepository chats;
        MinisApp app2;
        Object objM13175constructorimpl2;
        Boolean boolBoxBoolean;
        boolean forceFresh;
        boolean forceFresh2;
        Object objListSessions;
        boolean z;
        ChatSessionEntity row;
        Object objM13175constructorimpl3;
        List listEmptyList;
        List sessions;
        Iterator it;
        Object element$iv;
        ChatSessionEntity it2;
        boolean z2;
        String id;
        Object session;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    glassChatTarget = this;
                    context2 = context;
                    Context applicationContext = context2.getApplicationContext();
                    MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                    if (minisApp == null) {
                        return null;
                    }
                    app = minisApp;
                    if (!app.subsystemsReady()) {
                        return null;
                    }
                    chats = app.getChatRepository();
                    String raw = lastShown;
                    if (raw != null) {
                        id = ChatViewModelStore.INSTANCE.resolvePersistedId(raw);
                        if (ChatSplitScaffoldKt.isDraftSessionId(id)) {
                            return id;
                        }
                        Result.Companion companion = Result.INSTANCE;
                        anonymousClass2.L$0 = glassChatTarget;
                        anonymousClass2.L$1 = context2;
                        anonymousClass2.L$2 = app;
                        anonymousClass2.L$3 = chats;
                        anonymousClass2.L$4 = id;
                        anonymousClass2.label = 1;
                        session = chats.getSession(id, anonymousClass2);
                        if (session == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl((ChatSessionEntity) session);
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        row = (ChatSessionEntity) objM13175constructorimpl;
                        if (row != null && !row.isChild()) {
                            return id;
                        }
                    }
                    app2 = app;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        if (!HangDetector.INSTANCE.shouldForceHomeOnLaunch(context2) || CrashFrequencyDetector.shouldForceHomeOnLaunch(context2) || LaunchCycleBeacon.INSTANCE.shouldForceHomeOnLaunch()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxBoolean(z));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = boolBoxBoolean;
                    }
                    forceFresh = ((Boolean) objM13175constructorimpl2).booleanValue();
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        ChatDao dao = chats.getDao();
                        anonymousClass2.L$0 = app2;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.Z$0 = forceFresh;
                        anonymousClass2.label = 2;
                        objListSessions = dao.listSessions(anonymousClass2);
                        if (objListSessions == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        forceFresh2 = forceFresh;
                        objM13175constructorimpl3 = Result.m13175constructorimpl((List) objListSessions);
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                            objM13175constructorimpl3 = listEmptyList;
                        }
                        sessions = (List) objM13175constructorimpl3;
                        if (!sessions.isEmpty() && app2.getProviderRepository().getInstances().isEmpty()) {
                            return null;
                        }
                        if (!forceFresh2) {
                            List $this$firstOrNull$iv = sessions;
                            it = $this$firstOrNull$iv.iterator();
                            do {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    if (((ChatSessionEntity) element$iv).isChild()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                } else {
                                    element$iv = null;
                                }
                                it2 = (ChatSessionEntity) element$iv;
                                if (it2 != null) {
                                    return it2.getId();
                                }
                            } while (!z2);
                            it2 = (ChatSessionEntity) element$iv;
                            if (it2 != null) {
                                return it2.getId();
                            }
                        }
                        return ChatViewModelStore.newChatDraftId$default(ChatViewModelStore.INSTANCE, null, null, 3, null);
                    } catch (Throwable th2) {
                        th = th2;
                        forceFresh2 = forceFresh;
                        Result.Companion companion5 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    break;
                    break;
                case 1:
                    id = (String) anonymousClass2.L$4;
                    chats = (ChatRepository) anonymousClass2.L$3;
                    app = (MinisApp) anonymousClass2.L$2;
                    context2 = (Context) anonymousClass2.L$1;
                    glassChatTarget = (GlassChatTarget) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    session = $result;
                    objM13175constructorimpl = Result.m13175constructorimpl((ChatSessionEntity) session);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    row = (ChatSessionEntity) objM13175constructorimpl;
                    if (row != null) {
                        return id;
                    }
                    app2 = app;
                    Result.Companion companion6 = Result.INSTANCE;
                    if (HangDetector.INSTANCE.shouldForceHomeOnLaunch(context2)) {
                        z = true;
                    } else {
                        z = true;
                    }
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxBoolean(z));
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = boolBoxBoolean;
                    }
                    forceFresh = ((Boolean) objM13175constructorimpl2).booleanValue();
                    Result.Companion companion7 = Result.INSTANCE;
                    ChatDao dao2 = chats.getDao();
                    anonymousClass2.L$0 = app2;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.Z$0 = forceFresh;
                    anonymousClass2.label = 2;
                    objListSessions = dao2.listSessions(anonymousClass2);
                    if (objListSessions == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    forceFresh2 = forceFresh;
                    objM13175constructorimpl3 = Result.m13175constructorimpl((List) objListSessions);
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = listEmptyList;
                    }
                    sessions = (List) objM13175constructorimpl3;
                    if (!sessions.isEmpty()) {
                        break;
                    }
                    if (!forceFresh2) {
                        List $this$firstOrNull$iv2 = sessions;
                        it = $this$firstOrNull$iv2.iterator();
                        do {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                if (((ChatSessionEntity) element$iv).isChild()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                element$iv = null;
                            }
                            it2 = (ChatSessionEntity) element$iv;
                            if (it2 != null) {
                                return it2.getId();
                            }
                        } while (!z2);
                        it2 = (ChatSessionEntity) element$iv;
                        if (it2 != null) {
                            return it2.getId();
                        }
                    }
                    return ChatViewModelStore.newChatDraftId$default(ChatViewModelStore.INSTANCE, null, null, 3, null);
                case 2:
                    forceFresh2 = anonymousClass2.Z$0;
                    app2 = (MinisApp) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objListSessions = $result;
                        objM13175constructorimpl3 = Result.m13175constructorimpl((List) objListSessions);
                        break;
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion8 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = listEmptyList;
                    }
                    sessions = (List) objM13175constructorimpl3;
                    if (!sessions.isEmpty()) {
                        break;
                    }
                    if (!forceFresh2) {
                        List $this$firstOrNull$iv3 = sessions;
                        it = $this$firstOrNull$iv3.iterator();
                        do {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                if (((ChatSessionEntity) element$iv).isChild()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                element$iv = null;
                            }
                            it2 = (ChatSessionEntity) element$iv;
                            if (it2 != null) {
                                return it2.getId();
                            }
                        } while (!z2);
                        it2 = (ChatSessionEntity) element$iv;
                        if (it2 != null) {
                            return it2.getId();
                        }
                    }
                    return ChatViewModelStore.newChatDraftId$default(ChatViewModelStore.INSTANCE, null, null, 3, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            Result.Companion companion9 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
    }
}
