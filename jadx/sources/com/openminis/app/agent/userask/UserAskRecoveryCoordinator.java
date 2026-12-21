package com.openminis.app.agent.userask;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.adb.AdbPublicKey;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.settings.SubAgentsScreenKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001YB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f26\u0010 \u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00112\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00170\u0019JU\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u000f2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00170\u00112\u0006\u0010%\u001a\u00020\u00152\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00170\u0019H\u0000¢\u0006\u0002\b&J\u000e\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)J\u0015\u0010*\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0002\b+J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050-2\u0006\u0010\u0014\u001a\u00020\u0005J \u0010.\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u000200H\u0086@¢\u0006\u0002\u00101JL\u00102\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\r2\u0006\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010/\u001a\u0002002\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a07H\u0082@¢\u0006\u0002\u00108J\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>2\u0006\u0010\u0014\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010@J\u0016\u0010C\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010@J(\u0010D\u001a\u0004\u0018\u00010\u001a2\u0006\u0010#\u001a\u00020\r2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020FH\u0082@¢\u0006\u0002\u0010GJ\u000e\u0010H\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010IJ&\u0010J\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\r2\u0006\u00103\u001a\u00020\u000f2\u0006\u00105\u001a\u00020)H\u0082@¢\u0006\u0002\u0010KJ\u001e\u0010L\u001a\u00020)2\u0006\u00103\u001a\u00020\u000f2\u0006\u00105\u001a\u00020)H\u0082@¢\u0006\u0002\u0010MJ&\u0010N\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010QJ&\u0010R\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010QJ%\u0010S\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0005H\u0000¢\u0006\u0002\bVJ\r\u0010W\u001a\u00020\u0017H\u0000¢\u0006\u0002\bXR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R4\u00109\u001a&\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00050\u0005 ;*\u0012\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00050\u0005\u0018\u00010-0:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010<¨\u0006Z"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecoveryCoordinator;", "", "<init>", "()V", "TAG", "", "installed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/openminis/app/agent/userask/UserAskRecords;", "repo", "Lcom/openminis/app/agent/userask/UserAskTranscript;", "onDelivered", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "sessionId", "", "resume", "", "onDeferredDelivered", "Lkotlin/Function1;", "Lcom/openminis/app/agent/userask/UserAskDeferredDelivery;", "ensureInstalled", "context", "Landroid/content/Context;", "repository", "Lcom/openminis/app/data/repository/ChatRepository;", "delivered", "deferredDelivered", "install", "s", "transcript", "scanOthers", "install$app_githubDebug", "saveNew", "record", "Lcom/openminis/app/agent/userask/UserAskRecord;", "isDraftId", "isDraftId$app_githubDebug", "pendingToolCallIds", "", "restoreForSession", "nowMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreOne", "r", "rid", "rec", "deferredDone", "", "(Lcom/openminis/app/agent/userask/UserAskRecords;Lcom/openminis/app/agent/userask/UserAskTranscript;Ljava/lang/String;Lcom/openminis/app/agent/userask/UserAskRecord;Ljava/lang/String;JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "supersedingInline", "", "kotlin.jvm.PlatformType", "Ljava/util/Set;", "supersedeRecovered", "", "Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliverRecovered", "requestId", "deliverDeferred", "deliverDeferredLocked", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "(Lcom/openminis/app/agent/userask/UserAskRecords;Lcom/openminis/app/agent/userask/UserAskTranscript;Lcom/openminis/app/agent/userask/PendingAsk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverOthers", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliverLocked", "(Lcom/openminis/app/agent/userask/UserAskRecords;Lcom/openminis/app/agent/userask/UserAskTranscript;Lcom/openminis/app/agent/userask/UserAskRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureAssistantRow", "(Lcom/openminis/app/agent/userask/UserAskTranscript;Lcom/openminis/app/agent/userask/UserAskRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toolResultExists", "sid", "toolUseId", "(Lcom/openminis/app/agent/userask/UserAskTranscript;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toolUseExists", "partHasId", "partsJson", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "partHasId$app_githubDebug", "resetForTest", "resetForTest$app_githubDebug", "ChatRepositoryTranscript", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskRecoveryCoordinator {
    private static final String TAG = "UserAsk";
    private static volatile Function1<? super UserAskDeferredDelivery, Unit> onDeferredDelivered;
    private static volatile Function2<? super String, ? super Boolean, Unit> onDelivered;
    private static volatile UserAskTranscript repo;
    private static volatile UserAskRecords store;
    public static final UserAskRecoveryCoordinator INSTANCE = new UserAskRecoveryCoordinator();
    private static final AtomicBoolean installed = new AtomicBoolean(false);
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()).plus(new UserAskRecoveryCoordinator$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE)));
    private static final Set<String> supersedingInline = Collections.synchronizedSet(new HashSet());
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskRecoveryAction.values().length];
            try {
                iArr[UserAskRecoveryAction.ALREADY_DELIVERED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskRecoveryAction.AWAIT_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskRecoveryAction.TIME_OUT_THEN_DELIVER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskRecoveryAction.DELIVER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[UserAskRecoveryAction.DELIVER_DEFERRED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$deliverDeferred$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {558, 431}, m = "deliverDeferred", n = {"requestId", "s", "r", "done", "$this$withLock_u24default$iv", "requestId", "s", "done", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.deliverDeferred(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$deliverDeferredLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {453, 457, 460}, m = "deliverDeferredLocked", n = {"this", "s", "r", "ask", "json", "rec", "sid", "this", "s", "r", "ask", "json", "rec", "sid", "ask", "json", "sid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2"})
    static final class C13931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C13931(Continuation<? super C13931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.deliverDeferredLocked(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$deliverLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6}, l = {TarConstants.XSTAR_CTIME_OFFSET, UnixStat.DEFAULT_DIR_PERM, 499, 502, TarConstants.SPARSELEN_GNU_SPARSE, 505, TarConstants.XSTAR_MAGIC_OFFSET}, m = "deliverLocked", n = {"this", "s", "r", "rec", "ask", "json", "sid", "this", "s", "r", "rec", "ask", "json", "sid", "this", "s", "r", "rec", "ask", "json", "sid", "snapshot", "s", "ask", "s", "r", "ask", "json", "sid", "snapshot", "s", "r", "ask", "json", "sid", "snapshot", "s", "ask"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1"})
    static final class C13941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C13941(Continuation<? super C13941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.deliverLocked(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$deliverRecovered$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {558, 404}, m = "deliverRecovered", n = {"requestId", "s", "r", "sid", "resume", "$this$withLock_u24default$iv", "requestId", "s", "sid", "resume", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C13951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C13951(Continuation<? super C13951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.deliverRecovered(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$ensureAssistantRow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 1}, l = {AdbPublicKey.SIZE, AdbPublicKey.SIZE}, m = "ensureAssistantRow", n = {"r", "rec", "snapshot", "rec"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C13961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13961(Continuation<? super C13961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.ensureAssistantRow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$recoverOthers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0}, l = {TarConstants.XSTAR_ATIME_OFFSET}, m = "recoverOthers", n = {"this", "sid"}, s = {"L$0", "L$2"})
    static final class C13971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13971(Continuation<? super C13971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.recoverOthers(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$restoreForSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {558, 276, 281}, m = "restoreForSession", n = {"sessionId", "s", "r", "resume", "deferredDone", "$this$withLock_u24default$iv", "nowMs", "sessionId", "s", "r", "resume", "deferredDone", "$this$withLock_u24default$iv", "rid", "rec", "nowMs", "sessionId", "s", "r", "resume", "deferredDone", "$this$withLock_u24default$iv", "rid", "nowMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "J$0"})
    static final class C13981 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C13981(Continuation<? super C13981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.restoreForSession(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$restoreOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 5}, l = {303, 317, 326, 328, 330, 332}, m = "restoreOne", n = {"this", "s", "r", "rid", "rec", "deferredDone", "nowMs", "s", "rid", "deferredDone", "deferredDone"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$0", "L$0"})
    static final class C13991 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13991(Continuation<? super C13991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.restoreOne(null, null, null, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$supersedeRecovered$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {561, 366, 366, 370}, m = "supersedeRecovered", n = {"this", "s", "r", "parts", "a", "$this$withLock_u24default$iv", "this", "s", "r", "parts", "a", "$this$withLock_u24default$iv", "live", "rec", "json", "this", "s", "r", "parts", "a", "$this$withLock_u24default$iv", "live", "rec", "json", "this", "s", "r", "parts", "a", "$this$withLock_u24default$iv", "live", "rec", "json"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class C14001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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

        C14001(Continuation<? super C14001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.supersedeRecovered(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$toolResultExists$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0}, l = {529}, m = "toolResultExists", n = {"toolUseId"}, s = {"L$0"})
    static final class C14011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14011(Continuation<? super C14011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.toolResultExists(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$toolUseExists$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator", f = "UserAskRecoveryCoordinator.kt", i = {0}, l = {532}, m = "toolUseExists", n = {"toolUseId"}, s = {"L$0"})
    static final class C14021 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14021(Continuation<? super C14021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskRecoveryCoordinator.this.toolUseExists(null, null, null, this);
        }
    }

    private UserAskRecoveryCoordinator() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ensureInstalled$default(UserAskRecoveryCoordinator userAskRecoveryCoordinator, Context context, ChatRepository chatRepository, Function2 function2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UserAskRecoveryCoordinator.ensureInstalled$lambda$1((UserAskDeferredDelivery) obj2);
                }
            };
        }
        userAskRecoveryCoordinator.ensureInstalled(context, chatRepository, function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureInstalled$lambda$1(UserAskDeferredDelivery it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void ensureInstalled(Context context, ChatRepository repository, Function2<? super String, ? super Boolean, Unit> delivered, Function1<? super UserAskDeferredDelivery, Unit> deferredDelivered) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(delivered, "delivered");
        Intrinsics.checkNotNullParameter(deferredDelivered, "deferredDelivered");
        if (installed.compareAndSet(false, true)) {
            install$app_githubDebug(new UserAskRecordStore(context), new ChatRepositoryTranscript(repository), delivered, true, deferredDelivered);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void install$app_githubDebug$default(UserAskRecoveryCoordinator userAskRecoveryCoordinator, UserAskRecords userAskRecords, UserAskTranscript userAskTranscript, Function2 function2, boolean z, Function1 function1, int i, Object obj) {
        Function1 function3;
        if ((i & 16) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UserAskRecoveryCoordinator.install$lambda$2((UserAskDeferredDelivery) obj2);
                }
            };
        }
        userAskRecoveryCoordinator.install$app_githubDebug(userAskRecords, userAskTranscript, function2, z, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$2(UserAskDeferredDelivery it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void install$app_githubDebug(final UserAskRecords s, UserAskTranscript transcript, Function2<? super String, ? super Boolean, Unit> delivered, boolean scanOthers, Function1<? super UserAskDeferredDelivery, Unit> deferredDelivered) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(delivered, "delivered");
        Intrinsics.checkNotNullParameter(deferredDelivered, "deferredDelivered");
        installed.set(true);
        store = s;
        repo = transcript;
        onDelivered = delivered;
        onDeferredDelivered = deferredDelivered;
        UserAskCenter.INSTANCE.setOnChanged(new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskRecoveryCoordinator.install$lambda$4(s, (PendingAsk) obj);
            }
        });
        UserAskCenter.INSTANCE.setOnResolvedWithoutWaiter(new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskRecoveryCoordinator.install$lambda$5((PendingAsk) obj);
            }
        });
        UserAskCenter.INSTANCE.setOnDeferredResolved(new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecoveryCoordinator$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskRecoveryCoordinator.install$lambda$6((PendingAsk) obj);
            }
        });
        if (scanOthers) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new UserAskRecoveryCoordinator$install$5(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$4(UserAskRecords $s, PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        UserAskRecoveryCoordinator userAskRecoveryCoordinator = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            $s.onAskChanged(ask);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$5(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new UserAskRecoveryCoordinator$install$3$1(ask, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$6(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new UserAskRecoveryCoordinator$install$4$1(ask, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\nJ&\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecoveryCoordinator$ChatRepositoryTranscript;", "Lcom/openminis/app/agent/userask/UserAskTranscript;", "r", "Lcom/openminis/app/data/repository/ChatRepository;", "<init>", "(Lcom/openminis/app/data/repository/ChatRepository;)V", "partsJsonRows", "", "", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "append", "", InterfacesKt.DESCRIBED_ROLE, "partsJson", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionExists", "", "replaceToolResult", "toolUseId", "output", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class ChatRepositoryTranscript implements UserAskTranscript {
        private final ChatRepository r;

        public ChatRepositoryTranscript(ChatRepository r) {
            Intrinsics.checkNotNullParameter(r, "r");
            this.r = r;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.openminis.app.agent.userask.UserAskTranscript
        public Object partsJsonRows(String sessionId, Continuation<? super List<String>> continuation) {
            UserAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1 userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1;
            Object objLoadMessages;
            if (continuation instanceof UserAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1) {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1 = (UserAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1) continuation;
                if ((userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1.label & Integer.MIN_VALUE) != 0) {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1.label -= Integer.MIN_VALUE;
                } else {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1(this, continuation);
                }
            } else {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1(this, continuation);
            }
            Object $result = userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ChatRepository chatRepository = this.r;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1.label = 1;
                    objLoadMessages = chatRepository.loadMessages(sessionId, userAskRecoveryCoordinator$ChatRepositoryTranscript$partsJsonRows$1);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objLoadMessages = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$map$iv = (Iterable) objLoadMessages;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MessageEntity it = (MessageEntity) item$iv$iv;
                destination$iv$iv.add(it.getPartsJson());
            }
            return (List) destination$iv$iv;
        }

        @Override // com.openminis.app.agent.userask.UserAskTranscript
        public Object append(String sessionId, String role, String partsJson, Continuation<? super Unit> continuation) throws JSONException {
            Object objAppendMessage = this.r.appendMessage(sessionId, role, partsJson, (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? null : null, continuation);
            return objAppendMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAppendMessage : Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.openminis.app.agent.userask.UserAskTranscript
        public Object sessionExists(String sessionId, Continuation<? super Boolean> continuation) {
            UserAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1 userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1;
            Object session;
            if (continuation instanceof UserAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1) {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1 = (UserAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1) continuation;
                if ((userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1.label & Integer.MIN_VALUE) != 0) {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1.label -= Integer.MIN_VALUE;
                } else {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1(this, continuation);
                }
            } else {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1(this, continuation);
            }
            Object $result = userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ChatRepository chatRepository = this.r;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1.label = 1;
                    session = chatRepository.getSession(sessionId, userAskRecoveryCoordinator$ChatRepositoryTranscript$sessionExists$1);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    session = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Boxing.boxBoolean(session != null);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0065  */
        /* JADX WARN: Code duplicated, block: B:25:0x008f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0078 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:18:0x005f->B:32:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.openminis.app.agent.userask.UserAskTranscript
        public Object replaceToolResult(String sessionId, String toolUseId, String output, Continuation<? super Boolean> continuation) throws JSONException {
            UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1 userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1;
            ChatRepositoryTranscript chatRepositoryTranscript;
            Object objLoadMessages;
            String patched;
            ChatRepository chatRepository;
            String id;
            if (continuation instanceof UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1) {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1 = (UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1) continuation;
                if ((userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label & Integer.MIN_VALUE) != 0) {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label -= Integer.MIN_VALUE;
                } else {
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1(this, continuation);
                }
            } else {
                userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1 = new UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1(this, continuation);
            }
            Object $result = userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    chatRepositoryTranscript = this;
                    ChatRepository chatRepository2 = chatRepositoryTranscript.r;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$0 = chatRepositoryTranscript;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$1 = toolUseId;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$2 = output;
                    userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label = 1;
                    objLoadMessages = chatRepository2.loadMessages(sessionId, userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    for (MessageEntity m : (List) objLoadMessages) {
                        patched = UserAskRecoveryKt.replaceToolResultOutput(UserAskRecovery.INSTANCE, m.getPartsJson(), toolUseId, output);
                        if (patched == null) {
                            chatRepository = chatRepositoryTranscript.r;
                            id = m.getId();
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$0 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$1 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$2 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label = 2;
                            if (chatRepository.updateMessageParts(id, patched, userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Boxing.boxBoolean(true);
                        }
                    }
                    return Boxing.boxBoolean(false);
                case 1:
                    String output2 = (String) userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$2;
                    toolUseId = (String) userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$1;
                    ChatRepositoryTranscript chatRepositoryTranscript2 = (ChatRepositoryTranscript) userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$0;
                    ResultKt.throwOnFailure($result);
                    chatRepositoryTranscript = chatRepositoryTranscript2;
                    output = output2;
                    objLoadMessages = $result;
                    while (r9.hasNext()) {
                        patched = UserAskRecoveryKt.replaceToolResultOutput(UserAskRecovery.INSTANCE, m.getPartsJson(), toolUseId, output);
                        if (patched == null) {
                            chatRepository = chatRepositoryTranscript.r;
                            id = m.getId();
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$0 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$1 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.L$2 = null;
                            userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1.label = 2;
                            if (chatRepository.updateMessageParts(id, patched, userAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Boxing.boxBoolean(true);
                        }
                    }
                    return Boxing.boxBoolean(false);
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean(true);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void saveNew(UserAskRecord record) {
        Unit unit;
        Intrinsics.checkNotNullParameter(record, "record");
        if (isDraftId$app_githubDebug(record.getAsk().getSessionId())) {
            AppLogger.INSTANCE.info(TAG, "[UserAsk] not persisting req=" + StringsKt.take(record.getAsk().getRequestId(), 8) + ": draft session");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskRecoveryCoordinator userAskRecoveryCoordinator = this;
            UserAskRecords userAskRecords = store;
            if (userAskRecords != null) {
                userAskRecords.save(record);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean isDraftId$app_githubDebug(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return StringsKt.startsWith$default(sessionId, SubAgentsScreenKt.DRAFT_AGENT_ID, false, 2, (Object) null);
    }

    public final Set<String> pendingToolCallIds(String sessionId) {
        Collection destination$iv$iv;
        Map<String, UserAskRecord> mapAll;
        Iterable iterableValues;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$map$iv = UserAskCenter.INSTANCE.pendingAsks(sessionId);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((PendingAsk) item$iv$iv).getToolCallId());
        }
        List live = (List) destination$iv$iv2;
        UserAskRecords userAskRecords = store;
        if (userAskRecords == null || (mapAll = userAskRecords.all()) == null || (iterableValues = mapAll.values()) == null) {
            destination$iv$iv = CollectionsKt.emptyList();
        } else {
            Iterable $this$filter$iv = iterableValues;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UserAskRecord it = (UserAskRecord) element$iv$iv;
                if (Intrinsics.areEqual(it.getAsk().getSessionId(), sessionId) && it.getAsk().getState() == UserAskState.PENDING && !it.getAsk().getConsumed()) {
                    destination$iv$iv3.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv4.add(((UserAskRecord) item$iv$iv2).getAsk().getToolCallId());
            }
            destination$iv$iv = (List) destination$iv$iv4;
        }
        Collection stored = destination$iv$iv;
        return CollectionsKt.toSet(CollectionsKt.plus((Collection) live, (Iterable) stored));
    }

    public static /* synthetic */ Object restoreForSession$default(UserAskRecoveryCoordinator userAskRecoveryCoordinator, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return userAskRecoveryCoordinator.restoreForSession(str, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x01c6 A[Catch: all -> 0x048f, TRY_LEAVE, TryCatch #18 {all -> 0x048f, blocks: (B:46:0x01a2, B:48:0x01c6), top: B:175:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01df A[Catch: Exception -> 0x03b9, CancellationException -> 0x0466, all -> 0x0476, TRY_LEAVE, TryCatch #7 {all -> 0x0476, blocks: (B:50:0x01cc, B:54:0x01d7, B:56:0x01df), top: B:169:0x01cc }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:62:0x0218  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12781. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:79)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00e6: MOVE (r13 I:??[OBJECT, ARRAY] A[D('nowMs' long)]) = (r10 I:??[OBJECT, ARRAY] A[D('deferredDone' java.util.List)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00d9: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('resume' kotlin.jvm.internal.Ref$BooleanRef)]) = 
      (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$a$-withLock$default-UserAskRecoveryCoordinator$restoreForSession$2' int)])
    , block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e2: MOVE (r19 I:??[long, double] A[D('r' com.openminis.app.agent.userask.UserAskTranscript)]) = (r13 I:??[long, double] A[D('nowMs' long)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00d2: MOVE (r10 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:19:0x00d2 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00d7: MOVE (r2 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('resume' kotlin.jvm.internal.Ref$BooleanRef)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x00e0: MOVE (r5 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('r' com.openminis.app.agent.userask.UserAskTranscript)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00db: MOVE (r12 I:??[OBJECT, ARRAY] A[D('$i$a$-withLock$default-UserAskRecoveryCoordinator$restoreForSession$2' int)]) = (r20 I:??[OBJECT, ARRAY] A[D('s' com.openminis.app.agent.userask.UserAskRecords)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x00e4: MOVE (r14 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('sessionId' java.lang.String)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00dd: MOVE (r28 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:21:0x00d7 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00e7: MOVE (r10 I:??[OBJECT, ARRAY] A[D('deferredDone' java.util.List)]) = (r9 I:??[OBJECT, ARRAY]), block:B:21:0x00d7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x042b -> B:183:0x019c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x025c -> B:191:0x026e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x031f -> B:183:0x019c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object restoreForSession(java.lang.String r31, long r32, kotlin.coroutines.Continuation<? super java.lang.Boolean> r34) {
        /*
            Method dump skipped, instruction units count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.agent.userask.UserAskRecoveryCoordinator.restoreForSession(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:37:0x0101  */
    /* JADX WARN: Code duplicated, block: B:40:0x011a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:48:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151  */
    /* JADX WARN: Code duplicated, block: B:56:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0167  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01be  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0214 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0215  */
    /* JADX WARN: Code duplicated, block: B:83:0x024c  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final Object restoreOne(UserAskRecords s, UserAskTranscript userAskTranscript, String rid, UserAskRecord userAskRecord, String sessionId, long j, List<UserAskDeferredDelivery> list, Continuation<? super Boolean> continuation) throws JSONException {
        C13991 c13991;
        UserAskRecoveryCoordinator userAskRecoveryCoordinator;
        UserAskTranscript r;
        long nowMs;
        UserAskRecord rec;
        List<UserAskDeferredDelivery> list2;
        Object obj;
        UserAskRecords s2;
        String rid2;
        boolean inStore;
        boolean deferredInStore;
        UserAskRecovery userAskRecovery;
        boolean inStore2;
        PendingAsk pendingAsk;
        UserAskState state;
        Object objEnsureAssistantRow;
        String rid3;
        UserAskRecords s3;
        PendingAsk timed;
        Object objDeliverLocked;
        Object objDeliverDeferredLocked;
        List<UserAskDeferredDelivery> list3;
        Object objDeliverLocked2;
        PendingAsk ask;
        Object objDeliverDeferredLocked2;
        List<UserAskDeferredDelivery> list4;
        UserAskDeferredDelivery it;
        UserAskDeferredDelivery it2;
        if (continuation instanceof C13991) {
            c13991 = (C13991) continuation;
            if ((c13991.label & Integer.MIN_VALUE) != 0) {
                c13991.label -= Integer.MIN_VALUE;
            } else {
                c13991 = new C13991(continuation);
            }
        } else {
            c13991 = new C13991(continuation);
        }
        Object $result = c13991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userAskRecoveryCoordinator = this;
                r = userAskTranscript;
                nowMs = j;
                rec = userAskRecord;
                list2 = list;
                String toolCallId = rec.getAsk().getToolCallId();
                c13991.L$0 = userAskRecoveryCoordinator;
                c13991.L$1 = s;
                c13991.L$2 = r;
                c13991.L$3 = rid;
                c13991.L$4 = rec;
                c13991.L$5 = list2;
                c13991.J$0 = nowMs;
                c13991.label = 1;
                obj = userAskRecoveryCoordinator.toolResultExists(r, sessionId, toolCallId, c13991);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                s2 = s;
                rid2 = rid;
                inStore = ((Boolean) obj).booleanValue();
                if (rec.getAsk().getDeferred() || !inStore) {
                    deferredInStore = false;
                } else {
                    deferredInStore = true;
                }
                userAskRecovery = UserAskRecovery.INSTANCE;
                if (inStore) {
                    inStore2 = true;
                } else {
                    inStore2 = false;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[userAskRecovery.action(rec, nowMs, inStore2).ordinal()]) {
                    case 1:
                        s2.remove(rid2);
                        return Boxing.boxBoolean(false);
                    case 2:
                        pendingAsk = UserAskCenter.INSTANCE.getAsks().getValue().get(rid2);
                        if (pendingAsk != null) {
                            state = pendingAsk.getState();
                        } else {
                            state = null;
                        }
                        if (state == UserAskState.PENDING) {
                            return Boxing.boxBoolean(false);
                        }
                        if (deferredInStore) {
                            UserAskCenter.INSTANCE.begin(rec.getAsk(), false);
                            AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER awaiting deferred req=" + StringsKt.take(rid2, 8) + " - card restored");
                            return Boxing.boxBoolean(false);
                        }
                        c13991.L$0 = s2;
                        c13991.L$1 = rid2;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 2;
                        objEnsureAssistantRow = userAskRecoveryCoordinator.ensureAssistantRow(r, rec, c13991);
                        if (objEnsureAssistantRow == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        rid3 = rid2;
                        s3 = s2;
                        UserAskRecord persisted = (UserAskRecord) objEnsureAssistantRow;
                        s3.save(persisted);
                        UserAskCenter.INSTANCE.begin(persisted.getAsk(), false);
                        AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER awaiting req=" + StringsKt.take(rid3, 8) + " - card restored, run continues on answer");
                        return Boxing.boxBoolean(false);
                    case 3:
                        timed = rec.getAsk().resolveTimedOut();
                        if (timed == null) {
                            timed = rec.getAsk();
                        }
                        if (deferredInStore) {
                            UserAskRecord userAskRecordCopy$default = UserAskRecord.copy$default(rec, timed, null, null, false, 14, null);
                            c13991.L$0 = null;
                            c13991.L$1 = null;
                            c13991.L$2 = null;
                            c13991.L$3 = null;
                            c13991.L$4 = null;
                            c13991.L$5 = null;
                            c13991.label = 4;
                            objDeliverLocked = userAskRecoveryCoordinator.deliverLocked(s2, r, userAskRecordCopy$default, c13991);
                            if (objDeliverLocked == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objDeliverLocked;
                        }
                        c13991.L$0 = list2;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 3;
                        objDeliverDeferredLocked = userAskRecoveryCoordinator.deliverDeferredLocked(s2, r, timed, c13991);
                        if (objDeliverDeferredLocked == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list3 = list2;
                        it = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                        if (it != null) {
                            list3.add(it);
                        }
                        return Boxing.boxBoolean(false);
                    case 4:
                        c13991.L$0 = null;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 5;
                        objDeliverLocked2 = userAskRecoveryCoordinator.deliverLocked(s2, r, rec, c13991);
                        if (objDeliverLocked2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objDeliverLocked2;
                    case 5:
                        ask = UserAskCenter.INSTANCE.getAsks().getValue().get(rid2);
                        if (ask == null) {
                            ask = rec.getAsk();
                        }
                        c13991.L$0 = list2;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 6;
                        objDeliverDeferredLocked2 = userAskRecoveryCoordinator.deliverDeferredLocked(s2, r, ask, c13991);
                        if (objDeliverDeferredLocked2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list4 = list2;
                        it2 = (UserAskDeferredDelivery) objDeliverDeferredLocked2;
                        if (it2 != null) {
                            list4.add(it2);
                        }
                        return Boxing.boxBoolean(false);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                nowMs = c13991.J$0;
                list2 = (List) c13991.L$5;
                rec = (UserAskRecord) c13991.L$4;
                rid2 = (String) c13991.L$3;
                r = (UserAskTranscript) c13991.L$2;
                s2 = (UserAskRecords) c13991.L$1;
                userAskRecoveryCoordinator = (UserAskRecoveryCoordinator) c13991.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                inStore = ((Boolean) obj).booleanValue();
                if (rec.getAsk().getDeferred()) {
                    deferredInStore = false;
                } else {
                    deferredInStore = false;
                }
                userAskRecovery = UserAskRecovery.INSTANCE;
                if (inStore) {
                    inStore2 = true;
                } else {
                    inStore2 = false;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[userAskRecovery.action(rec, nowMs, inStore2).ordinal()]) {
                    case 1:
                        s2.remove(rid2);
                        return Boxing.boxBoolean(false);
                    case 2:
                        pendingAsk = UserAskCenter.INSTANCE.getAsks().getValue().get(rid2);
                        if (pendingAsk != null) {
                            state = pendingAsk.getState();
                        } else {
                            state = null;
                        }
                        if (state == UserAskState.PENDING) {
                            return Boxing.boxBoolean(false);
                        }
                        if (deferredInStore) {
                            UserAskCenter.INSTANCE.begin(rec.getAsk(), false);
                            AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER awaiting deferred req=" + StringsKt.take(rid2, 8) + " - card restored");
                            return Boxing.boxBoolean(false);
                        }
                        c13991.L$0 = s2;
                        c13991.L$1 = rid2;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 2;
                        objEnsureAssistantRow = userAskRecoveryCoordinator.ensureAssistantRow(r, rec, c13991);
                        if (objEnsureAssistantRow == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        rid3 = rid2;
                        s3 = s2;
                        UserAskRecord persisted2 = (UserAskRecord) objEnsureAssistantRow;
                        s3.save(persisted2);
                        UserAskCenter.INSTANCE.begin(persisted2.getAsk(), false);
                        AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER awaiting req=" + StringsKt.take(rid3, 8) + " - card restored, run continues on answer");
                        return Boxing.boxBoolean(false);
                    case 3:
                        timed = rec.getAsk().resolveTimedOut();
                        if (timed == null) {
                            timed = rec.getAsk();
                        }
                        if (deferredInStore) {
                            UserAskRecord userAskRecordCopy$default2 = UserAskRecord.copy$default(rec, timed, null, null, false, 14, null);
                            c13991.L$0 = null;
                            c13991.L$1 = null;
                            c13991.L$2 = null;
                            c13991.L$3 = null;
                            c13991.L$4 = null;
                            c13991.L$5 = null;
                            c13991.label = 4;
                            objDeliverLocked = userAskRecoveryCoordinator.deliverLocked(s2, r, userAskRecordCopy$default2, c13991);
                            if (objDeliverLocked == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objDeliverLocked;
                        }
                        c13991.L$0 = list2;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 3;
                        objDeliverDeferredLocked = userAskRecoveryCoordinator.deliverDeferredLocked(s2, r, timed, c13991);
                        if (objDeliverDeferredLocked == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list3 = list2;
                        it = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                        if (it != null) {
                            list3.add(it);
                        }
                        return Boxing.boxBoolean(false);
                    case 4:
                        c13991.L$0 = null;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 5;
                        objDeliverLocked2 = userAskRecoveryCoordinator.deliverLocked(s2, r, rec, c13991);
                        if (objDeliverLocked2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objDeliverLocked2;
                    case 5:
                        ask = UserAskCenter.INSTANCE.getAsks().getValue().get(rid2);
                        if (ask == null) {
                            ask = rec.getAsk();
                        }
                        c13991.L$0 = list2;
                        c13991.L$1 = null;
                        c13991.L$2 = null;
                        c13991.L$3 = null;
                        c13991.L$4 = null;
                        c13991.L$5 = null;
                        c13991.label = 6;
                        objDeliverDeferredLocked2 = userAskRecoveryCoordinator.deliverDeferredLocked(s2, r, ask, c13991);
                        if (objDeliverDeferredLocked2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list4 = list2;
                        it2 = (UserAskDeferredDelivery) objDeliverDeferredLocked2;
                        if (it2 != null) {
                            list4.add(it2);
                        }
                        return Boxing.boxBoolean(false);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 2:
                rid3 = (String) c13991.L$1;
                s3 = (UserAskRecords) c13991.L$0;
                ResultKt.throwOnFailure($result);
                objEnsureAssistantRow = $result;
                UserAskRecord persisted3 = (UserAskRecord) objEnsureAssistantRow;
                s3.save(persisted3);
                UserAskCenter.INSTANCE.begin(persisted3.getAsk(), false);
                AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER awaiting req=" + StringsKt.take(rid3, 8) + " - card restored, run continues on answer");
                return Boxing.boxBoolean(false);
            case 3:
                list3 = (List) c13991.L$0;
                ResultKt.throwOnFailure($result);
                objDeliverDeferredLocked = $result;
                it = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                if (it != null) {
                    list3.add(it);
                }
                return Boxing.boxBoolean(false);
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            case 5:
                ResultKt.throwOnFailure($result);
                return $result;
            case 6:
                list4 = (List) c13991.L$0;
                ResultKt.throwOnFailure($result);
                objDeliverDeferredLocked2 = $result;
                it2 = (UserAskDeferredDelivery) objDeliverDeferredLocked2;
                if (it2 != null) {
                    list4.add(it2);
                }
                return Boxing.boxBoolean(false);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0210 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0211  */
    /* JADX WARN: Code duplicated, block: B:69:0x022c  */
    /* JADX WARN: Code duplicated, block: B:70:0x022f A[Catch: all -> 0x0477, TRY_LEAVE, TryCatch #10 {all -> 0x0477, blocks: (B:67:0x0222, B:70:0x022f), top: B:204:0x0222 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x024c A[Catch: all -> 0x046b, TRY_LEAVE, TryCatch #3 {all -> 0x046b, blocks: (B:72:0x023b, B:75:0x024c), top: B:195:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0281 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0282  */
    /* JADX WARN: Code duplicated, block: B:85:0x029d A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #20 {all -> 0x044a, blocks: (B:83:0x0295, B:85:0x029d), top: B:216:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0110: MOVE (r6 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY] A[D('a' com.openminis.app.agent.userask.PendingAsk)]), block:B:24:0x0110 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0111: MOVE (r7 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:24:0x0110 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0112: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('parts' java.util.List)]), block:B:24:0x0110 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0327 -> B:208:0x0337). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x03c4 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x03d5 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x03e6 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x03fa -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x0430 -> B:171:0x0508). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x0443 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x044b -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x0460 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x046c -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0478 -> B:151:0x0482). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0430 -> B:155:0x048a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object supersedeRecovered(java.lang.String r34, kotlin.coroutines.Continuation<? super java.util.List<com.openminis.app.data.model.AgentContentPart.ToolResult>> r35) {
        /*
            Method dump skipped, instruction units count: 1372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.agent.userask.UserAskRecoveryCoordinator.supersedeRecovered(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[Catch: all -> 0x01f7, TRY_LEAVE, TryCatch #5 {all -> 0x01f7, blocks: (B:39:0x00d6, B:41:0x00dc, B:45:0x00e3, B:47:0x00f9, B:48:0x00fd, B:50:0x0109, B:100:0x01f1), top: B:113:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[Catch: all -> 0x01f7, TRY_ENTER, TryCatch #5 {all -> 0x01f7, blocks: (B:39:0x00d6, B:41:0x00dc, B:45:0x00e3, B:47:0x00f9, B:48:0x00fd, B:50:0x0109, B:100:0x01f1), top: B:113:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9 A[Catch: all -> 0x01f7, TryCatch #5 {all -> 0x01f7, blocks: (B:39:0x00d6, B:41:0x00dc, B:45:0x00e3, B:47:0x00f9, B:48:0x00fd, B:50:0x0109, B:100:0x01f1), top: B:113:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0151  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, java.lang.String] */
    public final Object deliverRecovered(String requestId, Continuation<? super Unit> continuation) {
        C13951 c13951;
        Mutex $this$withLock_u24default$iv;
        Ref.BooleanRef resume;
        UserAskTranscript userAskTranscript;
        UserAskTranscript r;
        String requestId2;
        String requestId3;
        UserAskRecords s;
        Mutex mutex2;
        Ref.ObjectRef sid;
        Ref.BooleanRef resume2;
        Ref.BooleanRef resume3;
        UserAskRecord rec;
        PendingAsk ask;
        PendingAsk live;
        Object objDeliverLocked;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef resume4;
        boolean z;
        String it;
        Function2<? super String, ? super Boolean, Unit> function2;
        if (continuation instanceof C13951) {
            c13951 = (C13951) continuation;
            if ((c13951.label & Integer.MIN_VALUE) != 0) {
                c13951.label -= Integer.MIN_VALUE;
            } else {
                c13951 = new C13951(continuation);
            }
        } else {
            c13951 = new C13951(continuation);
        }
        C13951 c13952 = c13951;
        Object $result = c13952.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c13952.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UserAskRecords s2 = store;
                    if (s2 != null && (userAskTranscript = repo) != null) {
                        r = userAskTranscript;
                        if (supersedingInline.contains(requestId)) {
                            return Unit.INSTANCE;
                        }
                        Ref.ObjectRef sid2 = new Ref.ObjectRef();
                        Ref.BooleanRef resume5 = new Ref.BooleanRef();
                        Mutex $this$withLock_u24default$iv2 = mutex;
                        c13952.L$0 = requestId;
                        c13952.L$1 = s2;
                        c13952.L$2 = r;
                        c13952.L$3 = sid2;
                        c13952.L$4 = resume5;
                        c13952.L$5 = $this$withLock_u24default$iv2;
                        c13952.label = 1;
                        if ($this$withLock_u24default$iv2.lock(null, c13952) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        requestId2 = requestId;
                        requestId3 = null;
                        s = s2;
                        mutex2 = $this$withLock_u24default$iv2;
                        sid = sid2;
                        resume2 = resume5;
                        resume3 = null;
                        try {
                            rec = s.record(requestId2);
                            if (rec == null) {
                                Unit unit = Unit.INSTANCE;
                                mutex2.unlock(resume3);
                                return unit;
                            }
                            ask = UserAskCenter.INSTANCE.getAsks().getValue().get(requestId2);
                            if (ask == null) {
                                ask = rec.getAsk();
                            }
                            live = ask;
                            if (live.getState().isTerminal() || live.getResultJson() == null) {
                                Unit unit2 = Unit.INSTANCE;
                                mutex2.unlock(resume3);
                                return unit2;
                            }
                            Ref.BooleanRef owner$iv = resume3;
                            $this$withLock_u24default$iv = mutex2;
                            try {
                                sid.element = live.getSessionId();
                                try {
                                    try {
                                        try {
                                            UserAskRecoveryCoordinator userAskRecoveryCoordinator = INSTANCE;
                                            try {
                                                UserAskRecord userAskRecordCopy$default = UserAskRecord.copy$default(rec, live, null, null, false, 14, null);
                                                c13952.L$0 = requestId2;
                                                c13952.L$1 = s;
                                                c13952.L$2 = sid;
                                                c13952.L$3 = resume2;
                                                c13952.L$4 = $this$withLock_u24default$iv;
                                                c13952.L$5 = resume2;
                                                c13952.L$6 = resume2;
                                                c13952.label = 2;
                                                objDeliverLocked = userAskRecoveryCoordinator.deliverLocked(s, r, userAskRecordCopy$default, c13952);
                                                if (objDeliverLocked == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                booleanRef = resume2;
                                                resume4 = booleanRef;
                                                resume = owner$iv;
                                                try {
                                                    if (((Boolean) objDeliverLocked).booleanValue()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    booleanRef.element = z;
                                                    Unit unit3 = Unit.INSTANCE;
                                                    $this$withLock_u24default$iv.unlock(resume);
                                                    it = (String) sid.element;
                                                    if (it != null && (function2 = onDelivered) != null) {
                                                        function2.invoke(it, Boxing.boxBoolean(resume4.element));
                                                    }
                                                    return Unit.INSTANCE;
                                                } catch (Throwable th) {
                                                    e = th;
                                                    $this$withLock_u24default$iv.unlock(resume);
                                                    throw e;
                                                }
                                            } catch (CancellationException e) {
                                                throw e;
                                            }
                                        } catch (Throwable th2) {
                                            e = th2;
                                            resume = owner$iv;
                                            $this$withLock_u24default$iv.unlock(resume);
                                            throw e;
                                        }
                                    } catch (CancellationException e2) {
                                        throw e2;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    resume = owner$iv;
                                    try {
                                        AppLogger.INSTANCE.error(TAG, "[UserAsk] RECOVER deliver req=" + StringsKt.take(requestId2, 8) + " failed, record dropped: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                        try {
                                            Result.Companion companion = Result.INSTANCE;
                                            s.remove(requestId2);
                                            Result.m13175constructorimpl(Unit.INSTANCE);
                                            break;
                                        } catch (Throwable th3) {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                        }
                                        Unit unit4 = Unit.INSTANCE;
                                        $this$withLock_u24default$iv.unlock(resume);
                                        return unit4;
                                    } catch (Throwable th4) {
                                        e = th4;
                                        $this$withLock_u24default$iv.unlock(resume);
                                        throw e;
                                    }
                                }
                            } catch (Throwable th5) {
                                e = th5;
                                resume = owner$iv;
                            }
                        } catch (Throwable th6) {
                            e = th6;
                            resume = resume3;
                            $this$withLock_u24default$iv = mutex2;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    requestId3 = null;
                    mutex2 = (Mutex) c13952.L$5;
                    resume2 = (Ref.BooleanRef) c13952.L$4;
                    Ref.ObjectRef sid3 = (Ref.ObjectRef) c13952.L$3;
                    r = (UserAskTranscript) c13952.L$2;
                    UserAskRecords s3 = (UserAskRecords) c13952.L$1;
                    String requestId4 = (String) c13952.L$0;
                    ResultKt.throwOnFailure($result);
                    sid = sid3;
                    resume3 = null;
                    requestId2 = requestId4;
                    s = s3;
                    rec = s.record(requestId2);
                    if (rec == null) {
                        Unit unit5 = Unit.INSTANCE;
                        mutex2.unlock(resume3);
                        return unit5;
                    }
                    ask = UserAskCenter.INSTANCE.getAsks().getValue().get(requestId2);
                    if (ask == null) {
                        ask = rec.getAsk();
                    }
                    live = ask;
                    if (live.getState().isTerminal()) {
                        break;
                    }
                    Unit unit6 = Unit.INSTANCE;
                    mutex2.unlock(resume3);
                    return unit6;
                case 2:
                    booleanRef = (Ref.BooleanRef) c13952.L$6;
                    resume = null;
                    $this$withLock_u24default$iv = (Mutex) c13952.L$4;
                    resume4 = (Ref.BooleanRef) c13952.L$3;
                    sid = (Ref.ObjectRef) c13952.L$2;
                    s = (UserAskRecords) c13952.L$1;
                    requestId2 = (String) c13952.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objDeliverLocked = $result;
                        if (((Boolean) objDeliverLocked).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        booleanRef.element = z;
                        Unit unit7 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(resume);
                        it = (String) sid.element;
                        if (it != null) {
                            function2.invoke(it, Boxing.boxBoolean(resume4.element));
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e4) {
                        throw e4;
                    } catch (Exception e5) {
                        e = e5;
                        AppLogger.INSTANCE.error(TAG, "[UserAsk] RECOVER deliver req=" + StringsKt.take(requestId2, 8) + " failed, record dropped: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        Result.Companion companion3 = Result.INSTANCE;
                        s.remove(requestId2);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        Unit unit8 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(resume);
                        return unit8;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th7) {
            e = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[Catch: all -> 0x00dd, TryCatch #10 {all -> 0x00dd, blocks: (B:37:0x00c9, B:39:0x00cf, B:42:0x00d7), top: B:100:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #10 {all -> 0x00dd, blocks: (B:37:0x00c9, B:39:0x00cf, B:42:0x00d7), top: B:100:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x0199  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object deliverDeferred(String str, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex2;
        Object obj;
        UserAskTranscript userAskTranscript;
        UserAskTranscript userAskTranscript2;
        Ref.ObjectRef objectRef;
        Object obj2;
        String str2;
        String str3;
        UserAskRecords userAskRecords;
        Mutex mutex3;
        PendingAsk ask;
        UserAskRecord userAskRecordRecord;
        Ref.ObjectRef objectRef2;
        Object objDeliverDeferredLocked;
        Ref.ObjectRef objectRef3;
        T t;
        UserAskDeferredDelivery userAskDeferredDelivery;
        Function1<? super UserAskDeferredDelivery, Unit> function1;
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
        Object obj3 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj3);
                    UserAskRecords userAskRecords2 = store;
                    if (userAskRecords2 != null && (userAskTranscript = repo) != null) {
                        userAskTranscript2 = userAskTranscript;
                        objectRef = new Ref.ObjectRef();
                        Mutex mutex4 = mutex;
                        obj2 = null;
                        anonymousClass2.L$0 = str;
                        anonymousClass2.L$1 = userAskRecords2;
                        anonymousClass2.L$2 = userAskTranscript2;
                        anonymousClass2.L$3 = objectRef;
                        anonymousClass2.L$4 = mutex4;
                        anonymousClass2.label = 1;
                        if (mutex4.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        str3 = null;
                        userAskRecords = userAskRecords2;
                        mutex3 = mutex4;
                        try {
                            ask = UserAskCenter.INSTANCE.getAsks().getValue().get(str2);
                            if (ask == null) {
                                try {
                                    userAskRecordRecord = userAskRecords.record(str2);
                                    if (userAskRecordRecord != null) {
                                        ask = userAskRecordRecord.getAsk();
                                    } else {
                                        ask = null;
                                    }
                                    if (ask == null) {
                                        Unit unit = Unit.INSTANCE;
                                        mutex3.unlock(obj2);
                                        return unit;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    mutex2 = mutex3;
                                    obj = obj2;
                                    mutex2.unlock(obj);
                                    throw th;
                                }
                            }
                            try {
                                try {
                                    UserAskRecoveryCoordinator userAskRecoveryCoordinator = INSTANCE;
                                    try {
                                        anonymousClass2.L$0 = str2;
                                        anonymousClass2.L$1 = userAskRecords;
                                        anonymousClass2.L$2 = objectRef;
                                        anonymousClass2.L$3 = mutex3;
                                        anonymousClass2.L$4 = objectRef;
                                        anonymousClass2.L$5 = objectRef;
                                        anonymousClass2.label = 2;
                                        objDeliverDeferredLocked = userAskRecoveryCoordinator.deliverDeferredLocked(userAskRecords, userAskTranscript2, ask, anonymousClass2);
                                        if (objDeliverDeferredLocked == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objectRef3 = objectRef;
                                        obj = obj2;
                                        objectRef2 = objectRef3;
                                        mutex2 = mutex3;
                                        t = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                                        objectRef3.element = t;
                                        Unit unit2 = Unit.INSTANCE;
                                        mutex2.unlock(obj);
                                        userAskDeferredDelivery = (UserAskDeferredDelivery) objectRef2.element;
                                        if (userAskDeferredDelivery != null && (function1 = onDeferredDelivered) != null) {
                                            function1.invoke(userAskDeferredDelivery);
                                        }
                                        return Unit.INSTANCE;
                                    } catch (CancellationException e) {
                                        throw e;
                                    }
                                } catch (CancellationException e2) {
                                    throw e2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                obj = obj2;
                                objectRef2 = objectRef;
                                mutex2 = mutex3;
                                try {
                                    AppLogger.INSTANCE.error(TAG, "[UserAsk] DEFERRED deliver req=" + StringsKt.take(str2, 8) + " failed, record dropped: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        userAskRecords.remove(str2);
                                        Result.m13175constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th2) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    objectRef3 = objectRef;
                                    t = 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mutex2.unlock(obj);
                                    throw th;
                                }
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                mutex2 = mutex3;
                                obj = obj2;
                                mutex2.unlock(obj);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            mutex2 = mutex3;
                            obj = obj2;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    str3 = null;
                    mutex3 = (Mutex) anonymousClass2.L$4;
                    objectRef = (Ref.ObjectRef) anonymousClass2.L$3;
                    userAskTranscript2 = (UserAskTranscript) anonymousClass2.L$2;
                    UserAskRecords userAskRecords3 = (UserAskRecords) anonymousClass2.L$1;
                    String str4 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj3);
                    userAskRecords = userAskRecords3;
                    str2 = str4;
                    obj2 = null;
                    ask = UserAskCenter.INSTANCE.getAsks().getValue().get(str2);
                    if (ask == null) {
                        userAskRecordRecord = userAskRecords.record(str2);
                        if (userAskRecordRecord != null) {
                            ask = userAskRecordRecord.getAsk();
                        } else {
                            ask = null;
                        }
                        if (ask == null) {
                            Unit unit3 = Unit.INSTANCE;
                            mutex3.unlock(obj2);
                            return unit3;
                        }
                    }
                    UserAskRecoveryCoordinator userAskRecoveryCoordinator2 = INSTANCE;
                    anonymousClass2.L$0 = str2;
                    anonymousClass2.L$1 = userAskRecords;
                    anonymousClass2.L$2 = objectRef;
                    anonymousClass2.L$3 = mutex3;
                    anonymousClass2.L$4 = objectRef;
                    anonymousClass2.L$5 = objectRef;
                    anonymousClass2.label = 2;
                    objDeliverDeferredLocked = userAskRecoveryCoordinator2.deliverDeferredLocked(userAskRecords, userAskTranscript2, ask, anonymousClass2);
                    if (objDeliverDeferredLocked == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef3 = objectRef;
                    obj = obj2;
                    objectRef2 = objectRef3;
                    mutex2 = mutex3;
                    t = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                    objectRef3.element = t;
                    Unit unit4 = Unit.INSTANCE;
                    mutex2.unlock(obj);
                    userAskDeferredDelivery = (UserAskDeferredDelivery) objectRef2.element;
                    if (userAskDeferredDelivery != null) {
                        function1.invoke(userAskDeferredDelivery);
                    }
                    return Unit.INSTANCE;
                case 2:
                    objectRef3 = (Ref.ObjectRef) anonymousClass2.L$5;
                    objectRef = (Ref.ObjectRef) anonymousClass2.L$4;
                    obj = null;
                    mutex2 = (Mutex) anonymousClass2.L$3;
                    objectRef2 = (Ref.ObjectRef) anonymousClass2.L$2;
                    userAskRecords = (UserAskRecords) anonymousClass2.L$1;
                    str2 = (String) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        objDeliverDeferredLocked = obj3;
                        t = (UserAskDeferredDelivery) objDeliverDeferredLocked;
                    } catch (CancellationException e4) {
                        throw e4;
                    } catch (Exception e5) {
                        e = e5;
                        AppLogger.INSTANCE.error(TAG, "[UserAsk] DEFERRED deliver req=" + StringsKt.take(str2, 8) + " failed, record dropped: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        Result.Companion companion3 = Result.INSTANCE;
                        userAskRecords.remove(str2);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        objectRef3 = objectRef;
                        t = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        mutex2.unlock(obj);
                        throw th;
                    }
                    objectRef3.element = t;
                    Unit unit5 = Unit.INSTANCE;
                    mutex2.unlock(obj);
                    userAskDeferredDelivery = (UserAskDeferredDelivery) objectRef2.element;
                    if (userAskDeferredDelivery != null) {
                        function1.invoke(userAskDeferredDelivery);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x014a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f3 A[LOOP:0: B:56:0x01ed->B:58:0x01f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0210  */
    /* JADX WARN: Code duplicated, block: B:62:0x0212  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object deliverDeferredLocked(UserAskRecords s, UserAskTranscript r, PendingAsk pendingAsk, Continuation<? super UserAskDeferredDelivery> continuation) {
        C13931 c13931;
        PendingAsk ask;
        String json;
        UserAskRecord rec;
        String sid;
        Object objSessionExists;
        UserAskRecoveryCoordinator userAskRecoveryCoordinator;
        String json2;
        UserAskRecords s2;
        String json3;
        UserAskTranscript r2;
        Object objReplaceToolResult;
        UserAskRecords s3;
        UserAskRecord userAskRecordCopy$default;
        String sid2;
        String sid3;
        PendingAsk ask2;
        String strAnswerMessage;
        String message;
        Collection destination$iv$iv;
        boolean z;
        if (continuation instanceof C13931) {
            c13931 = (C13931) continuation;
            if ((c13931.label & Integer.MIN_VALUE) != 0) {
                c13931.label -= Integer.MIN_VALUE;
            } else {
                c13931 = new C13931(continuation);
            }
        } else {
            c13931 = new C13931(continuation);
        }
        Object $result = c13931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13931.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ask = pendingAsk;
                if (!ask.getDeferred() || !ask.getState().isTerminal()) {
                    return null;
                }
                if (ask.getConsumed() || (json = ask.getResultJson()) == null) {
                    return null;
                }
                rec = s.record(ask.getRequestId());
                if (UserAskCenter.INSTANCE.getAsks().getValue().get(ask.getRequestId()) != null && !UserAskCenter.INSTANCE.markDeferredConsumed(ask.getRequestId())) {
                    return null;
                }
                s.remove(ask.getRequestId());
                sid = ask.getSessionId();
                if (!isDraftId$app_githubDebug(sid)) {
                    c13931.L$0 = this;
                    c13931.L$1 = s;
                    c13931.L$2 = r;
                    c13931.L$3 = ask;
                    c13931.L$4 = json;
                    c13931.L$5 = rec;
                    c13931.L$6 = sid;
                    c13931.label = 1;
                    objSessionExists = r.sessionExists(sid, c13931);
                    if (objSessionExists == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userAskRecoveryCoordinator = this;
                    json2 = sid;
                    s2 = s;
                    json3 = json;
                    r2 = r;
                    if (((Boolean) objSessionExists).booleanValue()) {
                        String toolCallId = ask.getToolCallId();
                        c13931.L$0 = userAskRecoveryCoordinator;
                        c13931.L$1 = s2;
                        c13931.L$2 = r2;
                        c13931.L$3 = ask;
                        c13931.L$4 = json3;
                        c13931.L$5 = rec;
                        c13931.L$6 = json2;
                        c13931.label = 2;
                        objReplaceToolResult = r2.replaceToolResult(json2, toolCallId, json3, c13931);
                        if (objReplaceToolResult == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        s3 = s2;
                        if (!((Boolean) objReplaceToolResult).booleanValue() && rec != null) {
                            userAskRecordCopy$default = UserAskRecord.copy$default(rec, PendingAsk.copy$default(ask, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 245759, null), null, null, false, 14, null);
                            c13931.L$0 = ask;
                            c13931.L$1 = json3;
                            c13931.L$2 = json2;
                            c13931.L$3 = null;
                            c13931.L$4 = null;
                            c13931.L$5 = null;
                            c13931.L$6 = null;
                            c13931.label = 3;
                            if (userAskRecoveryCoordinator.deliverLocked(s3, r2, userAskRecordCopy$default, c13931) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            sid2 = json2;
                            sid3 = json3;
                            ask2 = ask;
                            ask = ask2;
                            json3 = sid3;
                            json2 = sid2;
                        }
                        if (UserAskDeferred.INSTANCE.sendsAnswer(ask)) {
                            strAnswerMessage = UserAskDeferred.INSTANCE.answerMessage(ask);
                        } else {
                            strAnswerMessage = null;
                        }
                        message = strAnswerMessage;
                        AppLogger appLogger = AppLogger.INSTANCE;
                        String strTake = StringsKt.take(ask.getRequestId(), 8);
                        String wire = ask.getState().getWire();
                        Iterable $this$map$iv = ask.getResultStatuses();
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            UserAskResultStatus it = (UserAskResultStatus) item$iv$iv;
                            destination$iv$iv.add(it.getWire());
                            c13931 = c13931;
                        }
                        Collection destination$iv$iv2 = (List) destination$iv$iv;
                        if (message != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        appLogger.info(TAG, "[UserAsk] DEFERRED req=" + strTake + " state=" + wire + " statuses=" + destination$iv$iv2 + " - result filled in, message=" + z);
                        return new UserAskDeferredDelivery(json2, ask.getToolCallId(), json3, message);
                    }
                    sid = json2;
                }
                AppLogger.INSTANCE.info(TAG, "[UserAsk] DEFERRED req=" + StringsKt.take(ask.getRequestId(), 8) + " dropped: session " + StringsKt.take(sid, 8) + " does not exist");
                return null;
            case 1:
                json2 = (String) c13931.L$6;
                UserAskRecord rec2 = (UserAskRecord) c13931.L$5;
                json3 = (String) c13931.L$4;
                ask = (PendingAsk) c13931.L$3;
                r2 = (UserAskTranscript) c13931.L$2;
                UserAskRecords s4 = (UserAskRecords) c13931.L$1;
                UserAskRecoveryCoordinator userAskRecoveryCoordinator2 = (UserAskRecoveryCoordinator) c13931.L$0;
                ResultKt.throwOnFailure($result);
                s2 = s4;
                rec = rec2;
                userAskRecoveryCoordinator = userAskRecoveryCoordinator2;
                objSessionExists = $result;
                if (((Boolean) objSessionExists).booleanValue()) {
                    sid = json2;
                    AppLogger.INSTANCE.info(TAG, "[UserAsk] DEFERRED req=" + StringsKt.take(ask.getRequestId(), 8) + " dropped: session " + StringsKt.take(sid, 8) + " does not exist");
                    return null;
                }
                String toolCallId2 = ask.getToolCallId();
                c13931.L$0 = userAskRecoveryCoordinator;
                c13931.L$1 = s2;
                c13931.L$2 = r2;
                c13931.L$3 = ask;
                c13931.L$4 = json3;
                c13931.L$5 = rec;
                c13931.L$6 = json2;
                c13931.label = 2;
                objReplaceToolResult = r2.replaceToolResult(json2, toolCallId2, json3, c13931);
                if (objReplaceToolResult == coroutine_suspended) {
                    return coroutine_suspended;
                }
                s3 = s2;
                if (!((Boolean) objReplaceToolResult).booleanValue()) {
                    userAskRecordCopy$default = UserAskRecord.copy$default(rec, PendingAsk.copy$default(ask, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 245759, null), null, null, false, 14, null);
                    c13931.L$0 = ask;
                    c13931.L$1 = json3;
                    c13931.L$2 = json2;
                    c13931.L$3 = null;
                    c13931.L$4 = null;
                    c13931.L$5 = null;
                    c13931.L$6 = null;
                    c13931.label = 3;
                    if (userAskRecoveryCoordinator.deliverLocked(s3, r2, userAskRecordCopy$default, c13931) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sid2 = json2;
                    sid3 = json3;
                    ask2 = ask;
                    ask = ask2;
                    json3 = sid3;
                    json2 = sid2;
                }
                if (UserAskDeferred.INSTANCE.sendsAnswer(ask)) {
                    strAnswerMessage = UserAskDeferred.INSTANCE.answerMessage(ask);
                } else {
                    strAnswerMessage = null;
                }
                message = strAnswerMessage;
                AppLogger appLogger2 = AppLogger.INSTANCE;
                String strTake2 = StringsKt.take(ask.getRequestId(), 8);
                String wire2 = ask.getState().getWire();
                Iterable $this$map$iv2 = ask.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r16.hasNext()) {
                    UserAskResultStatus it2 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it2.getWire());
                    c13931 = c13931;
                }
                Collection destination$iv$iv3 = (List) destination$iv$iv;
                if (message != null) {
                    z = true;
                } else {
                    z = false;
                }
                appLogger2.info(TAG, "[UserAsk] DEFERRED req=" + strTake2 + " state=" + wire2 + " statuses=" + destination$iv$iv3 + " - result filled in, message=" + z);
                return new UserAskDeferredDelivery(json2, ask.getToolCallId(), json3, message);
            case 2:
                json2 = (String) c13931.L$6;
                UserAskRecord rec3 = (UserAskRecord) c13931.L$5;
                String json4 = (String) c13931.L$4;
                PendingAsk ask3 = (PendingAsk) c13931.L$3;
                UserAskTranscript r3 = (UserAskTranscript) c13931.L$2;
                s3 = (UserAskRecords) c13931.L$1;
                userAskRecoveryCoordinator = (UserAskRecoveryCoordinator) c13931.L$0;
                ResultKt.throwOnFailure($result);
                objReplaceToolResult = $result;
                rec = rec3;
                json3 = json4;
                ask = ask3;
                r2 = r3;
                if (!((Boolean) objReplaceToolResult).booleanValue()) {
                    userAskRecordCopy$default = UserAskRecord.copy$default(rec, PendingAsk.copy$default(ask, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 245759, null), null, null, false, 14, null);
                    c13931.L$0 = ask;
                    c13931.L$1 = json3;
                    c13931.L$2 = json2;
                    c13931.L$3 = null;
                    c13931.L$4 = null;
                    c13931.L$5 = null;
                    c13931.L$6 = null;
                    c13931.label = 3;
                    if (userAskRecoveryCoordinator.deliverLocked(s3, r2, userAskRecordCopy$default, c13931) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sid2 = json2;
                    sid3 = json3;
                    ask2 = ask;
                    ask = ask2;
                    json3 = sid3;
                    json2 = sid2;
                }
                if (UserAskDeferred.INSTANCE.sendsAnswer(ask)) {
                    strAnswerMessage = UserAskDeferred.INSTANCE.answerMessage(ask);
                } else {
                    strAnswerMessage = null;
                }
                message = strAnswerMessage;
                AppLogger appLogger3 = AppLogger.INSTANCE;
                String strTake3 = StringsKt.take(ask.getRequestId(), 8);
                String wire3 = ask.getState().getWire();
                Iterable $this$map$iv3 = ask.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                while (r16.hasNext()) {
                    UserAskResultStatus it3 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it3.getWire());
                    c13931 = c13931;
                }
                Collection destination$iv$iv4 = (List) destination$iv$iv;
                if (message != null) {
                    z = true;
                } else {
                    z = false;
                }
                appLogger3.info(TAG, "[UserAsk] DEFERRED req=" + strTake3 + " state=" + wire3 + " statuses=" + destination$iv$iv4 + " - result filled in, message=" + z);
                return new UserAskDeferredDelivery(json2, ask.getToolCallId(), json3, message);
            case 3:
                sid2 = (String) c13931.L$2;
                sid3 = (String) c13931.L$1;
                ask2 = (PendingAsk) c13931.L$0;
                ResultKt.throwOnFailure($result);
                ask = ask2;
                json3 = sid3;
                json2 = sid2;
                if (UserAskDeferred.INSTANCE.sendsAnswer(ask)) {
                    strAnswerMessage = UserAskDeferred.INSTANCE.answerMessage(ask);
                } else {
                    strAnswerMessage = null;
                }
                message = strAnswerMessage;
                AppLogger appLogger4 = AppLogger.INSTANCE;
                String strTake4 = StringsKt.take(ask.getRequestId(), 8);
                String wire4 = ask.getState().getWire();
                Iterable $this$map$iv4 = ask.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                while (r16.hasNext()) {
                    UserAskResultStatus it4 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it4.getWire());
                    c13931 = c13931;
                }
                Collection destination$iv$iv5 = (List) destination$iv$iv;
                if (message != null) {
                    z = true;
                } else {
                    z = false;
                }
                appLogger4.info(TAG, "[UserAsk] DEFERRED req=" + strTake4 + " state=" + wire4 + " statuses=" + destination$iv$iv5 + " - result filled in, message=" + z);
                return new UserAskDeferredDelivery(json2, ask.getToolCallId(), json3, message);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c0 -> B:28:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object recoverOthers(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.agent.userask.UserAskRecoveryCoordinator.recoverOthers(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0156  */
    /* JADX WARN: Code duplicated, block: B:32:0x015e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x017a  */
    /* JADX WARN: Code duplicated, block: B:38:0x018f  */
    /* JADX WARN: Code duplicated, block: B:40:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x025c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x025d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0261  */
    /* JADX WARN: Code duplicated, block: B:65:0x026e  */
    /* JADX WARN: Code duplicated, block: B:67:0x028c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x028d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0298 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x02ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0300  */
    /* JADX WARN: Code duplicated, block: B:90:0x0352 A[LOOP:0: B:88:0x034c->B:90:0x0352, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x039d  */
    /* JADX WARN: Code duplicated, block: B:94:0x039f  */
    public final Object deliverLocked(UserAskRecords userAskRecords, UserAskTranscript userAskTranscript, UserAskRecord userAskRecord, Continuation<? super Boolean> continuation) throws JSONException {
        C13941 c13941;
        UserAskRecoveryCoordinator userAskRecoveryCoordinator;
        UserAskTranscript r;
        UserAskRecords s;
        UserAskRecord rec;
        PendingAsk ask;
        String sid;
        Object objSessionExists;
        UserAskRecords s2;
        String sid2;
        PendingAsk ask2;
        String json;
        Object obj;
        UserAskRecord rec2;
        UserAskRecoveryCoordinator userAskRecoveryCoordinator2;
        String sid3;
        PendingAsk ask3;
        UserAskTranscript r2;
        String json2;
        UserAskRecords s3;
        String snapshot;
        String str;
        boolean z;
        String snapshot2;
        Object obj2;
        PendingAsk ask4;
        String snapshot3;
        PendingAsk ask5;
        UserAskRecords s4;
        Object obj3;
        UserAskRecords s5;
        String snapshot4;
        String string;
        PendingAsk ask6;
        String sid4;
        UserAskRecords s6;
        UserAskTranscript r3;
        List<Pair<String, String>> listListOf;
        String strResultRowPartsJson;
        boolean resume;
        Collection destination$iv$iv;
        boolean z2;
        if (continuation instanceof C13941) {
            c13941 = (C13941) continuation;
            if ((c13941.label & Integer.MIN_VALUE) != 0) {
                c13941.label -= Integer.MIN_VALUE;
            } else {
                c13941 = new C13941(continuation);
            }
        } else {
            c13941 = new C13941(continuation);
        }
        Object $result = c13941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13941.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userAskRecoveryCoordinator = this;
                r = userAskTranscript;
                s = userAskRecords;
                rec = userAskRecord;
                ask = rec.getAsk();
                String json3 = ask.getResultJson();
                if (json3 == null) {
                    return Boxing.boxBoolean(false);
                }
                sid = ask.getSessionId();
                if (!userAskRecoveryCoordinator.isDraftId$app_githubDebug(sid)) {
                    c13941.L$0 = userAskRecoveryCoordinator;
                    c13941.L$1 = s;
                    c13941.L$2 = r;
                    c13941.L$3 = rec;
                    c13941.L$4 = ask;
                    c13941.L$5 = json3;
                    c13941.L$6 = sid;
                    c13941.label = 1;
                    objSessionExists = r.sessionExists(sid, c13941);
                    if (objSessionExists == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s2 = s;
                    sid2 = sid;
                    ask2 = ask;
                    json = json3;
                    if (((Boolean) objSessionExists).booleanValue()) {
                        String toolCallId = ask2.getToolCallId();
                        c13941.L$0 = userAskRecoveryCoordinator;
                        c13941.L$1 = s2;
                        c13941.L$2 = r;
                        c13941.L$3 = rec;
                        c13941.L$4 = ask2;
                        c13941.L$5 = json;
                        c13941.L$6 = sid2;
                        c13941.label = 2;
                        obj = userAskRecoveryCoordinator.toolResultExists(r, sid2, toolCallId, c13941);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        rec2 = rec;
                        userAskRecoveryCoordinator2 = userAskRecoveryCoordinator;
                        UserAskTranscript userAskTranscript2 = r;
                        sid3 = sid2;
                        ask3 = ask2;
                        r2 = userAskTranscript2;
                        UserAskRecords userAskRecords2 = s2;
                        json2 = json;
                        s3 = userAskRecords2;
                        if (((Boolean) obj).booleanValue()) {
                            s3.remove(ask3.getRequestId());
                            UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask3.getToolCallId()));
                            return Boxing.boxBoolean(false);
                        }
                        snapshot = rec2.getAssistantPartsJson();
                        str = snapshot;
                        if (str != null || str.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z && !rec2.getAssistantPersisted()) {
                            String toolCallId2 = ask3.getToolCallId();
                            c13941.L$0 = userAskRecoveryCoordinator2;
                            c13941.L$1 = s3;
                            c13941.L$2 = r2;
                            c13941.L$3 = rec2;
                            c13941.L$4 = ask3;
                            c13941.L$5 = json2;
                            c13941.L$6 = sid3;
                            c13941.L$7 = snapshot;
                            c13941.label = 3;
                            obj2 = userAskRecoveryCoordinator2.toolUseExists(r2, sid3, toolCallId2, c13941);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ask4 = ask3;
                            snapshot3 = snapshot;
                            if (((Boolean) obj2).booleanValue()) {
                                snapshot2 = snapshot3;
                                ask3 = ask4;
                            } else {
                                AppLogger.INSTANCE.warning(TAG, "[UserAsk] RECOVER req=" + StringsKt.take(ask4.getRequestId(), 8) + " - assistant snapshot missing, falling back to a plain message");
                                string = new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", UserAskRecovery.INSTANCE.plainTextFallback(ask4))).toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                c13941.L$0 = s3;
                                c13941.L$1 = ask4;
                                c13941.L$2 = null;
                                c13941.L$3 = null;
                                c13941.L$4 = null;
                                c13941.L$5 = null;
                                c13941.L$6 = null;
                                c13941.L$7 = null;
                                c13941.label = 4;
                                if (r2.append(sid3, "user", string, c13941) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                s4 = s3;
                                ask6 = ask4;
                            }
                            s4.remove(ask6.getRequestId());
                            UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                            resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                            AppLogger appLogger = AppLogger.INSTANCE;
                            String strTake = StringsKt.take(ask6.getRequestId(), 8);
                            String wire = ask6.getState().getWire();
                            Iterable $this$map$iv = ask6.getResultStatuses();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                UserAskResultStatus it = (UserAskResultStatus) item$iv$iv;
                                destination$iv$iv.add(it.getWire());
                            }
                            appLogger.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake + " state=" + wire + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                            if (resume) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return Boxing.boxBoolean(z2);
                        }
                        snapshot2 = snapshot;
                        if (rec2.getAssistantPersisted()) {
                            ask5 = ask3;
                            s4 = s3;
                        } else {
                            String toolCallId3 = ask3.getToolCallId();
                            c13941.L$0 = s3;
                            c13941.L$1 = r2;
                            c13941.L$2 = ask3;
                            c13941.L$3 = json2;
                            c13941.L$4 = sid3;
                            c13941.L$5 = snapshot2;
                            c13941.L$6 = null;
                            c13941.L$7 = null;
                            c13941.label = 5;
                            obj3 = userAskRecoveryCoordinator2.toolUseExists(r2, sid3, toolCallId3, c13941);
                            if (obj3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ask5 = ask3;
                            s5 = s3;
                            snapshot4 = snapshot2;
                            if (!((Boolean) obj3).booleanValue() || snapshot4 == null) {
                                snapshot2 = snapshot4;
                                s4 = s5;
                            } else {
                                c13941.L$0 = s5;
                                c13941.L$1 = r2;
                                c13941.L$2 = ask5;
                                c13941.L$3 = json2;
                                c13941.L$4 = sid3;
                                c13941.L$5 = snapshot4;
                                c13941.label = 6;
                                if (r2.append(sid3, "assistant", snapshot4, c13941) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                sid4 = sid3;
                                s6 = s5;
                                r3 = r2;
                                snapshot2 = snapshot4;
                                s4 = s6;
                                r2 = r3;
                                sid3 = sid4;
                            }
                        }
                        listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                        if (listListOf.isEmpty()) {
                            listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                        }
                        strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                        c13941.L$0 = s4;
                        c13941.L$1 = ask5;
                        c13941.L$2 = null;
                        c13941.L$3 = null;
                        c13941.L$4 = null;
                        c13941.L$5 = null;
                        c13941.L$6 = null;
                        c13941.L$7 = null;
                        c13941.label = 7;
                        if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ask6 = ask5;
                        s4.remove(ask6.getRequestId());
                        UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                        resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                        AppLogger appLogger2 = AppLogger.INSTANCE;
                        String strTake2 = StringsKt.take(ask6.getRequestId(), 8);
                        String wire2 = ask6.getState().getWire();
                        Iterable $this$map$iv2 = ask6.getResultStatuses();
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        while (r12.hasNext()) {
                            UserAskResultStatus it2 = (UserAskResultStatus) item$iv$iv;
                            destination$iv$iv.add(it2.getWire());
                        }
                        appLogger2.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake2 + " state=" + wire2 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                        if (resume) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boxing.boxBoolean(z2);
                    }
                    ask = ask2;
                    UserAskRecords userAskRecords3 = s2;
                    sid = sid2;
                    s = userAskRecords3;
                }
                AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER req=" + StringsKt.take(ask.getRequestId(), 8) + " dropped: session " + StringsKt.take(sid, 8) + " does not exist");
                s.remove(ask.getRequestId());
                return Boxing.boxBoolean(false);
            case 1:
                sid2 = (String) c13941.L$6;
                json = (String) c13941.L$5;
                ask2 = (PendingAsk) c13941.L$4;
                rec = (UserAskRecord) c13941.L$3;
                r = (UserAskTranscript) c13941.L$2;
                s2 = (UserAskRecords) c13941.L$1;
                userAskRecoveryCoordinator = (UserAskRecoveryCoordinator) c13941.L$0;
                ResultKt.throwOnFailure($result);
                objSessionExists = $result;
                if (((Boolean) objSessionExists).booleanValue()) {
                    ask = ask2;
                    UserAskRecords userAskRecords4 = s2;
                    sid = sid2;
                    s = userAskRecords4;
                    AppLogger.INSTANCE.info(TAG, "[UserAsk] RECOVER req=" + StringsKt.take(ask.getRequestId(), 8) + " dropped: session " + StringsKt.take(sid, 8) + " does not exist");
                    s.remove(ask.getRequestId());
                    return Boxing.boxBoolean(false);
                }
                String toolCallId4 = ask2.getToolCallId();
                c13941.L$0 = userAskRecoveryCoordinator;
                c13941.L$1 = s2;
                c13941.L$2 = r;
                c13941.L$3 = rec;
                c13941.L$4 = ask2;
                c13941.L$5 = json;
                c13941.L$6 = sid2;
                c13941.label = 2;
                obj = userAskRecoveryCoordinator.toolResultExists(r, sid2, toolCallId4, c13941);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rec2 = rec;
                userAskRecoveryCoordinator2 = userAskRecoveryCoordinator;
                UserAskTranscript userAskTranscript3 = r;
                sid3 = sid2;
                ask3 = ask2;
                r2 = userAskTranscript3;
                UserAskRecords userAskRecords5 = s2;
                json2 = json;
                s3 = userAskRecords5;
                if (((Boolean) obj).booleanValue()) {
                    s3.remove(ask3.getRequestId());
                    UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask3.getToolCallId()));
                    return Boxing.boxBoolean(false);
                }
                snapshot = rec2.getAssistantPartsJson();
                str = snapshot;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    break;
                }
                snapshot2 = snapshot;
                if (rec2.getAssistantPersisted()) {
                    String toolCallId5 = ask3.getToolCallId();
                    c13941.L$0 = s3;
                    c13941.L$1 = r2;
                    c13941.L$2 = ask3;
                    c13941.L$3 = json2;
                    c13941.L$4 = sid3;
                    c13941.L$5 = snapshot2;
                    c13941.L$6 = null;
                    c13941.L$7 = null;
                    c13941.label = 5;
                    obj3 = userAskRecoveryCoordinator2.toolUseExists(r2, sid3, toolCallId5, c13941);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ask5 = ask3;
                    s5 = s3;
                    snapshot4 = snapshot2;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                    snapshot2 = snapshot4;
                    s4 = s5;
                } else {
                    ask5 = ask3;
                    s4 = s3;
                }
                listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                if (listListOf.isEmpty()) {
                    listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                }
                strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                c13941.L$0 = s4;
                c13941.L$1 = ask5;
                c13941.L$2 = null;
                c13941.L$3 = null;
                c13941.L$4 = null;
                c13941.L$5 = null;
                c13941.L$6 = null;
                c13941.L$7 = null;
                c13941.label = 7;
                if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ask6 = ask5;
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger3 = AppLogger.INSTANCE;
                String strTake3 = StringsKt.take(ask6.getRequestId(), 8);
                String wire3 = ask6.getState().getWire();
                Iterable $this$map$iv3 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it3 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it3.getWire());
                }
                appLogger3.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake3 + " state=" + wire3 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 2:
                String sid5 = (String) c13941.L$6;
                String json4 = (String) c13941.L$5;
                PendingAsk ask7 = (PendingAsk) c13941.L$4;
                UserAskRecord rec3 = (UserAskRecord) c13941.L$3;
                UserAskTranscript r4 = (UserAskTranscript) c13941.L$2;
                UserAskRecords s7 = (UserAskRecords) c13941.L$1;
                UserAskRecoveryCoordinator userAskRecoveryCoordinator3 = (UserAskRecoveryCoordinator) c13941.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                rec2 = rec3;
                userAskRecoveryCoordinator2 = userAskRecoveryCoordinator3;
                sid3 = sid5;
                ask3 = ask7;
                r2 = r4;
                json2 = json4;
                s3 = s7;
                if (((Boolean) obj).booleanValue()) {
                    s3.remove(ask3.getRequestId());
                    UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask3.getToolCallId()));
                    return Boxing.boxBoolean(false);
                }
                snapshot = rec2.getAssistantPartsJson();
                str = snapshot;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    break;
                }
                snapshot2 = snapshot;
                if (rec2.getAssistantPersisted()) {
                    String toolCallId6 = ask3.getToolCallId();
                    c13941.L$0 = s3;
                    c13941.L$1 = r2;
                    c13941.L$2 = ask3;
                    c13941.L$3 = json2;
                    c13941.L$4 = sid3;
                    c13941.L$5 = snapshot2;
                    c13941.L$6 = null;
                    c13941.L$7 = null;
                    c13941.label = 5;
                    obj3 = userAskRecoveryCoordinator2.toolUseExists(r2, sid3, toolCallId6, c13941);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ask5 = ask3;
                    s5 = s3;
                    snapshot4 = snapshot2;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                    snapshot2 = snapshot4;
                    s4 = s5;
                } else {
                    ask5 = ask3;
                    s4 = s3;
                }
                listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                if (listListOf.isEmpty()) {
                    listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                }
                strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                c13941.L$0 = s4;
                c13941.L$1 = ask5;
                c13941.L$2 = null;
                c13941.L$3 = null;
                c13941.L$4 = null;
                c13941.L$5 = null;
                c13941.L$6 = null;
                c13941.L$7 = null;
                c13941.label = 7;
                if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ask6 = ask5;
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger4 = AppLogger.INSTANCE;
                String strTake4 = StringsKt.take(ask6.getRequestId(), 8);
                String wire4 = ask6.getState().getWire();
                Iterable $this$map$iv4 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it4 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it4.getWire());
                }
                appLogger4.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake4 + " state=" + wire4 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 3:
                snapshot3 = (String) c13941.L$7;
                sid3 = (String) c13941.L$6;
                json2 = (String) c13941.L$5;
                ask4 = (PendingAsk) c13941.L$4;
                rec2 = (UserAskRecord) c13941.L$3;
                r2 = (UserAskTranscript) c13941.L$2;
                s3 = (UserAskRecords) c13941.L$1;
                userAskRecoveryCoordinator2 = (UserAskRecoveryCoordinator) c13941.L$0;
                ResultKt.throwOnFailure($result);
                obj2 = $result;
                if (((Boolean) obj2).booleanValue()) {
                    AppLogger.INSTANCE.warning(TAG, "[UserAsk] RECOVER req=" + StringsKt.take(ask4.getRequestId(), 8) + " - assistant snapshot missing, falling back to a plain message");
                    string = new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", UserAskRecovery.INSTANCE.plainTextFallback(ask4))).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c13941.L$0 = s3;
                    c13941.L$1 = ask4;
                    c13941.L$2 = null;
                    c13941.L$3 = null;
                    c13941.L$4 = null;
                    c13941.L$5 = null;
                    c13941.L$6 = null;
                    c13941.L$7 = null;
                    c13941.label = 4;
                    if (r2.append(sid3, "user", string, c13941) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s4 = s3;
                    ask6 = ask4;
                } else {
                    snapshot2 = snapshot3;
                    ask3 = ask4;
                    if (rec2.getAssistantPersisted()) {
                        String toolCallId7 = ask3.getToolCallId();
                        c13941.L$0 = s3;
                        c13941.L$1 = r2;
                        c13941.L$2 = ask3;
                        c13941.L$3 = json2;
                        c13941.L$4 = sid3;
                        c13941.L$5 = snapshot2;
                        c13941.L$6 = null;
                        c13941.L$7 = null;
                        c13941.label = 5;
                        obj3 = userAskRecoveryCoordinator2.toolUseExists(r2, sid3, toolCallId7, c13941);
                        if (obj3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ask5 = ask3;
                        s5 = s3;
                        snapshot4 = snapshot2;
                        if (((Boolean) obj3).booleanValue()) {
                        }
                        snapshot2 = snapshot4;
                        s4 = s5;
                    } else {
                        ask5 = ask3;
                        s4 = s3;
                    }
                    listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                    if (listListOf.isEmpty()) {
                        listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                    }
                    strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                    c13941.L$0 = s4;
                    c13941.L$1 = ask5;
                    c13941.L$2 = null;
                    c13941.L$3 = null;
                    c13941.L$4 = null;
                    c13941.L$5 = null;
                    c13941.L$6 = null;
                    c13941.L$7 = null;
                    c13941.label = 7;
                    if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ask6 = ask5;
                }
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger5 = AppLogger.INSTANCE;
                String strTake5 = StringsKt.take(ask6.getRequestId(), 8);
                String wire5 = ask6.getState().getWire();
                Iterable $this$map$iv5 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it5 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it5.getWire());
                }
                appLogger5.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake5 + " state=" + wire5 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 4:
                ask6 = (PendingAsk) c13941.L$1;
                s4 = (UserAskRecords) c13941.L$0;
                ResultKt.throwOnFailure($result);
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger6 = AppLogger.INSTANCE;
                String strTake6 = StringsKt.take(ask6.getRequestId(), 8);
                String wire6 = ask6.getState().getWire();
                Iterable $this$map$iv6 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it6 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it6.getWire());
                }
                appLogger6.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake6 + " state=" + wire6 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 5:
                snapshot4 = (String) c13941.L$5;
                String sid6 = (String) c13941.L$4;
                String json5 = (String) c13941.L$3;
                PendingAsk ask8 = (PendingAsk) c13941.L$2;
                UserAskTranscript r5 = (UserAskTranscript) c13941.L$1;
                s5 = (UserAskRecords) c13941.L$0;
                ResultKt.throwOnFailure($result);
                r2 = r5;
                ask5 = ask8;
                json2 = json5;
                sid3 = sid6;
                obj3 = $result;
                if (((Boolean) obj3).booleanValue()) {
                }
                snapshot2 = snapshot4;
                s4 = s5;
                listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                if (listListOf.isEmpty()) {
                    listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                }
                strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                c13941.L$0 = s4;
                c13941.L$1 = ask5;
                c13941.L$2 = null;
                c13941.L$3 = null;
                c13941.L$4 = null;
                c13941.L$5 = null;
                c13941.L$6 = null;
                c13941.L$7 = null;
                c13941.label = 7;
                if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ask6 = ask5;
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger7 = AppLogger.INSTANCE;
                String strTake7 = StringsKt.take(ask6.getRequestId(), 8);
                String wire7 = ask6.getState().getWire();
                Iterable $this$map$iv7 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it7 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it7.getWire());
                }
                appLogger7.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake7 + " state=" + wire7 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 6:
                snapshot4 = (String) c13941.L$5;
                sid4 = (String) c13941.L$4;
                json2 = (String) c13941.L$3;
                ask5 = (PendingAsk) c13941.L$2;
                r3 = (UserAskTranscript) c13941.L$1;
                s6 = (UserAskRecords) c13941.L$0;
                ResultKt.throwOnFailure($result);
                snapshot2 = snapshot4;
                s4 = s6;
                r2 = r3;
                sid3 = sid4;
                listListOf = UserAskRecovery.INSTANCE.toolUseOrder(snapshot2);
                if (listListOf.isEmpty()) {
                    listListOf = CollectionsKt.listOf(TuplesKt.to(ask5.getToolCallId(), UserAskPromptText.TOOL_NAME));
                }
                strResultRowPartsJson = UserAskRecovery.INSTANCE.resultRowPartsJson(ask5, json2, listListOf);
                c13941.L$0 = s4;
                c13941.L$1 = ask5;
                c13941.L$2 = null;
                c13941.L$3 = null;
                c13941.L$4 = null;
                c13941.L$5 = null;
                c13941.L$6 = null;
                c13941.L$7 = null;
                c13941.label = 7;
                if (r2.append(sid3, "user", strResultRowPartsJson, c13941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ask6 = ask5;
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger8 = AppLogger.INSTANCE;
                String strTake8 = StringsKt.take(ask6.getRequestId(), 8);
                String wire8 = ask6.getState().getWire();
                Iterable $this$map$iv8 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it8 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it8.getWire());
                }
                appLogger8.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake8 + " state=" + wire8 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            case 7:
                ask6 = (PendingAsk) c13941.L$1;
                s4 = (UserAskRecords) c13941.L$0;
                ResultKt.throwOnFailure($result);
                s4.remove(ask6.getRequestId());
                UserAskCenter.INSTANCE.markDelivered(CollectionsKt.listOf(ask6.getToolCallId()));
                resume = UserAskRecovery.INSTANCE.resumesRun(ask6);
                AppLogger appLogger9 = AppLogger.INSTANCE;
                String strTake9 = StringsKt.take(ask6.getRequestId(), 8);
                String wire9 = ask6.getState().getWire();
                Iterable $this$map$iv9 = ask6.getResultStatuses();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                while (r12.hasNext()) {
                    UserAskResultStatus it9 = (UserAskResultStatus) item$iv$iv;
                    destination$iv$iv.add(it9.getWire());
                }
                appLogger9.info(TAG, "[UserAsk] RECOVER delivered req=" + strTake9 + " state=" + wire9 + " statuses=" + ((List) destination$iv$iv) + " resume=" + resume);
                if (resume) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ensureAssistantRow(UserAskTranscript r, UserAskRecord rec, Continuation<? super UserAskRecord> continuation) {
        C13961 c13961;
        String snapshot;
        Object obj;
        UserAskTranscript r2;
        String snapshot2;
        String sessionId;
        UserAskRecord rec2;
        if (continuation instanceof C13961) {
            c13961 = (C13961) continuation;
            if ((c13961.label & Integer.MIN_VALUE) != 0) {
                c13961.label -= Integer.MIN_VALUE;
            } else {
                c13961 = new C13961(continuation);
            }
        } else {
            c13961 = new C13961(continuation);
        }
        Object $result = c13961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13961.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (rec.getAssistantPersisted() || (snapshot = rec.getAssistantPartsJson()) == null) {
                    return rec;
                }
                String sessionId2 = rec.getAsk().getSessionId();
                String toolCallId = rec.getAsk().getToolCallId();
                c13961.L$0 = r;
                c13961.L$1 = rec;
                c13961.L$2 = snapshot;
                c13961.label = 1;
                obj = toolUseExists(r, sessionId2, toolCallId, c13961);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = r;
                snapshot2 = snapshot;
                if (!((Boolean) obj).booleanValue()) {
                    sessionId = rec.getAsk().getSessionId();
                    c13961.L$0 = rec;
                    c13961.L$1 = null;
                    c13961.L$2 = null;
                    c13961.label = 2;
                    if (r2.append(sessionId, "assistant", snapshot2, c13961) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    rec2 = rec;
                    rec = rec2;
                }
                return UserAskRecord.copy$default(rec, null, null, null, true, 7, null);
            case 1:
                snapshot2 = (String) c13961.L$2;
                rec = (UserAskRecord) c13961.L$1;
                UserAskTranscript r3 = (UserAskTranscript) c13961.L$0;
                ResultKt.throwOnFailure($result);
                r2 = r3;
                obj = $result;
                if (!((Boolean) obj).booleanValue()) {
                    sessionId = rec.getAsk().getSessionId();
                    c13961.L$0 = rec;
                    c13961.L$1 = null;
                    c13961.L$2 = null;
                    c13961.label = 2;
                    if (r2.append(sessionId, "assistant", snapshot2, c13961) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    rec2 = rec;
                    rec = rec2;
                }
                return UserAskRecord.copy$default(rec, null, null, null, true, 7, null);
            case 2:
                rec2 = (UserAskRecord) c13961.L$0;
                ResultKt.throwOnFailure($result);
                rec = rec2;
                return UserAskRecord.copy$default(rec, null, null, null, true, 7, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object toolResultExists(UserAskTranscript r, String sid, String toolUseId, Continuation<? super Boolean> continuation) {
        C14011 c14011;
        Object objPartsJsonRows;
        if (continuation instanceof C14011) {
            c14011 = (C14011) continuation;
            if ((c14011.label & Integer.MIN_VALUE) != 0) {
                c14011.label -= Integer.MIN_VALUE;
            } else {
                c14011 = new C14011(continuation);
            }
        } else {
            c14011 = new C14011(continuation);
        }
        Object $result = c14011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch (c14011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c14011.L$0 = toolUseId;
                c14011.label = 1;
                objPartsJsonRows = r.partsJsonRows(sid, c14011);
                if (objPartsJsonRows == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                String toolUseId2 = (String) c14011.L$0;
                ResultKt.throwOnFailure($result);
                toolUseId = toolUseId2;
                objPartsJsonRows = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$any$iv = (Iterable) objPartsJsonRows;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (INSTANCE.partHasId$app_githubDebug(it, "toolResult", toolUseId)) {
                }
            }
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object toolUseExists(UserAskTranscript r, String sid, String toolUseId, Continuation<? super Boolean> continuation) {
        C14021 c14021;
        Object objPartsJsonRows;
        if (continuation instanceof C14021) {
            c14021 = (C14021) continuation;
            if ((c14021.label & Integer.MIN_VALUE) != 0) {
                c14021.label -= Integer.MIN_VALUE;
            } else {
                c14021 = new C14021(continuation);
            }
        } else {
            c14021 = new C14021(continuation);
        }
        Object $result = c14021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch (c14021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c14021.L$0 = toolUseId;
                c14021.label = 1;
                objPartsJsonRows = r.partsJsonRows(sid, c14021);
                if (objPartsJsonRows == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                String toolUseId2 = (String) c14021.L$0;
                ResultKt.throwOnFailure($result);
                toolUseId = toolUseId2;
                objPartsJsonRows = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$any$iv = (Iterable) objPartsJsonRows;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (INSTANCE.partHasId$app_githubDebug(it, "toolUse", toolUseId)) {
                }
            }
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    public final boolean partHasId$app_githubDebug(String partsJson, String type, String toolUseId) {
        Object objM13175constructorimpl;
        int i;
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        if (!StringsKt.contains$default((CharSequence) partsJson, (CharSequence) toolUseId, false, 2, (Object) null)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskRecoveryCoordinator userAskRecoveryCoordinator = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(partsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray arr = (JSONArray) objM13175constructorimpl;
        if (arr == null) {
            return false;
        }
        Iterable $this$any$iv = RangesKt.until(0, arr.length());
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        Iterator it = $this$any$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr.optJSONObject(element$iv);
            if (Intrinsics.areEqual(o != null ? o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) : null, type)) {
                JSONObject jSONObjectOptJSONObject = o.optJSONObject("value");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("toolUseId") : null, toolUseId)) {
                    i = 1;
                } else {
                    i = 0;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                return true;
            }
        }
        return false;
    }

    public final void resetForTest$app_githubDebug() {
        installed.set(false);
        store = null;
        repo = null;
        onDelivered = null;
        onDeferredDelivered = null;
    }
}
