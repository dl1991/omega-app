package com.omegabot.ui;

import android.content.Context;
import com.mibot.cap.phone.setup.BuiltinShellManager;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.omegabot.diag.OmegaDiagLog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\u0012J\u0006\u0010\u0013\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", RootControl.KEY_START, "", "ctx", "Landroid/content/Context;", "done", "Lkotlin/Function1;", "clear", "State", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaHelperLauncher {
    public static final OmegaHelperLauncher INSTANCE = new OmegaHelperLauncher();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private static final MutableStateFlow<State> _state = StateFlowKt.MutableStateFlow(State.Idle.INSTANCE);
    private static final StateFlow<State> state = _state;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher$State;", "", "<init>", "()V", "Idle", "Starting", "Ok", "Failed", "Lcom/omegabot/ui/OmegaHelperLauncher$State$Failed;", "Lcom/omegabot/ui/OmegaHelperLauncher$State$Idle;", "Lcom/omegabot/ui/OmegaHelperLauncher$State$Ok;", "Lcom/omegabot/ui/OmegaHelperLauncher$State$Starting;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class State {
        public static final int $stable = 0;

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OmegaSetupScreens.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher$State$Idle;", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Idle extends State {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            private Idle() {
                super(null);
            }
        }

        private State() {
        }

        /* JADX INFO: compiled from: OmegaSetupScreens.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher$State$Starting;", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Starting extends State {
            public static final int $stable = 0;
            public static final Starting INSTANCE = new Starting();

            private Starting() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: OmegaSetupScreens.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher$State$Ok;", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok extends State {
            public static final int $stable = 0;
            public static final Ok INSTANCE = new Ok();

            private Ok() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: OmegaSetupScreens.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/omegabot/ui/OmegaHelperLauncher$State$Failed;", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends State {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.reason;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Failed copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failed(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    private OmegaHelperLauncher() {
    }

    public final StateFlow<State> getState() {
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void start$default(OmegaHelperLauncher omegaHelperLauncher, Context context, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.omegabot.ui.OmegaHelperLauncher$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OmegaHelperLauncher.start$lambda$0((OmegaHelperLauncher.State) obj2);
                }
            };
        }
        omegaHelperLauncher.start(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(State it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void start(Context ctx, Function1<? super State, Unit> done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(done, "done");
        if (Intrinsics.areEqual(_state.getValue(), State.Starting.INSTANCE)) {
            return;
        }
        _state.setValue(State.Starting.INSTANCE);
        Context app = ctx.getApplicationContext();
        OmegaDiagLog omegaDiagLog = OmegaDiagLog.INSTANCE;
        Intrinsics.checkNotNull(app);
        omegaDiagLog.init(app);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(done, app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaHelperLauncher$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.ui.OmegaHelperLauncher$start$2", f = "OmegaSetupScreens.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ Function1<State, Unit> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super State, Unit> function1, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$done = function1;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$done, this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BuiltinShellManager.HelperLaunchResult helperLaunchResult;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        Object objWithTimeout = TimeoutKt.withTimeout(15000L, new OmegaHelperLauncher$start$2$r$1(this.$app, null), this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objWithTimeout;
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    obj = (BuiltinShellManager.HelperLaunchResult) obj2;
                    helperLaunchResult = obj;
                } catch (TimeoutCancellationException e) {
                    obj = obj;
                    helperLaunchResult = new BuiltinShellManager.HelperLaunchResult(false, "15 秒内没有完成，已放弃这次启动。可在 设置 → 诊断日志 导出详情", "ui_timeout");
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    helperLaunchResult = new BuiltinShellManager.HelperLaunchResult(false, StringsKt.trim((CharSequence) ("启动出错：" + simpleName + StringUtils.SPACE + message)).toString(), "exception");
                }
            } catch (TimeoutCancellationException e3) {
            } catch (CancellationException e4) {
                throw e4;
            } catch (Throwable th2) {
                th = th2;
            }
            if (!helperLaunchResult.getOk()) {
                OmegaDiagLog.INSTANCE.log("helper-ui", "result stage=" + helperLaunchResult.getStage() + " reason=" + helperLaunchResult.getReason());
            }
            State failed = helperLaunchResult.getOk() ? State.Ok.INSTANCE : new State.Failed(helperLaunchResult.getReason());
            OmegaHelperLauncher._state.setValue(failed);
            this.$done.invoke(failed);
            return Unit.INSTANCE;
        }
    }

    public final void clear() {
        if (Intrinsics.areEqual(_state.getValue(), State.Starting.INSTANCE)) {
            return;
        }
        _state.setValue(State.Idle.INSTANCE);
    }
}
