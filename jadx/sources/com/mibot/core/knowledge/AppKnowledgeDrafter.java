package com.mibot.core.knowledge;

import com.mibot.core.agent.FailKind;
import com.mibot.core.agent.LearnGate;
import com.mibot.core.agent.RunOutcome;
import com.mibot.core.agent.TaskState;
import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.RunEvent;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.skills.ActionDigest;
import com.mibot.core.skills.ActionLine;
import com.mibot.core.skills.Eligibility;
import com.mibot.core.skills.SkillDrafter;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeDrafter;", "", "model", "Lcom/mibot/core/model/ChatModel;", "<init>", "(Lcom/mibot/core/model/ChatModel;)V", "draft", "Lcom/mibot/core/knowledge/AppKnowledgeDraft;", "run", "Lcom/mibot/core/knowledge/AppRunInput;", KnowledgeIndex.APP, "Lcom/mibot/core/knowledge/KnowledgeEntry;", "builtIn", "", "current", "id", "atMs", "", "(Lcom/mibot/core/knowledge/AppRunInput;Lcom/mibot/core/knowledge/KnowledgeEntry;Ljava/lang/String;Lcom/mibot/core/knowledge/AppKnowledgeDraft;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class AppKnowledgeDrafter {
    public static final int BUMPY_BACKS = 2;
    public static final int BUMPY_MISSES = 2;
    public static final int MAX_CHARS = 1500;
    public static final int MAX_FACTS = 12;
    public static final int MIN_DONE_ACTIONS = 5;
    public static final int MIN_LESSON_ACTIONS = 3;
    public static final String NOTHING = "NONE";
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda0
        public final Object invoke() {
            return AppKnowledgeDrafter.PROMPT_delegate$lambda$6();
        }
    });
    private static final Lazy<String> INPUT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda1
        public final Object invoke() {
            return AppKnowledgeDrafter.INPUT_delegate$lambda$7();
        }
    });
    private static final Regex TOOL_MENTION = new Regex("`([a-z][a-z0-9_]*)`");

    /* JADX INFO: renamed from: com.mibot.core.knowledge.AppKnowledgeDrafter$draft$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.knowledge.AppKnowledgeDrafter", f = "AppKnowledgeLearning.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {128}, m = "draft", n = {"run", KnowledgeIndex.APP, "current", "id", "kind", "existing", "atMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppKnowledgeDrafter.this.draft(null, null, null, null, null, 0L, (Continuation) this);
        }
    }

    public AppKnowledgeDrafter(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f2  */
    public final Object draft(AppRunInput appRunInput, KnowledgeEntry knowledgeEntry, String str, AppKnowledgeDraft appKnowledgeDraft, String id, long atMs, Continuation<? super AppKnowledgeDraft> continuation) {
        AnonymousClass1 anonymousClass1;
        KnowledgeEntry app;
        AppKnowledgeDraft current;
        AppRunInput run;
        boolean z;
        String reason;
        String str2;
        Object objComplete;
        AppRunKind kind;
        String existing;
        String id2;
        long atMs2;
        Collection destination$iv$iv;
        String raw;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                app = knowledgeEntry;
                current = appKnowledgeDraft;
                run = appRunInput;
                String builtIn = str;
                if (app.getSurface() == Surface.Android && !app.getPackages().isEmpty() && Eligibility.INSTANCE.interrupted(run.getEvents()) == null) {
                    Iterable $this$any$iv = run.getEvents();
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        z = false;
                    } else {
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = (RunEvent) it.next();
                                if ((element$iv instanceof RunEvent.Replay) && ((RunEvent.Replay) element$iv).getMatched()) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        return null;
                    }
                    Iterable $this$filterTo$iv$iv = ActionDigest.of$default(ActionDigest.INSTANCE, run.getEvents(), run.getTools(), 0, 4, (Object) null);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        ActionLine it2 = (ActionLine) element$iv$iv;
                        Object $result2 = $result;
                        if (CollectionsKt.contains(app.getPackages(), it2.getWhere())) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                        $result = $result2;
                    }
                    List lines = (List) destination$iv$iv2;
                    AppRunKind kind2 = INSTANCE.kind(run.getEnd(), run.getOutcome(), lines, run.getTools());
                    if (kind2 == null) {
                        return null;
                    }
                    if (kind2 == AppRunKind.Done) {
                        if ((current != null ? current.getStage() : null) == AppKnowledgeStage.Verified) {
                            return null;
                        }
                    }
                    TaskState.Succeeded end = run.getEnd();
                    if (end instanceof TaskState.Succeeded) {
                        reason = end.getAnswer();
                    } else {
                        if (!(end instanceof TaskState.Failed)) {
                            return null;
                        }
                        reason = ((TaskState.Failed) end).getReason();
                    }
                    String said = reason;
                    String existing2 = current != null ? INSTANCE.facts(current.getMarkdown()) : null;
                    Prompts prompts = Prompts.INSTANCE;
                    String input = INSTANCE.getINPUT();
                    str2 = "";
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to(KnowledgeIndex.APP, app.getDisplay() + " (" + CollectionsKt.joinToString$default(app.getPackages(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")");
                    pairArr[1] = TuplesKt.to("outcome", kind2.getWire());
                    pairArr[2] = TuplesKt.to("goal", run.getGoal());
                    pairArr[3] = TuplesKt.to("said", said);
                    if (builtIn == null) {
                        builtIn = str2;
                    }
                    pairArr[4] = TuplesKt.to("built_in", builtIn);
                    pairArr[5] = TuplesKt.to("current", existing2 == null ? str2 : existing2);
                    pairArr[6] = TuplesKt.to("actions", ActionDigest.INSTANCE.render(lines));
                    String request = prompts.fill(input, MapsKt.mapOf(pairArr));
                    try {
                        ChatModel chatModel = this.model;
                        String prompt = INSTANCE.getPROMPT();
                        List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request)), Author.Mika));
                        List listEmptyList = CollectionsKt.emptyList();
                        anonymousClass2.L$0 = run;
                        anonymousClass2.L$1 = app;
                        anonymousClass2.L$2 = current;
                        anonymousClass2.L$3 = id;
                        anonymousClass2.L$4 = kind2;
                        anonymousClass2.L$5 = existing2;
                        anonymousClass2.J$0 = atMs;
                        anonymousClass2.label = 1;
                        objComplete = chatModel.complete(prompt, listListOf, listEmptyList, anonymousClass2);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        kind = kind2;
                        existing = existing2;
                        id2 = id;
                        atMs2 = atMs;
                        ModelReply reply = (ModelReply) objComplete;
                        SkillDrafter.Companion companion = SkillDrafter.Companion;
                        Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterIsInstanceTo$iv$iv) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        raw = companion.stripFence(CollectionsKt.joinToString$default((List) destination$iv$iv, str2, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return AppKnowledgeDrafter.draft$lambda$3((Part.Text) obj);
                            }
                        }, 30, (Object) null));
                        if (raw.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2 || StringsKt.equals(raw, NOTHING, true) || !INSTANCE.valid(raw, run.getTools())) {
                            return null;
                        }
                        Iterable $this$map$iv = StringsKt.lines(raw);
                        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String it3 = (String) item$iv$iv;
                            destination$iv$iv3.add(StringsKt.trim(it3).toString());
                        }
                        Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv3;
                        Collection destination$iv$iv4 = new ArrayList();
                        for (Object element$iv$iv3 : $this$filterTo$iv$iv2) {
                            String it4 = (String) element$iv$iv3;
                            if (it4.length() > 0) {
                                destination$iv$iv4.add(element$iv$iv3);
                            }
                        }
                        String facts = CollectionsKt.joinToString$default((List) destination$iv$iv4, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        if (Intrinsics.areEqual(facts, existing)) {
                            return null;
                        }
                        return new AppKnowledgeDraft(id2, app.getName(), (String) CollectionsKt.first(app.getPackages()), facts, run.getRunId(), AppKnowledgeStage.Draft, atMs2, (List) null, kind != AppRunKind.Done, current != null ? current.getId() : null, app.getDisplay(), 128, (DefaultConstructorMarker) null);
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        return null;
                    }
                }
                return null;
            case RunRecordExport.FORMAT /* 1 */:
                long atMs3 = anonymousClass2.J$0;
                existing = (String) anonymousClass2.L$5;
                kind = (AppRunKind) anonymousClass2.L$4;
                String id3 = (String) anonymousClass2.L$3;
                current = (AppKnowledgeDraft) anonymousClass2.L$2;
                app = (KnowledgeEntry) anonymousClass2.L$1;
                run = (AppRunInput) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objComplete = $result;
                    str2 = "";
                    atMs2 = atMs3;
                    id2 = id3;
                    ModelReply reply2 = (ModelReply) objComplete;
                    SkillDrafter.Companion companion2 = SkillDrafter.Companion;
                    Iterable $this$filterIsInstanceTo$iv$iv2 = reply2.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r8.hasNext()) {
                        if (element$iv$iv2 instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    raw = companion2.stripFence(CollectionsKt.joinToString$default((List) destination$iv$iv, str2, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return AppKnowledgeDrafter.draft$lambda$3((Part.Text) obj);
                        }
                    }, 30, (Object) null));
                    if (raw.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return !z2 ? null : null;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    return null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence draft$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fJ.\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#J*\u0010$\u001a\b\u0012\u0004\u0012\u00020%0 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020)J\u0018\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeDrafter$Companion;", "", "<init>", "()V", "MIN_DONE_ACTIONS", "", "MIN_LESSON_ACTIONS", "BUMPY_MISSES", "BUMPY_BACKS", "MAX_FACTS", "MAX_CHARS", "NOTHING", "", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "INPUT", "getINPUT", "INPUT$delegate", "TOOL_MENTION", "Lkotlin/text/Regex;", "facts", "markdown", "kind", "Lcom/mibot/core/knowledge/AppRunKind;", "end", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/agent/RunOutcome;", "lines", "", "Lcom/mibot/core/skills/ActionLine;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "touched", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "events", "Lcom/mibot/core/record/RunEvent;", "knowledge", "Lcom/mibot/core/knowledge/KnowledgeStore;", "valid", "", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getPROMPT() {
            return (String) AppKnowledgeDrafter.PROMPT$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getINPUT() {
            return (String) AppKnowledgeDrafter.INPUT$delegate.getValue();
        }

        public final String facts(String markdown) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Iterable $this$map$iv = StringsKt.lines((CharSequence) FrontMatter.INSTANCE.parse(markdown).getSecond());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(StringsKt.trim((String) item$iv$iv).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if ((it.length() > 0) && !StringsKt.startsWith$default(it, "#", false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            return CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.knowledge.AppKnowledgeDrafter$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AppKnowledgeDrafter.Companion.facts$lambda$2((String) obj);
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence facts$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (StringsKt.startsWith$default(it, "- ", false, 2, (Object) null)) {
                return it;
            }
            return "- " + StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(it, "-"), "*")).toString();
        }

        public final AppRunKind kind(TaskState end, RunOutcome outcome, List<ActionLine> lines, ToolIndex tools) {
            int count$iv;
            int count$iv2;
            Intrinsics.checkNotNullParameter(end, "end");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(tools, "tools");
            List<ActionLine> $this$count$iv = lines;
            int i = 0;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    ActionLine it = (ActionLine) element$iv;
                    if ((it.getError() != null || Intrinsics.areEqual(it.getChanged(), false)) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int misses = count$iv;
            List<ActionLine> $this$count$iv2 = lines;
            if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
                count$iv2 = 0;
            } else {
                count$iv2 = 0;
                for (Object element$iv2 : $this$count$iv2) {
                    if ((tools.verb(((ActionLine) element$iv2).getTool()) == Verb.Back) && (count$iv2 = count$iv2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int backs = count$iv2;
            boolean bumpy = lines.size() >= 3 && (misses >= 2 || backs >= 2);
            boolean notDone = ((end instanceof TaskState.Succeeded) && (outcome == RunOutcome.Partial || outcome == RunOutcome.NotPossible)) || ((end instanceof TaskState.Failed) && (((TaskState.Failed) end).getKind() == FailKind.GaveUp || ((TaskState.Failed) end).getKind() == FailKind.StepLimit));
            if (LearnGate.INSTANCE.done(end, outcome)) {
                if (bumpy) {
                    return AppRunKind.Bumpy;
                }
                List<ActionLine> $this$count$iv3 = lines;
                if (!($this$count$iv3 instanceof Collection) || !$this$count$iv3.isEmpty()) {
                    int count$iv3 = 0;
                    for (Object element$iv3 : $this$count$iv3) {
                        if ((((ActionLine) element$iv3).getError() == null) && (count$iv3 = count$iv3 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i = count$iv3;
                }
                if (i >= 5) {
                    return AppRunKind.Done;
                }
                return null;
            }
            if (!notDone || lines.size() < 3) {
                return null;
            }
            return AppRunKind.NotDone;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[SYNTHETIC] */
        public final List<KnowledgeEntry> touched(List<? extends RunEvent> events, ToolIndex tools, KnowledgeStore knowledge) {
            Iterable $this$mapNotNull$iv;
            KnowledgeStore knowledgeStore = knowledge;
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(knowledgeStore, "knowledge");
            Iterable $this$mapNotNull$iv2 = ActionDigest.of$default(ActionDigest.INSTANCE, events, tools, 0, 4, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                ActionLine it = (ActionLine) element$iv$iv$iv;
                String where = it.getWhere();
                if (where != null) {
                    destination$iv$iv.add(where);
                }
            }
            Iterable $this$mapNotNull$iv3 = CollectionsKt.distinct((List) destination$iv$iv);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                String it2 = (String) element$iv$iv$iv2;
                KnowledgeEntry e = knowledgeStore.byPackage(it2);
                if (e != null) {
                    $this$mapNotNull$iv = $this$mapNotNull$iv3;
                    if (!(e.getSurface() == Surface.Android)) {
                    }
                    if (e != null) {
                        destination$iv$iv2.add(e);
                    }
                    knowledgeStore = knowledge;
                    $this$mapNotNull$iv3 = $this$mapNotNull$iv;
                } else {
                    $this$mapNotNull$iv = $this$mapNotNull$iv3;
                }
                e = null;
                if (e != null) {
                    destination$iv$iv2.add(e);
                }
                knowledgeStore = knowledge;
                $this$mapNotNull$iv3 = $this$mapNotNull$iv;
            }
            Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
            HashSet set$iv = new HashSet();
            ArrayList list$iv = new ArrayList();
            for (Object e$iv : $this$distinctBy$iv) {
                KnowledgeEntry it3 = (KnowledgeEntry) e$iv;
                if (set$iv.add(it3.getName())) {
                    list$iv.add(e$iv);
                }
            }
            return list$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean valid(String facts, ToolIndex tools) {
            boolean z;
            boolean z2;
            Iterable $this$filter$iv = StringsKt.lines(facts);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (!StringsKt.isBlank((String) element$iv$iv)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List lines = (List) destination$iv$iv;
            if (lines.isEmpty() || lines.size() > 12 || facts.length() > 1500) {
                return false;
            }
            List $this$all$iv = lines;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it = $this$all$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (!(StringsKt.startsWith$default(it2, "- ", false, 2, (Object) null) && it2.length() > 4)) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (!z) {
                return false;
            }
            Iterator it3 = Regex.findAll$default(AppKnowledgeDrafter.TOOL_MENTION, facts, 0, 2, (Object) null).iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv2 = it3.next();
                    if (!tools.getNames().contains(((MatchResult) element$iv2).getGroupValues().get(1))) {
                        z2 = false;
                        break;
                    }
                } else {
                    z2 = true;
                    break;
                }
            }
            return z2 && SensitiveFilter.INSTANCE.hit(facts) == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$6() {
        return Prompts.INSTANCE.role("app_knowledge");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String INPUT_delegate$lambda$7() {
        return Prompts.INSTANCE.role("app_knowledge_input");
    }
}
