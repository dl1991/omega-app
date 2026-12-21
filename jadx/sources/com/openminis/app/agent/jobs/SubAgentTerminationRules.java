package com.openminis.app.agent.jobs;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubAgentTermination.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bJ\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\tJ\"\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010'0\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTerminationRules;", "", "<init>", "()V", "NO_FINAL_ANSWER_LABEL", "", "NO_ANSWER_NOTE_PREFIX", "EMPTY_RESULT_NOTE_PREFIX", "endsWithFinalTurn", "", "turns", "", "Lcom/openminis/app/agent/jobs/SubAgentTerminationRules$TurnShape;", "shapesOf", "history", "Lcom/openminis/app/data/model/LLMMessage;", "shapesOfRows", "rows", "Lcom/openminis/app/data/db/MessageEntity;", "classify", "Lkotlin/Pair;", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;", "end", "Lcom/openminis/app/agent/jobs/SubAgentRunEnd;", "summarize", "text", "limit", "", "isFinalAnswer", "noAnswerNote", "t", "Lcom/openminis/app/agent/jobs/SubAgentTermination;", "helperResultText", "resultText", "toolResultStatus", "output", "success", "CANCELLED_MARKER_PREFIX", "lastActivity", "Lcom/openminis/app/agent/jobs/SubAgentToolSnapshot;", "TurnShape", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentTerminationRules {
    public static final int $stable = 0;
    private static final String CANCELLED_MARKER_PREFIX = "<system-reminder>The user cancelled this operation.";
    private static final String EMPTY_RESULT_NOTE_PREFIX = "(the agent ended with status ";
    public static final SubAgentTerminationRules INSTANCE = new SubAgentTerminationRules();
    public static final String NO_ANSWER_NOTE_PREFIX = "(the agent ended without a final answer";
    public static final String NO_FINAL_ANSWER_LABEL = "(The agent did not write a final answer; this is its last message before the run ended.)";

    private SubAgentTerminationRules() {
    }

    /* JADX INFO: compiled from: SubAgentTermination.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTerminationRules$TurnShape;", "", "isAssistant", "", "hasText", "hasToolUse", "<init>", "(ZZZ)V", "()Z", "getHasText", "getHasToolUse", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TurnShape {
        public static final int $stable = 0;
        private final boolean hasText;
        private final boolean hasToolUse;
        private final boolean isAssistant;

        public static /* synthetic */ TurnShape copy$default(TurnShape turnShape, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = turnShape.isAssistant;
            }
            if ((i & 2) != 0) {
                z2 = turnShape.hasText;
            }
            if ((i & 4) != 0) {
                z3 = turnShape.hasToolUse;
            }
            return turnShape.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsAssistant() {
            return this.isAssistant;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasText() {
            return this.hasText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasToolUse() {
            return this.hasToolUse;
        }

        public final TurnShape copy(boolean isAssistant, boolean hasText, boolean hasToolUse) {
            return new TurnShape(isAssistant, hasText, hasToolUse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TurnShape)) {
                return false;
            }
            TurnShape turnShape = (TurnShape) other;
            return this.isAssistant == turnShape.isAssistant && this.hasText == turnShape.hasText && this.hasToolUse == turnShape.hasToolUse;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isAssistant) * 31) + Boolean.hashCode(this.hasText)) * 31) + Boolean.hashCode(this.hasToolUse);
        }

        public String toString() {
            return "TurnShape(isAssistant=" + this.isAssistant + ", hasText=" + this.hasText + ", hasToolUse=" + this.hasToolUse + ")";
        }

        public TurnShape(boolean isAssistant, boolean hasText, boolean hasToolUse) {
            this.isAssistant = isAssistant;
            this.hasText = hasText;
            this.hasToolUse = hasToolUse;
        }

        public final boolean getHasText() {
            return this.hasText;
        }

        public final boolean getHasToolUse() {
            return this.hasToolUse;
        }

        public final boolean isAssistant() {
            return this.isAssistant;
        }
    }

    public final boolean endsWithFinalTurn(List<TurnShape> turns) {
        Intrinsics.checkNotNullParameter(turns, "turns");
        TurnShape last = (TurnShape) CollectionsKt.lastOrNull((List) turns);
        return last != null && last.isAssistant() && last.getHasText() && !last.getHasToolUse();
    }

    public final List<TurnShape> shapesOf(List<LLMMessage> history) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(history, "history");
        List<LLMMessage> $this$map$iv = history;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            LLMMessage m = (LLMMessage) item$iv$iv;
            List<AgentContentPart> contentParts = m.getContentParts();
            boolean z3 = m.getRole() == LLMMessage.Role.ASSISTANT;
            if (contentParts.isEmpty()) {
                z = !StringsKt.isBlank(m.getContent());
            } else {
                List<AgentContentPart> $this$any$iv = contentParts;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            AgentContentPart it2 = (AgentContentPart) element$iv;
                            if ((it2 instanceof AgentContentPart.Text) && !StringsKt.isBlank(((AgentContentPart.Text) it2).getText())) {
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
            }
            List<AgentContentPart> $this$any$iv2 = contentParts;
            if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                z2 = false;
            } else {
                Iterator it3 = $this$any$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    Iterable $this$any$iv3 = $this$any$iv2;
                    if (((AgentContentPart) element$iv2) instanceof AgentContentPart.ToolUse) {
                        z2 = true;
                        break;
                    }
                    $this$any$iv2 = $this$any$iv3;
                }
            }
            destination$iv$iv.add(new TurnShape(z3, z, z2));
        }
        return (List) destination$iv$iv;
    }

    public final List<TurnShape> shapesOfRows(List<MessageEntity> rows) {
        Iterable $this$map$iv;
        int i;
        Intrinsics.checkNotNullParameter(rows, "rows");
        List<MessageEntity> $this$map$iv2 = rows;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            MessageEntity r = (MessageEntity) item$iv$iv;
            boolean text = false;
            boolean tool = false;
            SubAgentTerminationRules subAgentTerminationRules = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONArray arr = new JSONArray(r.getPartsJson());
                int i2 = 0;
                int length = arr.length();
                while (i2 < length) {
                    JSONObject o = arr.optJSONObject(i2);
                    if (o == null) {
                        i = length;
                        $this$map$iv = $this$map$iv2;
                    } else {
                        i = length;
                        String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                        $this$map$iv = $this$map$iv2;
                        if (Intrinsics.areEqual(strOptString, "text")) {
                            String strOptString2 = o.optString("value");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            if (!StringsKt.isBlank(strOptString2)) {
                                text = true;
                            }
                        } else if (Intrinsics.areEqual(strOptString, "toolUse")) {
                            tool = true;
                        }
                    }
                    try {
                        i2++;
                        length = i;
                        $this$map$iv2 = $this$map$iv;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        destination$iv$iv.add(new TurnShape(Intrinsics.areEqual(r.getRole(), "assistant"), text, tool));
                        $this$map$iv2 = $this$map$iv;
                    }
                }
                $this$map$iv = $this$map$iv2;
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                $this$map$iv = $this$map$iv2;
            }
            destination$iv$iv.add(new TurnShape(Intrinsics.areEqual(r.getRole(), "assistant"), text, tool));
            $this$map$iv2 = $this$map$iv;
        }
        return (List) destination$iv$iv;
    }

    public final Pair<SubAgentTermination.Reason, String> classify(SubAgentRunEnd end) {
        Intrinsics.checkNotNullParameter(end, "end");
        if (Intrinsics.areEqual(end.getLoopStatus(), RemoteStatus.CANCELLED) || end.getUserCancelled()) {
            return TuplesKt.to(SubAgentTermination.Reason.CANCELLED, "stopped before it finished");
        }
        if (Intrinsics.areEqual(end.getLoopStatus(), "timeout")) {
            return TuplesKt.to(SubAgentTermination.Reason.TIMEOUT, "the time budget and the wrap-up grace ran out");
        }
        if (end.getHasFinalAnswer()) {
            return TuplesKt.to(SubAgentTermination.Reason.COMPLETED, null);
        }
        if (end.getBudgetExpired()) {
            return TuplesKt.to(SubAgentTermination.Reason.TIMEOUT, "the time budget ran out and the wrap-up turn produced no answer");
        }
        String errorText = end.getErrorText();
        String err = errorText != null ? StringsKt.trim((CharSequence) errorText).toString() : null;
        String str = err;
        if (!(str == null || str.length() == 0)) {
            return TuplesKt.to(SubAgentTermination.Reason.MODEL_ERROR, StringsKt.take(err, 300));
        }
        if (Intrinsics.areEqual(end.getLastToolStatus(), "failed")) {
            return TuplesKt.to(SubAgentTermination.Reason.TOOL_ERROR, "the last tool call failed and the model wrote no answer after it");
        }
        return TuplesKt.to(SubAgentTermination.Reason.MODEL_ERROR, "the model returned no text");
    }

    public static /* synthetic */ String summarize$default(SubAgentTerminationRules subAgentTerminationRules, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 300;
        }
        return subAgentTerminationRules.summarize(str, i);
    }

    public final String summarize(String text, int limit) {
        Intrinsics.checkNotNullParameter(text, "text");
        Iterable $this$filter$iv = new Regex("\\s+").split(text, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String collapsed = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (collapsed.length() > limit) {
            return StringsKt.take(collapsed, limit) + ToolTextTail.ELLIPSIS;
        }
        return collapsed;
    }

    public final boolean isFinalAnswer(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String t = StringsKt.trim((CharSequence) text).toString();
        if (t.length() == 0) {
            return false;
        }
        Iterable $this$none$iv = CollectionsKt.listOf((Object[]) new String[]{NO_FINAL_ANSWER_LABEL, NO_ANSWER_NOTE_PREFIX, EMPTY_RESULT_NOTE_PREFIX});
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it = (String) element$iv;
            if (StringsKt.startsWith$default(t, it, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final String noAnswerNote(SubAgentTermination t) {
        Intrinsics.checkNotNullParameter(t, "t");
        StringBuilder s = new StringBuilder(NO_ANSWER_NOTE_PREFIX).append(" - termination_reason=").append(t.getReason().getWire());
        String it = t.getDetail();
        if (it != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                s.append(": ").append(it);
            }
        }
        s.append(".");
        String tool = t.getLastTool();
        if (tool != null) {
            StringBuilder sbAppend = s.append(" Last tool: ").append(tool).append(" → ");
            String lastToolStatus = t.getLastToolStatus();
            if (lastToolStatus == null) {
                lastToolStatus = "unknown";
            }
            sbAppend.append(lastToolStatus);
            String it2 = t.getLastToolSummary();
            if (it2 != null) {
                String it3 = it2.length() > 0 ? it2 : null;
                if (it3 != null) {
                    s.append(": ").append(it3);
                }
            }
            s.append(".");
        }
        if (t.getPartialOutputAvailable()) {
            s.append(" It wrote partial notes before ending; they follow below.");
        }
        s.append(" Re-delegate with a narrower task or a larger budget rather than reading its transcript.)");
        String string = s.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String helperResultText(String resultText, SubAgentTermination t) {
        Intrinsics.checkNotNullParameter(resultText, "resultText");
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.getReason() == SubAgentTermination.Reason.COMPLETED) {
            return resultText;
        }
        String note = noAnswerNote(t);
        String partial = StringsKt.trim((CharSequence) resultText).toString();
        return partial.length() == 0 ? note : note + StringUtils.LF + partial;
    }

    public final String toolResultStatus(String output, boolean success) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (StringsKt.startsWith$default(output, CANCELLED_MARKER_PREFIX, false, 2, (Object) null)) {
            return RemoteStatus.CANCELLED;
        }
        return success ? "success" : "failed";
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c4 A[LOOP:4: B:77:0x0206->B:109:0x02c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02df  */
    /* JADX WARN: Code duplicated, block: B:113:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:123:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:128:0x030c  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5 A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:7:0x0033, B:8:0x0063, B:10:0x0069, B:12:0x0081, B:17:0x009b, B:21:0x00a5, B:24:0x00b4), top: B:135:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:95:0x028d A[Catch: all -> 0x02aa, TryCatch #2 {all -> 0x02aa, blocks: (B:86:0x026d, B:91:0x0281, B:95:0x028d, B:97:0x0296), top: B:137:0x026d }] */
    public final Pair<String, SubAgentToolSnapshot> lastActivity(List<MessageEntity> rows) {
        String str;
        String str2;
        Iterator it;
        Object objM13175constructorimpl;
        JSONObject tr;
        String id;
        String strOptString;
        boolean z;
        String str3;
        boolean z2;
        Object element;
        String it2;
        String str4;
        JSONObject jSONObjectOptJSONObject;
        String str5;
        String str6;
        JSONArray arr;
        int i;
        JSONObject v;
        Object objM13175constructorimpl2;
        SubAgentTerminationRules $this$lastActivity_u24lambda_u2414;
        String strOptString2;
        Collection destination$iv$iv;
        Intrinsics.checkNotNullParameter(rows, "rows");
        String message = "";
        Iterator it3 = CollectionsKt.asReversed(rows).iterator();
        while (true) {
            str = "";
            str2 = "assistant";
            if (!it3.hasNext()) {
                break;
            }
            MessageEntity r = (MessageEntity) it3.next();
            if (Intrinsics.areEqual(r.getRole(), "assistant")) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SubAgentTerminationRules $this$lastActivity_u24lambda_u2415 = this;
                    JSONArray arr2 = new JSONArray(r.getPartsJson());
                    Iterable $this$mapNotNull$iv = RangesKt.until(0, arr2.length());
                    Collection destination$iv$iv2 = new ArrayList();
                    Iterator<Integer> it4 = $this$mapNotNull$iv.iterator();
                    while (it4.hasNext()) {
                        int element$iv$iv$iv = ((IntIterator) it4).nextInt();
                        JSONObject it5 = arr2.optJSONObject(element$iv$iv$iv);
                        if (it5 != null) {
                            $this$lastActivity_u24lambda_u2414 = $this$lastActivity_u24lambda_u2415;
                            JSONObject jSONObject = Intrinsics.areEqual(it5.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text") ? it5 : null;
                            strOptString2 = jSONObject != null ? jSONObject.optString("value") : null;
                            if (strOptString2 != null) {
                                destination$iv$iv = destination$iv$iv2;
                                destination$iv$iv.add(strOptString2);
                            } else {
                                destination$iv$iv = destination$iv$iv2;
                            }
                            destination$iv$iv2 = destination$iv$iv;
                            $this$lastActivity_u24lambda_u2415 = $this$lastActivity_u24lambda_u2414;
                        } else {
                            $this$lastActivity_u24lambda_u2414 = $this$lastActivity_u24lambda_u2415;
                        }
                        if (strOptString2 != null) {
                            destination$iv$iv = destination$iv$iv2;
                            destination$iv$iv.add(strOptString2);
                        } else {
                            destination$iv$iv = destination$iv$iv2;
                        }
                        destination$iv$iv2 = destination$iv$iv;
                        $this$lastActivity_u24lambda_u2415 = $this$lastActivity_u24lambda_u2414;
                    }
                    objM13175constructorimpl2 = Result.m13175constructorimpl(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default((List) destination$iv$iv2, StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = "";
                }
                String text = (String) objM13175constructorimpl2;
                if (text.length() > 0) {
                    message = text;
                    break;
                }
            }
        }
        HashMap titles = new HashMap();
        HashMap names = new HashMap();
        for (MessageEntity r2 : rows) {
            if (Intrinsics.areEqual(r2.getRole(), str2)) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    SubAgentTerminationRules subAgentTerminationRules = this;
                    JSONArray arr3 = new JSONArray(r2.getPartsJson());
                    int i2 = 0;
                    int length = arr3.length();
                    while (i2 < length) {
                        JSONObject o = arr3.optJSONObject(i2);
                        if (o == null) {
                            arr = arr3;
                            i = length;
                            str5 = str;
                            str6 = str2;
                        } else {
                            arr = arr3;
                            i = length;
                            str5 = str;
                            try {
                                if (!Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolUse") || (v = o.optJSONObject("value")) == null) {
                                    str6 = str2;
                                } else {
                                    String id2 = v.optString("toolUseId");
                                    str6 = str2;
                                    names.put(id2, v.optString(HintConstants.AUTOFILL_HINT_NAME));
                                    String it6 = v.optString("description");
                                    Intrinsics.checkNotNull(it6);
                                    if (StringsKt.isBlank(it6)) {
                                        it6 = null;
                                    }
                                    if (it6 != null) {
                                        titles.put(id2, it6);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str6 = str2;
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                                str = str5;
                                str2 = str6;
                            }
                        }
                        try {
                            i2++;
                            arr3 = arr;
                            length = i;
                            str = str5;
                            str2 = str6;
                        } catch (Throwable th3) {
                            th = th3;
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                            str = str5;
                            str2 = str6;
                        }
                    }
                    String str7 = str;
                    String str8 = str2;
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    str = str7;
                    str2 = str8;
                } catch (Throwable th4) {
                    th = th4;
                    str5 = str;
                }
            }
        }
        String str9 = str;
        Iterator it7 = CollectionsKt.asReversed(rows).iterator();
        while (it7.hasNext()) {
            MessageEntity r3 = (MessageEntity) it7.next();
            try {
                Result.Companion companion6 = Result.INSTANCE;
                SubAgentTerminationRules it$iv$iv = this;
                JSONArray arr4 = new JSONArray(r3.getPartsJson());
                Iterable $this$mapNotNull$iv2 = RangesKt.downTo(arr4.length() - 1, 0);
                Collection destination$iv$iv3 = new ArrayList();
                Iterator<Integer> it8 = $this$mapNotNull$iv2.iterator();
                while (it8.hasNext()) {
                    int element$iv$iv$iv2 = ((IntIterator) it8).nextInt();
                    Object $this$lastActivity_u24lambda_u2420 = it$iv$iv;
                    JSONObject it9 = arr4.optJSONObject(element$iv$iv$iv2);
                    if (it9 != null) {
                        it = it7;
                        try {
                            JSONObject jSONObject2 = Intrinsics.areEqual(it9.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolResult") ? it9 : null;
                            jSONObjectOptJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject("value") : null;
                            if (jSONObjectOptJSONObject != null) {
                                destination$iv$iv3.add(jSONObjectOptJSONObject);
                            }
                            it$iv$iv = $this$lastActivity_u24lambda_u2420;
                            it7 = it;
                        } catch (Throwable th5) {
                            th = th5;
                            Result.Companion companion7 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            tr = (JSONObject) objM13175constructorimpl;
                            if (tr == null) {
                                id = tr.optString("toolUseId");
                                String output = tr.optString("output");
                                strOptString = tr.optString(HintConstants.AUTOFILL_HINT_NAME);
                                if (strOptString.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str4 = (String) names.get(id);
                                    if (str4 != null) {
                                        str9 = str4;
                                    }
                                    strOptString = str9;
                                }
                                str3 = strOptString;
                                if (str3.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    str3 = "tool";
                                }
                                element = str3;
                                it2 = (String) titles.get(id);
                                if (it2 != null) {
                                    element = element + " \"" + INSTANCE.summarize(it2, 80) + "\"";
                                }
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                Intrinsics.checkNotNull(output);
                                return TuplesKt.to(message, new SubAgentToolSnapshot((String) element, toolResultStatus(output, tr.optBoolean("success", true)), summarize$default(this, output, 0, 2, null)));
                            }
                            it7 = it;
                        }
                    } else {
                        it = it7;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        destination$iv$iv3.add(jSONObjectOptJSONObject);
                    }
                    it$iv$iv = $this$lastActivity_u24lambda_u2420;
                    it7 = it;
                }
                it = it7;
                objM13175constructorimpl = Result.m13175constructorimpl((JSONObject) CollectionsKt.firstOrNull((List) destination$iv$iv3));
            } catch (Throwable th6) {
                th = th6;
                it = it7;
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            tr = (JSONObject) objM13175constructorimpl;
            if (tr == null) {
                id = tr.optString("toolUseId");
                String output2 = tr.optString("output");
                strOptString = tr.optString(HintConstants.AUTOFILL_HINT_NAME);
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str4 = (String) names.get(id);
                    if (str4 != null) {
                        str9 = str4;
                    }
                    strOptString = str9;
                }
                str3 = strOptString;
                if (str3.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str3 = "tool";
                }
                element = str3;
                it2 = (String) titles.get(id);
                if (it2 != null) {
                    element = element + " \"" + INSTANCE.summarize(it2, 80) + "\"";
                }
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Intrinsics.checkNotNull(output2);
                return TuplesKt.to(message, new SubAgentToolSnapshot((String) element, toolResultStatus(output2, tr.optBoolean("success", true)), summarize$default(this, output2, 0, 2, null)));
            }
            it7 = it;
        }
        return TuplesKt.to(message, null);
    }
}
