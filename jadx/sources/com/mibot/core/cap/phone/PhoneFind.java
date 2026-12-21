package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.model.Part;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.userscreen.UserScreenText;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneFind;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneFind implements PhoneTool {
    public static final PhoneFind INSTANCE = new PhoneFind();
    private static final Verb verb = Verb.PhoneFind;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "滚动查找";
    private static final ToolDef def = new ToolDef("phone_find", Prompts.INSTANCE.tool("phone_find", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("text", ToolDefKt.str$default("Text or accessibility description to find.", (List) null, 2, (Object) null)), TuplesKt.to("resourceId", ToolDefKt.str$default("Full or partial Android resource ID.", (List) null, 2, (Object) null)), TuplesKt.to("role", ToolDefKt.str$default("Full or partial role or class.", (List) null, 2, (Object) null)), TuplesKt.to("direction", ToolDefKt.str("Where the target is: up or down.", CollectionsKt.listOf(new String[]{"up", "down"}))), TuplesKt.to("maxScrolls", ToolDefKt.int("Maximum scrolls before returning, 1-200 (default 30).", 1, Integer.valueOf(UserScreenText.MAX_CHARS)))}), CollectionsKt.listOf("direction"));

    private PhoneFind() {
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

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneFind$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;"}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneFind$execute$2", f = "PhoneAdvancedTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT}, l = {58, 72}, m = "invokeSuspend", n = {"query", "direction", "sub", KnowledgeIndex.APP, "previous", "scrolled", "reason", "result", "limit", "unchanged", "i", "query", "direction", "sub", KnowledgeIndex.APP, "previous", "scrolled", "reason", "result", "limit", "unchanged", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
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
        Object L$7;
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

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
        /* JADX WARN: Code duplicated, block: B:100:0x0371  */
        /* JADX WARN: Code duplicated, block: B:102:0x0379  */
        /* JADX WARN: Code duplicated, block: B:105:0x0397 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:111:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:114:0x03fc A[LOOP:0: B:112:0x03f6->B:114:0x03fc, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:32:0x0197 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x0198  */
        /* JADX WARN: Code duplicated, block: B:36:0x01c8 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:37:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:42:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:45:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:91:0x034f  */
        /* JADX WARN: Code duplicated, block: B:93:0x035d  */
        /* JADX WARN: Code duplicated, block: B:94:0x0362  */
        /* JADX WARN: Code duplicated, block: B:98:0x036c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0320 -> B:89:0x032f). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object $result) throws ArgError {
            Integer previous;
            int limit;
            Ref.IntRef scrolled;
            Ref.ObjectRef reason;
            Ref.ObjectRef result;
            Object $result2;
            AnonymousClass2 anonymousClass2;
            Ref.ObjectRef result2;
            Ref.ObjectRef result3;
            Ref.IntRef scrolled2;
            String app;
            int i;
            int limit2;
            SubActions sub;
            String direction;
            PhoneAutomationEngine.Query query;
            Object $result3;
            int unchanged;
            String app2;
            PhoneAutomationEngine.Query query2;
            Object obj;
            String str;
            Ref.IntRef scrolled3;
            SubActions sub2;
            Ref.ObjectRef result4;
            String direction2;
            ToolExecution read;
            ScreenSnapshot screen;
            String currentApp;
            String str2;
            String str3;
            Object obj2;
            Ref.ObjectRef reason2;
            Object obj3;
            Ref.ObjectRef result5;
            AnonymousClass2 anonymousClass3;
            Object $result4;
            Integer intOrNull;
            Object objObserve$default;
            JsonObjectBuilder builder$iv;
            Map map;
            ToolExecution action;
            Ref.ObjectRef result6;
            Object obj4;
            Object obj5;
            JsonPrimitive jsonPrimitive;
            String contentOrNull;
            Object $result5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String str4 = "direction";
            String str5 = "ok";
            String str6 = "found";
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PhoneAutomationEngine.Query query3 = new PhoneAutomationEngine.Query(Args.str$default(this.$a, "text", 0, UserScreenText.MAX_CHARS, 2, (Object) null), Args.str$default(this.$a, "resourceId", 0, UserScreenText.MAX_CHARS, 2, (Object) null), Args.str$default(this.$a, "role", 0, 100, 2, (Object) null));
                    if (query3.getText() == null && query3.getResourceId() == null && query3.getRole() == null) {
                        throw new ArgError("text", "give a target");
                    }
                    String direction3 = Args.str$default(this.$a, "direction", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(direction3);
                    if (!SetsKt.setOf(new String[]{"up", "down"}).contains(direction3)) {
                        throw new ArgError("direction", "must be up or down");
                    }
                    SubActions sub3 = this.$ctx.getSub();
                    if (sub3 == null) {
                        return PhoneAdvancedToolsKt.fail("actions_unavailable");
                    }
                    Integer numInt = this.$a.int("maxScrolls", 1, UserScreenText.MAX_CHARS);
                    int limit3 = numInt != null ? numInt.intValue() : 30;
                    previous = null;
                    limit = 0;
                    scrolled = new Ref.IntRef();
                    reason = new Ref.ObjectRef();
                    reason.element = "scroll_limit";
                    result = new Ref.ObjectRef();
                    if (0 <= limit3) {
                        $result = $result;
                        $result2 = $result5;
                        anonymousClass2 = this;
                        result2 = result;
                        result3 = reason;
                        scrolled2 = scrolled;
                        app = null;
                        i = 0;
                        limit2 = limit3;
                        sub = sub3;
                        direction = direction3;
                        query = query3;
                        str = str4;
                        anonymousClass2.L$0 = query;
                        anonymousClass2.L$1 = direction;
                        anonymousClass2.L$2 = sub;
                        anonymousClass2.L$3 = app;
                        anonymousClass2.L$4 = previous;
                        anonymousClass2.L$5 = scrolled2;
                        anonymousClass2.L$6 = result3;
                        anonymousClass2.L$7 = result2;
                        anonymousClass2.I$0 = limit2;
                        anonymousClass2.I$1 = limit;
                        anonymousClass2.I$2 = i;
                        anonymousClass2.label = 1;
                        objObserve$default = ScreenSession.observe$default(ScreenContextKt.getSession(anonymousClass2.$ctx), false, false, false, (Continuation) anonymousClass2, 2, (Object) null);
                        if (objObserve$default == $result2) {
                            return $result2;
                        }
                        String str7 = app;
                        result4 = result2;
                        obj = $result2;
                        $result3 = objObserve$default;
                        scrolled3 = scrolled2;
                        reason = result3;
                        query2 = query;
                        unchanged = limit;
                        app2 = str7;
                        SubActions subActions = sub;
                        direction2 = direction;
                        sub2 = subActions;
                        read = (ToolExecution) $result3;
                        Object obj6 = obj;
                        if (Intrinsics.areEqual(read.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) || (screen = ScreenContextKt.getSession(anonymousClass2.$ctx).getLastSnapshot()) == null) {
                            reason.element = "read_failed";
                            str5 = str5;
                            str6 = str6;
                        } else {
                            currentApp = screen.getPackageName();
                            if (currentApp == null) {
                                currentApp = screen.getUnreadableApp();
                            }
                            if (screen.getProtected() && screen.getHasWindow() && currentApp != null) {
                                if (app2 == null) {
                                    app2 = currentApp;
                                } else if (!Intrinsics.areEqual(app2, currentApp)) {
                                    reason.element = "app_switched";
                                    str5 = str5;
                                    str6 = str6;
                                }
                                str2 = str5;
                                result4.element = PhoneAutomationEngine.INSTANCE.find(screen, query2, 100);
                                Object obj7 = ((JsonObject) result4.element).get("total");
                                JsonPrimitive jsonPrimitive2 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                                if (((jsonPrimitive2 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 0 : intOrNull.intValue()) > 0) {
                                    reason.element = str6;
                                    str6 = str6;
                                    str5 = str2;
                                } else {
                                    Integer numBoxInt = Boxing.boxInt(screen.getWindows().hashCode());
                                    numBoxInt.intValue();
                                    if (screen.getWindows().isEmpty()) {
                                        numBoxInt = null;
                                    }
                                    int fingerprint = numBoxInt != null ? numBoxInt.intValue() : screen.getElements().hashCode();
                                    int unchanged2 = (previous != null && fingerprint == previous.intValue()) ? unchanged + 1 : 0;
                                    if (unchanged2 >= 2) {
                                        reason.element = "content_unchanged";
                                        str6 = str6;
                                        str5 = str2;
                                    } else {
                                        Integer previous2 = Boxing.boxInt(fingerprint);
                                        if (i != limit2) {
                                            String str8 = anonymousClass2.$ctx.getCallId() + ".scroll" + (i + 1);
                                            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                                            String str9 = str;
                                            JsonElementBuildersKt.put(builder$iv2, str9, direction2);
                                            str3 = str9;
                                            str6 = str6;
                                            JsonElementBuildersKt.put(builder$iv2, "amount", Boxing.boxInt(3));
                                            Unit unit = Unit.INSTANCE;
                                            anonymousClass2.L$0 = query2;
                                            anonymousClass2.L$1 = direction2;
                                            anonymousClass2.L$2 = sub2;
                                            anonymousClass2.L$3 = app2;
                                            anonymousClass2.L$4 = previous2;
                                            anonymousClass2.L$5 = scrolled3;
                                            anonymousClass2.L$6 = reason;
                                            anonymousClass2.L$7 = result4;
                                            anonymousClass2.I$0 = limit2;
                                            anonymousClass2.I$1 = unchanged2;
                                            anonymousClass2.I$2 = i;
                                            anonymousClass2.label = 2;
                                            Object objRun = sub2.run(new Part.ToolCall(str8, "phone_scroll", builder$iv2.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), (Continuation) anonymousClass2);
                                            obj2 = obj6;
                                            if (objRun == obj2) {
                                                return obj2;
                                            }
                                            reason2 = reason;
                                            scrolled2 = scrolled3;
                                            obj3 = objRun;
                                            result5 = result4;
                                            app = app2;
                                            limit = unchanged2;
                                            previous = previous2;
                                            anonymousClass3 = anonymousClass2;
                                            $result4 = $result;
                                            String str10 = direction2;
                                            sub = sub2;
                                            direction = str10;
                                            action = (ToolExecution) obj3;
                                            result6 = result5;
                                            str5 = str2;
                                            obj4 = obj2;
                                            if (!Intrinsics.areEqual(action.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                                scrolled2.element++;
                                                if (i != limit2) {
                                                    i++;
                                                    str5 = str5;
                                                    $result2 = obj4;
                                                    str4 = str3;
                                                    result2 = result6;
                                                    $result = $result4;
                                                    anonymousClass2 = anonymousClass3;
                                                    query = query2;
                                                    result3 = reason2;
                                                    str6 = str6;
                                                    str = str4;
                                                    anonymousClass2.L$0 = query;
                                                    anonymousClass2.L$1 = direction;
                                                    anonymousClass2.L$2 = sub;
                                                    anonymousClass2.L$3 = app;
                                                    anonymousClass2.L$4 = previous;
                                                    anonymousClass2.L$5 = scrolled2;
                                                    anonymousClass2.L$6 = result3;
                                                    anonymousClass2.L$7 = result2;
                                                    anonymousClass2.I$0 = limit2;
                                                    anonymousClass2.I$1 = limit;
                                                    anonymousClass2.I$2 = i;
                                                    anonymousClass2.label = 1;
                                                    objObserve$default = ScreenSession.observe$default(ScreenContextKt.getSession(anonymousClass2.$ctx), false, false, false, (Continuation) anonymousClass2, 2, (Object) null);
                                                    if (objObserve$default == $result2) {
                                                        return $result2;
                                                    }
                                                    String str11 = app;
                                                    result4 = result2;
                                                    obj = $result2;
                                                    $result3 = objObserve$default;
                                                    scrolled3 = scrolled2;
                                                    reason = result3;
                                                    query2 = query;
                                                    unchanged = limit;
                                                    app2 = str11;
                                                    SubActions subActions2 = sub;
                                                    direction2 = direction;
                                                    sub2 = subActions2;
                                                    read = (ToolExecution) $result3;
                                                    Object obj8 = obj;
                                                    if (Intrinsics.areEqual(read.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                                        reason.element = "read_failed";
                                                        str5 = str5;
                                                        str6 = str6;
                                                    } else {
                                                        currentApp = screen.getPackageName();
                                                        if (currentApp == null) {
                                                            currentApp = screen.getUnreadableApp();
                                                        }
                                                        if (screen.getProtected()) {
                                                            reason.element = "screen_needs_review";
                                                        } else {
                                                            reason.element = "screen_needs_review";
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj5 = action.getContent().get("error");
                                                if (obj5 instanceof JsonPrimitive) {
                                                    jsonPrimitive = (JsonPrimitive) obj5;
                                                } else {
                                                    jsonPrimitive = null;
                                                }
                                                if (jsonPrimitive != null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                                                    contentOrNull = "scroll_failed";
                                                }
                                                reason2.element = contentOrNull;
                                            }
                                            result = result6;
                                            scrolled = scrolled2;
                                            reason = reason2;
                                        } else {
                                            str6 = str6;
                                            str5 = str2;
                                        }
                                    }
                                }
                            } else {
                                reason.element = "screen_needs_review";
                            }
                        }
                        result = result4;
                        scrolled = scrolled3;
                    } else {
                        str5 = "ok";
                        str6 = "found";
                    }
                    builder$iv = new JsonObjectBuilder();
                    String str12 = str6;
                    JsonElementBuildersKt.put(builder$iv, str5, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str12)));
                    JsonElementBuildersKt.put(builder$iv, str12, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str12)));
                    JsonElementBuildersKt.put(builder$iv, "stoppedBecause", (String) reason.element);
                    JsonElementBuildersKt.put(builder$iv, "scrolls", Boxing.boxInt(scrolled.element));
                    map = (JsonObject) result.element;
                    if (map != null) {
                        Map $this$forEach$iv = map;
                        for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                            String key = (String) element$iv.getKey();
                            JsonElement value = (JsonElement) element$iv.getValue();
                            builder$iv.put(key, value);
                        }
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case RunRecordExport.FORMAT /* 1 */:
                    $result3 = $result;
                    int i2 = this.I$2;
                    unchanged = this.I$1;
                    int limit4 = this.I$0;
                    Ref.ObjectRef result7 = (Ref.ObjectRef) this.L$7;
                    Ref.ObjectRef reason3 = (Ref.ObjectRef) this.L$6;
                    Ref.IntRef scrolled4 = (Ref.IntRef) this.L$5;
                    previous = (Integer) this.L$4;
                    app2 = (String) this.L$3;
                    SubActions sub4 = (SubActions) this.L$2;
                    String direction4 = (String) this.L$1;
                    query2 = (PhoneAutomationEngine.Query) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    anonymousClass2 = this;
                    obj = $result5;
                    str = "direction";
                    scrolled3 = scrolled4;
                    i = i2;
                    limit2 = limit4;
                    sub2 = sub4;
                    result4 = result7;
                    direction2 = direction4;
                    reason = reason3;
                    read = (ToolExecution) $result3;
                    Object obj9 = obj;
                    if (Intrinsics.areEqual(read.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        reason.element = "read_failed";
                        str5 = str5;
                        str6 = str6;
                    } else {
                        currentApp = screen.getPackageName();
                        if (currentApp == null) {
                            currentApp = screen.getUnreadableApp();
                        }
                        if (screen.getProtected()) {
                            reason.element = "screen_needs_review";
                        } else {
                            reason.element = "screen_needs_review";
                        }
                    }
                    result = result4;
                    scrolled = scrolled3;
                    builder$iv = new JsonObjectBuilder();
                    String str13 = str6;
                    JsonElementBuildersKt.put(builder$iv, str5, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str13)));
                    JsonElementBuildersKt.put(builder$iv, str13, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str13)));
                    JsonElementBuildersKt.put(builder$iv, "stoppedBecause", (String) reason.element);
                    JsonElementBuildersKt.put(builder$iv, "scrolls", Boxing.boxInt(scrolled.element));
                    map = (JsonObject) result.element;
                    if (map != null) {
                        Map $this$forEach$iv2 = map;
                        while (r0.hasNext()) {
                            String key2 = (String) element$iv.getKey();
                            JsonElement value2 = (JsonElement) element$iv.getValue();
                            builder$iv.put(key2, value2);
                        }
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case 2:
                    $result4 = $result;
                    i = this.I$2;
                    int unchanged3 = this.I$1;
                    int limit5 = this.I$0;
                    Ref.ObjectRef result8 = (Ref.ObjectRef) this.L$7;
                    Ref.ObjectRef reason4 = (Ref.ObjectRef) this.L$6;
                    Ref.IntRef scrolled5 = (Ref.IntRef) this.L$5;
                    Integer previous3 = (Integer) this.L$4;
                    String app3 = (String) this.L$3;
                    SubActions sub5 = (SubActions) this.L$2;
                    String direction5 = (String) this.L$1;
                    PhoneAutomationEngine.Query query4 = (PhoneAutomationEngine.Query) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    str3 = "direction";
                    str2 = "ok";
                    obj3 = $result4;
                    anonymousClass3 = this;
                    result5 = result8;
                    app = app3;
                    limit2 = limit5;
                    limit = unchanged3;
                    previous = previous3;
                    query2 = query4;
                    obj2 = $result5;
                    str6 = "found";
                    reason2 = reason4;
                    scrolled2 = scrolled5;
                    sub = sub5;
                    direction = direction5;
                    action = (ToolExecution) obj3;
                    result6 = result5;
                    str5 = str2;
                    obj4 = obj2;
                    if (!Intrinsics.areEqual(action.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        scrolled2.element++;
                        if (i != limit2) {
                            i++;
                            str5 = str5;
                            $result2 = obj4;
                            str4 = str3;
                            result2 = result6;
                            $result = $result4;
                            anonymousClass2 = anonymousClass3;
                            query = query2;
                            result3 = reason2;
                            str6 = str6;
                            str = str4;
                            anonymousClass2.L$0 = query;
                            anonymousClass2.L$1 = direction;
                            anonymousClass2.L$2 = sub;
                            anonymousClass2.L$3 = app;
                            anonymousClass2.L$4 = previous;
                            anonymousClass2.L$5 = scrolled2;
                            anonymousClass2.L$6 = result3;
                            anonymousClass2.L$7 = result2;
                            anonymousClass2.I$0 = limit2;
                            anonymousClass2.I$1 = limit;
                            anonymousClass2.I$2 = i;
                            anonymousClass2.label = 1;
                            objObserve$default = ScreenSession.observe$default(ScreenContextKt.getSession(anonymousClass2.$ctx), false, false, false, (Continuation) anonymousClass2, 2, (Object) null);
                            if (objObserve$default == $result2) {
                                return $result2;
                            }
                            String str14 = app;
                            result4 = result2;
                            obj = $result2;
                            $result3 = objObserve$default;
                            scrolled3 = scrolled2;
                            reason = result3;
                            query2 = query;
                            unchanged = limit;
                            app2 = str14;
                            SubActions subActions3 = sub;
                            direction2 = direction;
                            sub2 = subActions3;
                            read = (ToolExecution) $result3;
                            Object obj10 = obj;
                            if (Intrinsics.areEqual(read.getContent().get(str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                reason.element = "read_failed";
                                str5 = str5;
                                str6 = str6;
                            } else {
                                currentApp = screen.getPackageName();
                                if (currentApp == null) {
                                    currentApp = screen.getUnreadableApp();
                                }
                                if (screen.getProtected()) {
                                    reason.element = "screen_needs_review";
                                } else {
                                    reason.element = "screen_needs_review";
                                }
                            }
                            result = result4;
                            scrolled = scrolled3;
                        }
                        builder$iv = new JsonObjectBuilder();
                        String str15 = str6;
                        JsonElementBuildersKt.put(builder$iv, str5, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str15)));
                        JsonElementBuildersKt.put(builder$iv, str15, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str15)));
                        JsonElementBuildersKt.put(builder$iv, "stoppedBecause", (String) reason.element);
                        JsonElementBuildersKt.put(builder$iv, "scrolls", Boxing.boxInt(scrolled.element));
                        map = (JsonObject) result.element;
                        if (map != null) {
                            Map $this$forEach$iv3 = map;
                            while (r0.hasNext()) {
                                String key3 = (String) element$iv.getKey();
                                JsonElement value3 = (JsonElement) element$iv.getValue();
                                builder$iv.put(key3, value3);
                            }
                        }
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    obj5 = action.getContent().get("error");
                    if (obj5 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj5;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        contentOrNull = "scroll_failed";
                    } else {
                        contentOrNull = "scroll_failed";
                    }
                    reason2.element = contentOrNull;
                    result = result6;
                    scrolled = scrolled2;
                    reason = reason2;
                    builder$iv = new JsonObjectBuilder();
                    String str16 = str6;
                    JsonElementBuildersKt.put(builder$iv, str5, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str16)));
                    JsonElementBuildersKt.put(builder$iv, str16, Boxing.boxBoolean(Intrinsics.areEqual(reason.element, str16)));
                    JsonElementBuildersKt.put(builder$iv, "stoppedBecause", (String) reason.element);
                    JsonElementBuildersKt.put(builder$iv, "scrolls", Boxing.boxInt(scrolled.element));
                    map = (JsonObject) result.element;
                    if (map != null) {
                        Map $this$forEach$iv4 = map;
                        while (r0.hasNext()) {
                            String key4 = (String) element$iv.getKey();
                            JsonElement value4 = (JsonElement) element$iv.getValue();
                            builder$iv.put(key4, value4);
                        }
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(ctx).textOnly(new AnonymousClass2(a, ctx, null), continuation);
    }
}
