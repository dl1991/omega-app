package com.mibot.core.replay;

import com.mibot.core.action.ActionExecutor;
import com.mibot.core.model.Part;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSink;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Replayer.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 02\u00020\u0001:\u00010BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J(\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130!H\u0002J\u0016\u0010+\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130!H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u001aH\u0002J\u0010\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mibot/core/replay/Replayer;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "executor", "Lcom/mibot/core/action/ActionExecutor;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "sink", "Lcom/mibot/core/record/RunSink;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/action/ActionExecutor;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/record/RunSink;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "seq", "", "run", "Lcom/mibot/core/replay/ReplayOutcome;", "choice", "Lcom/mibot/core/replay/RouteChoice;", "(Lcom/mibot/core/replay/RouteChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "Lcom/mibot/core/uistate/ScreenSnapshot;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "build", "Lkotlinx/serialization/json/JsonObject;", "step", "Lcom/mibot/core/replay/RouteStep;", "slots", "", "", "find", "Lcom/mibot/core/uistate/UiElement;", "s", "sel", "Lcom/mibot/core/replay/Selector;", "cx", "", "b", "cy", "summary", "emit", "e", "Lcom/mibot/core/record/RunEvent;", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Replayer {
    private static final double NEAR = 150.0d;
    private static final String PROTECTED_SEEN = "a protected page";
    private final Function0<Long> clock;
    private final ActionExecutor executor;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private int seq;
    private final RunSink sink;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NOT_EXECUTED = SetsKt.setOf(new String[]{"invalid_arguments", "unknown_tool", "invalid_link", "link_unresolved", "ref_expired", "app_in_use_by_other_task", "app_wait_would_deadlock", "app_wait_timed_out", "app_in_use_by_user", "app_not_found", "no_app_open", "confirmation_required", "batch_stopped"});
    private static final Regex SLOT = new Regex("\\{(\\d+)\\}");

    /* JADX INFO: renamed from: com.mibot.core.replay.Replayer$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.replay.Replayer", f = "Replayer.kt", i = {0, 0}, l = {130}, m = "read", n = {"this", "dump"}, s = {"L$0", "L$1"})
    static final class C00291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Replayer.this.read((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.replay.Replayer$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.replay.Replayer", f = "Replayer.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {66, 67, 88, 110}, m = "run", n = {"this", "choice", "step", "verb", "total", "i", "this", "choice", "step", "verb", "total", "i", "this", "choice", "step", "verb", "seen", "total", "i", "this", "choice", "step", "verb", "seen", "exec", "total", "i"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$2", "L$0", "L$1", "L$3", "L$4", "I$0", "I$2", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$2", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$2"})
    static final class C00301 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Replayer.this.run(null, (Continuation) this);
        }
    }

    public Replayer(ToolDispatcher tools, ActionExecutor executor, Function1<? super Continuation<? super Unit>, ? extends Object> function1, RunSink sink, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function1, "gate");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(function0, "clock");
        this.tools = tools;
        this.executor = executor;
        this.gate = function1;
        this.sink = sink;
        this.clock = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Replayer(ToolDispatcher toolDispatcher, ActionExecutor actionExecutor, Function1 function1, RunSink runSink, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function2;
        if ((i & 16) == 0) {
            function2 = function0;
        } else {
            function2 = AnonymousClass1.INSTANCE;
        }
        this(toolDispatcher, actionExecutor, function1, runSink, function2);
    }

    /* JADX INFO: renamed from: com.mibot.core.replay.Replayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m34invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:124:0x04be  */
    /* JADX WARN: Code duplicated, block: B:158:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:245:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[LOOP:3: B:156:0x059a->B:246:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x047b -> B:115:0x0483). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0493 -> B:117:0x04a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.mibot.core.replay.RouteChoice r42, kotlin.coroutines.Continuation<? super com.mibot.core.replay.ReplayOutcome> r43) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 2076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.replay.Replayer.run(com.mibot.core.replay.RouteChoice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void run$event(Replayer this$0, RouteChoice $choice, int total, int i, boolean matched, String detail) {
        this$0.emit((RunEvent) new RunEvent.Replay(((Number) this$0.clock.invoke()).longValue(), $choice.getRoute().getId(), i + 1, total, matched, Redactor.INSTANCE.text(detail)));
    }

    static /* synthetic */ ReplayOutcome run$diverged$default(int i, RouteStep routeStep, RouteChoice routeChoice, Replayer replayer, int i2, String str, String str2, boolean z, String str3, int i3, Object obj) {
        return run$diverged(i, routeStep, routeChoice, replayer, i2, str, str2, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? null : str3);
    }

    private static final ReplayOutcome run$diverged(int i, RouteStep step, RouteChoice $choice, Replayer this$0, int total, String why, String seen, boolean executed, String error) {
        run$event(this$0, $choice, total, i, false, why);
        return new ReplayOutcome.Diverged(i, INSTANCE.describe(step, $choice.getSlots()) + " (" + why + ")", seen, executed, error);
    }

    private static final String run$arg(JsonObject args, String k) {
        Object obj = args.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object read(Continuation<? super ScreenSnapshot> continuation) {
        C00291 c00291;
        Replayer replayer;
        Object objExecuteRead;
        String dump;
        String it;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            if ((c00291.label & Integer.MIN_VALUE) != 0) {
                c00291.label -= Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object $result = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00291.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    replayer = this;
                    String dump2 = replayer.tools.getIndex().nameOf(Verb.ListElements, replayer.tools.getSurface());
                    Intrinsics.checkNotNull(dump2);
                    ToolDispatcher toolDispatcher = replayer.tools;
                    replayer.seq++;
                    Part.ToolCall toolCall = new Part.ToolCall("replay-read-" + replayer.seq, dump2, "{}", (String) null, 8, (DefaultConstructorMarker) null);
                    Integer numBoxInt = Boxing.boxInt(0);
                    c00291.L$0 = replayer;
                    c00291.L$1 = dump2;
                    c00291.label = 1;
                    objExecuteRead = toolDispatcher.executeRead(toolCall, numBoxInt, c00291);
                    if (objExecuteRead == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dump = dump2;
                    break;
                    break;
                case 1:
                    dump = (String) c00291.L$1;
                    replayer = (Replayer) c00291.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecuteRead = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ToolExecution r = (ToolExecution) objExecuteRead;
            Object obj = r.getContent().get("snapshotId");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                return null;
            }
            return ScreenContextKt.getInterfaces(replayer.tools).snapshotFor(replayer.tools.declared$core(dump), new JsonObject(MapsKt.mapOf(TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(it)))));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final JsonObject build(RouteStep step, List<String> slots) {
        JsonObject o;
        JsonElement jsonElementJsonPrimitive;
        try {
            JsonObject toJsonElement = Json.Default.parseToJsonElement(step.getArgsJson());
            o = toJsonElement instanceof JsonObject ? toJsonElement : null;
        } catch (Exception e) {
            o = null;
        }
        if (o == null) {
            return null;
        }
        Map out = new LinkedHashMap();
        for (Map.Entry entry : ((Map) o).entrySet()) {
            String k = (String) entry.getKey();
            JsonElement v = (JsonElement) entry.getValue();
            switch (k.hashCode()) {
                case -1113817601:
                    if (k.equals("snapshotId")) {
                        continue;
                    } else {
                        if (!(v instanceof JsonPrimitive) && ((JsonPrimitive) v).isString()) {
                            String strFill$core = INSTANCE.fill$core(((JsonPrimitive) v).getContent(), slots);
                            if (strFill$core == null) {
                                return null;
                            }
                            jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive(strFill$core);
                        } else {
                            if (SLOT.containsMatchIn(v.toString())) {
                                return null;
                            }
                            jsonElementJsonPrimitive = v;
                        }
                        out.put(k, jsonElementJsonPrimitive);
                    }
                    break;
                case -880905839:
                    if (k.equals("target")) {
                        continue;
                    } else {
                        if (!(v instanceof JsonPrimitive)) {
                            if (SLOT.containsMatchIn(v.toString())) {
                                return null;
                            }
                            jsonElementJsonPrimitive = v;
                        } else {
                            if (SLOT.containsMatchIn(v.toString())) {
                                return null;
                            }
                            jsonElementJsonPrimitive = v;
                        }
                        out.put(k, jsonElementJsonPrimitive);
                    }
                    break;
                case 112787:
                    if (k.equals("ref")) {
                        continue;
                    } else {
                        if (!(v instanceof JsonPrimitive)) {
                            if (SLOT.containsMatchIn(v.toString())) {
                                return null;
                            }
                            jsonElementJsonPrimitive = v;
                        } else {
                            if (SLOT.containsMatchIn(v.toString())) {
                                return null;
                            }
                            jsonElementJsonPrimitive = v;
                        }
                        out.put(k, jsonElementJsonPrimitive);
                    }
                    break;
                default:
                    if (!(v instanceof JsonPrimitive)) {
                        if (SLOT.containsMatchIn(v.toString())) {
                            return null;
                        }
                        jsonElementJsonPrimitive = v;
                    } else {
                        if (SLOT.containsMatchIn(v.toString())) {
                            return null;
                        }
                        jsonElementJsonPrimitive = v;
                    }
                    out.put(k, jsonElementJsonPrimitive);
                    break;
            }
        }
        return new JsonObject(out);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    private final UiElement find(ScreenSnapshot s, Selector sel, List<String> slots) {
        UiElement pick;
        int count$iv;
        boolean z;
        String name = INSTANCE.fill$core(sel.getName(), slots);
        if (name == null) {
            return null;
        }
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if (!Intrinsics.areEqual(it.getRole(), sel.getRole()) || !Intrinsics.areEqual(it.getResourceId(), sel.getResourceId())) {
                z = false;
            } else if ((name.length() == 0) || Intrinsics.areEqual(StringsKt.trim(it.getName()).toString(), name)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List same = (List) destination$iv$iv;
        if (same.size() == 1) {
            return (UiElement) CollectionsKt.single(same);
        }
        if (same.isEmpty() || sel.getUniqueAtRecord() || sel.getBounds().size() != 4 || (pick = (UiElement) CollectionsKt.getOrNull(same, sel.getOrdinal())) == null) {
            return null;
        }
        if (!find$near(this, sel, pick)) {
            pick = null;
        }
        if (pick == null) {
            return null;
        }
        List $this$count$iv = same;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                UiElement p0 = (UiElement) element$iv;
                if (find$near(this, sel, p0) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (count$iv == 1) {
            return pick;
        }
        return null;
    }

    private static final boolean find$near(Replayer this$0, Selector $sel, UiElement e) {
        return e.getBounds().size() == 4 && Math.hypot(this$0.cx(e.getBounds()) - this$0.cx($sel.getBounds()), this$0.cy(e.getBounds()) - this$0.cy($sel.getBounds())) <= NEAR;
    }

    private final double cx(List<Integer> b) {
        return ((double) (b.get(0).intValue() + b.get(2).intValue())) / 2.0d;
    }

    private final double cy(List<Integer> b) {
        return ((double) (b.get(1).intValue() + b.get(3).intValue())) / 2.0d;
    }

    private final String summary(ScreenSnapshot s) {
        String packageName = s.getPackageName();
        if (packageName == null) {
            packageName = "unknown app";
        }
        Iterable $this$map$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it = (UiElement) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim(it.getName()).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return packageName + ": " + CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv2), 8), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final void emit(RunEvent e) {
        try {
            this.sink.event(e);
        } catch (CancellationException x) {
            throw x;
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0000¢\u0006\u0002\b\u0010J\u001c\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/replay/Replayer$Companion;", "", "<init>", "()V", "NOT_EXECUTED", "", "", "NEAR", "", "PROTECTED_SEEN", "SLOT", "Lkotlin/text/Regex;", "fill", "s", "slots", "", "fill$core", "describe", "step", "Lcom/mibot/core/replay/RouteStep;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String fill$core(String s, final List<String> slots) {
            Intrinsics.checkNotNullParameter(s, "s");
            Intrinsics.checkNotNullParameter(slots, "slots");
            final Ref.BooleanRef bad = new Ref.BooleanRef();
            String out = Replayer.SLOT.replace(s, new Function1() { // from class: com.mibot.core.replay.Replayer$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return Replayer.Companion.fill$lambda$1(slots, bad, (MatchResult) obj);
                }
            });
            if (bad.element) {
                return null;
            }
            return out;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence fill$lambda$1(List $slots, Ref.BooleanRef $bad, MatchResult m) {
            Intrinsics.checkNotNullParameter(m, "m");
            String str = (String) CollectionsKt.getOrNull($slots, Integer.parseInt((String) m.getGroupValues().get(1)) - 1);
            if (str == null) {
                Companion companion = Replayer.INSTANCE;
                $bad.element = true;
                str = "";
            }
            return str;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006f  */
        public final String describe(RouteStep step, List<String> slots) {
            JsonObject o;
            String it;
            String it2;
            String it3;
            String it4;
            String it5;
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(slots, "slots");
            try {
                JsonElement toJsonElement = Json.Default.parseToJsonElement(step.getArgsJson());
                o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (Exception e) {
                o = null;
            }
            String[] strArr = new String[5];
            Selector target = step.getTarget();
            if (target == null || (it4 = target.getName()) == null || (it5 = Replayer.INSTANCE.fill$core(it4, slots)) == null) {
                it = null;
            } else {
                if (!(it5.length() > 0)) {
                    it5 = null;
                }
                if (it5 != null) {
                    it = "「" + it5 + "」";
                } else {
                    it = null;
                }
            }
            strArr[0] = it;
            JsonElement jsonElement = o != null ? (JsonElement) o.get("text") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            strArr[1] = (jsonPrimitive == null || (it2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (it3 = Replayer.INSTANCE.fill$core(it2, slots)) == null) ? null : "type 「" + it3 + "」";
            JsonElement jsonElement2 = o != null ? (JsonElement) o.get("package") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            strArr[2] = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
            JsonElement jsonElement3 = o != null ? (JsonElement) o.get("direction") : null;
            JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            strArr[3] = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
            JsonElement jsonElement4 = o != null ? (JsonElement) o.get("key") : null;
            JsonPrimitive jsonPrimitive4 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
            strArr[4] = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
            String what = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            return what.length() == 0 ? step.getTool() : step.getTool() + " " + what;
        }
    }
}
