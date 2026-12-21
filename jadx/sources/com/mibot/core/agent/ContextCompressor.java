package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.context.StepSummary;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContextCompressor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 U2\u00020\u0001:\u0003STUB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\"\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020\u0005JK\u0010#\u001a\u00020$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0005¢\u0006\u0002\u0010)J&\u0010*\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u0005J\"\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010,\u001a\u0004\u0018\u00010\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J&\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J.\u0010/\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u00100\u001a\u0002012\u0006\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0007H\u0002J&\u00102\u001a\u00020$2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u00104\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0016\u00105\u001a\u0002062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0016\u00108\u001a\u00020\u00072\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0016\u0010:\u001a\u00020\u001f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u001eH\u0002J\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020<H\u0002J\u0016\u0010?\u001a\u00020<2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u001e2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0018\u0010C\u001a\u0004\u0018\u00010<2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u001fH\u0002J&\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020I2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0012\u0010J\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J\u0014\u0010M\u001a\u0004\u0018\u00010<2\b\u0010N\u001a\u0004\u0018\u00010BH\u0002J\u0010\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020<H\u0002J\u0012\u0010Q\u001a\u0004\u0018\u00010B2\u0006\u0010R\u001a\u00020<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/mibot/core/agent/ContextCompressor;", "", "tools", "Lcom/mibot/core/tool/ToolIndex;", "keepRecent", "", "structured", "", "diffScreens", "triggerOverride", "<init>", "(Lcom/mibot/core/tool/ToolIndex;IZZLjava/lang/Integer;)V", "Ljava/lang/Integer;", "observed", "", "Ljava/lang/Double;", "scale", "getScale$core", "()D", "views", "Ljava/util/HashMap;", "Lcom/mibot/core/agent/ContextCompressor$View;", "Lkotlin/collections/HashMap;", "calibrate", "", "estimated", "actual", "forget", "tokens", "ms", "", "Lcom/mibot/core/model/Message;", "current", "history", "contextTokens", "compress", "Lcom/mibot/core/agent/Compressed;", "currentTokens", "aggressive", "fixedOverhead", "maxImages", "(Ljava/util/List;ILjava/lang/Integer;ZII)Lcom/mibot/core/agent/Compressed;", "overflow", "valid", "v", "sent", "view", "compact", "limits", "Lcom/mibot/core/agent/ContextLimits;", "fold", "pruned", "keep", "screenKind", "Lcom/mibot/core/agent/ContextCompressor$ScreenKind;", "round", "selfContained", AppsAfterTask.KEY_KEPT, ShellService.KEY_COPY_SUMMARY, "lines", "", "notice", "text", "goal", "head", "okResults", "Lkotlinx/serialization/json/JsonObject;", "said", "isPinnedContext", "m", "line", "step", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", "outcome", "r", "Lcom/mibot/core/model/Part$ToolResult;", "target", "args", "clip", "s", "parse", "json", "View", "ScreenKind", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextCompressor {
    public static final int AGGRESSIVE_KEEP = 6;
    private static final String APPLIED = "applied";
    private static final String FAILED = "failed";
    private static final int GOAL_LIMIT = 120;
    public static final String HEADER = "Earlier steps (compressed):";
    private static final String NO_RESULT = "no result";
    public static final String SUMMARY_REMINDER = "Only the latest user message is the current task, and the tools are still available; earlier user messages are for reference only.";
    private static final String SUMMARY_SOURCE = "earlier steps";
    private static final int TARGET_LIMIT = 20;
    public static final double UNCALIBRATED_SCALE = 1.2d;
    private static final String UNCHANGED = "no change";
    private final boolean diffScreens;
    private final int keepRecent;
    private Double observed;
    private final boolean structured;
    private final ToolIndex tools;
    private final Integer triggerOverride;
    private final HashMap<Integer, View> views;
    private static final Regex CODE = new Regex("[a-z][a-z0-9_:]{0,63}");
    private static final Set<Verb> OBSERVATIONS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements});
    private static final Set<Verb> PINNED_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.HandToUser, Verb.AskUser, Verb.RequestConfirmation});
    private static final List<String> TARGET_KEYS = CollectionsKt.listOf((Object[]) new String[]{"target", "text", MainScreenWatch.KEY_PACKAGE, SearchIntents.EXTRA_QUERY, "direction", "key", HintConstants.AUTOFILL_HINT_NAME, "ref", "seconds"});

    public ContextCompressor(ToolIndex tools, int keepRecent, boolean structured, boolean diffScreens, Integer triggerOverride) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.tools = tools;
        this.keepRecent = keepRecent;
        this.structured = structured;
        this.diffScreens = diffScreens;
        this.triggerOverride = triggerOverride;
        this.views = new HashMap<>();
    }

    public /* synthetic */ ContextCompressor(ToolIndex toolIndex, int i, boolean z, boolean z2, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolIndex, (i2 & 2) != 0 ? 12 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : num);
    }

    public final double getScale$core() {
        Double d = this.observed;
        if (d != null) {
            return RangesKt.coerceAtLeast(d.doubleValue(), 1.2d);
        }
        return 1.2d;
    }

    /* JADX INFO: compiled from: ContextCompressor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/ContextCompressor$View;", "", "covered", "", "Lcom/mibot/core/model/Message;", "base", "folded", "", "aggressive", "", "<init>", "(Ljava/util/List;Ljava/util/List;IZ)V", "getCovered", "()Ljava/util/List;", "getBase", "getFolded", "()I", "getAggressive", "()Z", "estimate", "getEstimate", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class View {
        private final boolean aggressive;
        private final List<Message> base;
        private final List<Message> covered;
        private final int estimate;
        private final int folded;

        public View(List<Message> covered, List<Message> base, int folded, boolean aggressive) {
            Intrinsics.checkNotNullParameter(covered, "covered");
            Intrinsics.checkNotNullParameter(base, "base");
            this.covered = covered;
            this.base = base;
            this.folded = folded;
            this.aggressive = aggressive;
            this.estimate = TokenEstimate.INSTANCE.of(this.base);
        }

        public final boolean getAggressive() {
            return this.aggressive;
        }

        public final List<Message> getBase() {
            return this.base;
        }

        public final List<Message> getCovered() {
            return this.covered;
        }

        public final int getFolded() {
            return this.folded;
        }

        public final int getEstimate() {
            return this.estimate;
        }
    }

    public final void calibrate(int estimated, int actual) {
        this.observed = Double.valueOf(TokenEstimate.INSTANCE.calibrated(this.observed, estimated, actual));
    }

    public final void forget() {
        this.views.clear();
    }

    private final double tokens(List<Message> ms) {
        return ((double) TokenEstimate.INSTANCE.of(ms)) * getScale$core();
    }

    public final List<Message> current(List<Message> history, int contextTokens) {
        Intrinsics.checkNotNullParameter(history, "history");
        return sent(valid(this.views.get(Integer.valueOf(contextTokens)), history), history);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    public final Compressed compress(List<Message> history, int contextTokens, Integer currentTokens, boolean aggressive, int fixedOverhead, int maxImages) {
        int trigger;
        Intrinsics.checkNotNullParameter(history, "history");
        ContextLimits limits = ContextLimits.INSTANCE.of(contextTokens, this.triggerOverride);
        View last = this.views.get(Integer.valueOf(contextTokens));
        View view = valid(last, history);
        List<Message> listSent = sent(view, history);
        int size = currentTokens != null ? currentTokens.intValue() : UsageMeter.of$default(UsageMeter.INSTANCE, listSent, fixedOverhead, getScale$core(), null, 8, null);
        if (view != 0) {
            trigger = RangesKt.coerceAtMost(Math.max(limits.getTrigger(), UsageMeter.INSTANCE.estimate(view.getEstimate() + fixedOverhead, getScale$core()) + limits.getMargin()), limits.getUsable());
        } else {
            trigger = limits.getTrigger();
        }
        boolean compact = true;
        if (last == null || view != 0) {
            if (aggressive) {
                if (view != 0 && view.getAggressive()) {
                    if (size <= trigger) {
                        compact = false;
                    }
                }
            } else if (size <= trigger) {
                compact = false;
            }
        }
        if (!compact) {
            return new Compressed(HistoryPruner.INSTANCE.limitImages(listSent, maxImages), view != 0 ? view.getFolded() : 0, 0, false, 12, null);
        }
        View next = compact(history, limits, fixedOverhead, aggressive);
        this.views.put(Integer.valueOf(contextTokens), next);
        return new Compressed(HistoryPruner.INSTANCE.limitImages(next.getBase(), maxImages), next.getFolded(), 0, true, 4, null);
    }

    public static /* synthetic */ boolean overflow$default(ContextCompressor contextCompressor, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return contextCompressor.overflow(list, i, i2);
    }

    public final boolean overflow(List<Message> history, int contextTokens, int fixedOverhead) {
        Intrinsics.checkNotNullParameter(history, "history");
        List<Message> listSent = sent(valid(this.views.get(Integer.valueOf(contextTokens)), history), history);
        View next = compact(history, ContextLimits.INSTANCE.of(contextTokens, this.triggerOverride), fixedOverhead, true);
        if (next.getEstimate() >= TokenEstimate.INSTANCE.of(listSent)) {
            return false;
        }
        this.views.put(Integer.valueOf(contextTokens), next);
        return true;
    }

    private final View valid(View v, List<Message> history) {
        if (v != null) {
            boolean z = false;
            if (v.getCovered().size() <= history.size() && Intrinsics.areEqual(history.subList(0, v.getCovered().size()), v.getCovered())) {
                z = true;
            }
            if (z) {
                return v;
            }
            return null;
        }
        return null;
    }

    private final List<Message> sent(View view, List<Message> history) {
        return view == null ? CollectionsKt.toList(history) : CollectionsKt.plus((Collection) view.getBase(), (Iterable) history.subList(view.getCovered().size(), history.size()));
    }

    private final View compact(List<Message> history, ContextLimits limits, int fixedOverhead, boolean aggressive) {
        int overhead = UsageMeter.INSTANCE.estimate(fixedOverhead, getScale$core());
        int target = limits.getTarget() - overhead;
        final int window = limits.getUsable() - overhead;
        Sequence<Compressed> ladder = SequencesKt.sequence(new ContextCompressor$compact$ladder$1(aggressive, history, this, null));
        Compressed chosen = new Compressed(history, 0, 0, false, 12, null);
        for (Compressed c : ladder) {
            chosen = c;
            if (tokens(c.getMessages()) <= target) {
                break;
            }
        }
        if (tokens(chosen.getMessages()) > window) {
            chosen = Compressed.copy$default(chosen, HistoryPruner.INSTANCE.shrinkOversized(chosen.getMessages(), new Function1() { // from class: com.mibot.core.agent.ContextCompressor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ContextCompressor.compact$lambda$2(this.f$0, window, (List) obj));
                }
            }), 0, 0, false, 14, null);
        }
        return new View(CollectionsKt.toList(history), CollectionsKt.toList(chosen.getMessages()), chosen.getFoldedSteps(), aggressive);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean compact$lambda$2(ContextCompressor this$0, int $window, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.tokens(it) <= ((double) $window);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:123:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:128:0x0309  */
    /* JADX WARN: Code duplicated, block: B:130:0x0315  */
    /* JADX WARN: Code duplicated, block: B:131:0x031b  */
    /* JADX WARN: Code duplicated, block: B:135:0x033c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0341  */
    /* JADX WARN: Code duplicated, block: B:159:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:160:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x0133  */
    /* JADX WARN: Code duplicated, block: B:52:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v26, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r2v18 */
    public final Compressed fold(List<Message> pruned, int keep, boolean aggressive) {
        int i;
        int iIntValue;
        ArrayList arrayList;
        boolean z;
        Object objValueOf;
        int iIntValue2;
        List<Message> listSubList;
        ArrayList arrayList2;
        Part.ToolCall toolCall;
        Set<Verb> set;
        ToolIndex toolIndex;
        String name;
        int i2;
        Ref.ObjectRef objectRef;
        ArrayList arrayList3;
        List<Message> list;
        boolean z2;
        int i3;
        int i4;
        Object objValueOf2;
        boolean z3;
        IntRange indices = CollectionsKt.getIndices(pruned);
        ArrayList arrayList4 = new ArrayList();
        for (Integer num : indices) {
            if (pruned.get(num.intValue()).getRole() == Role.Assistant) {
                arrayList4.add(num);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (arrayList5.isEmpty()) {
            return new Compressed(pruned, 0, 0, false, 12, null);
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : arrayList6) {
            List<Part> parts = pruned.get(((Number) obj).intValue()).getParts();
            if (!(parts instanceof Collection) || !parts.isEmpty()) {
                Iterator it = parts.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    }
                    if (((Part) it.next()) instanceof Part.ToolCall) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
            }
            if (z3) {
                arrayList7.add(obj);
            }
        }
        ArrayList arrayList8 = arrayList7;
        if (arrayList8.size() <= keep) {
            return new Compressed(pruned, 0, 0, false, 12, null);
        }
        int iIntValue3 = ((Number) arrayList8.get(arrayList8.size() - keep)).intValue();
        ArrayList arrayList9 = arrayList5;
        int i5 = 0;
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
        int i6 = 0;
        for (Object obj2 : arrayList9) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue4 = ((Number) obj2).intValue();
            ArrayList arrayList11 = arrayList9;
            int i8 = i6 + 1;
            if (i8 >= 0) {
                i3 = i5;
                i4 = i8 < arrayList5.size() ? 1 : 0;
                if (i4 != 0) {
                    objValueOf2 = arrayList5.get(i8);
                } else {
                    objValueOf2 = Integer.valueOf(pruned.size());
                }
                arrayList10.add(pruned.subList(iIntValue4, ((Number) objValueOf2).intValue()));
                i6 = i7;
                arrayList9 = arrayList11;
                i5 = i3;
            } else {
                i3 = i5;
            }
            if (i4 != 0) {
                objValueOf2 = arrayList5.get(i8);
            } else {
                objValueOf2 = Integer.valueOf(pruned.size());
            }
            arrayList10.add(pruned.subList(iIntValue4, ((Number) objValueOf2).intValue()));
            i6 = i7;
            arrayList9 = arrayList11;
            i5 = i3;
        }
        ArrayList arrayList12 = arrayList10;
        ArrayList arrayList13 = arrayList12;
        ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList13, 10));
        Iterator it2 = arrayList13.iterator();
        while (it2.hasNext()) {
            arrayList14.add(screenKind((List) it2.next()));
        }
        ArrayList arrayList15 = arrayList14;
        ArrayList arrayList16 = arrayList5;
        if ((arrayList16 instanceof Collection) && arrayList16.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            Iterator it3 = arrayList16.iterator();
            while (it3.hasNext()) {
                if ((((Number) it3.next()).intValue() < iIntValue3 ? 1 : 0) != 0 && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i9 = i;
        if (aggressive || !this.diffScreens || selfContained(pruned.subList(iIntValue3, pruned.size()))) {
            iIntValue = -1;
        } else {
            Object obj3 = null;
            for (Integer num2 : RangesKt.until(0, i9)) {
                arrayList12 = arrayList12;
                if (arrayList15.get(num2.intValue()) == ScreenKind.FULL) {
                    obj3 = num2;
                }
            }
            Integer num3 = (Integer) obj3;
            iIntValue = num3 != null ? num3.intValue() : -1;
        }
        int i10 = iIntValue;
        ArrayList arrayList17 = new ArrayList(pruned.subList(0, ((Number) CollectionsKt.first((List) arrayList5)).intValue()));
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        int i11 = 0;
        StepSummary next = null;
        int i12 = 0;
        ArrayList arrayList18 = new ArrayList();
        for (Object obj4 : arrayList5) {
            int i13 = i9;
            if ((((Number) obj4).intValue() < iIntValue3 ? 1 : 0) == 0) {
                break;
            }
            arrayList18.add(obj4);
            i9 = i13;
        }
        ArrayList arrayList19 = arrayList18;
        int i14 = 0;
        int i15 = 0;
        for (Object obj5 : arrayList19) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ArrayList arrayList20 = arrayList19;
            int iIntValue5 = ((Number) obj5).intValue();
            int i17 = i14;
            int i18 = i15 + 1;
            if (i18 >= 0) {
                arrayList = arrayList8;
                z = i18 < arrayList5.size();
                if (z) {
                    objValueOf = arrayList5.get(i18);
                } else {
                    objValueOf = Integer.valueOf(pruned.size());
                }
                iIntValue2 = ((Number) objValueOf).intValue();
                listSubList = pruned.subList(iIntValue5, iIntValue2);
                List<Part> parts2 = ((Message) CollectionsKt.first((List) listSubList)).getParts();
                arrayList2 = new ArrayList();
                for (Object obj6 : parts2) {
                    int i19 = iIntValue5;
                    int i20 = iIntValue2;
                    if (obj6 instanceof Part.ToolCall) {
                        arrayList2.add(obj6);
                    }
                    iIntValue5 = i19;
                    iIntValue2 = i20;
                }
                toolCall = (Part.ToolCall) CollectionsKt.firstOrNull((List) arrayList2);
                set = PINNED_VERBS;
                int i21 = iIntValue3;
                toolIndex = this.tools;
                if (toolCall != null) {
                    name = toolCall.getName();
                } else {
                    name = null;
                }
                i2 = i12;
                if (!CollectionsKt.contains(set, toolIndex.verb(name)) || (i10 >= 0 && i15 >= i10 && arrayList15.get(i15) != ScreenKind.NONE)) {
                    objectRef = objectRef2;
                    arrayList3 = arrayList17;
                    fold$closeBlock(this, objectRef, arrayList3, intRef);
                    CollectionsKt.addAll(arrayList3, listSubList);
                    i12 = i2;
                } else {
                    List list2 = (List) objectRef2.element;
                    ?? r1 = list2;
                    if (list2 == null) {
                        ArrayList arrayList21 = new ArrayList();
                        objectRef2.element = arrayList21;
                        intRef.element = arrayList17.size();
                        r1 = arrayList21;
                    }
                    ArrayList arrayList22 = arrayList17;
                    List<Message> list3 = listSubList;
                    ArrayList arrayList23 = new ArrayList();
                    for (Object obj7 : list3) {
                        int i22 = i10;
                        ArrayList arrayList24 = arrayList15;
                        Message message = (Message) obj7;
                        if (isPinnedContext(message)) {
                            list = list3;
                        } else {
                            list = list3;
                            if (message.getAuthor() != Author.User) {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList23.add(obj7);
                            }
                            i10 = i22;
                            arrayList15 = arrayList24;
                            list3 = list;
                        }
                        z2 = true;
                        if (z2) {
                            arrayList23.add(obj7);
                        }
                        i10 = i22;
                        arrayList15 = arrayList24;
                        list3 = list;
                    }
                    i10 = i10;
                    arrayList15 = arrayList15;
                    ArrayList arrayList25 = arrayList23;
                    ContextBuilder.Companion companion = ContextBuilder.INSTANCE;
                    ArrayList arrayList26 = arrayList17;
                    Ref.ObjectRef objectRef3 = objectRef2;
                    ArrayList arrayList27 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList25, 10));
                    Iterator it4 = arrayList25.iterator();
                    while (it4.hasNext()) {
                        arrayList27.add(companion.withoutRuntimeState((Message) it4.next()));
                    }
                    CollectionsKt.addAll(arrayList22, arrayList27);
                    if (toolCall != null) {
                        ((Collection) r1).add(line(i15 + 1, toolCall, listSubList));
                        i11++;
                        if (this.structured) {
                            i12 = next == null ? intRef.element : i2;
                            next = (next == null ? new StepSummary(goal(pruned.subList(0, ((Number) CollectionsKt.first((List) arrayList5)).intValue())), null, null, null, null, 30, null) : next).next((String) CollectionsKt.last((List) r1), okResults(listSubList), said(listSubList));
                        } else {
                            i12 = i2;
                        }
                    } else {
                        i12 = i2;
                    }
                    objectRef = objectRef3;
                    arrayList3 = arrayList26;
                }
                arrayList17 = arrayList3;
                objectRef2 = objectRef;
                i15 = i16;
                arrayList19 = arrayList20;
                i14 = i17;
                arrayList8 = arrayList;
                iIntValue3 = i21;
                i10 = i10;
                arrayList15 = arrayList15;
            } else {
                arrayList = arrayList8;
            }
            if (z) {
                objValueOf = arrayList5.get(i18);
            } else {
                objValueOf = Integer.valueOf(pruned.size());
            }
            iIntValue2 = ((Number) objValueOf).intValue();
            listSubList = pruned.subList(iIntValue5, iIntValue2);
            List<Part> parts3 = ((Message) CollectionsKt.first((List) listSubList)).getParts();
            arrayList2 = new ArrayList();
            while (r31.hasNext()) {
                int i110 = iIntValue5;
                int i23 = iIntValue2;
                if (obj6 instanceof Part.ToolCall) {
                    arrayList2.add(obj6);
                }
                iIntValue5 = i110;
                iIntValue2 = i23;
            }
            toolCall = (Part.ToolCall) CollectionsKt.firstOrNull((List) arrayList2);
            set = PINNED_VERBS;
            int i24 = iIntValue3;
            toolIndex = this.tools;
            if (toolCall != null) {
                name = toolCall.getName();
            } else {
                name = null;
            }
            i2 = i12;
            if (CollectionsKt.contains(set, toolIndex.verb(name))) {
            }
            objectRef = objectRef2;
            arrayList3 = arrayList17;
            fold$closeBlock(this, objectRef, arrayList3, intRef);
            CollectionsKt.addAll(arrayList3, listSubList);
            i12 = i2;
            arrayList17 = arrayList3;
            objectRef2 = objectRef;
            i15 = i16;
            arrayList19 = arrayList20;
            i14 = i17;
            arrayList8 = arrayList;
            iIntValue3 = i24;
            i10 = i10;
            arrayList15 = arrayList15;
        }
        int i25 = iIntValue3;
        ArrayList arrayList28 = arrayList17;
        int i26 = i12;
        fold$closeBlock(this, objectRef2, arrayList28, intRef);
        if (next != null) {
            arrayList28.add(i26, notice(next.render(HEADER)));
        }
        CollectionsKt.addAll(arrayList28, pruned.subList(i25, pruned.size()));
        return new Compressed(arrayList28, i11, 0, false, 12, null);
    }

    private static final void fold$closeBlock(ContextCompressor this$0, Ref.ObjectRef<List<String>> objectRef, ArrayList<Message> arrayList, Ref.IntRef blockAt) {
        List<String> list;
        if (!this$0.structured && (list = objectRef.element) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                arrayList.add(blockAt.element, this$0.summary(list));
            }
        }
        objectRef.element = null;
    }

    /* JADX INFO: compiled from: ContextCompressor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/agent/ContextCompressor$ScreenKind;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "FULL", "DIFF", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum ScreenKind {
        NONE,
        FULL,
        DIFF;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ScreenKind> getEntries() {
            return $ENTRIES;
        }
    }

    private final ScreenKind screenKind(List<Message> round) {
        List<Message> $this$flatMap$iv = round;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMap$iv.iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = ((Message) it.next()).getParts();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filterIsInstance$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolCall) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable<Part.ToolCall> $this$associate$iv = (List) destination$iv$iv2;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
        for (Part.ToolCall it2 : $this$associate$iv) {
            Pair pair = TuplesKt.to(it2.getId(), this.tools.verb(it2.getName()));
            destination$iv$iv3.put(pair.getFirst(), pair.getSecond());
        }
        ScreenKind kind = ScreenKind.NONE;
        List<Message> $this$flatMap$iv2 = round;
        Collection destination$iv$iv4 = new ArrayList();
        Iterator it3 = $this$flatMap$iv2.iterator();
        while (it3.hasNext()) {
            Iterable list$iv$iv2 = ((Message) it3.next()).getParts();
            CollectionsKt.addAll(destination$iv$iv4, list$iv$iv2);
        }
        Iterable $this$filterIsInstance$iv2 = (List) destination$iv$iv4;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
            if (element$iv$iv2 instanceof Part.ToolResult) {
                destination$iv$iv5.add(element$iv$iv2);
            }
        }
        for (Part.ToolResult r : (List) destination$iv$iv5) {
            JsonObject obj = (StringsKt.contains$default((CharSequence) r.getContent(), (CharSequence) "\"elements\":[", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) r.getContent(), (CharSequence) "\"screen\":{", false, 2, (Object) null)) ? parse(r.getContent()) : null;
            if (obj != null) {
                Object obj2 = obj.get("screen");
                JsonObject screen = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (CollectionsKt.contains(OBSERVATIONS, destination$iv$iv3.get(r.getCallId())) && (obj.get("elements") instanceof JsonArray)) {
                    return ScreenKind.FULL;
                }
                if (screen != null && Intrinsics.areEqual(screen.get((Object) "full"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                    return ScreenKind.FULL;
                }
                if (screen != null) {
                    kind = ScreenKind.DIFF;
                }
            }
        }
        return kind;
    }

    private final boolean selfContained(List<Message> kept) {
        String p0;
        String p1;
        HashSet ids = new HashSet();
        HashSet bases = new HashSet();
        List<Message> $this$flatMap$iv = kept;
        Collection destination$iv$iv = new ArrayList();
        for (Message it : $this$flatMap$iv) {
            Iterable list$iv$iv = it.getParts();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filterIsInstance$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolResult) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        for (Part.ToolResult r : (List) destination$iv$iv2) {
            JsonObject obj = StringsKt.contains$default((CharSequence) r.getContent(), (CharSequence) "\"snapshotId\"", false, 2, (Object) null) ? parse(r.getContent()) : null;
            if (obj != null) {
                JsonObject[] jsonObjectArr = new JsonObject[2];
                JsonObject it2 = obj;
                jsonObjectArr[0] = it2.get("elements") instanceof JsonArray ? obj : null;
                Object obj2 = obj.get("screen");
                jsonObjectArr[1] = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                List<JsonObject> screens = CollectionsKt.listOfNotNull((Object[]) jsonObjectArr);
                for (JsonObject s : screens) {
                    Object obj3 = s.get((Object) "snapshotId");
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    if (jsonPrimitive != null && (p1 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                        ids.add(p1);
                    }
                    Object obj4 = s.get((Object) "base");
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    if (jsonPrimitive2 != null && (p0 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                        bases.add(p0);
                    }
                }
            }
        }
        return !ids.isEmpty() && ids.containsAll(bases);
    }

    private final Message summary(List<String> lines) {
        return notice(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{HEADER, SUMMARY_REMINDER}), (Iterable) lines), StringUtils.LF, null, null, 0, null, null, 62, null));
    }

    private final Message notice(String text) {
        return new Message(Role.User, CollectionsKt.listOf(new Part.Text(ContextBuilder.INSTANCE.envelope(ContextKind.Notice, SUMMARY_SOURCE, text))), Author.Mika);
    }

    private final String goal(List<Message> head) {
        String str;
        Object element$iv;
        Iterable parts;
        String text;
        String strReplace$default;
        String it;
        List<Message> $this$firstOrNull$iv = head;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            str = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
        } while (!(((Message) element$iv).getAuthor() == Author.User));
        Message message = (Message) element$iv;
        if (message != null && (parts = message.getParts()) != null) {
            Iterable $this$filterIsInstance$iv = parts;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof Part.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Part.Text text2 = (Part.Text) CollectionsKt.firstOrNull((List) destination$iv$iv);
            if (text2 != null && (text = text2.getText()) != null && (strReplace$default = StringsKt.replace$default(text, '\n', ' ', false, 4, (Object) null)) != null && (it = StringsKt.trim((CharSequence) strReplace$default).toString()) != null) {
                str = it.length() <= 120 ? it : StringsKt.take(it, 120) + ToolTextTail.ELLIPSIS;
            }
        }
        return str == null ? "" : str;
    }

    private final List<JsonObject> okResults(List<Message> round) {
        List<Message> $this$flatMap$iv = round;
        Collection destination$iv$iv = new ArrayList();
        for (Message it : $this$flatMap$iv) {
            Iterable list$iv$iv = it.getParts();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filterIsInstance$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolResult) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            Part.ToolResult it2 = (Part.ToolResult) element$iv$iv2;
            if (!it2.isError()) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part.ToolResult it3 = (Part.ToolResult) element$iv$iv$iv;
            JsonObject jsonObject = parse(it3.getContent());
            if (jsonObject != null) {
                destination$iv$iv4.add(jsonObject);
            }
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv4;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            JsonObject it4 = (JsonObject) element$iv$iv3;
            Object obj = it4.get((Object) "ok");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (!(jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false) : false)) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        return (List) destination$iv$iv5;
    }

    private final String said(List<Message> round) {
        Iterable $this$filterIsInstance$iv = ((Message) CollectionsKt.first((List) round)).getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String it = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.ContextCompressor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextCompressor.said$lambda$32((Part.Text) obj);
            }
        }, 30, null)).toString();
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence said$lambda$32(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final boolean isPinnedContext(Message m) {
        ContextKind contextKindKindOf = ContextBuilder.INSTANCE.kindOf(m);
        return contextKindKindOf != null && contextKindKindOf.getPinned();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    private final String line(int step, Part.ToolCall call, List<Message> round) {
        Part.ToolResult toolResult;
        JsonObject o;
        JsonElement jsonElement;
        String it;
        String it2 = target(parse(call.getArgsJson()));
        String it3 = null;
        String it4 = it2 != null ? "(" + clip(it2) + ")" : null;
        if (it4 == null) {
            it4 = "";
        }
        Iterator<T> it5 = round.iterator();
        do {
            if (!it5.hasNext()) {
                toolResult = null;
                break;
            }
            Message m = (Message) it5.next();
            Iterator<T> it6 = m.getParts().iterator();
            do {
                if (!it6.hasNext()) {
                    toolResult = null;
                    break;
                }
                Part it7 = (Part) it6.next();
                toolResult = it7 instanceof Part.ToolResult ? (Part.ToolResult) it7 : null;
                if (toolResult != null) {
                    Part.ToolResult r = toolResult;
                    if (!Intrinsics.areEqual(r.getCallId(), call.getId())) {
                        toolResult = null;
                    }
                } else {
                    toolResult = null;
                }
            } while (toolResult == null);
        } while (toolResult == null);
        Part.ToolResult result = toolResult;
        if (result != null && (o = parse(result.getContent())) != null) {
            if (CollectionsKt.contains(OBSERVATIONS, this.tools.verb(call.getName()))) {
                jsonElement = (JsonElement) o.get("screenshotId");
            } else {
                Object obj = o.get("screen");
                JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "screenshotId")) == null) {
                    jsonElement = (JsonElement) o.get("screenshotId");
                }
            }
            if (jsonElement != null) {
                JsonElement it8 = jsonElement;
                JsonPrimitive jsonPrimitive = it8 instanceof JsonPrimitive ? (JsonPrimitive) it8 : null;
                if (jsonPrimitive != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                    it3 = " #" + it;
                }
            }
        }
        String shot = it3 != null ? it3 : "";
        return "Step " + step + StringUtils.SPACE + clip(call.getName()) + it4 + shot + " → " + outcome(result);
    }

    private final String outcome(Part.ToolResult r) {
        if (r == null) {
            return NO_RESULT;
        }
        JsonObject jsonObject = parse(r.getContent());
        if (jsonObject == null) {
            String string = StringsKt.trim((CharSequence) r.getContent()).toString();
            String str = CODE.matches(string) ? string : null;
            if (r.isError()) {
                return str == null ? "failed" : str;
            }
            return APPLIED;
        }
        if (!r.isError()) {
            Object obj = jsonObject.get("ok");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (!(jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false) : false)) {
                Object obj2 = jsonObject.get("changed");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                return jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) false) : false ? UNCHANGED : APPLIED;
            }
        }
        String strOutcome$s = outcome$s(jsonObject, "error");
        if (strOutcome$s == null) {
            strOutcome$s = outcome$s(jsonObject, HelperHandoff.KEY_REASON);
        }
        if (strOutcome$s != null) {
            if (!CODE.matches(strOutcome$s)) {
                strOutcome$s = null;
            }
            if (strOutcome$s != null) {
                return strOutcome$s;
            }
        }
        return "failed";
    }

    private static final String outcome$s(JsonObject obj, String k) {
        Object obj2 = obj.get((Object) k);
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final String target(JsonObject args) {
        String it;
        if (args == null) {
            return null;
        }
        Iterable $this$forEach$iv = TARGET_KEYS;
        for (Object element$iv : $this$forEach$iv) {
            String k = (String) element$iv;
            Object obj = args.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it != null) {
                    return it;
                }
            }
        }
        Object obj2 = args.get("x");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String x = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        Object obj3 = args.get("y");
        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String y = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        if (x == null || y == null) {
            return null;
        }
        return x + "," + y;
    }

    private final String clip(String s) {
        String one = StringsKt.trim((CharSequence) StringsKt.replace$default(s, '\n', ' ', false, 4, (Object) null)).toString();
        if (one.length() <= 20) {
            return one;
        }
        return StringsKt.take(one, 20) + ToolTextTail.ELLIPSIS;
    }

    private final JsonObject parse(String json) {
        try {
            Json.Companion companion = Json.INSTANCE;
            String str = json;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            JsonElement toJsonElement = companion.parseToJsonElement(str);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException e) {
            return null;
        }
    }
}
