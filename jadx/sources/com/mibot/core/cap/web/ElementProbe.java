package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.mlkit.common.MlKitException;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.web.cdp.CdpEvaluationException;
import com.mibot.core.cap.web.cdp.CdpSession;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.openminis.app.sandbox.HandlerStub;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 C2\u00020\u0001:\u0006>?@ABCB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0014J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0002J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0082@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010$\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010$\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J$\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u00103J\"\u00104\u001a\u0004\u0018\u0001002\u0006\u00105\u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020)H\u0082@¢\u0006\u0002\u00107J(\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u0001092\u0006\u0010:\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u000100H\u0002J$\u0010;\u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009H\u0082@¢\u0006\u0002\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe;", "", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpSession;J)V", "callTimeoutMs", "enrich", "Lcom/mibot/core/cap/web/ElementProbe$Outcome;", "page", "Lcom/mibot/core/uistate/ScreenSnapshot;", "refNodes", "", "scale", "", "(Lcom/mibot/core/uistate/ScreenSnapshot;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "started", "(Lcom/mibot/core/uistate/ScreenSnapshot;Ljava/lang/String;DJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "framesToRead", "", "input", "Lcom/mibot/core/cap/web/ElementFusion$Input;", "frames", "Lcom/mibot/core/cap/web/ElementFusion$Frame;", "refs", "Lcom/mibot/core/cap/web/ElementProbe$Ref;", "expression", "expected", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameTree", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameOwner", "frameId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "axTree", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "listens", "", "objectId", "place", "Lcom/mibot/core/cap/web/ElementProbe$Placed;", "anchor", "Lcom/mibot/core/cap/web/ElementProbe$Anchor;", "clip", "Lcom/mibot/core/cap/web/ElementFusion$Box;", "(Lcom/mibot/core/cap/web/ElementProbe$Anchor;Lcom/mibot/core/cap/web/ElementFusion$Box;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "locate", "(Lcom/mibot/core/cap/web/ElementProbe$Anchor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boxOf", "backendId", "content", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleCenter", "Lkotlin/Pair;", "box", "hitAt", MainScreenWatch.KEY_AT, "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Outcome", "Anchor", "Placed", "Ref", "Skip", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementProbe {
    public static final long DEFAULT_TIMEOUT_MS = 1500;
    private static final String GROUP = "mika-elements";
    public static final long LOCATE_TIMEOUT_MS = 1000;
    public static final int MAX_FRAMES = 12;
    private static final long RELEASE_TIMEOUT_MS = 300;
    private final long callTimeoutMs;
    private final CdpSession session;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> POINTER_EVENTS = SetsKt.setOf((Object[]) new String[]{"click", "mousedown", "mouseup", "pointerdown", "pointerup", "touchstart", "touchend"});

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$axTree$1, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0}, l = {195}, m = "axTree", n = {"frameId"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ElementProbe.this.axTree(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$boxOf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0}, l = {235}, m = "boxOf", n = {"content"}, s = {"Z$0"})
    static final class C11751 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11751(Continuation<? super C11751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.boxOf(0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$enrich$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0}, l = {HandlerStub.EXIT_UNAVAILABLE, 77, 77, 77, 77}, m = "enrich", n = {"this"}, s = {"L$0"})
    static final class C11761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11761(Continuation<? super C11761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.enrich(null, null, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$frameOwner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {191}, m = "frameOwner", n = {}, s = {})
    static final class C11771 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11771(Continuation<? super C11771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.frameOwner(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$frameTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {186}, m = "frameTree", n = {}, s = {})
    static final class C11781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11781(Continuation<? super C11781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.frameTree(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$hitAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {249}, m = "hitAt", n = {}, s = {})
    static final class C11791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11791(Continuation<? super C11791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.hitAt(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$listens$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {200}, m = "listens", n = {}, s = {})
    static final class C11801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11801(Continuation<? super C11801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.listens(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$place$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {209, 212, 214, 218}, m = "place", n = {"this", "anchor", "clip", "this", "anchor", "clip", "box", MainScreenWatch.KEY_AT, "this", "anchor", "clip", "box", MainScreenWatch.KEY_AT, "hit", "anchor", "box", MainScreenWatch.KEY_AT, "hit", "shifted", "at2"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C11821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C11821(Continuation<? super C11821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.place(null, null, this);
        }
    }

    public ElementProbe(CdpSession session, long timeoutMs) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        this.timeoutMs = timeoutMs;
        this.callTimeoutMs = this.timeoutMs + ((long) 1000);
    }

    public /* synthetic */ ElementProbe(CdpSession cdpSession, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? 1500L : j);
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Outcome;", "", "Fused", "Skipped", "Lcom/mibot/core/cap/web/ElementProbe$Outcome$Fused;", "Lcom/mibot/core/cap/web/ElementProbe$Outcome$Skipped;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Outcome$Fused;", "Lcom/mibot/core/cap/web/ElementProbe$Outcome;", "result", "Lcom/mibot/core/cap/web/ElementFusion$Result;", "anchors", "", "", "Lcom/mibot/core/cap/web/ElementProbe$Anchor;", "stats", "<init>", "(Lcom/mibot/core/cap/web/ElementFusion$Result;Ljava/util/Map;Ljava/lang/String;)V", "getResult", "()Lcom/mibot/core/cap/web/ElementFusion$Result;", "getAnchors", "()Ljava/util/Map;", "getStats", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fused implements Outcome {
            private final Map<String, Anchor> anchors;
            private final ElementFusion.Result result;
            private final String stats;

            public Fused(ElementFusion.Result result, Map<String, Anchor> anchors, String stats) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(anchors, "anchors");
                Intrinsics.checkNotNullParameter(stats, "stats");
                this.result = result;
                this.anchors = anchors;
                this.stats = stats;
            }

            public final Map<String, Anchor> getAnchors() {
                return this.anchors;
            }

            public final ElementFusion.Result getResult() {
                return this.result;
            }

            public final String getStats() {
                return this.stats;
            }
        }

        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Outcome$Skipped;", "Lcom/mibot/core/cap/web/ElementProbe$Outcome;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Skipped implements Outcome {
            private final String reason;

            public Skipped(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ4\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Anchor;", "", "backendId", "", "hits", "", "ownerId", "<init>", "(ILjava/util/Set;Ljava/lang/Integer;)V", "getBackendId", "()I", "getHits", "()Ljava/util/Set;", "getOwnerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/util/Set;Ljava/lang/Integer;)Lcom/mibot/core/cap/web/ElementProbe$Anchor;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Anchor {
        private final int backendId;
        private final Set<Integer> hits;
        private final Integer ownerId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Anchor copy$default(Anchor anchor, int i, Set set, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = anchor.backendId;
            }
            if ((i2 & 2) != 0) {
                set = anchor.hits;
            }
            if ((i2 & 4) != 0) {
                num = anchor.ownerId;
            }
            return anchor.copy(i, set, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBackendId() {
            return this.backendId;
        }

        public final Set<Integer> component2() {
            return this.hits;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final Anchor copy(int backendId, Set<Integer> hits, Integer ownerId) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            return new Anchor(backendId, hits, ownerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) other;
            return this.backendId == anchor.backendId && Intrinsics.areEqual(this.hits, anchor.hits) && Intrinsics.areEqual(this.ownerId, anchor.ownerId);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.backendId) * 31) + this.hits.hashCode()) * 31) + (this.ownerId == null ? 0 : this.ownerId.hashCode());
        }

        public String toString() {
            return "Anchor(backendId=" + this.backendId + ", hits=" + this.hits + ", ownerId=" + this.ownerId + ")";
        }

        public Anchor(int backendId, Set<Integer> hits, Integer ownerId) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            this.backendId = backendId;
            this.hits = hits;
            this.ownerId = ownerId;
        }

        public final int getBackendId() {
            return this.backendId;
        }

        public final Set<Integer> getHits() {
            return this.hits;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Placed;", "", "box", "Lcom/mibot/core/cap/web/ElementFusion$Box;", "onTop", "", "x", "", "y", "<init>", "(Lcom/mibot/core/cap/web/ElementFusion$Box;Ljava/lang/Boolean;DD)V", "getBox", "()Lcom/mibot/core/cap/web/ElementFusion$Box;", "getOnTop", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getX", "()D", "getY", "component1", "component2", "component3", "component4", "copy", "(Lcom/mibot/core/cap/web/ElementFusion$Box;Ljava/lang/Boolean;DD)Lcom/mibot/core/cap/web/ElementProbe$Placed;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Placed {
        private final ElementFusion.Box box;
        private final Boolean onTop;
        private final double x;
        private final double y;

        public static /* synthetic */ Placed copy$default(Placed placed, ElementFusion.Box box, Boolean bool, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                box = placed.box;
            }
            if ((i & 2) != 0) {
                bool = placed.onTop;
            }
            Boolean bool2 = bool;
            if ((i & 4) != 0) {
                d = placed.x;
            }
            double d3 = d;
            if ((i & 8) != 0) {
                d2 = placed.y;
            }
            return placed.copy(box, bool2, d3, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ElementFusion.Box getBox() {
            return this.box;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getOnTop() {
            return this.onTop;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final Placed copy(ElementFusion.Box box, Boolean onTop, double x, double y) {
            Intrinsics.checkNotNullParameter(box, "box");
            return new Placed(box, onTop, x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Placed)) {
                return false;
            }
            Placed placed = (Placed) other;
            return Intrinsics.areEqual(this.box, placed.box) && Intrinsics.areEqual(this.onTop, placed.onTop) && Double.compare(this.x, placed.x) == 0 && Double.compare(this.y, placed.y) == 0;
        }

        public int hashCode() {
            return (((((this.box.hashCode() * 31) + (this.onTop == null ? 0 : this.onTop.hashCode())) * 31) + Double.hashCode(this.x)) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "Placed(box=" + this.box + ", onTop=" + this.onTop + ", x=" + this.x + ", y=" + this.y + ")";
        }

        public Placed(ElementFusion.Box box, Boolean onTop, double x, double y) {
            Intrinsics.checkNotNullParameter(box, "box");
            this.box = box;
            this.onTop = onTop;
            this.x = x;
            this.y = y;
        }

        public /* synthetic */ Placed(ElementFusion.Box box, Boolean bool, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(box, bool, (i & 4) != 0 ? box.getCx() : d, (i & 8) != 0 ? box.getCy() : d2);
        }

        public final ElementFusion.Box getBox() {
            return this.box;
        }

        public final Boolean getOnTop() {
            return this.onTop;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Ref;", "", "objectId", "", "backendId", "", "frameId", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getObjectId", "()Ljava/lang/String;", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFrameId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Ref {
        private final Integer backendId;
        private final String frameId;
        private final String objectId;

        public Ref(String objectId, Integer backendId, String frameId) {
            this.objectId = objectId;
            this.backendId = backendId;
            this.frameId = frameId;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final String getObjectId() {
            return this.objectId;
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Skip;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Skip extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Skip(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object enrich(ScreenSnapshot page, String refNodes, double scale, Continuation<? super Outcome> continuation) throws Throwable {
        C11761 c11761;
        ElementProbe elementProbe;
        Object objWithTimeout;
        if (continuation instanceof C11761) {
            c11761 = (C11761) continuation;
            if ((c11761.label & Integer.MIN_VALUE) != 0) {
                c11761.label -= Integer.MIN_VALUE;
            } else {
                c11761 = new C11761(continuation);
            }
        } else {
            c11761 = new C11761(continuation);
        }
        C11761 c11762 = c11761;
        Object $result = c11762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c11762.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        elementProbe = this;
                        long started = System.nanoTime();
                        long j = elementProbe.timeoutMs;
                        AnonymousClass2 anonymousClass2 = elementProbe.new AnonymousClass2(page, refNodes, scale, started, null);
                        c11762.L$0 = elementProbe;
                        c11762.label = 1;
                        objWithTimeout = TimeoutKt.withTimeout(j, anonymousClass2, c11762);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        elementProbe = (ElementProbe) c11762.L$0;
                        ResultKt.throwOnFailure($result);
                        objWithTimeout = $result;
                        break;
                    case 2:
                    case 3:
                    case 4:
                        Outcome outcome = (Outcome) c11762.L$0;
                        ResultKt.throwOnFailure($result);
                        return outcome;
                    case 5:
                        Throwable th = (Throwable) c11762.L$0;
                        ResultKt.throwOnFailure($result);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Outcome outcome2 = (Outcome) objWithTimeout;
                NonCancellable nonCancellable = NonCancellable.INSTANCE;
                AnonymousClass3 anonymousClass3 = elementProbe.new AnonymousClass3(null);
                c11762.L$0 = outcome2;
                c11762.label = 2;
                return BuildersKt.withContext(nonCancellable, anonymousClass3, c11762) == coroutine_suspended ? coroutine_suspended : outcome2;
            } catch (TimeoutCancellationException e) {
                Outcome.Skipped skipped = new Outcome.Skipped("timeout after " + elementProbe.timeoutMs + "ms");
                NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                AnonymousClass3 anonymousClass4 = elementProbe.new AnonymousClass3(null);
                c11762.L$0 = skipped;
                c11762.label = 3;
                return BuildersKt.withContext(nonCancellable2, anonymousClass4, c11762) == coroutine_suspended ? coroutine_suspended : skipped;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception e3) {
                String message = e3.getMessage();
                if (message == null) {
                    message = e3.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                Outcome.Skipped skipped2 = new Outcome.Skipped(message);
                NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                AnonymousClass3 anonymousClass5 = elementProbe.new AnonymousClass3(null);
                c11762.L$0 = skipped2;
                c11762.label = 4;
                return BuildersKt.withContext(nonCancellable3, anonymousClass5, c11762) == coroutine_suspended ? coroutine_suspended : skipped2;
            }
        } catch (Throwable th2) {
            NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
            AnonymousClass3 anonymousClass6 = elementProbe.new AnonymousClass3(null);
            c11762.L$0 = th2;
            c11762.label = 5;
            if (BuildersKt.withContext(nonCancellable4, anonymousClass6, c11762) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$enrich$2, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/ElementProbe$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$enrich$2", f = "ElementProbe.kt", i = {}, l = {HandlerStub.EXIT_UNAVAILABLE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome>, Object> {
        final /* synthetic */ ScreenSnapshot $page;
        final /* synthetic */ String $refNodes;
        final /* synthetic */ double $scale;
        final /* synthetic */ long $started;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScreenSnapshot screenSnapshot, String str, double d, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$page = screenSnapshot;
            this.$refNodes = str;
            this.$scale = d;
            this.$started = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ElementProbe.this.new AnonymousClass2(this.$page, this.$refNodes, this.$scale, this.$started, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRun = ElementProbe.this.run(this.$page, this.$refNodes, this.$scale, this.$started, this);
                    return objRun == coroutine_suspended ? coroutine_suspended : objRun;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$enrich$3, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$enrich$3", f = "ElementProbe.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JsonObject>>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ElementProbe.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JsonObject>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<JsonObject>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<JsonObject>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$enrich$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$enrich$3$1", f = "ElementProbe.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JsonObject>>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ElementProbe this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ElementProbe elementProbe, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = elementProbe;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JsonObject>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<JsonObject>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<JsonObject>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            ElementProbe elementProbe = this.this$0;
                            Result.Companion companion = Result.INSTANCE;
                            CdpSession cdpSession = elementProbe.session;
                            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv, "objectGroup", ElementProbe.GROUP);
                            Unit unit = Unit.INSTANCE;
                            JsonObject jsonObjectBuild = builder$iv.build();
                            this.label = 1;
                            Object objSend = cdpSession.send("Runtime.releaseObjectGroup", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : 300L, this);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objSend;
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        $result = Result.m13175constructorimpl((JsonObject) $result);
                    } catch (Throwable th) {
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                return Result.m13174boximpl($result);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300L, new AnonymousClass1(ElementProbe.this, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithTimeoutOrNull;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/ElementProbe$Outcome$Fused;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$run$2", f = "ElementProbe.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {88, AndroidScreen.SYSTEM_ACTION_REQUEST, 97, MlKitException.NOT_ENOUGH_SPACE, MlKitException.NOT_ENOUGH_SPACE, 114, 115}, m = "invokeSuspend", n = {"$this$coroutineScope", "frames", "mainAx", "$this$coroutineScope", "mainAx", "refs", "tIds", "$this$coroutineScope", "mainAx", "refs", "frameList", "owners", "tIds", "$this$coroutineScope", "refs", "frameList", "owners", "pageIds", "wanted", "tIds", "$this$coroutineScope", "refs", "frameList", "owners", "pageIds", "wanted", "tIds", "frameList", "owners", "pageIds", "wanted", "ax", "candidates", "anchors", "heard", "tIds", "tAx", "frameList", "owners", "pageIds", "wanted", "ax", "candidates", "anchors", "boxes", "tIds", "tAx"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1"})
    static final class C11842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome.Fused>, Object> {
        final /* synthetic */ ScreenSnapshot $page;
        final /* synthetic */ String $refNodes;
        final /* synthetic */ double $scale;
        final /* synthetic */ long $started;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11842(String str, ScreenSnapshot screenSnapshot, long j, double d, Continuation<? super C11842> continuation) {
            super(2, continuation);
            this.$refNodes = str;
            this.$page = screenSnapshot;
            this.$started = j;
            this.$scale = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11842 c11842 = ElementProbe.this.new C11842(this.$refNodes, this.$page, this.$started, this.$scale, continuation);
            c11842.L$0 = obj;
            return c11842;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome.Fused> continuation) {
            return ((C11842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x068a  */
        /* JADX WARN: Code duplicated, block: B:103:0x06ab  */
        /* JADX WARN: Code duplicated, block: B:105:0x06b9  */
        /* JADX WARN: Code duplicated, block: B:106:0x06bc  */
        /* JADX WARN: Code duplicated, block: B:108:0x06c9  */
        /* JADX WARN: Code duplicated, block: B:110:0x06d0  */
        /* JADX WARN: Code duplicated, block: B:115:0x072a  */
        /* JADX WARN: Code duplicated, block: B:117:0x074c  */
        /* JADX WARN: Code duplicated, block: B:118:0x074e  */
        /* JADX WARN: Code duplicated, block: B:125:0x0786  */
        /* JADX WARN: Code duplicated, block: B:127:0x07b3  */
        /* JADX WARN: Code duplicated, block: B:128:0x07ba  */
        /* JADX WARN: Code duplicated, block: B:130:0x07bd  */
        /* JADX WARN: Code duplicated, block: B:134:0x07e7  */
        /* JADX WARN: Code duplicated, block: B:137:0x07f2  */
        /* JADX WARN: Code duplicated, block: B:140:0x07fd  */
        /* JADX WARN: Code duplicated, block: B:142:0x0807  */
        /* JADX WARN: Code duplicated, block: B:143:0x0809  */
        /* JADX WARN: Code duplicated, block: B:154:0x06d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:156:0x0761 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:157:0x0751 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:0x07c1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:0x080c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:168:0x07f7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:173:0x04b1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:184:0x0223 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:19:0x0192 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0193  */
        /* JADX WARN: Code duplicated, block: B:24:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:26:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:29:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:34:0x0206  */
        /* JADX WARN: Code duplicated, block: B:36:0x021b  */
        /* JADX WARN: Code duplicated, block: B:37:0x021d  */
        /* JADX WARN: Code duplicated, block: B:39:0x0220  */
        /* JADX WARN: Code duplicated, block: B:44:0x0255 A[LOOP:13: B:42:0x024f->B:44:0x0255, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x02a8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x02a9  */
        /* JADX WARN: Code duplicated, block: B:52:0x02c4 A[LOOP:9: B:50:0x02be->B:52:0x02c4, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:56:0x030b A[LOOP:10: B:54:0x0305->B:56:0x030b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:59:0x0376 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x0377  */
        /* JADX WARN: Code duplicated, block: B:64:0x03a3 A[LOOP:8: B:62:0x039d->B:64:0x03a3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:67:0x03f6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x0465  */
        /* JADX WARN: Code duplicated, block: B:73:0x0479  */
        /* JADX WARN: Code duplicated, block: B:74:0x04a4  */
        /* JADX WARN: Code duplicated, block: B:76:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:81:0x04e8 A[LOOP:6: B:79:0x04e2->B:81:0x04e8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:85:0x0544 A[LOOP:7: B:83:0x053e->B:85:0x0544, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:88:0x05b0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:89:0x05b1  */
        /* JADX WARN: Code duplicated, block: B:92:0x05ef A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:93:0x05f0  */
        /* JADX WARN: Code duplicated, block: B:97:0x063e A[LOOP:0: B:95:0x0638->B:97:0x063e, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            Object $result3;
            CoroutineScope $this$coroutineScope;
            Deferred frames;
            Deferred mainAx;
            List refs;
            long tIds;
            Object objAwait;
            List refs2;
            Object $result4;
            List frameList;
            HashMap owners;
            Object $result5;
            Set known;
            int $i$f$filter;
            Collection destination$iv$iv;
            ElementProbe elementProbe;
            Collection destination$iv$iv2;
            HashMap owners2;
            Object objAwaitAll;
            CoroutineScope $this$coroutineScope2;
            List frameList2;
            Object $result6;
            Deferred mainAx2;
            List refs3;
            HashMap owners3;
            Object $result7;
            ElementFusion.Frame it;
            boolean z;
            Ref r;
            Object $result8;
            Collection destination$iv$iv3;
            List pageIds;
            List wanted;
            Object objAwait2;
            List refs4;
            CoroutineScope $this$coroutineScope3;
            List frameList3;
            List wanted2;
            long tIds2;
            List pageIds2;
            HashMap owners4;
            Object $result9;
            Collection collection;
            ElementProbe elementProbe2;
            Collection destination$iv$iv4;
            int $i$f$mapTo;
            Iterator it2;
            Object $result10;
            List<ElementFusion.AxNode> listPlus;
            long tAx;
            ElementFusion.Input withAx;
            List<ElementFusion.Candidate> listCandidates;
            Collection destination$iv$iv5;
            long tAx2;
            List wanted3;
            Map anchors;
            ElementProbe elementProbe3;
            Collection destination$iv$iv6;
            ElementProbe elementProbe4;
            ElementFusion.Input withAx2;
            Collection destination$iv$iv7;
            int $i$f$mapTo2;
            Object heard;
            long tIds3;
            Object objAwaitAll2;
            Object obj;
            List<ElementFusion.AxNode> list;
            List frameList4;
            Object $result11;
            Map anchors2;
            HashMap owners5;
            Object $result12;
            Object heard2;
            List wanted4;
            List pageIds3;
            long tAx3;
            Integer backendId;
            Pair pair;
            Object $result13;
            List boxes;
            Object $result14;
            Object $result15;
            List frameList5;
            List<ElementFusion.AxNode> list2;
            Map anchors3;
            long tIds4;
            List<ElementFusion.Candidate> list3;
            int $i$f$associate;
            Map destination$iv$iv8;
            int $i$f$mapNotNull;
            Collection destination$iv$iv9;
            ElementFusion.Result result;
            int $i$f$filterKeys;
            LinkedHashMap result$iv;
            Iterator<Map.Entry<String, Integer>> it3;
            int $i$f$mapNotNull2;
            Collection destination$iv$iv10;
            Iterator it4;
            Iterable $this$count$iv;
            int count$iv;
            Integer it5;
            boolean z2;
            String ref;
            Anchor it6;
            Pair pair2;
            Map.Entry<String, Integer> next;
            String it7;
            boolean z3;
            int id;
            Boolean onTop;
            Pair pair3;
            boolean it8;
            boolean it9;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope4 = (CoroutineScope) this.L$0;
                    Deferred frames2 = BuildersKt__Builders_commonKt.async$default($this$coroutineScope4, null, null, new ElementProbe$run$2$frames$1(ElementProbe.this, null), 3, null);
                    Deferred mainAx3 = BuildersKt__Builders_commonKt.async$default($this$coroutineScope4, null, null, new ElementProbe$run$2$mainAx$1(frames2, ElementProbe.this, null), 3, null);
                    this.L$0 = $this$coroutineScope4;
                    this.L$1 = frames2;
                    this.L$2 = mainAx3;
                    this.label = 1;
                    Object objRefs = ElementProbe.this.refs(this.$refNodes, this.$page.getElements().size(), this);
                    if (objRefs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $result3 = objRefs;
                    $this$coroutineScope = $this$coroutineScope4;
                    frames = frames2;
                    mainAx = mainAx3;
                    refs = (List) $result3;
                    tIds = ElementProbe.INSTANCE.ms(this.$started);
                    this.L$0 = $this$coroutineScope;
                    this.L$1 = mainAx;
                    this.L$2 = refs;
                    this.J$0 = tIds;
                    this.label = 2;
                    objAwait = frames.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs2 = refs;
                    $result4 = objAwait;
                    frameList = (List) $result4;
                    owners = new HashMap();
                    Iterable $this$forEach$iv = refs2;
                    for (Object element$iv : $this$forEach$iv) {
                        r = (Ref) element$iv;
                        if (r.getBackendId() == null && r.getFrameId() != null) {
                            owners.put(r.getBackendId(), r.getFrameId());
                        }
                        $result2 = $result2;
                    }
                    $result5 = $result2;
                    Object $result16 = owners.values();
                    Intrinsics.checkNotNullExpressionValue($result16, "<get-values>(...)");
                    known = CollectionsKt.toSet((Iterable) $result16);
                    Iterable $this$filterTo$iv$iv = CollectionsKt.drop(frameList, 1);
                    $i$f$filter = 0;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (ElementFusion.Frame) element$iv$iv;
                        int $i$f$filter2 = $i$f$filter;
                        if (known.contains(it.getId())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $i$f$filter = $i$f$filter2;
                    }
                    Iterable $this$map$iv = CollectionsKt.take((List) destination$iv$iv, 12);
                    elementProbe = ElementProbe.this;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ElementFusion.Frame f = (ElementFusion.Frame) item$iv$iv;
                        Collection destination$iv$iv11 = destination$iv$iv2;
                        destination$iv$iv11.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new ElementProbe$run$2$3$1(elementProbe, f, null), 3, null));
                        owners = owners;
                        destination$iv$iv2 = destination$iv$iv11;
                    }
                    owners2 = owners;
                    this.L$0 = $this$coroutineScope;
                    this.L$1 = mainAx;
                    this.L$2 = refs2;
                    this.L$3 = frameList;
                    this.L$4 = owners2;
                    this.J$0 = tIds;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$coroutineScope2 = $this$coroutineScope;
                    frameList2 = frameList;
                    $result6 = objAwaitAll;
                    mainAx2 = mainAx;
                    refs3 = refs2;
                    owners3 = owners2;
                    $result7 = $result5;
                    Iterable $this$forEach$iv2 = CollectionsKt.filterNotNull((Iterable) $result6);
                    for (Object element$iv2 : $this$forEach$iv2) {
                        Pair pair4 = (Pair) element$iv2;
                        int id2 = ((Number) pair4.component1()).intValue();
                        String f2 = (String) pair4.component2();
                        owners3.put(Boxing.boxInt(id2), f2);
                        $result7 = $result7;
                    }
                    $result8 = $result7;
                    Iterable $this$map$iv2 = refs3;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        Ref it10 = (Ref) item$iv$iv2;
                        destination$iv$iv3.add(it10.getBackendId());
                    }
                    pageIds = (List) destination$iv$iv3;
                    ElementFusion.Input base = new ElementFusion.Input(this.$page.getElements(), pageIds, owners3, frameList2, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    wanted = ElementProbe.this.framesToRead(base, frameList2);
                    this.L$0 = $this$coroutineScope2;
                    this.L$1 = refs3;
                    this.L$2 = frameList2;
                    this.L$3 = owners3;
                    this.L$4 = pageIds;
                    this.L$5 = wanted;
                    this.J$0 = tIds;
                    this.label = 4;
                    objAwait2 = mainAx2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs4 = refs3;
                    $this$coroutineScope3 = $this$coroutineScope2;
                    frameList3 = frameList2;
                    wanted2 = wanted;
                    tIds2 = tIds;
                    pageIds2 = pageIds;
                    owners4 = owners3;
                    $result9 = objAwait2;
                    collection = (Collection) $result9;
                    Iterable $this$map$iv3 = wanted2;
                    elementProbe2 = ElementProbe.this;
                    int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
                    destination$iv$iv4 = new ArrayList($i$f$map);
                    $i$f$mapTo = 0;
                    for (it2 = $this$map$iv3.iterator(); it2.hasNext(); it2 = it2) {
                        Object item$iv$iv3 = it2.next();
                        int $i$f$mapTo3 = $i$f$mapTo;
                        String it11 = (String) item$iv$iv3;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, it11, null), 3, null));
                        $i$f$mapTo = $i$f$mapTo3;
                    }
                    this.L$0 = $this$coroutineScope3;
                    this.L$1 = refs4;
                    this.L$2 = frameList3;
                    this.L$3 = owners4;
                    this.L$4 = pageIds2;
                    this.L$5 = wanted2;
                    this.L$6 = collection;
                    this.J$0 = tIds2;
                    this.label = 5;
                    $result10 = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if ($result10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    for (ElementFusion.Candidate c : $this$forEach$iv$iv$iv) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it12 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it12), new Anchor(it12, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds5 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv4 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    for (Object item$iv$iv4 : $this$map$iv4) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed = (List) destination$iv$iv6;
                    Iterable $this$map$iv5 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    $i$f$mapTo2 = 0;
                    for (Object item$iv$iv5 : $this$map$iv5) {
                        ElementFusion.Input input = withAx2;
                        int i = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i, elementProbe4, null), 3, null));
                        withAx2 = input;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds5;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes2 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes2;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes2;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list4 = listCandidates;
                    list2 = list;
                    long j = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j;
                    list3 = list4;
                    Set listeners = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements = this.$page.getElements();
                    HashMap map = owners5;
                    List<Pair> $this$associate$iv = boxes;
                    $i$f$associate = 0;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv);
                    for (Pair it13 : $this$associate$iv) {
                        Pair pair5 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair5.getFirst(), pair5.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv2 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    for (Pair pair6 : $this$forEach$iv$iv$iv2) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p = (Placed) pair6.component2();
                        onTop = p.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input2 = new ElementFusion.Input(elements, pageIds3, map, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input2);
                    Map<String, Integer> backendIds = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv3 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv3.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry = (Map.Entry) it4.next();
                        Iterator it14 = it4;
                        ref = (String) entry.getKey();
                        int id3 = ((Number) entry.getValue()).intValue();
                        int $i$f$mapNotNull3 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id3));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull3;
                        it4 = it14;
                    }
                    Map refAnchors = MapsKt.toMap((List) destination$iv$iv10);
                    int size = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                        for (Object element$iv3 : $this$count$iv) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 && (count$iv = count$iv + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    } else {
                        count$iv = 0;
                    }
                    int size2 = frameList5.size();
                    int size3 = wanted4.size() + 1;
                    int size4 = list2.size();
                    int size5 = list3.size();
                    int size6 = refAnchors.size();
                    int size7 = listeners.size();
                    int omitted = result.getOmitted();
                    Companion companion = ElementProbe.INSTANCE;
                    long tAx4 = tAx3;
                    long tAx5 = this.$started;
                    String stats = "els=" + size + " matched=" + count$iv + " frames=" + size2 + "/" + size3 + " ax=" + size4 + " candidates=" + size5 + " added=" + size6 + " listeners=" + size7 + " omitted=" + omitted + " ms(ids=" + tIds4 + " ax=" + tAx4 + " total=" + companion.ms(tAx5) + ")";
                    return new Outcome.Fused(result, refAnchors, stats);
                case 1:
                    $result3 = $result;
                    Deferred mainAx4 = (Deferred) this.L$2;
                    Deferred frames3 = (Deferred) this.L$1;
                    CoroutineScope $this$coroutineScope5 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    $this$coroutineScope = $this$coroutineScope5;
                    frames = frames3;
                    mainAx = mainAx4;
                    $result2 = $result3;
                    refs = (List) $result3;
                    tIds = ElementProbe.INSTANCE.ms(this.$started);
                    this.L$0 = $this$coroutineScope;
                    this.L$1 = mainAx;
                    this.L$2 = refs;
                    this.J$0 = tIds;
                    this.label = 2;
                    objAwait = frames.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs2 = refs;
                    $result4 = objAwait;
                    frameList = (List) $result4;
                    owners = new HashMap();
                    Iterable $this$forEach$iv3 = refs2;
                    while (r12.hasNext()) {
                        r = (Ref) element$iv;
                        if (r.getBackendId() == null) {
                        }
                        $result2 = $result2;
                    }
                    $result5 = $result2;
                    Object $result17 = owners.values();
                    Intrinsics.checkNotNullExpressionValue($result17, "<get-values>(...)");
                    known = CollectionsKt.toSet((Iterable) $result17);
                    Iterable $this$filterTo$iv$iv2 = CollectionsKt.drop(frameList, 1);
                    $i$f$filter = 0;
                    destination$iv$iv = new ArrayList();
                    while (r13.hasNext()) {
                        it = (ElementFusion.Frame) element$iv$iv;
                        int $i$f$filter3 = $i$f$filter;
                        if (known.contains(it.getId())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $i$f$filter = $i$f$filter3;
                    }
                    Iterable $this$map$iv6 = CollectionsKt.take((List) destination$iv$iv, 12);
                    elementProbe = ElementProbe.this;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r22.hasNext()) {
                        ElementFusion.Frame f3 = (ElementFusion.Frame) item$iv$iv;
                        Collection destination$iv$iv12 = destination$iv$iv2;
                        destination$iv$iv12.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new ElementProbe$run$2$3$1(elementProbe, f3, null), 3, null));
                        owners = owners;
                        destination$iv$iv2 = destination$iv$iv12;
                    }
                    owners2 = owners;
                    this.L$0 = $this$coroutineScope;
                    this.L$1 = mainAx;
                    this.L$2 = refs2;
                    this.L$3 = frameList;
                    this.L$4 = owners2;
                    this.J$0 = tIds;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$coroutineScope2 = $this$coroutineScope;
                    frameList2 = frameList;
                    $result6 = objAwaitAll;
                    mainAx2 = mainAx;
                    refs3 = refs2;
                    owners3 = owners2;
                    $result7 = $result5;
                    Iterable $this$forEach$iv4 = CollectionsKt.filterNotNull((Iterable) $result6);
                    while (r12.hasNext()) {
                        Pair pair7 = (Pair) element$iv2;
                        int id4 = ((Number) pair7.component1()).intValue();
                        String f4 = (String) pair7.component2();
                        owners3.put(Boxing.boxInt(id4), f4);
                        $result7 = $result7;
                    }
                    $result8 = $result7;
                    Iterable $this$map$iv7 = refs3;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                    while (r13.hasNext()) {
                        Ref it15 = (Ref) item$iv$iv2;
                        destination$iv$iv3.add(it15.getBackendId());
                    }
                    pageIds = (List) destination$iv$iv3;
                    ElementFusion.Input base2 = new ElementFusion.Input(this.$page.getElements(), pageIds, owners3, frameList2, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    wanted = ElementProbe.this.framesToRead(base2, frameList2);
                    this.L$0 = $this$coroutineScope2;
                    this.L$1 = refs3;
                    this.L$2 = frameList2;
                    this.L$3 = owners3;
                    this.L$4 = pageIds;
                    this.L$5 = wanted;
                    this.J$0 = tIds;
                    this.label = 4;
                    objAwait2 = mainAx2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs4 = refs3;
                    $this$coroutineScope3 = $this$coroutineScope2;
                    frameList3 = frameList2;
                    wanted2 = wanted;
                    tIds2 = tIds;
                    pageIds2 = pageIds;
                    owners4 = owners3;
                    $result9 = objAwait2;
                    collection = (Collection) $result9;
                    Iterable $this$map$iv8 = wanted2;
                    elementProbe2 = ElementProbe.this;
                    int $i$f$map2 = CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10);
                    destination$iv$iv4 = new ArrayList($i$f$map2);
                    $i$f$mapTo = 0;
                    while (it2.hasNext()) {
                        Object item$iv$iv6 = it2.next();
                        int $i$f$mapTo4 = $i$f$mapTo;
                        String it16 = (String) item$iv$iv6;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, it16, null), 3, null));
                        $i$f$mapTo = $i$f$mapTo4;
                    }
                    this.L$0 = $this$coroutineScope3;
                    this.L$1 = refs4;
                    this.L$2 = frameList3;
                    this.L$3 = owners4;
                    this.L$4 = pageIds2;
                    this.L$5 = wanted2;
                    this.L$6 = collection;
                    this.J$0 = tIds2;
                    this.label = 5;
                    $result10 = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if ($result10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv4 = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    while (r22.hasNext()) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it17 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it17), new Anchor(it17, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds6 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv9 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                    while (r15.hasNext()) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed2 = (List) destination$iv$iv6;
                    Iterable $this$map$iv10 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                    $i$f$mapTo2 = 0;
                    while (r15.hasNext()) {
                        ElementFusion.Input input3 = withAx2;
                        int i2 = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i2, elementProbe4, null), 3, null));
                        withAx2 = input3;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds6;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed2, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes3 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes3;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes3;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list5 = listCandidates;
                    list2 = list;
                    long j2 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j2;
                    list3 = list5;
                    Set listeners2 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements2 = this.$page.getElements();
                    HashMap map2 = owners5;
                    List<Pair> $this$associate$iv2 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv2);
                    while (r17.hasNext()) {
                        Pair pair8 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair8.getFirst(), pair8.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv5 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p2 = (Placed) pair6.component2();
                        onTop = p2.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt2 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt2, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input4 = new ElementFusion.Input(elements2, pageIds3, map2, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners2, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input4);
                    Map<String, Integer> backendIds2 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds2.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv6 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv6.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it4.next();
                        Iterator it18 = it4;
                        ref = (String) entry2.getKey();
                        int id5 = ((Number) entry2.getValue()).intValue();
                        int $i$f$mapNotNull4 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id5));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull4;
                        it4 = it18;
                    }
                    Map refAnchors2 = MapsKt.toMap((List) destination$iv$iv10);
                    int size8 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size9 = frameList5.size();
                    int size10 = wanted4.size() + 1;
                    int size11 = list2.size();
                    int size12 = list3.size();
                    int size13 = refAnchors2.size();
                    int size14 = listeners2.size();
                    int omitted2 = result.getOmitted();
                    Companion companion2 = ElementProbe.INSTANCE;
                    long tAx6 = tAx3;
                    long tAx7 = this.$started;
                    String stats2 = "els=" + size8 + " matched=" + count$iv + " frames=" + size9 + "/" + size10 + " ax=" + size11 + " candidates=" + size12 + " added=" + size13 + " listeners=" + size14 + " omitted=" + omitted2 + " ms(ids=" + tIds4 + " ax=" + tAx6 + " total=" + companion2.ms(tAx7) + ")";
                    return new Outcome.Fused(result, refAnchors2, stats2);
                case 2:
                    $result4 = $result;
                    long tIds7 = this.J$0;
                    refs2 = (List) this.L$2;
                    Deferred mainAx5 = (Deferred) this.L$1;
                    CoroutineScope $this$coroutineScope6 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    $result2 = $result4;
                    mainAx = mainAx5;
                    $this$coroutineScope = $this$coroutineScope6;
                    tIds = tIds7;
                    frameList = (List) $result4;
                    owners = new HashMap();
                    Iterable $this$forEach$iv5 = refs2;
                    while (r12.hasNext()) {
                        r = (Ref) element$iv;
                        if (r.getBackendId() == null) {
                        }
                        $result2 = $result2;
                    }
                    $result5 = $result2;
                    Object $result18 = owners.values();
                    Intrinsics.checkNotNullExpressionValue($result18, "<get-values>(...)");
                    known = CollectionsKt.toSet((Iterable) $result18);
                    Iterable $this$filterTo$iv$iv3 = CollectionsKt.drop(frameList, 1);
                    $i$f$filter = 0;
                    destination$iv$iv = new ArrayList();
                    while (r13.hasNext()) {
                        it = (ElementFusion.Frame) element$iv$iv;
                        int $i$f$filter4 = $i$f$filter;
                        if (known.contains(it.getId())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $i$f$filter = $i$f$filter4;
                    }
                    Iterable $this$map$iv11 = CollectionsKt.take((List) destination$iv$iv, 12);
                    elementProbe = ElementProbe.this;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                    while (r22.hasNext()) {
                        ElementFusion.Frame f5 = (ElementFusion.Frame) item$iv$iv;
                        Collection destination$iv$iv13 = destination$iv$iv2;
                        destination$iv$iv13.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new ElementProbe$run$2$3$1(elementProbe, f5, null), 3, null));
                        owners = owners;
                        destination$iv$iv2 = destination$iv$iv13;
                    }
                    owners2 = owners;
                    this.L$0 = $this$coroutineScope;
                    this.L$1 = mainAx;
                    this.L$2 = refs2;
                    this.L$3 = frameList;
                    this.L$4 = owners2;
                    this.J$0 = tIds;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$coroutineScope2 = $this$coroutineScope;
                    frameList2 = frameList;
                    $result6 = objAwaitAll;
                    mainAx2 = mainAx;
                    refs3 = refs2;
                    owners3 = owners2;
                    $result7 = $result5;
                    Iterable $this$forEach$iv6 = CollectionsKt.filterNotNull((Iterable) $result6);
                    while (r12.hasNext()) {
                        Pair pair9 = (Pair) element$iv2;
                        int id6 = ((Number) pair9.component1()).intValue();
                        String f6 = (String) pair9.component2();
                        owners3.put(Boxing.boxInt(id6), f6);
                        $result7 = $result7;
                    }
                    $result8 = $result7;
                    Iterable $this$map$iv12 = refs3;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
                    while (r13.hasNext()) {
                        Ref it19 = (Ref) item$iv$iv2;
                        destination$iv$iv3.add(it19.getBackendId());
                    }
                    pageIds = (List) destination$iv$iv3;
                    ElementFusion.Input base3 = new ElementFusion.Input(this.$page.getElements(), pageIds, owners3, frameList2, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    wanted = ElementProbe.this.framesToRead(base3, frameList2);
                    this.L$0 = $this$coroutineScope2;
                    this.L$1 = refs3;
                    this.L$2 = frameList2;
                    this.L$3 = owners3;
                    this.L$4 = pageIds;
                    this.L$5 = wanted;
                    this.J$0 = tIds;
                    this.label = 4;
                    objAwait2 = mainAx2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs4 = refs3;
                    $this$coroutineScope3 = $this$coroutineScope2;
                    frameList3 = frameList2;
                    wanted2 = wanted;
                    tIds2 = tIds;
                    pageIds2 = pageIds;
                    owners4 = owners3;
                    $result9 = objAwait2;
                    collection = (Collection) $result9;
                    Iterable $this$map$iv13 = wanted2;
                    elementProbe2 = ElementProbe.this;
                    int $i$f$map3 = CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10);
                    destination$iv$iv4 = new ArrayList($i$f$map3);
                    $i$f$mapTo = 0;
                    while (it2.hasNext()) {
                        Object item$iv$iv7 = it2.next();
                        int $i$f$mapTo5 = $i$f$mapTo;
                        String it110 = (String) item$iv$iv7;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, it110, null), 3, null));
                        $i$f$mapTo = $i$f$mapTo5;
                    }
                    this.L$0 = $this$coroutineScope3;
                    this.L$1 = refs4;
                    this.L$2 = frameList3;
                    this.L$3 = owners4;
                    this.L$4 = pageIds2;
                    this.L$5 = wanted2;
                    this.L$6 = collection;
                    this.J$0 = tIds2;
                    this.label = 5;
                    $result10 = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if ($result10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv7 = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    while (r22.hasNext()) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it111 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it111), new Anchor(it111, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds8 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv14 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
                    while (r15.hasNext()) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed3 = (List) destination$iv$iv6;
                    Iterable $this$map$iv15 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv15, 10));
                    $i$f$mapTo2 = 0;
                    while (r15.hasNext()) {
                        ElementFusion.Input input5 = withAx2;
                        int i3 = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i3, elementProbe4, null), 3, null));
                        withAx2 = input5;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds8;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed3, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes4 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes4;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes4;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list6 = listCandidates;
                    list2 = list;
                    long j3 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j3;
                    list3 = list6;
                    Set listeners3 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements3 = this.$page.getElements();
                    HashMap map3 = owners5;
                    List<Pair> $this$associate$iv3 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv3, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv3);
                    while (r17.hasNext()) {
                        Pair pair10 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair10.getFirst(), pair10.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv8 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p3 = (Placed) pair6.component2();
                        onTop = p3.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt3 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt3, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input6 = new ElementFusion.Input(elements3, pageIds3, map3, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners3, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input6);
                    Map<String, Integer> backendIds3 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds3.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv9 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv9.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it4.next();
                        Iterator it112 = it4;
                        ref = (String) entry3.getKey();
                        int id7 = ((Number) entry3.getValue()).intValue();
                        int $i$f$mapNotNull5 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id7));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull5;
                        it4 = it112;
                    }
                    Map refAnchors3 = MapsKt.toMap((List) destination$iv$iv10);
                    int size15 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size16 = frameList5.size();
                    int size17 = wanted4.size() + 1;
                    int size18 = list2.size();
                    int size19 = list3.size();
                    int size110 = refAnchors3.size();
                    int size111 = listeners3.size();
                    int omitted3 = result.getOmitted();
                    Companion companion3 = ElementProbe.INSTANCE;
                    long tAx8 = tAx3;
                    long tAx9 = this.$started;
                    String stats3 = "els=" + size15 + " matched=" + count$iv + " frames=" + size16 + "/" + size17 + " ax=" + size18 + " candidates=" + size19 + " added=" + size110 + " listeners=" + size111 + " omitted=" + omitted3 + " ms(ids=" + tIds4 + " ax=" + tAx8 + " total=" + companion3.ms(tAx9) + ")";
                    return new Outcome.Fused(result, refAnchors3, stats3);
                case 3:
                    $result6 = $result;
                    long tIds9 = this.J$0;
                    owners3 = (HashMap) this.L$4;
                    frameList2 = (List) this.L$3;
                    List refs5 = (List) this.L$2;
                    Deferred mainAx6 = (Deferred) this.L$1;
                    $this$coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result6);
                    mainAx2 = mainAx6;
                    $result7 = $result6;
                    refs3 = refs5;
                    tIds = tIds9;
                    Iterable $this$forEach$iv7 = CollectionsKt.filterNotNull((Iterable) $result6);
                    while (r12.hasNext()) {
                        Pair pair11 = (Pair) element$iv2;
                        int id8 = ((Number) pair11.component1()).intValue();
                        String f7 = (String) pair11.component2();
                        owners3.put(Boxing.boxInt(id8), f7);
                        $result7 = $result7;
                    }
                    $result8 = $result7;
                    Iterable $this$map$iv16 = refs3;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv16, 10));
                    while (r13.hasNext()) {
                        Ref it113 = (Ref) item$iv$iv2;
                        destination$iv$iv3.add(it113.getBackendId());
                    }
                    pageIds = (List) destination$iv$iv3;
                    ElementFusion.Input base4 = new ElementFusion.Input(this.$page.getElements(), pageIds, owners3, frameList2, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    wanted = ElementProbe.this.framesToRead(base4, frameList2);
                    this.L$0 = $this$coroutineScope2;
                    this.L$1 = refs3;
                    this.L$2 = frameList2;
                    this.L$3 = owners3;
                    this.L$4 = pageIds;
                    this.L$5 = wanted;
                    this.J$0 = tIds;
                    this.label = 4;
                    objAwait2 = mainAx2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    refs4 = refs3;
                    $this$coroutineScope3 = $this$coroutineScope2;
                    frameList3 = frameList2;
                    wanted2 = wanted;
                    tIds2 = tIds;
                    pageIds2 = pageIds;
                    owners4 = owners3;
                    $result9 = objAwait2;
                    collection = (Collection) $result9;
                    Iterable $this$map$iv17 = wanted2;
                    elementProbe2 = ElementProbe.this;
                    int $i$f$map4 = CollectionsKt.collectionSizeOrDefault($this$map$iv17, 10);
                    destination$iv$iv4 = new ArrayList($i$f$map4);
                    $i$f$mapTo = 0;
                    while (it2.hasNext()) {
                        Object item$iv$iv8 = it2.next();
                        int $i$f$mapTo6 = $i$f$mapTo;
                        String it114 = (String) item$iv$iv8;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, it114, null), 3, null));
                        $i$f$mapTo = $i$f$mapTo6;
                    }
                    this.L$0 = $this$coroutineScope3;
                    this.L$1 = refs4;
                    this.L$2 = frameList3;
                    this.L$3 = owners4;
                    this.L$4 = pageIds2;
                    this.L$5 = wanted2;
                    this.L$6 = collection;
                    this.J$0 = tIds2;
                    this.label = 5;
                    $result10 = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if ($result10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv10 = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    while (r22.hasNext()) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it115 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it115), new Anchor(it115, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds10 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv18 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv18, 10));
                    while (r15.hasNext()) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed4 = (List) destination$iv$iv6;
                    Iterable $this$map$iv19 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv19, 10));
                    $i$f$mapTo2 = 0;
                    while (r15.hasNext()) {
                        ElementFusion.Input input7 = withAx2;
                        int i4 = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i4, elementProbe4, null), 3, null));
                        withAx2 = input7;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds10;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed4, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes5 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes5;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes5;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list7 = listCandidates;
                    list2 = list;
                    long j4 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j4;
                    list3 = list7;
                    Set listeners4 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements4 = this.$page.getElements();
                    HashMap map4 = owners5;
                    List<Pair> $this$associate$iv4 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv4, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv4);
                    while (r17.hasNext()) {
                        Pair pair12 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair12.getFirst(), pair12.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv11 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p4 = (Placed) pair6.component2();
                        onTop = p4.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt4 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt4, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input8 = new ElementFusion.Input(elements4, pageIds3, map4, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners4, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input8);
                    Map<String, Integer> backendIds4 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds4.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv12 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv12.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it4.next();
                        Iterator it116 = it4;
                        ref = (String) entry4.getKey();
                        int id9 = ((Number) entry4.getValue()).intValue();
                        int $i$f$mapNotNull6 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id9));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull6;
                        it4 = it116;
                    }
                    Map refAnchors4 = MapsKt.toMap((List) destination$iv$iv10);
                    int size112 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size113 = frameList5.size();
                    int size114 = wanted4.size() + 1;
                    int size115 = list2.size();
                    int size116 = list3.size();
                    int size117 = refAnchors4.size();
                    int size118 = listeners4.size();
                    int omitted4 = result.getOmitted();
                    Companion companion4 = ElementProbe.INSTANCE;
                    long tAx10 = tAx3;
                    long tAx11 = this.$started;
                    String stats4 = "els=" + size112 + " matched=" + count$iv + " frames=" + size113 + "/" + size114 + " ax=" + size115 + " candidates=" + size116 + " added=" + size117 + " listeners=" + size118 + " omitted=" + omitted4 + " ms(ids=" + tIds4 + " ax=" + tAx10 + " total=" + companion4.ms(tAx11) + ")";
                    return new Outcome.Fused(result, refAnchors4, stats4);
                case 4:
                    $result9 = $result;
                    tIds2 = this.J$0;
                    List wanted5 = (List) this.L$5;
                    List pageIds4 = (List) this.L$4;
                    HashMap owners6 = (HashMap) this.L$3;
                    List frameList6 = (List) this.L$2;
                    List refs6 = (List) this.L$1;
                    CoroutineScope $this$coroutineScope7 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result9);
                    $result8 = $result9;
                    $this$coroutineScope3 = $this$coroutineScope7;
                    refs4 = refs6;
                    frameList3 = frameList6;
                    owners4 = owners6;
                    pageIds2 = pageIds4;
                    wanted2 = wanted5;
                    collection = (Collection) $result9;
                    Iterable $this$map$iv110 = wanted2;
                    elementProbe2 = ElementProbe.this;
                    int $i$f$map5 = CollectionsKt.collectionSizeOrDefault($this$map$iv110, 10);
                    destination$iv$iv4 = new ArrayList($i$f$map5);
                    $i$f$mapTo = 0;
                    while (it2.hasNext()) {
                        Object item$iv$iv9 = it2.next();
                        int $i$f$mapTo7 = $i$f$mapTo;
                        String it117 = (String) item$iv$iv9;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, it117, null), 3, null));
                        $i$f$mapTo = $i$f$mapTo7;
                    }
                    this.L$0 = $this$coroutineScope3;
                    this.L$1 = refs4;
                    this.L$2 = frameList3;
                    this.L$3 = owners4;
                    this.L$4 = pageIds2;
                    this.L$5 = wanted2;
                    this.L$6 = collection;
                    this.J$0 = tIds2;
                    this.label = 5;
                    $result10 = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if ($result10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv13 = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    while (r22.hasNext()) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it118 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it118), new Anchor(it118, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds11 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv111 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv111, 10));
                    while (r15.hasNext()) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed5 = (List) destination$iv$iv6;
                    Iterable $this$map$iv112 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv112, 10));
                    $i$f$mapTo2 = 0;
                    while (r15.hasNext()) {
                        ElementFusion.Input input9 = withAx2;
                        int i5 = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i5, elementProbe4, null), 3, null));
                        withAx2 = input9;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds11;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed5, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes6 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes6;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes6;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list8 = listCandidates;
                    list2 = list;
                    long j5 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j5;
                    list3 = list8;
                    Set listeners5 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements5 = this.$page.getElements();
                    HashMap map5 = owners5;
                    List<Pair> $this$associate$iv5 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv5 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv5, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv5);
                    while (r17.hasNext()) {
                        Pair pair13 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair13.getFirst(), pair13.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv14 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p5 = (Placed) pair6.component2();
                        onTop = p5.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt5 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt5, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input10 = new ElementFusion.Input(elements5, pageIds3, map5, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners5, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input10);
                    Map<String, Integer> backendIds5 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds5.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv15 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv15.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry5 = (Map.Entry) it4.next();
                        Iterator it119 = it4;
                        ref = (String) entry5.getKey();
                        int id10 = ((Number) entry5.getValue()).intValue();
                        int $i$f$mapNotNull7 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id10));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull7;
                        it4 = it119;
                    }
                    Map refAnchors5 = MapsKt.toMap((List) destination$iv$iv10);
                    int size119 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size1110 = frameList5.size();
                    int size1111 = wanted4.size() + 1;
                    int size1112 = list2.size();
                    int size1113 = list3.size();
                    int size1114 = refAnchors5.size();
                    int size1115 = listeners5.size();
                    int omitted5 = result.getOmitted();
                    Companion companion5 = ElementProbe.INSTANCE;
                    long tAx12 = tAx3;
                    long tAx13 = this.$started;
                    String stats5 = "els=" + size119 + " matched=" + count$iv + " frames=" + size1110 + "/" + size1111 + " ax=" + size1112 + " candidates=" + size1113 + " added=" + size1114 + " listeners=" + size1115 + " omitted=" + omitted5 + " ms(ids=" + tIds4 + " ax=" + tAx12 + " total=" + companion5.ms(tAx13) + ")";
                    return new Outcome.Fused(result, refAnchors5, stats5);
                case 5:
                    $result10 = $result;
                    tIds2 = this.J$0;
                    collection = (Collection) this.L$6;
                    wanted2 = (List) this.L$5;
                    pageIds2 = (List) this.L$4;
                    owners4 = (HashMap) this.L$3;
                    frameList3 = (List) this.L$2;
                    refs4 = (List) this.L$1;
                    $this$coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result10);
                    $result8 = $result10;
                    listPlus = CollectionsKt.plus(collection, (Iterable) CollectionsKt.flatten((Iterable) $result10));
                    tAx = ElementProbe.INSTANCE.ms(this.$started);
                    withAx = new ElementFusion.Input(this.$page.getElements(), pageIds2, owners4, frameList3, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(withAx);
                    List<ElementFusion.Candidate> $this$forEach$iv$iv$iv16 = listCandidates;
                    destination$iv$iv5 = new ArrayList();
                    while (r22.hasNext()) {
                        backendId = c.getNode().getBackendId();
                        if (backendId != null) {
                            int it1110 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(it1110), new Anchor(it1110, ElementFusion.INSTANCE.subtreeIds(listPlus, c.getNode()), c.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv5.add(pair);
                        }
                        tAx = tAx;
                        tIds2 = tIds2;
                        wanted2 = wanted2;
                    }
                    long tIds12 = tIds2;
                    tAx2 = tAx;
                    wanted3 = wanted2;
                    anchors = MapsKt.toMap((List) destination$iv$iv5);
                    List<ElementFusion.Candidate> $this$map$iv113 = listCandidates;
                    elementProbe3 = ElementProbe.this;
                    destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv113, 10));
                    while (r15.hasNext()) {
                        destination$iv$iv6.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) item$iv$iv4, elementProbe3, anchors, withAx, null), 3, null));
                    }
                    List placed6 = (List) destination$iv$iv6;
                    Iterable $this$map$iv114 = ElementFusion.INSTANCE.listenerProbes(withAx);
                    elementProbe4 = ElementProbe.this;
                    withAx2 = null;
                    destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv114, 10));
                    $i$f$mapTo2 = 0;
                    while (r15.hasNext()) {
                        ElementFusion.Input input11 = withAx2;
                        int i6 = ((Number) item$iv$iv5).intValue();
                        destination$iv$iv7.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope3, null, null, new ElementProbe$run$2$heard$1$1(refs4, i6, elementProbe4, null), 3, null));
                        withAx2 = input11;
                        $i$f$mapTo2 = $i$f$mapTo2;
                    }
                    heard = (List) destination$iv$iv7;
                    this.L$0 = frameList3;
                    this.L$1 = owners4;
                    this.L$2 = pageIds2;
                    this.L$3 = wanted3;
                    this.L$4 = listPlus;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors;
                    this.L$7 = heard;
                    tIds3 = tIds12;
                    this.J$0 = tIds3;
                    this.J$1 = tAx2;
                    this.label = 6;
                    objAwaitAll2 = AwaitKt.awaitAll(placed6, this);
                    obj = coroutine_suspended;
                    if (objAwaitAll2 == obj) {
                        return obj;
                    }
                    list = listPlus;
                    frameList4 = frameList3;
                    $result11 = objAwaitAll2;
                    anchors2 = anchors;
                    owners5 = owners4;
                    $result12 = $result8;
                    heard2 = heard;
                    wanted4 = wanted3;
                    pageIds3 = pageIds2;
                    tAx3 = tAx2;
                    List boxes7 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes7;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes7;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list9 = listCandidates;
                    list2 = list;
                    long j6 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j6;
                    list3 = list9;
                    Set listeners6 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements6 = this.$page.getElements();
                    HashMap map6 = owners5;
                    List<Pair> $this$associate$iv6 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv6 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv6, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv6);
                    while (r17.hasNext()) {
                        Pair pair14 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair14.getFirst(), pair14.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv17 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p6 = (Placed) pair6.component2();
                        onTop = p6.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt6 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt6, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input12 = new ElementFusion.Input(elements6, pageIds3, map6, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners6, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input12);
                    Map<String, Integer> backendIds6 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds6.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv18 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv18.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry6 = (Map.Entry) it4.next();
                        Iterator it1111 = it4;
                        ref = (String) entry6.getKey();
                        int id11 = ((Number) entry6.getValue()).intValue();
                        int $i$f$mapNotNull8 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id11));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull8;
                        it4 = it1111;
                    }
                    Map refAnchors6 = MapsKt.toMap((List) destination$iv$iv10);
                    int size1116 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size1117 = frameList5.size();
                    int size1118 = wanted4.size() + 1;
                    int size1119 = list2.size();
                    int size11110 = list3.size();
                    int size11111 = refAnchors6.size();
                    int size11112 = listeners6.size();
                    int omitted6 = result.getOmitted();
                    Companion companion6 = ElementProbe.INSTANCE;
                    long tAx14 = tAx3;
                    long tAx15 = this.$started;
                    String stats6 = "els=" + size1116 + " matched=" + count$iv + " frames=" + size1117 + "/" + size1118 + " ax=" + size1119 + " candidates=" + size11110 + " added=" + size11111 + " listeners=" + size11112 + " omitted=" + omitted6 + " ms(ids=" + tIds4 + " ax=" + tAx14 + " total=" + companion6.ms(tAx15) + ")";
                    return new Outcome.Fused(result, refAnchors6, stats6);
                case 6:
                    $result11 = $result;
                    long tAx16 = this.J$1;
                    long tIds13 = this.J$0;
                    heard2 = (List) this.L$7;
                    anchors2 = (Map) this.L$6;
                    List<ElementFusion.Candidate> list10 = (List) this.L$5;
                    List<ElementFusion.AxNode> list11 = (List) this.L$4;
                    List wanted6 = (List) this.L$3;
                    List pageIds5 = (List) this.L$2;
                    HashMap owners7 = (HashMap) this.L$1;
                    frameList4 = (List) this.L$0;
                    ResultKt.throwOnFailure($result11);
                    list = list11;
                    obj = coroutine_suspended;
                    $result12 = $result11;
                    owners5 = owners7;
                    pageIds3 = pageIds5;
                    wanted4 = wanted6;
                    listCandidates = list10;
                    tIds3 = tIds13;
                    tAx3 = tAx16;
                    List boxes8 = CollectionsKt.filterNotNull((Iterable) $result11);
                    $result13 = $result12;
                    this.L$0 = frameList4;
                    this.L$1 = owners5;
                    this.L$2 = pageIds3;
                    this.L$3 = wanted4;
                    this.L$4 = list;
                    this.L$5 = listCandidates;
                    this.L$6 = anchors2;
                    this.L$7 = boxes8;
                    this.J$0 = tIds3;
                    this.J$1 = tAx3;
                    boxes = boxes8;
                    this.label = 7;
                    $result14 = AwaitKt.awaitAll((Collection) heard2, this);
                    if ($result14 == obj) {
                        return obj;
                    }
                    $result15 = $result13;
                    frameList5 = frameList4;
                    List<ElementFusion.Candidate> list12 = listCandidates;
                    list2 = list;
                    long j7 = tIds3;
                    anchors3 = anchors2;
                    tIds4 = j7;
                    list3 = list12;
                    Set listeners7 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements7 = this.$page.getElements();
                    HashMap map7 = owners5;
                    List<Pair> $this$associate$iv7 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv7 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv7, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv7);
                    while (r17.hasNext()) {
                        Pair pair15 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair15.getFirst(), pair15.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv19 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p7 = (Placed) pair6.component2();
                        onTop = p7.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt7 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt7, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input13 = new ElementFusion.Input(elements7, pageIds3, map7, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners7, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input13);
                    Map<String, Integer> backendIds7 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds7.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv110 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv110.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry7 = (Map.Entry) it4.next();
                        Iterator it1112 = it4;
                        ref = (String) entry7.getKey();
                        int id12 = ((Number) entry7.getValue()).intValue();
                        int $i$f$mapNotNull9 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id12));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull9;
                        it4 = it1112;
                    }
                    Map refAnchors7 = MapsKt.toMap((List) destination$iv$iv10);
                    int size11113 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size11114 = frameList5.size();
                    int size11115 = wanted4.size() + 1;
                    int size11116 = list2.size();
                    int size11117 = list3.size();
                    int size11118 = refAnchors7.size();
                    int size11119 = listeners7.size();
                    int omitted7 = result.getOmitted();
                    Companion companion7 = ElementProbe.INSTANCE;
                    long tAx17 = tAx3;
                    long tAx18 = this.$started;
                    String stats7 = "els=" + size11113 + " matched=" + count$iv + " frames=" + size11114 + "/" + size11115 + " ax=" + size11116 + " candidates=" + size11117 + " added=" + size11118 + " listeners=" + size11119 + " omitted=" + omitted7 + " ms(ids=" + tIds4 + " ax=" + tAx17 + " total=" + companion7.ms(tAx18) + ")";
                    return new Outcome.Fused(result, refAnchors7, stats7);
                case 7:
                    $result14 = $result;
                    tAx3 = this.J$1;
                    tIds4 = this.J$0;
                    List boxes9 = (List) this.L$7;
                    anchors3 = (Map) this.L$6;
                    list3 = (List) this.L$5;
                    list2 = (List) this.L$4;
                    wanted4 = (List) this.L$3;
                    pageIds3 = (List) this.L$2;
                    owners5 = (HashMap) this.L$1;
                    frameList5 = (List) this.L$0;
                    ResultKt.throwOnFailure($result14);
                    boxes = boxes9;
                    $result15 = $result14;
                    Set listeners8 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) $result14));
                    List<UiElement> elements8 = this.$page.getElements();
                    HashMap map8 = owners5;
                    List<Pair> $this$associate$iv8 = boxes;
                    $i$f$associate = 0;
                    int capacity$iv8 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv8, 10)), 16);
                    destination$iv$iv8 = new LinkedHashMap(capacity$iv8);
                    while (r17.hasNext()) {
                        Pair pair16 = TuplesKt.to(it13.getFirst(), ((Placed) it13.getSecond()).getBox());
                        destination$iv$iv8.put(pair16.getFirst(), pair16.getSecond());
                        $i$f$associate = $i$f$associate;
                    }
                    List<Pair> $this$forEach$iv$iv$iv111 = boxes;
                    $i$f$mapNotNull = 0;
                    destination$iv$iv9 = new ArrayList();
                    while (r21.hasNext()) {
                        id = ((Number) pair6.component1()).intValue();
                        Placed p8 = (Placed) pair6.component2();
                        onTop = p8.getOnTop();
                        if (onTop != null) {
                            it8 = onTop.booleanValue();
                            Integer numBoxInt8 = Boxing.boxInt(id);
                            if (it8) {
                                it9 = true;
                            } else {
                                it9 = false;
                            }
                            pair3 = TuplesKt.to(numBoxInt8, Boxing.boxBoolean(it9));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            destination$iv$iv9.add(pair3);
                        }
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    ElementFusion.Input input14 = new ElementFusion.Input(elements8, pageIds3, map8, frameList5, list2, destination$iv$iv8, MapsKt.toMap((List) destination$iv$iv9), listeners8, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null);
                    result = ElementFusion.INSTANCE.fuse(input14);
                    Map<String, Integer> backendIds8 = result.getBackendIds();
                    $i$f$filterKeys = 0;
                    result$iv = new LinkedHashMap();
                    it3 = backendIds8.entrySet().iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        it3 = it3;
                        it7 = next.getKey();
                        $i$f$filterKeys = $i$f$filterKeys;
                        if (result.getOrigins().get(it7) == ElementFusion.Origin.AX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            result$iv.put(next.getKey(), next.getValue());
                        }
                    }
                    LinkedHashMap $this$forEach$iv$iv$iv112 = result$iv;
                    $i$f$mapNotNull2 = 0;
                    destination$iv$iv10 = new ArrayList();
                    it4 = $this$forEach$iv$iv$iv112.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry8 = (Map.Entry) it4.next();
                        Iterator it1113 = it4;
                        ref = (String) entry8.getKey();
                        int id13 = ((Number) entry8.getValue()).intValue();
                        int $i$f$mapNotNull10 = $i$f$mapNotNull2;
                        it6 = (Anchor) anchors3.get(Boxing.boxInt(id13));
                        if (it6 != null) {
                            pair2 = TuplesKt.to(ref, it6);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            destination$iv$iv10.add(pair2);
                        }
                        $i$f$mapNotNull2 = $i$f$mapNotNull10;
                        it4 = it1113;
                    }
                    Map refAnchors8 = MapsKt.toMap((List) destination$iv$iv10);
                    int size111110 = this.$page.getElements().size();
                    $this$count$iv = pageIds3;
                    if ($this$count$iv instanceof Collection) {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        count$iv = 0;
                        while (r17.hasNext()) {
                            it5 = (Integer) element$iv3;
                            if (it5 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    int size111111 = frameList5.size();
                    int size111112 = wanted4.size() + 1;
                    int size111113 = list2.size();
                    int size111114 = list3.size();
                    int size111115 = refAnchors8.size();
                    int size111116 = listeners8.size();
                    int omitted8 = result.getOmitted();
                    Companion companion8 = ElementProbe.INSTANCE;
                    long tAx19 = tAx3;
                    long tAx110 = this.$started;
                    String stats8 = "els=" + size111110 + " matched=" + count$iv + " frames=" + size111111 + "/" + size111112 + " ax=" + size111113 + " candidates=" + size111114 + " added=" + size111115 + " listeners=" + size111116 + " omitted=" + omitted8 + " ms(ids=" + tIds4 + " ax=" + tAx19 + " total=" + companion8.ms(tAx110) + ")";
                    return new Outcome.Fused(result, refAnchors8, stats8);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object run(ScreenSnapshot page, String refNodes, double scale, long started, Continuation<? super Outcome> continuation) {
        return CoroutineScopeKt.coroutineScope(new C11842(refNodes, page, started, scale, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> framesToRead(ElementFusion.Input input, List<ElementFusion.Frame> frames) {
        String p0;
        HashSet behind = new HashSet();
        Iterable $this$forEachIndexed$iv = input.getPageIds();
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer id = (Integer) item$iv;
            if (id != null && Intrinsics.areEqual(input.getPage().get(i).getRole(), "frame") && (p0 = input.getOwners().get(id)) != null) {
                behind.add(p0);
            }
            i = index$iv;
        }
        List<ElementFusion.Frame> $this$associate$iv = frames;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (ElementFusion.Frame it : $this$associate$iv) {
            Pair pair = TuplesKt.to(it.getId(), it.getParent());
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        Iterable $this$map$iv = CollectionsKt.drop(frames, 1);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((ElementFusion.Frame) item$iv$iv).getId());
        }
        Iterable rest = (List) destination$iv$iv2;
        Iterable $this$filter$iv = rest;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p1 = (String) element$iv$iv;
            if (framesToRead$underPlaceholder(behind, destination$iv$iv, p1)) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Collection collection = (List) destination$iv$iv3;
        Iterable $this$filterNot$iv = rest;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            String p2 = (String) element$iv$iv2;
            if (!framesToRead$underPlaceholder(behind, destination$iv$iv, p2)) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        return CollectionsKt.take(CollectionsKt.plus(collection, destination$iv$iv4), 12);
    }

    private static final boolean framesToRead$underPlaceholder(HashSet<String> hashSet, Map<String, String> map, String f) {
        String cur = f;
        int hops = 0;
        while (cur != null) {
            int hops2 = hops + 1;
            if (hops < 32) {
                if (hashSet.contains(cur)) {
                    return true;
                }
                cur = map.get(cur);
                hops = hops2;
            } else {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$refs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/cap/web/ElementProbe$Ref;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$refs$2", f = "ElementProbe.kt", i = {0, 1}, l = {150, 162, 182}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$0"})
    static final class C11832 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Ref>>, Object> {
        final /* synthetic */ int $expected;
        final /* synthetic */ String $expression;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11832(int i, String str, Continuation<? super C11832> continuation) {
            super(2, continuation);
            this.$expected = i;
            this.$expression = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11832 c11832 = ElementProbe.this.new C11832(this.$expected, this.$expression, continuation);
            c11832.L$0 = obj;
            return c11832;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Ref>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Ref>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Ref>> continuation) {
            return ((C11832) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:16:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:18:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:20:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:21:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:31:0x0115  */
        /* JADX WARN: Code duplicated, block: B:32:0x0118  */
        /* JADX WARN: Code duplicated, block: B:34:0x011b  */
        /* JADX WARN: Code duplicated, block: B:37:0x012a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0134  */
        /* JADX WARN: Code duplicated, block: B:40:0x0138  */
        /* JADX WARN: Code duplicated, block: B:58:0x0185  */
        /* JADX WARN: Code duplicated, block: B:62:0x0192  */
        /* JADX WARN: Code duplicated, block: B:65:0x01b7 A[LOOP:1: B:63:0x01b1->B:65:0x01b7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:68:0x01f2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:69:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:71:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:73:0x021e  */
        /* JADX WARN: Code duplicated, block: B:77:0x022e  */
        /* JADX WARN: Code duplicated, block: B:80:0x013c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x0124 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object $result2;
            Object $result3;
            CoroutineScope $this$coroutineScope;
            JsonObject r;
            Object obj;
            JsonObject jsonObject;
            Object obj2;
            JsonObject jsonObject2;
            String arr;
            Object obj3;
            Object $result4;
            CoroutineScope $this$coroutineScope2;
            Object obj4;
            JsonArray props;
            HashMap byIndex;
            ElementProbe elementProbe;
            Collection destination$iv$iv;
            Iterator<Integer> it;
            Object objAwaitAll;
            JsonObject jsonObject3;
            String str;
            Integer intOrNull;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope3 = (CoroutineScope) this.L$0;
                    CdpSession cdpSession = ElementProbe.this.session;
                    String str3 = this.$expression;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "expression", str3);
                    JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv, "objectGroup", ElementProbe.GROUP);
                    JsonElementBuildersKt.put(builder$iv, NotificationCompat.GROUP_KEY_SILENT, Boxing.boxBoolean(true));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = ElementProbe.this.callTimeoutMs;
                    this.L$0 = $this$coroutineScope3;
                    this.label = 1;
                    Object objSend = cdpSession.send("Runtime.evaluate", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, this);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $result3 = objSend;
                    $this$coroutineScope = $this$coroutineScope3;
                    r = (JsonObject) $result3;
                    obj = r.get((Object) "exceptionDetails");
                    if (obj instanceof JsonObject) {
                        jsonObject = (JsonObject) obj;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        JsonObject it2 = jsonObject;
                        throw new CdpEvaluationException(it2);
                    }
                    obj2 = r.get((Object) "result");
                    if (obj2 instanceof JsonObject) {
                        jsonObject2 = (JsonObject) obj2;
                    } else {
                        jsonObject2 = null;
                    }
                    if (jsonObject2 != null || (arr = ElementProbe.INSTANCE.str(jsonObject2, "objectId")) == null) {
                        throw new Skip("page script has no ref table");
                    }
                    CdpSession cdpSession2 = ElementProbe.this.session;
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv2, "objectId", arr);
                    JsonElementBuildersKt.put(builder$iv2, "ownProperties", Boxing.boxBoolean(true));
                    Unit unit2 = Unit.INSTANCE;
                    JsonObject jsonObjectBuild2 = builder$iv2.build();
                    long j2 = ElementProbe.this.callTimeoutMs;
                    this.L$0 = $this$coroutineScope;
                    this.label = 2;
                    Object objSend2 = cdpSession2.send("Runtime.getProperties", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild2, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j2, this);
                    if (objSend2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj3 = objSend2;
                    $result4 = $result2;
                    $this$coroutineScope2 = $this$coroutineScope;
                    obj4 = ((JsonObject) obj3).get((Object) "result");
                    if (obj4 instanceof JsonArray) {
                        props = (JsonArray) obj4;
                    } else {
                        props = null;
                    }
                    if (props != null) {
                        throw new Skip("ref table unreadable");
                    }
                    byIndex = new HashMap();
                    for (JsonElement p : props) {
                        if (p instanceof JsonObject) {
                            jsonObject3 = (JsonObject) p;
                        } else {
                            jsonObject3 = null;
                        }
                        if (jsonObject3 == null) {
                            JsonObject o = jsonObject3;
                            str = ElementProbe.INSTANCE.str(o, HintConstants.AUTOFILL_HINT_NAME);
                            if (str == null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                                int i = intOrNull.intValue();
                                HashMap map = byIndex;
                                Integer numBoxInt = Boxing.boxInt(i);
                                Object obj5 = o.get((Object) "value");
                                JsonObject jsonObject4 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
                                if (jsonObject4 != null) {
                                    JsonObject it3 = jsonObject4;
                                    if (!Intrinsics.areEqual(ElementProbe.INSTANCE.str(it3, "subtype"), "node")) {
                                        jsonObject4 = null;
                                    }
                                    if (jsonObject4 != null) {
                                        str2 = ElementProbe.INSTANCE.str(jsonObject4, "objectId");
                                    } else {
                                        str2 = null;
                                    }
                                } else {
                                    str2 = null;
                                }
                                map.put(numBoxInt, str2);
                            }
                        }
                    }
                    if (byIndex.size() == this.$expected) {
                        throw new Skip("ref table has " + byIndex.size() + " entries, page tree has " + this.$expected);
                    }
                    Iterable $this$map$iv = RangesKt.until(0, this.$expected);
                    elementProbe = ElementProbe.this;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    it = $this$map$iv.iterator();
                    while (it.hasNext()) {
                        int item$iv$iv = ((IntIterator) it).nextInt();
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope2, null, null, new ElementProbe$refs$2$3$1(byIndex, item$iv$iv, elementProbe, null), 3, null));
                    }
                    this.L$0 = null;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objAwaitAll;
                case 1:
                    $result3 = $result;
                    CoroutineScope $this$coroutineScope4 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    $this$coroutineScope = $this$coroutineScope4;
                    $result2 = $result3;
                    r = (JsonObject) $result3;
                    obj = r.get((Object) "exceptionDetails");
                    if (obj instanceof JsonObject) {
                        jsonObject = (JsonObject) obj;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        JsonObject it4 = jsonObject;
                        throw new CdpEvaluationException(it4);
                    }
                    obj2 = r.get((Object) "result");
                    if (obj2 instanceof JsonObject) {
                        jsonObject2 = (JsonObject) obj2;
                    } else {
                        jsonObject2 = null;
                    }
                    if (jsonObject2 != null) {
                        break;
                    }
                    throw new Skip("page script has no ref table");
                case 2:
                    $result4 = $result;
                    CoroutineScope $this$coroutineScope5 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    $this$coroutineScope2 = $this$coroutineScope5;
                    obj3 = $result4;
                    obj4 = ((JsonObject) obj3).get((Object) "result");
                    if (obj4 instanceof JsonArray) {
                        props = (JsonArray) obj4;
                    } else {
                        props = null;
                    }
                    if (props != null) {
                        throw new Skip("ref table unreadable");
                    }
                    byIndex = new HashMap();
                    while (r8.hasNext()) {
                        if (p instanceof JsonObject) {
                            jsonObject3 = (JsonObject) p;
                        } else {
                            jsonObject3 = null;
                        }
                        if (jsonObject3 == null) {
                            JsonObject o2 = jsonObject3;
                            str = ElementProbe.INSTANCE.str(o2, HintConstants.AUTOFILL_HINT_NAME);
                            if (str == null) {
                            }
                        }
                    }
                    if (byIndex.size() == this.$expected) {
                        throw new Skip("ref table has " + byIndex.size() + " entries, page tree has " + this.$expected);
                    }
                    Iterable $this$map$iv2 = RangesKt.until(0, this.$expected);
                    elementProbe = ElementProbe.this;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    it = $this$map$iv2.iterator();
                    while (it.hasNext()) {
                        int item$iv$iv2 = ((IntIterator) it).nextInt();
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope2, null, null, new ElementProbe$refs$2$3$1(byIndex, item$iv$iv2, elementProbe, null), 3, null));
                    }
                    this.L$0 = null;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objAwaitAll;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refs(String expression, int expected, Continuation<? super List<Ref>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C11832(expected, expression, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object frameTree(Continuation<? super List<ElementFusion.Frame>> continuation) throws Throwable {
        C11781 c11781;
        Object objSend;
        if (continuation instanceof C11781) {
            c11781 = (C11781) continuation;
            if ((c11781.label & Integer.MIN_VALUE) != 0) {
                c11781.label -= Integer.MIN_VALUE;
            } else {
                c11781 = new C11781(continuation);
            }
        } else {
            c11781 = new C11781(continuation);
        }
        Object $result = c11781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11781.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CdpSession cdpSession = this.session;
                long j = this.callTimeoutMs;
                c11781.label = 1;
                objSend = cdpSession.send("Page.getFrameTree", (4 & 2) != 0 ? CdpSession.EMPTY : null, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, c11781);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = ((JsonObject) objSend).get((Object) "frameTree");
        JsonObject tree = obj instanceof JsonObject ? (JsonObject) obj : null;
        return tree == null ? CollectionsKt.emptyList() : INSTANCE.parseFrameTree(tree);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object frameOwner(String frameId, Continuation<? super Integer> continuation) {
        C11771 c11771;
        Object objM13175constructorimpl;
        Object obj;
        Companion companion;
        if (continuation instanceof C11771) {
            c11771 = (C11771) continuation;
            if ((c11771.label & Integer.MIN_VALUE) != 0) {
                c11771.label -= Integer.MIN_VALUE;
            } else {
                c11771 = new C11771(continuation);
            }
        } else {
            c11771 = new C11771(continuation);
        }
        C11771 c11772 = c11771;
        Object $result = c11772.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11772.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion2 = Result.INSTANCE;
                    ElementProbe $this$frameOwner_u24lambda_u246 = this;
                    Companion companion3 = INSTANCE;
                    CdpSession cdpSession = $this$frameOwner_u24lambda_u246.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "frameId", frameId);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = $this$frameOwner_u24lambda_u246.callTimeoutMs;
                    c11772.L$0 = companion3;
                    c11772.label = 1;
                    Object objSend = cdpSession.send("DOM.getFrameOwner", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, c11772);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objSend;
                    companion = companion3;
                    break;
                case 1:
                    companion = (Companion) c11772.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl(companion.m8698int((JsonObject) obj, "backendNodeId"));
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object axTree(String str, Continuation<? super List<ElementFusion.AxNode>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objM13175constructorimpl;
        String frameId;
        Object objSend;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    frameId = str;
                    Result.Companion companion = Result.INSTANCE;
                    ElementProbe $this$axTree_u24lambda_u249 = this;
                    CdpSession cdpSession = $this$axTree_u24lambda_u249.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "frameId", frameId);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = $this$axTree_u24lambda_u249.callTimeoutMs;
                    anonymousClass2.L$0 = frameId;
                    anonymousClass2.label = 1;
                    objSend = cdpSession.send("Accessibility.getFullAXTree", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, anonymousClass2);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                    break;
                case 1:
                    String frameId2 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    frameId = frameId2;
                    objSend = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ((JsonObject) objSend).get((Object) "nodes");
            JsonArray nodes = obj instanceof JsonArray ? (JsonArray) obj : null;
            Companion companion2 = INSTANCE;
            JsonArray jsonArrayEmptyList = nodes;
            if (jsonArrayEmptyList == null) {
                jsonArrayEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$forEach$iv$iv$iv = jsonArrayEmptyList;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                JsonElement it = (JsonElement) element$iv$iv;
                JsonObject jsonObject = it instanceof JsonObject ? (JsonObject) it : null;
                if (jsonObject != null) {
                    destination$iv$iv.add(jsonObject);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(companion2.parseAxTree((List) destination$iv$iv, frameId));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 == null) {
            return objM13175constructorimpl;
        }
        if (it2 instanceof CancellationException) {
            throw it2;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object listens(String objectId, Continuation<? super Boolean> continuation) throws Throwable {
        C11801 c11801;
        Object objM13175constructorimpl;
        Object objSend;
        Set<String> set;
        JsonObject jsonObject;
        if (continuation instanceof C11801) {
            c11801 = (C11801) continuation;
            if ((c11801.label & Integer.MIN_VALUE) != 0) {
                c11801.label -= Integer.MIN_VALUE;
            } else {
                c11801 = new C11801(continuation);
            }
        } else {
            c11801 = new C11801(continuation);
        }
        C11801 c11802 = c11801;
        Object $result = c11802.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        try {
            switch (c11802.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    ElementProbe $this$listens_u24lambda_u2413 = this;
                    CdpSession cdpSession = $this$listens_u24lambda_u2413.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "objectId", objectId);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = $this$listens_u24lambda_u2413.callTimeoutMs;
                    c11802.label = 1;
                    objSend = cdpSession.send("DOMDebugger.getEventListeners", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, c11802);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objSend = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ((JsonObject) objSend).get((Object) "listeners");
            JsonArray l = obj instanceof JsonArray ? (JsonArray) obj : null;
            JsonArray jsonArrayEmptyList = l;
            if (jsonArrayEmptyList == null) {
                jsonArrayEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$any$iv = jsonArrayEmptyList;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                do {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        JsonElement it2 = (JsonElement) element$iv;
                        set = POINTER_EVENTS;
                        jsonObject = it2 instanceof JsonObject ? (JsonObject) it2 : null;
                    } else {
                        z = false;
                    }
                } while (!CollectionsKt.contains(set, jsonObject != null ? INSTANCE.str(jsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) : null));
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it3 == null) {
            return objM13175constructorimpl;
        }
        if (it3 instanceof CancellationException) {
            throw it3;
        }
        return Boxing.boxBoolean(false);
    }

    public static /* synthetic */ Object place$default(ElementProbe elementProbe, Anchor anchor, ElementFusion.Box box, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            box = null;
        }
        return elementProbe.place(anchor, box, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0106  */
    /* JADX WARN: Code duplicated, block: B:34:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0114  */
    /* JADX WARN: Code duplicated, block: B:37:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x012a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0137  */
    /* JADX WARN: Code duplicated, block: B:42:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:51:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x018e  */
    /* JADX WARN: Code duplicated, block: B:54:0x019d  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0201  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0237  */
    /* JADX WARN: Code duplicated, block: B:75:0x023d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0240  */
    /* JADX WARN: Code duplicated, block: B:78:0x0249  */
    /* JADX WARN: Code duplicated, block: B:79:0x0254  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x025c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0269  */
    public final Object place(Anchor anchor, ElementFusion.Box clip, Continuation<? super Placed> continuation) {
        C11821 c11821;
        Object objBoxOf$default;
        ElementProbe elementProbe;
        ElementFusion.Box clip2;
        Anchor anchor2;
        ElementFusion.Box box;
        ElementFusion.Box box2;
        Pair<Double, Double> pairVisibleCenter;
        Pair<Double, Double> pair;
        ElementProbe elementProbe2;
        Integer hit;
        Anchor anchor3;
        ElementFusion.Box clip3;
        ElementFusion.Box box3;
        Object objHitAt;
        Object obj;
        double cx;
        double cy;
        Integer ownerId;
        ElementFusion.Box owner;
        Integer hit2;
        Anchor anchor4;
        ElementFusion.Box box4;
        Object objBoxOf;
        ElementProbe elementProbe3;
        ElementFusion.Box box5;
        ElementFusion.Box shifted;
        Pair<Double, Double> pairVisibleCenter2;
        Anchor anchor5;
        Integer num;
        Object objHitAt2;
        ElementFusion.Box box6;
        Object obj2;
        Pair<Double, Double> pair2;
        ElementFusion.Box shifted2;
        Boolean boolBoxBoolean;
        double cx2;
        double cy2;
        if (continuation instanceof C11821) {
            c11821 = (C11821) continuation;
            if ((c11821.label & Integer.MIN_VALUE) != 0) {
                c11821.label -= Integer.MIN_VALUE;
            } else {
                c11821 = new C11821(continuation);
            }
        } else {
            c11821 = new C11821(continuation);
        }
        Object $result = c11821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11821.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int backendId = anchor.getBackendId();
                c11821.L$0 = this;
                c11821.L$1 = anchor;
                c11821.L$2 = clip;
                c11821.label = 1;
                objBoxOf$default = boxOf$default(this, backendId, false, c11821, 2, null);
                if (objBoxOf$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                elementProbe = this;
                clip2 = clip;
                anchor2 = anchor;
                box = (ElementFusion.Box) objBoxOf$default;
                if (box == null) {
                    return null;
                }
                box2 = box;
                pairVisibleCenter = elementProbe.visibleCenter(box2, clip2);
                if (anchor2.getHits().isEmpty()) {
                    if (pairVisibleCenter != null) {
                        cx = pairVisibleCenter.getFirst().doubleValue();
                    } else {
                        cx = box2.getCx();
                    }
                    if (pairVisibleCenter != null) {
                        cy = pairVisibleCenter.getSecond().doubleValue();
                    } else {
                        cy = box2.getCy();
                    }
                    return new Placed(box2, null, cx, cy);
                }
                if (pairVisibleCenter != null) {
                    c11821.L$0 = elementProbe;
                    c11821.L$1 = anchor2;
                    c11821.L$2 = clip2;
                    c11821.L$3 = box2;
                    c11821.L$4 = pairVisibleCenter;
                    c11821.label = 2;
                    objHitAt = elementProbe.hitAt(pairVisibleCenter, c11821);
                    if (objHitAt == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objHitAt;
                    pair = pairVisibleCenter;
                    hit = (Integer) obj;
                    elementProbe2 = elementProbe;
                    anchor3 = anchor2;
                    clip3 = clip2;
                    box3 = box2;
                } else {
                    pair = pairVisibleCenter;
                    elementProbe2 = elementProbe;
                    hit = null;
                    anchor3 = anchor2;
                    clip3 = clip2;
                    box3 = box2;
                }
                if (pair == null && hit != null && anchor3.getHits().contains(hit)) {
                    return new Placed(box3, Boxing.boxBoolean(true), pair.getFirst().doubleValue(), pair.getSecond().doubleValue());
                }
                ownerId = anchor3.getOwnerId();
                if (ownerId != null) {
                    int it = ownerId.intValue();
                    c11821.L$0 = elementProbe2;
                    c11821.L$1 = anchor3;
                    c11821.L$2 = clip3;
                    c11821.L$3 = box3;
                    c11821.L$4 = pair;
                    c11821.L$5 = hit;
                    c11821.label = 3;
                    objBoxOf = elementProbe2.boxOf(it, true, c11821);
                    if (objBoxOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    elementProbe3 = elementProbe2;
                    owner = (ElementFusion.Box) objBoxOf;
                    elementProbe2 = elementProbe3;
                    ElementFusion.Box box7 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box7;
                } else {
                    owner = null;
                    ElementFusion.Box box8 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box8;
                }
                if (owner != null) {
                    shifted = new ElementFusion.Box(box4.getL() + owner.getL(), box4.getT() + owner.getT(), box4.getR() + owner.getL(), box4.getB() + owner.getT());
                    pairVisibleCenter2 = elementProbe2.visibleCenter(shifted, clip3);
                    if (pairVisibleCenter2 != null) {
                        c11821.L$0 = anchor4;
                        c11821.L$1 = box4;
                        c11821.L$2 = pair;
                        c11821.L$3 = hit2;
                        c11821.L$4 = shifted;
                        c11821.L$5 = pairVisibleCenter2;
                        c11821.label = 4;
                        objHitAt2 = elementProbe2.hitAt(pairVisibleCenter2, c11821);
                        if (objHitAt2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anchor5 = anchor4;
                        box6 = box4;
                        obj2 = objHitAt2;
                        pair2 = pair;
                        shifted2 = shifted;
                        num = (Integer) obj2;
                        shifted = shifted2;
                        pair = pair2;
                        box4 = box6;
                    } else {
                        anchor5 = anchor4;
                        num = null;
                    }
                    Integer again = num;
                    if (pairVisibleCenter2 == null && again != null && anchor5.getHits().contains(again)) {
                        return new Placed(shifted, Boxing.boxBoolean(true), pairVisibleCenter2.getFirst().doubleValue(), pairVisibleCenter2.getSecond().doubleValue());
                    }
                    box5 = box4;
                } else {
                    box5 = box4;
                }
                if (hit2 == null) {
                    boolBoxBoolean = null;
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                }
                if (pair != null) {
                    cx2 = pair.getFirst().doubleValue();
                } else {
                    cx2 = box5.getCx();
                }
                double d = cx2;
                if (pair != null) {
                    cy2 = pair.getSecond().doubleValue();
                } else {
                    cy2 = box5.getCy();
                }
                return new Placed(box5, boolBoxBoolean, d, cy2);
            case 1:
                ElementFusion.Box clip4 = (ElementFusion.Box) c11821.L$2;
                Anchor anchor6 = (Anchor) c11821.L$1;
                ElementProbe elementProbe4 = (ElementProbe) c11821.L$0;
                ResultKt.throwOnFailure($result);
                clip2 = clip4;
                anchor2 = anchor6;
                elementProbe = elementProbe4;
                objBoxOf$default = $result;
                box = (ElementFusion.Box) objBoxOf$default;
                if (box == null) {
                    return null;
                }
                box2 = box;
                pairVisibleCenter = elementProbe.visibleCenter(box2, clip2);
                if (anchor2.getHits().isEmpty()) {
                    if (pairVisibleCenter != null) {
                        cx = pairVisibleCenter.getFirst().doubleValue();
                    } else {
                        cx = box2.getCx();
                    }
                    if (pairVisibleCenter != null) {
                        cy = pairVisibleCenter.getSecond().doubleValue();
                    } else {
                        cy = box2.getCy();
                    }
                    return new Placed(box2, null, cx, cy);
                }
                if (pairVisibleCenter != null) {
                    c11821.L$0 = elementProbe;
                    c11821.L$1 = anchor2;
                    c11821.L$2 = clip2;
                    c11821.L$3 = box2;
                    c11821.L$4 = pairVisibleCenter;
                    c11821.label = 2;
                    objHitAt = elementProbe.hitAt(pairVisibleCenter, c11821);
                    if (objHitAt == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objHitAt;
                    pair = pairVisibleCenter;
                    hit = (Integer) obj;
                    elementProbe2 = elementProbe;
                    anchor3 = anchor2;
                    clip3 = clip2;
                    box3 = box2;
                } else {
                    pair = pairVisibleCenter;
                    elementProbe2 = elementProbe;
                    hit = null;
                    anchor3 = anchor2;
                    clip3 = clip2;
                    box3 = box2;
                }
                if (pair == null) {
                }
                ownerId = anchor3.getOwnerId();
                if (ownerId != null) {
                    int it2 = ownerId.intValue();
                    c11821.L$0 = elementProbe2;
                    c11821.L$1 = anchor3;
                    c11821.L$2 = clip3;
                    c11821.L$3 = box3;
                    c11821.L$4 = pair;
                    c11821.L$5 = hit;
                    c11821.label = 3;
                    objBoxOf = elementProbe2.boxOf(it2, true, c11821);
                    if (objBoxOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    elementProbe3 = elementProbe2;
                    owner = (ElementFusion.Box) objBoxOf;
                    elementProbe2 = elementProbe3;
                    ElementFusion.Box box9 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box9;
                } else {
                    owner = null;
                    ElementFusion.Box box10 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box10;
                }
                if (owner != null) {
                    shifted = new ElementFusion.Box(box4.getL() + owner.getL(), box4.getT() + owner.getT(), box4.getR() + owner.getL(), box4.getB() + owner.getT());
                    pairVisibleCenter2 = elementProbe2.visibleCenter(shifted, clip3);
                    if (pairVisibleCenter2 != null) {
                        c11821.L$0 = anchor4;
                        c11821.L$1 = box4;
                        c11821.L$2 = pair;
                        c11821.L$3 = hit2;
                        c11821.L$4 = shifted;
                        c11821.L$5 = pairVisibleCenter2;
                        c11821.label = 4;
                        objHitAt2 = elementProbe2.hitAt(pairVisibleCenter2, c11821);
                        if (objHitAt2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anchor5 = anchor4;
                        box6 = box4;
                        obj2 = objHitAt2;
                        pair2 = pair;
                        shifted2 = shifted;
                        num = (Integer) obj2;
                        shifted = shifted2;
                        pair = pair2;
                        box4 = box6;
                    } else {
                        anchor5 = anchor4;
                        num = null;
                    }
                    Integer again2 = num;
                    if (pairVisibleCenter2 == null) {
                    }
                    box5 = box4;
                } else {
                    box5 = box4;
                }
                if (hit2 == null) {
                    boolBoxBoolean = null;
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                }
                if (pair != null) {
                    cx2 = pair.getFirst().doubleValue();
                } else {
                    cx2 = box5.getCx();
                }
                double d2 = cx2;
                if (pair != null) {
                    cy2 = pair.getSecond().doubleValue();
                } else {
                    cy2 = box5.getCy();
                }
                return new Placed(box5, boolBoxBoolean, d2, cy2);
            case 2:
                Pair<Double, Double> pair3 = (Pair) c11821.L$4;
                ElementFusion.Box box11 = (ElementFusion.Box) c11821.L$3;
                clip2 = (ElementFusion.Box) c11821.L$2;
                anchor2 = (Anchor) c11821.L$1;
                elementProbe = (ElementProbe) c11821.L$0;
                ResultKt.throwOnFailure($result);
                box2 = box11;
                pair = pair3;
                obj = $result;
                hit = (Integer) obj;
                elementProbe2 = elementProbe;
                anchor3 = anchor2;
                clip3 = clip2;
                box3 = box2;
                if (pair == null) {
                }
                ownerId = anchor3.getOwnerId();
                if (ownerId != null) {
                    int it3 = ownerId.intValue();
                    c11821.L$0 = elementProbe2;
                    c11821.L$1 = anchor3;
                    c11821.L$2 = clip3;
                    c11821.L$3 = box3;
                    c11821.L$4 = pair;
                    c11821.L$5 = hit;
                    c11821.label = 3;
                    objBoxOf = elementProbe2.boxOf(it3, true, c11821);
                    if (objBoxOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    elementProbe3 = elementProbe2;
                    owner = (ElementFusion.Box) objBoxOf;
                    elementProbe2 = elementProbe3;
                    ElementFusion.Box box12 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box12;
                } else {
                    owner = null;
                    ElementFusion.Box box13 = box3;
                    hit2 = hit;
                    anchor4 = anchor3;
                    box4 = box13;
                }
                if (owner != null) {
                    shifted = new ElementFusion.Box(box4.getL() + owner.getL(), box4.getT() + owner.getT(), box4.getR() + owner.getL(), box4.getB() + owner.getT());
                    pairVisibleCenter2 = elementProbe2.visibleCenter(shifted, clip3);
                    if (pairVisibleCenter2 != null) {
                        c11821.L$0 = anchor4;
                        c11821.L$1 = box4;
                        c11821.L$2 = pair;
                        c11821.L$3 = hit2;
                        c11821.L$4 = shifted;
                        c11821.L$5 = pairVisibleCenter2;
                        c11821.label = 4;
                        objHitAt2 = elementProbe2.hitAt(pairVisibleCenter2, c11821);
                        if (objHitAt2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anchor5 = anchor4;
                        box6 = box4;
                        obj2 = objHitAt2;
                        pair2 = pair;
                        shifted2 = shifted;
                        num = (Integer) obj2;
                        shifted = shifted2;
                        pair = pair2;
                        box4 = box6;
                    } else {
                        anchor5 = anchor4;
                        num = null;
                    }
                    Integer again3 = num;
                    if (pairVisibleCenter2 == null) {
                    }
                    box5 = box4;
                } else {
                    box5 = box4;
                }
                if (hit2 == null) {
                    boolBoxBoolean = null;
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                }
                if (pair != null) {
                    cx2 = pair.getFirst().doubleValue();
                } else {
                    cx2 = box5.getCx();
                }
                double d3 = cx2;
                if (pair != null) {
                    cy2 = pair.getSecond().doubleValue();
                } else {
                    cy2 = box5.getCy();
                }
                return new Placed(box5, boolBoxBoolean, d3, cy2);
            case 3:
                hit = (Integer) c11821.L$5;
                pair = (Pair) c11821.L$4;
                box3 = (ElementFusion.Box) c11821.L$3;
                clip3 = (ElementFusion.Box) c11821.L$2;
                anchor3 = (Anchor) c11821.L$1;
                ElementProbe elementProbe5 = (ElementProbe) c11821.L$0;
                ResultKt.throwOnFailure($result);
                elementProbe3 = elementProbe5;
                objBoxOf = $result;
                owner = (ElementFusion.Box) objBoxOf;
                elementProbe2 = elementProbe3;
                ElementFusion.Box box14 = box3;
                hit2 = hit;
                anchor4 = anchor3;
                box4 = box14;
                if (owner != null) {
                    shifted = new ElementFusion.Box(box4.getL() + owner.getL(), box4.getT() + owner.getT(), box4.getR() + owner.getL(), box4.getB() + owner.getT());
                    pairVisibleCenter2 = elementProbe2.visibleCenter(shifted, clip3);
                    if (pairVisibleCenter2 != null) {
                        c11821.L$0 = anchor4;
                        c11821.L$1 = box4;
                        c11821.L$2 = pair;
                        c11821.L$3 = hit2;
                        c11821.L$4 = shifted;
                        c11821.L$5 = pairVisibleCenter2;
                        c11821.label = 4;
                        objHitAt2 = elementProbe2.hitAt(pairVisibleCenter2, c11821);
                        if (objHitAt2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anchor5 = anchor4;
                        box6 = box4;
                        obj2 = objHitAt2;
                        pair2 = pair;
                        shifted2 = shifted;
                        num = (Integer) obj2;
                        shifted = shifted2;
                        pair = pair2;
                        box4 = box6;
                    } else {
                        anchor5 = anchor4;
                        num = null;
                    }
                    Integer again4 = num;
                    if (pairVisibleCenter2 == null) {
                    }
                    box5 = box4;
                } else {
                    box5 = box4;
                }
                if (hit2 == null) {
                    boolBoxBoolean = null;
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                }
                if (pair != null) {
                    cx2 = pair.getFirst().doubleValue();
                } else {
                    cx2 = box5.getCx();
                }
                double d4 = cx2;
                if (pair != null) {
                    cy2 = pair.getSecond().doubleValue();
                } else {
                    cy2 = box5.getCy();
                }
                return new Placed(box5, boolBoxBoolean, d4, cy2);
            case 4:
                Pair<Double, Double> pair4 = (Pair) c11821.L$5;
                shifted2 = (ElementFusion.Box) c11821.L$4;
                hit2 = (Integer) c11821.L$3;
                Pair<Double, Double> pair5 = (Pair) c11821.L$2;
                ElementFusion.Box box15 = (ElementFusion.Box) c11821.L$1;
                Anchor anchor7 = (Anchor) c11821.L$0;
                ResultKt.throwOnFailure($result);
                anchor5 = anchor7;
                box6 = box15;
                pair2 = pair5;
                pairVisibleCenter2 = pair4;
                obj2 = $result;
                num = (Integer) obj2;
                shifted = shifted2;
                pair = pair2;
                box4 = box6;
                Integer again5 = num;
                if (pairVisibleCenter2 == null) {
                }
                box5 = box4;
                if (hit2 == null) {
                    boolBoxBoolean = null;
                } else {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                }
                if (pair != null) {
                    cx2 = pair.getFirst().doubleValue();
                } else {
                    cx2 = box5.getCx();
                }
                double d5 = cx2;
                if (pair != null) {
                    cy2 = pair.getSecond().doubleValue();
                } else {
                    cy2 = box5.getCy();
                }
                return new Placed(box5, boolBoxBoolean, d5, cy2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ElementProbe$locate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/ElementProbe$Placed;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$locate$2", f = "ElementProbe.kt", i = {0}, l = {229, 231, 231}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    static final class C11812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Placed>, Object> {
        final /* synthetic */ Anchor $anchor;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11812(Anchor anchor, Continuation<? super C11812> continuation) {
            super(2, continuation);
            this.$anchor = anchor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11812 c11812 = ElementProbe.this.new C11812(this.$anchor, continuation);
            c11812.L$0 = obj;
            return c11812;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Placed> continuation) {
            return ((C11812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:7:0x0018, B:10:0x002a, B:38:0x00b9, B:40:0x00c2), top: B:63:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:47:0x00df  */
        /* JADX WARN: Code duplicated, block: B:50:0x00ee A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x0107  */
        /* JADX WARN: Code duplicated, block: B:57:0x0109  */
        /* JADX WARN: Code duplicated, block: B:60:0x0110  */
        /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM13175constructorimpl;
            Throwable it;
            Object $result;
            Object $result2;
            Object objM13175constructorimpl2;
            Throwable it2;
            ElementProbe elementProbe;
            Anchor anchor;
            Integer ownerId;
            Object $result3;
            ElementFusion.Box box;
            Object objBoxOf;
            Object $result4;
            Object $result5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        $result = obj;
                        CoroutineScope $this$withTimeoutOrNull = (CoroutineScope) this.L$0;
                        ElementProbe elementProbe2 = ElementProbe.this;
                        Anchor anchor2 = this.$anchor;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            CdpSession cdpSession = elementProbe2.session;
                            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv, "backendNodeId", Boxing.boxInt(anchor2.getBackendId()));
                            Unit unit = Unit.INSTANCE;
                            JsonObject jsonObjectBuild = builder$iv.build();
                            this.L$0 = $this$withTimeoutOrNull;
                            this.label = 1;
                            $result2 = cdpSession.send("DOM.scrollIntoViewIfNeeded", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : 1000L, this);
                            if ($result2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            try {
                                objM13175constructorimpl2 = Result.m13175constructorimpl((JsonObject) $result2);
                                $result2 = $result;
                            } catch (Throwable th) {
                                th = th;
                                $result2 = $result;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                            if (it2 == null && (it2 instanceof CancellationException)) {
                                throw it2;
                            }
                            elementProbe = ElementProbe.this;
                            anchor = this.$anchor;
                            Result.Companion companion3 = Result.INSTANCE;
                            ownerId = anchor.getOwnerId();
                            if (ownerId != null) {
                                int it3 = ownerId.intValue();
                                this.L$0 = anchor;
                                this.L$1 = elementProbe;
                                this.label = 2;
                                objBoxOf = elementProbe.boxOf(it3, true, this);
                                if (objBoxOf == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result3 = $result2;
                                $result4 = objBoxOf;
                                try {
                                    box = (ElementFusion.Box) $result4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Object $result6 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } else {
                                $result3 = $result2;
                                box = null;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            $result5 = elementProbe.place(anchor, box, this);
                            if ($result5 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it == null) {
                                return objM13175constructorimpl;
                            }
                            if (it instanceof CancellationException) {
                                throw it;
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            $result2 = $result;
                            Result.Companion companion4 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                            if (it2 == null) {
                            }
                            elementProbe = ElementProbe.this;
                            anchor = this.$anchor;
                            Result.Companion companion5 = Result.INSTANCE;
                            ownerId = anchor.getOwnerId();
                            if (ownerId != null) {
                                int it4 = ownerId.intValue();
                                this.L$0 = anchor;
                                this.L$1 = elementProbe;
                                this.label = 2;
                                objBoxOf = elementProbe.boxOf(it4, true, this);
                                if (objBoxOf == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result3 = $result2;
                                $result4 = objBoxOf;
                                box = (ElementFusion.Box) $result4;
                            } else {
                                $result3 = $result2;
                                box = null;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            $result5 = elementProbe.place(anchor, box, this);
                            if ($result5 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it == null) {
                                return objM13175constructorimpl;
                            }
                            if (it instanceof CancellationException) {
                                return null;
                            }
                            throw it;
                        }
                    case 1:
                        $result2 = obj;
                        try {
                            ResultKt.throwOnFailure($result2);
                            $result = $result2;
                            objM13175constructorimpl2 = Result.m13175constructorimpl((JsonObject) $result2);
                            $result2 = $result;
                        } catch (Throwable th4) {
                            th = th4;
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                            if (it2 == null) {
                                break;
                            }
                            elementProbe = ElementProbe.this;
                            anchor = this.$anchor;
                            Result.Companion companion7 = Result.INSTANCE;
                            ownerId = anchor.getOwnerId();
                            if (ownerId != null) {
                                int it5 = ownerId.intValue();
                                this.L$0 = anchor;
                                this.L$1 = elementProbe;
                                this.label = 2;
                                objBoxOf = elementProbe.boxOf(it5, true, this);
                                if (objBoxOf == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result3 = $result2;
                                $result4 = objBoxOf;
                                box = (ElementFusion.Box) $result4;
                            } else {
                                $result3 = $result2;
                                box = null;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            $result5 = elementProbe.place(anchor, box, this);
                            if ($result5 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it == null) {
                                return objM13175constructorimpl;
                            }
                            if (it instanceof CancellationException) {
                                return null;
                            }
                            throw it;
                        }
                        it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                        if (it2 == null) {
                            break;
                        }
                        elementProbe = ElementProbe.this;
                        anchor = this.$anchor;
                        Result.Companion companion8 = Result.INSTANCE;
                        ownerId = anchor.getOwnerId();
                        if (ownerId != null) {
                            int it6 = ownerId.intValue();
                            this.L$0 = anchor;
                            this.L$1 = elementProbe;
                            this.label = 2;
                            objBoxOf = elementProbe.boxOf(it6, true, this);
                            if (objBoxOf == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result3 = $result2;
                            $result4 = objBoxOf;
                            box = (ElementFusion.Box) $result4;
                        } else {
                            $result3 = $result2;
                            box = null;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        $result5 = elementProbe.place(anchor, box, this);
                        if ($result5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it == null) {
                            return objM13175constructorimpl;
                        }
                        if (it instanceof CancellationException) {
                            return null;
                        }
                        throw it;
                    case 2:
                        $result4 = obj;
                        elementProbe = (ElementProbe) this.L$1;
                        anchor = (Anchor) this.L$0;
                        ResultKt.throwOnFailure($result4);
                        $result3 = $result4;
                        box = (ElementFusion.Box) $result4;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        $result5 = elementProbe.place(anchor, box, this);
                        if ($result5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it == null) {
                            return objM13175constructorimpl;
                        }
                        if (it instanceof CancellationException) {
                            return null;
                        }
                        throw it;
                    case 3:
                        $result5 = obj;
                        ResultKt.throwOnFailure($result5);
                        $result3 = $result5;
                        objM13175constructorimpl = Result.m13175constructorimpl((Placed) $result5);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it == null) {
                            return objM13175constructorimpl;
                        }
                        if (it instanceof CancellationException) {
                            return null;
                        }
                        throw it;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object locate(Anchor anchor, Continuation<? super Placed> continuation) {
        return TimeoutKt.withTimeoutOrNull(1000L, new C11812(anchor, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object boxOf(int backendId, boolean z, Continuation<? super ElementFusion.Box> continuation) throws Throwable {
        C11751 c11751;
        Object objM13175constructorimpl;
        boolean content;
        Object objSend;
        if (continuation instanceof C11751) {
            c11751 = (C11751) continuation;
            if ((c11751.label & Integer.MIN_VALUE) != 0) {
                c11751.label -= Integer.MIN_VALUE;
            } else {
                c11751 = new C11751(continuation);
            }
        } else {
            c11751 = new C11751(continuation);
        }
        C11751 c11752 = c11751;
        Object $result = c11752.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11752.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    content = z;
                    Result.Companion companion = Result.INSTANCE;
                    ElementProbe $this$boxOf_u24lambda_u2419 = this;
                    CdpSession cdpSession = $this$boxOf_u24lambda_u2419.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "backendNodeId", Boxing.boxInt(backendId));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = $this$boxOf_u24lambda_u2419.callTimeoutMs;
                    c11752.Z$0 = content;
                    c11752.label = 1;
                    objSend = cdpSession.send("DOM.getBoxModel", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, c11752);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    boolean content2 = c11752.Z$0;
                    ResultKt.throwOnFailure($result);
                    content = content2;
                    objSend = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ((JsonObject) objSend).get((Object) "model");
            JsonObject model = obj instanceof JsonObject ? (JsonObject) obj : null;
            Companion companion2 = INSTANCE;
            JsonElement jsonElement = model != null ? (JsonElement) model.get((Object) (content ? "content" : OutlinedTextFieldKt.BorderId)) : null;
            objM13175constructorimpl = Result.m13175constructorimpl(companion2.quadBox(jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it == null) {
            return objM13175constructorimpl;
        }
        if (it instanceof CancellationException) {
            throw it;
        }
        return null;
    }

    static /* synthetic */ Object boxOf$default(ElementProbe elementProbe, int i, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return elementProbe.boxOf(i, z, continuation);
    }

    private final Pair<Double, Double> visibleCenter(ElementFusion.Box box, ElementFusion.Box clip) {
        double l = Math.max(box.getL(), clip != null ? clip.getL() : box.getL());
        double t = Math.max(box.getT(), clip != null ? clip.getT() : box.getT());
        double r = Math.min(box.getR(), clip != null ? clip.getR() : box.getR());
        double b = Math.min(box.getB(), clip != null ? clip.getB() : box.getB());
        if (r <= l || b <= t) {
            return null;
        }
        double d = 2;
        return TuplesKt.to(Double.valueOf((l + r) / d), Double.valueOf((t + b) / d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object hitAt(Pair<Double, Double> pair, Continuation<? super Integer> continuation) throws Throwable {
        C11791 c11791;
        Object objM13175constructorimpl;
        Object objSend;
        Companion companion;
        if (continuation instanceof C11791) {
            c11791 = (C11791) continuation;
            if ((c11791.label & Integer.MIN_VALUE) != 0) {
                c11791.label -= Integer.MIN_VALUE;
            } else {
                c11791 = new C11791(continuation);
            }
        } else {
            c11791 = new C11791(continuation);
        }
        C11791 c11792 = c11791;
        Object $result = c11792.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11792.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion2 = Result.INSTANCE;
                    ElementProbe $this$hitAt_u24lambda_u2422 = this;
                    Companion companion3 = INSTANCE;
                    CdpSession cdpSession = $this$hitAt_u24lambda_u2422.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "x", Boxing.boxInt(MathKt.roundToInt(pair.getFirst().doubleValue())));
                    JsonElementBuildersKt.put(builder$iv, "y", Boxing.boxInt(MathKt.roundToInt(pair.getSecond().doubleValue())));
                    JsonElementBuildersKt.put(builder$iv, "includeUserAgentShadowDOM", Boxing.boxBoolean(false));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = $this$hitAt_u24lambda_u2422.callTimeoutMs;
                    c11792.L$0 = companion3;
                    c11792.label = 1;
                    objSend = cdpSession.send("DOM.getNodeForLocation", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, c11792);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    companion = companion3;
                    break;
                case 1:
                    companion = (Companion) c11792.L$0;
                    ResultKt.throwOnFailure($result);
                    objSend = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl(companion.m8698int((JsonObject) objSend, "backendNodeId"));
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it == null) {
            return objM13175constructorimpl;
        }
        if (it instanceof CancellationException) {
            throw it;
        }
        return null;
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0016\u001a\u00020\u000bJ\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u000b*\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000bH\u0002J\u001b\u0010\u001f\u001a\u0004\u0018\u00010\t*\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/cap/web/ElementProbe$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "LOCATE_TIMEOUT_MS", "RELEASE_TIMEOUT_MS", "MAX_FRAMES", "", "GROUP", "", "POINTER_EVENTS", "", "parseFrameTree", "", "Lcom/mibot/core/cap/web/ElementFusion$Frame;", "tree", "Lkotlinx/serialization/json/JsonObject;", "parseAxTree", "Lcom/mibot/core/cap/web/ElementFusion$AxNode;", "nodes", "frameId", "states", "props", "Lkotlinx/serialization/json/JsonArray;", "quadBox", "Lcom/mibot/core/cap/web/ElementFusion$Box;", "q", "str", "k", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "ms", "since", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ElementFusion.Frame> parseFrameTree(JsonObject tree) {
            Intrinsics.checkNotNullParameter(tree, "tree");
            ArrayList out = new ArrayList();
            parseFrameTree$walk(out, tree, null, 0);
            return out;
        }

        private static final void parseFrameTree$walk(ArrayList<ElementFusion.Frame> arrayList, JsonObject t, String parent, int depth) {
            String id;
            if (depth > 32) {
                return;
            }
            Object obj = t.get("frame");
            JsonObject f = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (f == null || (id = ElementProbe.INSTANCE.str(f, "id")) == null) {
                return;
            }
            ArrayList<ElementFusion.Frame> arrayList2 = arrayList;
            String str = ElementProbe.INSTANCE.str(f, "parentId");
            if (str == null) {
                str = parent;
            }
            arrayList2.add(new ElementFusion.Frame(id, str));
            Object obj2 = t.get("childFrames");
            JsonArray jsonArrayEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArrayEmptyList == null) {
                jsonArrayEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$forEach$iv = jsonArrayEmptyList;
            for (Object element$iv : $this$forEach$iv) {
                JsonElement c = (JsonElement) element$iv;
                JsonObject it = c instanceof JsonObject ? (JsonObject) c : null;
                if (it != null) {
                    parseFrameTree$walk(arrayList, it, id, depth + 1);
                }
            }
        }

        public final List<ElementFusion.AxNode> parseAxTree(List<JsonObject> nodes, String frameId) {
            String it;
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            String str = "frameId";
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            LinkedHashMap byId = new LinkedHashMap();
            for (JsonObject n : nodes) {
                String it2 = str(n, "nodeId");
                if (it2 != null) {
                    byId.put(it2, n);
                }
            }
            HashMap parentOf = new HashMap();
            for (Map.Entry entry : byId.entrySet()) {
                String id = (String) entry.getKey();
                JsonObject n2 = (JsonObject) entry.getValue();
                String it3 = str(n2, "parentId");
                if (it3 != null) {
                    parentOf.put(id, it3);
                }
                Object obj = n2.get("childIds");
                JsonArray jsonArrayEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArrayEmptyList == null) {
                    jsonArrayEmptyList = CollectionsKt.emptyList();
                }
                Iterable $this$forEach$iv = jsonArrayEmptyList;
                for (Object element$iv : $this$forEach$iv) {
                    JsonElement c = (JsonElement) element$iv;
                    JsonPrimitive jsonPrimitive = c instanceof JsonPrimitive ? (JsonPrimitive) c : null;
                    if (jsonPrimitive != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                        parentOf.putIfAbsent(it, id);
                    }
                }
            }
            LinkedHashMap order = new LinkedHashMap();
            Iterable iterableKeySet = byId.keySet();
            Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
            Iterable $this$filter$iv = iterableKeySet;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String p0 = (String) parentOf.get((String) element$iv$iv);
                if (!(p0 != null && byId.containsKey(p0))) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List roots = (List) destination$iv$iv;
            Iterator it4 = roots.iterator();
            while (it4.hasNext()) {
                String root = (String) it4.next();
                ArrayDeque stack = new ArrayDeque(CollectionsKt.listOf(root));
                while (!stack.isEmpty()) {
                    String id2 = (String) stack.removeLast();
                    if (!order.containsKey(id2) && byId.containsKey(id2)) {
                        order.put(id2, Integer.valueOf(order.size()));
                        Object obj2 = ((JsonObject) MapsKt.getValue(byId, id2)).get((Object) "childIds");
                        JsonArray jsonArrayEmptyList2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                        if (jsonArrayEmptyList2 == null) {
                            jsonArrayEmptyList2 = CollectionsKt.emptyList();
                        }
                        Iterable $this$mapNotNull$iv = jsonArrayEmptyList2;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            List roots2 = roots;
                            JsonElement it5 = (JsonElement) element$iv$iv$iv;
                            Iterator it6 = it4;
                            JsonPrimitive jsonPrimitive2 = it5 instanceof JsonPrimitive ? (JsonPrimitive) it5 : null;
                            String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                            if (contentOrNull != null) {
                                destination$iv$iv2.add(contentOrNull);
                            }
                            roots = roots2;
                            it4 = it6;
                        }
                        List roots3 = roots;
                        Iterator it7 = it4;
                        List kids = (List) destination$iv$iv2;
                        for (String k : CollectionsKt.asReversed(kids)) {
                            stack.addLast(k);
                        }
                        roots = roots3;
                        it4 = it7;
                    }
                }
            }
            Iterable iterableKeySet2 = order.keySet();
            Intrinsics.checkNotNullExpressionValue(iterableKeySet2, "<get-keys>(...)");
            Iterable $this$map$iv = iterableKeySet2;
            int $i$f$map = 0;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String id3 = (String) item$iv$iv;
                JsonObject n3 = (JsonObject) MapsKt.getValue(byId, id3);
                Intrinsics.checkNotNull(id3);
                String str2 = (String) parentOf.get(id3);
                Iterable $this$map$iv2 = $this$map$iv;
                String str3 = ElementProbe.INSTANCE.str(n3, str);
                String str4 = str3 == null ? frameId : str3;
                int iIntValue = ((Number) MapsKt.getValue(order, id3)).intValue();
                String str5 = str;
                Integer numM8698int = ElementProbe.INSTANCE.m8698int(n3, "backendDOMNodeId");
                Object obj3 = n3.get((Object) InterfacesKt.DESCRIBED_ROLE);
                JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "value") : null;
                int $i$f$map2 = $i$f$map;
                JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                String str6 = contentOrNull2 == null ? "" : contentOrNull2;
                Object obj4 = n3.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                JsonElement jsonElement2 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "value") : null;
                JsonPrimitive jsonPrimitive4 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                String contentOrNull3 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                String str7 = contentOrNull3 == null ? "" : contentOrNull3;
                Object obj5 = n3.get((Object) "ignored");
                JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                boolean zAreEqual = jsonPrimitive5 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive5), (Object) true) : false;
                Companion companion = ElementProbe.INSTANCE;
                Object obj6 = n3.get((Object) "properties");
                destination$iv$iv3.add(new ElementFusion.AxNode(id3, str2, str4, iIntValue, numM8698int, str6, str7, zAreEqual, companion.states(obj6 instanceof JsonArray ? (JsonArray) obj6 : null)));
                $this$map$iv = $this$map$iv2;
                str = str5;
                $i$f$map = $i$f$map2;
            }
            return (List) destination$iv$iv3;
        }

        private final Set<String> states(JsonArray props) {
            String name;
            boolean on;
            HashSet out = new HashSet();
            List<JsonElement> listEmptyList = props;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            for (JsonElement p : listEmptyList) {
                JsonObject o = p instanceof JsonObject ? (JsonObject) p : null;
                if (o != null && (name = str(o, HintConstants.AUTOFILL_HINT_NAME)) != null) {
                    Object obj = o.get("value");
                    JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                    JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "value") : null;
                    JsonPrimitive v = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (v != null) {
                        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(v);
                        if (booleanOrNull != null) {
                            on = booleanOrNull.booleanValue();
                        } else {
                            String it = JsonElementKt.getContentOrNull(v);
                            Boolean boolValueOf = it != null ? Boolean.valueOf((!(it.length() > 0) || Intrinsics.areEqual(it, "false") || Intrinsics.areEqual(it, "undefined")) ? false : true) : null;
                            on = boolValueOf != null ? boolValueOf.booleanValue() : false;
                        }
                        if (on) {
                            out.add(name);
                        }
                    }
                }
            }
            return out;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ElementFusion.Box quadBox(JsonArray q) {
            if (q == null) {
                return null;
            }
            JsonArray $this$mapNotNull$iv = q;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement it = (JsonElement) element$iv$iv$iv;
                JsonPrimitive jsonPrimitive = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
                Double doubleOrNull = jsonPrimitive != null ? JsonElementKt.getDoubleOrNull(jsonPrimitive) : null;
                if (doubleOrNull != null) {
                    destination$iv$iv.add(doubleOrNull);
                }
            }
            List v = (List) destination$iv$iv;
            if (v.size() < 8) {
                return null;
            }
            List xs = CollectionsKt.listOf((Object[]) new Double[]{v.get(0), v.get(2), v.get(4), v.get(6)});
            List ys = CollectionsKt.listOf((Object[]) new Double[]{v.get(1), v.get(3), v.get(5), v.get(7)});
            return new ElementFusion.Box(CollectionsKt.minOrThrow((Iterable<Double>) xs), CollectionsKt.minOrThrow((Iterable<Double>) ys), CollectionsKt.maxOrThrow((Iterable<Double>) xs), CollectionsKt.maxOrThrow((Iterable<Double>) ys));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String str(JsonObject $this$str, String k) {
            Object obj = $this$str.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            JsonPrimitive it = jsonPrimitive;
            if (!it.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: int, reason: not valid java name */
        public final Integer m8698int(JsonObject $this$int, String k) {
            Object obj = $this$int.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getIntOrNull(jsonPrimitive);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long ms(long since) {
            return (System.nanoTime() - since) / ((long) DurationKt.NANOS_IN_MILLIS);
        }
    }
}
