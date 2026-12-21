package com.mibot.core.uistate;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Until;
import com.mibot.core.tool.UntilOutcome;
import com.openminis.app.backup.BackupHistory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: UntilWait.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/uistate/UntilWait;", "", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "read", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/uistate/ScreenSnapshot;", "clock", "Lkotlin/Function0;", "", BackupHistory.INTERRUPTED_MARKER, "", "<init>", "(Lcom/mibot/core/uistate/ScreenPort;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "run", "Lcom/mibot/core/tool/UntilOutcome;", "until", "Lcom/mibot/core/tool/Until;", "(Lcom/mibot/core/tool/Until;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitStable", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UntilWait {
    private final Function0<Long> clock;
    private final Function0<Boolean> interrupted;
    private final Function1<Continuation<? super ScreenSnapshot>, Object> read;
    private final ScreenPort screen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String APPLICATION = "application";
    private static final Set<String> OVERLAY_TYPES = SetsKt.setOf((Object[]) new String[]{APPLICATION, "system"});

    /* JADX INFO: renamed from: com.mibot.core.uistate.UntilWait$awaitChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.UntilWait", f = "UntilWait.kt", i = {0}, l = {67, 67}, m = "awaitChange", n = {"ms"}, s = {"J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.UntilWait$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.UntilWait", f = "UntilWait.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {40, 55, 56, 57}, m = "run", n = {"this", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "this", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "this", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "this", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1"})
    static final class C13331 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C13331(Continuation<? super C13331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.run(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.UntilWait$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.UntilWait", f = "UntilWait.kt", i = {0}, l = {64, 64}, m = "waitStable", n = {"ms"}, s = {"J$0"})
    static final class C13341 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C13341(Continuation<? super C13341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.waitStable(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UntilWait(ScreenPort screen, Function1<? super Continuation<? super ScreenSnapshot>, ? extends Object> read, Function0<Long> clock, Function0<Boolean> interrupted) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(interrupted, "interrupted");
        this.screen = screen;
        this.read = read;
        this.clock = clock;
        this.interrupted = interrupted;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:20:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:24:0x01de  */
    /* JADX WARN: Code duplicated, block: B:26:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:29:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:38:0x0210  */
    /* JADX WARN: Code duplicated, block: B:41:0x0222  */
    /* JADX WARN: Code duplicated, block: B:43:0x0226  */
    /* JADX WARN: Code duplicated, block: B:44:0x0228  */
    /* JADX WARN: Code duplicated, block: B:48:0x022f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0234  */
    /* JADX WARN: Code duplicated, block: B:52:0x023a  */
    /* JADX WARN: Code duplicated, block: B:53:0x023f  */
    /* JADX WARN: Code duplicated, block: B:57:0x024c  */
    /* JADX WARN: Code duplicated, block: B:60:0x025e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0264  */
    /* JADX WARN: Code duplicated, block: B:64:0x027b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0283  */
    /* JADX WARN: Code duplicated, block: B:68:0x028b  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02cb -> B:91:0x0383). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0357 -> B:89:0x0360). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x036b -> B:91:0x0383). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.mibot.core.tool.Until r32, kotlin.coroutines.Continuation<? super com.mibot.core.tool.UntilOutcome> r33) {
        /*
            Method dump skipped, instruction units count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.uistate.UntilWait.run(com.mibot.core.tool.Until, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final UntilOutcome run$done(UntilWait this$0, long start, boolean met, String stopped) {
        return new UntilOutcome(met, stopped, RangesKt.coerceAtLeast(this$0.clock.invoke().longValue() - start, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object waitStable(long ms, Continuation<? super Boolean> continuation) {
        C13341 c13341;
        boolean zBooleanValue;
        Object objWaitStable;
        if (continuation instanceof C13341) {
            c13341 = (C13341) continuation;
            if ((c13341.label & Integer.MIN_VALUE) != 0) {
                c13341.label -= Integer.MIN_VALUE;
            } else {
                c13341 = new C13341(continuation);
            }
        } else {
            c13341 = new C13341(continuation);
        }
        Object $result = c13341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c13341.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenPort screenPort = this.screen;
                    c13341.J$0 = ms;
                    c13341.label = 1;
                    objWaitStable = screenPort.waitStable(ms, c13341);
                    if (objWaitStable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                case 1:
                    ms = c13341.J$0;
                    ResultKt.throwOnFailure($result);
                    objWaitStable = $result;
                    zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                case 2:
                    ResultKt.throwOnFailure($result);
                    zBooleanValue = false;
                    return Boxing.boxBoolean(zBooleanValue);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            c13341.label = 2;
            if (DelayKt.delay(ms, c13341) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitChange(long ms, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean zBooleanValue;
        Object objAwaitChange;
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
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenPort screenPort = this.screen;
                    anonymousClass1.J$0 = ms;
                    anonymousClass1.label = 1;
                    objAwaitChange = screenPort.awaitChange(ms, anonymousClass1);
                    if (objAwaitChange == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objAwaitChange).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                case 1:
                    ms = anonymousClass1.J$0;
                    ResultKt.throwOnFailure($result);
                    objAwaitChange = $result;
                    zBooleanValue = ((Boolean) objAwaitChange).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                case 2:
                    ResultKt.throwOnFailure($result);
                    zBooleanValue = false;
                    return Boxing.boxBoolean(zBooleanValue);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            anonymousClass1.label = 2;
            if (DelayKt.delay(ms, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/uistate/UntilWait$Companion;", "", "<init>", "()V", "holds", "", "until", "Lcom/mibot/core/tool/Until;", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "inPlace", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "", "unexpected", "base", MainScreenWatch.KEY_NOW, "APPLICATION", "OVERLAY_TYPES", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d8, code lost:
        
            if (r5 != false) goto L45;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean holds(Until until, ScreenSnapshot s) {
            String p;
            String gone;
            boolean z;
            String want;
            boolean z2;
            Intrinsics.checkNotNullParameter(until, "until");
            Intrinsics.checkNotNullParameter(s, "s");
            Iterable $this$map$iv = s.getElements();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UiElement it = (UiElement) item$iv$iv;
                destination$iv$iv.add(it.getName());
            }
            List names = (List) destination$iv$iv;
            String appears = until.getAppears();
            if (appears != null && (want = StringsKt.trim((CharSequence) appears).toString()) != null) {
                List $this$none$iv = names;
                if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv = it2.next();
                        String it3 = (String) element$iv;
                        if (StringsKt.contains((CharSequence) it3, (CharSequence) want, true)) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    return false;
                }
            }
            String want2 = until.getGone();
            if (want2 != null && (gone = StringsKt.trim((CharSequence) want2).toString()) != null) {
                if (!names.isEmpty()) {
                    List $this$any$iv = names;
                    if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        Iterator it4 = $this$any$iv.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv2 = it4.next();
                            String it5 = (String) element$iv2;
                            if (StringsKt.contains((CharSequence) it5, (CharSequence) gone, true)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                    }
                }
                return false;
            }
            String gone2 = until.getPlace();
            return gone2 == null || (p = StringsKt.trim((CharSequence) gone2).toString()) == null || UntilWait.INSTANCE.inPlace(s, p);
        }

        private final boolean inPlace(ScreenSnapshot s, String p) {
            String url;
            String packageName = s.getPackageName();
            if (!(packageName != null && StringsKt.contains((CharSequence) packageName, (CharSequence) p, true))) {
                WebInfo web = s.getWeb();
                if (!((web == null || (url = web.getUrl()) == null || !StringsKt.contains((CharSequence) url, (CharSequence) p, true)) ? false : true)) {
                    return false;
                }
            }
            return true;
        }

        public final String unexpected(ScreenSnapshot base, ScreenSnapshot now, Until until) {
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(now, "now");
            Intrinsics.checkNotNullParameter(until, "until");
            WebInfo web = now.getWeb();
            if ((web != null ? web.getDialog() : null) != null) {
                WebInfo web2 = base.getWeb();
                if ((web2 != null ? web2.getDialog() : null) == null) {
                    return UntilOutcome.POPUP;
                }
            }
            final String top = now.getPackageName();
            Function1 foreign = new Function1() { // from class: com.mibot.core.uistate.UntilWait$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UntilWait.Companion.unexpected$lambda$8((ScreenSnapshot) obj);
                }
            };
            if (!SetsKt.minus((Set) foreign.invoke(now), (Iterable) foreign.invoke(base)).isEmpty()) {
                return UntilOutcome.SYSTEM_DIALOG;
            }
            if (now.getWeb() == null && top != null && !Intrinsics.areEqual(top, base.getPackageName())) {
                String it = until.getPlace();
                boolean z = false;
                if (it != null && UntilWait.INSTANCE.inPlace(now, StringsKt.trim((CharSequence) it).toString())) {
                    z = true;
                }
                if (!z) {
                    return UntilOutcome.APP_SWITCHED;
                }
            }
            Function1 own = new Function1() { // from class: com.mibot.core.uistate.UntilWait$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(UntilWait.Companion.unexpected$lambda$11(top, (ScreenSnapshot) obj));
                }
            };
            if (!Intrinsics.areEqual(top, base.getPackageName()) || ((Number) own.invoke(now)).intValue() <= ((Number) own.invoke(base)).intValue()) {
                return null;
            }
            return UntilOutcome.POPUP;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set unexpected$lambda$8(ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            Iterable $this$filter$iv = s.getWindows();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UiWindowTree it = (UiWindowTree) element$iv$iv;
                if ((!UntilWait.OVERLAY_TYPES.contains(it.getType()) || it.getPackageName() == null || Intrinsics.areEqual(it.getPackageName(), s.getPackageName())) ? false : true) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(Integer.valueOf(((UiWindowTree) item$iv$iv).getId()));
            }
            return CollectionsKt.toSet((List) destination$iv$iv2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int unexpected$lambda$11(String $top, ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            Iterable $this$count$iv = s.getWindows();
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                UiWindowTree it = (UiWindowTree) element$iv;
                if ((Intrinsics.areEqual(it.getType(), UntilWait.APPLICATION) && Intrinsics.areEqual(it.getPackageName(), $top)) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }
    }
}
