package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneAutomationTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006)"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneCollect;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "pageLines", "", "content", "Lkotlinx/serialization/json/JsonObject;", "fromY", "", "toY", "failure", "error", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneCollect implements PhoneTool {
    public static final PhoneCollect INSTANCE = new PhoneCollect();
    private static final Verb verb = Verb.Collect;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "采集多屏内容";
    private static final ToolDef def = new ToolDef("phone_collect", Prompts.INSTANCE.tool("phone_collect", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("direction", ToolDefKt.str("Direction of newer content: up or down.", CollectionsKt.listOf(new String[]{"up", "down"}))), TuplesKt.to("pages", ToolDefKt.int("Maximum screens to inspect, 1-30 (default 10).", 1, 30)), TuplesKt.to("maxItems", ToolDefKt.int("Maximum lines to return, 1-1000 (default 300).", 1, 1000)), TuplesKt.to("fromY", ToolDefKt.int("Top of the content area, normalized 0-999 (default 50).", 0, 999)), TuplesKt.to("toY", ToolDefKt.int("Bottom of the content area, normalized 0-999 (default 950).", 0, 999))}), CollectionsKt.listOf("direction"));

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneCollect$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneCollect", f = "PhoneAutomationTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT}, l = {78, 106}, m = "collect", n = {"this", "ctx", "direction", "sub", "collected", KnowledgeIndex.APP, "inspected", "scrolled", "stopped", "finalScreen", "pages", "maxItems", "fromY", "toY", "noNewPages", "page", "this", "ctx", "direction", "sub", "collected", KnowledgeIndex.APP, "inspected", "scrolled", "stopped", "finalScreen", "pages", "maxItems", "fromY", "toY", "noNewPages", "page"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneCollect.this.collect(null, null, (Continuation) this);
        }
    }

    private PhoneCollect() {
    }

    public String aimAt(JsonObject o) {
        return PhoneTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return PhoneTool.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return PhoneTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return PhoneTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    public boolean getLogged() {
        return PhoneTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return PhoneTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return PhoneTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return PhoneTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public boolean getComposite() {
        return composite;
    }

    public String getLabel() {
        return label;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneCollect$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;"}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneCollect$execute$2", f = "PhoneAutomationTools.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, ToolContext toolContext, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$a, this.$ctx, continuation);
        }

        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objCollect = PhoneCollect.INSTANCE.collect(this.$a, this.$ctx, (Continuation) this);
                    return objCollect == coroutine_suspended ? coroutine_suspended : objCollect;
                case RunRecordExport.FORMAT /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(ctx).textOnly(new AnonymousClass2(a, ctx, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:106:0x0401  */
    /* JADX WARN: Code duplicated, block: B:108:0x0405  */
    /* JADX WARN: Code duplicated, block: B:110:0x0493 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x0494  */
    /* JADX WARN: Code duplicated, block: B:114:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:116:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:117:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:119:0x04df  */
    /* JADX WARN: Code duplicated, block: B:121:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:123:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:125:0x0531  */
    /* JADX WARN: Code duplicated, block: B:43:0x0210  */
    /* JADX WARN: Code duplicated, block: B:45:0x027d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x027e  */
    /* JADX WARN: Code duplicated, block: B:49:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x030b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x030d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0323  */
    /* JADX WARN: Code duplicated, block: B:75:0x0337  */
    /* JADX WARN: Code duplicated, block: B:78:0x0343  */
    /* JADX WARN: Code duplicated, block: B:79:0x0346  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0349  */
    /* JADX WARN: Code duplicated, block: B:82:0x034e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0368  */
    /* JADX WARN: Code duplicated, block: B:89:0x036c  */
    /* JADX WARN: Code duplicated, block: B:94:0x039c  */
    /* JADX WARN: Code duplicated, block: B:95:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x03d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0494 -> B:112:0x04a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object collect(com.mibot.core.tool.Args r40, com.mibot.core.tool.ToolContext r41, kotlin.coroutines.Continuation<? super com.mibot.core.tool.ToolExecution> r42) {
        /*
            Method dump skipped, instruction units count: 1652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.phone.PhoneCollect.collect(com.mibot.core.tool.Args, com.mibot.core.tool.ToolContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"com/mibot/core/cap/phone/PhoneCollect$pageLines$Line", "", "text", "", "top", "", "bottom", "left", "<init>", "(Ljava/lang/String;III)V", "getText", "()Ljava/lang/String;", "getTop", "()I", "getBottom", "getLeft", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;III)Lcom/mibot/core/cap/phone/PhoneCollect$pageLines$Line;", "equals", "", "other", "hashCode", "toString", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final /* data */ class Line {
        private final int bottom;
        private final int left;
        private final String text;
        private final int top;

        public static /* synthetic */ Line copy$default(Line line, String str, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = line.text;
            }
            if ((i4 & 2) != 0) {
                i = line.top;
            }
            if ((i4 & 4) != 0) {
                i2 = line.bottom;
            }
            if ((i4 & 8) != 0) {
                i3 = line.left;
            }
            return line.copy(str, i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        public final Line copy(String text, int top, int bottom, int left) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Line(text, top, bottom, left);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Line)) {
                return false;
            }
            Line line = (Line) other;
            return Intrinsics.areEqual(this.text, line.text) && this.top == line.top && this.bottom == line.bottom && this.left == line.left;
        }

        public int hashCode() {
            return (((((this.text.hashCode() * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.left);
        }

        public String toString() {
            return "Line(text=" + this.text + ", top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ")";
        }

        public Line(String text, int top, int bottom, int left) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.top = top;
            this.bottom = bottom;
            this.left = left;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final String getText() {
            return this.text;
        }

        public final int getTop() {
            return this.top;
        }
    }

    private final List<String> pageLines(JsonObject content, int fromY, int toY) {
        List out = new ArrayList();
        Object obj = content.get("tree");
        JsonArray windows = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (windows != null) {
            Iterable $this$forEach$iv = (Iterable) windows;
            for (Object element$iv : $this$forEach$iv) {
                JsonObject jsonObject = (JsonElement) element$iv;
                JsonObject jsonObject2 = jsonObject instanceof JsonObject ? jsonObject : null;
                JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get("nodes") : null;
                JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
                if (jsonArray != null) {
                    Iterable $this$forEach$iv2 = (Iterable) jsonArray;
                    for (Object element$iv2 : $this$forEach$iv2) {
                        JsonObject jsonObject3 = (JsonElement) element$iv2;
                        JsonArray windows2 = windows;
                        JsonObject p0 = jsonObject3 instanceof JsonObject ? jsonObject3 : null;
                        if (p0 != null) {
                            pageLines$visit(fromY, toY, out, p0);
                        }
                        windows = windows2;
                    }
                }
                windows = windows;
            }
        }
        if (out.isEmpty()) {
            Object obj2 = content.get("elements");
            JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray2 != null) {
                Iterable $this$forEach$iv3 = (Iterable) jsonArray2;
                for (Object element$iv3 : $this$forEach$iv3) {
                    JsonObject jsonObject4 = (JsonElement) element$iv3;
                    JsonObject obj3 = jsonObject4 instanceof JsonObject ? jsonObject4 : null;
                    if (obj3 != null && !Intrinsics.areEqual(obj3.get("secret"), JsonElementKt.JsonPrimitive(true))) {
                        Object obj4 = obj3.get("name");
                        JsonPrimitive jsonPrimitive = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                        Object obj5 = obj3.get("bounds");
                        pageLines$add(fromY, toY, out, contentOrNull, obj5 instanceof JsonArray ? (JsonArray) obj5 : null);
                    }
                }
            }
        }
        Object obj6 = content.get("visibleText");
        JsonArray jsonArray3 = obj6 instanceof JsonArray ? (JsonArray) obj6 : null;
        if (jsonArray3 != null) {
            Iterable $this$forEach$iv4 = (Iterable) jsonArray3;
            for (Object element$iv4 : $this$forEach$iv4) {
                JsonObject jsonObject5 = (JsonElement) element$iv4;
                JsonObject obj7 = jsonObject5 instanceof JsonObject ? jsonObject5 : null;
                if (obj7 != null) {
                    Object obj8 = obj7.get("text");
                    JsonPrimitive jsonPrimitive2 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                    String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    Object obj9 = obj7.get("bounds");
                    pageLines$add(fromY, toY, out, contentOrNull2, obj9 instanceof JsonArray ? (JsonArray) obj9 : null);
                }
            }
        }
        List sorted = CollectionsKt.sortedWith(out, ComparisonsKt.compareBy(new Function1[]{new PropertyReference1Impl() { // from class: com.mibot.core.cap.phone.PhoneCollect$pageLines$sorted$1
            public Object get(Object receiver0) {
                return Integer.valueOf(((PhoneCollect.Line) receiver0).getTop());
            }
        }, new PropertyReference1Impl() { // from class: com.mibot.core.cap.phone.PhoneCollect$pageLines$sorted$2
            public Object get(Object receiver0) {
                return Integer.valueOf(((PhoneCollect.Line) receiver0).getLeft());
            }
        }}));
        List $this$filterIndexed$iv = sorted;
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$filterIndexed$iv) {
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            if (index$iv$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Line line = (Line) item$iv$iv$iv;
            int index = index$iv$iv$iv;
            Line previous = (Line) CollectionsKt.getOrNull(sorted, index - 1);
            if (previous == null || !Intrinsics.areEqual(previous.getText(), line.getText()) || Math.min(previous.getBottom(), line.getBottom()) <= Math.max(previous.getTop(), line.getTop())) {
                destination$iv$iv.add(item$iv$iv$iv);
            }
            index$iv$iv$iv = index$iv$iv$iv2;
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((Line) item$iv$iv).getText());
        }
        return (List) destination$iv$iv2;
    }

    private static final void pageLines$add(int $fromY, int $toY, List<Line> list, String value, JsonArray bounds) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String string;
        String text = (value == null || (string = StringsKt.trim(value).toString()) == null) ? null : new Regex("\\s+").replace(string, " ");
        if (text == null) {
            text = "";
        }
        int iIntValue = 0;
        if (text.length() == 0) {
            return;
        }
        JsonElement jsonElement = bounds != null ? (JsonElement) CollectionsKt.getOrNull((List) bounds, 1) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        int top = (jsonPrimitive == null || (intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? 0 : intOrNull3.intValue();
        JsonElement jsonElement2 = bounds != null ? (JsonElement) CollectionsKt.getOrNull((List) bounds, 3) : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        int bottom = (jsonPrimitive2 == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 999 : intOrNull2.intValue();
        JsonElement jsonElement3 = bounds != null ? (JsonElement) CollectionsKt.getOrNull((List) bounds, 0) : null;
        JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        if (jsonPrimitive3 != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive3)) != null) {
            iIntValue = intOrNull.intValue();
        }
        int left = iIntValue;
        if (bottom < $fromY || top > $toY) {
            return;
        }
        list.add(new Line(text, top, bottom, left));
    }

    private static final void pageLines$visit(int $fromY, int $toY, List<Line> list, JsonObject node) {
        Object obj = node.get("bounds");
        JsonArray bounds = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (!Intrinsics.areEqual(node.get("secret"), JsonElementKt.JsonPrimitive(true))) {
            for (String key : CollectionsKt.listOf(new String[]{"text", "description"})) {
                Object obj2 = node.get(key);
                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                pageLines$add($fromY, $toY, list, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, bounds);
            }
        }
        Object obj3 = node.get("children");
        JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArray == null) {
            return;
        }
        Iterable $this$forEach$iv = (Iterable) jsonArray;
        for (Object element$iv : $this$forEach$iv) {
            JsonObject jsonObject = (JsonElement) element$iv;
            JsonObject p0 = jsonObject instanceof JsonObject ? jsonObject : null;
            if (p0 != null) {
                pageLines$visit($fromY, $toY, list, p0);
            }
        }
    }

    private final ToolExecution failure(String error) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
    }
}
