package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RemoteTaskService;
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
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.userscreen.UserScreenText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneEventTool;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneEventTool implements PhoneTool {
    public static final PhoneEventTool INSTANCE = new PhoneEventTool();
    private static final Verb verb = Verb.PhoneEvent;
    private static final Risk risk = Risk.Read;
    private static final String label = "等待界面事件";
    private static final boolean yieldsToSteer = true;
    private static final ToolDef def = new ToolDef("phone_event", Prompts.INSTANCE.tool("phone_event", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("kind", ToolDefKt.str("window, content, notification, or any.", CollectionsKt.listOf(new String[]{"window", "content", "notification", "any"}))), TuplesKt.to("mode", ToolDefKt.str("once returns the next event; watch collects events during the timeout.", CollectionsKt.listOf(new String[]{"once", "watch"}))), TuplesKt.to("packageName", ToolDefKt.str$default("Optional package name filter.", (List) null, 2, (Object) null)), TuplesKt.to("timeoutMs", ToolDefKt.int("Maximum wait in milliseconds, 1-30000 (default 10000).", 1, 30000)), TuplesKt.to("maxEvents", ToolDefKt.int("Maximum events in watch mode, 1-100 (default 30).", 1, 100))}), CollectionsKt.listOf("kind"));

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneEventTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneEventTool", f = "PhoneAdvancedTools.kt", i = {}, l = {131, 141}, m = "execute", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneEventTool.this.execute(null, null, (Continuation) this);
        }
    }

    private PhoneEventTool() {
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

    public boolean getComposite() {
        return PhoneTool.DefaultImpls.getComposite(this);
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

    public String getLabel() {
        return label;
    }

    public boolean getYieldsToSteer() {
        return yieldsToSteer;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0126  */
    /* JADX WARN: Code duplicated, block: B:32:0x015c  */
    /* JADX WARN: Code duplicated, block: B:33:0x015e  */
    /* JADX WARN: Code duplicated, block: B:37:0x019e  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x0203  */
    /* JADX WARN: Code duplicated, block: B:53:0x021a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        Object objNextEvent;
        boolean z;
        String str3;
        Object objWatchEvents;
        List events;
        int $i$f$buildJsonObject;
        JsonObjectBuilder builder$iv;
        int i;
        int $i$f$map;
        Collection destination$iv$iv;
        String text;
        String str4;
        ScreenEvent event;
        JsonObjectBuilder builder$iv2;
        boolean z2;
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
        String str5 = "packageName";
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String kind = Args.str$default(a, "kind", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(kind);
                String pkg = Args.str$default(a, "packageName", 0, UserScreenText.MAX_CHARS, 2, (Object) null);
                Integer numInt = a.int("timeoutMs", 1, 30000);
                str = "type";
                long timeout = numInt != null ? numInt.intValue() : 10000;
                if (Intrinsics.areEqual(Args.str$default(a, "mode", 0, 0, 6, (Object) null), "watch")) {
                    ScreenPort screen = ScreenContextKt.getScreen(ctx);
                    Integer numInt2 = a.int("maxEvents", 1, 100);
                    int iIntValue = numInt2 != null ? numInt2.intValue() : 30;
                    anonymousClass1.label = 1;
                    z = true;
                    str3 = "ok";
                    objWatchEvents = screen.watchEvents(kind, pkg, timeout, iIntValue, anonymousClass1);
                    if (objWatchEvents == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    events = (List) objWatchEvents;
                    $i$f$buildJsonObject = 0;
                    builder$iv = new JsonObjectBuilder();
                    i = 0;
                    JsonElementBuildersKt.put(builder$iv, str3, Boxing.boxBoolean(z ^ events.isEmpty()));
                    JsonElementBuildersKt.put(builder$iv, "count", Boxing.boxInt(events.size()));
                    List $this$map$iv = events;
                    $i$f$map = 0;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ScreenEvent event2 = (ScreenEvent) item$iv$iv;
                        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                        int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
                        JsonElementBuildersKt.put(builder$iv3, str, event2.getType());
                        Object $result2 = $result;
                        String str6 = str5;
                        JsonElementBuildersKt.put(builder$iv3, str6, event2.getPackageName());
                        Untrusted untrusted = Untrusted.INSTANCE;
                        text = event2.getText();
                        int i2 = i;
                        if (text == null) {
                            str4 = "";
                        } else {
                            str4 = text;
                        }
                        JsonElementBuildersKt.put(builder$iv3, "text", untrusted.wrapWithin(str4, RemoteTaskService.MAX_ANSWER));
                        destination$iv$iv.add(builder$iv3.build());
                        i = i2;
                        str5 = str6;
                        $i$f$map = $i$f$map;
                        $i$f$buildJsonObject = $i$f$buildJsonObject2;
                        $result = $result2;
                    }
                    builder$iv.put("events", new JsonArray((List) destination$iv$iv));
                    if (events.isEmpty()) {
                        JsonElementBuildersKt.put(builder$iv, "error", "timeout");
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx);
                anonymousClass1.label = 2;
                str2 = "ok";
                objNextEvent = screen2.nextEvent(kind, pkg, timeout, anonymousClass1);
                if (objNextEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                event = (ScreenEvent) objNextEvent;
                builder$iv2 = new JsonObjectBuilder();
                if (event != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(builder$iv2, str2, Boxing.boxBoolean(z2));
                if (event == null) {
                    JsonElementBuildersKt.put(builder$iv2, "error", "timeout");
                } else {
                    JsonElementBuildersKt.put(builder$iv2, str, event.getType());
                    JsonElementBuildersKt.put(builder$iv2, "packageName", event.getPackageName());
                    Untrusted untrusted2 = Untrusted.INSTANCE;
                    String text2 = event.getText();
                    JsonElementBuildersKt.put(builder$iv2, "text", untrusted2.wrapWithin(text2 != null ? text2 : "", RemoteTaskService.MAX_ANSWER));
                }
                return new ToolExecution(builder$iv2.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            case RunRecordExport.FORMAT /* 1 */:
                ResultKt.throwOnFailure($result);
                z = true;
                str = "type";
                str3 = "ok";
                objWatchEvents = $result;
                events = (List) objWatchEvents;
                $i$f$buildJsonObject = 0;
                builder$iv = new JsonObjectBuilder();
                i = 0;
                JsonElementBuildersKt.put(builder$iv, str3, Boxing.boxBoolean(z ^ events.isEmpty()));
                JsonElementBuildersKt.put(builder$iv, "count", Boxing.boxInt(events.size()));
                List $this$map$iv2 = events;
                $i$f$map = 0;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r16.hasNext()) {
                    ScreenEvent event3 = (ScreenEvent) item$iv$iv;
                    JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                    int $i$f$buildJsonObject3 = $i$f$buildJsonObject;
                    JsonElementBuildersKt.put(builder$iv4, str, event3.getType());
                    Object $result3 = $result;
                    String str7 = str5;
                    JsonElementBuildersKt.put(builder$iv4, str7, event3.getPackageName());
                    Untrusted untrusted3 = Untrusted.INSTANCE;
                    text = event3.getText();
                    int i3 = i;
                    if (text == null) {
                        str4 = "";
                    } else {
                        str4 = text;
                    }
                    JsonElementBuildersKt.put(builder$iv4, "text", untrusted3.wrapWithin(str4, RemoteTaskService.MAX_ANSWER));
                    destination$iv$iv.add(builder$iv4.build());
                    i = i3;
                    str5 = str7;
                    $i$f$map = $i$f$map;
                    $i$f$buildJsonObject = $i$f$buildJsonObject3;
                    $result = $result3;
                }
                builder$iv.put("events", new JsonArray((List) destination$iv$iv));
                if (events.isEmpty()) {
                    JsonElementBuildersKt.put(builder$iv, "error", "timeout");
                }
                return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            case 2:
                ResultKt.throwOnFailure($result);
                str = "type";
                str2 = "ok";
                objNextEvent = $result;
                event = (ScreenEvent) objNextEvent;
                builder$iv2 = new JsonObjectBuilder();
                if (event != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(builder$iv2, str2, Boxing.boxBoolean(z2));
                if (event == null) {
                    JsonElementBuildersKt.put(builder$iv2, "error", "timeout");
                } else {
                    JsonElementBuildersKt.put(builder$iv2, str, event.getType());
                    JsonElementBuildersKt.put(builder$iv2, "packageName", event.getPackageName());
                    Untrusted untrusted4 = Untrusted.INSTANCE;
                    String text3 = event.getText();
                    JsonElementBuildersKt.put(builder$iv2, "text", untrusted4.wrapWithin(text3 != null ? text3 : "", RemoteTaskService.MAX_ANSWER));
                }
                return new ToolExecution(builder$iv2.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
