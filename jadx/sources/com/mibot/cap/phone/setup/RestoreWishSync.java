package com.mibot.cap.phone.setup;

import android.util.Log;
import com.mibot.cap.phone.shell.HelperHub;
import com.mibot.capsule.CapsuleMode;
import com.mibot.core.shell.A11yObservation;
import com.mibot.core.shell.RecoveryConsent;
import com.mibot.core.shell.RestoreWish;
import com.mibot.core.shell.RestoreWishSender;
import com.mibot.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: RestoreWishSync.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/phone/setup/RestoreWishSync;", "", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "capsuleMode", "Lkotlinx/coroutines/flow/Flow;", "Lcom/mibot/capsule/CapsuleMode;", "taskRunning", "", "consent", "Lcom/mibot/core/shell/RecoveryConsent;", "accessibility", "Lcom/mibot/core/shell/A11yObservation;", "quit", "<init>", "(Lcom/mibot/cap/phone/shell/HelperHub;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sender", "Lcom/mibot/core/shell/RestoreWishSender;", "Lcom/mibot/shell/IMikaShell;", RootControl.KEY_START, "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestoreWishSync {

    @Deprecated
    public static final long OFF_SETTLE_MS = 3000;

    @Deprecated
    public static final String TAG = "MikaRestoreWish";
    private final Flow<A11yObservation> accessibility;
    private final Flow<CapsuleMode> capsuleMode;
    private final Flow<RecoveryConsent> consent;
    private final HelperHub hub;
    private final Flow<Boolean> quit;
    private final CoroutineScope scope;
    private final RestoreWishSender<IMikaShell> sender;
    private final Flow<Boolean> taskRunning;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RestoreWishSync(HelperHub hub, Flow<? extends CapsuleMode> capsuleMode, Flow<Boolean> taskRunning, Flow<RecoveryConsent> consent, Flow<A11yObservation> accessibility, Flow<Boolean> quit) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(capsuleMode, "capsuleMode");
        Intrinsics.checkNotNullParameter(taskRunning, "taskRunning");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(quit, "quit");
        this.hub = hub;
        this.capsuleMode = capsuleMode;
        this.taskRunning = taskRunning;
        this.consent = consent;
        this.accessibility = accessibility;
        this.quit = quit;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.sender = new RestoreWishSender<>(new Function2() { // from class: com.mibot.cap.phone.setup.RestoreWishSync$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(RestoreWishSync.sender$lambda$2(this.f$0, (IMikaShell) obj, (RestoreWish) obj2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sender$lambda$2(RestoreWishSync this$0, IMikaShell shell, RestoreWish wish) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(wish, "wish");
        try {
            Result.Companion companion = Result.INSTANCE;
            shell.setRestoreWish(wish.getFlags());
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "cannot hand the restore wish to the helper", it);
        }
        return Result.m13182isSuccessimpl(objM13175constructorimpl);
    }

    public final void start() {
        Ref.ObjectRef lastOn = new Ref.ObjectRef();
        final Flow<A11yObservation> flow = this.accessibility;
        Flow $this$map$iv = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.mibot.cap.phone.setup.RestoreWishSync$start$$inlined$map$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RestoreWishSync$start$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RestoreWishSync$start$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.setup.RestoreWishSync$start$$inlined$map$1$2", f = "RestoreWishSync.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                            A11yObservation it = (A11yObservation) value;
                            Boolean boolBoxBoolean = Boxing.boxBoolean(it.getEnabled());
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
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        Flow accessibilityOn = FlowKt.mapLatest($this$map$iv, new RestoreWishSync$start$accessibilityOn$2(lastOn, null));
        Flow wishes = FlowKt.distinctUntilChanged(FlowKt.combine(this.capsuleMode, this.taskRunning, this.consent, accessibilityOn, this.quit, new RestoreWishSync$start$wishes$1(null)));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(wishes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RestoreWishSync$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: RestoreWishSync.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.RestoreWishSync$start$1", f = "RestoreWishSync.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<RestoreWish> $wishes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Flow<RestoreWish> flow, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$wishes = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RestoreWishSync.this.new AnonymousClass1(this.$wishes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RestoreWishSync$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: RestoreWishSync.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3<IMikaShell, RestoreWish, Continuation<? super Pair<? extends IMikaShell, ? extends RestoreWish>>, Object>, SuspendFunction {
            public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

            AnonymousClass3() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(IMikaShell p0, RestoreWish p1, Continuation<? super Pair<? extends IMikaShell, RestoreWish>> continuation) {
                return AnonymousClass1.invokeSuspend$lambda$0(p0, p1, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(IMikaShell iMikaShell, RestoreWish restoreWish, Continuation<? super Pair<? extends IMikaShell, ? extends RestoreWish>> continuation) {
                return invoke2(iMikaShell, restoreWish, (Continuation<? super Pair<? extends IMikaShell, RestoreWish>>) continuation);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$lambda$0(IMikaShell p0, RestoreWish p1, Continuation $completion) {
            return new Pair(p0, p1);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowCombine = FlowKt.combine(RestoreWishSync.this.hub.getShell(), this.$wishes, AnonymousClass3.INSTANCE);
                    final RestoreWishSync restoreWishSync = RestoreWishSync.this;
                    this.label = 1;
                    if (flowCombine.collect(new FlowCollector() { // from class: com.mibot.cap.phone.setup.RestoreWishSync.start.1.4
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Pair<? extends IMikaShell, RestoreWish>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Pair<? extends IMikaShell, RestoreWish> pair, Continuation<? super Unit> continuation) {
                            IMikaShell shell = pair.component1();
                            RestoreWish wish = pair.component2();
                            restoreWishSync.sender.update(shell, wish);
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

    /* JADX INFO: compiled from: RestoreWishSync.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/setup/RestoreWishSync$Companion;", "", "<init>", "()V", "TAG", "", "OFF_SETTLE_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
