package com.mibot.core.teach;

import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.skills.PersonalSkill;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.skills.SkillDrafter;
import com.mibot.core.skills.SkillStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005Jd\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ \u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u0017H\u0002J \u0010 \u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002¨\u0006#"}, d2 = {"Lcom/mibot/core/teach/TeachDraft;", "", "<init>", "()V", "request", "", "session", "Lcom/mibot/core/teach/TeachSession;", "assemble", "name", "ensureCaveats", "md", "acceptsModel", "", "draft", "Lcom/mibot/core/skills/PersonalSkill;", "model", "Lcom/mibot/core/model/ChatModel;", "toolNames", "", "scriptTool", "runnableScripts", "nameTaken", "Lkotlin/Function1;", "nowMs", "", "(Lcom/mibot/core/teach/TeachSession;Lcom/mibot/core/model/ChatModel;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ask", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/teach/TeachSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freshName", "id", "taken", "insertBefore", "headingPrefix", "line", "core"}, k = 1, mv = {2, 1, TeachKt.TEACH_MAIN_DISPLAY}, xi = 48)
public final class TeachDraft {
    public static final TeachDraft INSTANCE = new TeachDraft();

    /* JADX INFO: renamed from: com.mibot.core.teach.TeachDraft$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, TeachKt.TEACH_MAIN_DISPLAY}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.teach.TeachDraft", f = "Teach.kt", i = {}, l = {412}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachDraft.this.ask(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.teach.TeachDraft$draft$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, TeachKt.TEACH_MAIN_DISPLAY}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.teach.TeachDraft", f = "Teach.kt", i = {TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY, TeachKt.TEACH_MAIN_DISPLAY}, l = {385}, m = "draft", n = {"this", "session", "toolNames", "scriptTool", "runnableScripts", "nameTaken", "nowMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C00011 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00011(Continuation<? super C00011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachDraft.this.draft(null, null, null, null, null, null, 0L, (Continuation) this);
        }
    }

    private TeachDraft() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String request(TeachSession session) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(session, "session");
        StringBuilder $this$request_u24lambda_u242 = new StringBuilder();
        $this$request_u24lambda_u242.append("目标:" + TeachKt.plain(session.getGoal())).append('\n');
        $this$request_u24lambda_u242.append("下面每一步都来自同一次人工示范。来源只有观察到的、你改成的、你说明的。没有写到的入口不能推断成不存在。").append('\n');
        $this$request_u24lambda_u242.append("输入的文字没有保存。不要编造坐标、密码、验证码或支付内容。").append('\n');
        if (session.getTruncated()) {
            $this$request_u24lambda_u242.append("步骤较多，只保留了前 " + session.getSteps().size() + " 步。").append('\n');
        }
        Iterable $this$forEachIndexed$iv = session.getSteps();
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TeachStep step = (TeachStep) item$iv;
            $this$request_u24lambda_u242.append((i + 1) + ". " + TeachKt.teachLine(step)).append('\n');
            i = index$iv;
        }
        Iterable $this$forEachIndexed$iv2 = session.getSteps();
        Iterable $this$none$iv = $this$forEachIndexed$iv2;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                TeachStep it = (TeachStep) element$iv;
                if (it.getNeedsClarification()) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            $this$request_u24lambda_u242.append("没有需要用户另作说明的步骤。").append('\n');
        }
        return $this$request_u24lambda_u242.toString();
    }

    public final String assemble(TeachSession session, String name) {
        Object element$iv;
        char c;
        char c2;
        TeachStep it;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$mapNotNull$iv = session.getSteps();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            TeachStep it2 = (TeachStep) element$iv$iv$iv;
            String packageName = it2.getPackageName();
            if (packageName != null) {
                destination$iv$iv.add(packageName);
            }
        }
        List packages = CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv), 8);
        String apps = CollectionsKt.joinToString$default(packages, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.teach.TeachDraft$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TeachDraft.assemble$lambda$4((String) obj);
            }
        }, 30, (Object) null);
        Iterable $this$mapNotNull$iv2 = session.getSteps();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
            TeachStep it3 = (TeachStep) element$iv$iv$iv2;
            String explanation = it3.getExplanation();
            if (explanation != null) {
                destination$iv$iv2.add(explanation);
            }
        }
        List explained = (List) destination$iv$iv2;
        StringBuilder $this$assemble_u24lambda_u2410 = new StringBuilder();
        $this$assemble_u24lambda_u2410.append("## 入口").append('\n');
        $this$assemble_u24lambda_u2410.append("适用：" + TeachKt.plain(session.getGoal())).append('\n');
        Iterable $this$firstOrNull$iv = session.getSteps();
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it4.next();
            it = (TeachStep) element$iv;
        } while (!(it.getKind() == TeachKind.Window));
        TeachStep teachStep = (TeachStep) element$iv;
        if (teachStep == null) {
            teachStep = (TeachStep) CollectionsKt.firstOrNull(session.getSteps());
        }
        TeachStep first = teachStep;
        if (first != null) {
            String packageName2 = first.getPackageName();
            if (packageName2 == null) {
                packageName2 = "";
            }
            String window = first.getWindow();
            if (window == null) {
                window = "";
            }
            $this$assemble_u24lambda_u2410.append("[观察到] 这次从 " + packageName2 + " " + window + " 一带开始。只把这次真正出现过的界面当前置条件。").append('\n');
        }
        List $this$forEach$iv = explained;
        for (Object element$iv2 : $this$forEach$iv) {
            String it5 = (String) element$iv2;
            $this$assemble_u24lambda_u2410.append("[你说明的] " + it5).append('\n');
            packages = packages;
        }
        $this$assemble_u24lambda_u2410.append("来源只分三种：观察到的、你说明的、以及标明为推测的。这份额由本机按步骤整理，没有另作推测。").append('\n');
        $this$assemble_u24lambda_u2410.append("## 步骤").append('\n');
        if (session.getSteps().isEmpty()) {
            $this$assemble_u24lambda_u2410.append("（没有留下可看的步骤）").append('\n');
        }
        Iterable $this$forEachIndexed$iv = session.getSteps();
        int $i$f$forEachIndexed = 0;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TeachStep step = (TeachStep) item$iv;
            $this$assemble_u24lambda_u2410.append((i + 1) + ". " + TeachKt.teachLine(step)).append('\n');
            i = index$iv;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
            explained = explained;
        }
        $this$assemble_u24lambda_u2410.append("这些是入口线索和操作策略，不是坐标宏。").append('\n');
        $this$assemble_u24lambda_u2410.append(TeachSkill.NOT_ABSENT).append('\n');
        $this$assemble_u24lambda_u2410.append("## 容易出错的地方").append('\n');
        Iterable $this$filter$iv = session.getSteps();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TeachStep it6 = (TeachStep) element$iv$iv;
            if (it6.getInsufficient()) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List thin = (List) destination$iv$iv3;
        if (thin.isEmpty()) {
            c = '\n';
            $this$assemble_u24lambda_u2410.append("这次留下的步骤都有界面名字或窗口。").append('\n');
        } else {
            StringBuilder sbAppend = $this$assemble_u24lambda_u2410.append("有 " + thin.size() + " 步信息不足，不能改写成点击某个坐标。");
            c = '\n';
            sbAppend.append('\n');
        }
        if (session.getTruncated()) {
            $this$assemble_u24lambda_u2410.append("后面的操作没有逐条留下。").append(c);
        }
        $this$assemble_u24lambda_u2410.append(TeachSkill.NOT_ABSENT).append(c);
        $this$assemble_u24lambda_u2410.append("## 怎样算办成(核实证据)").append(c);
        TeachStep last = (TeachStep) CollectionsKt.lastOrNull(session.getSteps());
        if (last != null) {
            String packageName3 = last.getPackageName();
            if (packageName3 == null) {
                packageName3 = "";
            }
            String window2 = last.getWindow();
            c2 = '\n';
            $this$assemble_u24lambda_u2410.append("[观察到] 示范结束时停在 " + packageName3 + " " + (window2 != null ? window2 : "") + "。").append('\n');
        } else {
            c2 = '\n';
        }
        $this$assemble_u24lambda_u2410.append(TeachSkill.NOT_TRIAL_RUN).append(c2);
        $this$assemble_u24lambda_u2410.append("## 什么时候停下交给用户").append(c2);
        $this$assemble_u24lambda_u2410.append(TeachSkill.STOP_IF_UNMATCHED).append(c2);
        $this$assemble_u24lambda_u2410.append("涉及付款、发送或下单时停下来交给用户。").append(c2);
        String body = $this$assemble_u24lambda_u2410.toString();
        StringBuilder $this$assemble_u24lambda_u2413 = new StringBuilder();
        $this$assemble_u24lambda_u2413.append("---").append('\n');
        $this$assemble_u24lambda_u2413.append("name: " + name).append('\n');
        String goal = session.getGoal();
        if (StringsKt.isBlank(goal)) {
            goal = "示范";
        }
        $this$assemble_u24lambda_u2413.append("display: " + TeachKt.yaml(StringsKt.take(goal, 24))).append('\n');
        String goal2 = session.getGoal();
        if (StringsKt.isBlank(goal2)) {
            goal2 = "从一次人工示范记下的入口和做法";
        }
        $this$assemble_u24lambda_u2413.append("description: " + TeachKt.yaml(StringsKt.take(goal2, 80))).append('\n');
        $this$assemble_u24lambda_u2413.append("apps: [" + apps + "]").append('\n');
        $this$assemble_u24lambda_u2413.append("aliases: []").append('\n');
        $this$assemble_u24lambda_u2413.append("source: demonstrated").append('\n');
        $this$assemble_u24lambda_u2413.append("learned_from: teach:" + session.getId()).append('\n');
        $this$assemble_u24lambda_u2413.append("---").append('\n');
        $this$assemble_u24lambda_u2413.append(StringsKt.trim(body).toString());
        String md = $this$assemble_u24lambda_u2413.toString();
        return ensureCaveats(md);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assemble$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\"" + it + "\"";
    }

    public final String ensureCaveats(String md) {
        Intrinsics.checkNotNullParameter(md, "md");
        String text = md;
        if (!StringsKt.contains$default(text, TeachSkill.NOT_ABSENT, false, 2, (Object) null)) {
            text = insertBefore(text, "怎样算办成", TeachSkill.NOT_ABSENT);
        }
        if (!StringsKt.contains$default(text, TeachSkill.NOT_TRIAL_RUN, false, 2, (Object) null)) {
            text = insertBefore(text, "什么时候停下交给用户", TeachSkill.NOT_TRIAL_RUN);
        }
        if (StringsKt.contains$default(text, TeachSkill.STOP_IF_UNMATCHED, false, 2, (Object) null)) {
            return text;
        }
        return StringsKt.trimEnd(text).toString() + "\n当前界面看不出上面写的入口或前置条件时，停止套用这份技能，改用平常的查看和询问。";
    }

    public final boolean acceptsModel(String md) {
        Intrinsics.checkNotNullParameter(md, "md");
        if (StringsKt.contains$default(md, "[观察到]", false, 2, (Object) null) || StringsKt.contains$default(md, "观察到", false, 2, (Object) null)) {
            return (!StringsKt.contains$default(md, "试跑成功", false, 2, (Object) null) || StringsKt.contains$default(md, TeachSkill.NOT_TRIAL_RUN, false, 2, (Object) null)) && SensitiveFilter.INSTANCE.hit(md) == null;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object draft(TeachSession teachSession, ChatModel model, Set<String> set, String str, Set<String> set2, Function1<? super String, Boolean> function1, long j, Continuation<? super PersonalSkill> continuation) {
        C00011 c00011;
        TeachDraft teachDraft;
        Function1<? super String, Boolean> function2;
        String scriptTool;
        TeachSession session;
        Set<String> set3;
        long nowMs;
        Set<String> set4;
        Object objAsk;
        String fromModel;
        String base;
        String validated;
        String md0;
        String name;
        String md;
        String raw;
        boolean z;
        if (continuation instanceof C00011) {
            c00011 = (C00011) continuation;
            if ((c00011.label & Integer.MIN_VALUE) != 0) {
                c00011.label -= Integer.MIN_VALUE;
            } else {
                c00011 = new C00011(continuation);
            }
        } else {
            c00011 = new C00011(continuation);
        }
        Object $result = c00011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00011.label) {
            case TeachKt.TEACH_MAIN_DISPLAY /* 0 */:
                ResultKt.throwOnFailure($result);
                teachDraft = this;
                function2 = function1;
                scriptTool = str;
                session = teachSession;
                set3 = set;
                nowMs = j;
                set4 = set2;
                if (!session.getSteps().isEmpty() && TeachKt.teachGoalAccepted(session.getGoal())) {
                    if (model != null) {
                        TeachDraft teachDraft2 = INSTANCE;
                        c00011.L$0 = teachDraft;
                        c00011.L$1 = session;
                        c00011.L$2 = set3;
                        c00011.L$3 = scriptTool;
                        c00011.L$4 = set4;
                        c00011.L$5 = function2;
                        c00011.J$0 = nowMs;
                        c00011.label = 1;
                        objAsk = teachDraft2.ask(model, session, c00011);
                        if (objAsk == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        raw = (String) objAsk;
                        if (raw != null) {
                            fromModel = INSTANCE.ensureCaveats(PersonalSkills.Companion.withoutField(SkillDrafter.Companion.stripFence(raw), "updates"));
                            if (INSTANCE.acceptsModel(fromModel) || SkillDrafter.Companion.validate(fromModel, set3, scriptTool, set4) != null) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                fromModel = null;
                            }
                        }
                        if (fromModel == null) {
                            base = teachDraft.assemble(session, "placeholder");
                        } else {
                            base = fromModel;
                        }
                        validated = SkillDrafter.Companion.validate(base, set3, scriptTool, set4);
                        if (validated == null || fromModel == null) {
                            base = teachDraft.assemble(session, "placeholder");
                        }
                        md0 = base;
                        if (SkillDrafter.Companion.validate(md0, set3, scriptTool, set4) != null) {
                            return null;
                        }
                        name = teachDraft.freshName(session.getId(), function2);
                        md = PersonalSkills.Companion.withField(PersonalSkills.Companion.withField(PersonalSkills.Companion.withName(md0, name), "source", TeachSkill.SOURCE), "learned_from", TeachSkill.PREFIX + session.getId());
                        if (SkillDrafter.Companion.validate(md, set3, scriptTool, set4) != null) {
                            return null;
                        }
                        return new PersonalSkill(name, md, SkillStatus.pending, TeachSkill.PREFIX + session.getId(), (String) null, nowMs, CollectionsKt.emptyList(), (String) null, TeachSkill.SOURCE, 128, (DefaultConstructorMarker) null);
                    }
                    fromModel = null;
                    if (fromModel == null) {
                        base = teachDraft.assemble(session, "placeholder");
                    } else {
                        base = fromModel;
                    }
                    validated = SkillDrafter.Companion.validate(base, set3, scriptTool, set4);
                    if (validated == null) {
                        base = teachDraft.assemble(session, "placeholder");
                    } else {
                        base = teachDraft.assemble(session, "placeholder");
                    }
                    md0 = base;
                    if (SkillDrafter.Companion.validate(md0, set3, scriptTool, set4) != null) {
                        return null;
                    }
                    name = teachDraft.freshName(session.getId(), function2);
                    md = PersonalSkills.Companion.withField(PersonalSkills.Companion.withField(PersonalSkills.Companion.withName(md0, name), "source", TeachSkill.SOURCE), "learned_from", TeachSkill.PREFIX + session.getId());
                    if (SkillDrafter.Companion.validate(md, set3, scriptTool, set4) != null) {
                        return null;
                    }
                    return new PersonalSkill(name, md, SkillStatus.pending, TeachSkill.PREFIX + session.getId(), (String) null, nowMs, CollectionsKt.emptyList(), (String) null, TeachSkill.SOURCE, 128, (DefaultConstructorMarker) null);
                }
                return null;
            case 1:
                long nowMs2 = c00011.J$0;
                Function1<? super String, Boolean> function3 = (Function1) c00011.L$5;
                Set<String> set5 = (Set) c00011.L$4;
                scriptTool = (String) c00011.L$3;
                set3 = (Set) c00011.L$2;
                session = (TeachSession) c00011.L$1;
                teachDraft = (TeachDraft) c00011.L$0;
                ResultKt.throwOnFailure($result);
                set4 = set5;
                nowMs = nowMs2;
                function2 = function3;
                objAsk = $result;
                raw = (String) objAsk;
                if (raw != null) {
                    fromModel = INSTANCE.ensureCaveats(PersonalSkills.Companion.withoutField(SkillDrafter.Companion.stripFence(raw), "updates"));
                    if (INSTANCE.acceptsModel(fromModel)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        fromModel = null;
                    }
                } else {
                    fromModel = null;
                }
                if (fromModel == null) {
                    base = teachDraft.assemble(session, "placeholder");
                } else {
                    base = fromModel;
                }
                validated = SkillDrafter.Companion.validate(base, set3, scriptTool, set4);
                if (validated == null) {
                    base = teachDraft.assemble(session, "placeholder");
                } else {
                    base = teachDraft.assemble(session, "placeholder");
                }
                md0 = base;
                if (SkillDrafter.Companion.validate(md0, set3, scriptTool, set4) != null) {
                    return null;
                }
                name = teachDraft.freshName(session.getId(), function2);
                md = PersonalSkills.Companion.withField(PersonalSkills.Companion.withField(PersonalSkills.Companion.withName(md0, name), "source", TeachSkill.SOURCE), "learned_from", TeachSkill.PREFIX + session.getId());
                if (SkillDrafter.Companion.validate(md, set3, scriptTool, set4) != null) {
                    return null;
                }
                return new PersonalSkill(name, md, SkillStatus.pending, TeachSkill.PREFIX + session.getId(), (String) null, nowMs, CollectionsKt.emptyList(), (String) null, TeachSkill.SOURCE, 128, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ask(ChatModel chatModel, TeachSession session, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objComplete;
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
                case TeachKt.TEACH_MAIN_DISPLAY /* 0 */:
                    ResultKt.throwOnFailure($result);
                    String strRole = Prompts.INSTANCE.role("teach_skill");
                    List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request(session))), Author.Mika));
                    List listEmptyList = CollectionsKt.emptyList();
                    anonymousClass2.label = 1;
                    objComplete = chatModel.complete(strRole, listListOf, listEmptyList, anonymousClass2);
                    if (objComplete == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objComplete = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ModelReply reply = (ModelReply) objComplete;
            Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (element$iv$iv instanceof Part.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            String it = StringsKt.trim(CollectionsKt.joinToString$default((List) destination$iv$iv, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.teach.TeachDraft$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return TeachDraft.ask$lambda$17((Part.Text) obj);
                }
            }, 30, (Object) null)).toString();
            if (it.length() > 0) {
                return it;
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ask$lambda$17(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final String freshName(String id, Function1<? super String, Boolean> taken) {
        String stem = "demo-" + StringsKt.take(id, 8);
        if (!((Boolean) taken.invoke(stem)).booleanValue()) {
            return stem;
        }
        int n = 2;
        while (((Boolean) taken.invoke(stem + "-" + n)).booleanValue() && n < 50) {
            n++;
        }
        return stem + "-" + n;
    }

    private final String insertBefore(String md, String headingPrefix, String line) {
        List lines = CollectionsKt.toMutableList(StringsKt.split$default(StringsKt.replace$default(md, "\r\n", "\n", false, 4, (Object) null), new String[]{"\n"}, false, 0, 6, (Object) null));
        int index$iv = 0;
        Iterator it = lines.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                String it2 = (String) item$iv;
                if (StringsKt.startsWith$default(StringsKt.trimStart(it2).toString(), new StringBuilder().append("## ").append(headingPrefix).toString(), false, 2, (Object) null) || StringsKt.startsWith$default(StringsKt.trimStart(it2).toString(), new StringBuilder().append("##").append(headingPrefix).toString(), false, 2, (Object) null)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int at = index$iv;
        if (at < 0) {
            return StringsKt.trimEnd(md).toString() + "\n" + line;
        }
        lines.add(at, line);
        return CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
