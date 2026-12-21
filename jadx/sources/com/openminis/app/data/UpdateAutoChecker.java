package com.openminis.app.data;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.HandlerStub;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: UpdateAutoChecker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/UpdateAutoChecker;", "", "<init>", "()V", "TAG", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "installed", "", "install", "", "context", "Landroid/content/Context;", "maybeCheck", HelperHandoff.KEY_REASON, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateAutoChecker {
    private static final String TAG = "UpdateAuto";
    private static volatile boolean installed;
    public static final UpdateAutoChecker INSTANCE = new UpdateAutoChecker();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    private UpdateAutoChecker() {
    }

    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (installed) {
            return;
        }
        installed = true;
        final Context app = context.getApplicationContext();
        UpdateStateStore updateStateStore = UpdateStateStore.INSTANCE;
        Intrinsics.checkNotNull(app);
        updateStateStore.init(app);
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.openminis.app.data.UpdateAutoChecker.install.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStart(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                UpdateAutoChecker updateAutoChecker = UpdateAutoChecker.INSTANCE;
                Context context2 = app;
                Intrinsics.checkNotNull(context2);
                updateAutoChecker.maybeCheck(context2, "foreground");
            }
        });
    }

    public final void maybeCheck(Context context, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Context app = context.getApplicationContext();
        UpdateStateStore updateStateStore = UpdateStateStore.INSTANCE;
        Intrinsics.checkNotNull(app);
        updateStateStore.init(app);
        UpdatePolicy.AutoDecision decision = UpdatePolicy.INSTANCE.autoDecision(System.currentTimeMillis(), UpdateStateStore.INSTANCE.throttleState(app), UpdateStateStore.INSTANCE.getChannel().getValue(), 11, true, UpdateStateStore.INSTANCE.getAutoEnabled().getValue().booleanValue(), UpdateChecker.INSTANCE.isChecking());
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] auto reason=" + reason + " decision=" + decision + " channel=" + UpdateStateStore.INSTANCE.getChannel().getValue().getId());
        if (decision == UpdatePolicy.AutoDecision.CHECK || decision == UpdatePolicy.AutoDecision.INVALIDATE_AND_CHECK) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C15031(app, reason, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.UpdateAutoChecker$maybeCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateAutoChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.UpdateAutoChecker$maybeCheck$1", f = "UpdateAutoChecker.kt", i = {}, l = {HandlerStub.EXIT_UNAVAILABLE}, m = "invokeSuspend", n = {}, s = {})
    static final class C15031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15031(Context context, String str, Continuation<? super C15031> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15031(this.$app, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    String str = this.$reason;
                    this.label = 1;
                    if (updateChecker.check(context, "auto-" + str, this) == coroutine_suspended) {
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
}
