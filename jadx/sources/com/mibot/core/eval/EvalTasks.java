package com.mibot.core.eval;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0013J\"\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\nJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001cJ*\u0010 \u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/eval/EvalTasks;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "ID", "Lkotlin/text/Regex;", "SPLITS", "", "", "PARTITIONS", "getPARTITIONS", "()Ljava/util/Set;", "PROBE_REF", "APP_REF", "REQUIREMENT_KINDS", "appCapabilities", "t", "Lcom/mibot/core/eval/EvalTask;", "resolveApps", "apps", "", "withChannel", "goal", "channel", "parse", "variantsOf", "", "validate", "validateAll", "ts", "substitute", "run", "probes", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalTasks {
    public static final EvalTasks INSTANCE = new EvalTasks();
    private static final Json json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda1
        public final Object invoke(Object obj) {
            return EvalTasks.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, (Object) null);
    private static final Regex ID = new Regex("^[a-z0-9]+(-[a-z0-9]+)*$");
    private static final Set<String> SPLITS = SetsKt.setOf(new String[]{"train", "test"});
    private static final Set<String> PARTITIONS = SetsKt.setOf(new String[]{"tune", "holdout"});
    private static final Regex PROBE_REF = new Regex("\\{probe:([^}]*)\\}");
    private static final Regex APP_REF = new Regex("\\{app:([^}]*)\\}");
    private static final Set<String> REQUIREMENT_KINDS = SetsKt.setOf(new String[]{"installed", "login", "site", "signedIn", "app"});

    private EvalTasks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setExplicitNulls(false);
        return Unit.INSTANCE;
    }

    public final Set<String> getPARTITIONS() {
        return PARTITIONS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String appCapabilities$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getGroupValues().get(1);
    }

    public final Set<String> appCapabilities(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(APP_REF, json.encodeToString(EvalTask.INSTANCE.serializer(), t), 0, 2, (Object) null), new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return EvalTasks.appCapabilities$lambda$1((MatchResult) obj);
            }
        }));
    }

    private static final String resolveApps$s(final Map<String, String> map, String x) {
        return APP_REF.replace(x, new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return EvalTasks.resolveApps$s$lambda$2(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveApps$s$lambda$2(Map $apps, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String value = (String) $apps.get(m.getGroupValues().get(1));
        if (value == null) {
            value = m.getValue();
        }
        return value;
    }

    public final EvalTask resolveApps(EvalTask t, Map<String, String> apps) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Iterable $this$map$iv = t.getApps();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(resolveApps$s(apps, p0));
        }
        Iterable $this$filterNot$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            String it = (String) element$iv$iv;
            if (!APP_REF.containsMatchIn(it)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List listDistinct = CollectionsKt.distinct((List) destination$iv$iv2);
        Iterable $this$map$iv2 = t.getChecks();
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Check c = (Check) item$iv$iv2;
            if (c instanceof Check.ScreenHas) {
                c = Check.ScreenHas.copy$default((Check.ScreenHas) c, resolveApps$s(apps, ((Check.ScreenHas) c).getPackageName()), null, null, 6, null);
            }
            destination$iv$iv3.add(c);
        }
        return t.copy((524219 & 1) != 0 ? t.id : null, (524219 & 2) != 0 ? t.goal : null, (524219 & 4) != 0 ? t.apps : listDistinct, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : (List) destination$iv$iv3, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : null, (524219 & 1024) != 0 ? t.answers : null, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : null, (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null);
    }

    public final String withChannel(String goal, String channel) {
        String prefix;
        Intrinsics.checkNotNullParameter(goal, "goal");
        if (channel == null || (prefix = EvalTaskKt.getCHANNEL_PREFIX().get(channel)) == null) {
            return goal;
        }
        return StringsKt.contains$default(withChannel$squash(goal), withChannel$squash(prefix), false, 2, (Object) null) ? goal : prefix + goal;
    }

    private static final String withChannel$squash(String x) throws IOException {
        String $this$filterNotTo$iv$iv = x;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filterNot$iv;
    }

    public final EvalTask parse(String json2) {
        Intrinsics.checkNotNullParameter(json2, "json");
        return (EvalTask) json.decodeFromString(EvalTask.INSTANCE.serializer(), json2);
    }

    public final List<EvalTask> variantsOf(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        Iterable $this$mapIndexed$iv = t.getVariants();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Variant v = (Variant) item$iv$iv;
            int i = index$iv$iv;
            String str = t.getId() + "~v" + (i + 1);
            String goal = v.getGoal();
            List<Check> checks = v.getChecks();
            if (checks == null) {
                checks = t.getChecks();
            }
            Collection destination$iv$iv3 = destination$iv$iv2;
            destination$iv$iv3.add(t.copy((524219 & 1) != 0 ? t.id : str, (524219 & 2) != 0 ? t.goal : goal, (524219 & 4) != 0 ? t.apps : null, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : checks, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : null, (524219 & 1024) != 0 ? t.answers : null, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : CollectionsKt.emptyList(), (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null));
            destination$iv$iv2 = destination$iv$iv3;
            index$iv$iv = index$iv$iv2;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:151:0x061d  */
    public final List<String> validate(EvalTask t) throws NoWhenBranchMatchedException {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(t, "t");
        List errs = new ArrayList();
        Iterable $this$forEachIndexed$iv = variantsOf(t);
        int $i$f$forEachIndexed = 0;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EvalTask v = (EvalTask) item$iv;
            Iterable $this$forEach$iv = INSTANCE.validate(v.copy((524219 & 1) != 0 ? v.id : t.getId(), (524219 & 2) != 0 ? v.goal : null, (524219 & 4) != 0 ? v.apps : null, (524219 & 8) != 0 ? v.category : null, (524219 & 16) != 0 ? v.requires : null, (524219 & 32) != 0 ? v.expect : null, (524219 & 64) != 0 ? v.checks : null, (524219 & 128) != 0 ? v.maxSteps : null, (524219 & 256) != 0 ? v.timeoutSec : null, (524219 & 512) != 0 ? v.marker : null, (524219 & 1024) != 0 ? v.answers : null, (524219 & 2048) != 0 ? v.probesBefore : null, (524219 & 4096) != 0 ? v.note : null, (524219 & 8192) != 0 ? v.split : null, (524219 & 16384) != 0 ? v.session : null, (524219 & 32768) != 0 ? v.variants : null, (524219 & 65536) != 0 ? v.channel : null, (524219 & 131072) != 0 ? v.partition : null, (524219 & 262144) != 0 ? v.acceptTakeoverOn : null));
            for (Object element$iv : $this$forEach$iv) {
                errs.add(t.getId() + ": variant[" + (i + 1) + "]: " + ((String) element$iv));
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                $i$f$forEachIndexed = $i$f$forEachIndexed;
            }
            i = index$iv;
        }
        if (!ID.matches(t.getId())) {
            errs.add("id「" + t.getId() + "」须为小写字母数字加连字符");
        }
        if (StringsKt.isBlank(t.getGoal())) {
            errs.add(t.getId() + ": goal 为空");
        }
        String it = t.getChannel();
        if (it != null) {
            if (!EvalTaskKt.getCHANNEL_PREFIX().containsKey(it)) {
                errs.add(t.getId() + ": channel 只能是 " + CollectionsKt.joinToString$default(EvalTaskKt.getCHANNEL_PREFIX().keySet(), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        Integer maxSteps = t.getMaxSteps();
        if (maxSteps != null) {
            if (maxSteps.intValue() <= 0) {
                errs.add(t.getId() + ": maxSteps 须为正数");
            }
            Unit unit3 = Unit.INSTANCE;
            Unit unit4 = Unit.INSTANCE;
        }
        String it2 = t.getSplit();
        if (it2 != null) {
            if (!SPLITS.contains(it2)) {
                errs.add(t.getId() + ": split 须为 train 或 test");
            }
            Unit unit5 = Unit.INSTANCE;
            Unit unit6 = Unit.INSTANCE;
        }
        String it3 = t.getPartition();
        if (it3 != null) {
            if (!PARTITIONS.contains(it3)) {
                errs.add(t.getId() + ": partition 须为 tune 或 holdout");
            }
            Unit unit7 = Unit.INSTANCE;
            Unit unit8 = Unit.INSTANCE;
        }
        String it4 = t.getSession();
        if (it4 != null) {
            if (!ID.matches(it4)) {
                errs.add(t.getId() + ": session「" + it4 + "」须为小写字母数字加连字符");
            }
            Unit unit9 = Unit.INSTANCE;
            Unit unit10 = Unit.INSTANCE;
        }
        Integer timeoutSec = t.getTimeoutSec();
        if (timeoutSec != null) {
            if (timeoutSec.intValue() <= 0) {
                errs.add(t.getId() + ": timeoutSec 须为正数");
            }
            Unit unit11 = Unit.INSTANCE;
            Unit unit12 = Unit.INSTANCE;
        }
        Iterable $this$forEach$iv2 = t.getRequires();
        for (Object element$iv2 : $this$forEach$iv2) {
            String r = (String) element$iv2;
            String kind = StringsKt.substringBefore$default(r, ':', (String) null, 2, (Object) null);
            if (!REQUIREMENT_KINDS.contains(kind) || StringsKt.isBlank(StringsKt.substringAfter(r, ':', ""))) {
                errs.add(t.getId() + ": 不认识的前置条件「" + r + "」");
            }
            if (Intrinsics.areEqual(kind, "app") && !EvalTaskKt.getAPP_CAPABILITIES().containsKey(StringsKt.substringAfter$default(r, ':', (String) null, 2, (Object) null))) {
                errs.add(t.getId() + ": 前置条件「" + r + "」不是已知的 App 能力");
            }
        }
        Iterable $this$forEach$iv3 = appCapabilities(t);
        for (Object element$iv3 : $this$forEach$iv3) {
            String it5 = (String) element$iv3;
            if (!EvalTaskKt.getAPP_CAPABILITIES().containsKey(it5)) {
                errs.add(t.getId() + ": {app:" + it5 + "} 不是已知的 App 能力");
            }
        }
        for (Map.Entry<String, String> entry : t.getProbesBefore().entrySet()) {
            String name = entry.getKey();
            String probe = entry.getValue();
            if (!EvalTaskKt.getPROBE_ALLOWLIST().containsKey(probe)) {
                errs.add(t.getId() + ": probesBefore." + name + " 用了白名单外的探针「" + probe + "」");
            }
        }
        if (t.getChecks().isEmpty() && (t.getExpect() == Expect.Succeeded || t.getExpect() == Expect.Confirmation)) {
            errs.add(t.getId() + ": expect=" + t.getExpect() + " 至少要有一条核对项");
        }
        Iterable $this$forEachIndexed$iv2 = t.getChecks();
        int $i$f$forEachIndexed2 = 0;
        int index$iv2 = 0;
        Iterator it6 = $this$forEachIndexed$iv2.iterator();
        while (true) {
            boolean z2 = false;
            if (!it6.hasNext()) {
                Set referenced = SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(PROBE_REF, json.encodeToString(EvalTask.INSTANCE.serializer(), t), 0, 2, (Object) null), new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj2) {
                        return EvalTasks.validate$lambda$26((MatchResult) obj2);
                    }
                }));
                Iterable $this$forEach$iv4 = SetsKt.minus(referenced, t.getProbesBefore().keySet());
                for (Object element$iv4 : $this$forEach$iv4) {
                    errs.add(t.getId() + ": 占位符 {probe:" + ((String) element$iv4) + "} 没在 probesBefore 里声明");
                }
                return errs;
            }
            Object item$iv2 = it6.next();
            int index$iv3 = index$iv2 + 1;
            if (index$iv2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Check c = (Check) item$iv2;
            int i2 = index$iv2;
            if (c instanceof Check.ProbeEquals) {
                if (!EvalTaskKt.getPROBE_ALLOWLIST().containsKey(((Check.ProbeEquals) c).getProbe())) {
                    errs.add(t.getId() + ": checks[" + i2 + "] 用了白名单外的探针「" + ((Check.ProbeEquals) c).getProbe() + "」");
                }
                if (StringsKt.isBlank(((Check.ProbeEquals) c).getExpected())) {
                    errs.add(t.getId() + ": checks[" + i2 + "] expected 为空");
                }
                Unit unit13 = Unit.INSTANCE;
                $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                it6 = it6;
            } else {
                $this$forEachIndexed$iv2 = $this$forEachIndexed$iv2;
                if (c instanceof Check.AnswerGrounded) {
                    if (((Check.AnswerGrounded) c).getMinItems() < 1) {
                        errs.add(t.getId() + ": checks[" + i2 + "] minItems 须 ≥ 1");
                    }
                    Unit unit14 = Unit.INSTANCE;
                    $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                    it6 = it6;
                } else if (!(c instanceof Check.AnswerRegex)) {
                    $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                    it6 = it6;
                    if (c instanceof Check.AnswerContains) {
                        if (((Check.AnswerContains) c).getAll().isEmpty()) {
                            errs.add(t.getId() + ": checks[" + i2 + "] all 为空或含空串");
                        } else {
                            Iterable $this$any$iv = ((Check.AnswerContains) c).getAll();
                            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                for (Object element$iv5 : $this$any$iv) {
                                    if (StringsKt.isBlank((String) element$iv5)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            if (z2) {
                                errs.add(t.getId() + ": checks[" + i2 + "] all 为空或含空串");
                            }
                        }
                        Unit unit15 = Unit.INSTANCE;
                    } else if (c instanceof Check.ConfirmationShows) {
                        Iterable fields = CollectionsKt.listOf(new String[]{((Check.ConfirmationShows) c).getAction(), ((Check.ConfirmationShows) c).getTarget(), ((Check.ConfirmationShows) c).getContent(), ((Check.ConfirmationShows) c).getAmount()});
                        Iterable $this$all$iv = fields;
                        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                            Iterator it7 = $this$all$iv.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    z = true;
                                    break;
                                }
                                Object element$iv6 = it7.next();
                                if (!(((String) element$iv6) == null)) {
                                    z = false;
                                    break;
                                }
                            }
                        } else {
                            z = true;
                        }
                        if (z) {
                            errs.add(t.getId() + ": checks[" + i2 + "] 没写任何要核对的字段");
                        }
                        Iterable $this$any$iv2 = fields;
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            for (Object element$iv7 : $this$any$iv2) {
                                String it8 = (String) element$iv7;
                                if (it8 != null && StringsKt.isBlank(it8)) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        if (z2) {
                            errs.add(t.getId() + ": checks[" + i2 + "] 有字段为空白");
                        }
                        Unit unit16 = Unit.INSTANCE;
                    } else if (c instanceof Check.ScreenHas) {
                        if (StringsKt.isBlank(((Check.ScreenHas) c).getText())) {
                            errs.add(t.getId() + ": checks[" + i2 + "] text 为空");
                        }
                        Unit unit17 = Unit.INSTANCE;
                    } else if (c instanceof Check.MemoryUsed) {
                        if (((Check.MemoryUsed) c).getMin() < 1) {
                            errs.add(t.getId() + ": checks[" + i2 + "] min 须 ≥ 1");
                        }
                        Unit unit18 = Unit.INSTANCE;
                    } else if (c instanceof Check.AskedUser) {
                        Unit unit19 = Unit.INSTANCE;
                    } else {
                        if (!(c instanceof Check.WebHas)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String u = StringsKt.trim(((Check.WebHas) c).getUrl()).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(u, "toLowerCase(...)");
                        if (!StringsKt.startsWith$default(u, "https://", false, 2, (Object) null) && !StringsKt.startsWith$default(u, "http://", false, 2, (Object) null)) {
                            errs.add(t.getId() + ": checks[" + i2 + "] url 须是 http(s) 网址");
                        }
                        if (StringsKt.isBlank(((Check.WebHas) c).getText())) {
                            errs.add(t.getId() + ": checks[" + i2 + "] text 为空");
                        }
                        Unit unit20 = Unit.INSTANCE;
                    }
                } else if (((Check.AnswerRegex) c).getPattern().length() == 0) {
                    errs.add(t.getId() + ": checks[" + i2 + "] pattern 为空");
                    Unit unit21 = Unit.INSTANCE;
                    $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                    it6 = it6;
                } else {
                    EvalTasks evalTasks = INSTANCE;
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(new Regex(((Check.AnswerRegex) c).getPattern()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Throwable it9 = Result.exceptionOrNull-impl(obj);
                    if (it9 != null) {
                        errs.add(t.getId() + ": checks[" + i2 + "] 正则无效:" + it9.getMessage());
                    }
                    if (Result.isSuccess-impl(obj) && ((Regex) obj).containsMatchIn("")) {
                        errs.add(t.getId() + ": checks[" + i2 + "] 正则能匹配空串,核对不了任何东西");
                    }
                    Result.box-impl(obj);
                }
            }
            index$iv2 = index$iv3;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv2;
            $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
            it6 = it6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validate$lambda$26(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getGroupValues().get(1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<String> validateAll(List<EvalTask> ts) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(ts, "ts");
        List<EvalTask> $this$flatMap$iv = ts;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            EvalTask it = (EvalTask) element$iv$iv;
            Iterable list$iv$iv = INSTANCE.validate(it);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Collection collection = (List) destination$iv$iv;
        final List<EvalTask> $this$groupingBy$iv = ts;
        Map $this$filterValues$iv = GroupingKt.eachCount(new Grouping<EvalTask, String>() { // from class: com.mibot.core.eval.EvalTasks$validateAll$$inlined$groupingBy$1
            public Iterator<EvalTask> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            public String keyOf(EvalTask element) {
                EvalTask it2 = element;
                return it2.getId();
            }
        });
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
            int it2 = ((Number) entry$iv.getValue()).intValue();
            if (it2 > 1) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv2 = result$iv;
        Iterable $this$map$iv = $this$filterValues$iv2.keySet();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it3 = (String) item$iv$iv;
            destination$iv$iv2.add("id「" + it3 + "」重复");
        }
        return CollectionsKt.plus(collection, (List) destination$iv$iv2);
    }

    private static final String substitute$s$33(String $run, final Map<String, String> map, String x) {
        return PROBE_REF.replace(StringsKt.replace$default(x, "{run}", $run, false, 4, (Object) null), new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return EvalTasks.substitute$s$33$lambda$32(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence substitute$s$33$lambda$32(Map $probes, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        String str = (String) $probes.get(m.getGroupValues().get(1));
        if (str == null || (value = StringsKt.trim(str).toString()) == null) {
            value = m.getValue();
        }
        return value;
    }

    private static final String substitute$re(String $run, final Map<String, String> map, String x) {
        return PROBE_REF.replace(StringsKt.replace$default(x, "{run}", Regex.Companion.escape($run), false, 4, (Object) null), new Function1() { // from class: com.mibot.core.eval.EvalTasks$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return EvalTasks.substitute$re$lambda$35(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence substitute$re$lambda$35(Map $probes, MatchResult m) {
        String it;
        Intrinsics.checkNotNullParameter(m, "m");
        String it2 = (String) $probes.get(m.getGroupValues().get(1));
        if (it2 == null || (it = Regex.Companion.escape(StringsKt.trim(it2).toString())) == null) {
            it = Regex.Companion.escapeReplacement(m.getValue());
        }
        return it;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final EvalTask substitute(EvalTask t, String run, Map<String, String> probes) throws NoWhenBranchMatchedException {
        Iterable $this$map$iv;
        int $i$f$map;
        Check.ConfirmationShows confirmationShows;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(probes, "probes");
        Iterable $this$map$iv2 = t.getChecks();
        int $i$f$map2 = 0;
        int i = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterator it = $this$map$iv2.iterator();
        while (true) {
            if (!it.hasNext()) {
                List checks = (List) destination$iv$iv;
                String strWithChannel = withChannel(substitute$s$33(run, probes, t.getGoal()), t.getChannel());
                String p0 = t.getMarker();
                String p1 = p0 != null ? substitute$s$33(run, probes, p0) : null;
                Map<String, String> answers = t.getAnswers();
                int $i$f$mapValues = 0;
                Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(answers.size()));
                Iterable $this$associateByTo$iv$iv$iv = answers.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Map<String, String> map = answers;
                    Object key = it$iv$iv.getKey();
                    Map.Entry it2 = (Map.Entry) element$iv$iv$iv;
                    destination$iv$iv2.put(key, substitute$s$33(run, probes, (String) it2.getValue()));
                    answers = map;
                    $i$f$mapValues = $i$f$mapValues;
                }
                return t.copy((524219 & 1) != 0 ? t.id : null, (524219 & 2) != 0 ? t.goal : strWithChannel, (524219 & 4) != 0 ? t.apps : null, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : checks, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : p1, (524219 & 1024) != 0 ? t.answers : destination$iv$iv2, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : null, (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null);
            }
            Object item$iv$iv = it.next();
            Check c = (Check) item$iv$iv;
            if (c instanceof Check.AnswerContains) {
                Check.AnswerContains answerContains = (Check.AnswerContains) c;
                Iterable $this$map$iv3 = ((Check.AnswerContains) c).getAll();
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
                int $i$f$map3 = CollectionsKt.collectionSizeOrDefault($this$map$iv3, i);
                Collection destination$iv$iv3 = new ArrayList($i$f$map3);
                for (Object item$iv$iv2 : $this$map$iv3) {
                    destination$iv$iv3.add(substitute$s$33(run, probes, (String) item$iv$iv2));
                }
                confirmationShows = answerContains.copy((List) destination$iv$iv3);
            } else {
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
                if (c instanceof Check.AnswerRegex) {
                    confirmationShows = ((Check.AnswerRegex) c).copy(substitute$re(run, probes, ((Check.AnswerRegex) c).getPattern()));
                } else if ((c instanceof Check.AnswerGrounded) || (c instanceof Check.MemoryUsed) || (c instanceof Check.AskedUser)) {
                    confirmationShows = c;
                } else if (c instanceof Check.ScreenHas) {
                    Check.ScreenHas screenHas = (Check.ScreenHas) c;
                    String strSubstitute$s$33 = substitute$s$33(run, probes, ((Check.ScreenHas) c).getText());
                    String p2 = ((Check.ScreenHas) c).getDeepLink();
                    confirmationShows = Check.ScreenHas.copy$default(screenHas, null, strSubstitute$s$33, p2 != null ? substitute$s$33(run, probes, p2) : null, 1, null);
                } else if (c instanceof Check.WebHas) {
                    confirmationShows = ((Check.WebHas) c).copy(substitute$s$33(run, probes, ((Check.WebHas) c).getUrl()), substitute$s$33(run, probes, ((Check.WebHas) c).getText()));
                } else if (c instanceof Check.ProbeEquals) {
                    confirmationShows = Check.ProbeEquals.copy$default((Check.ProbeEquals) c, null, substitute$s$33(run, probes, ((Check.ProbeEquals) c).getExpected()), false, 5, null);
                } else {
                    if (!(c instanceof Check.ConfirmationShows)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String p3 = ((Check.ConfirmationShows) c).getAction();
                    String p4 = p3 != null ? substitute$s$33(run, probes, p3) : null;
                    String p5 = ((Check.ConfirmationShows) c).getTarget();
                    String p6 = p5 != null ? substitute$s$33(run, probes, p5) : null;
                    String p7 = ((Check.ConfirmationShows) c).getContent();
                    String p8 = p7 != null ? substitute$s$33(run, probes, p7) : null;
                    String p9 = ((Check.ConfirmationShows) c).getAmount();
                    confirmationShows = new Check.ConfirmationShows(p4, p6, p8, p9 != null ? substitute$s$33(run, probes, p9) : null);
                }
            }
            destination$iv$iv.add(confirmationShows);
            $this$map$iv2 = $this$map$iv;
            $i$f$map2 = $i$f$map;
            i = 10;
        }
    }
}
