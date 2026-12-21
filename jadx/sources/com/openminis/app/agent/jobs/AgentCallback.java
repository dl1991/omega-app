package com.openminis.app.agent.jobs;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AgentCallback.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@AB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J¬\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u000eHÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u0018R\u0013\u0010)\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b*\u0010!¨\u0006B"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentCallback;", "", "kind", "Lcom/openminis/app/agent/jobs/AgentCallback$Kind;", "jobId", "", "childSessionId", ChatSearchUnits.TITLE, NotificationCompat.CATEGORY_STATUS, "tier", "elapsed", "tool", MainScreenWatch.KEY_ACTIVITY, "turn", "", "agentName", ShellService.KEY_COPY_SUMMARY, "siblings", ChatSearchUnits.BODY, "<init>", "(Lcom/openminis/app/agent/jobs/AgentCallback$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/agent/jobs/AgentCallback$Kind;", "getJobId", "()Ljava/lang/String;", "getChildSessionId", "getTitle", "getStatus", "getTier", "getElapsed", "getTool", "getActivity", "getTurn", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAgentName", "getSummary", "getSiblings", "getBody", "xml", "getXml", "elapsedSeconds", "getElapsedSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Lcom/openminis/app/agent/jobs/AgentCallback$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/agent/jobs/AgentCallback;", "equals", "", "other", "hashCode", "toString", "Kind", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgentCallback {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "agent_callback";
    private final String activity;
    private final String agentName;
    private final String body;
    private final String childSessionId;
    private final String elapsed;
    private final String jobId;
    private final Kind kind;
    private final String siblings;
    private final String status;
    private final String summary;
    private final String tier;
    private final String title;
    private final String tool;
    private final Integer turn;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getTurn() {
        return this.turn;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAgentName() {
        return this.agentName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSiblings() {
        return this.siblings;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChildSessionId() {
        return this.childSessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getElapsed() {
        return this.elapsed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActivity() {
        return this.activity;
    }

    public final AgentCallback copy(Kind kind, String jobId, String childSessionId, String title, String status, String tier, String elapsed, String tool, String activity, Integer turn, String agentName, String summary, String siblings, String body) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(body, "body");
        return new AgentCallback(kind, jobId, childSessionId, title, status, tier, elapsed, tool, activity, turn, agentName, summary, siblings, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentCallback)) {
            return false;
        }
        AgentCallback agentCallback = (AgentCallback) other;
        return this.kind == agentCallback.kind && Intrinsics.areEqual(this.jobId, agentCallback.jobId) && Intrinsics.areEqual(this.childSessionId, agentCallback.childSessionId) && Intrinsics.areEqual(this.title, agentCallback.title) && Intrinsics.areEqual(this.status, agentCallback.status) && Intrinsics.areEqual(this.tier, agentCallback.tier) && Intrinsics.areEqual(this.elapsed, agentCallback.elapsed) && Intrinsics.areEqual(this.tool, agentCallback.tool) && Intrinsics.areEqual(this.activity, agentCallback.activity) && Intrinsics.areEqual(this.turn, agentCallback.turn) && Intrinsics.areEqual(this.agentName, agentCallback.agentName) && Intrinsics.areEqual(this.summary, agentCallback.summary) && Intrinsics.areEqual(this.siblings, agentCallback.siblings) && Intrinsics.areEqual(this.body, agentCallback.body);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.kind.hashCode() * 31) + this.jobId.hashCode()) * 31) + (this.childSessionId == null ? 0 : this.childSessionId.hashCode())) * 31) + this.title.hashCode()) * 31) + this.status.hashCode()) * 31) + (this.tier == null ? 0 : this.tier.hashCode())) * 31) + (this.elapsed == null ? 0 : this.elapsed.hashCode())) * 31) + (this.tool == null ? 0 : this.tool.hashCode())) * 31) + (this.activity == null ? 0 : this.activity.hashCode())) * 31) + (this.turn == null ? 0 : this.turn.hashCode())) * 31) + (this.agentName == null ? 0 : this.agentName.hashCode())) * 31) + (this.summary == null ? 0 : this.summary.hashCode())) * 31) + (this.siblings != null ? this.siblings.hashCode() : 0)) * 31) + this.body.hashCode();
    }

    public String toString() {
        return "AgentCallback(kind=" + this.kind + ", jobId=" + this.jobId + ", childSessionId=" + this.childSessionId + ", title=" + this.title + ", status=" + this.status + ", tier=" + this.tier + ", elapsed=" + this.elapsed + ", tool=" + this.tool + ", activity=" + this.activity + ", turn=" + this.turn + ", agentName=" + this.agentName + ", summary=" + this.summary + ", siblings=" + this.siblings + ", body=" + this.body + ")";
    }

    public AgentCallback(Kind kind, String jobId, String childSessionId, String title, String status, String tier, String elapsed, String tool, String activity, Integer turn, String agentName, String summary, String siblings, String body) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(body, "body");
        this.kind = kind;
        this.jobId = jobId;
        this.childSessionId = childSessionId;
        this.title = title;
        this.status = status;
        this.tier = tier;
        this.elapsed = elapsed;
        this.tool = tool;
        this.activity = activity;
        this.turn = turn;
        this.agentName = agentName;
        this.summary = summary;
        this.siblings = siblings;
        this.body = body;
    }

    public /* synthetic */ AgentCallback(Kind kind, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kind, str, str2, str3, str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, str12);
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final String getChildSessionId() {
        return this.childSessionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTier() {
        return this.tier;
    }

    public final String getElapsed() {
        return this.elapsed;
    }

    public final String getTool() {
        return this.tool;
    }

    public final String getActivity() {
        return this.activity;
    }

    public final Integer getTurn() {
        return this.turn;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getSiblings() {
        return this.siblings;
    }

    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: compiled from: AgentCallback.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentCallback$Kind;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "PROGRESS", "FINISHED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        PROGRESS(NotificationCompat.CATEGORY_PROGRESS),
        FINISHED("finished");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Kind(String wire) {
            this.wire = wire;
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    public final String getXml() {
        List attrs = CollectionsKt.mutableListOf(TuplesKt.to("kind", this.kind.getWire()), TuplesKt.to("job", this.jobId));
        String str = this.childSessionId;
        if (!(str == null || str.length() == 0)) {
            attrs.add(TuplesKt.to("session", this.childSessionId));
        }
        attrs.add(TuplesKt.to(ChatSearchUnits.TITLE, this.title));
        attrs.add(TuplesKt.to(NotificationCompat.CATEGORY_STATUS, this.status));
        String str2 = this.tier;
        if (!(str2 == null || str2.length() == 0)) {
            attrs.add(TuplesKt.to("model", this.tier));
        }
        String str3 = this.agentName;
        if (!(str3 == null || str3.length() == 0)) {
            attrs.add(TuplesKt.to("agent", this.agentName));
        }
        String str4 = this.elapsed;
        if (!(str4 == null || str4.length() == 0)) {
            attrs.add(TuplesKt.to("elapsed", this.elapsed));
        }
        String str5 = this.tool;
        if (!(str5 == null || str5.length() == 0)) {
            attrs.add(TuplesKt.to("tool", this.tool));
        }
        String str6 = this.activity;
        if (!(str6 == null || str6.length() == 0)) {
            attrs.add(TuplesKt.to(MainScreenWatch.KEY_ACTIVITY, this.activity));
        }
        if (this.turn != null && this.turn.intValue() > 0) {
            attrs.add(TuplesKt.to("turn", this.turn.toString()));
        }
        String open = "<agent_callback " + CollectionsKt.joinToString$default(attrs, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.agent.jobs.AgentCallback$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentCallback._get_xml_$lambda$0((Pair) obj);
            }
        }, 30, null) + ">";
        List lines = CollectionsKt.mutableListOf(open);
        String str7 = this.summary;
        if (!(str7 == null || str7.length() == 0)) {
            lines.add("<summary>" + INSTANCE.escapeText(this.summary) + "</summary>");
        }
        String str8 = this.siblings;
        if (!(str8 == null || str8.length() == 0)) {
            lines.add("<other_sub_agents>" + INSTANCE.escapeText(this.siblings) + "</other_sub_agents>");
        }
        String bodyTag = this.kind == Kind.FINISHED ? "result" : "last_message";
        lines.add("<" + bodyTag + ">");
        lines.add(this.body);
        lines.add("</" + bodyTag + ">");
        lines.add("</agent_callback>");
        return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_xml_$lambda$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirst() + "=\"" + INSTANCE.escapeAttr((String) it.getSecond()) + "\"";
    }

    public final Integer getElapsedSeconds() {
        String e = this.elapsed;
        if (e == null) {
            return null;
        }
        int m = StringsKt.indexOf$default((CharSequence) e, 'm', 0, false, 6, (Object) null);
        if (m >= 0) {
            String strSubstring = e.substring(0, m);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
            int mins = intOrNull != null ? intOrNull.intValue() : 0;
            String strSubstring2 = e.substring(m + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.removeSuffix(strSubstring2, (CharSequence) "s"));
            int secs = intOrNull2 != null ? intOrNull2.intValue() : 0;
            return Integer.valueOf((mins * 60) + secs);
        }
        return StringsKt.toIntOrNull(StringsKt.removeSuffix(e, (CharSequence) "s"));
    }

    /* JADX INFO: compiled from: AgentCallback.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentCallback$Companion;", "", "<init>", "()V", "TAG", "", "isCallbackText", "", "text", "parse", "Lcom/openminis/app/agent/jobs/AgentCallback;", "parseAttributes", "", "s", InterfacesKt.DESCRIBED_ELEMENT, HintConstants.AUTOFILL_HINT_NAME, "escapeAttr", "escapeText", "unescapeText", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isCallbackText(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return StringsKt.startsWith$default(text, "<agent_callback ", false, 2, (Object) null) || StringsKt.startsWith$default(text, "<agent_callback>", false, 2, (Object) null);
        }

        public final AgentCallback parse(String text) {
            Kind kind;
            String inner;
            Intrinsics.checkNotNullParameter(text, "text");
            if (!isCallbackText(text)) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text, '>', 0, false, 6, (Object) null));
            int it = numValueOf.intValue();
            if (!(it >= 0)) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            int openEnd = numValueOf.intValue();
            int attrStart = RangesKt.coerceAtMost(15, openEnd);
            String strSubstring = text.substring(attrStart, openEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Map<String, String> attributes = parseAttributes(strSubstring);
            String str = attributes.get("kind");
            if (Intrinsics.areEqual(str, NotificationCompat.CATEGORY_PROGRESS)) {
                kind = Kind.PROGRESS;
            } else {
                if (!Intrinsics.areEqual(str, "finished")) {
                    return null;
                }
                kind = Kind.FINISHED;
            }
            String jobId = attributes.get("job");
            if (jobId == null) {
                return null;
            }
            String after = text.substring(openEnd + 1);
            Intrinsics.checkNotNullExpressionValue(after, "substring(...)");
            int close = StringsKt.lastIndexOf$default((CharSequence) after, "</agent_callback>", 0, false, 6, (Object) null);
            if (close >= 0) {
                inner = after.substring(0, close);
                Intrinsics.checkNotNullExpressionValue(inner, "substring(...)");
            } else {
                inner = after;
            }
            String bodyTag = kind == Kind.FINISHED ? "result" : "last_message";
            String str2 = attributes.get("session");
            String str3 = attributes.get(ChatSearchUnits.TITLE);
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            String str5 = attributes.get(NotificationCompat.CATEGORY_STATUS);
            if (str5 == null) {
                str5 = kind == Kind.FINISHED ? "done" : "running";
            }
            String str6 = str5;
            String str7 = attributes.get("model");
            String str8 = attributes.get("elapsed");
            String str9 = attributes.get("tool");
            String str10 = attributes.get(MainScreenWatch.KEY_ACTIVITY);
            String str11 = attributes.get("turn");
            Integer intOrNull = str11 != null ? StringsKt.toIntOrNull(str11) : null;
            String str12 = attributes.get("agent");
            String p0 = element(ShellService.KEY_COPY_SUMMARY, inner);
            String strUnescapeText = p0 != null ? unescapeText(p0) : null;
            String p1 = element("other_sub_agents", inner);
            String p2 = p1 != null ? unescapeText(p1) : null;
            String strElement = element(bodyTag, inner);
            if (strElement == null) {
                strElement = StringsKt.trim((CharSequence) inner).toString();
            }
            return new AgentCallback(kind, jobId, str2, str4, str6, str7, str8, str9, str10, intOrNull, str12, strUnescapeText, p2, strElement);
        }

        private final Map<String, String> parseAttributes(String s) {
            Map out = new LinkedHashMap();
            String rest = s;
            while (true) {
                Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) rest, '=', 0, false, 6, (Object) null));
                int it = numValueOf.intValue();
                int it2 = it >= 0 ? 1 : 0;
                if (it2 == 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    break;
                }
                int eq = numValueOf.intValue();
                String strSubstring = rest.substring(0, eq);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String key = StringsKt.trim((CharSequence) strSubstring).toString();
                String afterEq = rest.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(afterEq, "substring(...)");
                Integer numValueOf2 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) afterEq, '\"', 0, false, 6, (Object) null));
                int it3 = numValueOf2.intValue();
                int it4 = it3 >= 0 ? 1 : 0;
                if (it4 == 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 == null) {
                    break;
                }
                int q1 = numValueOf2.intValue();
                Integer numValueOf3 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) afterEq, '\"', q1 + 1, false, 4, (Object) null));
                int it5 = numValueOf3.intValue();
                Integer num = it5 >= 0 ? numValueOf3 : null;
                if (num == null) {
                    break;
                }
                int q2 = num.intValue();
                String strSubstring2 = afterEq.substring(q1 + 1, q2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                out.put(key, unescapeText(strSubstring2));
                String strSubstring3 = afterEq.substring(q2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                rest = strSubstring3;
            }
            return out;
        }

        private final String element(String name, String s) {
            int close;
            int start;
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) s, "<" + name + ">", 0, false, 6, (Object) null));
            int it = numValueOf.intValue();
            int it2 = it >= 0 ? 1 : 0;
            if (it2 == 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            int open = numValueOf.intValue();
            Integer numValueOf2 = Integer.valueOf(StringsKt.lastIndexOf$default((CharSequence) s, "</" + name + ">", 0, false, 6, (Object) null));
            int it3 = numValueOf2.intValue();
            if (!(it3 >= 0)) {
                numValueOf2 = null;
            }
            if (numValueOf2 == null || (start = name.length() + open + 2) > (close = numValueOf2.intValue())) {
                return null;
            }
            String strSubstring = s.substring(start, close);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return StringsKt.trim((CharSequence) strSubstring).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String escapeAttr(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(escapeText(s), "\"", "&quot;", false, 4, (Object) null), StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String escapeText(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
        }

        private final String unescapeText(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&quot;", "\"", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null);
        }
    }
}
