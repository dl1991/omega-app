package com.openminis.app.scheduled;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTask.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b&\b\u0087\b\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008c\u0001BÙ\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b,\u0010-J\u0017\u0010c\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010d\u001a\u00020\u0018¢\u0006\u0002\u0010eJ\u0006\u0010f\u001a\u00020gJ\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0006HÆ\u0003J\t\u0010k\u001a\u00020\u0006HÆ\u0003J\t\u0010l\u001a\u00020\tHÆ\u0003J\u000f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u000eHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010t\u001a\u00020\u0016HÆ\u0003J\t\u0010u\u001a\u00020\u0018HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010w\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010x\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010{\u001a\b\u0012\u0004\u0012\u00020 0\u001fHÆ\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010OJ\t\u0010}\u001a\u00020#HÆ\u0003J\u0010\u0010~\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u0010\u0010\u007f\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010FJì\u0002\u0010\u0086\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0003\u0010\u0087\u0001J\u0015\u0010\u0088\u0001\u001a\u00020\u00162\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010\u008b\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bH\u0010FR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bI\u0010FR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010/R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010/R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0015\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0015\u0010$\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bS\u0010FR\u0015\u0010%\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bT\u0010FR\u0015\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010P\u001a\u0004\bU\u0010OR\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010/R\u0015\u0010(\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bW\u0010FR\u0015\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010P\u001a\u0004\bX\u0010OR\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010/R\u0015\u0010+\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010G\u001a\u0004\bZ\u0010FR\u0011\u0010[\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b[\u0010BR\u0011\u0010\\\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b]\u0010BR\u0011\u0010^\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b^\u0010BR\u0013\u0010_\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b`\u0010OR\u0011\u0010a\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bb\u00102¨\u0006\u008d\u0001"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTask;", "", "id", "", "label", "timeOfDayHour", "", "timeOfDayMinute", "repeatMode", "Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "customDays", "", PageDialog.PROMPT, "targetMode", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "modelId", "modelBinding", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "prefillToolCall", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "enabled", "", "createdAt", "", "startDateMs", "endDateMs", "lastFiredAt", "lastResultPreview", "lastResultSessionId", "runHistory", "", "Lcom/openminis/app/scheduled/ScheduledRun;", "fireCount", "triggerKind", "Lcom/openminis/app/scheduled/ScheduledTriggerKind;", "delaySec", "intervalSec", "maxFires", "onCompletionOf", "anchorMs", "triggeredCount", "creatorSessionId", "runNowSlotMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/openminis/app/scheduled/ScheduledRepeatMode;Ljava/util/Set;Ljava/lang/String;Lcom/openminis/app/scheduled/ScheduledTargetMode;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ThinkingLevel;Lcom/openminis/app/scheduled/PrefilledToolCall;ZJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/openminis/app/scheduled/ScheduledTriggerKind;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getLabel", "getTimeOfDayHour", "()I", "getTimeOfDayMinute", "getRepeatMode", "()Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "getCustomDays", "()Ljava/util/Set;", "getPrompt", "getTargetMode", "()Lcom/openminis/app/scheduled/ScheduledTargetMode;", "getModelId", "getModelBinding", "getThinkingLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "getPrefillToolCall", "()Lcom/openminis/app/scheduled/PrefilledToolCall;", "getEnabled", "()Z", "getCreatedAt", "()J", "getStartDateMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndDateMs", "getLastFiredAt", "getLastResultPreview", "getLastResultSessionId", "getRunHistory", "()Ljava/util/List;", "getFireCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTriggerKind", "()Lcom/openminis/app/scheduled/ScheduledTriggerKind;", "getDelaySec", "getIntervalSec", "getMaxFires", "getOnCompletionOf", "getAnchorMs", "getTriggeredCount", "getCreatorSessionId", "getRunNowSlotMs", "isCalendar", "usesAnchor", "getUsesAnchor", "isOneShot", "remainingFires", "getRemainingFires", "firesSoFar", "getFiresSoFar", "nextTriggerMs", MainScreenWatch.KEY_NOW, "(J)Ljava/lang/Long;", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/String;Ljava/lang/String;IILcom/openminis/app/scheduled/ScheduledRepeatMode;Ljava/util/Set;Ljava/lang/String;Lcom/openminis/app/scheduled/ScheduledTargetMode;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ThinkingLevel;Lcom/openminis/app/scheduled/PrefilledToolCall;ZJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/openminis/app/scheduled/ScheduledTriggerKind;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/scheduled/ScheduledTask;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledTask {
    public static final int MAX_RUN_HISTORY = 50;
    public static final String RESULT_PLACEHOLDER = "{{result}}";
    private final Long anchorMs;
    private final long createdAt;
    private final String creatorSessionId;
    private final Set<Integer> customDays;
    private final Long delaySec;
    private final boolean enabled;
    private final Long endDateMs;
    private final Integer fireCount;
    private final String id;
    private final Long intervalSec;
    private final String label;
    private final Long lastFiredAt;
    private final String lastResultPreview;
    private final String lastResultSessionId;
    private final Integer maxFires;
    private final String modelBinding;
    private final String modelId;
    private final String onCompletionOf;
    private final PrefilledToolCall prefillToolCall;
    private final String prompt;
    private final ScheduledRepeatMode repeatMode;
    private final List<ScheduledRun> runHistory;
    private final Long runNowSlotMs;
    private final Long startDateMs;
    private final ScheduledTargetMode targetMode;
    private final ThinkingLevel thinkingLevel;
    private final int timeOfDayHour;
    private final int timeOfDayMinute;
    private final ScheduledTriggerKind triggerKind;
    private final Integer triggeredCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTriggerKind.AFTER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduledRepeatMode.values().length];
            try {
                iArr2[ScheduledRepeatMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ScheduledRepeatMode.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ScheduledRepeatMode.WEEKDAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ScheduledRepeatMode.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModelBinding() {
        return this.modelBinding;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ThinkingLevel getThinkingLevel() {
        return this.thinkingLevel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PrefilledToolCall getPrefillToolCall() {
        return this.prefillToolCall;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getStartDateMs() {
        return this.startDateMs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getEndDateMs() {
        return this.endDateMs;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getLastFiredAt() {
        return this.lastFiredAt;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getLastResultPreview() {
        return this.lastResultPreview;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getLastResultSessionId() {
        return this.lastResultSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<ScheduledRun> component20() {
        return this.runHistory;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getFireCount() {
        return this.fireCount;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final ScheduledTriggerKind getTriggerKind() {
        return this.triggerKind;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Long getDelaySec() {
        return this.delaySec;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Long getIntervalSec() {
        return this.intervalSec;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getMaxFires() {
        return this.maxFires;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getOnCompletionOf() {
        return this.onCompletionOf;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Long getAnchorMs() {
        return this.anchorMs;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Integer getTriggeredCount() {
        return this.triggeredCount;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getCreatorSessionId() {
        return this.creatorSessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimeOfDayHour() {
        return this.timeOfDayHour;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Long getRunNowSlotMs() {
        return this.runNowSlotMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTimeOfDayMinute() {
        return this.timeOfDayMinute;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScheduledRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final Set<Integer> component6() {
        return this.customDays;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ScheduledTargetMode getTargetMode() {
        return this.targetMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    public final ScheduledTask copy(String id, String label, int timeOfDayHour, int timeOfDayMinute, ScheduledRepeatMode repeatMode, Set<Integer> customDays, String prompt, ScheduledTargetMode targetMode, String modelId, String modelBinding, ThinkingLevel thinkingLevel, PrefilledToolCall prefillToolCall, boolean enabled, long createdAt, Long startDateMs, Long endDateMs, Long lastFiredAt, String lastResultPreview, String lastResultSessionId, List<ScheduledRun> runHistory, Integer fireCount, ScheduledTriggerKind triggerKind, Long delaySec, Long intervalSec, Integer maxFires, String onCompletionOf, Long anchorMs, Integer triggeredCount, String creatorSessionId, Long runNowSlotMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
        Intrinsics.checkNotNullParameter(customDays, "customDays");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(targetMode, "targetMode");
        Intrinsics.checkNotNullParameter(runHistory, "runHistory");
        Intrinsics.checkNotNullParameter(triggerKind, "triggerKind");
        return new ScheduledTask(id, label, timeOfDayHour, timeOfDayMinute, repeatMode, customDays, prompt, targetMode, modelId, modelBinding, thinkingLevel, prefillToolCall, enabled, createdAt, startDateMs, endDateMs, lastFiredAt, lastResultPreview, lastResultSessionId, runHistory, fireCount, triggerKind, delaySec, intervalSec, maxFires, onCompletionOf, anchorMs, triggeredCount, creatorSessionId, runNowSlotMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledTask)) {
            return false;
        }
        ScheduledTask scheduledTask = (ScheduledTask) other;
        return Intrinsics.areEqual(this.id, scheduledTask.id) && Intrinsics.areEqual(this.label, scheduledTask.label) && this.timeOfDayHour == scheduledTask.timeOfDayHour && this.timeOfDayMinute == scheduledTask.timeOfDayMinute && this.repeatMode == scheduledTask.repeatMode && Intrinsics.areEqual(this.customDays, scheduledTask.customDays) && Intrinsics.areEqual(this.prompt, scheduledTask.prompt) && Intrinsics.areEqual(this.targetMode, scheduledTask.targetMode) && Intrinsics.areEqual(this.modelId, scheduledTask.modelId) && Intrinsics.areEqual(this.modelBinding, scheduledTask.modelBinding) && this.thinkingLevel == scheduledTask.thinkingLevel && Intrinsics.areEqual(this.prefillToolCall, scheduledTask.prefillToolCall) && this.enabled == scheduledTask.enabled && this.createdAt == scheduledTask.createdAt && Intrinsics.areEqual(this.startDateMs, scheduledTask.startDateMs) && Intrinsics.areEqual(this.endDateMs, scheduledTask.endDateMs) && Intrinsics.areEqual(this.lastFiredAt, scheduledTask.lastFiredAt) && Intrinsics.areEqual(this.lastResultPreview, scheduledTask.lastResultPreview) && Intrinsics.areEqual(this.lastResultSessionId, scheduledTask.lastResultSessionId) && Intrinsics.areEqual(this.runHistory, scheduledTask.runHistory) && Intrinsics.areEqual(this.fireCount, scheduledTask.fireCount) && this.triggerKind == scheduledTask.triggerKind && Intrinsics.areEqual(this.delaySec, scheduledTask.delaySec) && Intrinsics.areEqual(this.intervalSec, scheduledTask.intervalSec) && Intrinsics.areEqual(this.maxFires, scheduledTask.maxFires) && Intrinsics.areEqual(this.onCompletionOf, scheduledTask.onCompletionOf) && Intrinsics.areEqual(this.anchorMs, scheduledTask.anchorMs) && Intrinsics.areEqual(this.triggeredCount, scheduledTask.triggeredCount) && Intrinsics.areEqual(this.creatorSessionId, scheduledTask.creatorSessionId) && Intrinsics.areEqual(this.runNowSlotMs, scheduledTask.runNowSlotMs);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.timeOfDayHour)) * 31) + Integer.hashCode(this.timeOfDayMinute)) * 31) + this.repeatMode.hashCode()) * 31) + this.customDays.hashCode()) * 31) + this.prompt.hashCode()) * 31) + this.targetMode.hashCode()) * 31) + (this.modelId == null ? 0 : this.modelId.hashCode())) * 31) + (this.modelBinding == null ? 0 : this.modelBinding.hashCode())) * 31) + (this.thinkingLevel == null ? 0 : this.thinkingLevel.hashCode())) * 31) + (this.prefillToolCall == null ? 0 : this.prefillToolCall.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.startDateMs == null ? 0 : this.startDateMs.hashCode())) * 31) + (this.endDateMs == null ? 0 : this.endDateMs.hashCode())) * 31) + (this.lastFiredAt == null ? 0 : this.lastFiredAt.hashCode())) * 31) + (this.lastResultPreview == null ? 0 : this.lastResultPreview.hashCode())) * 31) + (this.lastResultSessionId == null ? 0 : this.lastResultSessionId.hashCode())) * 31) + this.runHistory.hashCode()) * 31) + (this.fireCount == null ? 0 : this.fireCount.hashCode())) * 31) + this.triggerKind.hashCode()) * 31) + (this.delaySec == null ? 0 : this.delaySec.hashCode())) * 31) + (this.intervalSec == null ? 0 : this.intervalSec.hashCode())) * 31) + (this.maxFires == null ? 0 : this.maxFires.hashCode())) * 31) + (this.onCompletionOf == null ? 0 : this.onCompletionOf.hashCode())) * 31) + (this.anchorMs == null ? 0 : this.anchorMs.hashCode())) * 31) + (this.triggeredCount == null ? 0 : this.triggeredCount.hashCode())) * 31) + (this.creatorSessionId == null ? 0 : this.creatorSessionId.hashCode())) * 31) + (this.runNowSlotMs != null ? this.runNowSlotMs.hashCode() : 0);
    }

    public String toString() {
        return "ScheduledTask(id=" + this.id + ", label=" + this.label + ", timeOfDayHour=" + this.timeOfDayHour + ", timeOfDayMinute=" + this.timeOfDayMinute + ", repeatMode=" + this.repeatMode + ", customDays=" + this.customDays + ", prompt=" + this.prompt + ", targetMode=" + this.targetMode + ", modelId=" + this.modelId + ", modelBinding=" + this.modelBinding + ", thinkingLevel=" + this.thinkingLevel + ", prefillToolCall=" + this.prefillToolCall + ", enabled=" + this.enabled + ", createdAt=" + this.createdAt + ", startDateMs=" + this.startDateMs + ", endDateMs=" + this.endDateMs + ", lastFiredAt=" + this.lastFiredAt + ", lastResultPreview=" + this.lastResultPreview + ", lastResultSessionId=" + this.lastResultSessionId + ", runHistory=" + this.runHistory + ", fireCount=" + this.fireCount + ", triggerKind=" + this.triggerKind + ", delaySec=" + this.delaySec + ", intervalSec=" + this.intervalSec + ", maxFires=" + this.maxFires + ", onCompletionOf=" + this.onCompletionOf + ", anchorMs=" + this.anchorMs + ", triggeredCount=" + this.triggeredCount + ", creatorSessionId=" + this.creatorSessionId + ", runNowSlotMs=" + this.runNowSlotMs + ")";
    }

    public ScheduledTask(String id, String label, int timeOfDayHour, int timeOfDayMinute, ScheduledRepeatMode repeatMode, Set<Integer> customDays, String prompt, ScheduledTargetMode targetMode, String modelId, String modelBinding, ThinkingLevel thinkingLevel, PrefilledToolCall prefillToolCall, boolean enabled, long createdAt, Long startDateMs, Long endDateMs, Long lastFiredAt, String lastResultPreview, String lastResultSessionId, List<ScheduledRun> runHistory, Integer fireCount, ScheduledTriggerKind triggerKind, Long delaySec, Long intervalSec, Integer maxFires, String onCompletionOf, Long anchorMs, Integer triggeredCount, String creatorSessionId, Long runNowSlotMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
        Intrinsics.checkNotNullParameter(customDays, "customDays");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(targetMode, "targetMode");
        Intrinsics.checkNotNullParameter(runHistory, "runHistory");
        Intrinsics.checkNotNullParameter(triggerKind, "triggerKind");
        this.id = id;
        this.label = label;
        this.timeOfDayHour = timeOfDayHour;
        this.timeOfDayMinute = timeOfDayMinute;
        this.repeatMode = repeatMode;
        this.customDays = customDays;
        this.prompt = prompt;
        this.targetMode = targetMode;
        this.modelId = modelId;
        this.modelBinding = modelBinding;
        this.thinkingLevel = thinkingLevel;
        this.prefillToolCall = prefillToolCall;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.startDateMs = startDateMs;
        this.endDateMs = endDateMs;
        this.lastFiredAt = lastFiredAt;
        this.lastResultPreview = lastResultPreview;
        this.lastResultSessionId = lastResultSessionId;
        this.runHistory = runHistory;
        this.fireCount = fireCount;
        this.triggerKind = triggerKind;
        this.delaySec = delaySec;
        this.intervalSec = intervalSec;
        this.maxFires = maxFires;
        this.onCompletionOf = onCompletionOf;
        this.anchorMs = anchorMs;
        this.triggeredCount = triggeredCount;
        this.creatorSessionId = creatorSessionId;
        this.runNowSlotMs = runNowSlotMs;
    }

    public /* synthetic */ ScheduledTask(String str, String str2, int i, int i2, ScheduledRepeatMode scheduledRepeatMode, Set set, String str3, ScheduledTargetMode scheduledTargetMode, String str4, String str5, ThinkingLevel thinkingLevel, PrefilledToolCall prefilledToolCall, boolean z, long j, Long l, Long l2, Long l3, String str6, String str7, List list, Integer num, ScheduledTriggerKind scheduledTriggerKind, Long l4, Long l5, Integer num2, String str8, Long l6, Integer num3, String str9, Long l7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, i, i2, scheduledRepeatMode, (i3 & 32) != 0 ? SetsKt.emptySet() : set, str3, (i3 & 128) != 0 ? ScheduledTargetMode.NewSession.INSTANCE : scheduledTargetMode, (i3 & 256) != 0 ? null : str4, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : thinkingLevel, (i3 & 2048) != 0 ? null : prefilledToolCall, (i3 & 4096) != 0 ? true : z, (i3 & 8192) != 0 ? System.currentTimeMillis() : j, (i3 & 16384) != 0 ? null : l, (32768 & i3) != 0 ? null : l2, (65536 & i3) != 0 ? null : l3, (131072 & i3) != 0 ? null : str6, (262144 & i3) != 0 ? null : str7, (524288 & i3) != 0 ? CollectionsKt.emptyList() : list, (1048576 & i3) != 0 ? null : num, (2097152 & i3) != 0 ? ScheduledTriggerKind.CALENDAR : scheduledTriggerKind, (4194304 & i3) != 0 ? null : l4, (8388608 & i3) != 0 ? null : l5, (16777216 & i3) != 0 ? null : num2, (33554432 & i3) != 0 ? null : str8, (67108864 & i3) != 0 ? null : l6, (134217728 & i3) != 0 ? null : num3, (268435456 & i3) != 0 ? null : str9, (i3 & 536870912) != 0 ? null : l7);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getTimeOfDayHour() {
        return this.timeOfDayHour;
    }

    public final int getTimeOfDayMinute() {
        return this.timeOfDayMinute;
    }

    public final ScheduledRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final Set<Integer> getCustomDays() {
        return this.customDays;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final ScheduledTargetMode getTargetMode() {
        return this.targetMode;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelBinding() {
        return this.modelBinding;
    }

    public final ThinkingLevel getThinkingLevel() {
        return this.thinkingLevel;
    }

    public final PrefilledToolCall getPrefillToolCall() {
        return this.prefillToolCall;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Long getStartDateMs() {
        return this.startDateMs;
    }

    public final Long getEndDateMs() {
        return this.endDateMs;
    }

    public final Long getLastFiredAt() {
        return this.lastFiredAt;
    }

    public final String getLastResultPreview() {
        return this.lastResultPreview;
    }

    public final String getLastResultSessionId() {
        return this.lastResultSessionId;
    }

    public final List<ScheduledRun> getRunHistory() {
        return this.runHistory;
    }

    public final Integer getFireCount() {
        return this.fireCount;
    }

    public final ScheduledTriggerKind getTriggerKind() {
        return this.triggerKind;
    }

    public final Long getDelaySec() {
        return this.delaySec;
    }

    public final Long getIntervalSec() {
        return this.intervalSec;
    }

    public final Integer getMaxFires() {
        return this.maxFires;
    }

    public final String getOnCompletionOf() {
        return this.onCompletionOf;
    }

    public final Long getAnchorMs() {
        return this.anchorMs;
    }

    public final Integer getTriggeredCount() {
        return this.triggeredCount;
    }

    public final String getCreatorSessionId() {
        return this.creatorSessionId;
    }

    public final Long getRunNowSlotMs() {
        return this.runNowSlotMs;
    }

    public final boolean isCalendar() {
        return this.triggerKind == ScheduledTriggerKind.CALENDAR;
    }

    public final boolean getUsesAnchor() {
        return this.triggerKind == ScheduledTriggerKind.AFTER || this.triggerKind == ScheduledTriggerKind.INTERVAL;
    }

    public final boolean isOneShot() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.triggerKind.ordinal()]) {
            case 1:
                return this.repeatMode == ScheduledRepeatMode.ONCE;
            case 2:
            case 3:
                return true;
            case 4:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Integer getRemainingFires() {
        Integer num;
        if (this.triggerKind != ScheduledTriggerKind.INTERVAL || (num = this.maxFires) == null) {
            return null;
        }
        int it = num.intValue();
        Integer num2 = this.triggeredCount;
        return Integer.valueOf(RangesKt.coerceAtLeast(it - (num2 != null ? num2.intValue() : 0), 0));
    }

    public final int getFiresSoFar() {
        Integer num = this.fireCount;
        return num != null ? num.intValue() : this.runHistory.size();
    }

    public static /* synthetic */ Long nextTriggerMs$default(ScheduledTask scheduledTask, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return scheduledTask.nextTriggerMs(j);
    }

    public final Long nextTriggerMs(long now) {
        long candidate;
        long candidate2;
        int safety;
        Long l;
        if (!this.enabled) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.triggerKind.ordinal()]) {
            case 1:
                Long l2 = this.startDateMs;
                long it = Long.MIN_VALUE;
                long jLongValue = l2 != null ? l2.longValue() : Long.MIN_VALUE;
                Long l3 = this.runNowSlotMs;
                if (l3 != null) {
                    long it2 = l3.longValue();
                    it = it2 + 1;
                }
                long floor = Math.max(now, Math.max(jLongValue, it));
                Calendar cal = Calendar.getInstance();
                cal.setTimeInMillis(floor);
                cal.set(11, this.timeOfDayHour);
                cal.set(12, this.timeOfDayMinute);
                cal.set(13, 0);
                cal.set(14, 0);
                switch (WhenMappings.$EnumSwitchMapping$1[this.repeatMode.ordinal()]) {
                    case 1:
                    case 2:
                        if (cal.getTimeInMillis() < floor) {
                            cal.add(6, 1);
                        }
                        candidate = cal.getTimeInMillis();
                        break;
                    case 3:
                        if (cal.getTimeInMillis() < floor) {
                            cal.add(6, 1);
                        }
                        int safety2 = 8;
                        while (true) {
                            int safety3 = safety2 - 1;
                            if (safety2 > 0) {
                                int it3 = cal.get(7);
                                int it4 = (it3 == 7 || it3 == 1) ? 1 : 0;
                                if (it4 != 0) {
                                    cal.add(6, 1);
                                    safety2 = safety3;
                                }
                            }
                        }
                        candidate = cal.getTimeInMillis();
                        break;
                    case 4:
                        if (this.customDays.isEmpty()) {
                            return null;
                        }
                        if (cal.getTimeInMillis() < floor) {
                            cal.add(6, 1);
                        }
                        int safety4 = 8;
                        while (true) {
                            safety = safety4 - 1;
                            if (safety4 > 0 && !this.customDays.contains(Integer.valueOf(cal.get(7)))) {
                                cal.add(6, 1);
                                safety4 = safety;
                            }
                        }
                        if (safety < 0) {
                            return null;
                        }
                        candidate = cal.getTimeInMillis();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                Long end = this.endDateMs;
                if (end == null) {
                    candidate2 = candidate;
                } else {
                    Calendar $this$nextTriggerMs_u24lambda_u244 = Calendar.getInstance();
                    candidate2 = candidate;
                    $this$nextTriggerMs_u24lambda_u244.setTimeInMillis(end.longValue());
                    $this$nextTriggerMs_u24lambda_u244.set(11, 23);
                    $this$nextTriggerMs_u24lambda_u244.set(12, 59);
                    $this$nextTriggerMs_u24lambda_u244.set(13, 59);
                    $this$nextTriggerMs_u24lambda_u244.set(14, 999);
                    long endOfDay = $this$nextTriggerMs_u24lambda_u244.getTimeInMillis();
                    if (candidate2 > endOfDay) {
                        return null;
                    }
                }
                return Long.valueOf(candidate2);
            case 2:
                Integer num = this.triggeredCount;
                if ((num != null ? num.intValue() : 0) >= 1 || (l = this.delaySec) == null) {
                    return null;
                }
                long d = l.longValue();
                Long l4 = this.anchorMs;
                return Long.valueOf(Math.max(now, (l4 != null ? l4.longValue() : this.createdAt) + (((long) 1000) * d)));
            case 3:
                return null;
            case 4:
                Long l5 = this.intervalSec;
                if (l5 == null) {
                    return null;
                }
                long iv = l5.longValue();
                if (this.maxFires != null) {
                    Integer num2 = this.triggeredCount;
                    if ((num2 != null ? num2.intValue() : 0) >= this.maxFires.intValue()) {
                        return null;
                    }
                }
                Long l6 = this.anchorMs;
                return Long.valueOf(Math.max(now, (l6 != null ? l6.longValue() : this.createdAt) + (((long) 1000) * iv)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u247 = new JSONObject();
        $this$toJson_u24lambda_u247.put("id", this.id);
        $this$toJson_u24lambda_u247.put("label", this.label);
        $this$toJson_u24lambda_u247.put("hour", this.timeOfDayHour);
        $this$toJson_u24lambda_u247.put("minute", this.timeOfDayMinute);
        $this$toJson_u24lambda_u247.put("repeatMode", this.repeatMode.name());
        $this$toJson_u24lambda_u247.put("customDays", CollectionsKt.joinToString$default(this.customDays, ",", null, null, 0, null, null, 62, null));
        $this$toJson_u24lambda_u247.put(PageDialog.PROMPT, this.prompt);
        $this$toJson_u24lambda_u247.put("targetMode", this.targetMode.encode());
        if (this.modelId != null) {
            $this$toJson_u24lambda_u247.put("modelId", this.modelId);
        }
        if (this.modelBinding != null) {
            $this$toJson_u24lambda_u247.put("modelBinding", this.modelBinding);
        }
        if (this.thinkingLevel != null) {
            $this$toJson_u24lambda_u247.put("thinkingLevel", this.thinkingLevel.name());
        }
        if (this.prefillToolCall != null) {
            $this$toJson_u24lambda_u247.put("prefillToolCall", this.prefillToolCall.toJson());
        }
        $this$toJson_u24lambda_u247.put("enabled", this.enabled);
        $this$toJson_u24lambda_u247.put("createdAt", this.createdAt);
        if (this.startDateMs != null) {
            $this$toJson_u24lambda_u247.put("startDateMs", this.startDateMs.longValue());
        }
        if (this.endDateMs != null) {
            $this$toJson_u24lambda_u247.put("endDateMs", this.endDateMs.longValue());
        }
        if (this.lastFiredAt != null) {
            $this$toJson_u24lambda_u247.put("lastFiredAt", this.lastFiredAt.longValue());
        }
        if (this.lastResultPreview != null) {
            $this$toJson_u24lambda_u247.put("lastResultPreview", this.lastResultPreview);
        }
        if (this.lastResultSessionId != null) {
            $this$toJson_u24lambda_u247.put("lastResultSessionId", this.lastResultSessionId);
        }
        if (!this.runHistory.isEmpty()) {
            JSONArray $this$toJson_u24lambda_u247_u24lambda_u246 = new JSONArray();
            Iterable $this$forEach$iv = this.runHistory;
            for (Object element$iv : $this$forEach$iv) {
                ScheduledRun it = (ScheduledRun) element$iv;
                $this$toJson_u24lambda_u247_u24lambda_u246.put(it.toJson());
            }
            Unit unit = Unit.INSTANCE;
            $this$toJson_u24lambda_u247.put("runHistory", $this$toJson_u24lambda_u247_u24lambda_u246);
        }
        if (this.fireCount != null) {
            $this$toJson_u24lambda_u247.put("fireCount", this.fireCount.intValue());
        }
        if (this.triggerKind != ScheduledTriggerKind.CALENDAR) {
            $this$toJson_u24lambda_u247.put("trigger", this.triggerKind.name());
        }
        if (this.delaySec != null) {
            $this$toJson_u24lambda_u247.put("delaySec", this.delaySec.longValue());
        }
        if (this.intervalSec != null) {
            $this$toJson_u24lambda_u247.put("intervalSec", this.intervalSec.longValue());
        }
        if (this.maxFires != null) {
            $this$toJson_u24lambda_u247.put("maxFires", this.maxFires.intValue());
        }
        if (this.onCompletionOf != null) {
            $this$toJson_u24lambda_u247.put("onCompletionOf", this.onCompletionOf);
        }
        if (this.anchorMs != null) {
            $this$toJson_u24lambda_u247.put("anchorMs", this.anchorMs.longValue());
        }
        if (this.triggeredCount != null) {
            $this$toJson_u24lambda_u247.put("triggeredCount", this.triggeredCount.intValue());
        }
        if (this.creatorSessionId != null) {
            $this$toJson_u24lambda_u247.put("creatorSessionId", this.creatorSessionId);
        }
        if (this.runNowSlotMs != null) {
            $this$toJson_u24lambda_u247.put("runNowSlotMs", this.runNowSlotMs.longValue());
        }
        return $this$toJson_u24lambda_u247;
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTask$Companion;", "", "<init>", "()V", "MAX_RUN_HISTORY", "", "fromJson", "Lcom/openminis/app/scheduled/ScheduledTask;", "o", "Lorg/json/JSONObject;", "RESULT_PLACEHOLDER", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:68:0x0202  */
        public final ScheduledTask fromJson(JSONObject o) throws JSONException {
            Object objM13175constructorimpl;
            String str;
            String strOptString;
            List listEmptyList;
            Object objM13175constructorimpl2;
            Long l;
            String strOptString2;
            Intrinsics.checkNotNullParameter(o, "o");
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString3 = o.optString("label", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            int iOptInt = o.optInt("hour", 9);
            int iOptInt2 = o.optInt("minute", 0);
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                String strOptString4 = o.optString("repeatMode", "ONCE");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(ScheduledRepeatMode.valueOf(strOptString4));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            ScheduledRepeatMode scheduledRepeatMode = ScheduledRepeatMode.ONCE;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = scheduledRepeatMode;
            }
            ScheduledRepeatMode scheduledRepeatMode2 = (ScheduledRepeatMode) objM13175constructorimpl;
            String strOptString5 = o.optString("customDays", "");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) strOptString5, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) element$iv$iv$iv).toString());
                if (intOrNull != null) {
                    destination$iv$iv.add(intOrNull);
                }
            }
            Set set = CollectionsKt.toSet((List) destination$iv$iv);
            String strOptString6 = o.optString(PageDialog.PROMPT, "");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            ScheduledTargetMode scheduledTargetModeDecode = ScheduledTargetMode.INSTANCE.decode(o.optString("targetMode", null));
            String strOptString7 = o.has("modelId") ? o.optString("modelId", null) : null;
            String strOptString8 = o.has("modelBinding") ? o.optString("modelBinding", null) : null;
            String it = o.optString("thinkingLevel", "");
            Intrinsics.checkNotNull(it);
            if (!(it.length() > 0)) {
                it = null;
            }
            ThinkingLevel orNull = it != null ? ThinkingLevel.INSTANCE.parseOrNull(it) : null;
            PrefilledToolCall prefilledToolCallFromJson = PrefilledToolCall.INSTANCE.fromJson(o.optJSONObject("prefillToolCall"));
            boolean zOptBoolean = o.optBoolean("enabled", true);
            ThinkingLevel thinkingLevel = orNull;
            String str2 = strOptString7;
            long jOptLong = o.optLong("createdAt", System.currentTimeMillis());
            Long lValueOf = o.has("startDateMs") ? Long.valueOf(o.optLong("startDateMs")) : null;
            Long lValueOf2 = o.has("endDateMs") ? Long.valueOf(o.optLong("endDateMs")) : null;
            Long lValueOf3 = o.has("lastFiredAt") ? Long.valueOf(o.optLong("lastFiredAt")) : null;
            if (o.has("lastResultPreview")) {
                str = null;
                strOptString = o.optString("lastResultPreview", null);
            } else {
                str = null;
                strOptString = null;
            }
            String strOptString9 = o.has("lastResultSessionId") ? o.optString("lastResultSessionId", str) : null;
            JSONArray arr = o.optJSONArray("runHistory");
            if (arr != null) {
                List $this$fromJson_u24lambda_u246_u24lambda_u245 = CollectionsKt.createListBuilder();
                int i = 0;
                for (int length = arr.length(); i < length; length = length) {
                    JSONObject it2 = arr.optJSONObject(i);
                    if (it2 != null) {
                        $this$fromJson_u24lambda_u246_u24lambda_u245.add(ScheduledRun.INSTANCE.fromJson(it2));
                    }
                    i++;
                    arr = arr;
                }
                List listBuild = CollectionsKt.build($this$fromJson_u24lambda_u246_u24lambda_u245);
                if (listBuild == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = listBuild;
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            Integer numValueOf = o.has("fireCount") ? Integer.valueOf(o.optInt("fireCount")) : null;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                String strOptString10 = o.optString("trigger", "CALENDAR");
                Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                objM13175constructorimpl2 = Result.m13175constructorimpl(ScheduledTriggerKind.valueOf(strOptString10));
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            ScheduledTriggerKind scheduledTriggerKind = ScheduledTriggerKind.CALENDAR;
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = scheduledTriggerKind;
            }
            ScheduledTriggerKind scheduledTriggerKind2 = (ScheduledTriggerKind) objM13175constructorimpl2;
            Long lValueOf4 = o.has("delaySec") ? Long.valueOf(o.optLong("delaySec")) : null;
            Long lValueOf5 = o.has("intervalSec") ? Long.valueOf(o.optLong("intervalSec")) : null;
            Integer numValueOf2 = o.has("maxFires") ? Integer.valueOf(o.optInt("maxFires")) : null;
            String strOptString11 = o.has("onCompletionOf") ? o.optString("onCompletionOf", null) : null;
            Long lValueOf6 = o.has("anchorMs") ? Long.valueOf(o.optLong("anchorMs")) : null;
            Integer numValueOf3 = o.has("triggeredCount") ? Integer.valueOf(o.optInt("triggeredCount")) : null;
            if (o.has("creatorSessionId")) {
                l = null;
                strOptString2 = o.optString("creatorSessionId", null);
            } else {
                l = null;
                strOptString2 = null;
            }
            return new ScheduledTask(string, strOptString3, iOptInt, iOptInt2, scheduledRepeatMode2, set, strOptString6, scheduledTargetModeDecode, str2, strOptString8, thinkingLevel, prefilledToolCallFromJson, zOptBoolean, jOptLong, lValueOf, lValueOf2, lValueOf3, strOptString, strOptString9, listEmptyList, numValueOf, scheduledTriggerKind2, lValueOf4, lValueOf5, numValueOf2, strOptString11, lValueOf6, numValueOf3, strOptString2, o.has("runNowSlotMs") ? Long.valueOf(o.optLong("runNowSlotMs")) : l);
        }
    }
}
