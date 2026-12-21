package com.mibot.core.general;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.GuideCatalogKt;
import com.mibot.core.knowledge.GuideInfo;
import com.mibot.core.knowledge.GuideView;
import com.mibot.core.knowledge.ScriptState;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.skills.PersonalSkill;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: LookupTools.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a0\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0000\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002\u001a,\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0082@¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {SearchIntents.EXTRA_QUERY, "Lkotlinx/serialization/json/JsonObject;", "description", "", "FILE_PATH", "matches", "Lcom/mibot/core/tool/ToolExecution;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "kind", "among", "", "read", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LookupToolsKt {
    private static final JsonObject FILE_PATH = ToolDefKt.str$default("Optional relative path of an attachment listed in files, e.g. references/stations.md.", null, 2, null);

    /* JADX INFO: renamed from: com.mibot.core.general.LookupToolsKt$read$1, reason: invalid class name */
    /* JADX INFO: compiled from: LookupTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.LookupToolsKt", f = "LookupTools.kt", i = {0, 0, 0, 0, 0, 0}, l = {122}, m = "read", n = {"ctx", "among", HintConstants.AUTOFILL_HINT_NAME, "file", "catalog", "runner"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LookupToolsKt.read(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject query(String description) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(builder$iv, "description", description);
        JsonElementBuildersKt.put(builder$iv, "minLength", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxLength", (Number) 200);
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution matches(ToolContext ctx, String query, String kind, Set<String> set) {
        GuideCatalog skills = ctx.getConfig().getSkills();
        Intrinsics.checkNotNull(skills);
        final List found = GuideCatalog.find$default(skills, query, kind, 0, 0, set, 12, null);
        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.LookupToolsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LookupToolsKt.matches$lambda$3(found, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit matches$lambda$3(List $found, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        List $this$map$iv = $found;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            GuideInfo it = (GuideInfo) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, it.getName());
            JsonElementBuildersKt.put(builder$iv, "display", it.getDisplay());
            JsonElementBuildersKt.put(builder$iv, "kind", it.getKind());
            JsonElementBuildersKt.put(builder$iv, "description", it.getDescription());
            destination$iv$iv.add(builder$iv.build());
        }
        ok.put("matches", new JsonArray((List) destination$iv$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object read(Args a, ToolContext toolContext, Set<String> set, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Set<String> set2;
        final ToolContext ctx;
        String name;
        String file;
        GuideCatalog catalog;
        BundledScripts runner;
        boolean ready;
        Object yVar;
        BundledScripts runner2;
        boolean z;
        final GuideView v;
        String strScriptSource;
        final String dir;
        final List<ScriptState> listEmptyList;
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
                set2 = set;
                ctx = toolContext;
                String strStr$default = Args.str$default(a, HintConstants.AUTOFILL_HINT_NAME, 0, 200, 2, null);
                Intrinsics.checkNotNull(strStr$default);
                name = strStr$default;
                file = Args.str$default(a, "file_path", 0, 500, 2, null);
                catalog = ctx.getConfig().getSkills();
                Intrinsics.checkNotNull(catalog);
                runner = ctx.getScripts();
                if (runner != null) {
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = set2;
                    anonymousClass1.L$2 = name;
                    anonymousClass1.L$3 = file;
                    anonymousClass1.L$4 = catalog;
                    anonymousClass1.L$5 = runner;
                    anonymousClass1.label = 1;
                    yVar = runner.ready(anonymousClass1);
                    if (yVar == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    runner2 = runner;
                    if (((Boolean) yVar).booleanValue()) {
                        runner = runner2;
                        ready = true;
                    } else {
                        runner = runner2;
                        ready = false;
                    }
                } else {
                    ready = false;
                }
                if (runner == null && runner.offered()) {
                    z = true;
                } else {
                    z = false;
                }
                v = catalog.view(name, file, GuideCatalogKt.toolsNote(z), set2);
                if (v instanceof GuideView.Failed) {
                    return ToolResultsKt.fail$default(((GuideView.Failed) v).getError(), ((GuideView.Failed) v).getMessage(), false, 4, null);
                }
                if (v instanceof GuideView.Found) {
                    throw new NoWhenBranchMatchedException();
                }
                if (Intrinsics.areEqual(((GuideView.Found) v).getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                    strScriptSource = "";
                } else {
                    strScriptSource = catalog.scriptSource(((GuideView.Found) v).getInfo());
                }
                dir = strScriptSource;
                if (ready) {
                    if (dir.length() > 0) {
                        Intrinsics.checkNotNull(runner);
                        listEmptyList = runner.scripts(dir);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.LookupToolsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LookupToolsKt.read$lambda$8(v, ctx, listEmptyList, dir, (JsonObjectBuilder) obj);
                    }
                });
            case 1:
                runner2 = (BundledScripts) anonymousClass1.L$5;
                catalog = (GuideCatalog) anonymousClass1.L$4;
                file = (String) anonymousClass1.L$3;
                name = (String) anonymousClass1.L$2;
                set2 = (Set) anonymousClass1.L$1;
                ctx = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                yVar = $result;
                if (((Boolean) yVar).booleanValue()) {
                    runner = runner2;
                    ready = true;
                } else {
                    runner = runner2;
                    ready = false;
                }
                if (runner == null) {
                    z = false;
                } else {
                    z = false;
                }
                v = catalog.view(name, file, GuideCatalogKt.toolsNote(z), set2);
                if (v instanceof GuideView.Failed) {
                    return ToolResultsKt.fail$default(((GuideView.Failed) v).getError(), ((GuideView.Failed) v).getMessage(), false, 4, null);
                }
                if (v instanceof GuideView.Found) {
                    throw new NoWhenBranchMatchedException();
                }
                if (Intrinsics.areEqual(((GuideView.Found) v).getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                    strScriptSource = "";
                } else {
                    strScriptSource = catalog.scriptSource(((GuideView.Found) v).getInfo());
                }
                dir = strScriptSource;
                if (ready) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    if (dir.length() > 0) {
                        Intrinsics.checkNotNull(runner);
                        listEmptyList = runner.scripts(dir);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.LookupToolsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LookupToolsKt.read$lambda$8(v, ctx, listEmptyList, dir, (JsonObjectBuilder) obj);
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$8(GuideView $v, ToolContext $ctx, List $scripts, String $dir, JsonObjectBuilder ok) {
        PersonalSkills personalSkills;
        PersonalSkill it;
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, HintConstants.AUTOFILL_HINT_NAME, ((GuideView.Found) $v).getInfo().getName());
        JsonElementBuildersKt.put(ok, "kind", ((GuideView.Found) $v).getInfo().getKind());
        String str = "file";
        JsonElementBuildersKt.put(ok, "file", ((GuideView.Found) $v).getFile());
        JsonElementBuildersKt.put(ok, "content", ((GuideView.Found) $v).getContent());
        JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(((GuideView.Found) $v).getTruncated()));
        Iterable $this$map$iv = ((GuideView.Found) $v).getInfo().getFiles();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
        }
        ok.put("files", new JsonArray((List) destination$iv$iv));
        if (Intrinsics.areEqual(((GuideView.Found) $v).getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND) && Intrinsics.areEqual(((GuideView.Found) $v).getFile(), CollectionsKt.firstOrNull((List) ((GuideView.Found) $v).getInfo().getFiles())) && (personalSkills = $ctx.getConfig().getPersonalSkills()) != null && (it = personalSkills.get(((GuideView.Found) $v).getInfo().getName())) != null) {
            JsonElementBuildersKt.put(ok, "version", PersonalSkills.INSTANCE.version(it.getMarkdown()));
        }
        if (!$scripts.isEmpty()) {
            JsonElementBuildersKt.put(ok, "scriptSource", $dir);
            List $this$map$iv2 = $scripts;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ScriptState e = (ScriptState) item$iv$iv2;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                Iterable $this$map$iv3 = $this$map$iv2;
                JsonElementBuildersKt.put(builder$iv, str, e.getFile());
                String str2 = str;
                JsonElementBuildersKt.put(builder$iv, "runnable", Boolean.valueOf(e.getRunnable()));
                String it2 = e.getReason();
                if (it2 != null) {
                    JsonElementBuildersKt.put(builder$iv, HelperHandoff.KEY_REASON, it2);
                }
                destination$iv$iv2.add(builder$iv.build());
                $this$map$iv2 = $this$map$iv3;
                str = str2;
            }
            ok.put("scripts", new JsonArray((List) destination$iv$iv2));
        }
        return Unit.INSTANCE;
    }
}
