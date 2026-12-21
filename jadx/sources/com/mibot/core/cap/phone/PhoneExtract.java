package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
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
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiTreeNode;
import com.mibot.core.uistate.UiWindowTree;
import com.mibot.core.userscreen.UserScreenText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneExtract;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneExtract implements PhoneTool {
    public static final PhoneExtract INSTANCE = new PhoneExtract();
    private static final Verb verb = Verb.PhoneExtract;
    private static final Risk risk = Risk.Read;
    private static final String label = "提取界面数据";
    private static final ToolDef def = new ToolDef("phone_extract", Prompts.INSTANCE.tool("phone_extract", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("mode", ToolDefKt.str("text, list, or form.", CollectionsKt.listOf(new String[]{"text", "list", "form"}))), TuplesKt.to("maxItems", ToolDefKt.int("Maximum records, 1-200 (default 100).", 1, Integer.valueOf(UserScreenText.MAX_CHARS)))}), CollectionsKt.listOf("mode"));

    private PhoneExtract() {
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

    public String getLabel() {
        return label;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneExtract$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;"}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneExtract$execute$2", f = "PhoneAdvancedTools.kt", i = {0, 0}, l = {165}, m = "invokeSuspend", n = {"mode", "max"}, s = {"L$0", "I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int I$0;
        Object L$0;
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
            String mode;
            int max;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mode = Args.str$default(this.$a, "mode", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(mode);
                    Integer numInt = this.$a.int("maxItems", 1, UserScreenText.MAX_CHARS);
                    int max2 = numInt != null ? numInt.intValue() : 100;
                    this.L$0 = mode;
                    this.I$0 = max2;
                    this.label = 1;
                    if (ScreenSession.observe$default(ScreenContextKt.getSession(this.$ctx), false, false, false, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    max = max2;
                    break;
                    break;
                case RunRecordExport.FORMAT /* 1 */:
                    max = this.I$0;
                    mode = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ScreenSnapshot screen = ScreenContextKt.getSession(this.$ctx).getLastSnapshot();
            if (screen == null) {
                return PhoneAdvancedToolsKt.fail("read_failed");
            }
            List records = new ArrayList();
            Iterable $this$forEach$iv = screen.getWindows();
            for (Object element$iv : $this$forEach$iv) {
                UiWindowTree window = (UiWindowTree) element$iv;
                Iterable $this$forEach$iv2 = window.getNodes();
                for (Object element$iv2 : $this$forEach$iv2) {
                    UiTreeNode it = (UiTreeNode) element$iv2;
                    invokeSuspend$walk(records, max, mode, it, CollectionsKt.listOfNotNull(window.getTitle()));
                }
            }
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(builder$iv, "mode", mode);
            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
            String mode2 = screen.getPackageName();
            if (mode2 == null) {
                mode2 = screen.getUnreadableApp();
            }
            JsonElementBuildersKt.put(builder$iv, "currentApp", mode2);
            builder$iv.put("items", new JsonArray(records));
            JsonElementBuildersKt.put(builder$iv, "count", Boxing.boxInt(records.size()));
            JsonElementBuildersKt.put(builder$iv, "truncated", Boxing.boxBoolean(records.size() == max));
            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }

        private static final List<String> invokeSuspend$text(UiTreeNode node) {
            List $this$invokeSuspend_u24text_u24lambda_u244 = CollectionsKt.createListBuilder();
            if (!node.getSecret()) {
                String p0 = node.getText();
                if (p0 != null) {
                    if (StringsKt.isBlank(p0)) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        $this$invokeSuspend_u24text_u24lambda_u244.add(p0);
                    }
                }
                String it = node.getDescription();
                if (it != null) {
                    String p1 = !StringsKt.isBlank(it) && !Intrinsics.areEqual(it, node.getText()) ? it : null;
                    if (p1 != null) {
                        $this$invokeSuspend_u24text_u24lambda_u244.add(p1);
                    }
                }
            }
            Iterable $this$forEach$iv = node.getChildren();
            for (Object element$iv : $this$forEach$iv) {
                $this$invokeSuspend_u24text_u24lambda_u244.addAll(invokeSuspend$text((UiTreeNode) element$iv));
            }
            return CollectionsKt.build($this$invokeSuspend_u24text_u24lambda_u244);
        }

        /* JADX WARN: Code duplicated, block: B:109:0x0386  */
        /* JADX WARN: Code duplicated, block: B:113:0x03a2  */
        /* JADX WARN: Code duplicated, block: B:119:0x03d1 A[LOOP:10: B:117:0x03cb->B:119:0x03d1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:143:0x03b3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x039c A[SYNTHETIC] */
        private static final void invokeSuspend$walk(List<JsonObject> list, int max, String mode, UiTreeNode node, List<String> list2) {
            Object element$iv;
            String str;
            Collection destination$iv$iv;
            List next;
            String p0;
            String it;
            String it2;
            Iterable $this$forEach$iv;
            if (list.size() >= max) {
                return;
            }
            int iHashCode = mode.hashCode();
            int i = RemoteTaskService.MAX_ANSWER;
            int i2 = 10;
            switch (iHashCode) {
                case 3148996:
                    if (mode.equals("form") && node.getEditable()) {
                        List<JsonObject> list3 = list;
                        int $i$f$buildJsonObject = 0;
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "role", node.getRole());
                        JsonElementBuildersKt.put(builder$iv, "secret", Boolean.valueOf(node.getSecret()));
                        String it3 = node.getRef();
                        if (it3 != null) {
                            JsonElementBuildersKt.put(builder$iv, "ref", it3);
                        }
                        String it4 = node.getResourceId();
                        if (it4 != null) {
                            JsonElementBuildersKt.put(builder$iv, "resourceId", it4);
                        }
                        String it5 = node.getHintText();
                        if (it5 != null) {
                            JsonElementBuildersKt.put(builder$iv, "hint", it5);
                        }
                        if (!node.getSecret() && (it2 = node.getText()) != null) {
                            JsonElementBuildersKt.put(builder$iv, "value", StringsKt.take(it2, RemoteTaskService.MAX_ANSWER));
                        }
                        List<String> $this$map$iv = list2;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String p1 = (String) item$iv$iv;
                            destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p1));
                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                        }
                        builder$iv.put("parents", new JsonArray((List) destination$iv$iv2));
                        list3.add(builder$iv.build());
                    }
                    break;
                case 3322014:
                    if (mode.equals("list") && (node.getScrollable() || StringsKt.contains(node.getRole(), "RecyclerView", true) || StringsKt.contains(node.getRole(), "ListView", true))) {
                        Iterable $this$forEach$iv2 = node.getChildren();
                        int $i$f$forEach = 0;
                        for (Iterator it6 = $this$forEach$iv2.iterator(); it6.hasNext(); it6 = it6) {
                            Object element$iv2 = it6.next();
                            UiTreeNode row = (UiTreeNode) element$iv2;
                            if (list.size() < max) {
                                Iterable $this$filter$iv = CollectionsKt.distinct(invokeSuspend$text(row));
                                Collection destination$iv$iv3 = new ArrayList();
                                for (Object element$iv$iv : $this$filter$iv) {
                                    Iterable $this$forEach$iv3 = $this$forEach$iv2;
                                    String p2 = (String) element$iv$iv;
                                    if (!StringsKt.isBlank(p2)) {
                                        destination$iv$iv3.add(element$iv$iv);
                                    }
                                    $this$forEach$iv2 = $this$forEach$iv3;
                                }
                                $this$forEach$iv = $this$forEach$iv2;
                                Iterable values = (List) destination$iv$iv3;
                                if (!((Collection) values).isEmpty()) {
                                    List<JsonObject> list4 = list;
                                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                                    Iterable $this$map$iv2 = values;
                                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                    Iterable $this$mapTo$iv$iv = $this$map$iv2;
                                    int $i$f$mapTo = 0;
                                    for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                                        Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                                        String it7 = (String) item$iv$iv2;
                                        destination$iv$iv4.add(JsonElementKt.JsonPrimitive(StringsKt.take(it7, RemoteTaskService.MAX_ANSWER)));
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                        $i$f$mapTo = $i$f$mapTo;
                                    }
                                    builder$iv2.put("texts", new JsonArray((List) destination$iv$iv4));
                                    String it8 = row.getRef();
                                    if (it8 != null) {
                                        JsonElementBuildersKt.put(builder$iv2, "ref", it8);
                                    }
                                    Iterable $this$map$iv3 = row.getBounds();
                                    int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
                                    Collection destination$iv$iv5 = new ArrayList($i$f$map);
                                    for (Object item$iv$iv3 : $this$map$iv3) {
                                        Number p3 = (Number) item$iv$iv3;
                                        destination$iv$iv5.add(JsonElementKt.JsonPrimitive(p3));
                                        $this$map$iv3 = $this$map$iv3;
                                    }
                                    builder$iv2.put("bounds", new JsonArray((List) destination$iv$iv5));
                                    list4.add(builder$iv2.build());
                                }
                            } else {
                                $this$forEach$iv = $this$forEach$iv2;
                            }
                            $this$forEach$iv2 = $this$forEach$iv;
                            $i$f$forEach = $i$f$forEach;
                        }
                        return;
                    }
                    break;
                case 3556653:
                    String str2 = "text";
                    if (mode.equals("text") && !node.getSecret()) {
                        Iterable $this$filter$iv2 = CollectionsKt.distinct(CollectionsKt.listOfNotNull(new String[]{node.getText(), node.getDescription()}));
                        Collection destination$iv$iv6 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv2) {
                            String p4 = (String) element$iv$iv2;
                            if (!StringsKt.isBlank(p4)) {
                                destination$iv$iv6.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$forEach$iv4 = (List) destination$iv$iv6;
                        for (Object element$iv3 : $this$forEach$iv4) {
                            String value = (String) element$iv3;
                            if (list.size() < max) {
                                List<JsonObject> list5 = list;
                                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv3, str2, StringsKt.take(value, i));
                                String it9 = node.getRef();
                                if (it9 != null) {
                                    JsonElementBuildersKt.put(builder$iv3, "ref", it9);
                                }
                                List<String> $this$map$iv4 = list2;
                                Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, i2));
                                for (Object item$iv$iv4 : $this$map$iv4) {
                                    String p5 = (String) item$iv$iv4;
                                    destination$iv$iv7.add(JsonElementKt.JsonPrimitive(p5));
                                }
                                builder$iv3.put("parents", new JsonArray((List) destination$iv$iv7));
                                list5.add(builder$iv3.build());
                            }
                            str2 = str2;
                            $this$forEach$iv4 = $this$forEach$iv4;
                            i = RemoteTaskService.MAX_ANSWER;
                            i2 = 10;
                        }
                    }
                    break;
            }
            List<String> list6 = list2;
            Iterable $this$firstOrNull$iv = CollectionsKt.listOfNotNull(new String[]{node.getText(), node.getDescription()});
            Iterator it10 = $this$firstOrNull$iv.iterator();
            do {
                if (it10.hasNext()) {
                    element$iv = it10.next();
                    it = (String) element$iv;
                } else {
                    element$iv = null;
                }
                str = (String) element$iv;
                if (str == null) {
                    str = "";
                }
                Iterable $this$filter$iv3 = CollectionsKt.plus(list6, str);
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    p0 = (String) element$iv$iv3;
                    if (!StringsKt.isBlank(p0)) {
                        destination$iv$iv.add(element$iv$iv3);
                    }
                }
                next = CollectionsKt.takeLast((List) destination$iv$iv, 6);
                for (Object element$iv4 : node.getChildren()) {
                    UiTreeNode it11 = (UiTreeNode) element$iv4;
                    invokeSuspend$walk(list, max, mode, it11, next);
                }
            } while (StringsKt.isBlank(it));
            str = (String) element$iv;
            if (str == null) {
                str = "";
            }
            Iterable $this$filter$iv4 = CollectionsKt.plus(list6, str);
            destination$iv$iv = new ArrayList();
            while (r8.hasNext()) {
                p0 = (String) element$iv$iv3;
                if (!StringsKt.isBlank(p0)) {
                    destination$iv$iv.add(element$iv$iv3);
                }
            }
            next = CollectionsKt.takeLast((List) destination$iv$iv, 6);
            while (r6.hasNext()) {
                UiTreeNode it12 = (UiTreeNode) element$iv4;
                invokeSuspend$walk(list, max, mode, it12, next);
            }
        }
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(ctx).textOnly(new AnonymousClass2(a, ctx, null), continuation);
    }
}
