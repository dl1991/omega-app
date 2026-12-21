package com.mibot.core.general;

import com.mibot.core.agent.Turn;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunRecords;
import com.mibot.core.record.RunSummary;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.run.RunSpec;
import com.mibot.core.tool.AgentTool;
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
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: HistoryRead.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001NB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010&J$\u0010'\u001a\u00020#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010-J.\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00102J\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002040)2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060)H\u0002J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0002J%\u0010;\u001a\n \f*\u0004\u0018\u000108082\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0002¢\u0006\u0002\u0010@J\u0018\u0010A\u001a\u0002082\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u00020\u0005H\u0002J:\u0010D\u001a\u0002HE\"\u0004\b\u0000\u0010E2\u0006\u0010F\u001a\u0002HE2\u001c\u0010.\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HE0H\u0012\u0006\u0012\u0004\u0018\u00010I0GH\u0082@¢\u0006\u0002\u0010JR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010K\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/mibot/core/general/HistoryRead;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "LIST_MAX", "", "PAGE_CHARS", "ITEM_CHARS", "OUTCOME_CHARS", "GIST_CHARS", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Ljava/time/format/DateTimeFormatter;", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "turns", "", "Lcom/mibot/core/agent/Turn;", "records", "Lcom/mibot/core/record/RunRecords;", "(Ljava/util/List;Lcom/mibot/core/record/RunRecords;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "n", "t", "offset", "(ILcom/mibot/core/agent/Turn;Lcom/mibot/core/record/RunRecords;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "Lcom/mibot/core/general/HistoryRead$Item;", "events", "Lcom/mibot/core/record/RunEvent;", HistoryRead.PROGRESS, "", "e", "Lcom/mibot/core/record/RunEvent$Criteria;", "time", "ms", "", "zone", "Ljava/time/ZoneId;", "(JLjava/time/ZoneId;)Ljava/lang/String;", "clip", "s", "max", "safe", "T", "fallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NOTE", "PROGRESS", "SOURCE", "Item", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryRead implements AgentTool {
    private static final int GIST_CHARS = 200;
    public static final int ITEM_CHARS = 2000;
    public static final int LIST_MAX = 20;
    private static final String NOTE = "note";
    public static final int OUTCOME_CHARS = 3000;
    public static final int PAGE_CHARS = 8000;
    private static final String PROGRESS = "progress";
    private static final String SOURCE = "history";
    public static final HistoryRead INSTANCE = new HistoryRead();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH);
    private static final Verb verb = Verb.HistoryRead;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef(HistoryReadKt.HISTORY_READ, Prompts.INSTANCE.tool(HistoryReadKt.HISTORY_READ, new Pair[]{TuplesKt.to("page", 8000)}), MapsKt.mapOf(new Pair[]{TuplesKt.to("turn", ToolDefKt.int$default("Which earlier turn to read: 1 = the turn just before this one, 2 = the one before that, and so on. Leave out to list the earlier turns.", 1, (Integer) null, 4, (Object) null)), TuplesKt.to("offset", ToolDefKt.int$default("Item to start from, from nextOffset of the previous call (default 0).", 0, (Integer) null, 4, (Object) null))}), CollectionsKt.emptyList());

    /* JADX INFO: renamed from: com.mibot.core.general.HistoryRead$list$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.HistoryRead", f = "HistoryRead.kt", i = {0, 0, 0, 0, 0}, l = {83}, m = "list", n = {"turns", "records", "shown", "zone", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.list(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.general.HistoryRead$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.HistoryRead", f = "HistoryRead.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {102, 103}, m = "read", n = {"this", "t", "records", "id", "n", "offset", "t", "summary", "n", "offset"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class C00001 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00001(Continuation<? super C00001> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.read(0, null, null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.general.HistoryRead$safe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.HistoryRead", f = "HistoryRead.kt", i = {0}, l = {183}, m = "safe", n = {"fallback"}, s = {"L$0"})
    static final class C00011<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00011(Continuation<? super C00011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.safe(null, null, (Continuation) this);
        }
    }

    private HistoryRead() {
    }

    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public Concurrency getConcurrency() {
        return concurrency;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getConfig().getRunRecords() == null) {
            return false;
        }
        RunSpec runSpec = ctx.getConfig().getRunSpec();
        Iterable priorTurns = runSpec != null ? runSpec.getPriorTurns() : null;
        if (priorTurns == null) {
            priorTurns = CollectionsKt.emptyList();
        }
        Iterable $this$any$iv = priorTurns;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                Turn it = (Turn) element$iv;
                if (it.getRunId() != null) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        RunSpec runSpec = ctx.getConfig().getRunSpec();
        Intrinsics.checkNotNull(runSpec);
        List<Turn> listAsReversed = CollectionsKt.asReversed(runSpec.getPriorTurns());
        RunRecords records = ctx.getConfig().getRunRecords();
        Intrinsics.checkNotNull(records);
        Integer n = a.int("turn", 1, Integer.MAX_VALUE);
        Integer numInt = a.int("offset", 0, Integer.MAX_VALUE);
        int offset = numInt != null ? numInt.intValue() : 0;
        if (n == null) {
            return list(listAsReversed, records, continuation);
        }
        Turn turn = (Turn) CollectionsKt.getOrNull(listAsReversed, n.intValue() - 1);
        return turn == null ? ToolResultsKt.fail$default("turn_not_found", Feedback.INSTANCE.format("history.turn_not_found", new Pair[]{TuplesKt.to("count", Boxing.boxInt(listAsReversed.size()))}), false, 4, (Object) null) : read(n.intValue(), turn, records, offset, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0090  */
    /* JADX WARN: Code duplicated, block: B:18:0x009f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00c6 -> B:22:0x00cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00d5 -> B:24:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object list(java.util.List<com.mibot.core.agent.Turn> r34, com.mibot.core.record.RunRecords r35, kotlin.coroutines.Continuation<? super com.mibot.core.tool.ToolExecution> r36) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.general.HistoryRead.list(java.util.List, com.mibot.core.record.RunRecords, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit list$lambda$6(List $shown, List $turns, List $summaries, ZoneId $zone, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        List $this$mapIndexed$iv = $shown;
        int $i$f$mapIndexed = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
        int $i$f$mapIndexedTo = 0;
        int index$iv$iv = 0;
        for (Iterator it = $this$mapIndexedTo$iv$iv.iterator(); it.hasNext(); it = it) {
            Object item$iv$iv = it.next();
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn t = (Turn) item$iv$iv;
            RunSummary summary = (RunSummary) $summaries.get(index$iv$iv);
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
            int $i$f$mapIndexed2 = $i$f$mapIndexed;
            Iterable $this$mapIndexedTo$iv$iv2 = $this$mapIndexedTo$iv$iv;
            JsonElementBuildersKt.put(builder$iv, "turn", Integer.valueOf(index$iv$iv + 1));
            int $i$f$mapIndexedTo2 = $i$f$mapIndexedTo;
            JsonElementBuildersKt.put(builder$iv, "said", INSTANCE.clip(t.getUserText(), 200));
            JsonElementBuildersKt.put(builder$iv, "status", t.getStatus());
            JsonElementBuildersKt.put(builder$iv, "outcome", INSTANCE.clip(t.getOutcome(), 200));
            if (summary != null) {
                HistoryRead historyRead = INSTANCE;
                long startedAtMs = summary.getStartedAtMs();
                Intrinsics.checkNotNull($zone);
                JsonElementBuildersKt.put(builder$iv, "time", historyRead.time(startedAtMs, $zone));
            }
            JsonElementBuildersKt.put(builder$iv, "recorded", Boolean.valueOf(summary != null));
            destination$iv$iv.add(builder$iv.build());
            index$iv$iv = index$iv$iv2;
            $i$f$mapIndexedTo = $i$f$mapIndexedTo2;
            $i$f$mapIndexed = $i$f$mapIndexed2;
            $this$mapIndexed$iv = $this$mapIndexed$iv2;
            $this$mapIndexedTo$iv$iv = $this$mapIndexedTo$iv$iv2;
        }
        $this$okObj.put("turns", new JsonArray((List) destination$iv$iv));
        if ($turns.size() > $shown.size()) {
            JsonElementBuildersKt.put($this$okObj, "older", Integer.valueOf($turns.size() - $shown.size()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:35:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
    /* JADX WARN: Code duplicated, block: B:43:0x0162  */
    /* JADX WARN: Code duplicated, block: B:45:0x0174  */
    /* JADX WARN: Code duplicated, block: B:46:0x0179  */
    /* JADX WARN: Code duplicated, block: B:48:0x0197  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object read(int i, Turn turn, RunRecords runRecords, int i2, Continuation<? super ToolExecution> continuation) {
        C00001 c00001;
        HistoryRead historyRead;
        Turn t;
        int offset;
        int n;
        RunRecords records;
        String id;
        RunSummary runSummary;
        int n2;
        Object objSafe;
        RunSummary summary;
        List<Item> listEmptyList;
        int offset2;
        RunSummary summary2;
        Turn t2;
        Object objSafe2;
        Turn t3;
        HistoryRead historyRead2;
        final List page;
        int chars;
        Collection destination$iv$iv;
        Item item;
        ObsKind obsKind;
        Observation observation;
        Trust trust;
        if (continuation instanceof C00001) {
            c00001 = (C00001) continuation;
            if ((c00001.label & Integer.MIN_VALUE) != 0) {
                c00001.label -= Integer.MIN_VALUE;
            } else {
                c00001 = new C00001(continuation);
            }
        } else {
            c00001 = new C00001(continuation);
        }
        Object $result = c00001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00001.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                historyRead = this;
                t = turn;
                offset = i2;
                n = i;
                records = runRecords;
                id = t.getRunId();
                if (id != null) {
                    HistoryRead historyRead3 = INSTANCE;
                    HistoryRead$read$summary$1$1 historyRead$read$summary$1$1 = new HistoryRead$read$summary$1$1(records, id, null);
                    c00001.L$0 = historyRead;
                    c00001.L$1 = t;
                    c00001.L$2 = records;
                    c00001.L$3 = id;
                    c00001.I$0 = n;
                    c00001.I$1 = offset;
                    c00001.label = 1;
                    objSafe = historyRead3.safe(null, historyRead$read$summary$1$1, c00001);
                    if (objSafe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    runSummary = (RunSummary) objSafe;
                    n2 = n;
                } else {
                    runSummary = null;
                    n2 = n;
                }
                summary = runSummary;
                if (summary != null) {
                    List listEmptyList2 = CollectionsKt.emptyList();
                    HistoryRead$read$items$1 historyRead$read$items$1 = new HistoryRead$read$items$1(records, id, null);
                    c00001.L$0 = t;
                    c00001.L$1 = summary;
                    c00001.L$2 = historyRead;
                    c00001.L$3 = null;
                    c00001.I$0 = n2;
                    c00001.I$1 = offset;
                    c00001.label = 2;
                    objSafe2 = historyRead.safe(listEmptyList2, historyRead$read$items$1, c00001);
                    if (objSafe2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    offset2 = offset;
                    t3 = t;
                    historyRead2 = historyRead;
                    listEmptyList = historyRead2.items((List) objSafe2);
                    summary2 = summary;
                    t2 = t3;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    offset2 = offset;
                    summary2 = summary;
                    t2 = t;
                }
                page = new ArrayList();
                chars = 0;
                for (Item item2 : CollectionsKt.drop(listEmptyList, offset2)) {
                    if (page.isEmpty() && item2.getText().length() + chars > 8000) {
                        int chars2 = page.size();
                        final int next = offset2 + chars2;
                        final int i3 = n2;
                        final Turn turn2 = t2;
                        final RunSummary runSummary2 = summary2;
                        final List<Item> list = listEmptyList;
                        final int i4 = offset2;
                        JsonObject content = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.HistoryRead$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return HistoryRead.read$lambda$13(i3, turn2, runSummary2, list, page, next, i4, (JsonObjectBuilder) obj);
                            }
                        });
                        List $this$forEach$iv$iv$iv = page;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                            item = (Item) element$iv$iv;
                            obsKind = item.getObsKind();
                            if (obsKind != null) {
                                String text = item.getText();
                                String where = item.getWhere();
                                if (item.getUntrusted()) {
                                    trust = Trust.Untrusted;
                                } else {
                                    trust = Trust.Trusted;
                                }
                                observation = new Observation(obsKind, text, SOURCE, (Place) null, where, (List) null, trust, (String) null, (InputHints) null, 0, 0L, 0, 4008, (DefaultConstructorMarker) null);
                            } else {
                                observation = null;
                            }
                            if (observation != null) {
                                destination$iv$iv.add(observation);
                            }
                        }
                        List observations = (List) destination$iv$iv;
                        return new ToolExecution(content, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, observations, (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
                    }
                    page.add(item2);
                    chars += item2.getText().length();
                }
                int chars3 = page.size();
                final int next2 = offset2 + chars3;
                final int i5 = n2;
                final Turn turn3 = t2;
                final RunSummary runSummary3 = summary2;
                final List list2 = listEmptyList;
                final int i6 = offset2;
                JsonObject content2 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.HistoryRead$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HistoryRead.read$lambda$13(i5, turn3, runSummary3, list2, page, next2, i6, (JsonObjectBuilder) obj);
                    }
                });
                List $this$forEach$iv$iv$iv2 = page;
                destination$iv$iv = new ArrayList();
                while (r10.hasNext()) {
                    item = (Item) element$iv$iv;
                    obsKind = item.getObsKind();
                    if (obsKind != null) {
                        String text2 = item.getText();
                        String where2 = item.getWhere();
                        if (item.getUntrusted()) {
                            trust = Trust.Untrusted;
                        } else {
                            trust = Trust.Trusted;
                        }
                        observation = new Observation(obsKind, text2, SOURCE, (Place) null, where2, (List) null, trust, (String) null, (InputHints) null, 0, 0L, 0, 4008, (DefaultConstructorMarker) null);
                    } else {
                        observation = null;
                    }
                    if (observation != null) {
                        destination$iv$iv.add(observation);
                    }
                }
                List observations2 = (List) destination$iv$iv;
                return new ToolExecution(content2, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, observations2, (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
            case 1:
                offset = c00001.I$1;
                n = c00001.I$0;
                id = (String) c00001.L$3;
                records = (RunRecords) c00001.L$2;
                t = (Turn) c00001.L$1;
                historyRead = (HistoryRead) c00001.L$0;
                ResultKt.throwOnFailure($result);
                objSafe = $result;
                runSummary = (RunSummary) objSafe;
                n2 = n;
                summary = runSummary;
                if (summary != null) {
                    List listEmptyList3 = CollectionsKt.emptyList();
                    HistoryRead$read$items$1 historyRead$read$items$2 = new HistoryRead$read$items$1(records, id, null);
                    c00001.L$0 = t;
                    c00001.L$1 = summary;
                    c00001.L$2 = historyRead;
                    c00001.L$3 = null;
                    c00001.I$0 = n2;
                    c00001.I$1 = offset;
                    c00001.label = 2;
                    objSafe2 = historyRead.safe(listEmptyList3, historyRead$read$items$2, c00001);
                    if (objSafe2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    offset2 = offset;
                    t3 = t;
                    historyRead2 = historyRead;
                    listEmptyList = historyRead2.items((List) objSafe2);
                    summary2 = summary;
                    t2 = t3;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    offset2 = offset;
                    summary2 = summary;
                    t2 = t;
                }
                page = new ArrayList();
                chars = 0;
                while (r8.hasNext()) {
                    if (page.isEmpty()) {
                    }
                    page.add(item2);
                    chars += item2.getText().length();
                }
                int chars4 = page.size();
                final int next3 = offset2 + chars4;
                final int i7 = n2;
                final Turn turn4 = t2;
                final RunSummary runSummary4 = summary2;
                final List list3 = listEmptyList;
                final int i8 = offset2;
                JsonObject content3 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.HistoryRead$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HistoryRead.read$lambda$13(i7, turn4, runSummary4, list3, page, next3, i8, (JsonObjectBuilder) obj);
                    }
                });
                List $this$forEach$iv$iv$iv3 = page;
                destination$iv$iv = new ArrayList();
                while (r10.hasNext()) {
                    item = (Item) element$iv$iv;
                    obsKind = item.getObsKind();
                    if (obsKind != null) {
                        String text3 = item.getText();
                        String where3 = item.getWhere();
                        if (item.getUntrusted()) {
                            trust = Trust.Untrusted;
                        } else {
                            trust = Trust.Trusted;
                        }
                        observation = new Observation(obsKind, text3, SOURCE, (Place) null, where3, (List) null, trust, (String) null, (InputHints) null, 0, 0L, 0, 4008, (DefaultConstructorMarker) null);
                    } else {
                        observation = null;
                    }
                    if (observation != null) {
                        destination$iv$iv.add(observation);
                    }
                }
                List observations3 = (List) destination$iv$iv;
                return new ToolExecution(content3, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, observations3, (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
            case 2:
                offset2 = c00001.I$1;
                n2 = c00001.I$0;
                historyRead2 = (HistoryRead) c00001.L$2;
                summary = (RunSummary) c00001.L$1;
                t3 = (Turn) c00001.L$0;
                ResultKt.throwOnFailure($result);
                objSafe2 = $result;
                listEmptyList = historyRead2.items((List) objSafe2);
                summary2 = summary;
                t2 = t3;
                page = new ArrayList();
                chars = 0;
                while (r8.hasNext()) {
                    if (page.isEmpty()) {
                    }
                    page.add(item2);
                    chars += item2.getText().length();
                }
                int chars5 = page.size();
                final int next4 = offset2 + chars5;
                final int i9 = n2;
                final Turn turn5 = t2;
                final RunSummary runSummary5 = summary2;
                final List list4 = listEmptyList;
                final int i10 = offset2;
                JsonObject content4 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.HistoryRead$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HistoryRead.read$lambda$13(i9, turn5, runSummary5, list4, page, next4, i10, (JsonObjectBuilder) obj);
                    }
                });
                List $this$forEach$iv$iv$iv4 = page;
                destination$iv$iv = new ArrayList();
                while (r10.hasNext()) {
                    item = (Item) element$iv$iv;
                    obsKind = item.getObsKind();
                    if (obsKind != null) {
                        String text4 = item.getText();
                        String where4 = item.getWhere();
                        if (item.getUntrusted()) {
                            trust = Trust.Untrusted;
                        } else {
                            trust = Trust.Trusted;
                        }
                        observation = new Observation(obsKind, text4, SOURCE, (Place) null, where4, (List) null, trust, (String) null, (InputHints) null, 0, 0L, 0, 4008, (DefaultConstructorMarker) null);
                    } else {
                        observation = null;
                    }
                    if (observation != null) {
                        destination$iv$iv.add(observation);
                    }
                }
                List observations4 = (List) destination$iv$iv;
                return new ToolExecution(content4, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, observations4, (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$13(int $n, Turn $t, RunSummary $summary, List $items, List $page, int $next, int $offset, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "turn", Integer.valueOf($n));
        JsonElementBuildersKt.put($this$okObj, "said", $t.getUserText());
        JsonElementBuildersKt.put($this$okObj, "status", $t.getStatus());
        JsonElementBuildersKt.put($this$okObj, "outcome", INSTANCE.clip($t.getOutcome(), OUTCOME_CHARS));
        if (!$t.getSteers().isEmpty()) {
            Iterable $this$map$iv = $t.getSteers();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(INSTANCE.clip((String) item$iv$iv, 200)));
            }
            $this$okObj.put("userAddedDuringTask", new JsonArray((List) destination$iv$iv));
        }
        if ($summary != null) {
            HistoryRead historyRead = INSTANCE;
            long startedAtMs = $summary.getStartedAtMs();
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
            JsonElementBuildersKt.put($this$okObj, "time", historyRead.time(startedAtMs, zoneIdSystemDefault));
        }
        JsonElementBuildersKt.put($this$okObj, "recorded", Boolean.valueOf($summary != null));
        if ($summary == null) {
            JsonElementBuildersKt.put($this$okObj, "message", Feedback.INSTANCE.get("history.not_recorded"));
        } else {
            JsonElementBuildersKt.put($this$okObj, "totalItems", Integer.valueOf($items.size()));
            List $this$mapIndexed$iv = $page;
            int $i$f$mapIndexed = 0;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv2 : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) item$iv$iv2;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
                int $i$f$mapIndexed2 = $i$f$mapIndexed;
                JsonElementBuildersKt.put(builder$iv, "n", Integer.valueOf($offset + index$iv$iv));
                JsonElementBuildersKt.put(builder$iv, "kind", item.getKind());
                String it = item.getWhere();
                if (it != null) {
                    JsonElementBuildersKt.put(builder$iv, "where", it);
                }
                JsonElementBuildersKt.put(builder$iv, "text", item.getUntrusted() ? Untrusted.INSTANCE.wrap(item.getText()) : item.getText());
                destination$iv$iv2.add(builder$iv.build());
                index$iv$iv = index$iv$iv2;
                $i$f$mapIndexed = $i$f$mapIndexed2;
                $this$mapIndexed$iv = $this$mapIndexed$iv2;
            }
            $this$okObj.put("items", new JsonArray((List) destination$iv$iv2));
            if ($next < $items.size()) {
                JsonElementBuildersKt.put($this$okObj, "nextOffset", Integer.valueOf($next));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/general/HistoryRead$Item;", "", "kind", "", "text", "where", "untrusted", "", "obsKind", "Lcom/mibot/core/observation/ObsKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/mibot/core/observation/ObsKind;)V", "getKind", "()Ljava/lang/String;", "getText", "getWhere", "getUntrusted", "()Z", "getObsKind", "()Lcom/mibot/core/observation/ObsKind;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Item {
        private final String kind;
        private final ObsKind obsKind;
        private final String text;
        private final boolean untrusted;
        private final String where;

        public Item(String kind, String text, String where, boolean untrusted, ObsKind obsKind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
            this.where = where;
            this.untrusted = untrusted;
            this.obsKind = obsKind;
        }

        public final String getKind() {
            return this.kind;
        }

        public final ObsKind getObsKind() {
            return this.obsKind;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getUntrusted() {
            return this.untrusted;
        }

        public final String getWhere() {
            return this.where;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<Item> items(List<? extends RunEvent> events) {
        Iterable $this$mapNotNull$iv;
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        String name;
        Set seen = new LinkedHashSet();
        List<? extends RunEvent> $this$mapNotNull$iv2 = events;
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv2) {
            RunEvent.ModelReply modelReply = (RunEvent) element$iv$iv$iv;
            boolean z = true;
            Object item = null;
            if (modelReply instanceof RunEvent.ModelReply) {
                String it = StringsKt.trim(modelReply.getText()).toString();
                if (modelReply.getActed() && modelReply.getTool() != null) {
                    if (!(it.length() > 0) || !seen.add(it)) {
                    }
                    if (!z) {
                        it = null;
                    }
                    if (it != null) {
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        item = new Item(NOTE, INSTANCE.clip(it, ITEM_CHARS), null, false, null);
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    } else {
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    }
                }
                z = false;
                if (!z) {
                    it = null;
                }
                if (it != null) {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    item = new Item(NOTE, INSTANCE.clip(it, ITEM_CHARS), null, false, null);
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                } else {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                }
            } else {
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                if (modelReply instanceof RunEvent.Observed) {
                    String it2 = StringsKt.trim(((RunEvent.Observed) modelReply).getText()).toString();
                    if (!((it2.length() > 0) && seen.add(it2))) {
                        it2 = null;
                    }
                    if (it2 != null) {
                        Observation o = ((RunEvent.Observed) modelReply).observation();
                        String wire = o.getKind().getWire();
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        String strClip = INSTANCE.clip(it2, ITEM_CHARS);
                        String title = o.getTitle();
                        if (title == null) {
                            Place place = o.getPlace();
                            name = place != null ? place.getName() : null;
                        } else {
                            name = title;
                        }
                        item = new Item(wire, strClip, name, ((RunEvent.Observed) modelReply).getUntrusted(), o.getKind());
                    } else {
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    }
                } else {
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    if (modelReply instanceof RunEvent.Criteria) {
                        String it3 = INSTANCE.progress((RunEvent.Criteria) modelReply);
                        if (!((it3.length() > 0) && seen.add(it3))) {
                            it3 = null;
                        }
                        if (it3 != null) {
                            item = new Item(PROGRESS, INSTANCE.clip(it3, ITEM_CHARS), null, false, null);
                        }
                    }
                }
            }
            if (item != null) {
                Object it$iv$iv = item;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
        }
        return (List) destination$iv$iv;
    }

    private final String progress(RunEvent.Criteria e) {
        StringBuilder $this$progress_u24lambda_u2425 = new StringBuilder();
        if (!e.getCriteria().isEmpty()) {
            $this$progress_u24lambda_u2425.append("Acceptance: ").append(CollectionsKt.joinToString$default(e.getCriteria(), "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        RunEvent.Progress p = e.getProgress();
        if (p != null) {
            if ($this$progress_u24lambda_u2425.length() > 0) {
                $this$progress_u24lambda_u2425.append('\n');
            }
            $this$progress_u24lambda_u2425.append("Confirmed progress: ").append(p.getName());
            if (p.getDone() != null) {
                $this$progress_u24lambda_u2425.append(' ').append(p.getDone().intValue());
            }
            if (p.getTotal() != null) {
                $this$progress_u24lambda_u2425.append('/').append(p.getTotal().intValue());
            }
            String it = p.getBoundary();
            if (it != null) {
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it != null) {
                    $this$progress_u24lambda_u2425.append("; boundary: ").append(it);
                }
            }
        }
        if (e.getComplete()) {
            if ($this$progress_u24lambda_u2425.length() > 0) {
                $this$progress_u24lambda_u2425.append('\n');
            }
            $this$progress_u24lambda_u2425.append("All acceptance criteria were reported met.");
        }
        return $this$progress_u24lambda_u2425.toString();
    }

    private final String time(long ms, ZoneId zone) {
        return TIME.format(Instant.ofEpochMilli(ms).atZone(zone));
    }

    private final String clip(String s, int max) {
        if (s.length() <= max) {
            return s;
        }
        return StringsKt.take(s, max - 1) + "…";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object safe(T t, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C00011 c00011;
        Object objInvoke;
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
        Object obj = c00011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00011.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    c00011.L$0 = t;
                    c00011.label = 1;
                    objInvoke = function1.invoke(c00011);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    t = (T) c00011.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return t;
        }
    }
}
