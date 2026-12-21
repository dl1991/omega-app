package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.VoiceRole;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0001$BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JR\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentTaskArgs;", "", MainScreenWatch.KEY_TASK, "", "context", "maxMinutes", "", "wait", "", "progressReport", "agent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getTask", "()Ljava/lang/String;", "getContext", "getMaxMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWait", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProgressReport", "getAgent", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/ui/chat/SubAgentTaskArgs;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentTaskArgs {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String agent;
    private final String context;
    private final Integer maxMinutes;
    private final String progressReport;
    private final String task;
    private final Boolean wait;

    public static /* synthetic */ SubAgentTaskArgs copy$default(SubAgentTaskArgs subAgentTaskArgs, String str, String str2, Integer num, Boolean bool, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subAgentTaskArgs.task;
        }
        if ((i & 2) != 0) {
            str2 = subAgentTaskArgs.context;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            num = subAgentTaskArgs.maxMinutes;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            bool = subAgentTaskArgs.wait;
        }
        Boolean bool2 = bool;
        if ((i & 16) != 0) {
            str3 = subAgentTaskArgs.progressReport;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            str4 = subAgentTaskArgs.agent;
        }
        return subAgentTaskArgs.copy(str, str5, num2, bool2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxMinutes() {
        return this.maxMinutes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getWait() {
        return this.wait;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProgressReport() {
        return this.progressReport;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAgent() {
        return this.agent;
    }

    public final SubAgentTaskArgs copy(String task, String context, Integer maxMinutes, Boolean wait, String progressReport, String agent) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(context, "context");
        return new SubAgentTaskArgs(task, context, maxMinutes, wait, progressReport, agent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentTaskArgs)) {
            return false;
        }
        SubAgentTaskArgs subAgentTaskArgs = (SubAgentTaskArgs) other;
        return Intrinsics.areEqual(this.task, subAgentTaskArgs.task) && Intrinsics.areEqual(this.context, subAgentTaskArgs.context) && Intrinsics.areEqual(this.maxMinutes, subAgentTaskArgs.maxMinutes) && Intrinsics.areEqual(this.wait, subAgentTaskArgs.wait) && Intrinsics.areEqual(this.progressReport, subAgentTaskArgs.progressReport) && Intrinsics.areEqual(this.agent, subAgentTaskArgs.agent);
    }

    public int hashCode() {
        return (((((((((this.task.hashCode() * 31) + this.context.hashCode()) * 31) + (this.maxMinutes == null ? 0 : this.maxMinutes.hashCode())) * 31) + (this.wait == null ? 0 : this.wait.hashCode())) * 31) + (this.progressReport == null ? 0 : this.progressReport.hashCode())) * 31) + (this.agent != null ? this.agent.hashCode() : 0);
    }

    public String toString() {
        return "SubAgentTaskArgs(task=" + this.task + ", context=" + this.context + ", maxMinutes=" + this.maxMinutes + ", wait=" + this.wait + ", progressReport=" + this.progressReport + ", agent=" + this.agent + ")";
    }

    public SubAgentTaskArgs(String task, String context, Integer maxMinutes, Boolean wait, String progressReport, String agent) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(context, "context");
        this.task = task;
        this.context = context;
        this.maxMinutes = maxMinutes;
        this.wait = wait;
        this.progressReport = progressReport;
        this.agent = agent;
    }

    public /* synthetic */ SubAgentTaskArgs(String str, String str2, Integer num, Boolean bool, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }

    public final String getTask() {
        return this.task;
    }

    public final String getContext() {
        return this.context;
    }

    public final Integer getMaxMinutes() {
        return this.maxMinutes;
    }

    public final Boolean getWait() {
        return this.wait;
    }

    public final String getProgressReport() {
        return this.progressReport;
    }

    public final String getAgent() {
        return this.agent;
    }

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentTaskArgs$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/ui/chat/SubAgentTaskArgs;", "json", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:36:0x009e  */
        public final SubAgentTaskArgs parse(String json) {
            Object objM13175constructorimpl;
            Integer numValueOf;
            String str = json;
            String str2 = null;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(json));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject o = (JSONObject) objM13175constructorimpl;
            if (o == null) {
                return null;
            }
            String task = parse$text(o, MainScreenWatch.KEY_TASK);
            if (task.length() == 0) {
                return null;
            }
            String str3 = parse$text(o, "progress_report");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String progress = str3.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(progress, "toLowerCase(...)");
            String str4 = parse$text(o, "context");
            if (o.has("max_minutes")) {
                Double dValueOf = Double.valueOf(o.optDouble("max_minutes"));
                double it = dValueOf.doubleValue();
                if (Double.isNaN(it)) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    numValueOf = Integer.valueOf((int) dValueOf.doubleValue());
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            Boolean boolValueOf = o.has("wait") ? Boolean.valueOf(o.optBoolean("wait")) : null;
            String str5 = SetsKt.setOf((Object[]) new String[]{VoiceRole.NONE, "moderate", "frequent"}).contains(progress) ? progress : null;
            String str6 = parse$text(o, "agent");
            if (!(str6.length() == 0)) {
                str2 = str6;
            }
            return new SubAgentTaskArgs(task, str4, numValueOf, boolValueOf, str5, str2);
        }

        private static final String parse$text(JSONObject o, String key) {
            String strOptString = o.optString(key, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return StringsKt.trim((CharSequence) strOptString).toString();
        }
    }
}
