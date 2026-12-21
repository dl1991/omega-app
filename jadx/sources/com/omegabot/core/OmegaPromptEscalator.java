package com.omegabot.core;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.MainActivity;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.config.confirm.ConfigConfirmationGate;
import com.openminis.app.config.confirm.PendingConfigChange;
import com.openminis.app.mibot.vault.VaultConfirmBus;
import com.openminis.app.offload.OffloadPermissionManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaPromptEscalator.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/omegabot/core/OmegaPromptEscalator;", "", "<init>", "()V", "EXTRA_PROMPT", "", "CHANNEL", "NOTIF_ID", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "", "_pending", "Lkotlinx/coroutines/flow/MutableStateFlow;", "pending", "Lkotlinx/coroutines/flow/StateFlow;", "getPending", "()Lkotlinx/coroutines/flow/StateFlow;", RootControl.KEY_START, "", "ctx", "Landroid/content/Context;", "launchIntent", "Landroid/content/Intent;", "escalate", "label", "ensureChannel", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class OmegaPromptEscalator {
    private static final String CHANNEL = "omega_verify";
    public static final String EXTRA_PROMPT = "omega_prompt";
    private static final int NOTIF_ID = 3690;
    private static volatile boolean started;
    public static final OmegaPromptEscalator INSTANCE = new OmegaPromptEscalator();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private static final MutableStateFlow<String> _pending = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> pending = FlowKt.asStateFlow(_pending);
    public static final int $stable = 8;

    private OmegaPromptEscalator() {
    }

    public final StateFlow<String> getPending() {
        return pending;
    }

    public final void start(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (started) {
            return;
        }
        started = true;
        Context app = ctx.getApplicationContext();
        Intrinsics.checkNotNull(app);
        ensureChannel(app);
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(app, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPromptEscalator$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPromptEscalator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPromptEscalator$start$1", f = "OmegaPromptEscalator.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$app, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(OffloadPermissionManager.INSTANCE.getPendingRequest(), OffloadPermissionManager.INSTANCE.getPendingAndroidPermission(), OffloadPermissionManager.INSTANCE.getPendingSettingsGate(), VaultConfirmBus.INSTANCE.getPending(), ConfigConfirmationGate.INSTANCE.getPending(), new C00021(null)));
                    final Context context = this.$app;
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.omegabot.core.OmegaPromptEscalator.start.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((String) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(String label, Continuation<? super Unit> continuation) {
                            OmegaPromptEscalator._pending.setValue(label);
                            if (label == null) {
                                NotificationManagerCompat.from(context).cancel(OmegaPromptEscalator.NOTIF_ID);
                            } else {
                                MinisApp minisApp = context;
                                MinisApp minisApp2 = minisApp instanceof MinisApp ? minisApp : null;
                                boolean z = false;
                                if (minisApp2 != null && minisApp2.isAppForeground()) {
                                    z = true;
                                }
                                if (!z) {
                                    OmegaPromptEscalator omegaPromptEscalator = OmegaPromptEscalator.INSTANCE;
                                    Context context2 = context;
                                    Intrinsics.checkNotNull(context2);
                                    omegaPromptEscalator.escalate(context2, label);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.omegabot.core.OmegaPromptEscalator$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OmegaPromptEscalator.kt */
        @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\n"}, d2 = {"<anonymous>", "", "tool", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionRequest;", "android", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionRequest;", "gate", "Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateRequest;", "vault", "Lcom/openminis/app/mibot/vault/VaultConfirmBus$Request;", "config", "Lcom/openminis/app/config/confirm/PendingConfigChange;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        @DebugMetadata(c = "com.omegabot.core.OmegaPromptEscalator$start$1$1", f = "OmegaPromptEscalator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00021 extends SuspendLambda implements Function6<OffloadPermissionManager.PermissionRequest, OffloadPermissionManager.AndroidPermissionRequest, OffloadPermissionManager.SettingsGateRequest, VaultConfirmBus.Request, PendingConfigChange, Continuation<? super String>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            /* synthetic */ Object L$3;
            /* synthetic */ Object L$4;
            int label;

            C00021(Continuation<? super C00021> continuation) {
                super(6, continuation);
            }

            public final Object invoke(OffloadPermissionManager.PermissionRequest permissionRequest, OffloadPermissionManager.AndroidPermissionRequest androidPermissionRequest, OffloadPermissionManager.SettingsGateRequest settingsGateRequest, VaultConfirmBus.Request request, PendingConfigChange pendingConfigChange, Continuation<? super String> continuation) {
                C00021 c00021 = new C00021(continuation);
                c00021.L$0 = permissionRequest;
                c00021.L$1 = androidPermissionRequest;
                c00021.L$2 = settingsGateRequest;
                c00021.L$3 = request;
                c00021.L$4 = pendingConfigChange;
                return c00021.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        OffloadPermissionManager.PermissionRequest tool = (OffloadPermissionManager.PermissionRequest) this.L$0;
                        OffloadPermissionManager.AndroidPermissionRequest android = (OffloadPermissionManager.AndroidPermissionRequest) this.L$1;
                        OffloadPermissionManager.SettingsGateRequest gate = (OffloadPermissionManager.SettingsGateRequest) this.L$2;
                        VaultConfirmBus.Request vault = (VaultConfirmBus.Request) this.L$3;
                        PendingConfigChange config = (PendingConfigChange) this.L$4;
                        if (tool != null) {
                            return "允许 Omega 使用「" + tool.getToolTitle() + "」？";
                        }
                        if (android != null) {
                            return "Omega 需要一项系统权限";
                        }
                        if (gate != null) {
                            return gate.getTitle();
                        }
                        if (vault != null) {
                            return vault.getTitle();
                        }
                        if (config == null) {
                            return null;
                        }
                        String it = config.getCaption();
                        if (it != null) {
                            String str = !StringsKt.isBlank(it) ? it : null;
                            if (str != null) {
                                return str;
                            }
                        }
                        return "确认设置变更";
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    private final Intent launchIntent(Context ctx) {
        Intent $this$launchIntent_u24lambda_u240 = new Intent(ctx, (Class<?>) MainActivity.class);
        $this$launchIntent_u24lambda_u240.addFlags(805437440);
        $this$launchIntent_u24lambda_u240.putExtra(EXTRA_PROMPT, true);
        return $this$launchIntent_u24lambda_u240;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void escalate(Context ctx, String label) {
        Object obj;
        Object obj2;
        OmegaDiagLog.INSTANCE.init(ctx);
        boolean canOverlay = Settings.canDrawOverlays(ctx);
        try {
            Result.Companion companion = Result.Companion;
            OmegaPromptEscalator $this$escalate_u24lambda_u241 = this;
            ctx.startActivity($this$escalate_u24lambda_u241.launchIntent(ctx));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            OmegaDiagLog.INSTANCE.log("prompt", "bring-to-front failed: " + it.getMessage());
        }
        OmegaDiagLog.INSTANCE.log("prompt", "escalate '" + label + "' overlay=" + canOverlay);
        PendingIntent pi = PendingIntent.getActivity(ctx, NOTIF_ID, launchIntent(ctx), 201326592);
        Notification n = new NotificationCompat.Builder(ctx, CHANNEL).setColor(-6587409).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle("Omega 需要你确认").setContentText(label).setStyle(new NotificationCompat.BigTextStyle().bigText(label + "\n点这里回到 Omega 处理，任务正在等你。")).setPriority(2).setCategory("call").setVisibility(1).setAutoCancel(true).setOngoing(true).setContentIntent(pi).setFullScreenIntent(pi, true).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        try {
            Result.Companion companion3 = Result.Companion;
            OmegaPromptEscalator omegaPromptEscalator = this;
            NotificationManagerCompat.from(ctx).notify(NOTIF_ID, n);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable it2 = Result.exceptionOrNull-impl(obj2);
        if (it2 != null) {
            OmegaDiagLog.INSTANCE.log("prompt", "notify failed: " + it2.getMessage());
        }
    }

    private final void ensureChannel(Context ctx) {
        NotificationManager nm = (NotificationManager) ctx.getSystemService(NotificationManager.class);
        if (nm != null && nm.getNotificationChannel(CHANNEL) == null) {
            NotificationChannel $this$ensureChannel_u24lambda_u245 = new NotificationChannel(CHANNEL, "需要你确认", 4);
            $this$ensureChannel_u24lambda_u245.setDescription("Omega 执行任务时需要你确认权限或操作");
            $this$ensureChannel_u24lambda_u245.setLockscreenVisibility(1);
            $this$ensureChannel_u24lambda_u245.enableVibration(true);
            nm.createNotificationChannel($this$ensureChannel_u24lambda_u245);
        }
    }
}
