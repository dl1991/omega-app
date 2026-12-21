package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.knowledge.SiteCommandFile;
import com.mibot.core.model.Part;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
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
import com.mibot.core.uistate.UiTreeNode;
import com.mibot.core.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/phone/PhoneDialog;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsDialog", "node", "Lcom/mibot/core/uistate/UiTreeNode;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneDialog implements PhoneTool {
    public static final PhoneDialog INSTANCE = new PhoneDialog();
    private static final Verb verb = Verb.PhoneDialog;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "检查弹窗";
    private static final ToolDef def = new ToolDef("phone_dialog", Prompts.INSTANCE.tool("phone_dialog", new Pair[0]), MapsKt.mapOf(TuplesKt.to("buttonText", ToolDefKt.str$default("Optional exact visible button label to dismiss the dialog.", (List) null, 2, (Object) null))), (List) null, 8, (DefaultConstructorMarker) null);

    private PhoneDialog() {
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

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneDialog$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;"}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneDialog$execute$2", f = "PhoneAdvancedTools.kt", i = {RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT}, l = {225, 254}, m = "invokeSuspend", n = {"screen", "dialog", "labels", "buttons", "clicked", "error"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, Args args, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$a = args;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$a, continuation);
        }

        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:103:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:105:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:108:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:110:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:115:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:118:0x02fa  */
        /* JADX WARN: Code duplicated, block: B:122:0x0355  */
        /* JADX WARN: Code duplicated, block: B:128:0x038d A[LOOP:1: B:126:0x0387->B:128:0x038d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:131:0x03de  */
        /* JADX WARN: Code duplicated, block: B:134:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:138:0x036b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:13:0x006b  */
        /* JADX WARN: Code duplicated, block: B:140:0x034f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:143:0x015c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:144:0x015f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:155:0x01f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:156:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:157:0x00d1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0072  */
        /* JADX WARN: Code duplicated, block: B:18:0x0094  */
        /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:26:0x00be  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d3 A[LOOP:6: B:24:0x00b8->B:29:0x00d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x0153  */
        /* JADX WARN: Code duplicated, block: B:63:0x0157 A[LOOP:2: B:16:0x008e->B:63:0x0157, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:72:0x0187 A[LOOP:4: B:70:0x0181->B:72:0x0187, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:76:0x01b5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:78:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:81:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:83:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:87:0x0209  */
        /* JADX WARN: Code duplicated, block: B:89:0x020f  */
        /* JADX WARN: Code duplicated, block: B:90:0x0212  */
        /* JADX WARN: Code duplicated, block: B:92:0x0218  */
        /* JADX WARN: Code duplicated, block: B:94:0x0220  */
        /* JADX WARN: Code duplicated, block: B:95:0x0226  */
        /* JADX WARN: Code duplicated, block: B:97:0x0296 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:98:0x0297  */
        public final Object invokeSuspend(Object obj) {
            Object $result;
            ScreenSnapshot lastSnapshot;
            ScreenSnapshot screen;
            Iterator it;
            Object $result2;
            Object element$iv;
            UiWindowTree dialog;
            List labels;
            List buttons;
            String wanted;
            Ref.ObjectRef clicked;
            Ref.ObjectRef error;
            int $i$f$filter;
            Collection destination$iv$iv;
            int $i$f$filterTo;
            List matches;
            SubActions sub;
            Object objRun;
            Object $result3;
            Ref.ObjectRef clicked2;
            String str;
            Pair it2;
            Iterable nodes;
            Iterable $this$any$iv;
            Iterator it3;
            boolean z;
            UiTreeNode it4;
            boolean z2;
            int count$iv;
            int $i$f$buildJsonObject;
            JsonObjectBuilder builder$iv;
            boolean z3;
            boolean z4;
            boolean z5;
            HashSet set$iv;
            ArrayList list$iv;
            Collection destination$iv$iv2;
            String it5;
            JsonElement jsonElement;
            Pair it6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    this.label = 1;
                    if (ScreenSession.observe$default(ScreenContextKt.getSession(this.$ctx), false, false, false, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lastSnapshot = ScreenContextKt.getSession(this.$ctx).getLastSnapshot();
                    if (lastSnapshot == null) {
                        return PhoneAdvancedToolsKt.fail("read_failed");
                    }
                    screen = lastSnapshot;
                    Iterable $this$sortedByDescending$iv = screen.getWindows();
                    List windows = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.cap.phone.PhoneDialog$execute$2$invokeSuspend$$inlined$sortedByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            UiWindowTree it7 = (UiWindowTree) t2;
                            UiWindowTree it8 = (UiWindowTree) t;
                            return ComparisonsKt.compareValues(Integer.valueOf(it7.getLayer()), Integer.valueOf(it8.getLayer()));
                        }
                    });
                    List $this$firstOrNull$iv = windows;
                    it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            UiWindowTree w = (UiWindowTree) element$iv;
                            $this$any$iv = w.getNodes();
                            if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object element$iv2 = it3.next();
                                        it4 = (UiTreeNode) element$iv2;
                                        $result2 = $result;
                                        if (PhoneDialog.INSTANCE.containsDialog(it4)) {
                                            z = true;
                                        } else {
                                            $result = $result2;
                                        }
                                    } else {
                                        $result2 = $result;
                                        z = false;
                                    }
                                }
                            } else {
                                $result2 = $result;
                                z = false;
                            }
                            if (!z || (Intrinsics.areEqual(w.getType(), "system") && w.getActive() && !w.getNodes().isEmpty())) {
                                z2 = true;
                            } else {
                                if (Intrinsics.areEqual(w.getType(), "application")) {
                                    List $this$count$iv = windows;
                                    if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                                        count$iv = 0;
                                    } else {
                                        count$iv = 0;
                                        for (Object element$iv3 : $this$count$iv) {
                                            UiWindowTree it7 = (UiWindowTree) element$iv3;
                                            Object element$iv4 = it7.getType();
                                            if (Intrinsics.areEqual(element$iv4, "application") && (count$iv = count$iv + 1) < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                    if (count$iv > 1 && Intrinsics.areEqual(w, CollectionsKt.first(windows))) {
                                        z2 = true;
                                    }
                                }
                                z2 = false;
                            }
                            if (z2) {
                                $result = $result2;
                            }
                        } else {
                            $result2 = $result;
                            element$iv = null;
                        }
                    }
                    dialog = (UiWindowTree) element$iv;
                    labels = new ArrayList();
                    buttons = new ArrayList();
                    if (dialog != null && (nodes = dialog.getNodes()) != null) {
                        Iterable $this$forEach$iv = nodes;
                        for (Object element$iv5 : $this$forEach$iv) {
                            UiTreeNode p0 = (UiTreeNode) element$iv5;
                            invokeSuspend$visit(labels, buttons, p0);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    wanted = Args.str$default(this.$a, "buttonText", 0, 100, 2, (Object) null);
                    clicked = new Ref.ObjectRef();
                    error = new Ref.ObjectRef();
                    if (wanted != null) {
                        if (dialog == null) {
                            error.element = "dialog_not_found";
                        } else {
                            List $this$filterTo$iv$iv = buttons;
                            $i$f$filter = 0;
                            destination$iv$iv = new ArrayList();
                            $i$f$filterTo = 0;
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                it2 = (Pair) element$iv$iv;
                                int $i$f$filter2 = $i$f$filter;
                                int $i$f$filterTo2 = $i$f$filterTo;
                                if (StringsKt.equals((String) it2.getFirst(), wanted, true)) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $i$f$filterTo = $i$f$filterTo2;
                                $i$f$filter = $i$f$filter2;
                            }
                            matches = (List) destination$iv$iv;
                            if (matches.size() != 1) {
                                if (matches.isEmpty()) {
                                    str = "button_not_found";
                                } else {
                                    str = "ambiguous_button";
                                }
                                error.element = str;
                            } else {
                                sub = this.$ctx.getSub();
                                if (sub == null) {
                                    String str2 = this.$ctx.getCallId() + ".dismiss";
                                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(builder$iv2, "ref", (String) ((Pair) CollectionsKt.single(matches)).getSecond());
                                    JsonElementBuildersKt.put(builder$iv2, "snapshotId", screen.getSnapshotId());
                                    Unit unit2 = Unit.INSTANCE;
                                    this.L$0 = screen;
                                    this.L$1 = dialog;
                                    this.L$2 = labels;
                                    this.L$3 = buttons;
                                    this.L$4 = clicked;
                                    this.L$5 = error;
                                    this.L$6 = clicked;
                                    this.label = 2;
                                    objRun = sub.run(new Part.ToolCall(str2, "phone_tap", builder$iv2.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), (Continuation) this);
                                    if (objRun == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result3 = objRun;
                                    clicked2 = clicked;
                                    clicked.element = ((ToolExecution) $result3).getContent();
                                    clicked = clicked2;
                                    $i$f$buildJsonObject = 0;
                                    builder$iv = new JsonObjectBuilder();
                                    if (error.element == null) {
                                        if (clicked.element != null) {
                                            z3 = true;
                                            if (Intrinsics.areEqual(((JsonObject) clicked.element).get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                            if (dialog != null) {
                                                z5 = z3;
                                            } else {
                                                z5 = false;
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                            if (dialog != null) {
                                                UiWindowTree it8 = dialog;
                                                JsonElementBuildersKt.put(builder$iv, "title", it8.getTitle());
                                                JsonElementBuildersKt.put(builder$iv, "packageName", it8.getPackageName());
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                            List $this$distinctBy$iv = buttons;
                                            set$iv = new HashSet();
                                            list$iv = new ArrayList();
                                            for (Object e$iv : $this$distinctBy$iv) {
                                                it6 = (Pair) e$iv;
                                                if (set$iv.add((String) it6.getFirst())) {
                                                    list$iv.add(e$iv);
                                                }
                                            }
                                            ArrayList $this$map$iv = list$iv;
                                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                            for (Object item$iv$iv : $this$map$iv) {
                                                Pair pair = (Pair) item$iv$iv;
                                                String label = (String) pair.component1();
                                                String ref = (String) pair.component2();
                                                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                                                JsonElementBuildersKt.put(builder$iv3, "text", label);
                                                JsonElementBuildersKt.put(builder$iv3, "ref", ref);
                                                destination$iv$iv2.add(builder$iv3.build());
                                                $i$f$buildJsonObject = $i$f$buildJsonObject;
                                            }
                                            builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                            it5 = (String) error.element;
                                            if (it5 != null) {
                                                JsonElementBuildersKt.put(builder$iv, "error", it5);
                                            }
                                            jsonElement = (JsonObject) clicked.element;
                                            if (jsonElement != null) {
                                                builder$iv.put("action", jsonElement);
                                                Unit unit3 = Unit.INSTANCE;
                                            }
                                            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                        }
                                        z3 = true;
                                        z4 = z3;
                                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                        if (dialog != null) {
                                            z5 = z3;
                                        } else {
                                            z5 = false;
                                        }
                                        JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                        JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                        if (dialog != null) {
                                            UiWindowTree it9 = dialog;
                                            JsonElementBuildersKt.put(builder$iv, "title", it9.getTitle());
                                            JsonElementBuildersKt.put(builder$iv, "packageName", it9.getPackageName());
                                        }
                                        JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                        List $this$distinctBy$iv2 = buttons;
                                        set$iv = new HashSet();
                                        list$iv = new ArrayList();
                                        while (r12.hasNext()) {
                                            it6 = (Pair) e$iv;
                                            if (set$iv.add((String) it6.getFirst())) {
                                                list$iv.add(e$iv);
                                            }
                                        }
                                        ArrayList $this$map$iv2 = list$iv;
                                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                        while (r12.hasNext()) {
                                            Pair pair2 = (Pair) item$iv$iv;
                                            String label2 = (String) pair2.component1();
                                            String ref2 = (String) pair2.component2();
                                            JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                                            JsonElementBuildersKt.put(builder$iv4, "text", label2);
                                            JsonElementBuildersKt.put(builder$iv4, "ref", ref2);
                                            destination$iv$iv2.add(builder$iv4.build());
                                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                                        }
                                        builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                        it5 = (String) error.element;
                                        if (it5 != null) {
                                            JsonElementBuildersKt.put(builder$iv, "error", it5);
                                        }
                                        jsonElement = (JsonObject) clicked.element;
                                        if (jsonElement != null) {
                                            builder$iv.put("action", jsonElement);
                                            Unit unit4 = Unit.INSTANCE;
                                        }
                                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                    }
                                    z3 = true;
                                    z4 = false;
                                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                    if (dialog != null) {
                                        z5 = z3;
                                    } else {
                                        z5 = false;
                                    }
                                    JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                    JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                    if (dialog != null) {
                                        UiWindowTree it10 = dialog;
                                        JsonElementBuildersKt.put(builder$iv, "title", it10.getTitle());
                                        JsonElementBuildersKt.put(builder$iv, "packageName", it10.getPackageName());
                                    }
                                    JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                    List $this$distinctBy$iv3 = buttons;
                                    set$iv = new HashSet();
                                    list$iv = new ArrayList();
                                    while (r12.hasNext()) {
                                        it6 = (Pair) e$iv;
                                        if (set$iv.add((String) it6.getFirst())) {
                                            list$iv.add(e$iv);
                                        }
                                    }
                                    ArrayList $this$map$iv3 = list$iv;
                                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                                    while (r12.hasNext()) {
                                        Pair pair3 = (Pair) item$iv$iv;
                                        String label3 = (String) pair3.component1();
                                        String ref3 = (String) pair3.component2();
                                        JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
                                        JsonElementBuildersKt.put(builder$iv5, "text", label3);
                                        JsonElementBuildersKt.put(builder$iv5, "ref", ref3);
                                        destination$iv$iv2.add(builder$iv5.build());
                                        $i$f$buildJsonObject = $i$f$buildJsonObject;
                                    }
                                    builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                    it5 = (String) error.element;
                                    if (it5 != null) {
                                        JsonElementBuildersKt.put(builder$iv, "error", it5);
                                    }
                                    jsonElement = (JsonObject) clicked.element;
                                    if (jsonElement != null) {
                                        builder$iv.put("action", jsonElement);
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                }
                                error.element = "actions_unavailable";
                            }
                        }
                    }
                    $i$f$buildJsonObject = 0;
                    builder$iv = new JsonObjectBuilder();
                    if (error.element == null) {
                        if (clicked.element != null) {
                            z3 = true;
                            if (Intrinsics.areEqual(((JsonObject) clicked.element).get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            }
                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                            if (dialog != null) {
                                z5 = z3;
                            } else {
                                z5 = false;
                            }
                            JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                            if (dialog != null) {
                                UiWindowTree it11 = dialog;
                                JsonElementBuildersKt.put(builder$iv, "title", it11.getTitle());
                                JsonElementBuildersKt.put(builder$iv, "packageName", it11.getPackageName());
                            }
                            JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                            List $this$distinctBy$iv4 = buttons;
                            set$iv = new HashSet();
                            list$iv = new ArrayList();
                            while (r12.hasNext()) {
                                it6 = (Pair) e$iv;
                                if (set$iv.add((String) it6.getFirst())) {
                                    list$iv.add(e$iv);
                                }
                            }
                            ArrayList $this$map$iv4 = list$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                            while (r12.hasNext()) {
                                Pair pair4 = (Pair) item$iv$iv;
                                String label4 = (String) pair4.component1();
                                String ref4 = (String) pair4.component2();
                                JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv6, "text", label4);
                                JsonElementBuildersKt.put(builder$iv6, "ref", ref4);
                                destination$iv$iv2.add(builder$iv6.build());
                                $i$f$buildJsonObject = $i$f$buildJsonObject;
                            }
                            builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                            it5 = (String) error.element;
                            if (it5 != null) {
                                JsonElementBuildersKt.put(builder$iv, "error", it5);
                            }
                            jsonElement = (JsonObject) clicked.element;
                            if (jsonElement != null) {
                                builder$iv.put("action", jsonElement);
                                Unit unit6 = Unit.INSTANCE;
                            }
                            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                        z3 = true;
                        z4 = z3;
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                        if (dialog != null) {
                            z5 = z3;
                        } else {
                            z5 = false;
                        }
                        JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                        JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                        if (dialog != null) {
                            UiWindowTree it12 = dialog;
                            JsonElementBuildersKt.put(builder$iv, "title", it12.getTitle());
                            JsonElementBuildersKt.put(builder$iv, "packageName", it12.getPackageName());
                        }
                        JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                        List $this$distinctBy$iv5 = buttons;
                        set$iv = new HashSet();
                        list$iv = new ArrayList();
                        while (r12.hasNext()) {
                            it6 = (Pair) e$iv;
                            if (set$iv.add((String) it6.getFirst())) {
                                list$iv.add(e$iv);
                            }
                        }
                        ArrayList $this$map$iv5 = list$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                        while (r12.hasNext()) {
                            Pair pair5 = (Pair) item$iv$iv;
                            String label5 = (String) pair5.component1();
                            String ref5 = (String) pair5.component2();
                            JsonObjectBuilder builder$iv7 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv7, "text", label5);
                            JsonElementBuildersKt.put(builder$iv7, "ref", ref5);
                            destination$iv$iv2.add(builder$iv7.build());
                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                        }
                        builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                        it5 = (String) error.element;
                        if (it5 != null) {
                            JsonElementBuildersKt.put(builder$iv, "error", it5);
                        }
                        jsonElement = (JsonObject) clicked.element;
                        if (jsonElement != null) {
                            builder$iv.put("action", jsonElement);
                            Unit unit7 = Unit.INSTANCE;
                        }
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    z3 = true;
                    z4 = false;
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                    if (dialog != null) {
                        z5 = z3;
                    } else {
                        z5 = false;
                    }
                    JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                    JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                    if (dialog != null) {
                        UiWindowTree it13 = dialog;
                        JsonElementBuildersKt.put(builder$iv, "title", it13.getTitle());
                        JsonElementBuildersKt.put(builder$iv, "packageName", it13.getPackageName());
                    }
                    JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                    List $this$distinctBy$iv6 = buttons;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    while (r12.hasNext()) {
                        it6 = (Pair) e$iv;
                        if (set$iv.add((String) it6.getFirst())) {
                            list$iv.add(e$iv);
                        }
                    }
                    ArrayList $this$map$iv6 = list$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r12.hasNext()) {
                        Pair pair6 = (Pair) item$iv$iv;
                        String label6 = (String) pair6.component1();
                        String ref6 = (String) pair6.component2();
                        JsonObjectBuilder builder$iv8 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv8, "text", label6);
                        JsonElementBuildersKt.put(builder$iv8, "ref", ref6);
                        destination$iv$iv2.add(builder$iv8.build());
                        $i$f$buildJsonObject = $i$f$buildJsonObject;
                    }
                    builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                    it5 = (String) error.element;
                    if (it5 != null) {
                        JsonElementBuildersKt.put(builder$iv, "error", it5);
                    }
                    jsonElement = (JsonObject) clicked.element;
                    if (jsonElement != null) {
                        builder$iv.put("action", jsonElement);
                        Unit unit8 = Unit.INSTANCE;
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case RunRecordExport.FORMAT /* 1 */:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    lastSnapshot = ScreenContextKt.getSession(this.$ctx).getLastSnapshot();
                    if (lastSnapshot == null) {
                        return PhoneAdvancedToolsKt.fail("read_failed");
                    }
                    screen = lastSnapshot;
                    Iterable $this$sortedByDescending$iv2 = screen.getWindows();
                    List windows2 = CollectionsKt.sortedWith($this$sortedByDescending$iv2, new Comparator() { // from class: com.mibot.core.cap.phone.PhoneDialog$execute$2$invokeSuspend$$inlined$sortedByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            UiWindowTree it14 = (UiWindowTree) t2;
                            UiWindowTree it15 = (UiWindowTree) t;
                            return ComparisonsKt.compareValues(Integer.valueOf(it14.getLayer()), Integer.valueOf(it15.getLayer()));
                        }
                    });
                    List $this$firstOrNull$iv2 = windows2;
                    it = $this$firstOrNull$iv2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            UiWindowTree w2 = (UiWindowTree) element$iv;
                            $this$any$iv = w2.getNodes();
                            if ($this$any$iv instanceof Collection) {
                                it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object element$iv6 = it3.next();
                                        it4 = (UiTreeNode) element$iv6;
                                        $result2 = $result;
                                        if (PhoneDialog.INSTANCE.containsDialog(it4)) {
                                            z = true;
                                        } else {
                                            $result = $result2;
                                        }
                                    } else {
                                        $result2 = $result;
                                        z = false;
                                    }
                                }
                            } else {
                                it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object element$iv7 = it3.next();
                                        it4 = (UiTreeNode) element$iv7;
                                        $result2 = $result;
                                        if (PhoneDialog.INSTANCE.containsDialog(it4)) {
                                            z = true;
                                        } else {
                                            $result = $result2;
                                        }
                                    } else {
                                        $result2 = $result;
                                        z = false;
                                    }
                                }
                            }
                            if (z) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                $result = $result2;
                            }
                        } else {
                            $result2 = $result;
                            element$iv = null;
                        }
                    }
                    dialog = (UiWindowTree) element$iv;
                    labels = new ArrayList();
                    buttons = new ArrayList();
                    if (dialog != null) {
                        Iterable $this$forEach$iv2 = nodes;
                        while (r6.hasNext()) {
                            UiTreeNode p1 = (UiTreeNode) element$iv5;
                            invokeSuspend$visit(labels, buttons, p1);
                        }
                        Unit unit9 = Unit.INSTANCE;
                    }
                    wanted = Args.str$default(this.$a, "buttonText", 0, 100, 2, (Object) null);
                    clicked = new Ref.ObjectRef();
                    error = new Ref.ObjectRef();
                    if (wanted != null) {
                        if (dialog == null) {
                            error.element = "dialog_not_found";
                        } else {
                            List $this$filterTo$iv$iv2 = buttons;
                            $i$f$filter = 0;
                            destination$iv$iv = new ArrayList();
                            $i$f$filterTo = 0;
                            while (r15.hasNext()) {
                                it2 = (Pair) element$iv$iv;
                                int $i$f$filter3 = $i$f$filter;
                                int $i$f$filterTo3 = $i$f$filterTo;
                                if (StringsKt.equals((String) it2.getFirst(), wanted, true)) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $i$f$filterTo = $i$f$filterTo3;
                                $i$f$filter = $i$f$filter3;
                            }
                            matches = (List) destination$iv$iv;
                            if (matches.size() != 1) {
                                if (matches.isEmpty()) {
                                    str = "button_not_found";
                                } else {
                                    str = "ambiguous_button";
                                }
                                error.element = str;
                            } else {
                                sub = this.$ctx.getSub();
                                if (sub == null) {
                                    String str3 = this.$ctx.getCallId() + ".dismiss";
                                    JsonObjectBuilder builder$iv9 = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(builder$iv9, "ref", (String) ((Pair) CollectionsKt.single(matches)).getSecond());
                                    JsonElementBuildersKt.put(builder$iv9, "snapshotId", screen.getSnapshotId());
                                    Unit unit10 = Unit.INSTANCE;
                                    this.L$0 = screen;
                                    this.L$1 = dialog;
                                    this.L$2 = labels;
                                    this.L$3 = buttons;
                                    this.L$4 = clicked;
                                    this.L$5 = error;
                                    this.L$6 = clicked;
                                    this.label = 2;
                                    objRun = sub.run(new Part.ToolCall(str3, "phone_tap", builder$iv9.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), (Continuation) this);
                                    if (objRun == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result3 = objRun;
                                    clicked2 = clicked;
                                    clicked.element = ((ToolExecution) $result3).getContent();
                                    clicked = clicked2;
                                    $i$f$buildJsonObject = 0;
                                    builder$iv = new JsonObjectBuilder();
                                    if (error.element == null) {
                                        if (clicked.element != null) {
                                            z3 = true;
                                            if (Intrinsics.areEqual(((JsonObject) clicked.element).get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                            if (dialog != null) {
                                                z5 = z3;
                                            } else {
                                                z5 = false;
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                            if (dialog != null) {
                                                UiWindowTree it14 = dialog;
                                                JsonElementBuildersKt.put(builder$iv, "title", it14.getTitle());
                                                JsonElementBuildersKt.put(builder$iv, "packageName", it14.getPackageName());
                                            }
                                            JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                            List $this$distinctBy$iv7 = buttons;
                                            set$iv = new HashSet();
                                            list$iv = new ArrayList();
                                            while (r12.hasNext()) {
                                                it6 = (Pair) e$iv;
                                                if (set$iv.add((String) it6.getFirst())) {
                                                    list$iv.add(e$iv);
                                                }
                                            }
                                            ArrayList $this$map$iv7 = list$iv;
                                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                                            while (r12.hasNext()) {
                                                Pair pair7 = (Pair) item$iv$iv;
                                                String label7 = (String) pair7.component1();
                                                String ref7 = (String) pair7.component2();
                                                JsonObjectBuilder builder$iv10 = new JsonObjectBuilder();
                                                JsonElementBuildersKt.put(builder$iv10, "text", label7);
                                                JsonElementBuildersKt.put(builder$iv10, "ref", ref7);
                                                destination$iv$iv2.add(builder$iv10.build());
                                                $i$f$buildJsonObject = $i$f$buildJsonObject;
                                            }
                                            builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                            it5 = (String) error.element;
                                            if (it5 != null) {
                                                JsonElementBuildersKt.put(builder$iv, "error", it5);
                                            }
                                            jsonElement = (JsonObject) clicked.element;
                                            if (jsonElement != null) {
                                                builder$iv.put("action", jsonElement);
                                                Unit unit11 = Unit.INSTANCE;
                                            }
                                            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                        }
                                        z3 = true;
                                        z4 = z3;
                                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                        if (dialog != null) {
                                            z5 = z3;
                                        } else {
                                            z5 = false;
                                        }
                                        JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                        JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                        if (dialog != null) {
                                            UiWindowTree it15 = dialog;
                                            JsonElementBuildersKt.put(builder$iv, "title", it15.getTitle());
                                            JsonElementBuildersKt.put(builder$iv, "packageName", it15.getPackageName());
                                        }
                                        JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                        List $this$distinctBy$iv8 = buttons;
                                        set$iv = new HashSet();
                                        list$iv = new ArrayList();
                                        while (r12.hasNext()) {
                                            it6 = (Pair) e$iv;
                                            if (set$iv.add((String) it6.getFirst())) {
                                                list$iv.add(e$iv);
                                            }
                                        }
                                        ArrayList $this$map$iv8 = list$iv;
                                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                                        while (r12.hasNext()) {
                                            Pair pair8 = (Pair) item$iv$iv;
                                            String label8 = (String) pair8.component1();
                                            String ref8 = (String) pair8.component2();
                                            JsonObjectBuilder builder$iv11 = new JsonObjectBuilder();
                                            JsonElementBuildersKt.put(builder$iv11, "text", label8);
                                            JsonElementBuildersKt.put(builder$iv11, "ref", ref8);
                                            destination$iv$iv2.add(builder$iv11.build());
                                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                                        }
                                        builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                        it5 = (String) error.element;
                                        if (it5 != null) {
                                            JsonElementBuildersKt.put(builder$iv, "error", it5);
                                        }
                                        jsonElement = (JsonObject) clicked.element;
                                        if (jsonElement != null) {
                                            builder$iv.put("action", jsonElement);
                                            Unit unit12 = Unit.INSTANCE;
                                        }
                                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                    }
                                    z3 = true;
                                    z4 = false;
                                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                                    if (dialog != null) {
                                        z5 = z3;
                                    } else {
                                        z5 = false;
                                    }
                                    JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                                    JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                                    if (dialog != null) {
                                        UiWindowTree it16 = dialog;
                                        JsonElementBuildersKt.put(builder$iv, "title", it16.getTitle());
                                        JsonElementBuildersKt.put(builder$iv, "packageName", it16.getPackageName());
                                    }
                                    JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                                    List $this$distinctBy$iv9 = buttons;
                                    set$iv = new HashSet();
                                    list$iv = new ArrayList();
                                    while (r12.hasNext()) {
                                        it6 = (Pair) e$iv;
                                        if (set$iv.add((String) it6.getFirst())) {
                                            list$iv.add(e$iv);
                                        }
                                    }
                                    ArrayList $this$map$iv9 = list$iv;
                                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                                    while (r12.hasNext()) {
                                        Pair pair9 = (Pair) item$iv$iv;
                                        String label9 = (String) pair9.component1();
                                        String ref9 = (String) pair9.component2();
                                        JsonObjectBuilder builder$iv12 = new JsonObjectBuilder();
                                        JsonElementBuildersKt.put(builder$iv12, "text", label9);
                                        JsonElementBuildersKt.put(builder$iv12, "ref", ref9);
                                        destination$iv$iv2.add(builder$iv12.build());
                                        $i$f$buildJsonObject = $i$f$buildJsonObject;
                                    }
                                    builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                                    it5 = (String) error.element;
                                    if (it5 != null) {
                                        JsonElementBuildersKt.put(builder$iv, "error", it5);
                                    }
                                    jsonElement = (JsonObject) clicked.element;
                                    if (jsonElement != null) {
                                        builder$iv.put("action", jsonElement);
                                        Unit unit13 = Unit.INSTANCE;
                                    }
                                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                                }
                                error.element = "actions_unavailable";
                            }
                        }
                    }
                    $i$f$buildJsonObject = 0;
                    builder$iv = new JsonObjectBuilder();
                    if (error.element == null) {
                        if (clicked.element != null) {
                            z3 = true;
                            if (Intrinsics.areEqual(((JsonObject) clicked.element).get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            }
                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                            if (dialog != null) {
                                z5 = z3;
                            } else {
                                z5 = false;
                            }
                            JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                            if (dialog != null) {
                                UiWindowTree it17 = dialog;
                                JsonElementBuildersKt.put(builder$iv, "title", it17.getTitle());
                                JsonElementBuildersKt.put(builder$iv, "packageName", it17.getPackageName());
                            }
                            JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                            List $this$distinctBy$iv10 = buttons;
                            set$iv = new HashSet();
                            list$iv = new ArrayList();
                            while (r12.hasNext()) {
                                it6 = (Pair) e$iv;
                                if (set$iv.add((String) it6.getFirst())) {
                                    list$iv.add(e$iv);
                                }
                            }
                            ArrayList $this$map$iv10 = list$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                            while (r12.hasNext()) {
                                Pair pair10 = (Pair) item$iv$iv;
                                String label10 = (String) pair10.component1();
                                String ref10 = (String) pair10.component2();
                                JsonObjectBuilder builder$iv13 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv13, "text", label10);
                                JsonElementBuildersKt.put(builder$iv13, "ref", ref10);
                                destination$iv$iv2.add(builder$iv13.build());
                                $i$f$buildJsonObject = $i$f$buildJsonObject;
                            }
                            builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                            it5 = (String) error.element;
                            if (it5 != null) {
                                JsonElementBuildersKt.put(builder$iv, "error", it5);
                            }
                            jsonElement = (JsonObject) clicked.element;
                            if (jsonElement != null) {
                                builder$iv.put("action", jsonElement);
                                Unit unit14 = Unit.INSTANCE;
                            }
                            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                        z3 = true;
                        z4 = z3;
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                        if (dialog != null) {
                            z5 = z3;
                        } else {
                            z5 = false;
                        }
                        JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                        JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                        if (dialog != null) {
                            UiWindowTree it18 = dialog;
                            JsonElementBuildersKt.put(builder$iv, "title", it18.getTitle());
                            JsonElementBuildersKt.put(builder$iv, "packageName", it18.getPackageName());
                        }
                        JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                        List $this$distinctBy$iv11 = buttons;
                        set$iv = new HashSet();
                        list$iv = new ArrayList();
                        while (r12.hasNext()) {
                            it6 = (Pair) e$iv;
                            if (set$iv.add((String) it6.getFirst())) {
                                list$iv.add(e$iv);
                            }
                        }
                        ArrayList $this$map$iv11 = list$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                        while (r12.hasNext()) {
                            Pair pair11 = (Pair) item$iv$iv;
                            String label11 = (String) pair11.component1();
                            String ref11 = (String) pair11.component2();
                            JsonObjectBuilder builder$iv14 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv14, "text", label11);
                            JsonElementBuildersKt.put(builder$iv14, "ref", ref11);
                            destination$iv$iv2.add(builder$iv14.build());
                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                        }
                        builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                        it5 = (String) error.element;
                        if (it5 != null) {
                            JsonElementBuildersKt.put(builder$iv, "error", it5);
                        }
                        jsonElement = (JsonObject) clicked.element;
                        if (jsonElement != null) {
                            builder$iv.put("action", jsonElement);
                            Unit unit15 = Unit.INSTANCE;
                        }
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    z3 = true;
                    z4 = false;
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                    if (dialog != null) {
                        z5 = z3;
                    } else {
                        z5 = false;
                    }
                    JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                    JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                    if (dialog != null) {
                        UiWindowTree it19 = dialog;
                        JsonElementBuildersKt.put(builder$iv, "title", it19.getTitle());
                        JsonElementBuildersKt.put(builder$iv, "packageName", it19.getPackageName());
                    }
                    JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                    List $this$distinctBy$iv12 = buttons;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    while (r12.hasNext()) {
                        it6 = (Pair) e$iv;
                        if (set$iv.add((String) it6.getFirst())) {
                            list$iv.add(e$iv);
                        }
                    }
                    ArrayList $this$map$iv12 = list$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
                    while (r12.hasNext()) {
                        Pair pair12 = (Pair) item$iv$iv;
                        String label12 = (String) pair12.component1();
                        String ref12 = (String) pair12.component2();
                        JsonObjectBuilder builder$iv15 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv15, "text", label12);
                        JsonElementBuildersKt.put(builder$iv15, "ref", ref12);
                        destination$iv$iv2.add(builder$iv15.build());
                        $i$f$buildJsonObject = $i$f$buildJsonObject;
                    }
                    builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                    it5 = (String) error.element;
                    if (it5 != null) {
                        JsonElementBuildersKt.put(builder$iv, "error", it5);
                    }
                    jsonElement = (JsonObject) clicked.element;
                    if (jsonElement != null) {
                        builder$iv.put("action", jsonElement);
                        Unit unit16 = Unit.INSTANCE;
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case 2:
                    $result3 = obj;
                    Ref.ObjectRef objectRef = (Ref.ObjectRef) this.L$6;
                    error = (Ref.ObjectRef) this.L$5;
                    clicked2 = (Ref.ObjectRef) this.L$4;
                    buttons = (List) this.L$3;
                    labels = (List) this.L$2;
                    dialog = (UiWindowTree) this.L$1;
                    screen = (ScreenSnapshot) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    clicked = objectRef;
                    clicked.element = ((ToolExecution) $result3).getContent();
                    clicked = clicked2;
                    $i$f$buildJsonObject = 0;
                    builder$iv = new JsonObjectBuilder();
                    if (error.element == null) {
                        if (clicked.element != null) {
                            z3 = true;
                            if (Intrinsics.areEqual(((JsonObject) clicked.element).get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            }
                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                            if (dialog != null) {
                                z5 = z3;
                            } else {
                                z5 = false;
                            }
                            JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                            JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                            if (dialog != null) {
                                UiWindowTree it110 = dialog;
                                JsonElementBuildersKt.put(builder$iv, "title", it110.getTitle());
                                JsonElementBuildersKt.put(builder$iv, "packageName", it110.getPackageName());
                            }
                            JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                            List $this$distinctBy$iv13 = buttons;
                            set$iv = new HashSet();
                            list$iv = new ArrayList();
                            while (r12.hasNext()) {
                                it6 = (Pair) e$iv;
                                if (set$iv.add((String) it6.getFirst())) {
                                    list$iv.add(e$iv);
                                }
                            }
                            ArrayList $this$map$iv13 = list$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10));
                            while (r12.hasNext()) {
                                Pair pair13 = (Pair) item$iv$iv;
                                String label13 = (String) pair13.component1();
                                String ref13 = (String) pair13.component2();
                                JsonObjectBuilder builder$iv16 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv16, "text", label13);
                                JsonElementBuildersKt.put(builder$iv16, "ref", ref13);
                                destination$iv$iv2.add(builder$iv16.build());
                                $i$f$buildJsonObject = $i$f$buildJsonObject;
                            }
                            builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                            it5 = (String) error.element;
                            if (it5 != null) {
                                JsonElementBuildersKt.put(builder$iv, "error", it5);
                            }
                            jsonElement = (JsonObject) clicked.element;
                            if (jsonElement != null) {
                                builder$iv.put("action", jsonElement);
                                Unit unit17 = Unit.INSTANCE;
                            }
                            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                        z3 = true;
                        z4 = z3;
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                        if (dialog != null) {
                            z5 = z3;
                        } else {
                            z5 = false;
                        }
                        JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                        JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                        if (dialog != null) {
                            UiWindowTree it111 = dialog;
                            JsonElementBuildersKt.put(builder$iv, "title", it111.getTitle());
                            JsonElementBuildersKt.put(builder$iv, "packageName", it111.getPackageName());
                        }
                        JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                        List $this$distinctBy$iv14 = buttons;
                        set$iv = new HashSet();
                        list$iv = new ArrayList();
                        while (r12.hasNext()) {
                            it6 = (Pair) e$iv;
                            if (set$iv.add((String) it6.getFirst())) {
                                list$iv.add(e$iv);
                            }
                        }
                        ArrayList $this$map$iv14 = list$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
                        while (r12.hasNext()) {
                            Pair pair14 = (Pair) item$iv$iv;
                            String label14 = (String) pair14.component1();
                            String ref14 = (String) pair14.component2();
                            JsonObjectBuilder builder$iv17 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(builder$iv17, "text", label14);
                            JsonElementBuildersKt.put(builder$iv17, "ref", ref14);
                            destination$iv$iv2.add(builder$iv17.build());
                            $i$f$buildJsonObject = $i$f$buildJsonObject;
                        }
                        builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                        it5 = (String) error.element;
                        if (it5 != null) {
                            JsonElementBuildersKt.put(builder$iv, "error", it5);
                        }
                        jsonElement = (JsonObject) clicked.element;
                        if (jsonElement != null) {
                            builder$iv.put("action", jsonElement);
                            Unit unit18 = Unit.INSTANCE;
                        }
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    z3 = true;
                    z4 = false;
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z4));
                    if (dialog != null) {
                        z5 = z3;
                    } else {
                        z5 = false;
                    }
                    JsonElementBuildersKt.put(builder$iv, "found", Boxing.boxBoolean(z5));
                    JsonElementBuildersKt.put(builder$iv, "snapshotId", screen.getSnapshotId());
                    if (dialog != null) {
                        UiWindowTree it112 = dialog;
                        JsonElementBuildersKt.put(builder$iv, "title", it112.getTitle());
                        JsonElementBuildersKt.put(builder$iv, "packageName", it112.getPackageName());
                    }
                    JsonElementBuildersKt.put(builder$iv, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(labels), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), SiteCommandFile.BODY_LIMIT));
                    List $this$distinctBy$iv15 = buttons;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    while (r12.hasNext()) {
                        it6 = (Pair) e$iv;
                        if (set$iv.add((String) it6.getFirst())) {
                            list$iv.add(e$iv);
                        }
                    }
                    ArrayList $this$map$iv15 = list$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv15, 10));
                    while (r12.hasNext()) {
                        Pair pair15 = (Pair) item$iv$iv;
                        String label15 = (String) pair15.component1();
                        String ref15 = (String) pair15.component2();
                        JsonObjectBuilder builder$iv18 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv18, "text", label15);
                        JsonElementBuildersKt.put(builder$iv18, "ref", ref15);
                        destination$iv$iv2.add(builder$iv18.build());
                        $i$f$buildJsonObject = $i$f$buildJsonObject;
                    }
                    builder$iv.put("buttons", new JsonArray((List) destination$iv$iv2));
                    it5 = (String) error.element;
                    if (it5 != null) {
                        JsonElementBuildersKt.put(builder$iv, "error", it5);
                    }
                    jsonElement = (JsonObject) clicked.element;
                    if (jsonElement != null) {
                        builder$iv.put("action", jsonElement);
                        Unit unit19 = Unit.INSTANCE;
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final void invokeSuspend$visit(List<String> list, List<Pair<String, String>> list2, UiTreeNode node) {
            if (!node.getSecret()) {
                String it = node.getText();
                Object obj = null;
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        it = null;
                    }
                    if (it != null) {
                        list.add(it);
                    }
                }
                if (node.getClickable() && node.getRef() != null) {
                    Iterable $this$firstOrNull$iv = CollectionsKt.listOfNotNull(new String[]{node.getText(), node.getDescription()});
                    for (Object element$iv : $this$firstOrNull$iv) {
                        if (!StringsKt.isBlank((String) element$iv)) {
                            obj = element$iv;
                            break;
                        }
                    }
                    String it2 = (String) obj;
                    if (it2 != null) {
                        list2.add(TuplesKt.to(it2, node.getRef()));
                    }
                }
            }
            Iterable<UiTreeNode> $this$forEach$iv = node.getChildren();
            for (UiTreeNode p0 : $this$forEach$iv) {
                invokeSuspend$visit(list, list2, p0);
            }
        }
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(ctx).textOnly(new AnonymousClass2(ctx, a, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean containsDialog(UiTreeNode node) {
        boolean z;
        if (StringsKt.contains(node.getRole(), "Dialog", true)) {
            return true;
        }
        Iterable $this$any$iv = node.getChildren();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                UiTreeNode p0 = (UiTreeNode) element$iv;
                if (containsDialog(p0)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }
}
