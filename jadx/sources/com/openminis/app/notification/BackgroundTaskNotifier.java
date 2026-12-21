package com.openminis.app.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: BackgroundTaskNotifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J,\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0002J\u0006\u0010\u0019\u001a\u00020\u0010J\b\u0010\u001a\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/notification/BackgroundTaskNotifier;", "", "context", "Landroid/content/Context;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "backgroundSettings", "Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "isAppForeground", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/BackgroundSettingsRepository;Lkotlin/jvm/functions/Function0;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "notifyTaskCompleted", "", "sessionId", "", "outcome", "Lcom/openminis/app/notification/BackgroundTurnOutcome;", "postNotification", ChatSearchUnits.TITLE, ChatSearchUnits.BODY, "tag", "cancelAllCompletedNotifications", "ensureChannel", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackgroundTaskNotifier {
    public static final String CHANNEL_ID = "minis_task_completed";
    private static final String TAG = "TaskNotifier";
    private final BackgroundSettingsRepository backgroundSettings;
    private final ChatRepository chatRepository;
    private final Context context;
    private final Function0<Boolean> isAppForeground;
    private final CoroutineScope scope;
    public static final int $stable = 8;

    public BackgroundTaskNotifier(Context context, ChatRepository chatRepository, BackgroundSettingsRepository backgroundSettings, Function0<Boolean> isAppForeground) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(backgroundSettings, "backgroundSettings");
        Intrinsics.checkNotNullParameter(isAppForeground, "isAppForeground");
        this.context = context;
        this.chatRepository = chatRepository;
        this.backgroundSettings = backgroundSettings;
        this.isAppForeground = isAppForeground;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        ensureChannel();
    }

    public static /* synthetic */ void notifyTaskCompleted$default(BackgroundTaskNotifier backgroundTaskNotifier, String str, BackgroundTurnOutcome backgroundTurnOutcome, int i, Object obj) {
        if ((i & 2) != 0) {
            backgroundTurnOutcome = BackgroundTurnOutcome.COMPLETED;
        }
        backgroundTaskNotifier.notifyTaskCompleted(str, backgroundTurnOutcome);
    }

    public final void notifyTaskCompleted(String sessionId, BackgroundTurnOutcome outcome) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (this.backgroundSettings.getTaskNotificationsEnabled().getValue().booleanValue() && !this.isAppForeground.invoke().booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(sessionId, outcome, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.notification.BackgroundTaskNotifier$notifyTaskCompleted$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackgroundTaskNotifier.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.notification.BackgroundTaskNotifier$notifyTaskCompleted$1", f = "BackgroundTaskNotifier.kt", i = {1, 1}, l = {75, 122}, m = "invokeSuspend", n = {ChatSearchUnits.TITLE, ChatSearchUnits.BODY}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BackgroundTurnOutcome $outcome;
        final /* synthetic */ String $sessionId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.notification.BackgroundTaskNotifier$notifyTaskCompleted$1$WhenMappings */
        /* JADX INFO: compiled from: BackgroundTaskNotifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BackgroundTurnOutcome.values().length];
                try {
                    iArr[BackgroundTurnOutcome.FAILED.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[BackgroundTurnOutcome.INTERRUPTED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[BackgroundTurnOutcome.COMPLETED.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, BackgroundTurnOutcome backgroundTurnOutcome, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$outcome = backgroundTurnOutcome;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackgroundTaskNotifier.this.new AnonymousClass1(this.$sessionId, this.$outcome, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0053  */
        /* JADX WARN: Code duplicated, block: B:24:0x0056 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x007a  */
        /* JADX WARN: Code duplicated, block: B:38:0x0096 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00b9 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ca A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00ee A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:49:0x013e, B:17:0x0046, B:19:0x004b, B:24:0x0056, B:28:0x007d, B:30:0x0083, B:39:0x00a7, B:40:0x00b2, B:41:0x00b5, B:50:0x014e, B:51:0x0151, B:42:0x00b9, B:45:0x0111, B:43:0x00ca, B:44:0x00ee, B:38:0x0096), top: B:57:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x013a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x013b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ChatSessionEntity session;
            boolean z;
            String it;
            String rawTitle;
            Pair pair;
            String title;
            String body;
            Object objTaskIdOpeningTurn;
            String body2;
            String body3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z2 = true;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object session2 = BackgroundTaskNotifier.this.chatRepository.getSession(this.$sessionId, this);
                        if (session2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = session2;
                        try {
                            session = (ChatSessionEntity) $result;
                            if (session == null && session.isChild()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                AppLogger.INSTANCE.info(BackgroundTaskNotifier.TAG, "skipping completion notification for sub agent session " + StringsKt.take(this.$sessionId, 8));
                                return Unit.INSTANCE;
                            }
                            if (session != null || (it = session.getTitle()) == null) {
                                it = BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_default_title);
                                Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                            } else {
                                if (StringsKt.isBlank(it)) {
                                    z2 = false;
                                }
                                if (!z2) {
                                    it = null;
                                }
                                if (it == null) {
                                    it = BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_default_title);
                                    Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                                }
                            }
                            rawTitle = it;
                            switch (WhenMappings.$EnumSwitchMapping$0[this.$outcome.ordinal()]) {
                                case 1:
                                    pair = TuplesKt.to("❌ " + rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_failed_body));
                                    break;
                                case 2:
                                    pair = TuplesKt.to("⏸ " + rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_paused_body));
                                    break;
                                case 3:
                                    pair = TuplesKt.to(rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_body));
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            title = (String) pair.component1();
                            body = (String) pair.component2();
                            this.L$0 = title;
                            this.L$1 = body;
                            this.label = 2;
                            objTaskIdOpeningTurn = ScheduledRunNotification.INSTANCE.taskIdOpeningTurn(new BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1(BackgroundTaskNotifier.this, this.$sessionId, null), this);
                            if (objTaskIdOpeningTurn == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            body2 = body;
                            body3 = title;
                            $result = objTaskIdOpeningTurn;
                            String taskId = (String) $result;
                            BackgroundTaskNotifier.this.postNotification(this.$sessionId, body3, body2, ScheduledRunNotification.INSTANCE.tag(taskId));
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            t = th;
                            $result = $result;
                            AppLogger.INSTANCE.warning(BackgroundTaskNotifier.TAG, "notifyTaskCompleted failed: " + t.getMessage());
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        session = (ChatSessionEntity) $result;
                        if (session == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            AppLogger.INSTANCE.info(BackgroundTaskNotifier.TAG, "skipping completion notification for sub agent session " + StringsKt.take(this.$sessionId, 8));
                            return Unit.INSTANCE;
                        }
                        if (session != null) {
                            it = BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_default_title);
                            Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                        } else {
                            it = BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_default_title);
                            Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                        }
                        rawTitle = it;
                        switch (WhenMappings.$EnumSwitchMapping$0[this.$outcome.ordinal()]) {
                            case 1:
                                pair = TuplesKt.to("❌ " + rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_failed_body));
                                break;
                            case 2:
                                pair = TuplesKt.to("⏸ " + rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_paused_body));
                                break;
                            case 3:
                                pair = TuplesKt.to(rawTitle, BackgroundTaskNotifier.this.context.getString(R.string.notif_task_completed_body));
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        title = (String) pair.component1();
                        body = (String) pair.component2();
                        this.L$0 = title;
                        this.L$1 = body;
                        this.label = 2;
                        objTaskIdOpeningTurn = ScheduledRunNotification.INSTANCE.taskIdOpeningTurn(new BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1(BackgroundTaskNotifier.this, this.$sessionId, null), this);
                        if (objTaskIdOpeningTurn == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        body2 = body;
                        body3 = title;
                        $result = objTaskIdOpeningTurn;
                        String taskId2 = (String) $result;
                        BackgroundTaskNotifier.this.postNotification(this.$sessionId, body3, body2, ScheduledRunNotification.INSTANCE.tag(taskId2));
                        return Unit.INSTANCE;
                    case 2:
                        body2 = (String) this.L$1;
                        String title2 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        body3 = title2;
                        String taskId3 = (String) $result;
                        BackgroundTaskNotifier.this.postNotification(this.$sessionId, body3, body2, ScheduledRunNotification.INSTANCE.tag(taskId3));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                t = th2;
            }
        }
    }

    static /* synthetic */ void postNotification$default(BackgroundTaskNotifier backgroundTaskNotifier, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        backgroundTaskNotifier.postNotification(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postNotification(String sessionId, String title, String body, String tag) {
        NotificationManagerCompat nm = NotificationManagerCompat.from(this.context);
        Intrinsics.checkNotNullExpressionValue(nm, "from(...)");
        if (Build.VERSION.SDK_INT >= 33 && !nm.areNotificationsEnabled()) {
            return;
        }
        Uri deepLink = Uri.parse("minis://session/" + sessionId);
        Intent launchIntent = new Intent("android.intent.action.VIEW", deepLink);
        launchIntent.addFlags(335544320);
        PendingIntent pendingIntent = PendingIntent.getActivity(this.context, sessionId.hashCode(), launchIntent, 201326592);
        Notification notification = new NotificationCompat.Builder(this.context, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle(title).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(pendingIntent).setAutoCancel(true).setPriority(0).setCategory(NotificationCompat.CATEGORY_MESSAGE).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            nm.notify(tag, sessionId.hashCode(), notification);
        } catch (SecurityException e) {
            AppLogger.INSTANCE.info(TAG, "notify denied (POST_NOTIFICATIONS not granted)");
        }
    }

    public final void cancelAllCompletedNotifications() {
        NotificationManager nm = (NotificationManager) ContextCompat.getSystemService(this.context, NotificationManager.class);
        if (nm == null) {
            return;
        }
        try {
            StatusBarNotification[] active = nm.getActiveNotifications();
            if (active == null) {
                return;
            }
            for (StatusBarNotification sb : active) {
                Notification notification = sb.getNotification();
                if (Intrinsics.areEqual(notification != null ? notification.getChannelId() : null, CHANNEL_ID)) {
                    nm.cancel(sb.getTag(), sb.getId());
                }
            }
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "cancelAllCompletedNotifications failed: " + t.getMessage());
        }
    }

    private final void ensureChannel() {
        NotificationManager manager = (NotificationManager) ContextCompat.getSystemService(this.context, NotificationManager.class);
        if (manager != null && manager.getNotificationChannel(CHANNEL_ID) == null) {
            NotificationChannel $this$ensureChannel_u24lambda_u241 = new NotificationChannel(CHANNEL_ID, this.context.getString(R.string.notif_task_completed_channel_name), 3);
            $this$ensureChannel_u24lambda_u241.setDescription(this.context.getString(R.string.notif_task_completed_channel_description));
            $this$ensureChannel_u24lambda_u241.setShowBadge(true);
            manager.createNotificationChannel($this$ensureChannel_u24lambda_u241);
        }
    }
}
