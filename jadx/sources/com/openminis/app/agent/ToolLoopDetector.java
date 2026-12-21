package com.openminis.app.agent;

import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.chat.ToolTitleReminder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolLoopDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0012J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH\u0000¢\u0006\u0002\b\u001bJ$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010 JF\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\fJ\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\fH\u0002J\u0018\u0010&\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH\u0002J&\u0010(\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010 H\u0002J \u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002J\u0018\u0010-\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\f2\u0006\u0010.\u001a\u00020\rH\u0002J&\u0010/\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010 H\u0002J\u0012\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0002J\u001a\u00102\u001a\u00020\u0012*\u000603j\u0002`42\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0002J\u001a\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010 *\u00020\u0015H\u0002J\u0014\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a*\u000207H\u0002J\u0014\u00108\u001a\u0004\u0018\u00010\u00012\b\u00109\u001a\u0004\u0018\u00010\u0001H\u0002J\u001c\u0010:\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\fH\u0002J\u0014\u0010;\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/openminis/app/agent/ToolLoopDetector;", "", "config", "Lcom/openminis/app/agent/ToolLoopConfig;", "<init>", "(Lcom/openminis/app/agent/ToolLoopConfig;)V", "lock", "history", "Lkotlin/collections/ArrayDeque;", "Lcom/openminis/app/agent/ToolCallRecord;", "warningBuckets", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "missingTitleCount", "scheduledFireExemption", "reset", "", "recordToolTitle", "args", "Lorg/json/JSONObject;", "titleDeclared", "", "exemptNextCallForScheduledFire", "historySnapshot", "", "historySnapshot$app_githubDebug", "check", "Lcom/openminis/app/agent/LoopCheckResult;", "toolName", "params", "", "record", "result", "errorMessage", "toolCallId", "countUnknownStreakFromTail", "getNoProgressStreak", "argsHash", "isPollTool", "shouldEmitEvery", "warningKey", "count", "period", "shouldEmitWarning", "currentCount", "argsHashFor", "stableJson", "value", "appendStable", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "toMap", "toList", "Lorg/json/JSONArray;", "unwrap", "v", "resultHashFor", "extractUnknownToolName", "sha256", "s", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolLoopDetector {
    private static final char[] HEX;
    private final ToolLoopConfig config;
    private final ArrayDeque<ToolCallRecord> history;
    private final Object lock;
    private int missingTitleCount;
    private int scheduledFireExemption;
    private final HashMap<String, Integer> warningBuckets;
    public static final int $stable = 8;
    private static final Set<String> ARGS_HASH_IGNORED_KEYS = SetsKt.setOf(DshToolRegistry.TITLE);
    private static final Regex UNKNOWN_TOOL_RE_1 = new Regex("unknown tool[:\\s]+[\"']?([a-zA-Z0-9_.\\-]+)[\"']?", RegexOption.IGNORE_CASE);
    private static final Regex UNKNOWN_TOOL_RE_2 = new Regex("tool\\s+[\"']?([a-zA-Z0-9_.\\-]+)[\"']?\\s+(?:not found|is not available)", RegexOption.IGNORE_CASE);

    /* JADX WARN: Multi-variable type inference failed */
    public ToolLoopDetector() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ToolLoopDetector(ToolLoopConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.lock = new Object();
        this.history = new ArrayDeque<>();
        this.warningBuckets = new HashMap<>();
    }

    public /* synthetic */ ToolLoopDetector(ToolLoopConfig toolLoopConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ToolLoopConfig(0, 0, 0, 0, 0, 0, 63, null) : toolLoopConfig);
    }

    public final void reset() {
        synchronized (this.lock) {
            this.history.clear();
            this.warningBuckets.clear();
            this.missingTitleCount = 0;
            this.scheduledFireExemption = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String recordToolTitle(JSONObject args, boolean titleDeclared) {
        Intrinsics.checkNotNullParameter(args, "args");
        String str = null;
        if (!titleDeclared || !ToolTitleReminder.INSTANCE.isMissingTitle(args)) {
            return null;
        }
        synchronized (this.lock) {
            this.missingTitleCount++;
            if (shouldEmitEvery("title:missing", this.missingTitleCount, this.config.getToolTitleReminderEvery())) {
                AppLogger.INSTANCE.info("ToolLoopDetector", "loop-detector: tool_title missing count=" + this.missingTitleCount + " — soft reminder due");
                str = ToolTitleReminder.TEXT;
            }
        }
        return str;
    }

    public final void exemptNextCallForScheduledFire() {
        synchronized (this.lock) {
            this.scheduledFireExemption = 1;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final List<ToolCallRecord> historySnapshot$app_githubDebug() {
        List<ToolCallRecord> list;
        synchronized (this.lock) {
            list = CollectionsKt.toList(this.history);
        }
        return list;
    }

    public final LoopCheckResult check(String toolName, Map<String, ? extends Object> params) {
        int i;
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(params, "params");
        synchronized (this.lock) {
            String argsHash = argsHashFor(toolName, params);
            int unknownStreak = countUnknownStreakFromTail(toolName);
            if (unknownStreak >= this.config.getUnknownToolThreshold()) {
                String msg = "[LOOP BLOCKED] CRITICAL: attempted unavailable tool '" + toolName + "' " + unknownStreak + " times. Stop retrying that missing tool and answer without it.";
                AppLogger.INSTANCE.warning("ToolLoopDetector", "CRITICAL unknown_tool_repeat tool=" + toolName + " streak=" + unknownStreak);
                return new LoopCheckResult(Level.CRITICAL, msg, null, 4, null);
            }
            int noProgressStreak = getNoProgressStreak(toolName, argsHash);
            if (noProgressStreak >= this.config.getGlobalCircuitBreakerThreshold()) {
                String msg2 = "[LOOP BLOCKED] CRITICAL: " + toolName + " has repeated identical no-progress outcomes " + noProgressStreak + " times. Session execution blocked by global circuit breaker.";
                AppLogger.INSTANCE.warning("ToolLoopDetector", "CRITICAL global_circuit_breaker tool=" + toolName + " streak=" + noProgressStreak);
                return new LoopCheckResult(Level.CRITICAL, msg2, null, 4, null);
            }
            if (isPollTool(toolName, params)) {
                if (noProgressStreak >= this.config.getCriticalThreshold()) {
                    String msg3 = "[LOOP BLOCKED] CRITICAL: Called " + toolName + StringUtils.SPACE + noProgressStreak + " times with identical no-progress results. Session execution blocked.";
                    AppLogger.INSTANCE.warning("ToolLoopDetector", "CRITICAL known_poll_no_progress tool=" + toolName + " streak=" + noProgressStreak);
                    return new LoopCheckResult(Level.CRITICAL, msg3, null, 4, null);
                }
                if (noProgressStreak >= this.config.getWarningThreshold()) {
                    String msg4 = "[LOOP WARNING] You have called " + toolName + StringUtils.SPACE + noProgressStreak + " times with no progress. Stop polling and either (1) increase wait time, or (2) report the task as failed.";
                    AppLogger.INSTANCE.debug("ToolLoopDetector", "WARNING known_poll_no_progress tool=" + toolName + " streak=" + noProgressStreak);
                    return new LoopCheckResult(Level.WARNING, msg4, "poll:" + toolName + ":" + argsHash);
                }
            }
            if (!isPollTool(toolName, params)) {
                Iterable $this$count$iv = this.history;
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    i = 0;
                } else {
                    int count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        ToolCallRecord it = (ToolCallRecord) element$iv;
                        if ((Intrinsics.areEqual(it.getToolName(), toolName) && Intrinsics.areEqual(it.getArgsHash(), argsHash)) && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i = count$iv;
                }
                int totalCount = i;
                if (totalCount >= this.config.getWarningThreshold()) {
                    String msg5 = "[LOOP WARNING] You have called " + toolName + StringUtils.SPACE + totalCount + " times with identical arguments. If this is not making progress, stop retrying and report the task as failed.";
                    AppLogger.INSTANCE.debug("ToolLoopDetector", "WARNING generic_repeat tool=" + toolName + " count=" + totalCount);
                    return new LoopCheckResult(Level.WARNING, msg5, "repeat:" + toolName + ":" + argsHash);
                }
            }
            return LoopCheckResult.INSTANCE.getNONE();
        }
    }

    public static /* synthetic */ LoopCheckResult record$default(ToolLoopDetector toolLoopDetector, String str, Map map, String str2, String str3, String str4, int i, Object obj) {
        String str5;
        String str6;
        if ((i & 8) == 0) {
            str5 = str3;
        } else {
            str5 = null;
        }
        if ((i & 16) == 0) {
            str6 = str4;
        } else {
            str6 = null;
        }
        return toolLoopDetector.record(str, map, str2, str5, str6);
    }

    public final LoopCheckResult record(String toolName, Map<String, ? extends Object> params, String result, String errorMessage, String toolCallId) {
        int i;
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(params, "params");
        synchronized (this.lock) {
            boolean z = true;
            if (this.scheduledFireExemption > 0) {
                this.scheduledFireExemption--;
                AppLogger.INSTANCE.info("ToolLoopDetector", "loop-detector: " + toolName + " exempted (scheduled fire) — not counted");
                return LoopCheckResult.INSTANCE.getNONE();
            }
            String argsHash = argsHashFor(toolName, params);
            String resultHash = resultHashFor(result, errorMessage);
            String unknownToolName = extractUnknownToolName(errorMessage);
            this.history.addLast(new ToolCallRecord(toolName, argsHash, resultHash, unknownToolName, toolCallId, 0L, 32, null));
            while (this.history.size() > this.config.getHistorySize()) {
                this.history.removeFirst();
            }
            if (isPollTool(toolName, params)) {
                int streak = getNoProgressStreak(toolName, argsHash);
                int warningThreshold = this.config.getWarningThreshold();
                if (streak >= this.config.getCriticalThreshold() || warningThreshold > streak) {
                    z = false;
                }
                if (z) {
                    String key = "poll:" + toolName + ":" + argsHash;
                    if (shouldEmitWarning(key, streak)) {
                        String msg = "[LOOP WARNING] You have called " + toolName + StringUtils.SPACE + streak + " times with no progress. Stop polling and either (1) increase wait time, or (2) report the task as failed.";
                        return new LoopCheckResult(Level.WARNING, msg, key);
                    }
                }
            } else {
                Iterable $this$count$iv = this.history;
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    i = 0;
                } else {
                    int count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        ToolCallRecord it = (ToolCallRecord) element$iv;
                        if ((Intrinsics.areEqual(it.getToolName(), toolName) && Intrinsics.areEqual(it.getArgsHash(), argsHash)) && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i = count$iv;
                }
                int totalCount = i;
                if (totalCount >= this.config.getWarningThreshold()) {
                    String key2 = "repeat:" + toolName + ":" + argsHash;
                    if (shouldEmitWarning(key2, totalCount)) {
                        String msg2 = "[LOOP WARNING] You have called " + toolName + StringUtils.SPACE + totalCount + " times with identical arguments. If this is not making progress, stop retrying and report the task as failed.";
                        return new LoopCheckResult(Level.WARNING, msg2, key2);
                    }
                }
            }
            return LoopCheckResult.INSTANCE.getNONE();
        }
    }

    private final int countUnknownStreakFromTail(String toolName) {
        int streak = 0;
        for (ToolCallRecord rec : CollectionsKt.reversed(this.history)) {
            String unk = rec.getUnknownToolName();
            if (unk == null || !Intrinsics.areEqual(unk, toolName)) {
                break;
            }
            streak++;
        }
        return streak;
    }

    private final int getNoProgressStreak(String toolName, String argsHash) {
        int streak = 0;
        String pinnedHash = null;
        for (ToolCallRecord rec : CollectionsKt.reversed(this.history)) {
            if (Intrinsics.areEqual(rec.getToolName(), toolName) && Intrinsics.areEqual(rec.getArgsHash(), argsHash)) {
                String rh = rec.getResultHash();
                if (rh == null) {
                    break;
                }
                if (pinnedHash == null) {
                    pinnedHash = rh;
                    streak++;
                } else {
                    if (!Intrinsics.areEqual(rh, pinnedHash)) {
                        break;
                    }
                    streak++;
                }
            }
        }
        return streak;
    }

    private final boolean isPollTool(String toolName, Map<String, ? extends Object> params) {
        if (Intrinsics.areEqual(toolName, "command_status")) {
            return true;
        }
        if (Intrinsics.areEqual(toolName, "process")) {
            Object obj = params.get("action");
            String lowerCase = null;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String action = lowerCase;
            return Intrinsics.areEqual(action, "poll") || Intrinsics.areEqual(action, "log");
        }
        return false;
    }

    private final boolean shouldEmitEvery(String warningKey, int count, int period) {
        int bucket = (count - 1) / RangesKt.coerceAtLeast(period, 1);
        Integer last = this.warningBuckets.get(warningKey);
        if (last != null && last.intValue() >= bucket) {
            return false;
        }
        this.warningBuckets.put(warningKey, Integer.valueOf(bucket));
        return true;
    }

    private final boolean shouldEmitWarning(String warningKey, int currentCount) {
        int bucket = currentCount / this.config.getWarningThreshold();
        Integer last = this.warningBuckets.get(warningKey);
        if (last != null && last.intValue() == bucket) {
            return false;
        }
        this.warningBuckets.put(warningKey, Integer.valueOf(bucket));
        return true;
    }

    private final String argsHashFor(String toolName, Map<String, ? extends Object> params) {
        LinkedHashMap linkedHashMap;
        Iterable $this$any$iv = params.keySet();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (ARGS_HASH_IGNORED_KEYS.contains(it)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                String it2 = entry.getKey();
                if (!ARGS_HASH_IGNORED_KEYS.contains(it2)) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap = result$iv;
        } else {
            linkedHashMap = params;
        }
        return sha256(toolName + ":" + stableJson(linkedHashMap));
    }

    private final String stableJson(Object value) {
        StringBuilder $this$stableJson_u24lambda_u2410 = new StringBuilder();
        appendStable($this$stableJson_u24lambda_u2410, value);
        return $this$stableJson_u24lambda_u2410.toString();
    }

    private final void appendStable(StringBuilder $this$appendStable, Object value) {
        if (value != null) {
            if (value instanceof Map) {
                $this$appendStable.append(AbstractJsonLexerKt.BEGIN_OBJ);
                Iterable $this$map$iv = ((Map) value).entrySet();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Map.Entry it = (Map.Entry) item$iv$iv;
                    Object key = it.getKey();
                    String string = key != null ? key.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    destination$iv$iv.add(TuplesKt.to(string, it.getValue()));
                }
                Iterable $this$sortedBy$iv = (List) destination$iv$iv;
                Iterable $this$forEachIndexed$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.agent.ToolLoopDetector$appendStable$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Pair it2 = (Pair) t;
                        String str = (String) it2.getFirst();
                        Pair it3 = (Pair) t2;
                        return ComparisonsKt.compareValues(str, (String) it3.getFirst());
                    }
                });
                int i = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) item$iv;
                    String k = (String) pair.component1();
                    Object v = pair.component2();
                    if (i > 0) {
                        $this$appendStable.append(AbstractJsonLexerKt.COMMA);
                    }
                    $this$appendStable.append(JSONObject.quote(k));
                    $this$appendStable.append(AbstractJsonLexerKt.COLON);
                    appendStable($this$appendStable, v);
                    i = index$iv;
                }
                $this$appendStable.append(AbstractJsonLexerKt.END_OBJ);
                return;
            }
            if (value instanceof List) {
                $this$appendStable.append(AbstractJsonLexerKt.BEGIN_LIST);
                Iterable $this$forEachIndexed$iv2 = (Iterable) value;
                int i2 = 0;
                for (Object item$iv2 : $this$forEachIndexed$iv2) {
                    int index$iv2 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (i2 > 0) {
                        $this$appendStable.append(AbstractJsonLexerKt.COMMA);
                    }
                    appendStable($this$appendStable, item$iv2);
                    i2 = index$iv2;
                }
                $this$appendStable.append(AbstractJsonLexerKt.END_LIST);
                return;
            }
            if (!(value instanceof Object[])) {
                if (!(value instanceof String)) {
                    if ((value instanceof Number) || (value instanceof Boolean)) {
                        $this$appendStable.append(value.toString());
                        return;
                    }
                    if (!(value instanceof JSONObject)) {
                        if (!(value instanceof JSONArray)) {
                            $this$appendStable.append(JSONObject.quote(value.toString()));
                            return;
                        } else {
                            appendStable($this$appendStable, toList((JSONArray) value));
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                    }
                    appendStable($this$appendStable, toMap((JSONObject) value));
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                $this$appendStable.append(JSONObject.quote((String) value));
                return;
            }
            appendStable($this$appendStable, ArraysKt.toList((Object[]) value));
            Unit unit3 = Unit.INSTANCE;
            return;
        }
        $this$appendStable.append(AbstractJsonLexerKt.NULL);
    }

    private final Map<String, Object> toMap(JSONObject $this$toMap) {
        HashMap out = new HashMap($this$toMap.length());
        Iterator<String> itKeys = $this$toMap.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            out.put(k, unwrap($this$toMap.get(k)));
        }
        return out;
    }

    private final List<Object> toList(JSONArray $this$toList) {
        ArrayList out = new ArrayList($this$toList.length());
        int length = $this$toList.length();
        for (int i = 0; i < length; i++) {
            out.add(unwrap($this$toList.get(i)));
        }
        return out;
    }

    private final Object unwrap(Object v) {
        if (Intrinsics.areEqual(v, JSONObject.NULL)) {
            return null;
        }
        if (v instanceof JSONObject) {
            return toMap((JSONObject) v);
        }
        return v instanceof JSONArray ? toList((JSONArray) v) : v;
    }

    private final String resultHashFor(String result, String errorMessage) {
        StringBuilder $this$resultHashFor_u24lambda_u2415 = new StringBuilder();
        $this$resultHashFor_u24lambda_u2415.append("err=");
        $this$resultHashFor_u24lambda_u2415.append(errorMessage == null ? "" : errorMessage);
        $this$resultHashFor_u24lambda_u2415.append("\u0001out=");
        $this$resultHashFor_u24lambda_u2415.append(result != null ? result : "");
        String payload = $this$resultHashFor_u24lambda_u2415.toString();
        return sha256(payload);
    }

    private final String extractUnknownToolName(String errorMessage) {
        List<String> groupValues;
        String it;
        List<String> groupValues2;
        String it2;
        String str = errorMessage;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        MatchResult matchResultFind$default = Regex.find$default(UNKNOWN_TOOL_RE_1, errorMessage, 0, 2, null);
        if (matchResultFind$default != null && (groupValues2 = matchResultFind$default.getGroupValues()) != null && (it2 = (String) CollectionsKt.getOrNull(groupValues2, 1)) != null) {
            return it2;
        }
        MatchResult matchResultFind$default2 = Regex.find$default(UNKNOWN_TOOL_RE_2, errorMessage, 0, 2, null);
        if (matchResultFind$default2 == null || (groupValues = matchResultFind$default2.getGroupValues()) == null || (it = (String) CollectionsKt.getOrNull(groupValues, 1)) == null) {
            return null;
        }
        return it;
    }

    private final String sha256(String s) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = md.digest(bytes);
        StringBuilder sb = new StringBuilder(bytes2.length * 2);
        for (byte b : bytes2) {
            int v = b & 255;
            sb.append(HEX[v >>> 4]);
            sb.append(HEX[v & 15]);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        HEX = charArray;
    }
}
