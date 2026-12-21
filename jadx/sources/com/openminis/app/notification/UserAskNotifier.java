package com.openminis.app.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.app.RemoteInput;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import com.openminis.app.agent.userask.PendingAsk;
import com.openminis.app.agent.userask.UserAskCenter;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.agent.userask.UserAskOption;
import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskSettings;
import com.openminis.app.agent.userask.UserAskState;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: UserAskNotifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J$\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0005J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001dH\u0002J(\u0010'\u001a\u00020(2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0002J(\u0010,\u001a\u00020-2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u001dH\u0002J\u0010\u0010/\u001a\u00020-2\u0006\u0010%\u001a\u00020\u001bH\u0002J\b\u00100\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/openminis/app/notification/UserAskNotifier;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "EXTRA_REQUEST_ID", "EXTRA_INDEX", "EXTRA_ACTION", "REMOTE_INPUT_KEY", "installed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "scope", "Lkotlinx/coroutines/CoroutineScope;", KnowledgeIndex.APP, "Landroid/content/Context;", "posted", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "install", "", "context", "sync", "asks", "", "Lcom/openminis/app/agent/userask/PendingAsk;", "appInForeground", "", "repost", "requestId", "cancel", "tag", "endReply", "cancelAll", "post", "ask", "sound", "button", "Landroidx/core/app/NotificationCompat$Action;", "index", "action", ChatSearchUnits.TITLE, "broadcast", "Landroid/app/PendingIntent;", "mutable", "openChat", "ensureChannel", "NOTIFICATION_ID", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskNotifier {
    public static final String CHANNEL_ID = "minis_user_ask";
    public static final String EXTRA_ACTION = "userAskAction";
    public static final String EXTRA_INDEX = "userAskQuestionIndex";
    public static final String EXTRA_REQUEST_ID = "userAskRequestId";
    private static final int NOTIFICATION_ID = 7301;
    public static final String REMOTE_INPUT_KEY = "userAskText";
    private static final String TAG = "UserAsk";
    private static Context app;
    public static final UserAskNotifier INSTANCE = new UserAskNotifier();
    private static final AtomicBoolean installed = new AtomicBoolean(false);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private static final HashMap<String, Integer> posted = new HashMap<>();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UserAskNotifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskNotificationPlan.Layout.values().length];
            try {
                iArr[UserAskNotificationPlan.Layout.CONFIRM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskNotificationPlan.Layout.OPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskNotificationPlan.Layout.REPLY_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskNotificationPlan.Layout.OPEN_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UserAskNotifier() {
    }

    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (installed.compareAndSet(false, true)) {
            app = context.getApplicationContext();
            ensureChannel();
            final Flow $this$map$iv = ProcessLifecycleOwner.INSTANCE.get().getLifecycle().getCurrentStateFlow();
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(new Flow<Boolean>() { // from class: com.openminis.app.notification.UserAskNotifier$install$$inlined$map$1

                /* JADX INFO: renamed from: com.openminis.app.notification.UserAskNotifier$install$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.openminis.app.notification.UserAskNotifier$install$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.openminis.app.notification.UserAskNotifier$install$$inlined$map$1$2", f = "UserAskNotifier.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object value, Continuation $completion) {
                        AnonymousClass1 anonymousClass1;
                        if ($completion instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) $completion;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1($completion);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                        Object $result = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (anonymousClass1.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Lifecycle.State it = (Lifecycle.State) value;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(it.isAtLeast(Lifecycle.State.STARTED));
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation $completion) {
                    Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector), $completion);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.notification.UserAskNotifier$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserAskNotifier.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.notification.UserAskNotifier$install$1", f = "UserAskNotifier.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $foreground;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Flow<Boolean> flow, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$foreground = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$foreground, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.notification.UserAskNotifier$install$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: UserAskNotifier.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lcom/openminis/app/agent/userask/PendingAsk;", "", "asks", "fg"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.notification.UserAskNotifier$install$1$1", f = "UserAskNotifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02121 extends SuspendLambda implements Function3<Map<String, ? extends PendingAsk>, Boolean, Continuation<? super Pair<? extends Map<String, ? extends PendingAsk>, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            C02121(Continuation<? super C02121> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends PendingAsk> map, Boolean bool, Continuation<? super Pair<? extends Map<String, ? extends PendingAsk>, ? extends Boolean>> continuation) {
                return invoke((Map<String, PendingAsk>) map, bool.booleanValue(), (Continuation<? super Pair<? extends Map<String, PendingAsk>, Boolean>>) continuation);
            }

            public final Object invoke(Map<String, PendingAsk> map, boolean z, Continuation<? super Pair<? extends Map<String, PendingAsk>, Boolean>> continuation) {
                C02121 c02121 = new C02121(continuation);
                c02121.L$0 = map;
                c02121.Z$0 = z;
                return c02121.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Map map = (Map) this.L$0;
                        boolean fg = this.Z$0;
                        return TuplesKt.to(map, Boxing.boxBoolean(fg));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    this.label = 1;
                    if (FlowKt.combine(UserAskCenter.INSTANCE.getAsks(), this.$foreground, new C02121(null)).collect(new FlowCollector() { // from class: com.openminis.app.notification.UserAskNotifier.install.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Pair<? extends Map<String, PendingAsk>, Boolean>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Pair<? extends Map<String, PendingAsk>, Boolean> pair, Continuation<? super Unit> continuation) {
                            Object objM13175constructorimpl;
                            Map<String, PendingAsk> mapComponent1 = pair.component1();
                            boolean fg = pair.component2().booleanValue();
                            CoroutineScope coroutineScope = $this$launch;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                UserAskNotifier.INSTANCE.sync(mapComponent1, fg);
                                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                AppLogger.INSTANCE.warning(UserAskNotifier.TAG, "[UserAsk] notifier sync failed: " + it.getClass().getSimpleName() + ": " + it.getMessage());
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sync(Map<String, PendingAsk> asks, boolean appInForeground) {
        Set<String> setKeySet = posted.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String rid : CollectionsKt.toList(setKeySet)) {
            PendingAsk a = asks.get(rid);
            if (a == null || a.getState() != UserAskState.PENDING) {
                cancelAll(rid);
            }
        }
        if (appInForeground) {
            Set<String> setKeySet2 = posted.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            Iterator it = CollectionsKt.toList(setKeySet2).iterator();
            while (it.hasNext()) {
                cancelAll((String) it.next());
            }
            return;
        }
        UserAskSettings userAskSettings = UserAskSettings.INSTANCE;
        Context context = app;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context = null;
        }
        boolean enabled = userAskSettings.notifyInBackground(context);
        long now = System.currentTimeMillis();
        for (PendingAsk a2 : asks.values()) {
            Integer numIndexToPost = UserAskNotificationPlan.INSTANCE.indexToPost(a2, false, enabled, now);
            if (numIndexToPost != null) {
                int i = numIndexToPost.intValue();
                post(a2, UserAskNotificationPlan.INSTANCE.alertsWithSound(a2));
                UserAskCenter.INSTANCE.markNotified(a2.getRequestId(), i);
            }
        }
    }

    public final void repost(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (installed.get()) {
            PendingAsk a = UserAskCenter.INSTANCE.getAsks().getValue().get(requestId);
            if (a == null || a.getState() != UserAskState.PENDING) {
                cancelAll(requestId);
            } else {
                post(a, false);
            }
        }
    }

    public final void cancel(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (installed.get()) {
            Context context = app;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                context = null;
            }
            NotificationManagerCompat.from(context).cancel(tag, NOTIFICATION_ID);
        }
    }

    public final void endReply(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (installed.get()) {
            Context context = app;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                context = null;
            }
            NotificationManagerCompat nm = NotificationManagerCompat.from(context);
            Intrinsics.checkNotNullExpressionValue(nm, "from(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                UserAskNotifier userAskNotifier = this;
                Context context3 = app;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    context3 = null;
                }
                NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context3, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_question);
                Context context4 = app;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                } else {
                    context2 = context4;
                }
                nm.notify(tag, NOTIFICATION_ID, smallIcon.setContentTitle(context2.getString(R.string.user_ask_needs_answer)).setSilent(true).setTimeoutAfter(1000L).build());
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            nm.cancel(tag, NOTIFICATION_ID);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b A[PHI: r0
      0x000b: PHI (r0v16 java.lang.Integer) = (r0v2 java.lang.Integer), (r0v10 java.lang.Integer) binds: [B:3:0x0009, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    private final void cancelAll(String requestId) {
        int count;
        List<UserAskQuestion> questions;
        Integer numRemove = posted.remove(requestId);
        Context context = null;
        if (numRemove == null) {
            PendingAsk pendingAsk = UserAskCenter.INSTANCE.getAsks().getValue().get(requestId);
            numRemove = (pendingAsk == null || (questions = pendingAsk.getQuestions()) == null) ? null : Integer.valueOf(questions.size());
            if (numRemove != null) {
                count = numRemove.intValue();
            } else {
                count = 4;
            }
        } else {
            count = numRemove.intValue();
        }
        Context context2 = app;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
        } else {
            context = context2;
        }
        NotificationManagerCompat nm = NotificationManagerCompat.from(context);
        Intrinsics.checkNotNullExpressionValue(nm, "from(...)");
        for (String t : UserAskNotificationPlan.INSTANCE.allTags(requestId, count)) {
            nm.cancel(t, NOTIFICATION_ID);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    private final boolean post(PendingAsk ask, boolean sound) {
        int i;
        Context context;
        boolean z;
        String str;
        UserAskNotificationPlan.Content c = UserAskNotificationPlan.INSTANCE.content(ask);
        if (c == null) {
            return false;
        }
        Context context2 = app;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context2 = null;
        }
        NotificationManagerCompat nm = NotificationManagerCompat.from(context2);
        Intrinsics.checkNotNullExpressionValue(nm, "from(...)");
        if (Build.VERSION.SDK_INT >= 33 && !nm.areNotificationsEnabled()) {
            AppLogger.INSTANCE.info(TAG, "[UserAsk] NOTIFY skipped req=" + StringsKt.take(ask.getRequestId(), 8) + ": notifications disabled");
            return false;
        }
        String tag = UserAskNotificationPlan.INSTANCE.tag(ask.getRequestId(), c.getIndex());
        Context context3 = app;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context3 = null;
        }
        if (c.getHighRisk()) {
            i = R.string.user_ask_notif_high_risk;
        } else {
            i = c.isApproval() ? R.string.user_ask_needs_approval : R.string.user_ask_needs_answer;
        }
        String label = context3.getString(i);
        Intrinsics.checkNotNullExpressionValue(label, "getString(...)");
        Context context4 = app;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context4 = null;
        }
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context4, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_question);
        String it = ask.getSessionTitle();
        if (it == null) {
            it = label;
        } else {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it == null) {
                it = label;
            }
        }
        NotificationCompat.Builder category = smallIcon.setContentTitle(it).setSubText(label).setContentText(c.getBody()).setStyle(new NotificationCompat.BigTextStyle().bigText(c.getBody())).setContentIntent(openChat(ask)).setAutoCancel(true).setSilent(!sound).setPriority(1).setCategory(NotificationCompat.CATEGORY_MESSAGE);
        Context context5 = app;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context = null;
        } else {
            context = context5;
        }
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(context, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_question).setContentTitle(label);
        Context context6 = app;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context6 = null;
        }
        NotificationCompat.Builder b = category.setPublicVersion(contentTitle.setContentText(context6.getString(R.string.user_ask_notif_hidden_body)).build()).setVisibility(0);
        Intrinsics.checkNotNullExpressionValue(b, "setVisibility(...)");
        Long expiresAtMs = ask.getExpiresAtMs();
        if (expiresAtMs != null) {
            b.setTimeoutAfter(RangesKt.coerceAtLeast(expiresAtMs.longValue() - System.currentTimeMillis(), 1000L));
        }
        switch (WhenMappings.$EnumSwitchMapping$0[r5.getLayout().ordinal()]) {
            case 1:
                int index = r5.getIndex();
                Context context7 = app;
                if (context7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    context7 = null;
                }
                String string = context7.getString(R.string.user_ask_cancel);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                b.addAction(button(ask, index, UserAskNotificationPlan.ACTION_CANCEL, string));
                Context context8 = app;
                if (context8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    context8 = null;
                }
                z = false;
                Intrinsics.checkNotNull(b.addAction(new NotificationCompat.Action.Builder(0, context8.getString(R.string.user_ask_allow), broadcast(ask, r5.getIndex(), UserAskNotificationPlan.ACTION_ALLOW, false)).setAuthenticationRequired(true).build()));
                break;
            case 2:
            case 3:
                List<UserAskOption> options = ask.getQuestions().get(r5.getIndex()).getOptions();
                if (options == null) {
                    options = CollectionsKt.emptyList();
                }
                Iterator<Integer> it2 = r5.getOptionButtons().iterator();
                while (it2.hasNext()) {
                    int j = it2.next().intValue();
                    b.addAction(button(ask, r5.getIndex(), UserAskNotificationPlan.INSTANCE.optionActionId(j), options.get(j).getLabel()));
                }
                if (r5.getTextReply()) {
                    Context context9 = app;
                    if (context9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                        context9 = null;
                    }
                    String title = context9.getString(r5.getLayout() == UserAskNotificationPlan.Layout.REPLY_ONLY ? R.string.user_ask_your_answer : R.string.user_ask_other);
                    Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                    RemoteInput.Builder builder = new RemoteInput.Builder(REMOTE_INPUT_KEY);
                    Context context10 = app;
                    if (context10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                        context10 = null;
                    }
                    RemoteInput input = builder.setLabel(context10.getString(R.string.user_ask_your_answer)).build();
                    Intrinsics.checkNotNullExpressionValue(input, "build(...)");
                    b.addAction(new NotificationCompat.Action.Builder(0, title, broadcast(ask, r5.getIndex(), "other", true)).addRemoteInput(input).setAllowGeneratedReplies(false).build());
                }
                Unit unit = Unit.INSTANCE;
                z = false;
                break;
            case 4:
                Context context11 = app;
                if (context11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    context11 = null;
                }
                Intrinsics.checkNotNullExpressionValue(b.addAction(0, context11.getString(R.string.user_ask_notif_open_app), openChat(ask)), "addAction(...)");
                z = false;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        for (String t : UserAskNotificationPlan.INSTANCE.allTags(ask.getRequestId(), ask.getQuestions().size())) {
            if (!Intrinsics.areEqual(t, tag)) {
                nm.cancel(t, NOTIFICATION_ID);
            }
        }
        try {
            nm.notify(tag, NOTIFICATION_ID, b.build());
            posted.put(ask.getRequestId(), Integer.valueOf(ask.getQuestions().size()));
            AppLogger appLogger = AppLogger.INSTANCE;
            String str2 = "[UserAsk] NOTIFY req=" + StringsKt.take(ask.getRequestId(), 8) + " q=" + (r5.getIndex() + 1) + "/" + ask.getQuestions().size() + " layout=" + c.getLayout() + " sound=" + sound;
            str = TAG;
            try {
                appLogger.info(str, str2);
                return true;
            } catch (SecurityException e) {
                AppLogger.INSTANCE.info(str, "[UserAsk] NOTIFY denied (POST_NOTIFICATIONS not granted)");
                return z;
            }
        } catch (SecurityException e2) {
            str = r11;
        }
    }

    private final NotificationCompat.Action button(PendingAsk ask, int index, String action, String title) {
        NotificationCompat.Action actionBuild = new NotificationCompat.Action.Builder(0, title, broadcast(ask, index, action, false)).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    private final PendingIntent broadcast(PendingAsk ask, int index, String action, boolean mutable) {
        Context context = app;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context = null;
        }
        Intent intent = new Intent(context, (Class<?>) UserAskNotificationReceiver.class).setAction("com.openminis.app.USER_ASK_ANSWER").setData(Uri.parse("minis-userask://" + ask.getRequestId() + "/" + index + "/" + action)).putExtra(EXTRA_REQUEST_ID, ask.getRequestId()).putExtra(EXTRA_INDEX, index).putExtra(EXTRA_ACTION, action);
        Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
        int flags = ((!mutable || Build.VERSION.SDK_INT < 31) ? 67108864 : 33554432) | 134217728;
        Context context3 = app;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
        } else {
            context2 = context3;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context2, (ask.getRequestId() + "/" + index + "/" + action).hashCode(), intent, flags);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final PendingIntent openChat(PendingAsk ask) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("minis://session/" + ask.getSessionId())).addFlags(335544320);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        Context context = app;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context = null;
        }
        PendingIntent activity = PendingIntent.getActivity(context, ("open/" + ask.getRequestId()).hashCode(), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    private final void ensureChannel() {
        Context context = app;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            context = null;
        }
        NotificationManager manager = (NotificationManager) ContextCompat.getSystemService(context, NotificationManager.class);
        if (manager != null && manager.getNotificationChannel(CHANNEL_ID) == null) {
            Context context3 = app;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                context3 = null;
            }
            NotificationChannel $this$ensureChannel_u24lambda_u244 = new NotificationChannel(CHANNEL_ID, context3.getString(R.string.user_ask_notif_channel_name), 4);
            Context context4 = app;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            } else {
                context2 = context4;
            }
            $this$ensureChannel_u24lambda_u244.setDescription(context2.getString(R.string.user_ask_notif_channel_description));
            $this$ensureChannel_u24lambda_u244.setShowBadge(true);
            manager.createNotificationChannel($this$ensureChannel_u24lambda_u244);
        }
    }
}
