package com.mibot.cap.phone.setup;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.core.shell.BuiltinShellControl;
import com.mibot.core.shell.BuiltinShellStatus;
import com.mibot.core.shell.PairingAttempt;
import com.mibot.core.shell.PairingDiscovery;
import com.mibot.core.shell.PairingScreen;
import com.mibot.core.shell.PairingScreenReading;
import com.mibot.core.shell.PhoneSetupFlow;
import com.openminis.app.ui.navigation.Routes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PairingCodeReader.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingCodeReader;", "", "<init>", "()V", "SETTLE_MS", "", "MAX_NODES", "", "TAG", "", "run", "", "context", "Landroid/content/Context;", "control", "Lcom/mibot/core/shell/BuiltinShellControl;", "coordinator", "Lcom/mibot/cap/phone/setup/PairingCoordinator;", "(Landroid/content/Context;Lcom/mibot/core/shell/BuiltinShellControl;Lcom/mibot/cap/phone/setup/PairingCoordinator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readings", "", "Lcom/mibot/core/shell/PairingScreenReading;", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", Routes.SETTINGS, "texts", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCodeReader {
    public static final int $stable = 0;
    public static final PairingCodeReader INSTANCE = new PairingCodeReader();
    private static final int MAX_NODES = 400;
    private static final long SETTLE_MS = 300;
    private static final String TAG = "MikaPairing";

    private PairingCodeReader() {
    }

    public final Object run(Context context, BuiltinShellControl control, PairingCoordinator coordinator, Continuation<? super Unit> continuation) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        String settings = systemPickers.settingsPackage(packageManager);
        if (settings == null) {
            Log.w("MikaPairing", "no system settings app found; not reading the code");
            return Unit.INSTANCE;
        }
        Set tried = new LinkedHashSet();
        Ref.ObjectRef last = new Ref.ObjectRef();
        Object objCollectLatest = FlowKt.collectLatest(ScreenAccessibility.INSTANCE.getInstance(), new AnonymousClass2(settings, control, coordinator, last, tried, null), continuation);
        return objCollectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCodeReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCodeReader$run$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ScreenAccessibility, Continuation<? super Unit>, Object> {
        final /* synthetic */ BuiltinShellControl $control;
        final /* synthetic */ PairingCoordinator $coordinator;
        final /* synthetic */ Ref.ObjectRef<String> $last;
        final /* synthetic */ String $settings;
        final /* synthetic */ Set<String> $tried;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, BuiltinShellControl builtinShellControl, PairingCoordinator pairingCoordinator, Ref.ObjectRef<String> objectRef, Set<String> set, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$settings = str;
            this.$control = builtinShellControl;
            this.$coordinator = pairingCoordinator;
            this.$last = objectRef;
            this.$tried = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$settings, this.$control, this.$coordinator, this.$last, this.$tried, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(screenAccessibility, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenAccessibility service = (ScreenAccessibility) this.L$0;
                    if (service == null) {
                        Log.i("MikaPairing", "accessibility not running; the code goes through the notification");
                        return Unit.INSTANCE;
                    }
                    Log.i("MikaPairing", "reading the pairing window of " + this.$settings);
                    final Flow<AccessibilityEvent> flowEventsFor = service.eventsFor(0);
                    final String str = this.$settings;
                    final Flow<AccessibilityEvent> flow = new Flow<AccessibilityEvent>() { // from class: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1

                        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ String $settings$inlined;
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                Object L$1;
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

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.$this_unsafeFlow = flowCollector;
                                this.$settings$inlined = str;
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
                                        FlowCollector $this$filter_u24lambda_u240 = this.$this_unsafeFlow;
                                        AccessibilityEvent it = (AccessibilityEvent) value;
                                        CharSequence packageName = it.getPackageName();
                                        if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$settings$inlined)) {
                                            anonymousClass1.label = 1;
                                            if ($this$filter_u24lambda_u240.emit(value, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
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
                        public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation $completion) {
                            Object objCollect = flowEventsFor.collect(new AnonymousClass2(flowCollector, str), $completion);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (FlowKt.conflate(FlowKt.onStart(new Flow<Unit>() { // from class: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                                        Unit unit = Unit.INSTANCE;
                                        anonymousClass1.label = 1;
                                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
                        public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                            Object objCollect = flow.collect(new AnonymousClass2(flowCollector), $completion);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    }, new AnonymousClass3(null))).collect(new AnonymousClass4(this.$control, this.$coordinator, service, this.$settings, this.$last, this.$tried), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: PairingCodeReader.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCodeReader$run$2$3", f = "PairingCodeReader.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$onStart = (FlowCollector) this.L$0;
                        this.label = 1;
                        if ($this$onStart.emit(Unit.INSTANCE, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCodeReader$run$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: PairingCodeReader.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4<T> implements FlowCollector {
            final /* synthetic */ BuiltinShellControl $control;
            final /* synthetic */ PairingCoordinator $coordinator;
            final /* synthetic */ Ref.ObjectRef<String> $last;
            final /* synthetic */ ScreenAccessibility $service;
            final /* synthetic */ String $settings;
            final /* synthetic */ Set<String> $tried;

            AnonymousClass4(BuiltinShellControl builtinShellControl, PairingCoordinator pairingCoordinator, ScreenAccessibility screenAccessibility, String str, Ref.ObjectRef<String> objectRef, Set<String> set) {
                this.$control = builtinShellControl;
                this.$coordinator = pairingCoordinator;
                this.$service = screenAccessibility;
                this.$settings = str;
                this.$last = objectRef;
                this.$tried = set;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((Unit) value, (Continuation<? super Unit>) $completion);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
            /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
            /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
            /* JADX WARN: Code duplicated, block: B:41:0x011f  */
            /* JADX WARN: Code duplicated, block: B:45:0x0148  */
            /* JADX WARN: Code duplicated, block: B:47:0x0153  */
            /* JADX WARN: Code duplicated, block: B:48:0x0155  */
            /* JADX WARN: Code duplicated, block: B:55:0x0162  */
            /* JADX WARN: Code duplicated, block: B:57:0x0165  */
            /* JADX WARN: Code duplicated, block: B:59:0x018a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:62:0x00dd A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:66:0x015f A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:67:0x00bf A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:2: B:23:0x00a5->B:71:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:7:0x0018  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v16, types: [T, java.lang.Object, java.lang.String] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) throws IOException {
                PairingCodeReader$run$2$4$emit$1 pairingCodeReader$run$2$4$emit$1;
                AnonymousClass4<T> anonymousClass4;
                boolean z;
                BuiltinShellStatus builtinShellStatusEffectiveStatus;
                List list;
                Iterator<T> it;
                boolean z2;
                boolean z3;
                Iterator<T> it2;
                Integer port;
                ?? r10;
                Set<String> set;
                Iterator<T> it3;
                PairingAttempt pairingAttemptAttempt;
                PairingCoordinator pairingCoordinator;
                String code;
                Integer port2;
                boolean z4;
                if (continuation instanceof PairingCodeReader$run$2$4$emit$1) {
                    pairingCodeReader$run$2$4$emit$1 = (PairingCodeReader$run$2$4$emit$1) continuation;
                    if ((pairingCodeReader$run$2$4$emit$1.label & Integer.MIN_VALUE) != 0) {
                        pairingCodeReader$run$2$4$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        pairingCodeReader$run$2$4$emit$1 = new PairingCodeReader$run$2$4$emit$1(this, continuation);
                    }
                } else {
                    pairingCodeReader$run$2$4$emit$1 = new PairingCodeReader$run$2$4$emit$1(this, continuation);
                }
                Object obj = pairingCodeReader$run$2$4$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (pairingCodeReader$run$2$4$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        anonymousClass4 = this;
                        pairingCodeReader$run$2$4$emit$1.L$0 = anonymousClass4;
                        pairingCodeReader$run$2$4$emit$1.label = 1;
                        if (DelayKt.delay(300L, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = anonymousClass4.$control.getPairingDiscovery().getValue() instanceof PairingDiscovery.Found;
                        builtinShellStatusEffectiveStatus = PhoneSetupFlow.INSTANCE.effectiveStatus(anonymousClass4.$control.getStatus().getValue(), anonymousClass4.$coordinator.getRepairing().getValue().booleanValue());
                        List list2 = PairingCodeReader.INSTANCE.readings(anonymousClass4.$service, anonymousClass4.$settings);
                        int size = list2.size();
                        list = list2;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((PairingScreenReading) it.next()).getCode() != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        it2 = list2.iterator();
                        do {
                            if (it2.hasNext()) {
                                port = ((PairingScreenReading) it2.next()).getPort();
                            } else {
                                port = null;
                            }
                            r10 = (T) (size + " window(s), code " + z2 + ", port " + port + ", port found " + z + ", status " + builtinShellStatusEffectiveStatus);
                            if (!Intrinsics.areEqual((Object) r10, anonymousClass4.$last.element)) {
                                Log.i("MikaPairing", "saw " + ((String) r10));
                                anonymousClass4.$last.element = r10;
                            }
                            set = anonymousClass4.$tried;
                            it3 = list2.iterator();
                            do {
                                if (it3.hasNext()) {
                                    PairingScreenReading pairingScreenReading = (PairingScreenReading) it3.next();
                                    PairingScreen pairingScreen = PairingScreen.INSTANCE;
                                    if (z) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    pairingAttemptAttempt = pairingScreen.attempt(pairingScreenReading, z4, builtinShellStatusEffectiveStatus, set);
                                } else {
                                    pairingAttemptAttempt = null;
                                }
                                if (pairingAttemptAttempt == null) {
                                    return Unit.INSTANCE;
                                }
                                Log.i("MikaPairing", "read a code from the screen; pairing");
                                anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                                pairingCoordinator = anonymousClass4.$coordinator;
                                code = pairingAttemptAttempt.getCode();
                                port2 = pairingAttemptAttempt.getPort();
                                pairingCodeReader$run$2$4$emit$1.L$0 = null;
                                pairingCodeReader$run$2$4$emit$1.label = 2;
                                if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } while (pairingAttemptAttempt == null);
                            if (pairingAttemptAttempt == null) {
                                return Unit.INSTANCE;
                            }
                            Log.i("MikaPairing", "read a code from the screen; pairing");
                            anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                            pairingCoordinator = anonymousClass4.$coordinator;
                            code = pairingAttemptAttempt.getCode();
                            port2 = pairingAttemptAttempt.getPort();
                            pairingCodeReader$run$2$4$emit$1.L$0 = null;
                            pairingCodeReader$run$2$4$emit$1.label = 2;
                            if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } while (port == null);
                        r10 = (T) (size + " window(s), code " + z2 + ", port " + port + ", port found " + z + ", status " + builtinShellStatusEffectiveStatus);
                        if (!Intrinsics.areEqual((Object) r10, anonymousClass4.$last.element)) {
                            Log.i("MikaPairing", "saw " + ((String) r10));
                            anonymousClass4.$last.element = r10;
                        }
                        set = anonymousClass4.$tried;
                        it3 = list2.iterator();
                        do {
                            if (it3.hasNext()) {
                                PairingScreenReading pairingScreenReading2 = (PairingScreenReading) it3.next();
                                PairingScreen pairingScreen2 = PairingScreen.INSTANCE;
                                if (z) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                pairingAttemptAttempt = pairingScreen2.attempt(pairingScreenReading2, z4, builtinShellStatusEffectiveStatus, set);
                            } else {
                                pairingAttemptAttempt = null;
                            }
                            if (pairingAttemptAttempt == null) {
                                return Unit.INSTANCE;
                            }
                            Log.i("MikaPairing", "read a code from the screen; pairing");
                            anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                            pairingCoordinator = anonymousClass4.$coordinator;
                            code = pairingAttemptAttempt.getCode();
                            port2 = pairingAttemptAttempt.getPort();
                            pairingCodeReader$run$2$4$emit$1.L$0 = null;
                            pairingCodeReader$run$2$4$emit$1.label = 2;
                            if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } while (pairingAttemptAttempt == null);
                        if (pairingAttemptAttempt == null) {
                            return Unit.INSTANCE;
                        }
                        Log.i("MikaPairing", "read a code from the screen; pairing");
                        anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                        pairingCoordinator = anonymousClass4.$coordinator;
                        code = pairingAttemptAttempt.getCode();
                        port2 = pairingAttemptAttempt.getPort();
                        pairingCodeReader$run$2$4$emit$1.L$0 = null;
                        pairingCodeReader$run$2$4$emit$1.label = 2;
                        if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        anonymousClass4 = (AnonymousClass4) pairingCodeReader$run$2$4$emit$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        z = anonymousClass4.$control.getPairingDiscovery().getValue() instanceof PairingDiscovery.Found;
                        builtinShellStatusEffectiveStatus = PhoneSetupFlow.INSTANCE.effectiveStatus(anonymousClass4.$control.getStatus().getValue(), anonymousClass4.$coordinator.getRepairing().getValue().booleanValue());
                        List list3 = PairingCodeReader.INSTANCE.readings(anonymousClass4.$service, anonymousClass4.$settings);
                        int size2 = list3.size();
                        list = list3;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((PairingScreenReading) it.next()).getCode() != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((PairingScreenReading) it.next()).getCode() != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        it2 = list3.iterator();
                        do {
                            if (it2.hasNext()) {
                                port = ((PairingScreenReading) it2.next()).getPort();
                            } else {
                                port = null;
                            }
                            r10 = (T) (size2 + " window(s), code " + z2 + ", port " + port + ", port found " + z + ", status " + builtinShellStatusEffectiveStatus);
                            if (!Intrinsics.areEqual((Object) r10, anonymousClass4.$last.element)) {
                                Log.i("MikaPairing", "saw " + ((String) r10));
                                anonymousClass4.$last.element = r10;
                            }
                            set = anonymousClass4.$tried;
                            it3 = list3.iterator();
                            do {
                                if (it3.hasNext()) {
                                    PairingScreenReading pairingScreenReading3 = (PairingScreenReading) it3.next();
                                    PairingScreen pairingScreen3 = PairingScreen.INSTANCE;
                                    if (z) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    pairingAttemptAttempt = pairingScreen3.attempt(pairingScreenReading3, z4, builtinShellStatusEffectiveStatus, set);
                                } else {
                                    pairingAttemptAttempt = null;
                                }
                                if (pairingAttemptAttempt == null) {
                                    return Unit.INSTANCE;
                                }
                                Log.i("MikaPairing", "read a code from the screen; pairing");
                                anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                                pairingCoordinator = anonymousClass4.$coordinator;
                                code = pairingAttemptAttempt.getCode();
                                port2 = pairingAttemptAttempt.getPort();
                                pairingCodeReader$run$2$4$emit$1.L$0 = null;
                                pairingCodeReader$run$2$4$emit$1.label = 2;
                                if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } while (pairingAttemptAttempt == null);
                            if (pairingAttemptAttempt == null) {
                                return Unit.INSTANCE;
                            }
                            Log.i("MikaPairing", "read a code from the screen; pairing");
                            anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                            pairingCoordinator = anonymousClass4.$coordinator;
                            code = pairingAttemptAttempt.getCode();
                            port2 = pairingAttemptAttempt.getPort();
                            pairingCodeReader$run$2$4$emit$1.L$0 = null;
                            pairingCodeReader$run$2$4$emit$1.label = 2;
                            if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } while (port == null);
                        r10 = (T) (size2 + " window(s), code " + z2 + ", port " + port + ", port found " + z + ", status " + builtinShellStatusEffectiveStatus);
                        if (!Intrinsics.areEqual((Object) r10, anonymousClass4.$last.element)) {
                            Log.i("MikaPairing", "saw " + ((String) r10));
                            anonymousClass4.$last.element = r10;
                        }
                        set = anonymousClass4.$tried;
                        it3 = list3.iterator();
                        do {
                            if (it3.hasNext()) {
                                PairingScreenReading pairingScreenReading4 = (PairingScreenReading) it3.next();
                                PairingScreen pairingScreen4 = PairingScreen.INSTANCE;
                                if (z) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                pairingAttemptAttempt = pairingScreen4.attempt(pairingScreenReading4, z4, builtinShellStatusEffectiveStatus, set);
                            } else {
                                pairingAttemptAttempt = null;
                            }
                            if (pairingAttemptAttempt == null) {
                                return Unit.INSTANCE;
                            }
                            Log.i("MikaPairing", "read a code from the screen; pairing");
                            anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                            pairingCoordinator = anonymousClass4.$coordinator;
                            code = pairingAttemptAttempt.getCode();
                            port2 = pairingAttemptAttempt.getPort();
                            pairingCodeReader$run$2$4$emit$1.L$0 = null;
                            pairingCodeReader$run$2$4$emit$1.label = 2;
                            if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } while (pairingAttemptAttempt == null);
                        if (pairingAttemptAttempt == null) {
                            return Unit.INSTANCE;
                        }
                        Log.i("MikaPairing", "read a code from the screen; pairing");
                        anonymousClass4.$tried.add(pairingAttemptAttempt.getCode());
                        pairingCoordinator = anonymousClass4.$coordinator;
                        code = pairingAttemptAttempt.getCode();
                        port2 = pairingAttemptAttempt.getPort();
                        pairingCodeReader$run$2$4$emit$1.L$0 = null;
                        pairingCodeReader$run$2$4$emit$1.label = 2;
                        if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PairingScreenReading> readings(ScreenAccessibility service, String settings) throws IOException {
        Object objM13175constructorimpl;
        Iterable $this$mapNotNull$iv = service.windowsOn(0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            AccessibilityWindowInfo w = (AccessibilityWindowInfo) element$iv$iv$iv;
            PairingCodeReader pairingCodeReader = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(w.getRoot());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            PairingScreenReading pairingScreenReading = null;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            AccessibilityNodeInfo root = (AccessibilityNodeInfo) objM13175constructorimpl;
            if (root != null) {
                CharSequence packageName = root.getPackageName();
                if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, settings)) {
                    pairingScreenReading = PairingScreen.INSTANCE.read(INSTANCE.texts(root));
                }
            }
            if (pairingScreenReading != null) {
                destination$iv$iv.add(pairingScreenReading);
            }
        }
        return (List) destination$iv$iv;
    }

    private final List<String> texts(AccessibilityNodeInfo root) {
        String p0;
        List out = new ArrayList();
        ArrayDeque queue = new ArrayDeque(CollectionsKt.listOf(root));
        int seen = 0;
        while (!queue.isEmpty()) {
            int seen2 = seen + 1;
            if (seen >= 400) {
                break;
            }
            AccessibilityNodeInfo n = (AccessibilityNodeInfo) queue.removeFirst();
            CharSequence text = n.getText();
            if (text != null && (p0 = text.toString()) != null) {
                if (StringsKt.isBlank(p0)) {
                    p0 = null;
                }
                if (p0 != null) {
                    out.add(p0);
                }
            }
            int childCount = n.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo p1 = n.getChild(i);
                if (p1 != null) {
                    queue.add(p1);
                }
            }
            seen = seen2;
        }
        return out;
    }
}
