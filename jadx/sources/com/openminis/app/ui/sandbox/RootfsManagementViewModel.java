package com.openminis.app.ui.sandbox;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.openminis.app.sandbox.RootfsInstallState;
import com.openminis.app.sandbox.RootfsManager;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RootfsManagementViewModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/sandbox/RootfsManagementViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/ui/sandbox/RootfsManagementUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "backupDir", "Ljava/io/File;", "progressJob", "Lkotlinx/coroutines/Job;", "observeInstallProgress", "", "manager", "Lcom/openminis/app/sandbox/RootfsManager;", "refresh", "context", "Landroid/content/Context;", "install", "resetRootfs", "keepUserData", "", "restoreBackup", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsManagementViewModel extends ViewModel {
    public static final int $stable = 8;
    private File backupDir;
    private Job progressJob;
    private final MutableStateFlow<RootfsManagementUiState> _uiState = StateFlowKt.MutableStateFlow(new RootfsManagementUiState(false, false, null, null, false, 0, null, false, null, 511, null));
    private final StateFlow<RootfsManagementUiState> uiState = FlowKt.asStateFlow(this._uiState);

    public final StateFlow<RootfsManagementUiState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementViewModel$observeInstallProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.RootfsManagementViewModel$observeInstallProgress$1", f = "RootfsManagementViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class C19051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RootfsManager $manager;
        int label;
        final /* synthetic */ RootfsManagementViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19051(RootfsManager rootfsManager, RootfsManagementViewModel rootfsManagementViewModel, Continuation<? super C19051> continuation) {
            super(2, continuation);
            this.$manager = rootfsManager;
            this.this$0 = rootfsManagementViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19051(this.$manager, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<RootfsInstallState> installState = this.$manager.getInstallState();
                    final RootfsManagementViewModel rootfsManagementViewModel = this.this$0;
                    this.label = 1;
                    if (installState.collect(new FlowCollector() { // from class: com.openminis.app.ui.sandbox.RootfsManagementViewModel.observeInstallProgress.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((RootfsInstallState) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(RootfsInstallState state, Continuation<? super Unit> continuation) {
                            StringBuilder sbAppend;
                            if (!(state instanceof RootfsInstallState.Idle)) {
                                if (state instanceof RootfsInstallState.Preparing) {
                                    MutableStateFlow mutableStateFlow = rootfsManagementViewModel._uiState;
                                    RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) rootfsManagementViewModel._uiState.getValue();
                                    mutableStateFlow.setValue(rootfsManagementUiState.copy((229 & 1) != 0 ? rootfsManagementUiState.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState.statusMessage : "正在准备系统镜像…", (229 & 8) != 0 ? rootfsManagementUiState.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState.installProgress : Boxing.boxFloat(0.0f)));
                                } else if (state instanceof RootfsInstallState.Downloading) {
                                    MutableStateFlow mutableStateFlow2 = rootfsManagementViewModel._uiState;
                                    RootfsManagementUiState rootfsManagementUiState2 = (RootfsManagementUiState) rootfsManagementViewModel._uiState.getValue();
                                    if (((RootfsInstallState.Downloading) state).getProgress() >= 0.0f) {
                                        sbAppend = new StringBuilder().append("正在下载系统镜像（").append(((RootfsInstallState.Downloading) state).getSource()).append("）… ").append((int) (((RootfsInstallState.Downloading) state).getProgress() * 100)).append("%");
                                    } else {
                                        sbAppend = new StringBuilder().append("正在下载系统镜像（").append(((RootfsInstallState.Downloading) state).getSource()).append("）…");
                                    }
                                    mutableStateFlow2.setValue(rootfsManagementUiState2.copy((229 & 1) != 0 ? rootfsManagementUiState2.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState2.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState2.statusMessage : sbAppend.toString(), (229 & 8) != 0 ? rootfsManagementUiState2.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState2.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState2.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState2.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState2.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState2.installProgress : Boxing.boxFloat(RangesKt.coerceAtLeast(((RootfsInstallState.Downloading) state).getProgress(), 0.0f))));
                                } else if (state instanceof RootfsInstallState.Extracting) {
                                    MutableStateFlow mutableStateFlow3 = rootfsManagementViewModel._uiState;
                                    RootfsManagementUiState rootfsManagementUiState3 = (RootfsManagementUiState) rootfsManagementViewModel._uiState.getValue();
                                    mutableStateFlow3.setValue(rootfsManagementUiState3.copy((229 & 1) != 0 ? rootfsManagementUiState3.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState3.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState3.statusMessage : "正在解压系统镜像… " + ((int) (((RootfsInstallState.Extracting) state).getProgress() * 100)) + "%", (229 & 8) != 0 ? rootfsManagementUiState3.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState3.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState3.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState3.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState3.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState3.installProgress : Boxing.boxFloat(((RootfsInstallState.Extracting) state).getProgress())));
                                } else if (state instanceof RootfsInstallState.Finalizing) {
                                    MutableStateFlow mutableStateFlow4 = rootfsManagementViewModel._uiState;
                                    RootfsManagementUiState rootfsManagementUiState4 = (RootfsManagementUiState) rootfsManagementViewModel._uiState.getValue();
                                    mutableStateFlow4.setValue(rootfsManagementUiState4.copy((229 & 1) != 0 ? rootfsManagementUiState4.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState4.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState4.statusMessage : "即将完成…", (229 & 8) != 0 ? rootfsManagementUiState4.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState4.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState4.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState4.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState4.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState4.installProgress : Boxing.boxFloat(1.0f)));
                                } else if ((state instanceof RootfsInstallState.Installed) || (state instanceof RootfsInstallState.Failed)) {
                                    MutableStateFlow mutableStateFlow5 = rootfsManagementViewModel._uiState;
                                    RootfsManagementUiState rootfsManagementUiState5 = (RootfsManagementUiState) rootfsManagementViewModel._uiState.getValue();
                                    mutableStateFlow5.setValue(rootfsManagementUiState5.copy((229 & 1) != 0 ? rootfsManagementUiState5.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState5.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState5.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState5.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState5.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState5.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState5.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState5.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState5.installProgress : null));
                                    Job job = rootfsManagementViewModel.progressJob;
                                    if (job != null) {
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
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
            throw new KotlinNothingValueException();
        }
    }

    private final void observeInstallProgress(RootfsManager manager) {
        Job job = this.progressJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.progressJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19051(manager, this, null), 3, null);
    }

    public final void refresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RootfsManager manager = RootfsManager.INSTANCE.getInstance(context);
        MutableStateFlow<RootfsManagementUiState> mutableStateFlow = this._uiState;
        RootfsManagementUiState value = this._uiState.getValue();
        boolean zIsInstalled = manager.isInstalled();
        String absolutePath = manager.getRootfsDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        mutableStateFlow.setValue(value.copy((229 & 1) != 0 ? value.isInstalled : zIsInstalled, (229 & 2) != 0 ? value.isProcessing : false, (229 & 4) != 0 ? value.statusMessage : null, (229 & 8) != 0 ? value.resultMessage : null, (229 & 16) != 0 ? value.lastOperationSuccess : false, (229 & 32) != 0 ? value.rootfsSize : 0L, (229 & 64) != 0 ? value.rootfsPath : absolutePath, (229 & 128) != 0 ? value.hasBackup : false, (229 & 256) != 0 ? value.installProgress : null));
        if (manager.isInstalled()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19061(manager, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.RootfsManagementViewModel$refresh$1", f = "RootfsManagementViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class C19061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RootfsManager $manager;
        int label;
        final /* synthetic */ RootfsManagementViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19061(RootfsManager rootfsManager, RootfsManagementViewModel rootfsManagementViewModel, Continuation<? super C19061> continuation) {
            super(2, continuation);
            this.$manager = rootfsManager;
            this.this$0 = rootfsManagementViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19061(this.$manager, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v10, types: [kotlinx.coroutines.flow.MutableStateFlow] */
        /* JADX WARN: Type inference failed for: r15v12 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? r15;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        Object rootfsSize = this.$manager.getRootfsSize(this);
                        if (rootfsSize == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r15 = rootfsSize;
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        r15 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    long jLongValue = ((Number) r15).longValue();
                    obj = this.this$0._uiState;
                    RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) this.this$0._uiState.getValue();
                    obj.setValue(rootfsManagementUiState.copy((229 & 1) != 0 ? rootfsManagementUiState.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState.resultMessage : null, (229 & 16) != 0 ? rootfsManagementUiState.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState.rootfsSize : jLongValue, (229 & 64) != 0 ? rootfsManagementUiState.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState.installProgress : null));
                } catch (Exception e) {
                    obj = obj;
                }
            } catch (Exception e2) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MutableStateFlow<RootfsManagementUiState> mutableStateFlow = this._uiState;
        RootfsManagementUiState value = this._uiState.getValue();
        mutableStateFlow.setValue(value.copy((229 & 1) != 0 ? value.isInstalled : false, (229 & 2) != 0 ? value.isProcessing : true, (229 & 4) != 0 ? value.statusMessage : "Installing rootfs...", (229 & 8) != 0 ? value.resultMessage : null, (229 & 16) != 0 ? value.lastOperationSuccess : false, (229 & 32) != 0 ? value.rootfsSize : 0L, (229 & 64) != 0 ? value.rootfsPath : null, (229 & 128) != 0 ? value.hasBackup : false, (229 & 256) != 0 ? value.installProgress : Float.valueOf(0.0f)));
        RootfsManager manager = RootfsManager.INSTANCE.getInstance(context);
        observeInstallProgress(manager);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(manager, this, context, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementViewModel$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.RootfsManagementViewModel$install$1", f = "RootfsManagementViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ RootfsManager $manager;
        int label;
        final /* synthetic */ RootfsManagementViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RootfsManager rootfsManager, RootfsManagementViewModel rootfsManagementViewModel, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$manager = rootfsManager;
            this.this$0 = rootfsManagementViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$manager, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (this.$manager.installIfNeeded(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MutableStateFlow mutableStateFlow = this.this$0._uiState;
                RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) this.this$0._uiState.getValue();
                mutableStateFlow.setValue(rootfsManagementUiState.copy((229 & 1) != 0 ? rootfsManagementUiState.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState.resultMessage : "Rootfs installed successfully", (229 & 16) != 0 ? rootfsManagementUiState.lastOperationSuccess : true, (229 & 32) != 0 ? rootfsManagementUiState.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState.installProgress : null));
                this.this$0.refresh(this.$context);
            } catch (Exception e) {
                MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                RootfsManagementUiState rootfsManagementUiState2 = (RootfsManagementUiState) this.this$0._uiState.getValue();
                mutableStateFlow2.setValue(rootfsManagementUiState2.copy((229 & 1) != 0 ? rootfsManagementUiState2.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState2.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState2.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState2.resultMessage : "Installation failed: " + e.getMessage(), (229 & 16) != 0 ? rootfsManagementUiState2.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState2.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState2.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState2.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState2.installProgress : null));
            }
            return Unit.INSTANCE;
        }
    }

    public final void resetRootfs(Context context, boolean keepUserData) {
        Intrinsics.checkNotNullParameter(context, "context");
        MutableStateFlow<RootfsManagementUiState> mutableStateFlow = this._uiState;
        RootfsManagementUiState value = this._uiState.getValue();
        mutableStateFlow.setValue(value.copy((229 & 1) != 0 ? value.isInstalled : false, (229 & 2) != 0 ? value.isProcessing : true, (229 & 4) != 0 ? value.statusMessage : keepUserData ? "Backing up and resetting..." : "Resetting rootfs...", (229 & 8) != 0 ? value.resultMessage : null, (229 & 16) != 0 ? value.lastOperationSuccess : false, (229 & 32) != 0 ? value.rootfsSize : 0L, (229 & 64) != 0 ? value.rootfsPath : null, (229 & 128) != 0 ? value.hasBackup : false, (229 & 256) != 0 ? value.installProgress : Float.valueOf(0.0f)));
        RootfsManager manager = RootfsManager.INSTANCE.getInstance(context);
        observeInstallProgress(manager);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19071(manager, keepUserData, this, context, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementViewModel$resetRootfs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.RootfsManagementViewModel$resetRootfs$1", f = "RootfsManagementViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    static final class C19071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $keepUserData;
        final /* synthetic */ RootfsManager $manager;
        int label;
        final /* synthetic */ RootfsManagementViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19071(RootfsManager rootfsManager, boolean z, RootfsManagementViewModel rootfsManagementViewModel, Context context, Continuation<? super C19071> continuation) {
            super(2, continuation);
            this.$manager = rootfsManager;
            this.$keepUserData = z;
            this.this$0 = rootfsManagementViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19071(this.$manager, this.$keepUserData, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v10, types: [kotlinx.coroutines.flow.MutableStateFlow] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r4v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            Object $result3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r2 = this.label;
            try {
                switch (r2) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objReset = this.$manager.reset(this.$keepUserData, this);
                        if (objReset == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result3 = objReset;
                        break;
                    case 1:
                        $result3 = $result;
                        ResultKt.throwOnFailure($result3);
                        $result2 = $result3;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    File backup = (File) $result3;
                    this.this$0.backupDir = backup;
                    r2 = this.this$0._uiState;
                    RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) this.this$0._uiState.getValue();
                    r2.setValue(rootfsManagementUiState.copy((229 & 1) != 0 ? rootfsManagementUiState.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState.resultMessage : this.$keepUserData ? "Rootfs reset with backup created" : "Rootfs reset complete", (229 & 16) != 0 ? rootfsManagementUiState.lastOperationSuccess : true, (229 & 32) != 0 ? rootfsManagementUiState.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState.hasBackup : backup != null && backup.exists(), (229 & 256) != 0 ? rootfsManagementUiState.installProgress : null));
                    this.this$0.refresh(this.$context);
                } catch (Exception e) {
                    e = e;
                    r2 = $result2;
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    RootfsManagementUiState rootfsManagementUiState2 = (RootfsManagementUiState) this.this$0._uiState.getValue();
                    mutableStateFlow.setValue(rootfsManagementUiState2.copy((229 & 1) != 0 ? rootfsManagementUiState2.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState2.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState2.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState2.resultMessage : "Reset failed: " + e.getMessage(), (229 & 16) != 0 ? rootfsManagementUiState2.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState2.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState2.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState2.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState2.installProgress : null));
                }
            } catch (Exception e2) {
                e = e2;
            }
            return Unit.INSTANCE;
        }
    }

    public final void restoreBackup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File backup = this.backupDir;
        if (backup == null || !backup.exists()) {
            MutableStateFlow<RootfsManagementUiState> mutableStateFlow = this._uiState;
            RootfsManagementUiState value = this._uiState.getValue();
            mutableStateFlow.setValue(value.copy((229 & 1) != 0 ? value.isInstalled : false, (229 & 2) != 0 ? value.isProcessing : false, (229 & 4) != 0 ? value.statusMessage : null, (229 & 8) != 0 ? value.resultMessage : "No backup available", (229 & 16) != 0 ? value.lastOperationSuccess : false, (229 & 32) != 0 ? value.rootfsSize : 0L, (229 & 64) != 0 ? value.rootfsPath : null, (229 & 128) != 0 ? value.hasBackup : false, (229 & 256) != 0 ? value.installProgress : null));
        } else {
            MutableStateFlow<RootfsManagementUiState> mutableStateFlow2 = this._uiState;
            RootfsManagementUiState value2 = this._uiState.getValue();
            mutableStateFlow2.setValue(value2.copy((229 & 1) != 0 ? value2.isInstalled : false, (229 & 2) != 0 ? value2.isProcessing : true, (229 & 4) != 0 ? value2.statusMessage : "Restoring user data...", (229 & 8) != 0 ? value2.resultMessage : null, (229 & 16) != 0 ? value2.lastOperationSuccess : false, (229 & 32) != 0 ? value2.rootfsSize : 0L, (229 & 64) != 0 ? value2.rootfsPath : null, (229 & 128) != 0 ? value2.hasBackup : false, (229 & 256) != 0 ? value2.installProgress : null));
            RootfsManager manager = RootfsManager.INSTANCE.getInstance(context);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19081(manager, backup, this, context, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementViewModel$restoreBackup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.RootfsManagementViewModel$restoreBackup$1", f = "RootfsManagementViewModel.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class C19081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $backup;
        final /* synthetic */ Context $context;
        final /* synthetic */ RootfsManager $manager;
        int label;
        final /* synthetic */ RootfsManagementViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19081(RootfsManager rootfsManager, File file, RootfsManagementViewModel rootfsManagementViewModel, Context context, Continuation<? super C19081> continuation) {
            super(2, continuation);
            this.$manager = rootfsManager;
            this.$backup = file;
            this.this$0 = rootfsManagementViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19081(this.$manager, this.$backup, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (this.$manager.restoreUserData(this.$backup, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.this$0.backupDir = null;
                MutableStateFlow mutableStateFlow = this.this$0._uiState;
                RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) this.this$0._uiState.getValue();
                mutableStateFlow.setValue(rootfsManagementUiState.copy((229 & 1) != 0 ? rootfsManagementUiState.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState.resultMessage : "User data restored successfully", (229 & 16) != 0 ? rootfsManagementUiState.lastOperationSuccess : true, (229 & 32) != 0 ? rootfsManagementUiState.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState.installProgress : null));
                this.this$0.refresh(this.$context);
            } catch (Exception e) {
                MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                RootfsManagementUiState rootfsManagementUiState2 = (RootfsManagementUiState) this.this$0._uiState.getValue();
                mutableStateFlow2.setValue(rootfsManagementUiState2.copy((229 & 1) != 0 ? rootfsManagementUiState2.isInstalled : false, (229 & 2) != 0 ? rootfsManagementUiState2.isProcessing : false, (229 & 4) != 0 ? rootfsManagementUiState2.statusMessage : null, (229 & 8) != 0 ? rootfsManagementUiState2.resultMessage : "Restore failed: " + e.getMessage(), (229 & 16) != 0 ? rootfsManagementUiState2.lastOperationSuccess : false, (229 & 32) != 0 ? rootfsManagementUiState2.rootfsSize : 0L, (229 & 64) != 0 ? rootfsManagementUiState2.rootfsPath : null, (229 & 128) != 0 ? rootfsManagementUiState2.hasBackup : false, (229 & 256) != 0 ? rootfsManagementUiState2.installProgress : null));
            }
            return Unit.INSTANCE;
        }
    }
}
