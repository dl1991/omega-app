package com.mibot.core.cap.phone;

import com.mibot.core.access.AppAccessState;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.ScreenPort;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/phone/ListApps;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations", "", "Lcom/mibot/core/observation/Observation;", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class ListApps implements PhoneTool {
    public static final ListApps INSTANCE = new ListApps();
    private static final Verb verb = Verb.ListApps;
    private static final String label = "查看已装的 App";
    private static final Risk risk = Risk.Read;
    private static final Entry entry = Entry.Alone;
    private static final ToolDef def = new ToolDef("phone_list_apps", Prompts.INSTANCE.tool("phone_list_apps", new Pair[0]), (Map) null, (List) null, 12, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.ListApps$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.ListApps", f = "AppTools.kt", i = {0, RunRecordExport.FORMAT, RunRecordExport.FORMAT}, l = {44, 46}, m = "execute", n = {"ctx", "ctx", "apps"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ListApps.this.execute(null, null, (Continuation) this);
        }
    }

    private ListApps() {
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

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public Entry getEntry() {
        return entry;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object execute(Args args, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objListApps;
        List apps;
        Object objAppCopies;
        ToolContext ctx2;
        final List apps2;
        final Map destination$iv$iv;
        String packageName;
        Object answer$iv$iv$iv;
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
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.label = 1;
                objListApps = screen.listApps(anonymousClass1);
                if (objListApps == coroutine_suspended) {
                    return coroutine_suspended;
                }
                apps = (List) objListApps;
                ScreenPort screen2 = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = apps;
                anonymousClass1.label = 2;
                objAppCopies = screen2.appCopies(anonymousClass1);
                if (objAppCopies == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                apps2 = apps;
                Iterable $this$groupByTo$iv$iv = (Iterable) objAppCopies;
                destination$iv$iv = new LinkedHashMap();
                for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                    AppCopy it = (AppCopy) element$iv$iv;
                    packageName = it.getPackageName();
                    answer$iv$iv$iv = destination$iv$iv.get(packageName);
                    if (answer$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv.put(packageName, answer$iv$iv$iv);
                    }
                    List list$iv$iv = (List) answer$iv$iv$iv;
                    list$iv$iv.add(element$iv$iv);
                }
                final AppAccessState access = PhoneCapabilityKt.getPhone(ctx2).getScreen().getAppAccess().current();
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.phone.ListApps$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ListApps.execute$lambda$5(apps2, destination$iv$iv, access, (JsonObjectBuilder) obj);
                    }
                });
            case RunRecordExport.FORMAT /* 1 */:
                ctx = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objListApps = $result;
                apps = (List) objListApps;
                ScreenPort screen3 = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = apps;
                anonymousClass1.label = 2;
                objAppCopies = screen3.appCopies(anonymousClass1);
                if (objAppCopies == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                apps2 = apps;
                Iterable $this$groupByTo$iv$iv2 = (Iterable) objAppCopies;
                destination$iv$iv = new LinkedHashMap();
                while (r6.hasNext()) {
                    AppCopy it2 = (AppCopy) element$iv$iv;
                    packageName = it2.getPackageName();
                    answer$iv$iv$iv = destination$iv$iv.get(packageName);
                    if (answer$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv.put(packageName, answer$iv$iv$iv);
                    }
                    List list$iv$iv2 = (List) answer$iv$iv$iv;
                    list$iv$iv2.add(element$iv$iv);
                }
                final AppAccessState access2 = PhoneCapabilityKt.getPhone(ctx2).getScreen().getAppAccess().current();
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.phone.ListApps$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ListApps.execute$lambda$5(apps2, destination$iv$iv, access2, (JsonObjectBuilder) obj);
                    }
                });
            case 2:
                apps2 = (List) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objAppCopies = $result;
                Iterable $this$groupByTo$iv$iv3 = (Iterable) objAppCopies;
                destination$iv$iv = new LinkedHashMap();
                while (r6.hasNext()) {
                    AppCopy it3 = (AppCopy) element$iv$iv;
                    packageName = it3.getPackageName();
                    answer$iv$iv$iv = destination$iv$iv.get(packageName);
                    if (answer$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv.put(packageName, answer$iv$iv$iv);
                    }
                    List list$iv$iv3 = (List) answer$iv$iv$iv;
                    list$iv$iv3.add(element$iv$iv);
                }
                final AppAccessState access3 = PhoneCapabilityKt.getPhone(ctx2).getScreen().getAppAccess().current();
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.phone.ListApps$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ListApps.execute$lambda$5(apps2, destination$iv$iv, access3, (JsonObjectBuilder) obj);
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$5(List $apps, Map $copies, AppAccessState $access, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        List list$iv$iv = $apps;
        int $i$f$flatMap = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$flatMapTo$iv$iv = list$iv$iv;
        int $i$f$flatMapTo = 0;
        Iterator it = $this$flatMapTo$iv$iv.iterator();
        while (it.hasNext()) {
            Object element$iv$iv = it.next();
            Pair pair = (Pair) element$iv$iv;
            String p = (String) pair.component1();
            String l = (String) pair.component2();
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "package", p);
            Iterable $this$flatMap$iv = list$iv$iv;
            String str = "label";
            JsonElementBuildersKt.put(builder$iv, "label", l);
            int $i$f$flatMap2 = $i$f$flatMap;
            if ($access.getBlocked().contains(p)) {
                JsonElementBuildersKt.put(builder$iv, "blocked", true);
            }
            if ($access.getShareAllowed().contains(p)) {
                JsonElementBuildersKt.put(builder$iv, "screenShareAllowed", true);
            }
            List listListOf = CollectionsKt.listOf(builder$iv.build());
            Iterable iterableEmptyList = (List) $copies.get(p);
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = iterableEmptyList;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AppCopy c = (AppCopy) item$iv$iv;
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv2, "package", p);
                JsonElementBuildersKt.put(builder$iv2, str, c.label(l));
                JsonElementBuildersKt.put(builder$iv2, "user", Integer.valueOf(c.getUserId()));
                destination$iv$iv2.add(builder$iv2.build());
                it = it;
                $i$f$flatMapTo = $i$f$flatMapTo;
                str = str;
            }
            CollectionsKt.addAll(destination$iv$iv, CollectionsKt.plus(listListOf, (List) destination$iv$iv2));
            list$iv$iv = $this$flatMap$iv;
            $i$f$flatMap = $i$f$flatMap2;
            $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv;
        }
        $this$ok.put("apps", new JsonArray((List) destination$iv$iv));
        return Unit.INSTANCE;
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String p;
        String it;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("apps");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            Iterable $this$forEach$iv = (Iterable) jsonArray;
            for (Object element$iv : $this$forEach$iv) {
                JsonObject jsonObject = (JsonElement) element$iv;
                JsonObject o2 = jsonObject instanceof JsonObject ? jsonObject : null;
                if (o2 != null && !((Map) o2).containsKey("user")) {
                    Object obj2 = o2.get("package");
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive != null && (p = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                        Object obj3 = o2.get("label");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                            log.getAppLabels().put(p, it);
                        }
                    }
                }
            }
        }
        return CollectionsKt.emptyList();
    }
}
