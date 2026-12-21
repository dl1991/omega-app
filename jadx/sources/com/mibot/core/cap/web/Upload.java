package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.workspace.WorkspacePathCheck;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Upload.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\tH\u0002J\"\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/mibot/core/cap/web/Upload;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "logged", "", "getLogged", "()Z", "wideTarget", "getWideTarget", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workspaceShaped", "p", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Upload implements WebTool {
    private static final ToolDef def;
    public static final Upload INSTANCE = new Upload();
    private static final Verb verb = Verb.Upload;
    private static final String label = "上传文件";
    private static final Risk risk = Risk.External;
    private static final GateTarget gateTarget = GateTarget.FileControl;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: compiled from: Upload.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkspacePathCheck.values().length];
            try {
                iArr[WorkspacePathCheck.Outside.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[WorkspacePathCheck.NotFound.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[WorkspacePathCheck.Ok.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Upload$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Upload.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Upload", f = "Upload.kt", i = {}, l = {65}, m = "execute", n = {}, s = {})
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
            return Upload.this.execute(null, null, (Continuation) this);
        }
    }

    private Upload() {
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

    public boolean getReportsEffect() {
        return WebTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return WebTool.DefaultImpls.getShowsScreenAfter(this);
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

    static {
        String olVar = Prompts.INSTANCE.tool("web_upload", new Pair[]{TuplesKt.to("max_files", 10), TuplesKt.to("workspace", WebLimitsKt.WORKSPACE_PREFIX)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "description", "1-10 workspace paths, e.g. /workspace/inbox/photo.jpg.");
        JsonElementBuildersKt.put(builder$iv, "minItems", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxItems", (Number) 10);
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "string");
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("web_upload", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", ToolDefKt.str$default("ref of the file control from the latest web_observe/web_list_elements.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of that web_observe/web_list_elements result.", (List) null, 2, (Object) null)), TuplesKt.to("paths", builder$iv.build())}), CollectionsKt.listOf(new String[]{"ref", "snapshotId", "paths"}));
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

    public GateTarget getGateTarget() {
        return gateTarget;
    }

    public boolean getLogged() {
        return logged;
    }

    public boolean getWideTarget() {
        return wideTarget;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x0154  */
    /* JADX WARN: Code duplicated, block: B:52:0x0160  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01da  */
    /* JADX WARN: Code duplicated, block: B:77:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:3: B:48:0x014e->B:80:?, LOOP_END, SYNTHETIC] */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError, NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Object element$iv;
        ScreenSnapshot screenSnapshot;
        UiElement uiElement;
        UiElement target;
        Function1<String, WorkspacePathCheck> workspacePath;
        Object objUpload;
        ToolContext toolContext;
        WorkspacePathCheck check;
        Iterable elements;
        Object element$iv2;
        UiElement it;
        ScreenSnapshot it2;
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
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result);
                Pair ref = Args.ref$default(a, false, 1, (Object) null);
                Intrinsics.checkNotNull(ref);
                Iterable iterableStrList$default = Args.strList$default(a, "paths", 1, 10, 0, 8, (Object) null);
                Intrinsics.checkNotNull(iterableStrList$default);
                Iterable $this$map$iv = iterableStrList$default;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String p0 = (String) item$iv$iv;
                    destination$iv$iv.add(StringsKt.trim(p0).toString());
                }
                List<String> paths = (List) destination$iv$iv;
                List $this$lastOrNull$iv = ScreenContextKt.getSession(ctx).getRecentSnapshots();
                ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it2 = (ScreenSnapshot) element$iv;
                    } else {
                        element$iv = null;
                    }
                    screenSnapshot = (ScreenSnapshot) element$iv;
                    if (screenSnapshot != null || (elements = screenSnapshot.getElements()) == null) {
                        uiElement = null;
                    } else {
                        Iterable $this$firstOrNull$iv = elements;
                        Iterator it3 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it3.hasNext()) {
                                element$iv2 = it3.next();
                                it = (UiElement) element$iv2;
                            } else {
                                element$iv2 = null;
                            }
                            uiElement = (UiElement) element$iv2;
                        } while (!Intrinsics.areEqual(it.getRef(), ref.getFirst()));
                        uiElement = (UiElement) element$iv2;
                    }
                    target = uiElement;
                    if (target == null && !Intrinsics.areEqual(target.getRole(), "file")) {
                        throw new ArgError("ref", ref.getFirst() + " is a " + target.getRole() + ", not a file control; pass the ref of the file input (role file)");
                    }
                    workspacePath = WebCapabilityKt.getWorkspacePath(ctx);
                    if (workspacePath == null) {
                        workspacePath = new Function1() { // from class: com.mibot.core.cap.web.Upload$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return Upload.execute$lambda$4((String) obj);
                            }
                        };
                    }
                    for (String p : paths) {
                        if (workspaceShaped(p)) {
                            check = (WorkspacePathCheck) workspacePath.invoke(p);
                        } else {
                            check = WorkspacePathCheck.Outside;
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[check.ordinal()]) {
                            case 1:
                                return ToolResultsKt.fail$default("path_outside_workspace", Feedback.INSTANCE.format("upload.outside", new Pair[]{TuplesKt.to("path", p), TuplesKt.to("workspace", WebLimitsKt.WORKSPACE_PREFIX)}), false, 4, (Object) null);
                            case 2:
                                return ToolResultsKt.fail$default("file_not_found", Feedback.INSTANCE.format("upload.not_found", new Pair[]{TuplesKt.to("path", p)}), false, 4, (Object) null);
                            case 3:
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                    WebPort web = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web);
                    String str = (String) ref.getFirst();
                    String str2 = (String) ref.getSecond();
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.label = 1;
                    objUpload = web.upload(str, str2, paths, anonymousClass1);
                    if (objUpload == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext = ctx;
                    break;
                } while (!Intrinsics.areEqual(it2.getSnapshotId(), ref.getSecond()));
                screenSnapshot = (ScreenSnapshot) element$iv;
                if (screenSnapshot != null) {
                    uiElement = null;
                } else {
                    uiElement = null;
                }
                target = uiElement;
                if (target == null) {
                }
                workspacePath = WebCapabilityKt.getWorkspacePath(ctx);
                if (workspacePath == null) {
                    workspacePath = new Function1() { // from class: com.mibot.core.cap.web.Upload$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return Upload.execute$lambda$4((String) obj);
                        }
                    };
                }
                while (r9.hasNext()) {
                    if (workspaceShaped(p)) {
                        check = WorkspacePathCheck.Outside;
                    } else {
                        check = (WorkspacePathCheck) workspacePath.invoke(p);
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[check.ordinal()]) {
                        case 1:
                            return ToolResultsKt.fail$default("path_outside_workspace", Feedback.INSTANCE.format("upload.outside", new Pair[]{TuplesKt.to("path", p), TuplesKt.to("workspace", WebLimitsKt.WORKSPACE_PREFIX)}), false, 4, (Object) null);
                        case 2:
                            return ToolResultsKt.fail$default("file_not_found", Feedback.INSTANCE.format("upload.not_found", new Pair[]{TuplesKt.to("path", p)}), false, 4, (Object) null);
                        case 3:
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                WebPort web2 = WebCapabilityKt.getWeb(ctx);
                Intrinsics.checkNotNull(web2);
                String str3 = (String) ref.getFirst();
                String str4 = (String) ref.getSecond();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.label = 1;
                objUpload = web2.upload(str3, str4, paths, anonymousClass1);
                if (objUpload == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = ctx;
                break;
                break;
            case 1:
                toolContext = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objUpload = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ScreenContextKt.action(toolContext, (ActionResult) objUpload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspacePathCheck execute$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkspacePathCheck.Outside;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    private final boolean workspaceShaped(String p) {
        boolean z;
        if (!StringsKt.startsWith$default(p, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null) || StringsKt.contains$default(p, "//", false, 2, (Object) null)) {
            return false;
        }
        Iterable $this$none$iv = StringsKt.split$default(StringsKt.removePrefix(p, WebLimitsKt.WORKSPACE_PREFIX), new char[]{'/'}, false, 0, 6, (Object) null);
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(it, ".") || Intrinsics.areEqual(it, "..")) {
                z = true;
            } else if (it.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logTarget$lambda$6(JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JsonPrimitive jsonPrimitive = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        return contentOrNull;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj = o.get("paths");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            return CollectionsKt.joinToString$default((Iterable) jsonArray, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.Upload$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return Upload.logTarget$lambda$6((JsonElement) obj2);
                }
            }, 30, (Object) null);
        }
        return null;
    }
}
