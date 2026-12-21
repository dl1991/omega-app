package com.mibot.core.uistate;

import com.mibot.core.prompt.Feedback;
import com.mibot.core.replay.Anchors;
import com.mibot.core.replay.Selector;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.AgentToolKt;
import com.mibot.core.tool.ArgsKt;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.SurfaceLayer;
import com.mibot.core.tool.ToolConfig;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Until;
import com.mibot.core.tool.UntilOutcome;
import com.mibot.core.tool.Verb;
import com.mibot.core.vision.LocateResult;
import com.mibot.core.vision.Locator;
import com.mibot.core.visual.Shots;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\b\u0000\u0018\u0000 \u007f2\u00020\u0001:\u0003\u007f\u0080\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\"J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u0006H\u0016J\u0012\u00102\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0014\u00103\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u00104\u001a\u0004\u0018\u0001052\u0006\u0010\u001f\u001a\u00020 2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0016JY\u0010:\u001a\u0002052\u0006\u0010\u001f\u001a\u00020 2\u0006\u00106\u001a\u0002072\u0006\u0010;\u001a\u00020\u000621\u0010<\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(@\u0012\n\u0012\b\u0012\u0004\u0012\u0002050A\u0012\u0006\u0012\u0004\u0018\u00010B0=H\u0096@¢\u0006\u0002\u0010CJ\u001e\u0010D\u001a\u00020E2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010F\u001a\u000207H\u0082@¢\u0006\u0002\u0010GJ\b\u0010H\u001a\u00020\u001eH\u0016J6\u0010I\u001a\u0002052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010F\u001a\u0002072\u0006\u0010J\u001a\u00020E2\u0006\u0010K\u001a\u0002052\u0006\u0010;\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010LJ@\u0010M\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010O\u0012\f\u0012\n\u0012\u0004\u0012\u00020P\u0018\u00010\u00030N2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020R2\u0006\u0010F\u001a\u0002072\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\"\u0010U\u001a\u0004\u0018\u00010V2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u0010GJ.\u0010W\u001a\u00020V2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010X\u001a\u00020Y2\u0006\u00106\u001a\u0002072\u0006\u0010Z\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010[J\u0018\u0010\\\u001a\u00020]2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207J\u0019\u0010^\u001a\u0004\u0018\u00010_2\b\u0010`\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010aJ\u001a\u0010b\u001a\u0004\u0018\u00010T2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207J\u001a\u0010c\u001a\u0002072\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207H\u0016J\u0016\u0010d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010e\u0012\u0004\u0012\u00020f\u0018\u00010NJ\u0006\u0010g\u001a\u00020\u0006J\u0010\u0010h\u001a\u0004\u0018\u00010fH\u0086@¢\u0006\u0002\u0010iJ\u0010\u0010j\u001a\u0004\u0018\u00010f2\u0006\u0010!\u001a\u00020TJ\u0010\u0010k\u001a\u0004\u0018\u00010TH\u0086@¢\u0006\u0002\u0010iJ\u0016\u0010l\u001a\u00020\u001e2\u0006\u0010m\u001a\u00020_H\u0096@¢\u0006\u0002\u0010nJ\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0096@¢\u0006\u0002\u0010iJ2\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020_0\f2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0002\u0010vJ\u001c\u0010w\u001a\u0010\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020P\u0018\u00010NH\u0096@¢\u0006\u0002\u0010iJ\u0010\u0010y\u001a\u0004\u0018\u00010zH\u0096@¢\u0006\u0002\u0010iJ\u0016\u0010{\u001a\u00020\u001e2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\r0}H\u0016J\u0010\u0010~\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010iR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006\u0081\u0001"}, d2 = {"Lcom/mibot/core/uistate/Interfaces;", "Lcom/mibot/core/tool/SurfaceLayer;", "surfaces", "", "Lcom/mibot/core/uistate/Surface;", "stableRefs", "", "config", "Lcom/mibot/core/tool/ToolConfig;", "shots", "Lcom/mibot/core/visual/Shots;", "lastRead", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/List;ZLcom/mibot/core/tool/ToolConfig;Lcom/mibot/core/visual/Shots;Lkotlin/jvm/functions/Function0;)V", "getShots", "()Lcom/mibot/core/visual/Shots;", "focus", "Lcom/mibot/core/uistate/SurfaceFocus;", "getFocus", "()Lcom/mibot/core/uistate/SurfaceFocus;", "sessions", "", "Lcom/mibot/core/uistate/ScreenSession;", "getSessions", "()Ljava/util/Map;", "gateView", "Lcom/mibot/core/uistate/GateView;", "checkAppAccess", "", "tool", "Lcom/mibot/core/tool/AgentTool;", "after", "(Lcom/mibot/core/tool/AgentTool;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "getSession", "()Lcom/mibot/core/uistate/ScreenSession;", "current", "getCurrent", "()Ljava/lang/String;", "enter", "id", "leave", "succeeded", "captureTargets", "getCaptureTargets", "()Z", "setCaptureTargets", "(Z)V", "sessionFor", "surfaceOf", "misaimed", "Lcom/mibot/core/tool/ToolExecution;", "args", "Lkotlinx/serialization/json/JsonObject;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "around", "inlineScreen", "body", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "reportsEffect", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mibot/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "Lcom/mibot/core/uistate/Interfaces$Prep;", "o", "(Lcom/mibot/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skip", "finish", "prep", "raw", "(Lcom/mibot/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;Lcom/mibot/core/uistate/Interfaces$Prep;Lcom/mibot/core/tool/ToolExecution;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "effectTarget", "Lkotlin/Pair;", "Lcom/mibot/core/uistate/UiElement;", "", "verb", "Lcom/mibot/core/tool/Verb;", "before", "Lcom/mibot/core/uistate/ScreenSnapshot;", "described", "Lcom/mibot/core/uistate/Described;", "bySight", "locator", "Lcom/mibot/core/vision/Locator;", "shown", "(Lcom/mibot/core/uistate/ScreenSession;Lcom/mibot/core/vision/Locator;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actionTarget", "Lcom/mibot/core/uistate/ActionTarget;", "snapshotAgeMs", "", "snapshotId", "(Ljava/lang/String;)Ljava/lang/Long;", "snapshotFor", "portRecord", "lastActionTarget", "Lcom/mibot/core/replay/Selector;", "Lcom/mibot/core/replay/Anchors;", "lastActionProtected", "actionAfter", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchorsAfter", "peek", "settle", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitUntil", "Lcom/mibot/core/tool/UntilOutcome;", "until", "Lcom/mibot/core/tool/Until;", "clock", "interrupted", "(Lcom/mibot/core/tool/Until;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageNow", "", "viewNow", "Lcom/mibot/core/tool/ToolDispatcher$Glance;", "setVisible", "ids", "", "mode", "Companion", "Prep", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Interfaces implements SurfaceLayer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean captureTargets;
    private final ToolConfig config;
    private final SurfaceFocus focus;
    private final GateView gateView;
    private final Map<String, ScreenSession> sessions;
    private final Shots shots;

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$actionAfter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {0}, l = {323}, m = "actionAfter", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.actionAfter((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$around$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {1, 1, 1, 1, 3, 3, 3, 3, 3, AppCopies.FLAG_GUEST}, l = {150, 153, 154, 156, 157, 157}, m = "around", n = {"this", "tool", "args", "inlineScreen", "this", "tool", "args", "body", "inlineScreen", "inlineScreen"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$0"})
    static final class C00321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00321(Continuation<? super C00321> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.around(null, null, false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$bySight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0}, l = {277}, m = "bySight", n = {"session", "args", "shown"}, s = {"L$0", "L$1", "L$2"})
    static final class C00331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00331(Continuation<? super C00331> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.bySight(null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$described$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 0, 0, 0}, l = {235, 265}, m = "described", n = {"this", "args", "verb", "session", "text", InterfacesKt.DESCRIBED_ROLE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C00341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00341(Continuation<? super C00341> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.described(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$finish$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2}, l = {182, 184, 189}, m = "finish", n = {"this", "tool", "o", "prep", "session", "readsAtAction", "ok", "tool", "o", "prep", "session", "readsAtAction", "ok", "tool", "session"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1"})
    static final class C00351 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00351(Continuation<? super C00351> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.finish(null, null, null, null, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 0}, l = {164}, m = "prepare", n = {"this", "tool", "o", "session"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C00361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00361(Continuation<? super C00361> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.prepare(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {}, l = {334}, m = "settle", n = {}, s = {})
    static final class C00371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00371(Continuation<? super C00371> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.settle(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$visibleText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.Interfaces", f = "Interfaces.kt", i = {}, l = {338}, m = "visibleText", n = {}, s = {})
    static final class C00381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00381(Continuation<? super C00381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.visibleText((Continuation) this);
        }
    }

    public Interfaces(List<Surface> list, boolean stableRefs, ToolConfig config, Shots shots, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(list, "surfaces");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(shots, "shots");
        Intrinsics.checkNotNullParameter(function0, "lastRead");
        this.config = config;
        this.shots = shots;
        this.focus = new SurfaceFocus(list);
        Iterable $this$associate$iv = this.focus.getSurfaces();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        Map destination$iv$iv2 = destination$iv$iv;
        for (Object element$iv$iv : $this$associate$iv) {
            Surface s = (Surface) element$iv$iv;
            Map destination$iv$iv3 = destination$iv$iv2;
            Pair pair = TuplesKt.to(s.getId(), new ScreenSession(s, stableRefs, this.config.getVisionEnabled(), this.config.getRecordFrames(), function0, this.shots, this.config.getVision(), this.config.getAdaptiveVision()));
            destination$iv$iv3.put(pair.getFirst(), pair.getSecond());
            destination$iv$iv2 = destination$iv$iv3;
            capacity$iv = capacity$iv;
        }
        this.sessions = destination$iv$iv2;
        this.gateView = new GateView();
    }

    public final Shots getShots() {
        return this.shots;
    }

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/uistate/Interfaces$Companion;", "", "<init>", "()V", "attach", "Lcom/mibot/core/uistate/Interfaces;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "surfaces", "", "Lcom/mibot/core/uistate/Surface;", "stableRefs", "", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Interfaces attach(final ToolContext ctx, List<Surface> surfaces, boolean stableRefs) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(surfaces, "surfaces");
            Interfaces it = new Interfaces(surfaces, stableRefs || ctx.getConfig().getInlineScreen() || ctx.getConfig().getAdaptiveVision(), ctx.getConfig(), ctx.getShots(), new Function0() { // from class: com.mibot.core.uistate.Interfaces$Companion$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Interfaces.Companion.attach$lambda$0(ctx);
                }
            });
            ctx.set(ScreenContextKt.getINTERFACES(), it);
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String attach$lambda$0(ToolContext $ctx) {
            return (String) $ctx.getEvidence().getRecentReads().lastOrNull();
        }
    }

    public final SurfaceFocus getFocus() {
        return this.focus;
    }

    public final Map<String, ScreenSession> getSessions() {
        return this.sessions;
    }

    public static /* synthetic */ Object checkAppAccess$default(Interfaces interfaces, AgentTool agentTool, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return interfaces.checkAppAccess(agentTool, z, continuation);
    }

    public final Object checkAppAccess(AgentTool tool, boolean after, Continuation<? super Unit> continuation) {
        if (tool != null && !tool.getOffScreen() && this.sessions.containsKey(tool.getCapability()) && tool.getVerb() != Verb.ListApps) {
            Object objCheckAppAccess = sessionFor(tool).checkAppAccess(after || !InterfacesKt.APP_TARGET_VERBS.contains(tool.getVerb()), continuation);
            return objCheckAppAccess == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckAppAccess : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final ScreenSession getSession() {
        return (ScreenSession) MapsKt.getValue(this.sessions, this.focus.getCurrent().getId());
    }

    public String getCurrent() {
        return this.focus.getCurrent().getId();
    }

    public void enter(String id) {
        this.focus.enter(id);
    }

    public void leave(boolean succeeded) {
        this.focus.leave(succeeded);
    }

    public boolean getCaptureTargets() {
        return this.captureTargets;
    }

    public void setCaptureTargets(boolean z) {
        this.captureTargets = z;
    }

    private final ScreenSession sessionFor(AgentTool tool) {
        String p0;
        ScreenSession screenSession;
        return (tool == null || (p0 = tool.getCapability()) == null || (screenSession = this.sessions.get(p0)) == null) ? getSession() : screenSession;
    }

    public String surfaceOf(AgentTool tool) {
        String it;
        if (tool == null || (it = tool.getCapability()) == null || !this.sessions.containsKey(it)) {
            return null;
        }
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    public ToolExecution misaimed(AgentTool tool, JsonObject args, ToolIndex tools) {
        ScreenSession own;
        String sid;
        Object element$iv;
        Object element$iv2;
        boolean z;
        ScreenSession it;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tools, "tools");
        String p0 = tool.getCapability();
        if (p0 == null || (own = this.sessions.get(p0)) == null || (sid = EvidenceLogKt.argStr(args, "snapshotId")) == null || own.owns(sid)) {
            return null;
        }
        Iterable $this$firstOrNull$iv = this.sessions.values();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ScreenSession) element$iv;
        } while (!it.owns(sid));
        ScreenSession screenSession = (ScreenSession) element$iv;
        int i = 2;
        if (screenSession == null) {
            Iterable $this$firstOrNull$iv2 = this.sessions.values();
            Iterator it3 = $this$firstOrNull$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it3.next();
                ScreenSession s = (ScreenSession) element$iv2;
                if (StringsKt.startsWith$default(sid, s.getSurface().getFamily().getSnapshotPrefix(), false, i, (Object) null)) {
                    Character chFirstOrNull = StringsKt.firstOrNull(StringsKt.drop(sid, s.getSurface().getFamily().getSnapshotPrefix().length()));
                    if (chFirstOrNull != null && Character.isDigit(chFirstOrNull.charValue())) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                i = 2;
            }
            screenSession = (ScreenSession) element$iv2;
            if (screenSession == null) {
                return null;
            }
        }
        ScreenSession owner = screenSession;
        if (owner == own) {
            return null;
        }
        String ownerId = owner.getSurface().getId();
        Feedback feedback = Feedback.INSTANCE;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("id", sid);
        pairArr[1] = TuplesKt.to("owner", ownerId);
        pairArr[2] = TuplesKt.to("tool", tool.getName());
        pairArr[3] = TuplesKt.to("surface", own.getSurface().getId());
        String strCounterpart = tools.counterpart(tool.getName(), ownerId);
        if (strCounterpart == null && (strCounterpart = tools.nameOf(Verb.Observe, ownerId)) == null) {
            strCounterpart = ownerId;
        }
        pairArr[4] = TuplesKt.to("instead", strCounterpart);
        String strNameOf = tools.nameOf(Verb.Observe, own.getSurface().getId());
        if (strNameOf == null) {
            strNameOf = tool.getName();
        }
        pairArr[5] = TuplesKt.to("observe", strNameOf);
        return ToolResultsKt.fail$default("wrong_surface", feedback.format("wrong_surface", pairArr), false, 4, (Object) null);
    }

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R)\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/Interfaces$Prep;", "", "session", "Lcom/mibot/core/uistate/ScreenSession;", "probe", "Lcom/mibot/core/uistate/ScreenSession$EffectProbe;", "aimed", "Lkotlin/Pair;", "Lcom/mibot/core/uistate/UiElement;", "", "", "<init>", "(Lcom/mibot/core/uistate/ScreenSession;Lcom/mibot/core/uistate/ScreenSession$EffectProbe;Lkotlin/Pair;)V", "getSession", "()Lcom/mibot/core/uistate/ScreenSession;", "getProbe", "()Lcom/mibot/core/uistate/ScreenSession$EffectProbe;", "getAimed", "()Lkotlin/Pair;", "reportsEffect", "", "getReportsEffect", "()Z", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Prep {
        private final Pair<UiElement, List<Integer>> aimed;
        private final ScreenSession.EffectProbe probe;
        private final ScreenSession session;

        /* JADX WARN: Multi-variable type inference failed */
        public Prep(ScreenSession session, ScreenSession.EffectProbe probe, Pair<UiElement, ? extends List<Integer>> pair) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
            this.probe = probe;
            this.aimed = pair;
        }

        public final ScreenSession getSession() {
            return this.session;
        }

        public final ScreenSession.EffectProbe getProbe() {
            return this.probe;
        }

        public final Pair<UiElement, List<Integer>> getAimed() {
            return this.aimed;
        }

        public final boolean getReportsEffect() {
            return this.probe != null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0138  */
    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    /* JADX WARN: Code duplicated, block: B:47:0x0144  */
    /* JADX WARN: Code duplicated, block: B:50:0x015c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object around(AgentTool agentTool, JsonObject jsonObject, boolean z, Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) throws Exception {
        C00321 c00321;
        Interfaces interfaces;
        JsonObject args;
        Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function3;
        AgentTool tool;
        boolean inlineScreen;
        Object objPrepare;
        boolean inlineScreen2;
        Interfaces interfaces2;
        Object obj;
        JsonObject jsonObject2;
        AgentTool agentTool2;
        boolean z2;
        Object objFinish;
        Prep prep;
        Object objInvoke;
        boolean inlineScreen3;
        Interfaces interfaces3;
        Object obj2;
        boolean z3;
        Object objFinish2;
        if (continuation instanceof C00321) {
            c00321 = (C00321) continuation;
            if ((c00321.label & Integer.MIN_VALUE) != 0) {
                c00321.label -= Integer.MIN_VALUE;
            } else {
                c00321 = new C00321(continuation);
            }
        } else {
            c00321 = new C00321(continuation);
        }
        Object $result = c00321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00321.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                interfaces = this;
                args = jsonObject;
                function3 = function2;
                tool = agentTool;
                inlineScreen = z;
                if (tool.getOffScreen() || tool.getVerb() == Verb.ListApps) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    c00321.label = 1;
                    Object objInvoke2 = function3.invoke(boolBoxBoolean, c00321);
                    return objInvoke2 == coroutine_suspended ? coroutine_suspended : objInvoke2;
                }
                if (InterfacesKt.APP_TARGET_VERBS.contains(tool.getVerb())) {
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                    c00321.L$0 = interfaces;
                    c00321.L$1 = tool;
                    c00321.L$2 = args;
                    c00321.Z$0 = inlineScreen;
                    c00321.label = 2;
                    Object objInvoke3 = function3.invoke(boolBoxBoolean2, c00321);
                    if (objInvoke3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inlineScreen2 = inlineScreen;
                    interfaces2 = interfaces;
                    obj = objInvoke3;
                    jsonObject2 = args;
                    agentTool2 = tool;
                    ToolExecution toolExecution = (ToolExecution) obj;
                    Prep prep2 = new Prep(interfaces2.getSession(), null, null);
                    if (inlineScreen2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c00321.L$0 = null;
                    c00321.L$1 = null;
                    c00321.L$2 = null;
                    c00321.label = 3;
                    objFinish = interfaces2.finish(agentTool2, jsonObject2, prep2, toolExecution, z2, c00321);
                    if (objFinish == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objFinish;
                }
                c00321.L$0 = interfaces;
                c00321.L$1 = tool;
                c00321.L$2 = args;
                c00321.L$3 = function3;
                c00321.Z$0 = inlineScreen;
                c00321.label = 4;
                objPrepare = interfaces.prepare(tool, args, c00321);
                if (objPrepare == coroutine_suspended) {
                    return coroutine_suspended;
                }
                prep = (Prep) objPrepare;
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(prep.getReportsEffect());
                c00321.L$0 = interfaces;
                c00321.L$1 = tool;
                c00321.L$2 = args;
                c00321.L$3 = prep;
                c00321.Z$0 = inlineScreen;
                c00321.label = 5;
                objInvoke = function3.invoke(boolBoxBoolean3, c00321);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inlineScreen3 = inlineScreen;
                interfaces3 = interfaces;
                obj2 = objInvoke;
                ToolExecution toolExecution2 = (ToolExecution) obj2;
                if (inlineScreen3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c00321.L$0 = null;
                c00321.L$1 = null;
                c00321.L$2 = null;
                c00321.L$3 = null;
                c00321.label = 6;
                objFinish2 = interfaces3.finish(tool, args, prep, toolExecution2, z3, c00321);
                if (objFinish2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objFinish2;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                boolean inlineScreen4 = c00321.Z$0;
                JsonObject args2 = (JsonObject) c00321.L$2;
                agentTool2 = (AgentTool) c00321.L$1;
                Interfaces interfaces4 = (Interfaces) c00321.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                inlineScreen2 = inlineScreen4;
                interfaces2 = interfaces4;
                jsonObject2 = args2;
                ToolExecution toolExecution3 = (ToolExecution) obj;
                Prep prep3 = new Prep(interfaces2.getSession(), null, null);
                if (inlineScreen2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c00321.L$0 = null;
                c00321.L$1 = null;
                c00321.L$2 = null;
                c00321.label = 3;
                objFinish = interfaces2.finish(agentTool2, jsonObject2, prep3, toolExecution3, z2, c00321);
                if (objFinish == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objFinish;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case AppCopies.FLAG_GUEST /* 4 */:
                inlineScreen = c00321.Z$0;
                function3 = (Function2) c00321.L$3;
                args = (JsonObject) c00321.L$2;
                tool = (AgentTool) c00321.L$1;
                interfaces = (Interfaces) c00321.L$0;
                ResultKt.throwOnFailure($result);
                objPrepare = $result;
                prep = (Prep) objPrepare;
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(prep.getReportsEffect());
                c00321.L$0 = interfaces;
                c00321.L$1 = tool;
                c00321.L$2 = args;
                c00321.L$3 = prep;
                c00321.Z$0 = inlineScreen;
                c00321.label = 5;
                objInvoke = function3.invoke(boolBoxBoolean4, c00321);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inlineScreen3 = inlineScreen;
                interfaces3 = interfaces;
                obj2 = objInvoke;
                ToolExecution toolExecution4 = (ToolExecution) obj2;
                if (inlineScreen3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c00321.L$0 = null;
                c00321.L$1 = null;
                c00321.L$2 = null;
                c00321.L$3 = null;
                c00321.label = 6;
                objFinish2 = interfaces3.finish(tool, args, prep, toolExecution4, z3, c00321);
                if (objFinish2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objFinish2;
            case 5:
                boolean inlineScreen5 = c00321.Z$0;
                Prep prep4 = (Prep) c00321.L$3;
                args = (JsonObject) c00321.L$2;
                tool = (AgentTool) c00321.L$1;
                Interfaces interfaces5 = (Interfaces) c00321.L$0;
                ResultKt.throwOnFailure($result);
                prep = prep4;
                inlineScreen3 = inlineScreen5;
                interfaces3 = interfaces5;
                obj2 = $result;
                ToolExecution toolExecution5 = (ToolExecution) obj2;
                if (inlineScreen3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c00321.L$0 = null;
                c00321.L$1 = null;
                c00321.L$2 = null;
                c00321.L$3 = null;
                c00321.label = 6;
                objFinish2 = interfaces3.finish(tool, args, prep, toolExecution5, z3, c00321);
                if (objFinish2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objFinish2;
            case 6:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(AgentTool tool, JsonObject o, Continuation<? super Prep> continuation) {
        C00361 c00361;
        Interfaces interfaces;
        ScreenSession session;
        ScreenSession.EffectProbe effectProbe;
        Object objProbe;
        AgentTool tool2;
        ScreenSession session2;
        if (continuation instanceof C00361) {
            c00361 = (C00361) continuation;
            if ((c00361.label & Integer.MIN_VALUE) != 0) {
                c00361.label -= Integer.MIN_VALUE;
            } else {
                c00361 = new C00361(continuation);
            }
        } else {
            c00361 = new C00361(continuation);
        }
        Object $result = c00361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00361.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                interfaces = this;
                session = interfaces.getSession();
                interfaces.gateView.setCapture((interfaces.getCaptureTargets() && tool.getRoutable()) ? interfaces.gateView.captureTarget(session, tool.getVerb(), o) : null);
                if (tool.getReportsEffect()) {
                    String strArgStr = EvidenceLogKt.argStr(o, "snapshotId");
                    c00361.L$0 = interfaces;
                    c00361.L$1 = tool;
                    c00361.L$2 = o;
                    c00361.L$3 = session;
                    c00361.label = 1;
                    objProbe = session.probe(strArgStr, c00361);
                    if (objProbe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tool2 = tool;
                    session2 = session;
                    effectProbe = (ScreenSession.EffectProbe) objProbe;
                    session = session2;
                    tool = tool2;
                } else {
                    effectProbe = null;
                }
                ScreenSession.EffectProbe probe = effectProbe;
                return new Prep(session, probe, probe != null ? interfaces.effectTarget(session, tool.getVerb(), o, probe.getBefore()) : null);
            case 1:
                session2 = (ScreenSession) c00361.L$3;
                o = (JsonObject) c00361.L$2;
                tool2 = (AgentTool) c00361.L$1;
                interfaces = (Interfaces) c00361.L$0;
                ResultKt.throwOnFailure($result);
                objProbe = $result;
                effectProbe = (ScreenSession.EffectProbe) objProbe;
                session = session2;
                tool = tool2;
                ScreenSession.EffectProbe probe2 = effectProbe;
                return new Prep(session, probe2, probe2 != null ? interfaces.effectTarget(session, tool.getVerb(), o, probe2.getBefore()) : null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public void skip() {
        this.gateView.setCapture(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0141  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:50:0x0178 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0179  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object finish(AgentTool agentTool, JsonObject jsonObject, Prep prep, ToolExecution result, boolean inlineScreen, Continuation<? super ToolExecution> continuation) throws Exception {
        C00351 c00351;
        Interfaces interfaces;
        JsonObject o;
        AgentTool tool;
        Prep prep2;
        ScreenSession session;
        boolean ok;
        int readsAtAction;
        ToolExecution result2;
        boolean ok2;
        Object objWithScreen;
        ToolExecution result3;
        int readsAtAction2;
        ScreenSession session2;
        AgentTool tool2;
        Object objWithFrame;
        ScreenSession.EffectProbe probe;
        Pair<UiElement, List<Integer>> aimed;
        String typed;
        Object objWithEffect;
        AgentTool tool3;
        if (continuation instanceof C00351) {
            c00351 = (C00351) continuation;
            if ((c00351.label & Integer.MIN_VALUE) != 0) {
                c00351.label -= Integer.MIN_VALUE;
            } else {
                c00351 = new C00351(continuation);
            }
        } else {
            c00351 = new C00351(continuation);
        }
        Object $result = c00351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00351.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                interfaces = this;
                o = jsonObject;
                tool = agentTool;
                prep2 = prep;
                session = prep2.getSession();
                session.probeDone();
                int readsAtAction3 = session.getReads();
                ok = Intrinsics.areEqual(result.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                if (inlineScreen && tool.getShowsScreenAfter() && ok) {
                    c00351.L$0 = interfaces;
                    c00351.L$1 = tool;
                    c00351.L$2 = o;
                    c00351.L$3 = prep2;
                    c00351.L$4 = session;
                    c00351.I$0 = readsAtAction3;
                    c00351.Z$0 = ok;
                    c00351.label = 1;
                    objWithScreen = session.withScreen(result, c00351);
                    if (objWithScreen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    readsAtAction = readsAtAction3;
                    boolean z = ok;
                    result2 = (ToolExecution) objWithScreen;
                    ok2 = z;
                } else {
                    readsAtAction = readsAtAction3;
                    result2 = result;
                    ok2 = ok;
                }
                if (tool.getShowsScreenAfter() || !ok2 || interfaces.config.getAdaptiveVision() || !result2.getImages().isEmpty() || result2.getContent().containsKey("screen")) {
                    result3 = result2;
                    readsAtAction2 = readsAtAction;
                    session2 = session;
                    tool2 = tool;
                } else {
                    c00351.L$0 = tool;
                    c00351.L$1 = o;
                    c00351.L$2 = prep2;
                    c00351.L$3 = session;
                    c00351.L$4 = null;
                    c00351.I$0 = readsAtAction;
                    c00351.Z$0 = ok2;
                    c00351.label = 2;
                    objWithFrame = session.withFrame(result2, c00351);
                    if (objWithFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result3 = (ToolExecution) objWithFrame;
                    readsAtAction2 = readsAtAction;
                    session2 = session;
                    tool2 = tool;
                }
                probe = prep2.getProbe();
                aimed = prep2.getAimed();
                if (ok2 && probe != null && aimed != null) {
                    if (tool2.getVerb() == Verb.TypeText) {
                        typed = EvidenceLogKt.argStr(o, "text");
                    } else {
                        typed = null;
                    }
                    Verb verb = tool2.getVerb();
                    UiElement uiElement = (UiElement) aimed.getFirst();
                    List<Integer> list = (List) aimed.getSecond();
                    c00351.L$0 = tool2;
                    c00351.L$1 = session2;
                    c00351.L$2 = null;
                    c00351.L$3 = null;
                    c00351.L$4 = null;
                    c00351.label = 3;
                    objWithEffect = session2.withEffect(result3, probe, verb, readsAtAction2, uiElement, list, typed, c00351);
                    if (objWithEffect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tool3 = tool2;
                    result3 = (ToolExecution) objWithEffect;
                    tool2 = tool3;
                }
                if (AgentToolKt.getWritesScreen(tool2) && !Intrinsics.areEqual(result3.getContent().get("error"), JsonElementKt.JsonPrimitive("invalid_arguments"))) {
                    session2.clearLocated();
                }
                return result3;
            case 1:
                boolean ok3 = c00351.Z$0;
                readsAtAction = c00351.I$0;
                session = (ScreenSession) c00351.L$4;
                prep2 = (Prep) c00351.L$3;
                o = (JsonObject) c00351.L$2;
                tool = (AgentTool) c00351.L$1;
                interfaces = (Interfaces) c00351.L$0;
                ResultKt.throwOnFailure($result);
                ok = ok3;
                objWithScreen = $result;
                boolean z2 = ok;
                result2 = (ToolExecution) objWithScreen;
                ok2 = z2;
                if (tool.getShowsScreenAfter()) {
                }
                result3 = result2;
                readsAtAction2 = readsAtAction;
                session2 = session;
                tool2 = tool;
                probe = prep2.getProbe();
                aimed = prep2.getAimed();
                if (ok2) {
                    if (tool2.getVerb() == Verb.TypeText) {
                        typed = EvidenceLogKt.argStr(o, "text");
                    } else {
                        typed = null;
                    }
                    Verb verb2 = tool2.getVerb();
                    UiElement uiElement2 = (UiElement) aimed.getFirst();
                    List<Integer> list2 = (List) aimed.getSecond();
                    c00351.L$0 = tool2;
                    c00351.L$1 = session2;
                    c00351.L$2 = null;
                    c00351.L$3 = null;
                    c00351.L$4 = null;
                    c00351.label = 3;
                    objWithEffect = session2.withEffect(result3, probe, verb2, readsAtAction2, uiElement2, list2, typed, c00351);
                    if (objWithEffect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tool3 = tool2;
                    result3 = (ToolExecution) objWithEffect;
                    tool2 = tool3;
                }
                if (AgentToolKt.getWritesScreen(tool2)) {
                    session2.clearLocated();
                }
                return result3;
            case 2:
                ok2 = c00351.Z$0;
                readsAtAction = c00351.I$0;
                session = (ScreenSession) c00351.L$3;
                prep2 = (Prep) c00351.L$2;
                o = (JsonObject) c00351.L$1;
                tool = (AgentTool) c00351.L$0;
                ResultKt.throwOnFailure($result);
                objWithFrame = $result;
                result3 = (ToolExecution) objWithFrame;
                readsAtAction2 = readsAtAction;
                session2 = session;
                tool2 = tool;
                probe = prep2.getProbe();
                aimed = prep2.getAimed();
                if (ok2) {
                    if (tool2.getVerb() == Verb.TypeText) {
                        typed = EvidenceLogKt.argStr(o, "text");
                    } else {
                        typed = null;
                    }
                    Verb verb3 = tool2.getVerb();
                    UiElement uiElement3 = (UiElement) aimed.getFirst();
                    List<Integer> list3 = (List) aimed.getSecond();
                    c00351.L$0 = tool2;
                    c00351.L$1 = session2;
                    c00351.L$2 = null;
                    c00351.L$3 = null;
                    c00351.L$4 = null;
                    c00351.label = 3;
                    objWithEffect = session2.withEffect(result3, probe, verb3, readsAtAction2, uiElement3, list3, typed, c00351);
                    if (objWithEffect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tool3 = tool2;
                    result3 = (ToolExecution) objWithEffect;
                    tool2 = tool3;
                }
                if (AgentToolKt.getWritesScreen(tool2)) {
                    session2.clearLocated();
                }
                return result3;
            case 3:
                ScreenSession session3 = (ScreenSession) c00351.L$1;
                tool3 = (AgentTool) c00351.L$0;
                ResultKt.throwOnFailure($result);
                session2 = session3;
                objWithEffect = $result;
                result3 = (ToolExecution) objWithEffect;
                tool2 = tool3;
                if (AgentToolKt.getWritesScreen(tool2)) {
                    session2.clearLocated();
                }
                return result3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x0143  */
    private final Pair<UiElement, List<Integer>> effectTarget(ScreenSession session, Verb verb, JsonObject o, ScreenSnapshot before) {
        UiElement uiElement;
        Iterable elements;
        Object element$iv;
        UiElement it;
        Pair point;
        List<Integer> listListOf;
        List<Integer> bounds;
        Iterable elements2;
        Object element$iv2;
        String ref = EvidenceLogKt.argStr(o, "ref");
        if (ref == null || ArgsKt.getLOCATED_REF().matches(ref)) {
            ref = null;
        }
        if (ref != null) {
            ScreenSnapshot screenSnapshotSnapshotFor = this.gateView.snapshotFor(session, o);
            if (screenSnapshotSnapshotFor == null || (elements2 = screenSnapshotSnapshotFor.getElements()) == null) {
                uiElement = null;
            } else {
                Iterable $this$firstOrNull$iv = elements2;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it2.next();
                } while (!Intrinsics.areEqual(((UiElement) element$iv2).getRef(), ref));
                uiElement = (UiElement) element$iv2;
            }
        } else if ((verb != Verb.TypeText && verb != Verb.ClearText) || before == null || (elements = before.getElements()) == null) {
            uiElement = null;
        } else {
            Iterable $this$firstOrNull$iv2 = elements;
            Iterator it3 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                it = (UiElement) element$iv;
            } while (!(it.getFocused() && it.getEditable()));
            uiElement = (UiElement) element$iv;
        }
        UiElement el = uiElement;
        JsonObject a = this.gateView.gateArgs(session, verb, o);
        Integer numEffectTarget$num = effectTarget$num(a, "x");
        if (numEffectTarget$num != null) {
            int x = numEffectTarget$num.intValue();
            Integer numEffectTarget$num2 = effectTarget$num(a, "y");
            point = numEffectTarget$num2 != null ? TuplesKt.to(Integer.valueOf(x), Integer.valueOf(numEffectTarget$num2.intValue())) : null;
        } else {
            point = null;
        }
        if (el != null && (bounds = el.getBounds()) != null) {
            if (!(bounds.size() == 4)) {
                bounds = null;
            }
            if (bounds != null) {
                listListOf = bounds;
            } else if (point != null) {
                int x2 = ((Number) point.component1()).intValue();
                int y = ((Number) point.component2()).intValue();
                listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(RangesKt.coerceAtLeast(x2 - 60, 0)), Integer.valueOf(RangesKt.coerceAtLeast(y - 60, 0)), Integer.valueOf(RangesKt.coerceAtMost(x2 + 60, 999)), Integer.valueOf(RangesKt.coerceAtMost(y + 60, 999))});
            } else {
                listListOf = null;
            }
        } else if (point != null) {
            int x3 = ((Number) point.component1()).intValue();
            int y2 = ((Number) point.component2()).intValue();
            listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(RangesKt.coerceAtLeast(x3 - 60, 0)), Integer.valueOf(RangesKt.coerceAtLeast(y2 - 60, 0)), Integer.valueOf(RangesKt.coerceAtMost(x3 + 60, 999)), Integer.valueOf(RangesKt.coerceAtMost(y2 + 60, 999))});
        } else {
            listListOf = null;
        }
        return TuplesKt.to(el, listListOf);
    }

    private static final Integer effectTarget$num(JsonObject a, String k) {
        String content;
        Double doubleOrNull;
        Object obj = a.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (it.isString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(content)) == null) {
            return null;
        }
        return Integer.valueOf((int) doubleOrNull.doubleValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:106:0x026a  */
    /* JADX WARN: Code duplicated, block: B:107:0x026c  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:112:0x035a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0362  */
    /* JADX WARN: Code duplicated, block: B:116:0x036a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x0187  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    public final Object described(AgentTool tool, JsonObject jsonObject, Continuation<? super Described> continuation) throws Exception {
        C00341 c00341;
        final Verb verb;
        ScreenSnapshot screenSnapshot;
        final ScreenSnapshot snap;
        WebInfo web;
        PageDialog dialog;
        String observe;
        String shown;
        boolean z;
        DescribedMatch m;
        String it;
        Object objBySight;
        LinkedHashMap result$iv;
        JsonObject jsonObject2;
        String it2;
        boolean z2;
        Interfaces interfaces;
        JsonObject args;
        Verb verb2;
        String p0;
        ScreenSession screenSession;
        ScreenSession session;
        String text;
        Object element$iv;
        String it3;
        String strArgStr;
        String str;
        String role;
        JsonObject jsonObject3;
        Object objSnapshot;
        String string;
        String it4;
        if (continuation instanceof C00341) {
            c00341 = (C00341) continuation;
            if ((c00341.label & Integer.MIN_VALUE) != 0) {
                c00341.label -= Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(continuation);
            }
        } else {
            c00341 = new C00341(continuation);
        }
        C00341 c00342 = c00341;
        Object $result = c00342.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c00342.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        interfaces = this;
                        args = jsonObject;
                        verb2 = tool != null ? tool.getVerb() : null;
                        if ((verb2 == Verb.Tap || verb2 == Verb.TypeText) && (p0 = tool.getCapability()) != null && (screenSession = interfaces.sessions.get(p0)) != null) {
                            session = screenSession;
                            text = EvidenceLogKt.argStr(args, InterfacesKt.DESCRIBED_ELEMENT);
                            if (text == null) {
                                if (((Map) args).containsKey(InterfacesKt.DESCRIBED_ROLE)) {
                                    return new Described.Failed(ToolResultsKt.fail$default("invalid_arguments", "role: only used together with element", false, 4, (Object) null));
                                }
                                return null;
                            }
                            Iterable $this$firstOrNull$iv = InterfacesKt.DESCRIBED_CONFLICTS;
                            Iterator it5 = $this$firstOrNull$iv.iterator();
                            do {
                                if (it5.hasNext()) {
                                    element$iv = it5.next();
                                    it4 = (String) element$iv;
                                } else {
                                    element$iv = null;
                                }
                                it3 = (String) element$iv;
                                if (it3 != null) {
                                    return new Described.Failed(ToolResultsKt.fail$default("invalid_arguments", "element: give either element or " + it3 + ", not both", false, 4, (Object) null));
                                }
                                strArgStr = EvidenceLogKt.argStr(args, InterfacesKt.DESCRIBED_ROLE);
                                if (strArgStr != null || (string = StringsKt.trim(strArgStr).toString()) == null) {
                                    str = null;
                                } else {
                                    String str2 = string;
                                    if (str2.length() == 0) {
                                        str2 = null;
                                    }
                                    str = str2;
                                }
                                role = str;
                                jsonObject3 = null;
                                try {
                                    c00342.L$0 = interfaces;
                                    c00342.L$1 = args;
                                    c00342.L$2 = verb2;
                                    c00342.L$3 = session;
                                    c00342.L$4 = text;
                                    c00342.L$5 = role;
                                    c00342.label = 1;
                                    objSnapshot = session.snapshot(true, c00342);
                                    if (objSnapshot == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Verb verb3 = verb2;
                                    screenSnapshot = (ScreenSnapshot) objSnapshot;
                                    verb = verb3;
                                    if (screenSnapshot == null) {
                                        return new Described.Failed(ToolResultsKt.fail$default("screen_unavailable", Feedback.INSTANCE.get("screen_unavailable"), false, 4, (Object) null));
                                    }
                                    snap = screenSnapshot;
                                    web = snap.getWeb();
                                    if (web != null) {
                                        dialog = web.getDialog();
                                    } else {
                                        dialog = null;
                                    }
                                    if (dialog != null) {
                                        session.clearPrimed();
                                        return new Described.Failed(ToolResultsKt.failCode("dialog_open"));
                                    }
                                    observe = session.getSurface().getFamily().tool("observe");
                                    shown = StringsKt.take(StringsKt.trim(text).toString(), 80);
                                    DescribedTarget describedTarget = DescribedTarget.INSTANCE;
                                    List<UiElement> elements = snap.getElements();
                                    if (verb == Verb.TypeText) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    m = describedTarget.match(elements, new ElementQuery(text, role, z));
                                    if (!(m instanceof DescribedMatch.Found)) {
                                        session.clearPrimed();
                                    }
                                    if (m instanceof DescribedMatch.Found) {
                                        Map $this$filterKeys$iv = (Map) args;
                                        result$iv = new LinkedHashMap();
                                        for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
                                            it2 = (String) entry$iv.getKey();
                                            if (!Intrinsics.areEqual(it2, InterfacesKt.DESCRIBED_ELEMENT) || Intrinsics.areEqual(it2, InterfacesKt.DESCRIBED_ROLE)) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                                            }
                                        }
                                        JsonObject jsonObject4 = new JsonObject(MapsKt.plus(result$iv, MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))})));
                                        UiElement element = ((DescribedMatch.Found) m).getElement();
                                        if (((DescribedMatch.Found) m).getExact()) {
                                            jsonObject2 = null;
                                        } else {
                                            jsonObject2 = new JsonObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(shown)), TuplesKt.to("matched", JsonElementKt.JsonPrimitive(StringsKt.take(((DescribedMatch.Found) m).getElement().getName(), 80))), TuplesKt.to("matchedRef", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))}));
                                        }
                                        return new Described.Resolved(jsonObject4, element, jsonObject2);
                                    }
                                    if (m instanceof DescribedMatch.Ambiguous) {
                                        return new Described.Failed(ToolResultsKt.fail$default("element_ambiguous", Feedback.INSTANCE.format("described.ambiguous", new Pair[]{TuplesKt.to("text", shown), TuplesKt.to("count", Boxing.boxInt(((DescribedMatch.Ambiguous) m).getCandidates().size())), TuplesKt.to("snapshot", snap.getSnapshotId()), TuplesKt.to("candidates", CollectionsKt.joinToString$default(CollectionsKt.take(((DescribedMatch.Ambiguous) m).getCandidates(), 6), "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.uistate.Interfaces$$ExternalSyntheticLambda0
                                            public final Object invoke(Object obj) {
                                                return Interfaces.described$lambda$22(snap, verb, (UiElement) obj);
                                            }
                                        }, 30, (Object) null))}), false, 4, (Object) null));
                                    }
                                    if (!Intrinsics.areEqual(m, DescribedMatch.None.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Locator locator = session.getLocator();
                                    if (verb != Verb.TypeText && locator != null && session.treeBlind(snap)) {
                                        c00342.L$0 = null;
                                        c00342.L$1 = null;
                                        c00342.L$2 = null;
                                        c00342.L$3 = null;
                                        c00342.L$4 = null;
                                        c00342.L$5 = null;
                                        c00342.label = 2;
                                        objBySight = interfaces.bySight(session, locator, args, shown, c00342);
                                        if (objBySight == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return (Described) objBySight;
                                    }
                                    Feedback feedback = Feedback.INSTANCE;
                                    Pair[] pairArr = new Pair[3];
                                    pairArr[0] = TuplesKt.to("text", shown);
                                    if (role != null) {
                                        String it6 = role;
                                        it = " with role " + it6;
                                        if (it == null) {
                                            it = "";
                                        }
                                    } else {
                                        it = "";
                                    }
                                    pairArr[1] = TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, it);
                                    pairArr[2] = TuplesKt.to("observe", observe);
                                    return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback.format("described.none", pairArr), false, 4, (Object) null));
                                } catch (CancellationException e$iv) {
                                    throw e$iv;
                                }
                            } while (!((Map) args).containsKey(it4));
                            it3 = (String) element$iv;
                            if (it3 != null) {
                                return new Described.Failed(ToolResultsKt.fail$default("invalid_arguments", "element: give either element or " + it3 + ", not both", false, 4, (Object) null));
                            }
                            strArgStr = EvidenceLogKt.argStr(args, InterfacesKt.DESCRIBED_ROLE);
                            if (strArgStr != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            role = str;
                            jsonObject3 = null;
                            c00342.L$0 = interfaces;
                            c00342.L$1 = args;
                            c00342.L$2 = verb2;
                            c00342.L$3 = session;
                            c00342.L$4 = text;
                            c00342.L$5 = role;
                            c00342.label = 1;
                            objSnapshot = session.snapshot(true, c00342);
                            if (objSnapshot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Verb verb4 = verb2;
                            screenSnapshot = (ScreenSnapshot) objSnapshot;
                            verb = verb4;
                            if (screenSnapshot == null) {
                                return new Described.Failed(ToolResultsKt.fail$default("screen_unavailable", Feedback.INSTANCE.get("screen_unavailable"), false, 4, (Object) null));
                            }
                            snap = screenSnapshot;
                            web = snap.getWeb();
                            if (web != null) {
                                dialog = web.getDialog();
                            } else {
                                dialog = null;
                            }
                            if (dialog != null) {
                                session.clearPrimed();
                                return new Described.Failed(ToolResultsKt.failCode("dialog_open"));
                            }
                            observe = session.getSurface().getFamily().tool("observe");
                            shown = StringsKt.take(StringsKt.trim(text).toString(), 80);
                            DescribedTarget describedTarget2 = DescribedTarget.INSTANCE;
                            List<UiElement> elements2 = snap.getElements();
                            if (verb == Verb.TypeText) {
                                z = true;
                            } else {
                                z = false;
                            }
                            m = describedTarget2.match(elements2, new ElementQuery(text, role, z));
                            if (!(m instanceof DescribedMatch.Found)) {
                                session.clearPrimed();
                            }
                            if (m instanceof DescribedMatch.Found) {
                                Map $this$filterKeys$iv2 = (Map) args;
                                result$iv = new LinkedHashMap();
                                while (r0.hasNext()) {
                                    it2 = (String) entry$iv.getKey();
                                    if (Intrinsics.areEqual(it2, InterfacesKt.DESCRIBED_ELEMENT)) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                                    }
                                }
                                JsonObject jsonObject5 = new JsonObject(MapsKt.plus(result$iv, MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))})));
                                UiElement element2 = ((DescribedMatch.Found) m).getElement();
                                if (((DescribedMatch.Found) m).getExact()) {
                                    jsonObject2 = null;
                                } else {
                                    jsonObject2 = new JsonObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(shown)), TuplesKt.to("matched", JsonElementKt.JsonPrimitive(StringsKt.take(((DescribedMatch.Found) m).getElement().getName(), 80))), TuplesKt.to("matchedRef", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))}));
                                }
                                return new Described.Resolved(jsonObject5, element2, jsonObject2);
                            }
                            if (m instanceof DescribedMatch.Ambiguous) {
                                return new Described.Failed(ToolResultsKt.fail$default("element_ambiguous", Feedback.INSTANCE.format("described.ambiguous", new Pair[]{TuplesKt.to("text", shown), TuplesKt.to("count", Boxing.boxInt(((DescribedMatch.Ambiguous) m).getCandidates().size())), TuplesKt.to("snapshot", snap.getSnapshotId()), TuplesKt.to("candidates", CollectionsKt.joinToString$default(CollectionsKt.take(((DescribedMatch.Ambiguous) m).getCandidates(), 6), "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.uistate.Interfaces$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return Interfaces.described$lambda$22(snap, verb, (UiElement) obj);
                                    }
                                }, 30, (Object) null))}), false, 4, (Object) null));
                            }
                            if (!Intrinsics.areEqual(m, DescribedMatch.None.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Locator locator2 = session.getLocator();
                            if (verb != Verb.TypeText) {
                            }
                            Feedback feedback2 = Feedback.INSTANCE;
                            Pair[] pairArr2 = new Pair[3];
                            pairArr2[0] = TuplesKt.to("text", shown);
                            if (role != null) {
                                String it7 = role;
                                it = " with role " + it7;
                                if (it == null) {
                                    it = "";
                                }
                            } else {
                                it = "";
                            }
                            pairArr2[1] = TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, it);
                            pairArr2[2] = TuplesKt.to("observe", observe);
                            return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback2.format("described.none", pairArr2), false, 4, (Object) null));
                        }
                        return null;
                    case 1:
                        jsonObject3 = null;
                        role = (String) c00342.L$5;
                        text = (String) c00342.L$4;
                        session = (ScreenSession) c00342.L$3;
                        verb2 = (Verb) c00342.L$2;
                        args = (JsonObject) c00342.L$1;
                        interfaces = (Interfaces) c00342.L$0;
                        ResultKt.throwOnFailure($result);
                        objSnapshot = $result;
                        Verb verb5 = verb2;
                        screenSnapshot = (ScreenSnapshot) objSnapshot;
                        verb = verb5;
                        if (screenSnapshot == null) {
                            return new Described.Failed(ToolResultsKt.fail$default("screen_unavailable", Feedback.INSTANCE.get("screen_unavailable"), false, 4, (Object) null));
                        }
                        snap = screenSnapshot;
                        web = snap.getWeb();
                        if (web != null) {
                            dialog = web.getDialog();
                        } else {
                            dialog = null;
                        }
                        if (dialog != null) {
                            session.clearPrimed();
                            return new Described.Failed(ToolResultsKt.failCode("dialog_open"));
                        }
                        observe = session.getSurface().getFamily().tool("observe");
                        shown = StringsKt.take(StringsKt.trim(text).toString(), 80);
                        DescribedTarget describedTarget3 = DescribedTarget.INSTANCE;
                        List<UiElement> elements3 = snap.getElements();
                        if (verb == Verb.TypeText) {
                            z = true;
                        } else {
                            z = false;
                        }
                        m = describedTarget3.match(elements3, new ElementQuery(text, role, z));
                        if (!(m instanceof DescribedMatch.Found)) {
                            session.clearPrimed();
                        }
                        if (m instanceof DescribedMatch.Found) {
                            Map $this$filterKeys$iv3 = (Map) args;
                            result$iv = new LinkedHashMap();
                            while (r0.hasNext()) {
                                it2 = (String) entry$iv.getKey();
                                if (Intrinsics.areEqual(it2, InterfacesKt.DESCRIBED_ELEMENT)) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                                }
                            }
                            JsonObject jsonObject6 = new JsonObject(MapsKt.plus(result$iv, MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))})));
                            UiElement element3 = ((DescribedMatch.Found) m).getElement();
                            if (((DescribedMatch.Found) m).getExact()) {
                                jsonObject2 = null;
                            } else {
                                jsonObject2 = new JsonObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(shown)), TuplesKt.to("matched", JsonElementKt.JsonPrimitive(StringsKt.take(((DescribedMatch.Found) m).getElement().getName(), 80))), TuplesKt.to("matchedRef", JsonElementKt.JsonPrimitive(((DescribedMatch.Found) m).getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(snap.getSnapshotId()))}));
                            }
                            return new Described.Resolved(jsonObject6, element3, jsonObject2);
                        }
                        if (m instanceof DescribedMatch.Ambiguous) {
                            return new Described.Failed(ToolResultsKt.fail$default("element_ambiguous", Feedback.INSTANCE.format("described.ambiguous", new Pair[]{TuplesKt.to("text", shown), TuplesKt.to("count", Boxing.boxInt(((DescribedMatch.Ambiguous) m).getCandidates().size())), TuplesKt.to("snapshot", snap.getSnapshotId()), TuplesKt.to("candidates", CollectionsKt.joinToString$default(CollectionsKt.take(((DescribedMatch.Ambiguous) m).getCandidates(), 6), "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.uistate.Interfaces$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return Interfaces.described$lambda$22(snap, verb, (UiElement) obj);
                                }
                            }, 30, (Object) null))}), false, 4, (Object) null));
                        }
                        if (!Intrinsics.areEqual(m, DescribedMatch.None.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Locator locator3 = session.getLocator();
                        if (verb != Verb.TypeText) {
                        }
                        Feedback feedback3 = Feedback.INSTANCE;
                        Pair[] pairArr3 = new Pair[3];
                        pairArr3[0] = TuplesKt.to("text", shown);
                        if (role != null) {
                            String it8 = role;
                            it = " with role " + it8;
                            if (it == null) {
                                it = "";
                            }
                        } else {
                            it = "";
                        }
                        pairArr3[1] = TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, it);
                        pairArr3[2] = TuplesKt.to("observe", observe);
                        return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback3.format("described.none", pairArr3), false, 4, (Object) null));
                    case 2:
                        ResultKt.throwOnFailure($result);
                        objBySight = $result;
                        return (Described) objBySight;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e$iv2) {
                AppAccessFallbackKt.rethrowAppAccess(e$iv2);
                verb = verb2;
                screenSnapshot = null;
            }
        } catch (CancellationException e$iv3) {
            throw e$iv3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence described$lambda$22(ScreenSnapshot $snap, Verb $verb, UiElement e) {
        String it;
        Intrinsics.checkNotNullParameter(e, "e");
        String it2 = DescribedTarget.INSTANCE.neighbour(e, $snap.getElements());
        if (it2 != null) {
            it = " near 「" + StringsKt.take(it2, 30) + "」";
        } else {
            it = null;
        }
        if (it == null) {
            it = "";
        }
        String off = DescribedTarget.INSTANCE.usable(e, $verb == Verb.TypeText) ? "" : " (not actionable)";
        return e.getRef() + " " + e.getRole() + " 「" + StringsKt.take(e.getName(), 40) + "」 at " + e.getBounds() + it + off;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object bySight(ScreenSession session, Locator locator, JsonObject jsonObject, String shown, Continuation<? super Described> continuation) throws NoWhenBranchMatchedException {
        C00331 c00331;
        JsonObject args;
        Object objLocate;
        String shown2;
        ScreenSession session2;
        if (continuation instanceof C00331) {
            c00331 = (C00331) continuation;
            if ((c00331.label & Integer.MIN_VALUE) != 0) {
                c00331.label -= Integer.MIN_VALUE;
            } else {
                c00331 = new C00331(continuation);
            }
        } else {
            c00331 = new C00331(continuation);
        }
        Object $result = c00331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00331.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                args = jsonObject;
                c00331.L$0 = session;
                c00331.L$1 = args;
                c00331.L$2 = shown;
                c00331.label = 1;
                objLocate = locator.locate(shown, (String) null, c00331);
                if (objLocate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                shown2 = shown;
                session2 = session;
                break;
                break;
            case 1:
                shown2 = (String) c00331.L$2;
                JsonObject args2 = (JsonObject) c00331.L$1;
                session2 = (ScreenSession) c00331.L$0;
                ResultKt.throwOnFailure($result);
                args = args2;
                objLocate = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LocateResult.NotFound notFound = (LocateResult) objLocate;
        if (notFound instanceof LocateResult.NotFound) {
            Feedback feedback = Feedback.INSTANCE;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("text", shown2);
            pairArr[1] = TuplesKt.to("reason", notFound.getReason());
            pairArr[2] = TuplesKt.to("next", InterfacesKt.SIGHT_MISSED.contains(notFound.getReason()) ? Feedback.INSTANCE.get("described.not_seen.retry") : notFound.getMessage());
            return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback.format("described.not_seen", pairArr), false, 4, (Object) null));
        }
        if (!(notFound instanceof LocateResult.Found)) {
            throw new NoWhenBranchMatchedException();
        }
        session2.getLocatedInfo().put(((LocateResult.Found) notFound).getRef(), new Located(shown2, null, ((LocateResult.Found) notFound).getSeen(), ((LocateResult.Found) notFound).getUnverified()));
        Map $this$filterKeys$iv = (Map) args;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
            String it = (String) entry$iv.getKey();
            if ((Intrinsics.areEqual(it, InterfacesKt.DESCRIBED_ELEMENT) || Intrinsics.areEqual(it, InterfacesKt.DESCRIBED_ROLE)) ? false : true) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        JsonObject jsonObject2 = new JsonObject(MapsKt.plus(result$iv, MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", JsonElementKt.JsonPrimitive(((LocateResult.Found) notFound).getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(((LocateResult.Found) notFound).getSnapshotId()))})));
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(shown2));
        pairArr2[1] = TuplesKt.to("foundBySight", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        String it2 = ((LocateResult.Found) notFound).getSeen();
        pairArr2[2] = it2 != null ? TuplesKt.to("seen", JsonElementKt.JsonPrimitive(it2)) : null;
        return new Described.Resolved(jsonObject2, null, new JsonObject(MapsKt.toMap(CollectionsKt.listOfNotNull(pairArr2))));
    }

    public final ActionTarget actionTarget(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        ScreenSession session = sessionFor(tool);
        Verb verb = tool != null ? tool.getVerb() : null;
        JsonObject checked = this.gateView.gateArgs(session, verb, args);
        return new ActionTarget(checked, this.gateView.snapshotFor(session, checked), this.gateView.visionSourced(session, verb, args), this.gateView.confirmedSeen(session, verb, args), snapshotAgeMs(EvidenceLogKt.argStr(args, "snapshotId")), new C00311(this));
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$actionTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C00311 extends FunctionReferenceImpl implements Function1<Continuation<? super ScreenSnapshot>, Object>, SuspendFunction {
        C00311(Object obj) {
            super(1, obj, Interfaces.class, "peek", "peek(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((Interfaces) this.receiver).peek(continuation);
        }
    }

    private final Long snapshotAgeMs(String snapshotId) {
        Long lValueOf;
        Object element$iv;
        Long l;
        ScreenSnapshot it;
        Iterator<T> it2 = this.sessions.values().iterator();
        do {
            lValueOf = null;
            if (!it2.hasNext()) {
                break;
            }
            ScreenSession s = (ScreenSession) it2.next();
            Iterable $this$firstOrNull$iv = s.getRecentSnapshots();
            Iterator it3 = $this$firstOrNull$iv.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                it = (ScreenSnapshot) element$iv;
            } while (!Intrinsics.areEqual(it.getSnapshotId(), snapshotId));
            ScreenSnapshot snap = (ScreenSnapshot) element$iv;
            if (snap != null && (l = s.getReadAt().get(snap.getSnapshotId())) != null) {
                long it4 = l.longValue();
                lValueOf = Long.valueOf(System.currentTimeMillis() - it4);
            }
        } while (lValueOf == null);
        return lValueOf;
    }

    public final ScreenSnapshot snapshotFor(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.gateView.snapshotFor(sessionFor(tool), args);
    }

    public JsonObject portRecord(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.gateView.portRecord(sessionFor(tool), args);
    }

    public final Pair<Selector, Anchors> lastActionTarget() {
        GateView.Capture it = this.gateView.getCapture();
        if (it != null) {
            return TuplesKt.to(it.getTarget(), it.getBefore());
        }
        return null;
    }

    public final boolean lastActionProtected() {
        ScreenSnapshot snapshot;
        GateView.Capture capture = this.gateView.getCapture();
        return (capture == null || (snapshot = capture.getSnapshot()) == null || !snapshot.getProtected()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object actionAfter(Continuation<? super Anchors> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objPeek;
        Interfaces interfaces;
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
                if (this.gateView.getCapture() == null) {
                    return null;
                }
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objPeek = peek(anonymousClass1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                interfaces = this;
                break;
            case 1:
                interfaces = (Interfaces) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot p0 = (ScreenSnapshot) objPeek;
        if (p0 != null) {
            return interfaces.anchorsAfter(p0);
        }
        return null;
    }

    public final Anchors anchorsAfter(ScreenSnapshot after) {
        Intrinsics.checkNotNullParameter(after, "after");
        return this.gateView.anchorsAfter(after);
    }

    public final Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return getSession().peek(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object settle(long timeoutMs, Continuation<? super Unit> continuation) throws Exception {
        C00371 c00371;
        Object objWaitStable;
        if (continuation instanceof C00371) {
            c00371 = (C00371) continuation;
            if ((c00371.label & Integer.MIN_VALUE) != 0) {
                c00371.label -= Integer.MIN_VALUE;
            } else {
                c00371 = new C00371(continuation);
            }
        } else {
            c00371 = new C00371(continuation);
        }
        Object $result = c00371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00371.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    ScreenPort screen = getSession().getScreen();
                    c00371.label = 1;
                    objWaitStable = screen.waitStable(timeoutMs, c00371);
                    if (objWaitStable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
                    return Unit.INSTANCE;
                } catch (CancellationException e$iv) {
                    throw e$iv;
                } catch (Exception e) {
                    e$iv = e;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                }
                break;
            case 1:
                try {
                    ResultKt.throwOnFailure($result);
                    objWaitStable = $result;
                    Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
                    break;
                } catch (CancellationException e$iv2) {
                    throw e$iv2;
                } catch (Exception e2) {
                    e$iv = e2;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object visibleText(Continuation<? super List<String>> continuation) {
        C00381 c00381;
        Object objPeek;
        ArrayList arrayList;
        Iterable elements;
        if (continuation instanceof C00381) {
            c00381 = (C00381) continuation;
            if ((c00381.label & Integer.MIN_VALUE) != 0) {
                c00381.label -= Integer.MIN_VALUE;
            } else {
                c00381 = new C00381(continuation);
            }
        } else {
            c00381 = new C00381(continuation);
        }
        Object $result = c00381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00381.label = 1;
                objPeek = peek(c00381);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot == null || (elements = screenSnapshot.getElements()) == null) {
            arrayList = null;
        } else {
            Iterable $this$map$iv = elements;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UiElement it = (UiElement) item$iv$iv;
                destination$iv$iv.add(it.getName());
            }
            arrayList = (List) destination$iv$iv;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.Interfaces$waitUntil$2, reason: invalid class name */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Continuation<? super ScreenSnapshot>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(1, obj, Interfaces.class, "peek", "peek(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((Interfaces) this.receiver).peek(continuation);
        }
    }

    public Object waitUntil(Until until, Function0<Long> function0, Function0<Boolean> function1, Continuation<? super UntilOutcome> continuation) {
        return new UntilWait(getSession().getScreen(), new AnonymousClass2(this), function0, function1).run(until, continuation);
    }

    public Object imageNow(Continuation<? super Pair<byte[], Integer>> continuation) {
        return getSession().currentFrame(continuation);
    }

    public Object viewNow(Continuation<? super ToolDispatcher.Glance> continuation) {
        return getSession().currentView(continuation);
    }

    public void setVisible(Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Iterable $this$forEach$iv = this.sessions.values();
        for (Object element$iv : $this$forEach$iv) {
            ScreenSession it = (ScreenSession) element$iv;
            it.setVisible(ids);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[RETURN] */
    public Object mode(Continuation<? super String> continuation) {
        Function1<Continuation<? super String>, Object> mode;
        for (Surface it : this.focus.getSurfaces()) {
            mode = it.getMode();
            if (mode != null) {
                if (mode != null) {
                    return mode.invoke(continuation);
                }
                return null;
            }
        }
        mode = null;
        if (mode != null) {
            return mode.invoke(continuation);
        }
        return null;
    }
}
