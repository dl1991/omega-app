package com.mibot.core.cap.phone;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.SteerSignalKt;
import com.mibot.core.uistate.DwellInterrupted;
import com.mibot.core.uistate.IdleScroll;
import com.mibot.core.uistate.PageLimitReached;
import com.mibot.core.uistate.PlacePace;
import com.mibot.core.uistate.ScreenPort;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AppDwell.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\u00017Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010 \u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\u001dJ4\u0010$\u001a\u00020%2\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001d2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*H\u0086@¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u0010J\u0016\u0010-\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001dJ\u0016\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\fH\u0082@¢\u0006\u0002\u00101J&\u00102\u001a\u00020'2\u0006\u0010)\u001a\u00020*2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\fH\u0082@¢\u0006\u0002\u00105J\u0010\u00106\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u001aj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u00068"}, d2 = {"Lcom/mibot/core/cap/phone/AppDwell;", "", "pacing", "Lcom/mibot/core/cap/phone/AppPacing;", "pace", "Lkotlin/Function1;", "", "Lcom/mibot/core/uistate/PlacePace;", "idle", "Lcom/mibot/core/uistate/IdleScroll;", "clock", "Lkotlin/Function0;", "", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/mibot/core/cap/phone/AppPacing;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/uistate/IdleScroll;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "onIdleScroll", "getOnIdleScroll", "()Lkotlin/jvm/functions/Function0;", "setOnIdleScroll", "(Lkotlin/jvm/functions/Function0;)V", "paces", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "paced", "", "getPaced", "()Z", "after", KnowledgeIndex.APP, "newScreen", "counts", "before", "Lcom/mibot/core/cap/phone/AppDwell$Dwelt;", "textChars", "", "gate", "port", "Lcom/mibot/core/uistate/ScreenPort;", "(Ljava/lang/String;IZLcom/mibot/core/uistate/ScreenPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userAnswered", "outwardEnd", "done", "pause", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleWait", "plan", "wait", "(Lcom/mibot/core/uistate/ScreenPort;Lcom/mibot/core/uistate/IdleScroll;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paceOf", "Dwelt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppDwell {
    private final Function0<Long> clock;
    private final IdleScroll idle;
    private Function0<Unit> onIdleScroll;
    private final Function1<String, PlacePace> pace;
    private final HashMap<String, PlacePace> paces;
    private final AppPacing pacing;
    private final Function2<Long, Continuation<? super Unit>, Object> sleep;

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$before$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {0, 1}, l = {53, 53}, m = "before", n = {"wait", "wait"}, s = {"J$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppDwell.this.before(null, 0, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$idleWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2}, l = {76, 77, 83}, m = "idleWait", n = {"this", "port", "step", "wait", RootControl.KEY_START, "done", "this", "port", "wait", RootControl.KEY_START, "done", "done"}, s = {"L$0", "L$1", "L$3", "J$0", "J$1", "I$0", "L$0", "L$1", "J$0", "J$1", "I$0", "I$0"})
    static final class C11671 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11671(Continuation<? super C11671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppDwell.this.idleWait(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$pause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {}, l = {67}, m = "pause", n = {}, s = {})
    static final class C11681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11681(Continuation<? super C11681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppDwell.this.pause(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppDwell(AppPacing pacing, Function1<? super String, ? extends PlacePace> pace, IdleScroll idle, Function0<Long> clock, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> sleep) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        this.pacing = pacing;
        this.pace = pace;
        this.idle = idle;
        this.clock = clock;
        this.sleep = sleep;
        this.onIdleScroll = new Function0() { // from class: com.mibot.core.cap.phone.AppDwell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.paces = new HashMap<>();
    }

    public /* synthetic */ AppDwell(AppPacing appPacing, Function1 function1, IdleScroll idleScroll, Function0 function0, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appPacing, (i & 2) != 0 ? new Function1() { // from class: com.mibot.core.cap.phone.AppDwell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppDwell._init_$lambda$0((String) obj);
            }
        } : function1, (i & 4) != 0 ? null : idleScroll, (i & 8) != 0 ? AnonymousClass2.INSTANCE : function0, (i & 16) != 0 ? new AnonymousClass3(null) : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppDwell$3", f = "AppDwell.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.J$0 = ((Number) obj).longValue();
            return anonymousClass3;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long it = this.J$0;
                    this.label = 1;
                    if (DelayKt.delay(it, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/phone/AppDwell$Dwelt;", "", "waitMs", "", "idleScrolls", "", "<init>", "(JI)V", "getWaitMs", "()J", "getIdleScrolls", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dwelt {
        private final int idleScrolls;
        private final long waitMs;

        public Dwelt(long waitMs, int idleScrolls) {
            this.waitMs = waitMs;
            this.idleScrolls = idleScrolls;
        }

        public final int getIdleScrolls() {
            return this.idleScrolls;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }
    }

    public final Function0<Unit> getOnIdleScroll() {
        return this.onIdleScroll;
    }

    public final void setOnIdleScroll(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onIdleScroll = function0;
    }

    public final boolean getPaced() {
        return this.pacing.getPaced();
    }

    public static /* synthetic */ void after$default(AppDwell appDwell, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = z;
        }
        appDwell.after(str, z, z2);
    }

    public final void after(String app, boolean newScreen, boolean counts) {
        PlacePace placePacePaceOf;
        if (getPaced()) {
            AppPacing appPacing = this.pacing;
            long jLongValue = this.clock.invoke().longValue();
            if (app == null || (placePacePaceOf = paceOf(app)) == null) {
                placePacePaceOf = PlacePace.NORMAL;
            }
            appPacing.noteAction(app, jLongValue, newScreen, placePacePaceOf, counts);
        }
    }

    public static /* synthetic */ Object before$default(AppDwell appDwell, String str, int i, boolean z, ScreenPort screenPort, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            screenPort = null;
        }
        return appDwell.before(str, i, z, screenPort, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object before(String app, int textChars, boolean gate, ScreenPort port, Continuation<? super Dwelt> continuation) throws PageLimitReached {
        AnonymousClass1 anonymousClass1;
        PlacePace p;
        long wait;
        Integer numBoxInt;
        Object objIdleWait;
        int scrolls;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!getPaced()) {
                    return new Dwelt(0L, 0);
                }
                if (app == null || (p = paceOf(app)) == null) {
                    p = PlacePace.NORMAL;
                }
                if (gate && this.pacing.capReached(app, p)) {
                    Intrinsics.checkNotNull(app);
                    throw new PageLimitReached(app, this.pacing.screensIn(app), this.pacing.getScreenCap());
                }
                wait = this.pacing.waitBefore(this.clock.invoke().longValue(), textChars);
                if (wait <= 0) {
                    return new Dwelt(0L, 0);
                }
                IdleScroll plan = this.idle;
                if (plan == null) {
                    plan = null;
                } else {
                    if (((port == null || !this.pacing.idleAllowed()) ? 0 : 1) == 0) {
                        plan = null;
                    }
                }
                if (plan != null) {
                    Intrinsics.checkNotNull(port);
                    anonymousClass1.J$0 = wait;
                    anonymousClass1.label = 1;
                    objIdleWait = idleWait(port, plan, wait, anonymousClass1);
                    if (objIdleWait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scrolls = ((Number) objIdleWait).intValue();
                    return new Dwelt(wait, scrolls);
                }
                numBoxInt = Boxing.boxInt(0);
                numBoxInt.intValue();
                anonymousClass1.L$0 = numBoxInt;
                anonymousClass1.J$0 = wait;
                anonymousClass1.label = 2;
                if (pause(wait, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                scrolls = numBoxInt.intValue();
                return new Dwelt(wait, scrolls);
            case 1:
                long wait2 = anonymousClass1.J$0;
                ResultKt.throwOnFailure($result);
                wait = wait2;
                objIdleWait = $result;
                scrolls = ((Number) objIdleWait).intValue();
                return new Dwelt(wait, scrolls);
            case 2:
                wait = anonymousClass1.J$0;
                numBoxInt = (Integer) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                scrolls = numBoxInt.intValue();
                return new Dwelt(wait, scrolls);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void userAnswered() {
        this.pacing.userAnswered();
    }

    public final void outwardEnd(String app, boolean done) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (done) {
            this.pacing.outwardDone(app);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppDwell$pause$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppDwell$pause$2", f = "AppDwell.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class C11692 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $ms;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11692(long j, Continuation<? super C11692> continuation) {
            super(1, continuation);
            this.$ms = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppDwell.this.new C11692(this.$ms, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C11692) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function2 function2 = AppDwell.this.sleep;
                    Long lBoxLong = Boxing.boxLong(this.$ms);
                    this.label = 1;
                    if (function2.invoke(lBoxLong, this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pause(long ms, Continuation<? super Unit> continuation) throws DwellInterrupted {
        C11681 c11681;
        Object objWaitOrSteer;
        if (continuation instanceof C11681) {
            c11681 = (C11681) continuation;
            if ((c11681.label & Integer.MIN_VALUE) != 0) {
                c11681.label -= Integer.MIN_VALUE;
            } else {
                c11681 = new C11681(continuation);
            }
        } else {
            c11681 = new C11681(continuation);
        }
        Object $result = c11681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11681.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C11692 c11692 = new C11692(ms, null);
                c11681.label = 1;
                objWaitOrSteer = SteerSignalKt.waitOrSteer(c11692, c11681);
                if (objWaitOrSteer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWaitOrSteer = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Unit) objWaitOrSteer) == null) {
            throw new DwellInterrupted();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0114 -> B:72:0x0119). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0137 -> B:51:0x013b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object idleWait(com.mibot.core.uistate.ScreenPort r23, com.mibot.core.uistate.IdleScroll r24, long r25, kotlin.coroutines.Continuation<? super java.lang.Integer> r27) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.phone.AppDwell.idleWait(com.mibot.core.uistate.ScreenPort, com.mibot.core.uistate.IdleScroll, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PlacePace paceOf(String app) {
        PlacePace placePaceInvoke;
        PlacePace placePace;
        synchronized (this.paces) {
            Map $this$getOrPut$iv = this.paces;
            PlacePace placePace2 = $this$getOrPut$iv.get(app);
            if (placePace2 == null) {
                placePaceInvoke = this.pace.invoke(app);
                $this$getOrPut$iv.put(app, placePaceInvoke);
            } else {
                placePaceInvoke = placePace2;
            }
            placePace = placePaceInvoke;
        }
        return placePace;
    }
}
