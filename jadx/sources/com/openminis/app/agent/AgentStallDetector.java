package com.openminis.app.agent;

import com.openminis.app.BuildConfig;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentStallDetector.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0004\u001d\u001e\u001f B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J2\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/openminis/app/agent/AgentStallDetector;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "repeatThreshold", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "hardRepeatThreshold", "forgiveAfter", "<init>", "(III)V", "last", "Lcom/openminis/app/agent/AgentStallDetector$Obs;", "stallRun", "actionRun", "progressRun", "value", "replans", "getReplans", "()I", "reset", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "observe", "Lcom/openminis/app/agent/AgentStallDetector$Outcome;", "toolName", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "args", "Lorg/json/JSONObject;", "title", "result", "failed", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "Verdict", "Outcome", "Obs", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentStallDetector {
    private int actionRun;
    private final int forgiveAfter;
    private final int hardRepeatThreshold;
    private Obs last;
    private int progressRun;
    private final int repeatThreshold;
    private int replans;
    private int stallRun;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> COSMETIC = SetsKt.setOf(new String[]{"tool_title", "reason", "thought", "explanation", "description"});
    private static final Regex RETRY_WORDS = new Regex("\\b(again|retry|retrying|once more|one more time|re-?try)\\b|再次|重新|再试|重试|再");

    public AgentStallDetector() {
        this(0, 0, 0, 7, null);
    }

    public AgentStallDetector(int repeatThreshold, int hardRepeatThreshold, int forgiveAfter) {
        this.repeatThreshold = repeatThreshold;
        this.hardRepeatThreshold = hardRepeatThreshold;
        this.forgiveAfter = forgiveAfter;
    }

    public /* synthetic */ AgentStallDetector(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 3 : i, (i4 & 2) != 0 ? 8 : i2, (i4 & 4) != 0 ? 8 : i3);
    }

    /* JADX INFO: compiled from: AgentStallDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/agent/AgentStallDetector$Verdict;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "<init>", "(Ljava/lang/String;I)V", "NONE", "REPLAN", "STOP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Verdict {
        NONE,
        REPLAN,
        STOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AgentStallDetector.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/agent/AgentStallDetector$Outcome;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "verdict", "Lcom/openminis/app/agent/AgentStallDetector$Verdict;", "toolName", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "title", "repeats", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "lastResult", "<init>", "(Lcom/openminis/app/agent/AgentStallDetector$Verdict;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getVerdict", "()Lcom/openminis/app/agent/AgentStallDetector$Verdict;", "getToolName", "()Ljava/lang/String;", "getTitle", "getRepeats", "()I", "getLastResult", "component1", "component2", "component3", "component4", "component5", "copy", "equals", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Outcome {
        public static final int $stable = 0;
        private final String lastResult;
        private final int repeats;
        private final String title;
        private final String toolName;
        private final Verdict verdict;

        public static /* synthetic */ Outcome copy$default(Outcome outcome, Verdict verdict, String str, String str2, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                verdict = outcome.verdict;
            }
            if ((i2 & 2) != 0) {
                str = outcome.toolName;
            }
            String str4 = str;
            if ((i2 & 4) != 0) {
                str2 = outcome.title;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                i = outcome.repeats;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str3 = outcome.lastResult;
            }
            return outcome.copy(verdict, str4, str5, i3, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Verdict getVerdict() {
            return this.verdict;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToolName() {
            return this.toolName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRepeats() {
            return this.repeats;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLastResult() {
            return this.lastResult;
        }

        public final Outcome copy(Verdict verdict, String toolName, String title, int repeats, String lastResult) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(lastResult, "lastResult");
            return new Outcome(verdict, toolName, title, repeats, lastResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return this.verdict == outcome.verdict && Intrinsics.areEqual(this.toolName, outcome.toolName) && Intrinsics.areEqual(this.title, outcome.title) && this.repeats == outcome.repeats && Intrinsics.areEqual(this.lastResult, outcome.lastResult);
        }

        public int hashCode() {
            return (((((((this.verdict.hashCode() * 31) + this.toolName.hashCode()) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.repeats)) * 31) + this.lastResult.hashCode();
        }

        public String toString() {
            return "Outcome(verdict=" + this.verdict + ", toolName=" + this.toolName + ", title=" + this.title + ", repeats=" + this.repeats + ", lastResult=" + this.lastResult + ")";
        }

        public Outcome(Verdict verdict, String toolName, String title, int repeats, String lastResult) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(lastResult, "lastResult");
            this.verdict = verdict;
            this.toolName = toolName;
            this.title = title;
            this.repeats = repeats;
            this.lastResult = lastResult;
        }

        public /* synthetic */ Outcome(Verdict verdict, String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(verdict, (i2 & 2) != 0 ? BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT : str, (i2 & 4) != 0 ? BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT : str2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT : str3);
        }

        public final Verdict getVerdict() {
            return this.verdict;
        }

        public final String getToolName() {
            return this.toolName;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getRepeats() {
            return this.repeats;
        }

        public final String getLastResult() {
            return this.lastResult;
        }
    }

    /* JADX INFO: compiled from: AgentStallDetector.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/agent/AgentStallDetector$Obs;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "name", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "args", "title", "result", "failed", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getArgs", "getTitle", "getResult", "getFailed", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Obs {
        private final String args;
        private final boolean failed;
        private final String name;
        private final String result;
        private final String title;

        public static /* synthetic */ Obs copy$default(Obs obs, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = obs.name;
            }
            if ((i & 2) != 0) {
                str2 = obs.args;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = obs.title;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = obs.result;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                z = obs.failed;
            }
            return obs.copy(str, str5, str6, str7, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArgs() {
            return this.args;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFailed() {
            return this.failed;
        }

        public final Obs copy(String name, String args, String title, String result, boolean failed) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(result, "result");
            return new Obs(name, args, title, result, failed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Obs)) {
                return false;
            }
            Obs obs = (Obs) other;
            return Intrinsics.areEqual(this.name, obs.name) && Intrinsics.areEqual(this.args, obs.args) && Intrinsics.areEqual(this.title, obs.title) && Intrinsics.areEqual(this.result, obs.result) && this.failed == obs.failed;
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.args.hashCode()) * 31) + this.title.hashCode()) * 31) + this.result.hashCode()) * 31) + Boolean.hashCode(this.failed);
        }

        public String toString() {
            return "Obs(name=" + this.name + ", args=" + this.args + ", title=" + this.title + ", result=" + this.result + ", failed=" + this.failed + ")";
        }

        public Obs(String name, String args, String title, String result, boolean failed) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(result, "result");
            this.name = name;
            this.args = args;
            this.title = title;
            this.result = result;
            this.failed = failed;
        }

        public final String getArgs() {
            return this.args;
        }

        public final boolean getFailed() {
            return this.failed;
        }

        public final String getName() {
            return this.name;
        }

        public final String getResult() {
            return this.result;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final int getReplans() {
        return this.replans;
    }

    public final void reset() {
        this.last = null;
        this.stallRun = 0;
        this.actionRun = 0;
        this.progressRun = 0;
        this.replans = 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    public final Outcome observe(String toolName, JSONObject args, String title, String result, boolean failed) throws NoSuchAlgorithmException {
        String strOptString;
        boolean z;
        String strOptString2;
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(result, "result");
        Companion companion = INSTANCE;
        Companion companion2 = INSTANCE;
        JSONObject it = args != null ? INSTANCE.stripCosmetic(args) : null;
        String strSha = companion.sha(companion2.stable$app_githubDebug(it));
        Companion companion3 = INSTANCE;
        String str = BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT;
        if (title == null) {
            strOptString = args != null ? args.optString("tool_title") : null;
            if (strOptString == null) {
                strOptString = BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT;
            }
        } else {
            strOptString = title;
        }
        Obs o = new Obs(toolName, strSha, companion3.normTitle$app_githubDebug(strOptString), INSTANCE.sha(INSTANCE.normResult$app_githubDebug(result)), failed);
        Obs prev = this.last;
        this.last = o;
        if (prev == null || !Intrinsics.areEqual(prev.getName(), o.getName())) {
            z = false;
        } else {
            if (!Intrinsics.areEqual(prev.getArgs(), o.getArgs())) {
                if (!(o.getTitle().length() > 0) || !Intrinsics.areEqual(prev.getTitle(), o.getTitle())) {
                    z = false;
                }
            }
            z = true;
        }
        boolean sameAction = z;
        if (!sameAction) {
            this.stallRun = 1;
            this.actionRun = 1;
            this.progressRun++;
            if (this.progressRun >= this.forgiveAfter) {
                this.replans = 0;
            }
            return new Outcome(Verdict.NONE, null, null, 0, null, 30, null);
        }
        this.progressRun = 0;
        this.actionRun++;
        Intrinsics.checkNotNull(prev);
        boolean noChange = Intrinsics.areEqual(prev.getResult(), o.getResult()) || (prev.getFailed() && o.getFailed());
        this.stallRun = noChange ? this.stallRun + 1 : 1;
        if (this.stallRun < this.repeatThreshold && this.actionRun < this.hardRepeatThreshold) {
            return new Outcome(Verdict.NONE, null, null, 0, null, 30, null);
        }
        int n = Math.max(this.stallRun, this.actionRun);
        if (title == null) {
            strOptString2 = args != null ? args.optString("tool_title") : null;
        } else {
            strOptString2 = title;
        }
        if (strOptString2 != null) {
            str = strOptString2;
        }
        String str2 = str;
        if (StringsKt.isBlank(str2)) {
            str2 = toolName;
        }
        String shown = str2;
        this.stallRun = 0;
        this.actionRun = 0;
        this.last = null;
        if (this.replans == 0) {
            this.replans++;
            return new Outcome(Verdict.REPLAN, toolName, shown, n, result);
        }
        return new Outcome(Verdict.STOP, toolName, shown, n, result);
    }

    /* JADX INFO: compiled from: AgentStallDetector.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0014H\u0002J\u0017\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u0017J\u001a\u0010\u0018\u001a\u00020\u0019*\u00060\u001aj\u0002`\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/agent/AgentStallDetector$Companion;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "<init>", "()V", "COSMETIC", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "RETRY_WORDS", "Lkotlin/text/Regex;", "replanReminder", "o", "Lcom/openminis/app/agent/AgentStallDetector$Outcome;", "stopMessage", "normTitle", "t", "normTitle$app_githubDebug", "normResult", "r", "normResult$app_githubDebug", "stripCosmetic", "Lorg/json/JSONObject;", BuildConfig.UPDATE_CHANNEL, "v", "stable$app_githubDebug", "app", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sha", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String replanReminder(Outcome o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return "<system-reminder>[停滞检测 / stall detected] The last " + o.getRepeats() + " calls of `" + o.getToolName() + "` (\"" + StringsKt.take(o.getTitle(), 80) + "\") were essentially the same action and the screen/result did not change. Do NOT repeat it. Re-plan now with a clearly different approach (another entry point, search, a different app or URL, scrolling, or going back). If no different approach exists, stop calling tools and tell the user in Chinese exactly what you are stuck on.</system-reminder>";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String stopMessage$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return StringsKt.trim(it).toString();
        }

        public final String stopMessage(Outcome o) {
            Object element$iv;
            String it;
            Intrinsics.checkNotNullParameter(o, "o");
            Sequence $this$firstOrNull$iv = SequencesKt.map(StringsKt.lineSequence(o.getLastResult()), new Function1() { // from class: com.openminis.app.agent.AgentStallDetector$Companion$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AgentStallDetector.Companion.stopMessage$lambda$0((String) obj);
                }
            });
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (String) element$iv;
            } while (!(it.length() > 0));
            String str = (String) element$iv;
            String strTake = str != null ? StringsKt.take(str, 120) : null;
            if (strTake == null) {
                strTake = BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT;
            }
            String snippet = strTake;
            StringBuilder $this$stopMessage_u24lambda_u242 = new StringBuilder();
            $this$stopMessage_u24lambda_u242.append("我先停下了：「").append(StringsKt.take(o.getTitle(), 60)).append("」连续 ").append(o.getRepeats());
            $this$stopMessage_u24lambda_u242.append(" 次都没有进展（屏幕和结果没有变化），换了一次思路后又卡在同一步，再试下去只会白白消耗 token。");
            if (snippet.length() > 0) {
                $this$stopMessage_u24lambda_u242.append("\n最后一次的结果：").append(snippet);
            }
            $this$stopMessage_u24lambda_u242.append("\n你可以换个说法告诉我目标，或者手动帮我过了这一步，再让我继续。");
            return $this$stopMessage_u24lambda_u242.toString();
        }

        public final String normTitle$app_githubDebug(String t) {
            Intrinsics.checkNotNullParameter(t, "t");
            String lowerCase = t.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.trim(new Regex("[\\p{Punct}\\s]+").replace(new Regex("[0-9#]+").replace(AgentStallDetector.RETRY_WORDS.replace(lowerCase, " "), " "), " ")).toString();
        }

        public final String normResult$app_githubDebug(String r) {
            Intrinsics.checkNotNullParameter(r, "r");
            String lowerCase = StringsKt.take(r, 4000).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.trim(new Regex("\\s+").replace(new Regex("\\d+").replace(lowerCase, "#"), " ")).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JSONObject stripCosmetic(JSONObject o) throws JSONException {
            JSONObject c = new JSONObject();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                if (!AgentStallDetector.COSMETIC.contains(k)) {
                    c.put(k, o.opt(k));
                }
            }
            return c;
        }

        public final String stable$app_githubDebug(Object v) {
            StringBuilder $this$stable_u24lambda_u243 = new StringBuilder();
            AgentStallDetector.INSTANCE.app($this$stable_u24lambda_u243, v);
            return $this$stable_u24lambda_u243.toString();
        }

        private final void app(StringBuilder $this$app, Object v) {
            if (v == null || Intrinsics.areEqual(v, JSONObject.NULL)) {
                $this$app.append("null");
                return;
            }
            if (v instanceof JSONObject) {
                $this$app.append('{');
                Iterator<String> itKeys = ((JSONObject) v).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                Iterable $this$forEachIndexed$iv = CollectionsKt.sorted(SequencesKt.toList(SequencesKt.asSequence(itKeys)));
                int i = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String k = (String) item$iv;
                    if (i > 0) {
                        $this$app.append(',');
                    }
                    $this$app.append(k).append(':');
                    AgentStallDetector.INSTANCE.app($this$app, ((JSONObject) v).opt(k));
                    i = index$iv;
                }
                $this$app.append('}');
                return;
            }
            if (v instanceof JSONArray) {
                $this$app.append('[');
                int length = ((JSONArray) v).length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (i2 > 0) {
                        $this$app.append(',');
                    }
                    app($this$app, ((JSONArray) v).opt(i2));
                }
                $this$app.append(']');
                return;
            }
            if (!(v instanceof Number)) {
                if (!(v instanceof Boolean)) {
                    String lowerCase = v.toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    $this$app.append(StringsKt.trim(new Regex("\\s+").replace(new Regex("\\d+").replace(lowerCase, "#"), " ")).toString());
                    return;
                }
                $this$app.append(((Boolean) v).booleanValue());
                return;
            }
            $this$app.append(MathKt.roundToLong(((Number) v).doubleValue() / 48.0d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String sha(String s) throws NoSuchAlgorithmException {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = s.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.agent.AgentStallDetector$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AgentStallDetector.Companion.sha$lambda$5(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence sha$lambda$5(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
