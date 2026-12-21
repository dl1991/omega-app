package com.mibot.core.cap.web;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.MotionEventCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.SteerSignalKt;
import com.mibot.core.uistate.DwellInterrupted;
import com.mibot.core.uistate.IdleScroll;
import com.mibot.core.uistate.PageLimitReached;
import com.mibot.core.uistate.PlacePace;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PageDwell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 K2\u00020\u0001:\u0001KBg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010)\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u0006J\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0010J\u000e\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0006J\u0016\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00062\u0006\u00101\u001a\u00020&J0\u00102\u001a\u00020\f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\b\b\u0002\u00106\u001a\u00020&H\u0086@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010:J&\u0010;\u001a\u00020\u00102\u0006\u00104\u001a\u0002052\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0006H\u0002J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010C2\u0006\u00104\u001a\u000205H\u0086@¢\u0006\u0002\u0010DJ&\u0010E\u001a\u00020\u00102\u0006\u00104\u001a\u0002052\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010CH\u0086@¢\u0006\u0002\u0010GJ\u0010\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R2\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u0010\u0010!\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070#j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0010\u0010-\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/mibot/core/cap/web/PageDwell;", "", "pacing", "Lcom/mibot/core/cap/web/PagePacing;", "pace", "Lkotlin/Function1;", "", "Lcom/mibot/core/uistate/PlacePace;", "idle", "Lcom/mibot/core/uistate/IdleScroll;", "clock", "Lkotlin/Function0;", "", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/mibot/core/cap/web/PagePacing;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/uistate/IdleScroll;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "onWait", "getOnWait", "()Lkotlin/jvm/functions/Function1;", "setOnWait", "(Lkotlin/jvm/functions/Function1;)V", "onIdleScroll", "", "getOnIdleScroll", "setOnIdleScroll", "afterIdle", "getAfterIdle", "setAfterIdle", "Lkotlin/jvm/functions/Function1;", "lastUrl", "paces", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "paced", "", "getPaced", "()Z", "seen", ImagesContract.URL, "loadedMore", "userAnswered", "outwardNow", "outwardStart", KnowledgeIndex.SITE, "outwardEnd", "done", "before", "target", "port", "Lcom/mibot/core/cap/web/WebPort;", "gate", "(Ljava/lang/String;Lcom/mibot/core/cap/web/WebPort;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleWait", "plan", "wait", "(Lcom/mibot/core/cap/web/WebPort;Lcom/mibot/core/uistate/IdleScroll;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paceOf", "siteKey", "hostOf", "scrollMark", "", "(Lcom/mibot/core/cap/web/WebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterScroll", "mark", "(Lcom/mibot/core/cap/web/WebPort;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batch", "c", "Lcom/mibot/core/cap/web/CapturedResponse;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageDwell {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long MORE_MIN_BYTES = 2048;
    private Function1<? super Continuation<? super Unit>, ? extends Object> afterIdle;
    private final Function0<Long> clock;
    private final IdleScroll idle;
    private String lastUrl;
    private Function1<? super Integer, Unit> onIdleScroll;
    private Function1<? super Long, Unit> onWait;
    private volatile String outwardNow;
    private final Function1<String, PlacePace> pace;
    private final HashMap<String, PlacePace> paces;
    private final PagePacing pacing;
    private final Function2<Long, Continuation<? super Unit>, Object> sleep;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$afterScroll$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0, 0}, l = {141}, m = "afterScroll", n = {"this", "mark"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.afterScroll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$before$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0, 0, 0, 1, 1, 1}, l = {DesktopProfile.WINDOW_CHROME_PX, DesktopProfile.WINDOW_CHROME_PX}, m = "before", n = {"this", KnowledgeIndex.SITE, "wait", "this", KnowledgeIndex.SITE, "wait"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    static final class C11861 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11861(Continuation<? super C11861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.before(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$idleWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 3}, l = {107, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 113, 115, 118}, m = "idleWait", n = {"this", "port", "done", "step", "wait", RootControl.KEY_START, "this", "port", "done", "wait", RootControl.KEY_START, "this", "done", "e"}, s = {"L$0", "L$1", "L$2", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$0"})
    static final class C11871 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C11871(Continuation<? super C11871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.idleWait(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$pause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell", f = "PageDwell.kt", i = {}, l = {93}, m = "pause", n = {}, s = {})
    static final class C11881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11881(Continuation<? super C11881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.pause(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$scrollMark$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell", f = "PageDwell.kt", i = {}, l = {132}, m = "scrollMark", n = {}, s = {})
    static final class C11901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11901(Continuation<? super C11901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.scrollMark(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageDwell(PagePacing pacing, Function1<? super String, ? extends PlacePace> pace, IdleScroll idle, Function0<Long> clock, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> sleep) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        this.pacing = pacing;
        this.pace = pace;
        this.idle = idle;
        this.clock = clock;
        this.sleep = sleep;
        this.onWait = new Function1() { // from class: com.mibot.core.cap.web.PageDwell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell.onWait$lambda$1(((Long) obj).longValue());
            }
        };
        this.onIdleScroll = new Function1() { // from class: com.mibot.core.cap.web.PageDwell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell.onIdleScroll$lambda$2(((Integer) obj).intValue());
            }
        };
        this.afterIdle = new PageDwell$afterIdle$1(null);
        this.paces = new HashMap<>();
    }

    public /* synthetic */ PageDwell(PagePacing pagePacing, Function1 function1, IdleScroll idleScroll, Function0 function0, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pagePacing, (i & 2) != 0 ? new Function1() { // from class: com.mibot.core.cap.web.PageDwell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell._init_$lambda$0((String) obj);
            }
        } : function1, (i & 4) != 0 ? null : idleScroll, (i & 8) != 0 ? AnonymousClass2.INSTANCE : function0, (i & 16) != 0 ? new AnonymousClass3(null) : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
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

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$3, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell$3", f = "PageDwell.kt", i = {}, l = {MotionEventCompat.AXIS_RELATIVE_Y}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWait$lambda$1(long it) {
        return Unit.INSTANCE;
    }

    public final Function1<Long, Unit> getOnWait() {
        return this.onWait;
    }

    public final void setOnWait(Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onWait = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onIdleScroll$lambda$2(int it) {
        return Unit.INSTANCE;
    }

    public final Function1<Integer, Unit> getOnIdleScroll() {
        return this.onIdleScroll;
    }

    public final void setOnIdleScroll(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onIdleScroll = function1;
    }

    public final Function1<Continuation<? super Unit>, Object> getAfterIdle() {
        return this.afterIdle;
    }

    public final void setAfterIdle(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.afterIdle = function1;
    }

    public final boolean getPaced() {
        return this.pacing.getPaced();
    }

    public final synchronized void seen(String url) {
        if (url != null) {
            String it = StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null);
            if (it != null) {
                String str = StringsKt.startsWith$default(it, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(it, "https://", false, 2, (Object) null) ? it : null;
                if (str != null) {
                    String u = str;
                    if (Intrinsics.areEqual(u, this.lastUrl)) {
                        return;
                    }
                    this.lastUrl = u;
                    this.pacing.noteLoad(u, this.clock.invoke().longValue(), paceOf(u));
                }
            }
        }
    }

    public final synchronized void loadedMore() {
        String it = this.lastUrl;
        if (it != null) {
            this.pacing.noteLoad(it, this.clock.invoke().longValue(), paceOf(it));
        }
    }

    public final void userAnswered() {
        this.pacing.userAnswered();
    }

    public final void outwardStart(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        this.outwardNow = siteKey(site);
    }

    public final void outwardEnd(String site, boolean done) {
        Intrinsics.checkNotNullParameter(site, "site");
        this.outwardNow = null;
        if (done) {
            this.pacing.outwardDone(site);
        }
    }

    public static /* synthetic */ Object before$default(PageDwell pageDwell, String str, WebPort webPort, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            webPort = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return pageDwell.before(str, webPort, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object before(String str, WebPort port, boolean gate, Continuation<? super Long> continuation) throws PageLimitReached {
        C11861 c11861;
        PageDwell pageDwell;
        String site;
        long wait;
        String str2;
        if (continuation instanceof C11861) {
            c11861 = (C11861) continuation;
            if ((c11861.label & Integer.MIN_VALUE) != 0) {
                c11861.label -= Integer.MIN_VALUE;
            } else {
                c11861 = new C11861(continuation);
            }
        } else {
            c11861 = new C11861(continuation);
        }
        C11861 c11862 = c11861;
        Object $result = c11862.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11862.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String target = str;
                if (target == null) {
                    synchronized (this) {
                        str2 = this.lastUrl;
                    }
                    if (str2 == null) {
                        return Boxing.boxLong(0L);
                    }
                    target = str2;
                }
                String site2 = target;
                PlacePace p = paceOf(site2);
                if (gate && !Intrinsics.areEqual(siteKey(site2), this.outwardNow) && this.pacing.capReached(site2, p)) {
                    throw new PageLimitReached(hostOf(site2), this.pacing.pagesOn(site2), this.pacing.capFor(p));
                }
                long wait2 = this.pacing.waitBefore(site2, this.clock.invoke().longValue());
                if (wait2 <= 0) {
                    return Boxing.boxLong(0L);
                }
                if (port != null && this.idle != null) {
                    IdleScroll idleScroll = this.idle;
                    c11862.L$0 = this;
                    c11862.L$1 = site2;
                    c11862.J$0 = wait2;
                    c11862.label = 1;
                    if (idleWait(port, idleScroll, wait2, c11862) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pageDwell = this;
                    site = site2;
                    wait = wait2;
                } else {
                    c11862.L$0 = this;
                    c11862.L$1 = site2;
                    c11862.J$0 = wait2;
                    c11862.label = 2;
                    if (pause(wait2, c11862) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pageDwell = this;
                    site = site2;
                    wait = wait2;
                }
                break;
            case 1:
                wait = c11862.J$0;
                site = (String) c11862.L$1;
                pageDwell = (PageDwell) c11862.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                wait = c11862.J$0;
                site = (String) c11862.L$1;
                pageDwell = (PageDwell) c11862.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pageDwell.pacing.served(site);
        pageDwell.onWait.invoke(Boxing.boxLong(wait));
        return Boxing.boxLong(wait);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.PageDwell$pause$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.PageDwell$pause$2", f = "PageDwell.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class C11892 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $ms;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11892(long j, Continuation<? super C11892> continuation) {
            super(1, continuation);
            this.$ms = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PageDwell.this.new C11892(this.$ms, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C11892) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function2 function2 = PageDwell.this.sleep;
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
        C11881 c11881;
        Object objWaitOrSteer;
        if (continuation instanceof C11881) {
            c11881 = (C11881) continuation;
            if ((c11881.label & Integer.MIN_VALUE) != 0) {
                c11881.label -= Integer.MIN_VALUE;
            } else {
                c11881 = new C11881(continuation);
            }
        } else {
            c11881 = new C11881(continuation);
        }
        Object $result = c11881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11881.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C11892 c11892 = new C11892(ms, null);
                c11881.label = 1;
                objWaitOrSteer = SteerSignalKt.waitOrSteer(c11892, c11881);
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x014b -> B:114:0x014f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x016e -> B:68:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object idleWait(com.mibot.core.cap.web.WebPort r24, com.mibot.core.uistate.IdleScroll r25, long r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.PageDwell.idleWait(com.mibot.core.cap.web.WebPort, com.mibot.core.uistate.IdleScroll, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object idleWait$scrolled(Ref.IntRef done, PageDwell this$0, Continuation<? super Unit> continuation) {
        if (done.element <= 0) {
            return Unit.INSTANCE;
        }
        this$0.onIdleScroll.invoke(Boxing.boxInt(done.element));
        Object objInvoke = this$0.afterIdle.invoke(continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    private final PlacePace paceOf(String site) {
        PlacePace placePaceInvoke;
        PlacePace placePace;
        String host = hostOf(site);
        synchronized (this.paces) {
            Map $this$getOrPut$iv = this.paces;
            PlacePace placePace2 = $this$getOrPut$iv.get(host);
            if (placePace2 == null) {
                placePaceInvoke = this.pace.invoke(host);
                $this$getOrPut$iv.put(host, placePaceInvoke);
            } else {
                placePaceInvoke = placePace2;
            }
            placePace = placePaceInvoke;
        }
        return placePace;
    }

    private final String siteKey(String site) {
        String h = hostOf(site);
        String strRegistrable = UrlHost.INSTANCE.registrable(h);
        return strRegistrable == null ? h : strRegistrable;
    }

    private final String hostOf(String site) {
        String strOf = UrlHost.INSTANCE.of(StringsKt.contains$default((CharSequence) site, (CharSequence) "://", false, 2, (Object) null) ? site : "https://" + site);
        return strOf == null ? site : strOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object scrollMark(WebPort port, Continuation<? super Set<String>> continuation) {
        C11901 c11901;
        Object objCaptures;
        if (continuation instanceof C11901) {
            c11901 = (C11901) continuation;
            if ((c11901.label & Integer.MIN_VALUE) != 0) {
                c11901.label -= Integer.MIN_VALUE;
            } else {
                c11901 = new C11901(continuation);
            }
        } else {
            c11901 = new C11901(continuation);
        }
        Object $result = c11901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Collection collection = null;
        try {
            switch (c11901.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!getPaced()) {
                        return null;
                    }
                    c11901.label = 1;
                    objCaptures = port.captures(null, null, false, c11901);
                    if (objCaptures == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objCaptures = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$mapTo$iv = (Iterable) objCaptures;
            Collection destination$iv = new HashSet();
            for (Object item$iv : $this$mapTo$iv) {
                CapturedResponse it = (CapturedResponse) item$iv;
                destination$iv.add(it.getId());
            }
            collection = (HashSet) destination$iv;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
        }
        return (Set) collection;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object afterScroll(WebPort port, Set<String> set, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objCaptures;
        Set<String> set2;
        PageDwell pageDwell;
        CapturedResponse it;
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
        boolean z = true;
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (set == null) {
                        return Unit.INSTANCE;
                    }
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = set;
                    anonymousClass1.label = 1;
                    objCaptures = port.captures(null, null, false, anonymousClass1);
                    if (objCaptures == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set2 = set;
                    pageDwell = this;
                    break;
                case 1:
                    set2 = (Set) anonymousClass1.L$1;
                    pageDwell = (PageDwell) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptures = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable fresh = (List) objCaptures;
            Iterable $this$any$iv = fresh;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it2 = $this$any$iv.iterator();
                do {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        it = (CapturedResponse) element$iv;
                    } else {
                        z = false;
                    }
                } while (!(!set2.contains(it.getId()) && pageDwell.batch(it)));
            }
            if (z) {
                pageDwell.loadedMore();
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return Unit.INSTANCE;
        }
    }

    private final boolean batch(CapturedResponse c) {
        String mime;
        if (c.getState() == CapturedResponse.State.DONE) {
            IntRange intRange = new IntRange(200, 299);
            Integer status = c.getStatus();
            if (status != null && intRange.contains(status.intValue())) {
                String mime2 = c.getMime();
                if (mime2 != null) {
                    mime = mime2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(mime, "toLowerCase(...)");
                } else {
                    mime = null;
                }
                if (mime == null) {
                    mime = "";
                }
                if (!StringsKt.contains$default((CharSequence) mime, (CharSequence) "json", false, 2, (Object) null) && !StringsKt.startsWith$default(mime, "text/", false, 2, (Object) null)) {
                    return false;
                }
                Long size = c.getSize();
                return (size != null ? size.longValue() : 0L) >= MORE_MIN_BYTES;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/PageDwell$Companion;", "", "<init>", "()V", "MORE_MIN_BYTES", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
