package com.openminis.app.agent.shell;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.sandbox.HandlerStub;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BashismDetector.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004!\"#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\"\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001a0\u000b2\u0006\u0010\u001c\u001a\u00020\u0005J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/openminis/app/agent/shell/BashismDetector;", "", "<init>", "()V", "TAG", "", "heredocOpen", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "rules", "", "Lcom/openminis/app/agent/shell/BashismDetector$Rule;", "loaded", "", "ensureLoaded", "", "context", "Landroid/content/Context;", "loadRulesForTest", "rulesJson", "rulesByName", "", "parseRules", "json", "shellLayerLines", "Lkotlin/Pair;", "", "script", "detect", "Lcom/openminis/app/agent/shell/BashismDetector$Result;", "fuseMs", "", "Tier", "Rule", "Hit", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BashismDetector {
    private static final String TAG = "Bashism";
    private static volatile boolean loaded;
    public static final BashismDetector INSTANCE = new BashismDetector();
    private static final Pattern heredocOpen = Pattern.compile("<<-?\\s*[\"']?(\\w+)[\"']?");
    private static volatile List<Rule> rules = CollectionsKt.emptyList();
    public static final int $stable = 8;

    private BashismDetector() {
    }

    /* JADX INFO: compiled from: BashismDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/agent/shell/BashismDetector$Tier;", "", "<init>", "(Ljava/lang/String;I)V", ExifInterface.LATITUDE_SOUTH, ExifInterface.LONGITUDE_EAST, "T1", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tier {
        S,
        E,
        T1;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Tier> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BashismDetector.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/openminis/app/agent/shell/BashismDetector$Rule;", "", HintConstants.AUTOFILL_HINT_NAME, "", "tier", "Lcom/openminis/app/agent/shell/BashismDetector$Tier;", "regex", "Ljava/util/regex/Pattern;", "behaviorNote", "fixHint", "<init>", "(Ljava/lang/String;Lcom/openminis/app/agent/shell/BashismDetector$Tier;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getTier", "()Lcom/openminis/app/agent/shell/BashismDetector$Tier;", "getRegex", "()Ljava/util/regex/Pattern;", "getBehaviorNote", "getFixHint", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rule {
        public static final int $stable = 8;
        private final String behaviorNote;
        private final String fixHint;
        private final String name;
        private final Pattern regex;
        private final Tier tier;

        public static /* synthetic */ Rule copy$default(Rule rule, String str, Tier tier, Pattern pattern, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rule.name;
            }
            if ((i & 2) != 0) {
                tier = rule.tier;
            }
            Tier tier2 = tier;
            if ((i & 4) != 0) {
                pattern = rule.regex;
            }
            Pattern pattern2 = pattern;
            if ((i & 8) != 0) {
                str2 = rule.behaviorNote;
            }
            String str4 = str2;
            if ((i & 16) != 0) {
                str3 = rule.fixHint;
            }
            return rule.copy(str, tier2, pattern2, str4, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Tier getTier() {
            return this.tier;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Pattern getRegex() {
            return this.regex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBehaviorNote() {
            return this.behaviorNote;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFixHint() {
            return this.fixHint;
        }

        public final Rule copy(String name, Tier tier, Pattern regex, String behaviorNote, String fixHint) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(tier, "tier");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(behaviorNote, "behaviorNote");
            Intrinsics.checkNotNullParameter(fixHint, "fixHint");
            return new Rule(name, tier, regex, behaviorNote, fixHint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) other;
            return Intrinsics.areEqual(this.name, rule.name) && this.tier == rule.tier && Intrinsics.areEqual(this.regex, rule.regex) && Intrinsics.areEqual(this.behaviorNote, rule.behaviorNote) && Intrinsics.areEqual(this.fixHint, rule.fixHint);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.tier.hashCode()) * 31) + this.regex.hashCode()) * 31) + this.behaviorNote.hashCode()) * 31) + this.fixHint.hashCode();
        }

        public String toString() {
            return "Rule(name=" + this.name + ", tier=" + this.tier + ", regex=" + this.regex + ", behaviorNote=" + this.behaviorNote + ", fixHint=" + this.fixHint + ")";
        }

        public Rule(String name, Tier tier, Pattern regex, String behaviorNote, String fixHint) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(tier, "tier");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(behaviorNote, "behaviorNote");
            Intrinsics.checkNotNullParameter(fixHint, "fixHint");
            this.name = name;
            this.tier = tier;
            this.regex = regex;
            this.behaviorNote = behaviorNote;
            this.fixHint = fixHint;
        }

        public final String getName() {
            return this.name;
        }

        public final Tier getTier() {
            return this.tier;
        }

        public final Pattern getRegex() {
            return this.regex;
        }

        public final String getBehaviorNote() {
            return this.behaviorNote;
        }

        public final String getFixHint() {
            return this.fixHint;
        }
    }

    /* JADX INFO: compiled from: BashismDetector.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/openminis/app/agent/shell/BashismDetector$Hit;", "", "line", "", "ruleName", "", "tier", "Lcom/openminis/app/agent/shell/BashismDetector$Tier;", "matchedText", "behaviorNote", "fixHint", "<init>", "(ILjava/lang/String;Lcom/openminis/app/agent/shell/BashismDetector$Tier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLine", "()I", "getRuleName", "()Ljava/lang/String;", "getTier", "()Lcom/openminis/app/agent/shell/BashismDetector$Tier;", "getMatchedText", "getBehaviorNote", "getFixHint", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hit {
        public static final int $stable = 0;
        private final String behaviorNote;
        private final String fixHint;
        private final int line;
        private final String matchedText;
        private final String ruleName;
        private final Tier tier;

        public static /* synthetic */ Hit copy$default(Hit hit, int i, String str, Tier tier, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = hit.line;
            }
            if ((i2 & 2) != 0) {
                str = hit.ruleName;
            }
            String str5 = str;
            if ((i2 & 4) != 0) {
                tier = hit.tier;
            }
            Tier tier2 = tier;
            if ((i2 & 8) != 0) {
                str2 = hit.matchedText;
            }
            String str6 = str2;
            if ((i2 & 16) != 0) {
                str3 = hit.behaviorNote;
            }
            String str7 = str3;
            if ((i2 & 32) != 0) {
                str4 = hit.fixHint;
            }
            return hit.copy(i, str5, tier2, str6, str7, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLine() {
            return this.line;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRuleName() {
            return this.ruleName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Tier getTier() {
            return this.tier;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMatchedText() {
            return this.matchedText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBehaviorNote() {
            return this.behaviorNote;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFixHint() {
            return this.fixHint;
        }

        public final Hit copy(int line, String ruleName, Tier tier, String matchedText, String behaviorNote, String fixHint) {
            Intrinsics.checkNotNullParameter(ruleName, "ruleName");
            Intrinsics.checkNotNullParameter(tier, "tier");
            Intrinsics.checkNotNullParameter(matchedText, "matchedText");
            Intrinsics.checkNotNullParameter(behaviorNote, "behaviorNote");
            Intrinsics.checkNotNullParameter(fixHint, "fixHint");
            return new Hit(line, ruleName, tier, matchedText, behaviorNote, fixHint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return this.line == hit.line && Intrinsics.areEqual(this.ruleName, hit.ruleName) && this.tier == hit.tier && Intrinsics.areEqual(this.matchedText, hit.matchedText) && Intrinsics.areEqual(this.behaviorNote, hit.behaviorNote) && Intrinsics.areEqual(this.fixHint, hit.fixHint);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.line) * 31) + this.ruleName.hashCode()) * 31) + this.tier.hashCode()) * 31) + this.matchedText.hashCode()) * 31) + this.behaviorNote.hashCode()) * 31) + this.fixHint.hashCode();
        }

        public String toString() {
            return "Hit(line=" + this.line + ", ruleName=" + this.ruleName + ", tier=" + this.tier + ", matchedText=" + this.matchedText + ", behaviorNote=" + this.behaviorNote + ", fixHint=" + this.fixHint + ")";
        }

        public Hit(int line, String ruleName, Tier tier, String matchedText, String behaviorNote, String fixHint) {
            Intrinsics.checkNotNullParameter(ruleName, "ruleName");
            Intrinsics.checkNotNullParameter(tier, "tier");
            Intrinsics.checkNotNullParameter(matchedText, "matchedText");
            Intrinsics.checkNotNullParameter(behaviorNote, "behaviorNote");
            Intrinsics.checkNotNullParameter(fixHint, "fixHint");
            this.line = line;
            this.ruleName = ruleName;
            this.tier = tier;
            this.matchedText = matchedText;
            this.behaviorNote = behaviorNote;
            this.fixHint = fixHint;
        }

        public final int getLine() {
            return this.line;
        }

        public final String getRuleName() {
            return this.ruleName;
        }

        public final Tier getTier() {
            return this.tier;
        }

        public final String getMatchedText() {
            return this.matchedText;
        }

        public final String getBehaviorNote() {
            return this.behaviorNote;
        }

        public final String getFixHint() {
            return this.fixHint;
        }
    }

    /* JADX INFO: compiled from: BashismDetector.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/agent/shell/BashismDetector$Result;", "", "hits", "", "Lcom/openminis/app/agent/shell/BashismDetector$Hit;", "<init>", "(Ljava/util/List;)V", "getHits", "()Ljava/util/List;", "needsBash", "", "getNeedsBash", "()Z", "mustSwitchInterpreter", "getMustSwitchInterpreter", "hasSilent", "getHasSilent", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final List<Hit> hits;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.hits;
            }
            return result.copy(list);
        }

        public final List<Hit> component1() {
            return this.hits;
        }

        public final Result copy(List<Hit> hits) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            return new Result(hits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && Intrinsics.areEqual(this.hits, ((Result) other).hits);
        }

        public int hashCode() {
            return this.hits.hashCode();
        }

        public String toString() {
            return "Result(hits=" + this.hits + ")";
        }

        public Result(List<Hit> hits) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            this.hits = hits;
        }

        public final List<Hit> getHits() {
            return this.hits;
        }

        public final boolean getNeedsBash() {
            return !this.hits.isEmpty();
        }

        public final boolean getMustSwitchInterpreter() {
            Iterable $this$any$iv = this.hits;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                Hit it = (Hit) element$iv;
                if (it.getTier() == Tier.S || it.getTier() == Tier.E) {
                    return true;
                }
            }
            return false;
        }

        public final boolean getHasSilent() {
            Iterable $this$any$iv = this.hits;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                Hit it = (Hit) element$iv;
                if (it.getTier() == Tier.S) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void ensureLoaded(Context context) {
        List<Rule> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        synchronized (this) {
            if (loaded) {
                return;
            }
            try {
                InputStream inputStreamOpen = context.getAssets().open("bashism/bashism_rules.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String json = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    listEmptyList = INSTANCE.parseRules(json);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "bashism_rules.json missing or malformed — detector disabled", e);
                listEmptyList = CollectionsKt.emptyList();
            }
            rules = listEmptyList;
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void loadRulesForTest(String rulesJson) {
        Intrinsics.checkNotNullParameter(rulesJson, "rulesJson");
        rules = parseRules(rulesJson);
        loaded = true;
    }

    public final Map<String, Rule> rulesByName() {
        Iterable $this$associateBy$iv = rules;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            Rule it = (Rule) element$iv$iv;
            destination$iv$iv.put(it.getName(), element$iv$iv);
        }
        return destination$iv$iv;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final List<Rule> parseRules(String json) {
        Tier tier;
        try {
            try {
                JSONArray arr = new JSONObject(json).getJSONArray("rules");
                ArrayList out = new ArrayList(arr.length());
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    JSONObject r = arr.getJSONObject(i);
                    String string = r.getString("tier");
                    if (string != null) {
                        switch (string.hashCode()) {
                            case HandlerStub.EXIT_UNAVAILABLE /* 69 */:
                                if (string.equals(ExifInterface.LONGITUDE_EAST)) {
                                    tier = Tier.E;
                                }
                                break;
                            case 83:
                                if (string.equals(ExifInterface.LATITUDE_SOUTH)) {
                                    tier = Tier.S;
                                }
                                break;
                            case 2653:
                                if (string.equals("T1")) {
                                    tier = Tier.T1;
                                }
                                break;
                            default:
                                continue;
                        }
                        Tier tier2 = tier;
                        try {
                            Pattern pattern = Pattern.compile(r.getString("pattern"));
                            String string2 = r.getString(HintConstants.AUTOFILL_HINT_NAME);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            Intrinsics.checkNotNull(pattern);
                            String strOptString = r.optString("behaviorNote");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            String strOptString2 = r.optString("fixHint");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            out.add(new Rule(string2, tier2, pattern, strOptString, strOptString2));
                        } catch (Exception e) {
                            Log.e(TAG, "rule '" + r.optString(HintConstants.AUTOFILL_HINT_NAME) + "' has an invalid regex — skipped", e);
                        }
                    }
                }
                Log.i(TAG, "loaded " + out.size() + " bashism rules");
                return out;
            } catch (Exception e2) {
                e = e2;
                Log.e(TAG, "bashism_rules.json missing or malformed — detector disabled", e);
                return CollectionsKt.emptyList();
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final List<Pair<Integer, String>> shellLayerLines(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        List lines = StringsKt.split$default((CharSequence) script, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        ArrayList out = new ArrayList();
        int i = 0;
        while (i < lines.size()) {
            String line = (String) lines.get(i);
            out.add(TuplesKt.to(Integer.valueOf(i + 1), line));
            ArrayList delims = new ArrayList();
            Matcher m = heredocOpen.matcher(line);
            while (m.find()) {
                String strGroup = m.group(1);
                Intrinsics.checkNotNull(strGroup);
                delims.add(strGroup);
            }
            i++;
            Iterator it = delims.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String delim = (String) next;
                while (i < lines.size() && !Intrinsics.areEqual(StringsKt.trim((CharSequence) lines.get(i)).toString(), delim)) {
                    out.add(TuplesKt.to(Integer.valueOf(i + 1), null));
                    i++;
                }
                if (i < lines.size()) {
                    out.add(TuplesKt.to(Integer.valueOf(i + 1), null));
                    i++;
                }
            }
        }
        return out;
    }

    public static /* synthetic */ Result detect$default(BashismDetector bashismDetector, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 50;
        }
        return bashismDetector.detect(str, j);
    }

    public final Result detect(String script, long fuseMs) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(script, "script");
        if (rules.isEmpty()) {
            return new Result(CollectionsKt.emptyList());
        }
        long start = System.currentTimeMillis();
        ArrayList hits = new ArrayList();
        for (Pair<Integer, String> pair : shellLayerLines(script)) {
            int lineNo = pair.component1().intValue();
            String maybeText = pair.component2();
            if (maybeText != null) {
                if (!(maybeText.length() == 0)) {
                    if (maybeText.length() > 4096) {
                        strSubstring = maybeText.substring(0, 4096);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = maybeText;
                    }
                    String scan = strSubstring;
                    for (Rule rule : rules) {
                        if (System.currentTimeMillis() - start > fuseMs) {
                            Log.i(TAG, "scan fuse tripped at " + hits.size() + " hits — fail-open");
                            return new Result(hits);
                        }
                        if (rule.getRegex().matcher(scan).find()) {
                            hits.add(new Hit(lineNo, rule.getName(), rule.getTier(), StringsKt.trim((CharSequence) scan).toString(), rule.getBehaviorNote(), rule.getFixHint()));
                        }
                    }
                }
            }
        }
        return new Result(hits);
    }
}
