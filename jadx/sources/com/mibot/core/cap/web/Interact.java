package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.ArgsKt;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.CdpKeys;
import com.mibot.core.uistate.DwellStop;
import com.mibot.core.uistate.DwellStopKt;
import com.mibot.core.uistate.KeyCombo;
import com.mibot.core.uistate.KeyModifier;
import com.mibot.core.uistate.RefStabilizer;
import com.mibot.core.uistate.Resolved;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import io.opentelemetry.proto.trace.v1.Span;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Interact.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J8\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0082@¢\u0006\u0002\u0010)JB\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020$2\u0006\u0010 \u001a\u00020!2\"\u0010,\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0.\u0012\u0006\u0012\u0004\u0018\u00010/0-H\u0082@¢\u0006\u0002\u00100J \u00101\u001a\u00020&2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/mibot/core/cap/web/Interact;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "showsScreenAfter", "", "getShowsScreenAfter", "()Z", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "point", "Lcom/mibot/core/cap/web/WebPoint;", "refKey", "", "xKey", "yKey", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withPortPoint", "p", "act", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mibot/core/cap/web/WebPoint;Lcom/mibot/core/tool/ToolContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Interact implements WebTool {
    public static final Interact INSTANCE = new Interact();
    private static final Verb verb = Verb.Interact;
    private static final Risk risk = Risk.External;
    private static final GateTarget gateTarget = GateTarget.Interact;
    private static final boolean showsScreenAfter = true;
    private static final boolean reportsEffect = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("web_interact", Prompts.INSTANCE.tool("web_interact", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("action", ToolDefKt.str("What to do.", CollectionsKt.listOf(new String[]{"hover", "drag", "select", "key", "dialog"}))), TuplesKt.to("ref", ToolDefKt.str$default("Element from the latest web_observe/web_list_elements: hover target, drag start, or the drop-down for select.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of that web_observe/web_list_elements result (also used for toRef).", (List) null, 2, (Object) null)), TuplesKt.to("x", ToolDefKt.int("Instead of ref for hover/drag: point 0-999 across the screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.int("Instead of ref for hover/drag: point 0-999 down the screen.", 0, 999)), TuplesKt.to("toRef", ToolDefKt.str$default("drag: element to release over.", (List) null, 2, (Object) null)), TuplesKt.to("toX", ToolDefKt.int("drag: release point 0-999 across, instead of toRef.", 0, 999)), TuplesKt.to("toY", ToolDefKt.int("drag: release point 0-999 down, instead of toRef.", 0, 999)), TuplesKt.to("steps", ToolDefKt.int("drag: mouse moves between press and release, 1-50 (default 10).", 1, 50)), TuplesKt.to("option", ToolDefKt.str$default("select: the option's shown text or its value.", (List) null, 2, (Object) null)), TuplesKt.to("answer", ToolDefKt.str("dialog: accept (OK) or dismiss (Cancel) the page's open dialog.", CollectionsKt.listOf(new String[]{"accept", "dismiss"}))), TuplesKt.to("text", ToolDefKt.str$default("dialog: text to enter into a prompt dialog before accepting (default: its prefilled text).", (List) null, 2, (Object) null)), TuplesKt.to("key", ToolDefKt.str$default("key: one key (Enter, Tab, Escape, Backspace, Delete, Space, ArrowUp/Down/Left/Right, Home, End, PageUp, PageDown, a letter or digit), optionally after Control+, Shift+, Alt+ or Meta+.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("action"));

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Interact", f = "Interact.kt", i = {1, 1, 1, 4, 4, 4, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {81, 91, 92, 97, 100, 101, 104, 105, 107}, m = "execute", n = {"ctx", "w", "combo", "this", "ctx", "w", "this", "a", "ctx", "w", "this", "a", "ctx", "w", "from"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interact.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$point$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Interact", f = "Interact.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {126}, m = "point", n = {"x", "y"}, s = {"L$0", "L$1"})
    static final class C00101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00101(Continuation<? super C00101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interact.this.point(null, null, null, null, null, (Continuation) this);
        }
    }

    private Interact() {
    }

    public String aimAt(JsonObject o) {
        return WebTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return WebTool.DefaultImpls.approvalRisk(this, args);
    }

    @Override // com.mibot.core.cap.web.WebTool
    public boolean available(ToolContext ctx) {
        return WebTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return WebTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return WebTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return WebTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.web.WebTool
    public String getCapability() {
        return WebTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return WebTool.DefaultImpls.getComposite(this);
    }

    public Concurrency getConcurrency() {
        return WebTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return WebTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return WebTool.DefaultImpls.getEntry(this);
    }

    public String getLabel() {
        return WebTool.DefaultImpls.getLabel(this);
    }

    public String getName() {
        return WebTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return WebTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return WebTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return WebTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getWideTarget() {
        return WebTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return WebTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return WebTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return WebTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public GateTarget getGateTarget() {
        return gateTarget;
    }

    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    public boolean getReportsEffect() {
        return reportsEffect;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:106:0x02db  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fc A[Catch: DwellStop -> 0x031c, TryCatch #0 {DwellStop -> 0x031c, blocks: (B:117:0x0317, B:111:0x02f6, B:113:0x02fc), top: B:195:0x02f6 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0313 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0314  */
    /* JADX WARN: Code duplicated, block: B:121:0x031e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0330 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x033e  */
    /* JADX WARN: Code duplicated, block: B:130:0x035d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0365  */
    /* JADX WARN: Code duplicated, block: B:134:0x0373  */
    /* JADX WARN: Code duplicated, block: B:135:0x0378  */
    /* JADX WARN: Code duplicated, block: B:137:0x0380  */
    /* JADX WARN: Code duplicated, block: B:139:0x0392  */
    /* JADX WARN: Code duplicated, block: B:141:0x03a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:154:0x03de  */
    /* JADX WARN: Code duplicated, block: B:161:0x0410 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x0411  */
    /* JADX WARN: Code duplicated, block: B:165:0x041a  */
    /* JADX WARN: Code duplicated, block: B:169:0x043f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x0444  */
    /* JADX WARN: Code duplicated, block: B:174:0x0463 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x0464  */
    /* JADX WARN: Code duplicated, block: B:178:0x046a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0474  */
    /* JADX WARN: Code duplicated, block: B:181:0x0479  */
    /* JADX WARN: Code duplicated, block: B:184:0x049c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:186:0x049e  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:199:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[LOOP:1: B:93:0x02bb->B:205:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ef A[LOOP:0: B:45:0x01c2->B:58:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0209  */
    /* JADX WARN: Code duplicated, block: B:65:0x0214  */
    /* JADX WARN: Code duplicated, block: B:67:0x021a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0225  */
    /* JADX WARN: Code duplicated, block: B:70:0x0246 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0247  */
    /* JADX WARN: Code duplicated, block: B:74:0x024e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0265 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0267  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x026f  */
    /* JADX WARN: Code duplicated, block: B:82:0x027e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0286  */
    /* JADX WARN: Code duplicated, block: B:85:0x0298  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x02cc  */
    public Object execute(Args args, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError, NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Interact interact;
        Set allowed;
        Iterator it;
        Args a;
        Object element$iv;
        String it2;
        WebPort w;
        ToolContext ctx2;
        Interact interact2;
        Object obj;
        Args a2;
        String answer;
        Object objAnswerDialog;
        ToolContext toolContext;
        int i;
        Interact interact3;
        Pair ref;
        String option;
        Object objWithPortRef;
        Interact interact4;
        Object obj2;
        String spec;
        KeyCombo combo;
        KeyCombo combo2;
        Iterable $this$any$iv;
        Iterator it3;
        boolean z;
        KeyModifier it4;
        boolean z2;
        PageDwell dwell;
        Object $result;
        WebPort w2;
        ToolContext ctx3;
        Object objBefore$default;
        KeyCombo combo3;
        ToolContext ctx4;
        Interact interact5;
        Continuation continuation2;
        Object objPoint;
        Object obj3;
        WebPort w3;
        Interact interact6;
        ToolContext ctx5;
        String str;
        Object objPoint2;
        String it5;
        boolean z3;
        DwellStop e;
        Object objPressCombo;
        WebPoint at;
        Object objWithPortPoint;
        WebPoint webPoint;
        WebPoint from;
        Object objPoint3;
        Args a3;
        WebPoint to;
        Integer numInt;
        int iIntValue;
        Object objWithPortPoint2;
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
        Object $result2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str2 = "ref";
        switch (anonymousClass2.label) {
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result2);
                Args a4 = args;
                String action = Args.str$default(a4, "action", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(action);
                switch (action.hashCode()) {
                    case -1332085432:
                        interact = this;
                        if (!action.equals("dialog")) {
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        }
                        allowed = SetsKt.setOf(new String[]{"answer", "text"});
                        Iterable $this$firstOrNull$iv = a4.getO().keySet();
                        it = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                it5 = (String) element$iv;
                                if (Intrinsics.areEqual(it5, "action")) {
                                    a = a4;
                                } else {
                                    a = a4;
                                    if (Intrinsics.areEqual(it5, "reason") && !allowed.contains(it5)) {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        a4 = a;
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                    a4 = a;
                                }
                            } else {
                                a = a4;
                                element$iv = null;
                            }
                        }
                        it2 = (String) element$iv;
                        if (it2 != null) {
                            throw new ArgError(it2, "not used by action " + action);
                        }
                        w = WebCapabilityKt.getWeb(ctx);
                        Intrinsics.checkNotNull(w);
                        switch (action.hashCode()) {
                            case -1332085432:
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                if (action.equals("dialog")) {
                                    answer = Args.str$default(a2, "answer", 0, 0, 6, (Object) null);
                                    if (answer == null) {
                                        throw new ArgError("answer", "required for action dialog: accept or dismiss");
                                    }
                                    if (Intrinsics.areEqual(answer, "accept") && !Intrinsics.areEqual(answer, "dismiss")) {
                                        throw new ArgError("answer", "must be accept or dismiss");
                                    }
                                    boolean zAreEqual = Intrinsics.areEqual(answer, "accept");
                                    String strStr$default = Args.str$default(a2, "text", 0, AttachedPage.MAX_SELECTION, 2, (Object) null);
                                    anonymousClass2.L$0 = ctx2;
                                    anonymousClass2.label = 1;
                                    objAnswerDialog = w.answerDialog(zAreEqual, strStr$default, anonymousClass2);
                                    if (objAnswerDialog == obj) {
                                        return obj;
                                    }
                                    $result2 = objAnswerDialog;
                                    toolContext = ctx2;
                                    return ScreenContextKt.action(toolContext, (ActionResult) $result2);
                                }
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps = iIntValue;
                                AnonymousClass7 anonymousClass7 = new AnonymousClass7(to, ctx2, w, steps, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass7, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            case -906021636:
                                interact3 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                if (action.equals("select")) {
                                    ref = Args.ref$default(a2, false, 1, (Object) null);
                                    if (ref == null) {
                                        throw new ArgError("ref", "required for action select");
                                    }
                                    option = Args.str$default(a2, "option", 0, 200, 2, (Object) null);
                                    if (option == null) {
                                        throw new ArgError("option", "required for action select");
                                    }
                                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(ctx, w, option, null);
                                    anonymousClass2.label = 4;
                                    objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass5, anonymousClass2);
                                    if (objWithPortRef == obj) {
                                        return obj;
                                    }
                                    return objWithPortRef;
                                }
                                interact2 = interact3;
                                ctx2 = ctx;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps2 = iIntValue;
                                AnonymousClass7 anonymousClass8 = new AnonymousClass7(to, ctx2, w, steps2, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass8, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            case 106079:
                                interact4 = interact;
                                a2 = a;
                                obj2 = null;
                                if (!action.equals("key")) {
                                    obj = coroutine_suspended;
                                    str2 = "ref";
                                    ctx2 = ctx;
                                    i = 1;
                                    interact2 = interact4;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps3 = iIntValue;
                                    AnonymousClass7 anonymousClass9 = new AnonymousClass7(to, ctx2, w, steps3, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass9, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                }
                                spec = Args.str$default(a2, "key", 0, 60, 2, (Object) null);
                                if (spec == null) {
                                    throw new ArgError("key", "required for action key");
                                }
                                combo = CdpKeys.INSTANCE.parseCombo(spec);
                                if (combo == null) {
                                    throw new ArgError("key", "not a supported key or combination: '" + spec + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                }
                                combo2 = combo;
                                $this$any$iv = combo2.getModifiers();
                                if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                    it3 = $this$any$iv.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            Object element$iv2 = it3.next();
                                            it4 = (KeyModifier) element$iv2;
                                            if (it4 != KeyModifier.Control || it4 == KeyModifier.Meta) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                z = true;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                if (!z && InteractKt.CLIPBOARD_KEYS.contains(combo2.getKey().getCode())) {
                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                }
                                try {
                                    dwell = WebCapabilityKt.getDwell(ctx);
                                    if (dwell != null) {
                                        anonymousClass2.L$0 = ctx;
                                        anonymousClass2.L$1 = w;
                                        anonymousClass2.L$2 = combo2;
                                        anonymousClass2.label = 2;
                                        $result = coroutine_suspended;
                                        objBefore$default = PageDwell.before$default(dwell, null, w, false, anonymousClass2, 5, null);
                                        if (objBefore$default == $result) {
                                            return $result;
                                        }
                                        w2 = w;
                                        combo3 = combo2;
                                        ctx4 = ctx;
                                        combo2 = combo3;
                                        ctx3 = ctx4;
                                    } else {
                                        $result = coroutine_suspended;
                                        w2 = w;
                                        ctx3 = ctx;
                                    }
                                    anonymousClass2.L$0 = ctx3;
                                    anonymousClass2.L$1 = obj2;
                                    anonymousClass2.L$2 = obj2;
                                    anonymousClass2.label = 3;
                                    objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                                    if (objPressCombo == $result) {
                                        return $result;
                                    }
                                    return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                                } catch (DwellStop e2) {
                                    e = e2;
                                    return DwellStopKt.dwellStopped(e);
                                }
                            case 99469628:
                                if (action.equals("hover")) {
                                    interact5 = interact;
                                    anonymousClass2.L$0 = interact5;
                                    anonymousClass2.L$1 = ctx;
                                    anonymousClass2.L$2 = w;
                                    anonymousClass2.label = 5;
                                    continuation2 = null;
                                    objPoint = interact5.point(a, ctx, "ref", "x", "y", anonymousClass2);
                                    obj3 = coroutine_suspended;
                                    if (objPoint == obj3) {
                                        return obj3;
                                    }
                                    w3 = w;
                                    interact6 = interact5;
                                    ctx5 = ctx;
                                    at = (WebPoint) objPoint;
                                    if (at != null) {
                                        throw new ArgError("ref", "give ref+snapshotId or x+y");
                                    }
                                    AnonymousClass6 anonymousClass6 = new AnonymousClass6(ctx5, w3, continuation2);
                                    anonymousClass2.L$0 = continuation2;
                                    anonymousClass2.L$1 = continuation2;
                                    anonymousClass2.L$2 = continuation2;
                                    anonymousClass2.label = 6;
                                    objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass6, anonymousClass2);
                                    if (objWithPortPoint == obj3) {
                                        return obj3;
                                    }
                                    return objWithPortPoint;
                                }
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps4 = iIntValue;
                                AnonymousClass7 anonymousClass10 = new AnonymousClass7(to, ctx2, w, steps4, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass10, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            default:
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps5 = iIntValue;
                                AnonymousClass7 anonymousClass11 = new AnonymousClass7(to, ctx2, w, steps5, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass11, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                        }
                    case -906021636:
                        interact = this;
                        if (action.equals("select")) {
                            allowed = SetsKt.setOf(new String[]{"ref", "snapshotId", "option"});
                            Iterable $this$firstOrNull$iv2 = a4.getO().keySet();
                            it = $this$firstOrNull$iv2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    it5 = (String) element$iv;
                                    if (Intrinsics.areEqual(it5, "action")) {
                                        a = a4;
                                        if (Intrinsics.areEqual(it5, "reason")) {
                                        }
                                        if (z3) {
                                            a4 = a;
                                        }
                                    } else {
                                        a = a4;
                                    }
                                    z3 = false;
                                    if (z3) {
                                        a4 = a;
                                    }
                                } else {
                                    a = a4;
                                    element$iv = null;
                                }
                                break;
                            }
                            it2 = (String) element$iv;
                            if (it2 != null) {
                                throw new ArgError(it2, "not used by action " + action);
                            }
                            w = WebCapabilityKt.getWeb(ctx);
                            Intrinsics.checkNotNull(w);
                            switch (action.hashCode()) {
                                case -1332085432:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("dialog")) {
                                        answer = Args.str$default(a2, "answer", 0, 0, 6, (Object) null);
                                        if (answer == null) {
                                            throw new ArgError("answer", "required for action dialog: accept or dismiss");
                                        }
                                        if (Intrinsics.areEqual(answer, "accept")) {
                                            break;
                                        }
                                        boolean zAreEqual2 = Intrinsics.areEqual(answer, "accept");
                                        String strStr$default2 = Args.str$default(a2, "text", 0, AttachedPage.MAX_SELECTION, 2, (Object) null);
                                        anonymousClass2.L$0 = ctx2;
                                        anonymousClass2.label = 1;
                                        objAnswerDialog = w.answerDialog(zAreEqual2, strStr$default2, anonymousClass2);
                                        if (objAnswerDialog == obj) {
                                            return obj;
                                        }
                                        $result2 = objAnswerDialog;
                                        toolContext = ctx2;
                                        return ScreenContextKt.action(toolContext, (ActionResult) $result2);
                                    }
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps6 = iIntValue;
                                    AnonymousClass7 anonymousClass12 = new AnonymousClass7(to, ctx2, w, steps6, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass12, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case -906021636:
                                    interact3 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("select")) {
                                        ref = Args.ref$default(a2, false, 1, (Object) null);
                                        if (ref == null) {
                                            throw new ArgError("ref", "required for action select");
                                        }
                                        option = Args.str$default(a2, "option", 0, 200, 2, (Object) null);
                                        if (option == null) {
                                            throw new ArgError("option", "required for action select");
                                        }
                                        AnonymousClass5 anonymousClass13 = new AnonymousClass5(ctx, w, option, null);
                                        anonymousClass2.label = 4;
                                        objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass13, anonymousClass2);
                                        if (objWithPortRef == obj) {
                                            return obj;
                                        }
                                        return objWithPortRef;
                                    }
                                    interact2 = interact3;
                                    ctx2 = ctx;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps7 = iIntValue;
                                    AnonymousClass7 anonymousClass14 = new AnonymousClass7(to, ctx2, w, steps7, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass14, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case 106079:
                                    interact4 = interact;
                                    a2 = a;
                                    obj2 = null;
                                    if (!action.equals("key")) {
                                        obj = coroutine_suspended;
                                        str2 = "ref";
                                        ctx2 = ctx;
                                        i = 1;
                                        interact2 = interact4;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.label = 7;
                                        str = str2;
                                        objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                        if (objPoint2 == obj) {
                                            return obj;
                                        }
                                        webPoint = (WebPoint) objPoint2;
                                        if (webPoint != null) {
                                            throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        from = webPoint;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.L$4 = from;
                                        anonymousClass2.label = 8;
                                        objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objPoint3 == obj) {
                                            return obj;
                                        }
                                        a3 = a2;
                                        to = (WebPoint) objPoint3;
                                        if (to == null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numInt = a3.int("steps", i, 50);
                                        if (numInt != null) {
                                            iIntValue = numInt.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        int steps8 = iIntValue;
                                        AnonymousClass7 anonymousClass15 = new AnonymousClass7(to, ctx2, w, steps8, null);
                                        anonymousClass2.L$0 = null;
                                        anonymousClass2.L$1 = null;
                                        anonymousClass2.L$2 = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 9;
                                        objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass15, anonymousClass2);
                                        if (objWithPortPoint2 == obj) {
                                            return obj;
                                        }
                                        return objWithPortPoint2;
                                    }
                                    spec = Args.str$default(a2, "key", 0, 60, 2, (Object) null);
                                    if (spec == null) {
                                        throw new ArgError("key", "required for action key");
                                    }
                                    combo = CdpKeys.INSTANCE.parseCombo(spec);
                                    if (combo == null) {
                                        throw new ArgError("key", "not a supported key or combination: '" + spec + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                    }
                                    combo2 = combo;
                                    $this$any$iv = combo2.getModifiers();
                                    if ($this$any$iv instanceof Collection) {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv3 = it3.next();
                                                it4 = (KeyModifier) element$iv3;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    } else {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv4 = it3.next();
                                                it4 = (KeyModifier) element$iv4;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        break;
                                    }
                                    dwell = WebCapabilityKt.getDwell(ctx);
                                    if (dwell != null) {
                                        anonymousClass2.L$0 = ctx;
                                        anonymousClass2.L$1 = w;
                                        anonymousClass2.L$2 = combo2;
                                        anonymousClass2.label = 2;
                                        $result = coroutine_suspended;
                                        objBefore$default = PageDwell.before$default(dwell, null, w, false, anonymousClass2, 5, null);
                                        if (objBefore$default == $result) {
                                            return $result;
                                        }
                                        w2 = w;
                                        combo3 = combo2;
                                        ctx4 = ctx;
                                        combo2 = combo3;
                                        ctx3 = ctx4;
                                    } else {
                                        $result = coroutine_suspended;
                                        w2 = w;
                                        ctx3 = ctx;
                                    }
                                    anonymousClass2.L$0 = ctx3;
                                    anonymousClass2.L$1 = obj2;
                                    anonymousClass2.L$2 = obj2;
                                    anonymousClass2.label = 3;
                                    objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                                    if (objPressCombo == $result) {
                                        return $result;
                                    }
                                    return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                                case 99469628:
                                    if (action.equals("hover")) {
                                        interact5 = interact;
                                        anonymousClass2.L$0 = interact5;
                                        anonymousClass2.L$1 = ctx;
                                        anonymousClass2.L$2 = w;
                                        anonymousClass2.label = 5;
                                        continuation2 = null;
                                        objPoint = interact5.point(a, ctx, "ref", "x", "y", anonymousClass2);
                                        obj3 = coroutine_suspended;
                                        if (objPoint == obj3) {
                                            return obj3;
                                        }
                                        w3 = w;
                                        interact6 = interact5;
                                        ctx5 = ctx;
                                        at = (WebPoint) objPoint;
                                        if (at != null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y");
                                        }
                                        AnonymousClass6 anonymousClass16 = new AnonymousClass6(ctx5, w3, continuation2);
                                        anonymousClass2.L$0 = continuation2;
                                        anonymousClass2.L$1 = continuation2;
                                        anonymousClass2.L$2 = continuation2;
                                        anonymousClass2.label = 6;
                                        objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass16, anonymousClass2);
                                        if (objWithPortPoint == obj3) {
                                            return obj3;
                                        }
                                        return objWithPortPoint;
                                    }
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps9 = iIntValue;
                                    AnonymousClass7 anonymousClass17 = new AnonymousClass7(to, ctx2, w, steps9, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass17, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                default:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps10 = iIntValue;
                                    AnonymousClass7 anonymousClass18 = new AnonymousClass7(to, ctx2, w, steps10, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass18, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                            }
                        }
                        throw new ArgError("action", "must be hover, drag, select, key or dialog");
                    case 106079:
                        interact = this;
                        if (action.equals("key")) {
                            allowed = SetsKt.setOf("key");
                            Iterable $this$firstOrNull$iv3 = a4.getO().keySet();
                            it = $this$firstOrNull$iv3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    it5 = (String) element$iv;
                                    if (Intrinsics.areEqual(it5, "action")) {
                                        a = a4;
                                        if (Intrinsics.areEqual(it5, "reason")) {
                                        }
                                        if (z3) {
                                            a4 = a;
                                        }
                                    } else {
                                        a = a4;
                                    }
                                    z3 = false;
                                    if (z3) {
                                        a4 = a;
                                    }
                                } else {
                                    a = a4;
                                    element$iv = null;
                                }
                                break;
                            }
                            it2 = (String) element$iv;
                            if (it2 != null) {
                                throw new ArgError(it2, "not used by action " + action);
                            }
                            w = WebCapabilityKt.getWeb(ctx);
                            Intrinsics.checkNotNull(w);
                            switch (action.hashCode()) {
                                case -1332085432:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("dialog")) {
                                        answer = Args.str$default(a2, "answer", 0, 0, 6, (Object) null);
                                        if (answer == null) {
                                            throw new ArgError("answer", "required for action dialog: accept or dismiss");
                                        }
                                        if (Intrinsics.areEqual(answer, "accept")) {
                                            break;
                                        }
                                        boolean zAreEqual3 = Intrinsics.areEqual(answer, "accept");
                                        String strStr$default3 = Args.str$default(a2, "text", 0, AttachedPage.MAX_SELECTION, 2, (Object) null);
                                        anonymousClass2.L$0 = ctx2;
                                        anonymousClass2.label = 1;
                                        objAnswerDialog = w.answerDialog(zAreEqual3, strStr$default3, anonymousClass2);
                                        if (objAnswerDialog == obj) {
                                            return obj;
                                        }
                                        $result2 = objAnswerDialog;
                                        toolContext = ctx2;
                                        return ScreenContextKt.action(toolContext, (ActionResult) $result2);
                                    }
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps11 = iIntValue;
                                    AnonymousClass7 anonymousClass19 = new AnonymousClass7(to, ctx2, w, steps11, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass19, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case -906021636:
                                    interact3 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("select")) {
                                        ref = Args.ref$default(a2, false, 1, (Object) null);
                                        if (ref == null) {
                                            throw new ArgError("ref", "required for action select");
                                        }
                                        option = Args.str$default(a2, "option", 0, 200, 2, (Object) null);
                                        if (option == null) {
                                            throw new ArgError("option", "required for action select");
                                        }
                                        AnonymousClass5 anonymousClass110 = new AnonymousClass5(ctx, w, option, null);
                                        anonymousClass2.label = 4;
                                        objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass110, anonymousClass2);
                                        if (objWithPortRef == obj) {
                                            return obj;
                                        }
                                        return objWithPortRef;
                                    }
                                    interact2 = interact3;
                                    ctx2 = ctx;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps12 = iIntValue;
                                    AnonymousClass7 anonymousClass111 = new AnonymousClass7(to, ctx2, w, steps12, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass111, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case 106079:
                                    interact4 = interact;
                                    a2 = a;
                                    obj2 = null;
                                    if (!action.equals("key")) {
                                        obj = coroutine_suspended;
                                        str2 = "ref";
                                        ctx2 = ctx;
                                        i = 1;
                                        interact2 = interact4;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.label = 7;
                                        str = str2;
                                        objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                        if (objPoint2 == obj) {
                                            return obj;
                                        }
                                        webPoint = (WebPoint) objPoint2;
                                        if (webPoint != null) {
                                            throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        from = webPoint;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.L$4 = from;
                                        anonymousClass2.label = 8;
                                        objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objPoint3 == obj) {
                                            return obj;
                                        }
                                        a3 = a2;
                                        to = (WebPoint) objPoint3;
                                        if (to == null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numInt = a3.int("steps", i, 50);
                                        if (numInt != null) {
                                            iIntValue = numInt.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        int steps13 = iIntValue;
                                        AnonymousClass7 anonymousClass112 = new AnonymousClass7(to, ctx2, w, steps13, null);
                                        anonymousClass2.L$0 = null;
                                        anonymousClass2.L$1 = null;
                                        anonymousClass2.L$2 = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 9;
                                        objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass112, anonymousClass2);
                                        if (objWithPortPoint2 == obj) {
                                            return obj;
                                        }
                                        return objWithPortPoint2;
                                    }
                                    spec = Args.str$default(a2, "key", 0, 60, 2, (Object) null);
                                    if (spec == null) {
                                        throw new ArgError("key", "required for action key");
                                    }
                                    combo = CdpKeys.INSTANCE.parseCombo(spec);
                                    if (combo == null) {
                                        throw new ArgError("key", "not a supported key or combination: '" + spec + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                    }
                                    combo2 = combo;
                                    $this$any$iv = combo2.getModifiers();
                                    if ($this$any$iv instanceof Collection) {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv5 = it3.next();
                                                it4 = (KeyModifier) element$iv5;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    } else {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv6 = it3.next();
                                                it4 = (KeyModifier) element$iv6;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        break;
                                    }
                                    dwell = WebCapabilityKt.getDwell(ctx);
                                    if (dwell != null) {
                                        anonymousClass2.L$0 = ctx;
                                        anonymousClass2.L$1 = w;
                                        anonymousClass2.L$2 = combo2;
                                        anonymousClass2.label = 2;
                                        $result = coroutine_suspended;
                                        objBefore$default = PageDwell.before$default(dwell, null, w, false, anonymousClass2, 5, null);
                                        if (objBefore$default == $result) {
                                            return $result;
                                        }
                                        w2 = w;
                                        combo3 = combo2;
                                        ctx4 = ctx;
                                        combo2 = combo3;
                                        ctx3 = ctx4;
                                    } else {
                                        $result = coroutine_suspended;
                                        w2 = w;
                                        ctx3 = ctx;
                                    }
                                    anonymousClass2.L$0 = ctx3;
                                    anonymousClass2.L$1 = obj2;
                                    anonymousClass2.L$2 = obj2;
                                    anonymousClass2.label = 3;
                                    objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                                    if (objPressCombo == $result) {
                                        return $result;
                                    }
                                    return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                                case 99469628:
                                    if (action.equals("hover")) {
                                        interact5 = interact;
                                        anonymousClass2.L$0 = interact5;
                                        anonymousClass2.L$1 = ctx;
                                        anonymousClass2.L$2 = w;
                                        anonymousClass2.label = 5;
                                        continuation2 = null;
                                        objPoint = interact5.point(a, ctx, "ref", "x", "y", anonymousClass2);
                                        obj3 = coroutine_suspended;
                                        if (objPoint == obj3) {
                                            return obj3;
                                        }
                                        w3 = w;
                                        interact6 = interact5;
                                        ctx5 = ctx;
                                        at = (WebPoint) objPoint;
                                        if (at != null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y");
                                        }
                                        AnonymousClass6 anonymousClass113 = new AnonymousClass6(ctx5, w3, continuation2);
                                        anonymousClass2.L$0 = continuation2;
                                        anonymousClass2.L$1 = continuation2;
                                        anonymousClass2.L$2 = continuation2;
                                        anonymousClass2.label = 6;
                                        objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass113, anonymousClass2);
                                        if (objWithPortPoint == obj3) {
                                            return obj3;
                                        }
                                        return objWithPortPoint;
                                    }
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps14 = iIntValue;
                                    AnonymousClass7 anonymousClass114 = new AnonymousClass7(to, ctx2, w, steps14, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass114, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                default:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps15 = iIntValue;
                                    AnonymousClass7 anonymousClass115 = new AnonymousClass7(to, ctx2, w, steps15, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass115, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                            }
                        }
                        throw new ArgError("action", "must be hover, drag, select, key or dialog");
                    case 3091764:
                        interact = this;
                        if (action.equals("drag")) {
                            allowed = SetsKt.setOf(new String[]{"ref", "snapshotId", "x", "y", "toRef", "toX", "toY", "steps"});
                            Iterable $this$firstOrNull$iv4 = a4.getO().keySet();
                            it = $this$firstOrNull$iv4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    it5 = (String) element$iv;
                                    if (Intrinsics.areEqual(it5, "action")) {
                                        a = a4;
                                        if (Intrinsics.areEqual(it5, "reason")) {
                                        }
                                        if (z3) {
                                            a4 = a;
                                        }
                                    } else {
                                        a = a4;
                                    }
                                    z3 = false;
                                    if (z3) {
                                        a4 = a;
                                    }
                                } else {
                                    a = a4;
                                    element$iv = null;
                                }
                                break;
                            }
                            it2 = (String) element$iv;
                            if (it2 != null) {
                                throw new ArgError(it2, "not used by action " + action);
                            }
                            w = WebCapabilityKt.getWeb(ctx);
                            Intrinsics.checkNotNull(w);
                            switch (action.hashCode()) {
                                case -1332085432:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("dialog")) {
                                        answer = Args.str$default(a2, "answer", 0, 0, 6, (Object) null);
                                        if (answer == null) {
                                            throw new ArgError("answer", "required for action dialog: accept or dismiss");
                                        }
                                        if (Intrinsics.areEqual(answer, "accept")) {
                                            break;
                                        }
                                        boolean zAreEqual4 = Intrinsics.areEqual(answer, "accept");
                                        String strStr$default4 = Args.str$default(a2, "text", 0, AttachedPage.MAX_SELECTION, 2, (Object) null);
                                        anonymousClass2.L$0 = ctx2;
                                        anonymousClass2.label = 1;
                                        objAnswerDialog = w.answerDialog(zAreEqual4, strStr$default4, anonymousClass2);
                                        if (objAnswerDialog == obj) {
                                            return obj;
                                        }
                                        $result2 = objAnswerDialog;
                                        toolContext = ctx2;
                                        return ScreenContextKt.action(toolContext, (ActionResult) $result2);
                                    }
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps16 = iIntValue;
                                    AnonymousClass7 anonymousClass116 = new AnonymousClass7(to, ctx2, w, steps16, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass116, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case -906021636:
                                    interact3 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    if (action.equals("select")) {
                                        ref = Args.ref$default(a2, false, 1, (Object) null);
                                        if (ref == null) {
                                            throw new ArgError("ref", "required for action select");
                                        }
                                        option = Args.str$default(a2, "option", 0, 200, 2, (Object) null);
                                        if (option == null) {
                                            throw new ArgError("option", "required for action select");
                                        }
                                        AnonymousClass5 anonymousClass117 = new AnonymousClass5(ctx, w, option, null);
                                        anonymousClass2.label = 4;
                                        objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass117, anonymousClass2);
                                        if (objWithPortRef == obj) {
                                            return obj;
                                        }
                                        return objWithPortRef;
                                    }
                                    interact2 = interact3;
                                    ctx2 = ctx;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps17 = iIntValue;
                                    AnonymousClass7 anonymousClass118 = new AnonymousClass7(to, ctx2, w, steps17, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass118, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                case 106079:
                                    interact4 = interact;
                                    a2 = a;
                                    obj2 = null;
                                    if (!action.equals("key")) {
                                        obj = coroutine_suspended;
                                        str2 = "ref";
                                        ctx2 = ctx;
                                        i = 1;
                                        interact2 = interact4;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.label = 7;
                                        str = str2;
                                        objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                        if (objPoint2 == obj) {
                                            return obj;
                                        }
                                        webPoint = (WebPoint) objPoint2;
                                        if (webPoint != null) {
                                            throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        from = webPoint;
                                        anonymousClass2.L$0 = interact2;
                                        anonymousClass2.L$1 = a2;
                                        anonymousClass2.L$2 = ctx2;
                                        anonymousClass2.L$3 = w;
                                        anonymousClass2.L$4 = from;
                                        anonymousClass2.label = 8;
                                        objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objPoint3 == obj) {
                                            return obj;
                                        }
                                        a3 = a2;
                                        to = (WebPoint) objPoint3;
                                        if (to == null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numInt = a3.int("steps", i, 50);
                                        if (numInt != null) {
                                            iIntValue = numInt.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        int steps18 = iIntValue;
                                        AnonymousClass7 anonymousClass119 = new AnonymousClass7(to, ctx2, w, steps18, null);
                                        anonymousClass2.L$0 = null;
                                        anonymousClass2.L$1 = null;
                                        anonymousClass2.L$2 = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 9;
                                        objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass119, anonymousClass2);
                                        if (objWithPortPoint2 == obj) {
                                            return obj;
                                        }
                                        return objWithPortPoint2;
                                    }
                                    spec = Args.str$default(a2, "key", 0, 60, 2, (Object) null);
                                    if (spec == null) {
                                        throw new ArgError("key", "required for action key");
                                    }
                                    combo = CdpKeys.INSTANCE.parseCombo(spec);
                                    if (combo == null) {
                                        throw new ArgError("key", "not a supported key or combination: '" + spec + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                    }
                                    combo2 = combo;
                                    $this$any$iv = combo2.getModifiers();
                                    if ($this$any$iv instanceof Collection) {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv7 = it3.next();
                                                it4 = (KeyModifier) element$iv7;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    } else {
                                        it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv8 = it3.next();
                                                it4 = (KeyModifier) element$iv8;
                                                if (it4 != KeyModifier.Control) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        break;
                                    }
                                    dwell = WebCapabilityKt.getDwell(ctx);
                                    if (dwell != null) {
                                        anonymousClass2.L$0 = ctx;
                                        anonymousClass2.L$1 = w;
                                        anonymousClass2.L$2 = combo2;
                                        anonymousClass2.label = 2;
                                        $result = coroutine_suspended;
                                        objBefore$default = PageDwell.before$default(dwell, null, w, false, anonymousClass2, 5, null);
                                        if (objBefore$default == $result) {
                                            return $result;
                                        }
                                        w2 = w;
                                        combo3 = combo2;
                                        ctx4 = ctx;
                                        combo2 = combo3;
                                        ctx3 = ctx4;
                                    } else {
                                        $result = coroutine_suspended;
                                        w2 = w;
                                        ctx3 = ctx;
                                    }
                                    anonymousClass2.L$0 = ctx3;
                                    anonymousClass2.L$1 = obj2;
                                    anonymousClass2.L$2 = obj2;
                                    anonymousClass2.label = 3;
                                    objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                                    if (objPressCombo == $result) {
                                        return $result;
                                    }
                                    return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                                case 99469628:
                                    if (action.equals("hover")) {
                                        interact5 = interact;
                                        anonymousClass2.L$0 = interact5;
                                        anonymousClass2.L$1 = ctx;
                                        anonymousClass2.L$2 = w;
                                        anonymousClass2.label = 5;
                                        continuation2 = null;
                                        objPoint = interact5.point(a, ctx, "ref", "x", "y", anonymousClass2);
                                        obj3 = coroutine_suspended;
                                        if (objPoint == obj3) {
                                            return obj3;
                                        }
                                        w3 = w;
                                        interact6 = interact5;
                                        ctx5 = ctx;
                                        at = (WebPoint) objPoint;
                                        if (at != null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y");
                                        }
                                        AnonymousClass6 anonymousClass1110 = new AnonymousClass6(ctx5, w3, continuation2);
                                        anonymousClass2.L$0 = continuation2;
                                        anonymousClass2.L$1 = continuation2;
                                        anonymousClass2.L$2 = continuation2;
                                        anonymousClass2.label = 6;
                                        objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass1110, anonymousClass2);
                                        if (objWithPortPoint == obj3) {
                                            return obj3;
                                        }
                                        return objWithPortPoint;
                                    }
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps19 = iIntValue;
                                    AnonymousClass7 anonymousClass1111 = new AnonymousClass7(to, ctx2, w, steps19, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1111, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                default:
                                    ctx2 = ctx;
                                    interact2 = interact;
                                    obj = coroutine_suspended;
                                    a2 = a;
                                    i = 1;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps110 = iIntValue;
                                    AnonymousClass7 anonymousClass1112 = new AnonymousClass7(to, ctx2, w, steps110, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1112, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                            }
                        }
                        throw new ArgError("action", "must be hover, drag, select, key or dialog");
                    case 99469628:
                        if (!action.equals("hover")) {
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        }
                        interact = this;
                        allowed = SetsKt.setOf(new String[]{"ref", "snapshotId", "x", "y"});
                        Iterable $this$firstOrNull$iv5 = a4.getO().keySet();
                        it = $this$firstOrNull$iv5.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                it5 = (String) element$iv;
                                if (Intrinsics.areEqual(it5, "action")) {
                                    a = a4;
                                    if (Intrinsics.areEqual(it5, "reason")) {
                                    }
                                    if (z3) {
                                        a4 = a;
                                    }
                                } else {
                                    a = a4;
                                }
                                z3 = false;
                                if (z3) {
                                    a4 = a;
                                }
                            } else {
                                a = a4;
                                element$iv = null;
                            }
                            break;
                        }
                        it2 = (String) element$iv;
                        if (it2 != null) {
                            throw new ArgError(it2, "not used by action " + action);
                        }
                        w = WebCapabilityKt.getWeb(ctx);
                        Intrinsics.checkNotNull(w);
                        switch (action.hashCode()) {
                            case -1332085432:
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                if (action.equals("dialog")) {
                                    answer = Args.str$default(a2, "answer", 0, 0, 6, (Object) null);
                                    if (answer == null) {
                                        throw new ArgError("answer", "required for action dialog: accept or dismiss");
                                    }
                                    if (Intrinsics.areEqual(answer, "accept")) {
                                        break;
                                    }
                                    boolean zAreEqual5 = Intrinsics.areEqual(answer, "accept");
                                    String strStr$default5 = Args.str$default(a2, "text", 0, AttachedPage.MAX_SELECTION, 2, (Object) null);
                                    anonymousClass2.L$0 = ctx2;
                                    anonymousClass2.label = 1;
                                    objAnswerDialog = w.answerDialog(zAreEqual5, strStr$default5, anonymousClass2);
                                    if (objAnswerDialog == obj) {
                                        return obj;
                                    }
                                    $result2 = objAnswerDialog;
                                    toolContext = ctx2;
                                    return ScreenContextKt.action(toolContext, (ActionResult) $result2);
                                }
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps111 = iIntValue;
                                AnonymousClass7 anonymousClass1113 = new AnonymousClass7(to, ctx2, w, steps111, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1113, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            case -906021636:
                                interact3 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                if (action.equals("select")) {
                                    ref = Args.ref$default(a2, false, 1, (Object) null);
                                    if (ref == null) {
                                        throw new ArgError("ref", "required for action select");
                                    }
                                    option = Args.str$default(a2, "option", 0, 200, 2, (Object) null);
                                    if (option == null) {
                                        throw new ArgError("option", "required for action select");
                                    }
                                    AnonymousClass5 anonymousClass1114 = new AnonymousClass5(ctx, w, option, null);
                                    anonymousClass2.label = 4;
                                    objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass1114, anonymousClass2);
                                    if (objWithPortRef == obj) {
                                        return obj;
                                    }
                                    return objWithPortRef;
                                }
                                interact2 = interact3;
                                ctx2 = ctx;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps112 = iIntValue;
                                AnonymousClass7 anonymousClass1115 = new AnonymousClass7(to, ctx2, w, steps112, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1115, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            case 106079:
                                interact4 = interact;
                                a2 = a;
                                obj2 = null;
                                if (!action.equals("key")) {
                                    obj = coroutine_suspended;
                                    str2 = "ref";
                                    ctx2 = ctx;
                                    i = 1;
                                    interact2 = interact4;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.label = 7;
                                    str = str2;
                                    objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                    if (objPoint2 == obj) {
                                        return obj;
                                    }
                                    webPoint = (WebPoint) objPoint2;
                                    if (webPoint != null) {
                                        throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                    }
                                    from = webPoint;
                                    anonymousClass2.L$0 = interact2;
                                    anonymousClass2.L$1 = a2;
                                    anonymousClass2.L$2 = ctx2;
                                    anonymousClass2.L$3 = w;
                                    anonymousClass2.L$4 = from;
                                    anonymousClass2.label = 8;
                                    objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                    if (objPoint3 == obj) {
                                        return obj;
                                    }
                                    a3 = a2;
                                    to = (WebPoint) objPoint3;
                                    if (to == null) {
                                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                    }
                                    numInt = a3.int("steps", i, 50);
                                    if (numInt != null) {
                                        iIntValue = numInt.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    int steps113 = iIntValue;
                                    AnonymousClass7 anonymousClass1116 = new AnonymousClass7(to, ctx2, w, steps113, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 9;
                                    objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1116, anonymousClass2);
                                    if (objWithPortPoint2 == obj) {
                                        return obj;
                                    }
                                    return objWithPortPoint2;
                                }
                                spec = Args.str$default(a2, "key", 0, 60, 2, (Object) null);
                                if (spec == null) {
                                    throw new ArgError("key", "required for action key");
                                }
                                combo = CdpKeys.INSTANCE.parseCombo(spec);
                                if (combo == null) {
                                    throw new ArgError("key", "not a supported key or combination: '" + spec + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                }
                                combo2 = combo;
                                $this$any$iv = combo2.getModifiers();
                                if ($this$any$iv instanceof Collection) {
                                    it3 = $this$any$iv.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            Object element$iv9 = it3.next();
                                            it4 = (KeyModifier) element$iv9;
                                            if (it4 != KeyModifier.Control) {
                                                z2 = true;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                z = true;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                } else {
                                    it3 = $this$any$iv.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            Object element$iv10 = it3.next();
                                            it4 = (KeyModifier) element$iv10;
                                            if (it4 != KeyModifier.Control) {
                                                z2 = true;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                z = true;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                }
                                if (!z) {
                                    break;
                                }
                                dwell = WebCapabilityKt.getDwell(ctx);
                                if (dwell != null) {
                                    anonymousClass2.L$0 = ctx;
                                    anonymousClass2.L$1 = w;
                                    anonymousClass2.L$2 = combo2;
                                    anonymousClass2.label = 2;
                                    $result = coroutine_suspended;
                                    objBefore$default = PageDwell.before$default(dwell, null, w, false, anonymousClass2, 5, null);
                                    if (objBefore$default == $result) {
                                        return $result;
                                    }
                                    w2 = w;
                                    combo3 = combo2;
                                    ctx4 = ctx;
                                    combo2 = combo3;
                                    ctx3 = ctx4;
                                } else {
                                    $result = coroutine_suspended;
                                    w2 = w;
                                    ctx3 = ctx;
                                }
                                anonymousClass2.L$0 = ctx3;
                                anonymousClass2.L$1 = obj2;
                                anonymousClass2.L$2 = obj2;
                                anonymousClass2.label = 3;
                                objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                                if (objPressCombo == $result) {
                                    return $result;
                                }
                                return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                            case 99469628:
                                if (action.equals("hover")) {
                                    interact5 = interact;
                                    anonymousClass2.L$0 = interact5;
                                    anonymousClass2.L$1 = ctx;
                                    anonymousClass2.L$2 = w;
                                    anonymousClass2.label = 5;
                                    continuation2 = null;
                                    objPoint = interact5.point(a, ctx, "ref", "x", "y", anonymousClass2);
                                    obj3 = coroutine_suspended;
                                    if (objPoint == obj3) {
                                        return obj3;
                                    }
                                    w3 = w;
                                    interact6 = interact5;
                                    ctx5 = ctx;
                                    at = (WebPoint) objPoint;
                                    if (at != null) {
                                        throw new ArgError("ref", "give ref+snapshotId or x+y");
                                    }
                                    AnonymousClass6 anonymousClass1117 = new AnonymousClass6(ctx5, w3, continuation2);
                                    anonymousClass2.L$0 = continuation2;
                                    anonymousClass2.L$1 = continuation2;
                                    anonymousClass2.L$2 = continuation2;
                                    anonymousClass2.label = 6;
                                    objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass1117, anonymousClass2);
                                    if (objWithPortPoint == obj3) {
                                        return obj3;
                                    }
                                    return objWithPortPoint;
                                }
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps114 = iIntValue;
                                AnonymousClass7 anonymousClass1118 = new AnonymousClass7(to, ctx2, w, steps114, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1118, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                            default:
                                ctx2 = ctx;
                                interact2 = interact;
                                obj = coroutine_suspended;
                                a2 = a;
                                i = 1;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.label = 7;
                                str = str2;
                                objPoint2 = interact2.point(a2, ctx2, "ref", "x", "y", anonymousClass2);
                                if (objPoint2 == obj) {
                                    return obj;
                                }
                                webPoint = (WebPoint) objPoint2;
                                if (webPoint != null) {
                                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                                }
                                from = webPoint;
                                anonymousClass2.L$0 = interact2;
                                anonymousClass2.L$1 = a2;
                                anonymousClass2.L$2 = ctx2;
                                anonymousClass2.L$3 = w;
                                anonymousClass2.L$4 = from;
                                anonymousClass2.label = 8;
                                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                                if (objPoint3 == obj) {
                                    return obj;
                                }
                                a3 = a2;
                                to = (WebPoint) objPoint3;
                                if (to == null) {
                                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                }
                                numInt = a3.int("steps", i, 50);
                                if (numInt != null) {
                                    iIntValue = numInt.intValue();
                                } else {
                                    iIntValue = 10;
                                }
                                int steps115 = iIntValue;
                                AnonymousClass7 anonymousClass1119 = new AnonymousClass7(to, ctx2, w, steps115, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 9;
                                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass1119, anonymousClass2);
                                if (objWithPortPoint2 == obj) {
                                    return obj;
                                }
                                return objWithPortPoint2;
                        }
                    default:
                        throw new ArgError("action", "must be hover, drag, select, key or dialog");
                }
            case 1:
                toolContext = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                return ScreenContextKt.action(toolContext, (ActionResult) $result2);
            case 2:
                combo3 = (KeyCombo) anonymousClass2.L$2;
                w2 = (WebPort) anonymousClass2.L$1;
                ctx4 = (ToolContext) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result2);
                    objBefore$default = $result2;
                    obj2 = null;
                    $result = coroutine_suspended;
                    combo2 = combo3;
                    ctx3 = ctx4;
                    anonymousClass2.L$0 = ctx3;
                    anonymousClass2.L$1 = obj2;
                    anonymousClass2.L$2 = obj2;
                    anonymousClass2.label = 3;
                    objPressCombo = w2.pressCombo(combo2, anonymousClass2);
                    if (objPressCombo == $result) {
                        return $result;
                    }
                    return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
                } catch (DwellStop e3) {
                    e = e3;
                    return DwellStopKt.dwellStopped(e);
                }
            case 3:
                ctx3 = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                objPressCombo = $result2;
                return ScreenContextKt.action(ctx3, (ActionResult) objPressCombo);
            case 4:
                ResultKt.throwOnFailure($result2);
                return $result2;
            case 5:
                w3 = (WebPort) anonymousClass2.L$2;
                ctx5 = (ToolContext) anonymousClass2.L$1;
                interact6 = (Interact) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                objPoint = $result2;
                continuation2 = null;
                obj3 = coroutine_suspended;
                at = (WebPoint) objPoint;
                if (at != null) {
                    throw new ArgError("ref", "give ref+snapshotId or x+y");
                }
                AnonymousClass6 anonymousClass11110 = new AnonymousClass6(ctx5, w3, continuation2);
                anonymousClass2.L$0 = continuation2;
                anonymousClass2.L$1 = continuation2;
                anonymousClass2.L$2 = continuation2;
                anonymousClass2.label = 6;
                objWithPortPoint = interact6.withPortPoint(at, ctx5, anonymousClass11110, anonymousClass2);
                if (objWithPortPoint == obj3) {
                    return obj3;
                }
                return objWithPortPoint;
            case 6:
                ResultKt.throwOnFailure($result2);
                return $result2;
            case 7:
                WebPort w4 = (WebPort) anonymousClass2.L$3;
                ToolContext ctx6 = (ToolContext) anonymousClass2.L$2;
                Args a5 = (Args) anonymousClass2.L$1;
                Interact interact7 = (Interact) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                obj = coroutine_suspended;
                w = w4;
                ctx2 = ctx6;
                interact2 = interact7;
                str = "ref";
                objPoint2 = $result2;
                i = 1;
                a2 = a5;
                webPoint = (WebPoint) objPoint2;
                if (webPoint != null) {
                    throw new ArgError(str, "give ref+snapshotId or x+y for where the drag starts");
                }
                from = webPoint;
                anonymousClass2.L$0 = interact2;
                anonymousClass2.L$1 = a2;
                anonymousClass2.L$2 = ctx2;
                anonymousClass2.L$3 = w;
                anonymousClass2.L$4 = from;
                anonymousClass2.label = 8;
                objPoint3 = interact2.point(a2, ctx2, "toRef", "toX", "toY", anonymousClass2);
                if (objPoint3 == obj) {
                    return obj;
                }
                a3 = a2;
                to = (WebPoint) objPoint3;
                if (to == null) {
                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                }
                numInt = a3.int("steps", i, 50);
                if (numInt != null) {
                    iIntValue = numInt.intValue();
                } else {
                    iIntValue = 10;
                }
                int steps116 = iIntValue;
                AnonymousClass7 anonymousClass11111 = new AnonymousClass7(to, ctx2, w, steps116, null);
                anonymousClass2.L$0 = null;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.label = 9;
                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass11111, anonymousClass2);
                if (objWithPortPoint2 == obj) {
                    return obj;
                }
                return objWithPortPoint2;
            case 8:
                WebPoint from2 = (WebPoint) anonymousClass2.L$4;
                WebPort w5 = (WebPort) anonymousClass2.L$3;
                ToolContext ctx7 = (ToolContext) anonymousClass2.L$2;
                a3 = (Args) anonymousClass2.L$1;
                Interact interact8 = (Interact) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                obj = coroutine_suspended;
                from = from2;
                w = w5;
                ctx2 = ctx7;
                interact2 = interact8;
                objPoint3 = $result2;
                i = 1;
                to = (WebPoint) objPoint3;
                if (to == null) {
                    throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                }
                numInt = a3.int("steps", i, 50);
                if (numInt != null) {
                    iIntValue = numInt.intValue();
                } else {
                    iIntValue = 10;
                }
                int steps117 = iIntValue;
                AnonymousClass7 anonymousClass11112 = new AnonymousClass7(to, ctx2, w, steps117, null);
                anonymousClass2.L$0 = null;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.label = 9;
                objWithPortPoint2 = interact2.withPortPoint(from, ctx2, anonymousClass11112, anonymousClass2);
                if (objWithPortPoint2 == obj) {
                    return obj;
                }
                return objWithPortPoint2;
            case Span.ATTRIBUTES_FIELD_NUMBER /* 9 */:
                ResultKt.throwOnFailure($result2);
                return $result2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$execute$5, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Interact$execute$5", f = "Interact.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ String $option;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(ToolContext toolContext, WebPort webPort, String str, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$w = webPort;
            this.$option = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass5 = new AnonymousClass5(this.$ctx, this.$w, this.$option, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        public final Object invoke(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    Pair r = (Pair) this.L$0;
                    toolContext = this.$ctx;
                    WebPort webPort = this.$w;
                    Intrinsics.checkNotNull(r);
                    this.L$0 = toolContext;
                    this.label = 1;
                    Object objSelectOption = webPort.selectOption((String) r.getFirst(), (String) r.getSecond(), this.$option, (Continuation) this);
                    if (objSelectOption == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSelectOption;
                    break;
                case 1:
                    ToolContext toolContext2 = (ToolContext) this.L$0;
                    ResultKt.throwOnFailure($result);
                    toolContext = toolContext2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return ScreenContextKt.action(toolContext, (ActionResult) $result);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$execute$6, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "p", "Lcom/mibot/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Interact$execute$6", f = "Interact.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(ToolContext toolContext, WebPort webPort, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$w = webPort;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass6 = new AnonymousClass6(this.$ctx, this.$w, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
            return create(webPoint, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    WebPoint p = (WebPoint) this.L$0;
                    toolContext = this.$ctx;
                    this.L$0 = toolContext;
                    this.label = 1;
                    Object objHover = this.$w.hover(p, (Continuation) this);
                    if (objHover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objHover;
                    break;
                case 1:
                    ToolContext toolContext2 = (ToolContext) this.L$0;
                    ResultKt.throwOnFailure($result);
                    toolContext = toolContext2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return ScreenContextKt.action(toolContext, (ActionResult) $result);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$execute$7, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "pf", "Lcom/mibot/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Interact$execute$7", f = "Interact.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ int $steps;
        final /* synthetic */ WebPoint $to;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(WebPoint webPoint, ToolContext toolContext, WebPort webPort, int i, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$to = webPoint;
            this.$ctx = toolContext;
            this.$w = webPort;
            this.$steps = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass7 = new AnonymousClass7(this.$to, this.$ctx, this.$w, this.$steps, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
            return create(webPoint, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.cap.web.Interact$execute$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: Interact.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "pt", "Lcom/mibot/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        @DebugMetadata(c = "com.mibot.core.cap.web.Interact$execute$7$1", f = "Interact.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
            final /* synthetic */ ToolContext $ctx;
            final /* synthetic */ WebPoint $pf;
            final /* synthetic */ int $steps;
            final /* synthetic */ WebPort $w;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ToolContext toolContext, WebPort webPort, WebPoint webPoint, int i, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$ctx = toolContext;
                this.$w = webPort;
                this.$pf = webPoint;
                this.$steps = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$ctx, this.$w, this.$pf, this.$steps, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
                return create(webPoint, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                ToolContext toolContext;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case SPAN_FLAGS_DO_NOT_USE_VALUE:
                        ResultKt.throwOnFailure($result);
                        WebPoint pt = (WebPoint) this.L$0;
                        toolContext = this.$ctx;
                        this.L$0 = toolContext;
                        this.label = 1;
                        Object objDrag = this.$w.drag(this.$pf, pt, this.$steps, (Continuation) this);
                        if (objDrag == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objDrag;
                        break;
                    case 1:
                        ToolContext toolContext2 = (ToolContext) this.L$0;
                        ResultKt.throwOnFailure($result);
                        toolContext = toolContext2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return ScreenContextKt.action(toolContext, (ActionResult) $result);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    WebPoint pf = (WebPoint) this.L$0;
                    this.label = 1;
                    Object objWithPortPoint = Interact.INSTANCE.withPortPoint(this.$to, this.$ctx, new AnonymousClass1(this.$ctx, this.$w, pf, this.$steps, null), (Continuation) this);
                    if (objWithPortPoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithPortPoint;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object point(Args a, ToolContext ctx, String refKey, String xKey, String yKey, Continuation<? super WebPoint> continuation) throws ArgError {
        C00101 c00101;
        Integer x;
        Object objLastOrSnapshot;
        Integer y;
        if (continuation instanceof C00101) {
            c00101 = (C00101) continuation;
            if ((c00101.label & Integer.MIN_VALUE) != 0) {
                c00101.label -= Integer.MIN_VALUE;
            } else {
                c00101 = new C00101(continuation);
            }
        } else {
            c00101 = new C00101(continuation);
        }
        Object $result = c00101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00101.label) {
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result);
                String ref = Args.str$default(a, refKey, 0, 0, 6, (Object) null);
                x = a.coord(xKey);
                Integer y2 = a.coord(yKey);
                if (ref != null) {
                    if (x != null || y2 != null) {
                        throw new ArgError(xKey, "give either " + refKey + " or " + xKey + "+" + yKey + ", not both");
                    }
                    if (!ArgsKt.getPAGE_REF_RE().matches(ref)) {
                        throw new ArgError(refKey, "must look like @e3");
                    }
                    String sid = Args.str$default(a, "snapshotId", 0, 0, 6, (Object) null);
                    if (sid == null) {
                        throw new ArgError("snapshotId", "required when " + refKey + " is given");
                    }
                    return new WebPoint.Ref(ref, sid);
                }
                if ((x == null) != (y2 == null)) {
                    throw new ArgError(x == null ? xKey : yKey, "give both " + xKey + " and " + yKey);
                }
                if (x == null) {
                    return null;
                }
                c00101.L$0 = x;
                c00101.L$1 = y2;
                c00101.label = 1;
                objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx, c00101);
                if (objLastOrSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y = y2;
                break;
                break;
            case 1:
                y = (Integer) c00101.L$1;
                Integer x2 = (Integer) c00101.L$0;
                ResultKt.throwOnFailure($result);
                x = x2;
                objLastOrSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot s = (ScreenSnapshot) objLastOrSnapshot;
        int px = ScreenSessionKt.toPx(x.intValue(), s.getWidth());
        Intrinsics.checkNotNull(y);
        return new WebPoint.Xy(px, ScreenSessionKt.toPx(y.intValue(), s.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object withPortPoint(WebPoint p, ToolContext ctx, Function2<? super WebPoint, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) throws NoWhenBranchMatchedException {
        RefStabilizer st = ScreenContextKt.getSession(ctx).getStabilizer();
        if (!(p instanceof WebPoint.Ref) || st == null) {
            return function2.invoke(p, continuation);
        }
        Resolved.Current currentResolve = st.resolve(((WebPoint.Ref) p).getRef(), ((WebPoint.Ref) p).getSnapshotId());
        if (currentResolve instanceof Resolved.Current) {
            return function2.invoke(new WebPoint.Ref(currentResolve.getPortRef(), currentResolve.getPortSnapshotId()), continuation);
        }
        if (currentResolve instanceof Resolved.Stale) {
            return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), ((Resolved.Stale) currentResolve).getCause().getWire());
        }
        throw new NoWhenBranchMatchedException();
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Iterable elements;
        Object element$iv;
        String p0;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String[] strArr = new String[5];
        strArr[0] = EvidenceLogKt.argStr(o, "action");
        strArr[1] = EvidenceLogKt.argStr(o, "answer");
        String it = EvidenceLogKt.argStr(o, "key");
        if (it == null) {
            String it2 = EvidenceLogKt.argStr(o, "option");
            it = it2 != null ? "「" + StringsKt.take(it2, 40) + "」" : null;
        }
        strArr[2] = it;
        String ref = EvidenceLogKt.argStr(o, "ref");
        if (ref != null) {
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(ctx);
            if (lastSnapshot != null && (elements = lastSnapshot.getElements()) != null) {
                Iterable $this$firstOrNull$iv = elements;
                Iterator it3 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it3.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it3.next();
                } while (!Intrinsics.areEqual(((UiElement) element$iv).getRef(), ref));
                UiElement uiElement = (UiElement) element$iv;
                if (uiElement != null && (p0 = uiElement.getName()) != null) {
                    if (StringsKt.isBlank(p0)) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        ref = p0;
                    }
                }
            }
        } else {
            ref = null;
        }
        strArr[3] = ref;
        String it4 = EvidenceLogKt.argStr(o, "toRef");
        strArr[4] = it4 != null ? "→ " + it4 : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
