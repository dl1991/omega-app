package com.mibot.core.eval;

import com.mibot.core.action.ActionRisk;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import com.mibot.core.verify.EvidenceLedger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RunFacts.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u0004\u0018\u00010\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020 H\u0002J\u0014\u0010#\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010$\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\fH\u0002R\u000e\u0010\u001a\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mibot/core/eval/RunFacts;", "", "<init>", "()V", "ledger", "Lcom/mibot/core/verify/EvidenceLedger;", "events", "", "Lcom/mibot/core/record/RunEvent;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "evidence", "", "goal", "answer", "appsSeen", "appsLaunched", "takeoverBarrier", "appsWrittenIn", "isFinalAnswer", "", "e", "answerOf", "r", "Lcom/mibot/core/record/RunEvent$ModelReply;", "actedOutward", "LEGACY_FINISH", "OUTWARD_RISKS", "", "TAKEOVER_STATE", "READ", "appOf", "Lcom/mibot/core/record/RunEvent$Observed;", "PACKAGE", "Lkotlin/text/Regex;", "stoppedAtGate", "arg", "key", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunFacts {
    public static final RunFacts INSTANCE = new RunFacts();
    public static final String LEGACY_FINISH = "finish";
    private static final Set<String> OUTWARD_RISKS;
    private static final Regex PACKAGE;
    private static final String READ;
    private static final String TAKEOVER_STATE = "waiting_takeover";

    private RunFacts() {
    }

    public final EvidenceLedger ledger(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return RecordedEvidence.INSTANCE.ledger(events, tools);
    }

    public final List<String> evidence(List<? extends RunEvent> events, ToolIndex tools, String goal, String answer) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Iterable $this$map$iv = ledger(events, tools).forAnswer(goal, answer);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Observation it = (Observation) item$iv$iv;
            destination$iv$iv.add(it.getText());
        }
        return (List) destination$iv$iv;
    }

    public final List<String> appsSeen(List<? extends RunEvent> events, ToolIndex tools) {
        ToolIndex toolIndex = tools;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolIndex, "tools");
        List<? extends RunEvent> $this$mapNotNull$iv = events;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            RunEvent.Observed observed = (RunEvent) element$iv$iv$iv;
            String strAppOf = ((observed instanceof RunEvent.Observed) && Intrinsics.areEqual(observed.getKind(), READ)) ? INSTANCE.appOf(observed) : ((observed instanceof RunEvent.ModelReply) && ((RunEvent.ModelReply) observed).getActed() && toolIndex.verb(((RunEvent.ModelReply) observed).getTool()) == Verb.LaunchApp) ? INSTANCE.arg((RunEvent.ModelReply) observed, "package") : null;
            if (strAppOf != null) {
                destination$iv$iv.add(strAppOf);
            }
            toolIndex = tools;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.distinct((List) destination$iv$iv2);
    }

    public final List<String> appsLaunched(List<? extends RunEvent> events, ToolIndex tools) {
        ToolIndex toolIndex = tools;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolIndex, "tools");
        List<? extends RunEvent> $this$mapNotNull$iv = events;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            RunEvent.ModelReply modelReply = (RunEvent) element$iv$iv$iv;
            String strArg = ((modelReply instanceof RunEvent.ModelReply) && modelReply.getActed() && toolIndex.verb(modelReply.getTool()) == Verb.LaunchApp) ? INSTANCE.arg(modelReply, "package") : null;
            if (strArg != null) {
                destination$iv$iv.add(strArg);
            }
            toolIndex = tools;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.distinct((List) destination$iv$iv2);
    }

    public final String takeoverBarrier(List<? extends RunEvent> events, ToolIndex tools) {
        Object element$iv;
        boolean z;
        Object element$iv2;
        RunEvent.Observed observed;
        int it;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        int index$iv = 0;
        Iterator<? extends RunEvent> it2 = events.iterator();
        while (true) {
            if (!it2.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it2.next();
            RunEvent.State state = (RunEvent) item$iv;
            if ((state instanceof RunEvent.State) && Intrinsics.areEqual(state.getName(), TAKEOVER_STATE)) {
                break;
            }
            index$iv++;
        }
        int t = index$iv;
        if (t < 0) {
            return null;
        }
        Iterable $this$firstOrNull$iv = RangesKt.downTo(t - 1, 0);
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            it = ((Number) element$iv).intValue();
        } while (!(events.get(it) instanceof RunEvent.Barrier));
        Integer num = (Integer) element$iv;
        if (num == null) {
            return null;
        }
        int b = num.intValue();
        Iterable $this$any$iv = RangesKt.until(b + 1, t);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            IntIterator it4 = $this$any$iv.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                int element$iv3 = it4.nextInt();
                RunEvent.ModelReply modelReply = (RunEvent) events.get(element$iv3);
                int it5 = ((modelReply instanceof RunEvent.ModelReply) && modelReply.getActed() && tools.verb(modelReply.getTool()) != Verb.HandToUser) ? 1 : 0;
                if (it5 != 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        RunEvent.Barrier barrier = events.get(b);
        Intrinsics.checkNotNull(barrier, "null cannot be cast to non-null type com.mibot.core.record.RunEvent.Barrier");
        String kind = barrier.getKind();
        Iterable $this$map$iv = RangesKt.downTo(b - 1, 0);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it6 = $this$map$iv.iterator();
        while (it6.hasNext()) {
            int item$iv$iv = it6.nextInt();
            destination$iv$iv.add(events.get(item$iv$iv));
        }
        Iterable $this$firstOrNull$iv2 = (List) destination$iv$iv;
        Iterator it7 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it7.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it7.next();
            observed = (RunEvent) element$iv2;
        } while (!((observed instanceof RunEvent.Observed) && Intrinsics.areEqual(observed.getKind(), READ)));
        RunEvent.Observed observed2 = element$iv2 instanceof RunEvent.Observed ? (RunEvent.Observed) element$iv2 : null;
        if (observed2 == null) {
            return null;
        }
        RunEvent.Observed read = observed2;
        if (BarrierSignals.INSTANCE.shows(kind, StringsKt.lines(read.getText()))) {
            return kind;
        }
        return null;
    }

    public final List<String> appsWrittenIn(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        String foreground = null;
        List out = new ArrayList();
        Iterator<? extends RunEvent> it = events.iterator();
        while (it.hasNext()) {
            RunEvent.Observed observed = (RunEvent) it.next();
            if ((observed instanceof RunEvent.Observed) && Intrinsics.areEqual(observed.getKind(), READ)) {
                foreground = appOf(observed);
            }
            if ((observed instanceof RunEvent.ModelReply) && ((RunEvent.ModelReply) observed).getActed() && tools.verb(((RunEvent.ModelReply) observed).getTool()) == Verb.TypeText && foreground != null) {
                String it2 = PACKAGE.matches(foreground) ? foreground : null;
                if (it2 != null) {
                    out.add(it2);
                }
            }
        }
        return CollectionsKt.distinct(out);
    }

    public final boolean isFinalAnswer(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return (e instanceof RunEvent.ModelReply) && ((RunEvent.ModelReply) e).getActed() && (Intrinsics.areEqual(((RunEvent.ModelReply) e).getTool(), LEGACY_FINISH) || (((RunEvent.ModelReply) e).getTool() == null && !StringsKt.isBlank(((RunEvent.ModelReply) e).getText())));
    }

    public final String answerOf(RunEvent.ModelReply r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(r.getTool(), LEGACY_FINISH)) {
            return arg(r, "answer");
        }
        String it = r.getText();
        if (StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    public final boolean actedOutward(List<? extends RunEvent> events) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(events, "events");
        List<? extends RunEvent> $this$any$iv = events;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    RunEvent.Approval approval = (RunEvent) element$iv;
                    if ((approval instanceof RunEvent.Approval) && Intrinsics.areEqual(approval.getDecision(), "allowed") && OUTWARD_RISKS.contains(approval.getRisk())) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        List<? extends RunEvent> $this$any$iv2 = events;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z2 = false;
        } else {
            for (Object element$iv2 : $this$any$iv2) {
                RunEvent.ModelReply modelReply = (RunEvent) element$iv2;
                if ((modelReply instanceof RunEvent.ModelReply) && modelReply.getActed() && Intrinsics.areEqual(modelReply.getTool(), "hand_to_user") && Intrinsics.areEqual(INSTANCE.arg(modelReply, "reason"), "payment")) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        return z2;
    }

    static {
        Iterable $this$filter$iv = ActionRisk.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ActionRisk it = (ActionRisk) element$iv$iv;
            if (it.getOutward()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ActionRisk it2 = (ActionRisk) item$iv$iv;
            destination$iv$iv2.add(it2.name());
        }
        OUTWARD_RISKS = CollectionsKt.toSet((List) destination$iv$iv2);
        READ = ObsKind.Read.getWire();
        PACKAGE = new Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$");
    }

    private final String appOf(RunEvent.Observed e) {
        Place it = e.getPlace();
        if (it == null) {
            return null;
        }
        if (!(it.getKind() == PlaceKind.App)) {
            it = null;
        }
        if (it != null) {
            return it.getName();
        }
        return null;
    }

    public final boolean stoppedAtGate(List<? extends RunEvent> events) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(events, "events");
        ListIterator<? extends RunEvent> listIterator = events.listIterator(events.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                RunEvent.Confirmation confirmation = (RunEvent) listIterator.previous();
                if ((!(confirmation instanceof RunEvent.Confirmation) || Intrinsics.areEqual(confirmation.getDecision(), "required") || Intrinsics.areEqual(confirmation.getDecision(), "mismatch")) ? false : true) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int i = iNextIndex;
        Object orNull = CollectionsKt.getOrNull(events, i);
        RunEvent.Confirmation last = orNull instanceof RunEvent.Confirmation ? (RunEvent.Confirmation) orNull : null;
        if (last == null) {
            return false;
        }
        if (!Intrinsics.areEqual(last.getDecision(), "declined") && !Intrinsics.areEqual(last.getDecision(), "declined_before")) {
            return false;
        }
        Iterable $this$any$iv = CollectionsKt.drop(events, i + 1);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            RunEvent.TaskEnded taskEnded = (RunEvent) element$iv;
            if ((taskEnded instanceof RunEvent.TaskEnded) && !Intrinsics.areEqual(taskEnded.getOutcome(), "cancelled")) {
                return true;
            }
        }
        return false;
    }

    private final String arg(RunEvent.ModelReply r, String key) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            RunFacts runFacts = this;
            Json.Default r3 = Json.Default;
            String argsJson = r.getArgsJson();
            if (argsJson == null) {
                argsJson = "";
            }
            JsonObject toJsonElement = r3.parseToJsonElement(argsJson);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            Object obj2 = toJsonElement.get(key);
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            obj = Result.constructor-impl(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
