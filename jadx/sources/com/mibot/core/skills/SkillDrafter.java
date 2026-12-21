package com.mibot.core.skills;

import androidx.autofill.HintConstants;
import com.mibot.core.knowledge.FrontMatter;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.GuideCatalogKt;
import com.mibot.core.knowledge.GuideInfo;
import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import com.mibot.core.verify.AnswerSource;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/skills/SkillDrafter;", "", "model", "Lcom/mibot/core/model/ChatModel;", "<init>", "(Lcom/mibot/core/model/ChatModel;)V", "draft", "Lcom/mibot/core/skills/DraftResult;", "input", "Lcom/mibot/core/skills/DraftInput;", "existing", "Lcom/mibot/core/skills/PersonalSkills;", "catalog", "Lcom/mibot/core/knowledge/GuideCatalog;", "(Lcom/mibot/core/skills/DraftInput;Lcom/mibot/core/skills/PersonalSkills;Lcom/mibot/core/knowledge/GuideCatalog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "existingSkills", "", "typedTexts", "", "events", "Lcom/mibot/core/record/RunEvent;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "catalogDigits", "", "request", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillDrafter {
    public static final int MAX_CHARS = 4000;
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> SECTIONS = CollectionsKt.listOf((Object[]) new String[]{"入口", "步骤", "容易出错的地方", "怎样算办成", "什么时候停下交给用户"});
    private static final Regex TOOL_MENTION = new Regex("`([a-z][a-z0-9_]*)`");
    private static final Regex SCRIPT_PATH = new Regex("[A-Za-z0-9_./-]*scripts/[A-Za-z0-9_./-]+\\.(?:py|mjs|js|sh)(?![A-Za-z0-9_])");
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.skills.SkillDrafter$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SkillDrafter.PROMPT_delegate$lambda$23();
        }
    });

    /* JADX INFO: renamed from: com.mibot.core.skills.SkillDrafter$draft$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.skills.SkillDrafter", f = "SkillDrafter.kt", i = {0, 0, 0, 0, 0}, l = {195}, m = "draft", n = {"input", "existing", "catalog", "literals", "keepDigits"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillDrafter.this.draft(null, null, null, this);
        }
    }

    public SkillDrafter(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02a3, code lost:
    
        if (r6 != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object draft(DraftInput draftInput, PersonalSkills personalSkills, GuideCatalog guideCatalog, Continuation<? super DraftResult> continuation) {
        AnonymousClass1 anonymousClass1;
        PersonalSkills existing;
        DraftInput input;
        GuideCatalog catalog;
        boolean z;
        Object objComplete;
        Set<String> set;
        Set<String> set2;
        String it;
        Map.Entry entry;
        String strFingerprint;
        String it2;
        PersonalSkill personalSkill;
        String name;
        boolean z2;
        boolean z3;
        Object element$iv;
        Map.Entry it3;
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
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    existing = personalSkills;
                    input = draftInput;
                    catalog = guideCatalog;
                    Set<String> setPlus = SetsKt.plus((Set) SkillRedactor.INSTANCE.literals(input.getGoal(), CollectionsKt.emptyList()), (Iterable) SkillRedactor.INSTANCE.textLiterals(typedTexts(input.getEvents(), input.getTools())));
                    Set<String> setCatalogDigits = catalogDigits(catalog);
                    String request = SkillRedactor.INSTANCE.scrubNumbers(SkillRedactor.INSTANCE.redact(request(input), setPlus), setCatalogDigits) + StringUtils.LF + existingSkills(existing);
                    ChatModel chatModel = this.model;
                    String prompt = INSTANCE.getPROMPT();
                    List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request)), Author.Mika));
                    List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                    anonymousClass2.L$0 = input;
                    anonymousClass2.L$1 = existing;
                    anonymousClass2.L$2 = catalog;
                    anonymousClass2.L$3 = setPlus;
                    anonymousClass2.L$4 = setCatalogDigits;
                    z = true;
                    anonymousClass2.label = 1;
                    objComplete = chatModel.complete(prompt, listListOf, listEmptyList, anonymousClass2);
                    if (objComplete == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set = setPlus;
                    set2 = setCatalogDigits;
                    break;
                    break;
                case 1:
                    set2 = (Set) anonymousClass2.L$4;
                    set = (Set) anonymousClass2.L$3;
                    catalog = (GuideCatalog) anonymousClass2.L$2;
                    existing = (PersonalSkills) anonymousClass2.L$1;
                    input = (DraftInput) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objComplete = $result;
                    z = true;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ModelReply reply = (ModelReply) objComplete;
            SkillRedactor skillRedactor = SkillRedactor.INSTANCE;
            Companion companion = INSTANCE;
            Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (element$iv$iv instanceof Part.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            String redacted = skillRedactor.redact(companion.stripFence(CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.skills.SkillDrafter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkillDrafter.draft$lambda$0((Part.Text) obj);
                }
            }, 30, null)), set);
            if (SensitiveFilter.INSTANCE.hit(redacted) != null) {
                return new DraftResult.Dropped("sensitive");
            }
            Object obj = FrontMatter.INSTANCE.parse(redacted).getFirst().get("updates");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (it = StringsKt.trim((CharSequence) str).toString()) == null) {
                it = null;
            } else if (!(it.length() > 0 ? z : false)) {
                it = null;
            }
            String md = PersonalSkills.INSTANCE.withoutField(SkillRedactor.INSTANCE.scrubNumbers(redacted, set2), "updates");
            String it4 = INSTANCE.validate(md, input.getToolNames(), ToolIndex.nameOf$default(input.getTools(), Verb.RunBundledScript, null, 2, null), catalog.runnableScripts());
            if (it4 != null) {
                return new DraftResult.Dropped(it4);
            }
            Object obj2 = FrontMatter.INSTANCE.parse(md).getFirst().get(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String name2 = (String) obj2;
            if (it != null) {
                String u = it;
                Iterable $this$firstOrNull$iv = existing.drafts().entrySet();
                Iterator it5 = $this$firstOrNull$iv.iterator();
                do {
                    if (it5.hasNext()) {
                        element$iv = it5.next();
                        it3 = (Map.Entry) element$iv;
                    } else {
                        element$iv = null;
                    }
                    entry = (Map.Entry) element$iv;
                } while (!Intrinsics.areEqual(((PersonalSkill) it3.getValue()).getName(), u));
                entry = (Map.Entry) element$iv;
            } else {
                entry = null;
            }
            Map.Entry pending = entry;
            if (pending != null) {
                it = ((PersonalSkill) pending.getValue()).getReplacesDraftOf();
            } else if (it == null) {
                it = null;
            } else if (!(existing.get(it) != null)) {
                it = null;
            }
            if (pending == null && it == null) {
                if (existing.get(name2) == null) {
                    Iterable $this$any$iv = existing.pending();
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it6 = $this$any$iv.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                Object element$iv2 = it6.next();
                                PersonalSkill it7 = (PersonalSkill) element$iv2;
                                if (Intrinsics.areEqual(it7.getName(), name2)) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    if (!z2) {
                        Iterable $this$any$iv2 = catalog.getItems();
                        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                            z3 = false;
                        } else {
                            Iterator it8 = $this$any$iv2.iterator();
                            while (true) {
                                if (it8.hasNext()) {
                                    Object element$iv3 = it8.next();
                                    GuideInfo it9 = (GuideInfo) element$iv3;
                                    if (Intrinsics.areEqual(it9.getName(), name2)) {
                                        z3 = true;
                                    }
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                    }
                }
                return new DraftResult.Dropped("name_taken");
            }
            if (pending != null && (personalSkill = (PersonalSkill) pending.getValue()) != null && (name = personalSkill.getName()) != null) {
                name2 = name;
            } else if (it != null) {
                name2 = it;
            }
            String strWithField = PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withName(md, name2), "learned_from", input.getRunId());
            SkillStatus skillStatus = SkillStatus.pending;
            String runId = input.getRunId();
            RunEvent runEvent = (RunEvent) CollectionsKt.lastOrNull((List) input.getEvents());
            long atMs = runEvent != null ? runEvent.getAtMs() : 0L;
            List listEmptyList2 = CollectionsKt.emptyList();
            if (it != null) {
                PersonalSkill personalSkill2 = existing.get(it);
                strFingerprint = (personalSkill2 == null || (it2 = personalSkill2.getMarkdown()) == null) ? null : PersonalSkills.INSTANCE.fingerprint(it2);
            } else {
                strFingerprint = null;
            }
            PersonalSkill skill = new PersonalSkill(name2, strWithField, skillStatus, runId, it, atMs, listEmptyList2, strFingerprint, null, 256, null);
            return new DraftResult.Draft(skill, it, pending != null ? (String) pending.getKey() : null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new DraftResult.Dropped("model_error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence draft$lambda$0(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final String existingSkills(PersonalSkills existing) {
        Iterable $this$sortedBy$iv = existing.list();
        List listSortedWith = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.skills.SkillDrafter$existingSkills$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                PersonalSkill it = (PersonalSkill) t;
                PersonalSkill it2 = (PersonalSkill) t2;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        });
        Iterable $this$sortedBy$iv2 = existing.pending();
        Iterable $this$map$iv = CollectionsKt.plus((Collection) listSortedWith, CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.mibot.core.skills.SkillDrafter$existingSkills$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                PersonalSkill it = (PersonalSkill) t;
                PersonalSkill it2 = (PersonalSkill) t2;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        }));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PersonalSkill s = (PersonalSkill) item$iv$iv;
            Map<String, Object> first = FrontMatter.INSTANCE.parse(s.getMarkdown()).getFirst();
            String name = s.getName();
            Object obj = first.get("display");
            String name2 = obj instanceof String ? (String) obj : null;
            if (name2 == null) {
                name2 = s.getName();
            }
            Object obj2 = first.get("description");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null) {
                str = "";
            }
            destination$iv$iv.add("- " + name + "(" + name2 + "):" + str);
        }
        List lines = (List) destination$iv$iv;
        return "已有的个人技能(含待用户确认的草稿):" + (lines.isEmpty() ? "无" : StringUtils.LF + CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null));
    }

    private final List<String> typedTexts(List<? extends RunEvent> events, ToolIndex tools) {
        JsonObject o;
        String str;
        String it;
        List<? extends RunEvent> $this$filterIsInstance$iv = events;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof RunEvent.ModelReply) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            if (tools.verb(((RunEvent.ModelReply) element$iv$iv2).getTool()) == Verb.TypeText) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            RunEvent.ModelReply e = (RunEvent.ModelReply) element$iv$iv$iv;
            try {
                Json.Companion companion = Json.INSTANCE;
                String argsJson = e.getArgsJson();
                if (argsJson == null) {
                    str = null;
                } else {
                    JsonElement toJsonElement = companion.parseToJsonElement(argsJson);
                    o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    JsonElement jsonElement = o != null ? (JsonElement) o.get((Object) "text") : null;
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    str = (jsonPrimitive == null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || Intrinsics.areEqual(it, "***")) ? null : it;
                }
            } catch (Exception e2) {
                o = null;
            }
            if (str != null) {
                destination$iv$iv3.add(str);
            }
        }
        return (List) destination$iv$iv3;
    }

    private final Set<String> catalogDigits(GuideCatalog catalog) {
        Iterable $this$filter$iv = catalog.getItems();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!Intrinsics.areEqual(((GuideInfo) element$iv$iv).getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$flatMap$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$flatMap$iv) {
            GuideInfo it = (GuideInfo) element$iv$iv2;
            Iterable list$iv$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{it.getName(), it.getDisplay()}), (Iterable) it.getAliases());
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        Iterable $this$flatMap$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : $this$flatMap$iv2) {
            Iterable list$iv$iv2 = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\d{2,}"), SkillRedactor.INSTANCE.norm((String) element$iv$iv3), 0, 2, null), new Function1() { // from class: com.mibot.core.skills.SkillDrafter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkillDrafter.catalogDigits$lambda$19$lambda$18((MatchResult) obj);
                }
            }));
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv2);
        }
        return CollectionsKt.toSet((List) destination$iv$iv3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String catalogDigits$lambda$19$lambda$18(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return m.getValue();
    }

    private final String request(DraftInput input) {
        StringBuilder $this$request_u24lambda_u2422 = new StringBuilder();
        int i = 0;
        $this$request_u24lambda_u2422.append("运行编号:" + input.getRunId()).append('\n');
        $this$request_u24lambda_u2422.append("目标:" + input.getGoal()).append('\n');
        $this$request_u24lambda_u2422.append("最终回答:" + input.getAnswer()).append('\n');
        if (!input.getSources().isEmpty()) {
            $this$request_u24lambda_u2422.append("回答的来源:").append('\n');
            Iterable $this$forEach$iv = input.getSources();
            for (Object element$iv : $this$forEach$iv) {
                AnswerSource s = (AnswerSource) element$iv;
                int step = s.getStep();
                String kind = s.getKind();
                String place = s.getPlace();
                String str = "";
                if (place == null) {
                    place = "";
                }
                String it = s.getTitle();
                String str2 = it != null ? "「" + it + "」" : null;
                if (str2 != null) {
                    str = str2;
                }
                $this$request_u24lambda_u2422.append("- 第 " + step + " 步 " + kind + StringUtils.SPACE + place + str).append('\n');
                i = i;
            }
        }
        $this$request_u24lambda_u2422.append("动作清单:").append('\n');
        $this$request_u24lambda_u2422.append(ActionDigest.INSTANCE.render(ActionDigest.of$default(ActionDigest.INSTANCE, input.getEvents(), input.getTools(), 0, 4, null))).append('\n');
        $this$request_u24lambda_u2422.append("可用工具:").append(CollectionsKt.joinToString$default(CollectionsKt.sorted(input.getToolNames()), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
        return $this$request_u24lambda_u2422.toString();
    }

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J8\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fR\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/skills/SkillDrafter$Companion;", "", "<init>", "()V", "stripFence", "", "text", "MAX_CHARS", "", "validate", "md", "toolNames", "", "scriptTool", "runnableScripts", "SECTIONS", "", "getSECTIONS", "()Ljava/util/List;", "TOOL_MENTION", "Lkotlin/text/Regex;", "SCRIPT_PATH", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String stripFence(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String t = StringsKt.trim((CharSequence) text).toString();
            return !StringsKt.startsWith$default(t, "```", false, 2, (Object) null) ? t : StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.substringAfter$default(t, '\n', (String) null, 2, (Object) null), (CharSequence) "```")).toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String validate$default(Companion companion, String str, Set set, String str2, Set set2, int i, Object obj) {
            if ((i & 8) != 0) {
                set2 = SetsKt.emptySet();
            }
            return companion.validate(str, set, str2, set2);
        }

        public final String validate(String md, Set<String> toolNames, String scriptTool, Set<String> runnableScripts) {
            boolean z;
            List headings;
            Iterable $this$any$iv;
            int $i$f$any;
            Iterator it;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(md, "md");
            Intrinsics.checkNotNullParameter(toolNames, "toolNames");
            Intrinsics.checkNotNullParameter(runnableScripts, "runnableScripts");
            Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(md);
            Map<String, Object> mapComponent1 = pair.component1();
            String body = pair.component2();
            Object obj = mapComponent1.get(HintConstants.AUTOFILL_HINT_NAME);
            String name = obj instanceof String ? (String) obj : null;
            if (name != null && PersonalSkills.INSTANCE.getNAME().matches(name)) {
                Object obj2 = mapComponent1.get("description");
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null || StringsKt.isBlank(str)) {
                    return "missing_description";
                }
                Iterable $this$filter$iv = StringsKt.lines(body);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it2 = (String) element$iv$iv;
                    String body2 = body;
                    Map<String, Object> map = mapComponent1;
                    String name2 = name;
                    if (StringsKt.startsWith$default(it2, "## ", false, 2, (Object) null)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    body = body2;
                    mapComponent1 = map;
                    name = name2;
                }
                List headings2 = (List) destination$iv$iv;
                Iterable $this$any$iv2 = getSECTIONS();
                int $i$f$any2 = 0;
                if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it3.next();
                        String s = (String) element$iv;
                        List $this$none$iv = headings2;
                        if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                            headings = headings2;
                            $this$any$iv = $this$any$iv2;
                            $i$f$any = $i$f$any2;
                            it = it3;
                            z2 = true;
                        } else {
                            Iterator it4 = $this$none$iv.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    headings = headings2;
                                    $this$any$iv = $this$any$iv2;
                                    $i$f$any = $i$f$any2;
                                    it = it3;
                                    z2 = true;
                                    break;
                                }
                                Object element$iv2 = it4.next();
                                headings = headings2;
                                String it5 = (String) element$iv2;
                                $this$any$iv = $this$any$iv2;
                                $i$f$any = $i$f$any2;
                                it = it3;
                                if (StringsKt.startsWith$default(StringsKt.trim((CharSequence) StringsKt.removePrefix(it5, (CharSequence) "## ")).toString(), s, false, 2, (Object) null)) {
                                    z2 = false;
                                    break;
                                }
                                headings2 = headings;
                                $this$any$iv2 = $this$any$iv;
                                $i$f$any2 = $i$f$any;
                                it3 = it;
                            }
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        headings2 = headings;
                        $this$any$iv2 = $this$any$iv;
                        $i$f$any2 = $i$f$any;
                        it3 = it;
                    }
                }
                if (z) {
                    return "missing_section";
                }
                if (md.length() > 4000) {
                    return "too_long";
                }
                Iterator it6 = Regex.findAll$default(SkillDrafter.TOOL_MENTION, md, 0, 2, null).iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv3 = it6.next();
                    MatchResult it7 = (MatchResult) element$iv3;
                    if (!toolNames.contains(it7.getGroupValues().get(1))) {
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    return "unknown_tool";
                }
                if (scriptTool != null) {
                    Iterator it8 = Regex.findAll$default(SkillDrafter.TOOL_MENTION, md, 0, 2, null).iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            z4 = true;
                            z5 = false;
                            break;
                        }
                        Object element$iv4 = it8.next();
                        MatchResult it9 = (MatchResult) element$iv4;
                        z4 = true;
                        if (Intrinsics.areEqual(it9.getGroupValues().get(1), scriptTool)) {
                            z5 = true;
                            break;
                        }
                    }
                    if (z5) {
                        List scripts = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(SkillDrafter.SCRIPT_PATH, md, 0, 2, null), new Function1() { // from class: com.mibot.core.skills.SkillDrafter$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return SkillDrafter.Companion.validate$lambda$5((MatchResult) obj3);
                            }
                        }));
                        if (scripts.isEmpty()) {
                            return "unrunnable_script";
                        }
                        List $this$all$iv = scripts;
                        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                            Iterator it10 = $this$all$iv.iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    z6 = z4;
                                    break;
                                }
                                Object element$iv5 = it10.next();
                                String p0 = (String) element$iv5;
                                if (!validate$runnable(runnableScripts, p0)) {
                                    z6 = false;
                                    break;
                                }
                            }
                        } else {
                            z6 = z4;
                        }
                        if (!z6) {
                            return "unrunnable_script";
                        }
                    }
                }
                if (SensitiveFilter.INSTANCE.hit(md) != null) {
                    return "sensitive";
                }
                return null;
            }
            return "invalid_name";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String validate$lambda$5(MatchResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        private static final boolean validate$runnable(Set<String> set, String path) {
            Set<String> $this$any$iv = set;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (Intrinsics.areEqual(it, path) || StringsKt.endsWith$default(it, new StringBuilder().append("/").append(path).toString(), false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }

        public final List<String> getSECTIONS() {
            return SkillDrafter.SECTIONS;
        }

        public final String getPROMPT() {
            return (String) SkillDrafter.PROMPT$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$23() {
        return Prompts.INSTANCE.role("skill_draft");
    }
}
