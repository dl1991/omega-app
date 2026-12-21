package com.openminis.app.ui.chat;

import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.data.ContextOffload;
import com.openminis.app.data.ContextSizeMeter;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContextTrimPlanner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001:\bJKLMNOPQB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u001d\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nJ\u001d\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019J!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 H\u0000¢\u0006\u0002\b$J'\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\u00192\f\u0010'\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0002\u0010(J%\u0010)\u001a\u0004\u0018\u00010\u00192\u0006\u0010*\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020!0 H\u0000¢\u0006\u0002\b+J,\u0010,\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J8\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020#2\u0006\u0010*\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u0019H\u0002J\u0010\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0019H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010/\u001a\u000200H\u0002J\u0018\u0010<\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010/\u001a\u000200H\u0002J \u0010=\u001a\u00020>2\u0006\u0010;\u001a\u00020>2\u0006\u0010?\u001a\u00020\n2\u0006\u0010/\u001a\u000200H\u0002J-\u0010@\u001a\u00020\u00192\u001e\u0010A\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0B0 H\u0000¢\u0006\u0002\bCJF\u0010D\u001a\u00020E2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010F\u001a\u00020G2\u0018\u0010H\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 \u0012\u0004\u0012\u00020\n0I2\u0006\u0010/\u001a\u000200R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner;", "", "<init>", "()V", "TRIGGER_SHARE", "", "TARGET_SHARE", "watermarks", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Watermarks;", "window", "", "fixed", "maxOutput", "trigger", "policyLine", "(Ljava/lang/Integer;Lcom/openminis/app/ui/chat/ContextTrimPlanner$Watermarks;)I", "shouldEscalate", "", "after", "target", "planFitsWindow", "planWindow", "(Ljava/lang/Integer;I)Z", "planFitsMarker", "planMarkerId", "", "markerId", "THROUGH", "SHRINK_CHARS", "SKELETON_CHARS", "INDEX_MAX_LINES", "iterations", "", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Iteration;", "messages", "Lcom/openminis/app/data/model/LLMMessage;", "iterations$app_githubDebug", "cut", "key", "its", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "keyFor", "n", "keyFor$app_githubDebug", "apply", "state", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;", "offloader", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Offloader;", "transform", "m", "rB", "shB", "skB", "isStub", "text", "approxTokens", "shrinkResult", "Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "part", "skeletonResult", "shortenArgs", "Lcom/openminis/app/data/model/AgentContentPart$ToolUse;", "limit", "indexText", "collapsed", "Lkotlin/Pair;", "indexText$app_githubDebug", "plan", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Result;", "options", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Options;", "measure", "Lkotlin/Function1;", "Mode", "Watermarks", "State", "Options", "Result", "Offloader", "Iteration", "Level", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ContextTrimPlanner {
    public static final int $stable = 0;
    public static final int INDEX_MAX_LINES = 60;
    public static final ContextTrimPlanner INSTANCE = new ContextTrimPlanner();
    public static final int SHRINK_CHARS = 2000;
    public static final int SKELETON_CHARS = 200;
    public static final double TARGET_SHARE = 0.5d;
    public static final String THROUGH = "<=";
    public static final double TRIGGER_SHARE = 0.9d;

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Offloader;", "", "offload", "", "content", "toolId", "toolName", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public interface Offloader {
        String offload(String content, String toolId, String toolName);
    }

    private ContextTrimPlanner() {
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TIGHT", "UNUSABLE", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum Mode {
        NORMAL,
        TIGHT,
        UNUSABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Watermarks;", "", "window", "", "fixed", "reserve", "hard", "usable", "trigger", "target", "mode", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$Mode;", "<init>", "(IIIIIIILcom/openminis/app/ui/chat/ContextTrimPlanner$Mode;)V", "getWindow", "()I", "getFixed", "getReserve", "getHard", "getUsable", "getTrigger", "getTarget", "getMode", "()Lcom/openminis/app/ui/chat/ContextTrimPlanner$Mode;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Watermarks {
        public static final int $stable = 0;
        private final int fixed;
        private final int hard;
        private final Mode mode;
        private final int reserve;
        private final int target;
        private final int trigger;
        private final int usable;
        private final int window;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWindow() {
            return this.window;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFixed() {
            return this.fixed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getReserve() {
            return this.reserve;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHard() {
            return this.hard;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getUsable() {
            return this.usable;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTrigger() {
            return this.trigger;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        public final Watermarks copy(int window, int fixed, int reserve, int hard, int usable, int trigger, int target, Mode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Watermarks(window, fixed, reserve, hard, usable, trigger, target, mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Watermarks)) {
                return false;
            }
            Watermarks watermarks = (Watermarks) other;
            return this.window == watermarks.window && this.fixed == watermarks.fixed && this.reserve == watermarks.reserve && this.hard == watermarks.hard && this.usable == watermarks.usable && this.trigger == watermarks.trigger && this.target == watermarks.target && this.mode == watermarks.mode;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.window) * 31) + Integer.hashCode(this.fixed)) * 31) + Integer.hashCode(this.reserve)) * 31) + Integer.hashCode(this.hard)) * 31) + Integer.hashCode(this.usable)) * 31) + Integer.hashCode(this.trigger)) * 31) + Integer.hashCode(this.target)) * 31) + this.mode.hashCode();
        }

        public String toString() {
            return "Watermarks(window=" + this.window + ", fixed=" + this.fixed + ", reserve=" + this.reserve + ", hard=" + this.hard + ", usable=" + this.usable + ", trigger=" + this.trigger + ", target=" + this.target + ", mode=" + this.mode + ")";
        }

        public Watermarks(int window, int fixed, int reserve, int hard, int usable, int trigger, int target, Mode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.window = window;
            this.fixed = fixed;
            this.reserve = reserve;
            this.hard = hard;
            this.usable = usable;
            this.trigger = trigger;
            this.target = target;
            this.mode = mode;
        }

        public final int getWindow() {
            return this.window;
        }

        public final int getFixed() {
            return this.fixed;
        }

        public final int getReserve() {
            return this.reserve;
        }

        public final int getHard() {
            return this.hard;
        }

        public final int getUsable() {
            return this.usable;
        }

        public final int getTrigger() {
            return this.trigger;
        }

        public final int getTarget() {
            return this.target;
        }

        public final Mode getMode() {
            return this.mode;
        }
    }

    public final Watermarks watermarks(int window, int fixed, int maxOutput) {
        Mode mode;
        if (window <= 0) {
            return null;
        }
        int reserve = Math.min(RangesKt.coerceAtLeast(maxOutput, 1), Math.max(4096, (int) (((double) window) * 0.15d)));
        int hard = window - reserve;
        int usable = hard - fixed;
        int trigger = fixed + ((int) (((double) usable) * 0.9d));
        int target = fixed + ((int) (((double) usable) * 0.5d));
        if (usable <= 0) {
            mode = Mode.UNUSABLE;
        } else {
            mode = usable < Math.max(8192, (int) (((double) window) * 0.25d)) ? Mode.TIGHT : Mode.NORMAL;
        }
        return new Watermarks(window, fixed, reserve, hard, usable, trigger, target, mode);
    }

    public final int trigger(Integer policyLine, Watermarks watermarks) {
        Intrinsics.checkNotNullParameter(watermarks, "watermarks");
        if (policyLine != null) {
            int it = policyLine.intValue();
            Integer num = it > 0 ? policyLine : null;
            if (num != null) {
                int it2 = num.intValue();
                return Math.min(it2, watermarks.getTrigger());
            }
        }
        return watermarks.getTrigger();
    }

    public final boolean shouldEscalate(int after, int target, int trigger) {
        return after > ((trigger - target) / 2) + target;
    }

    public final boolean planFitsWindow(Integer planWindow, int window) {
        return planWindow != null && planWindow.intValue() == window;
    }

    public final boolean planFitsMarker(String planMarkerId, String markerId) {
        return Intrinsics.areEqual(planMarkerId, markerId);
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;", "", "reasoningBefore", "", "shrinkBefore", "skeletonBefore", "collapseBefore", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReasoningBefore", "()Ljava/lang/String;", "getShrinkBefore", "getSkeletonBefore", "getCollapseBefore", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final String collapseBefore;
        private final String reasoningBefore;
        private final String shrinkBefore;
        private final String skeletonBefore;

        public State() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ State copy$default(State state, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = state.reasoningBefore;
            }
            if ((i & 2) != 0) {
                str2 = state.shrinkBefore;
            }
            if ((i & 4) != 0) {
                str3 = state.skeletonBefore;
            }
            if ((i & 8) != 0) {
                str4 = state.collapseBefore;
            }
            return state.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReasoningBefore() {
            return this.reasoningBefore;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShrinkBefore() {
            return this.shrinkBefore;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSkeletonBefore() {
            return this.skeletonBefore;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCollapseBefore() {
            return this.collapseBefore;
        }

        public final State copy(String reasoningBefore, String shrinkBefore, String skeletonBefore, String collapseBefore) {
            return new State(reasoningBefore, shrinkBefore, skeletonBefore, collapseBefore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.reasoningBefore, state.reasoningBefore) && Intrinsics.areEqual(this.shrinkBefore, state.shrinkBefore) && Intrinsics.areEqual(this.skeletonBefore, state.skeletonBefore) && Intrinsics.areEqual(this.collapseBefore, state.collapseBefore);
        }

        public int hashCode() {
            return ((((((this.reasoningBefore == null ? 0 : this.reasoningBefore.hashCode()) * 31) + (this.shrinkBefore == null ? 0 : this.shrinkBefore.hashCode())) * 31) + (this.skeletonBefore == null ? 0 : this.skeletonBefore.hashCode())) * 31) + (this.collapseBefore != null ? this.collapseBefore.hashCode() : 0);
        }

        public String toString() {
            return "State(reasoningBefore=" + this.reasoningBefore + ", shrinkBefore=" + this.shrinkBefore + ", skeletonBefore=" + this.skeletonBefore + ", collapseBefore=" + this.collapseBefore + ")";
        }

        public State(String reasoningBefore, String shrinkBefore, String skeletonBefore, String collapseBefore) {
            this.reasoningBefore = reasoningBefore;
            this.shrinkBefore = shrinkBefore;
            this.skeletonBefore = skeletonBefore;
            this.collapseBefore = collapseBefore;
        }

        public /* synthetic */ State(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }

        public final String getReasoningBefore() {
            return this.reasoningBefore;
        }

        public final String getShrinkBefore() {
            return this.shrinkBefore;
        }

        public final String getSkeletonBefore() {
            return this.skeletonBefore;
        }

        public final String getCollapseBefore() {
            return this.collapseBefore;
        }

        public final boolean isEmpty() {
            return this.reasoningBefore == null && this.shrinkBefore == null && this.skeletonBefore == null && this.collapseBefore == null;
        }
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Options;", "", "stripReasoning", "", "reasoningFloor", "", "keepRecentIterations", "allowCollapse", "<init>", "(ZIIZ)V", "getStripReasoning", "()Z", "getReasoningFloor", "()I", "getKeepRecentIterations", "getAllowCollapse", "component1", "component2", "component3", "component4", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Options {
        public static final int $stable = 0;
        private final boolean allowCollapse;
        private final int keepRecentIterations;
        private final int reasoningFloor;
        private final boolean stripReasoning;

        public static /* synthetic */ Options copy$default(Options options, boolean z, int i, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = options.stripReasoning;
            }
            if ((i3 & 2) != 0) {
                i = options.reasoningFloor;
            }
            if ((i3 & 4) != 0) {
                i2 = options.keepRecentIterations;
            }
            if ((i3 & 8) != 0) {
                z2 = options.allowCollapse;
            }
            return options.copy(z, i, i2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getStripReasoning() {
            return this.stripReasoning;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getReasoningFloor() {
            return this.reasoningFloor;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getKeepRecentIterations() {
            return this.keepRecentIterations;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAllowCollapse() {
            return this.allowCollapse;
        }

        public final Options copy(boolean stripReasoning, int reasoningFloor, int keepRecentIterations, boolean allowCollapse) {
            return new Options(stripReasoning, reasoningFloor, keepRecentIterations, allowCollapse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return this.stripReasoning == options.stripReasoning && this.reasoningFloor == options.reasoningFloor && this.keepRecentIterations == options.keepRecentIterations && this.allowCollapse == options.allowCollapse;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.stripReasoning) * 31) + Integer.hashCode(this.reasoningFloor)) * 31) + Integer.hashCode(this.keepRecentIterations)) * 31) + Boolean.hashCode(this.allowCollapse);
        }

        public String toString() {
            return "Options(stripReasoning=" + this.stripReasoning + ", reasoningFloor=" + this.reasoningFloor + ", keepRecentIterations=" + this.keepRecentIterations + ", allowCollapse=" + this.allowCollapse + ")";
        }

        public Options(boolean stripReasoning, int reasoningFloor, int keepRecentIterations, boolean allowCollapse) {
            this.stripReasoning = stripReasoning;
            this.reasoningFloor = reasoningFloor;
            this.keepRecentIterations = keepRecentIterations;
            this.allowCollapse = allowCollapse;
        }

        public /* synthetic */ Options(boolean z, int i, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i3 & 2) != 0 ? 1 : i, (i3 & 4) != 0 ? 3 : i2, (i3 & 8) != 0 ? false : z2);
        }

        public final boolean getStripReasoning() {
            return this.stripReasoning;
        }

        public final int getReasoningFloor() {
            return this.reasoningFloor;
        }

        public final int getKeepRecentIterations() {
            return this.keepRecentIterations;
        }

        public final boolean getAllowCollapse() {
            return this.allowCollapse;
        }
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Result;", "", "state", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "before", "", "after", "target", "steps", "", "<init>", "(Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;Ljava/util/List;IIILjava/util/List;)V", "getState", "()Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;", "getMessages", "()Ljava/util/List;", "getBefore", "()I", "getAfter", "getTarget", "getSteps", "reachedTarget", "", "getReachedTarget", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final int after;
        private final int before;
        private final List<LLMMessage> messages;
        private final State state;
        private final List<String> steps;
        private final int target;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, State state, List list, int i, int i2, int i3, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                state = result.state;
            }
            if ((i4 & 2) != 0) {
                list = result.messages;
            }
            List list3 = list;
            if ((i4 & 4) != 0) {
                i = result.before;
            }
            int i5 = i;
            if ((i4 & 8) != 0) {
                i2 = result.after;
            }
            int i6 = i2;
            if ((i4 & 16) != 0) {
                i3 = result.target;
            }
            int i7 = i3;
            if ((i4 & 32) != 0) {
                list2 = result.steps;
            }
            return result.copy(state, list3, i5, i6, i7, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        public final List<LLMMessage> component2() {
            return this.messages;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAfter() {
            return this.after;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        public final List<String> component6() {
            return this.steps;
        }

        public final Result copy(State state, List<LLMMessage> messages, int before, int after, int target, List<String> steps) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(steps, "steps");
            return new Result(state, messages, before, after, target, steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.state, result.state) && Intrinsics.areEqual(this.messages, result.messages) && this.before == result.before && this.after == result.after && this.target == result.target && Intrinsics.areEqual(this.steps, result.steps);
        }

        public int hashCode() {
            return (((((((((this.state.hashCode() * 31) + this.messages.hashCode()) * 31) + Integer.hashCode(this.before)) * 31) + Integer.hashCode(this.after)) * 31) + Integer.hashCode(this.target)) * 31) + this.steps.hashCode();
        }

        public String toString() {
            return "Result(state=" + this.state + ", messages=" + this.messages + ", before=" + this.before + ", after=" + this.after + ", target=" + this.target + ", steps=" + this.steps + ")";
        }

        public Result(State state, List<LLMMessage> list, int before, int after, int target, List<String> list2) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(list, "messages");
            Intrinsics.checkNotNullParameter(list2, "steps");
            this.state = state;
            this.messages = list;
            this.before = before;
            this.after = after;
            this.target = target;
            this.steps = list2;
        }

        public final State getState() {
            return this.state;
        }

        public final List<LLMMessage> getMessages() {
            return this.messages;
        }

        public final int getBefore() {
            return this.before;
        }

        public final int getAfter() {
            return this.after;
        }

        public final int getTarget() {
            return this.target;
        }

        public final List<String> getSteps() {
            return this.steps;
        }

        public final boolean getReachedTarget() {
            return this.after <= this.target;
        }
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Iteration;", "", "key", "", "assistantIdx", "", "carrierIdx", "", "pinned", "", "<init>", "(Ljava/lang/String;ILjava/util/List;Z)V", "getKey", "()Ljava/lang/String;", "getAssistantIdx", "()I", "getCarrierIdx", "()Ljava/util/List;", "getPinned", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Iteration {
        public static final int $stable = 8;
        private final int assistantIdx;
        private final List<Integer> carrierIdx;
        private final String key;
        private final boolean pinned;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Iteration copy$default(Iteration iteration, String str, int i, List list, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = iteration.key;
            }
            if ((i2 & 2) != 0) {
                i = iteration.assistantIdx;
            }
            if ((i2 & 4) != 0) {
                list = iteration.carrierIdx;
            }
            if ((i2 & 8) != 0) {
                z = iteration.pinned;
            }
            return iteration.copy(str, i, list, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAssistantIdx() {
            return this.assistantIdx;
        }

        public final List<Integer> component3() {
            return this.carrierIdx;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPinned() {
            return this.pinned;
        }

        public final Iteration copy(String key, int assistantIdx, List<Integer> carrierIdx, boolean pinned) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(carrierIdx, "carrierIdx");
            return new Iteration(key, assistantIdx, carrierIdx, pinned);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Iteration)) {
                return false;
            }
            Iteration iteration = (Iteration) other;
            return Intrinsics.areEqual(this.key, iteration.key) && this.assistantIdx == iteration.assistantIdx && Intrinsics.areEqual(this.carrierIdx, iteration.carrierIdx) && this.pinned == iteration.pinned;
        }

        public int hashCode() {
            return (((((this.key.hashCode() * 31) + Integer.hashCode(this.assistantIdx)) * 31) + this.carrierIdx.hashCode()) * 31) + Boolean.hashCode(this.pinned);
        }

        public String toString() {
            return "Iteration(key=" + this.key + ", assistantIdx=" + this.assistantIdx + ", carrierIdx=" + this.carrierIdx + ", pinned=" + this.pinned + ")";
        }

        public Iteration(String key, int assistantIdx, List<Integer> list, boolean pinned) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(list, "carrierIdx");
            this.key = key;
            this.assistantIdx = assistantIdx;
            this.carrierIdx = list;
            this.pinned = pinned;
        }

        public final int getAssistantIdx() {
            return this.assistantIdx;
        }

        public final List<Integer> getCarrierIdx() {
            return this.carrierIdx;
        }

        public final String getKey() {
            return this.key;
        }

        public final boolean getPinned() {
            return this.pinned;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    public final List<Iteration> iterations$app_githubDebug(List<LLMMessage> messages) {
        String dbMessageId;
        String it;
        boolean z;
        boolean z2;
        List<LLMMessage> list = messages;
        Intrinsics.checkNotNullParameter(list, "messages");
        List out = new ArrayList();
        int i = 0;
        while (i < messages.size()) {
            LLMMessage m = list.get(i);
            if (m.getRole() != LLMMessage.Role.ASSISTANT) {
                i++;
            } else {
                Iterable $this$filterIsInstance$iv = m.getContentParts();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterIsInstance$iv) {
                    if (element$iv$iv instanceof AgentContentPart.ToolUse) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    AgentContentPart.ToolUse it2 = (AgentContentPart.ToolUse) item$iv$iv;
                    destination$iv$iv2.add(it2.getId());
                }
                Set useIds = CollectionsKt.toSet((List) destination$iv$iv2);
                if (((String) CollectionsKt.firstOrNull(useIds)) != null) {
                    Iterable $this$filterIsInstance$iv2 = m.getContentParts();
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                        if (element$iv$iv2 instanceof AgentContentPart.ToolUse) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                    }
                    it = ((AgentContentPart.ToolUse) CollectionsKt.first((List) destination$iv$iv3)).getId();
                    if (it == null) {
                        dbMessageId = m.getDbMessageId();
                        if (dbMessageId == null) {
                            dbMessageId = i + ":" + m.getContent().hashCode();
                        }
                        it = "msg:" + dbMessageId;
                    }
                } else {
                    dbMessageId = m.getDbMessageId();
                    if (dbMessageId == null) {
                        dbMessageId = i + ":" + m.getContent().hashCode();
                    }
                    it = "msg:" + dbMessageId;
                }
                List carriers = new ArrayList();
                boolean pinned = false;
                int j = i + 1;
                while (true) {
                    if (useIds.isEmpty() || j >= messages.size()) {
                        break;
                    }
                    LLMMessage c = list.get(j);
                    if (c.getRole() != LLMMessage.Role.USER) {
                        break;
                    }
                    Iterable $this$filterIsInstance$iv3 = c.getContentParts();
                    Collection destination$iv$iv4 = new ArrayList();
                    for (Object element$iv$iv3 : $this$filterIsInstance$iv3) {
                        LLMMessage m2 = m;
                        if (element$iv$iv3 instanceof AgentContentPart.ToolResult) {
                            destination$iv$iv4.add(element$iv$iv3);
                        }
                        m = m2;
                    }
                    LLMMessage m3 = m;
                    List results = (List) destination$iv$iv4;
                    if (results.isEmpty()) {
                        break;
                    }
                    List $this$none$iv = results;
                    if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                        Iterator it3 = $this$none$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z = true;
                                break;
                            }
                            Object element$iv = it3.next();
                            AgentContentPart.ToolResult it4 = (AgentContentPart.ToolResult) element$iv;
                            if (useIds.contains(it4.getId())) {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = true;
                    }
                    if (z) {
                        break;
                    }
                    carriers.add(Integer.valueOf(j));
                    Iterable $this$any$iv = c.getContentParts();
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it5 = $this$any$iv.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it5.next();
                            AgentContentPart it6 = (AgentContentPart) element$iv2;
                            if (!(it6 instanceof AgentContentPart.ToolResult)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        pinned = true;
                    }
                    j++;
                    list = messages;
                    m = m3;
                }
                out.add(new Iteration(it, i, carriers, pinned));
                i = Math.max(i + 1, j);
                list = messages;
            }
        }
        return out;
    }

    private final Integer cut(String key, List<Iteration> its) {
        if (key == null) {
            return 0;
        }
        int i = -1;
        if (!StringsKt.startsWith$default(key, THROUGH, false, 2, (Object) null)) {
            int index$iv = 0;
            for (Object item$iv : its) {
                Iteration it = (Iteration) item$iv;
                if (Intrinsics.areEqual(it.getKey(), key)) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            }
            Integer numValueOf = Integer.valueOf(i);
            int it2 = numValueOf.intValue();
            if (it2 >= 0) {
                return numValueOf;
            }
            return null;
        }
        int index$iv2 = 0;
        for (Object item$iv2 : its) {
            Iteration it3 = (Iteration) item$iv2;
            if (Intrinsics.areEqual(it3.getKey(), StringsKt.removePrefix(key, THROUGH))) {
                i = index$iv2;
                break;
            }
            index$iv2++;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        int it4 = numValueOf2.intValue();
        if (!(it4 >= 0)) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            return Integer.valueOf(numValueOf2.intValue() + 1);
        }
        return null;
    }

    public final String keyFor$app_githubDebug(int n, List<Iteration> its) {
        Intrinsics.checkNotNullParameter(its, "its");
        if (n <= 0 || its.isEmpty()) {
            return null;
        }
        if (n < its.size()) {
            return its.get(n).getKey();
        }
        return THROUGH + ((Iteration) CollectionsKt.last(its)).getKey();
    }

    public final List<LLMMessage> apply(List<LLMMessage> messages, State state, Offloader offloader) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(offloader, "offloader");
        if (state.isEmpty()) {
            return messages;
        }
        List<Iteration> listIterations$app_githubDebug = iterations$app_githubDebug(messages);
        Integer numCut = cut(state.getReasoningBefore(), listIterations$app_githubDebug);
        if (numCut == null) {
            return null;
        }
        int rB = numCut.intValue();
        Integer numCut2 = cut(state.getShrinkBefore(), listIterations$app_githubDebug);
        if (numCut2 == null) {
            return null;
        }
        int shB = numCut2.intValue();
        Integer numCut3 = cut(state.getSkeletonBefore(), listIterations$app_githubDebug);
        if (numCut3 == null) {
            return null;
        }
        int skB = numCut3.intValue();
        Integer numCut4 = cut(state.getCollapseBefore(), listIterations$app_githubDebug);
        if (numCut4 == null) {
            return null;
        }
        int cB = numCut4.intValue();
        HashMap iterOf = new HashMap();
        List<Iteration> $this$forEachIndexed$iv = listIterations$app_githubDebug;
        int $i$f$forEachIndexed = 0;
        int n = 0;
        Iterator it = $this$forEachIndexed$iv.iterator();
        while (it.hasNext()) {
            Object item$iv = it.next();
            int index$iv = n + 1;
            if (n < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iteration it2 = (Iteration) item$iv;
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
            Iterator it3 = it;
            iterOf.put(Integer.valueOf(it2.getAssistantIdx()), Integer.valueOf(n));
            Iterable $this$forEach$iv = it2.getCarrierIdx();
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                int c = ((Number) element$iv).intValue();
                iterOf.put(Integer.valueOf(c), Integer.valueOf(n));
                $this$forEach$iv = $this$forEach$iv;
                $i$f$forEach = $i$f$forEach;
                n = n;
            }
            n = index$iv;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            $i$f$forEachIndexed = $i$f$forEachIndexed2;
            it = it3;
        }
        List collapsed = new ArrayList();
        ArrayList out = new ArrayList(messages.size());
        int indexHostAt = -1;
        int indexHostAt2 = 0;
        for (LLMMessage m : messages) {
            int idx = indexHostAt2;
            indexHostAt2++;
            Integer n2 = (Integer) iterOf.get(Integer.valueOf(idx));
            if (n2 == null) {
                out.add(m);
                if (m.getRole() == LLMMessage.Role.USER && collapsed.isEmpty()) {
                    indexHostAt = out.size() - 1;
                }
            } else {
                Iteration it4 = listIterations$app_githubDebug.get(n2.intValue());
                if (n2.intValue() >= cB || it4.getPinned()) {
                    out.add(transform(m, n2.intValue(), rB, shB, skB, offloader));
                } else if (idx == it4.getAssistantIdx()) {
                    collapsed.add(it4);
                }
                indexHostAt = indexHostAt;
                listIterations$app_githubDebug = listIterations$app_githubDebug;
            }
        }
        int indexHostAt3 = indexHostAt;
        if (collapsed.isEmpty()) {
            return out;
        }
        List $this$map$iv = collapsed;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Iteration it5 = (Iteration) item$iv$iv;
            LLMMessage lLMMessage = messages.get(it5.getAssistantIdx());
            Iterable $this$map$iv2 = it5.getCarrierIdx();
            Iterable $this$map$iv3 = $this$map$iv;
            int $i$f$map2 = $i$f$map;
            int rB2 = rB;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                int c2 = ((Number) item$iv$iv2).intValue();
                destination$iv$iv2.add(messages.get(c2));
            }
            destination$iv$iv.add(TuplesKt.to(lLMMessage, (List) destination$iv$iv2));
            rB = rB2;
            $this$map$iv = $this$map$iv3;
            $i$f$map = $i$f$map2;
        }
        String index = indexText$app_githubDebug((List) destination$iv$iv);
        if (indexHostAt3 < 0) {
            out.add(0, new LLMMessage(LLMMessage.Role.USER, index, (List) null, (List) null, CollectionsKt.listOf(new AgentContentPart.Text(index)), (String) null, (String) null, 108, (DefaultConstructorMarker) null));
            return out;
        }
        Object obj = out.get(indexHostAt3);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        LLMMessage host = (LLMMessage) obj;
        out.set(indexHostAt3, LLMMessage.copy$default(host, (LLMMessage.Role) null, host.getContent() + "\n\n" + index, (List) null, (List) null, host.getContentParts().isEmpty() ? host.getContentParts() : CollectionsKt.plus(host.getContentParts(), new AgentContentPart.Text(index)), (String) null, (String) null, 109, (Object) null));
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    private final LLMMessage transform(LLMMessage m, int n, int rB, int shB, int skB, Offloader offloader) throws JSONException {
        LLMMessage msg;
        AgentContentPart.ToolUse shrunk;
        boolean z = true;
        boolean skeleton = n < skB;
        boolean shrink = n < shB;
        if (n >= rB || m.getRole() != LLMMessage.Role.ASSISTANT) {
            msg = m;
        } else {
            String reasoningContent = m.getReasoningContent();
            if (reasoningContent != null && reasoningContent.length() != 0) {
                z = false;
            }
            if (!z) {
                msg = LLMMessage.copy$default(m, (LLMMessage.Role) null, (String) null, (List) null, (List) null, (List) null, (String) null, "", 63, (Object) null);
            } else {
                msg = m;
            }
        }
        if (!skeleton && !shrink) {
            return msg;
        }
        Iterable $this$map$iv = msg.getContentParts();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AgentContentPart.ToolUse toolUse = (AgentContentPart) item$iv$iv;
            if (toolUse instanceof AgentContentPart.ToolUse) {
                AgentContentPart.ToolUse shrunk2 = shrink ? INSTANCE.shortenArgs(toolUse, SHRINK_CHARS, offloader) : toolUse;
                if (skeleton) {
                    shrunk2 = INSTANCE.shortenArgs(shrunk2, 200, offloader);
                }
                shrunk = (AgentContentPart) shrunk2;
            } else {
                $this$map$iv = $this$map$iv;
                if (toolUse instanceof AgentContentPart.ToolResult) {
                    AgentContentPart.ToolUse toolUseShrinkResult = shrink ? INSTANCE.shrinkResult((AgentContentPart.ToolResult) toolUse, offloader) : (AgentContentPart.ToolResult) toolUse;
                    if (skeleton) {
                        toolUseShrinkResult = INSTANCE.skeletonResult(toolUseShrinkResult, offloader);
                    }
                    shrunk = (AgentContentPart) toolUseShrinkResult;
                } else {
                    shrunk = toolUse;
                }
            }
            destination$iv$iv.add(shrunk);
            $this$map$iv = $this$map$iv;
        }
        List parts = (List) destination$iv$iv;
        return Intrinsics.areEqual(parts, msg.getContentParts()) ? msg : LLMMessage.copy$default(msg, (LLMMessage.Role) null, (String) null, (List) null, (List) null, parts, (String) null, (String) null, 111, (Object) null);
    }

    private final boolean isStub(String text) {
        return StringsKt.startsWith$default(StringsKt.trimStart(text).toString(), "[CONTEXT OFFLOADED]", false, 2, (Object) null) || ContextOffload.INSTANCE.isOffloadPlaceholder(text);
    }

    private final int approxTokens(String text) {
        return ContextSizeMeter.INSTANCE.estimateTokens(text);
    }

    private final AgentContentPart.ToolResult shrinkResult(AgentContentPart.ToolResult part, Offloader offloader) {
        String text;
        if (part.getContent().length() <= 2000 || isStub(part.getContent())) {
            return part;
        }
        byte[] bytes = part.getContent().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int bytes2 = bytes.length;
        String path = offloader.offload(part.getContent(), part.getId(), part.getName());
        String str = path;
        if (str == null || str.length() == 0) {
            text = StringsKt.take(part.getContent(), 1000) + "\n… [" + (part.getContent().length() - 1000) + " chars omitted from context]";
        } else {
            text = ContextOffload.INSTANCE.stub(approxTokens(part.getContent()), bytes2, path);
        }
        return AgentContentPart.ToolResult.copy$default(part, (String) null, (String) null, text, false, (byte[]) null, (String) null, (String) null, 123, (Object) null);
    }

    private final AgentContentPart.ToolResult skeletonResult(AgentContentPart.ToolResult part, Offloader offloader) {
        String path;
        Object element$iv;
        String it;
        List groupValues;
        AgentContentPart.ToolResult noImage = AgentContentPart.ToolResult.copy$default(part, (String) null, (String) null, (String) null, false, (byte[]) null, (String) null, (String) null, 79, (Object) null);
        if (part.getContent().length() <= 300 && part.getImageData() == null) {
            return part;
        }
        if (isStub(part.getContent())) {
            return part.getImageData() == null ? part : noImage;
        }
        boolean z = true;
        if (isStub(part.getContent())) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("saved to: (\\S+)"), part.getContent(), 0, 2, (Object) null);
            path = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
        } else {
            path = offloader.offload(part.getContent(), part.getId(), part.getName());
        }
        Sequence $this$firstOrNull$iv = SequencesKt.map(StringsKt.lineSequence(part.getContent()), new Function1() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return ContextTrimPlanner.skeletonResult$lambda$16((String) obj);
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
        } while (!((it.length() > 0) && !StringsKt.startsWith$default(it, "[CONTEXT OFFLOADED]", false, 2, (Object) null)));
        String str = (String) element$iv;
        String first = str != null ? StringsKt.take(str, 200) : null;
        if (first == null) {
            first = "";
        }
        String str2 = path;
        if (str2 != null && str2.length() != 0) {
            z = false;
        }
        String where = !z ? "full output: " + path : "full output kept in the chat history";
        String image = part.getImageData() != null ? " (image omitted)" : "";
        String text = first + "\n[shortened for context" + image + "; " + where + "]";
        if (text.length() >= part.getContent().length()) {
            return part.getImageData() == null ? part : noImage;
        }
        return AgentContentPart.ToolResult.copy$default(noImage, (String) null, (String) null, text, false, (byte[]) null, (String) null, (String) null, 123, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String skeletonResult$lambda$16(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim(it).toString();
    }

    private final AgentContentPart.ToolUse shortenArgs(AgentContentPart.ToolUse part, int limit, Offloader offloader) throws JSONException {
        Object objPrunedArgumentNotice;
        JSONObject input = part.getInput();
        boolean changed = false;
        JSONObject copy = new JSONObject(input.toString());
        Iterator<String> itKeys = input.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            Object objOpt = input.opt(k);
            String path = null;
            String v = objOpt instanceof String ? (String) objOpt : null;
            if (v != null && v.length() > limit && !ContextOffload.INSTANCE.isOffloadPlaceholder(v)) {
                String notice = "<system-reminder>\n[Omega System Notice] Argument shortened for context (" + v.length() + " chars). NOT the real value - never reuse it. Starts with: «" + StringsKt.take(v, SessionEnteringDots.ENTER_DELAY_MS) + "»\n</system-reminder>";
                if (notice.length() < v.length()) {
                    if (limit >= 2000) {
                        path = offloader.offload(v, part.getId(), "args-" + part.getName());
                    }
                    String str = path;
                    if (str == null || str.length() == 0) {
                        objPrunedArgumentNotice = notice;
                    } else {
                        ContextOffload contextOffload = ContextOffload.INSTANCE;
                        int iApproxTokens = approxTokens(v);
                        byte[] bytes = v.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        objPrunedArgumentNotice = contextOffload.prunedArgumentNotice(iApproxTokens, bytes.length, path);
                    }
                    copy.put(k, objPrunedArgumentNotice);
                    changed = true;
                }
            }
        }
        return changed ? AgentContentPart.ToolUse.copy$default(part, (String) null, (String) null, copy, (String) null, true, 11, (Object) null) : part;
    }

    public final String indexText$app_githubDebug(List<? extends Pair<LLMMessage, ? extends List<LLMMessage>>> collapsed) {
        int i;
        Map results;
        List uses;
        Iterator it;
        Pair pair;
        String str;
        int n;
        String path;
        String it2;
        List groupValues;
        Intrinsics.checkNotNullParameter(collapsed, "collapsed");
        List lines = new ArrayList();
        LinkedHashMap counts = new LinkedHashMap();
        Iterator it3 = collapsed.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            int n2 = i2;
            int i3 = i2 + 1;
            Pair pair2 = (Pair) it3.next();
            LLMMessage asst = (LLMMessage) pair2.component1();
            Iterable carriers = (List) pair2.component2();
            Iterable $this$flatMap$iv = carriers;
            Collection destination$iv$iv = new ArrayList();
            Iterator it4 = $this$flatMap$iv.iterator();
            while (it4.hasNext()) {
                Iterable $this$filterIsInstance$iv = ((LLMMessage) it4.next()).getContentParts();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filterIsInstance$iv) {
                    if (element$iv$iv instanceof AgentContentPart.ToolResult) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                Iterable list$iv$iv = (List) destination$iv$iv2;
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            Iterable $this$associateBy$iv = (List) destination$iv$iv;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv2 : $this$associateBy$iv) {
                destination$iv$iv3.put(((AgentContentPart.ToolResult) element$iv$iv2).getId(), element$iv$iv2);
                it3 = it3;
            }
            Iterator it5 = it3;
            Map results2 = destination$iv$iv3;
            Iterable $this$filterIsInstance$iv2 = asst.getContentParts();
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv3 : $this$filterIsInstance$iv2) {
                if (element$iv$iv3 instanceof AgentContentPart.ToolUse) {
                    destination$iv$iv4.add(element$iv$iv3);
                }
            }
            List uses2 = (List) destination$iv$iv4;
            if (uses2.isEmpty()) {
                String content = asst.getContent();
                if (StringsKt.isBlank(content)) {
                    int i4 = 0;
                    Iterable $this$filterIsInstance$iv3 = asst.getContentParts();
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filterIsInstance$iv3) {
                        int i5 = i4;
                        int i6 = i3;
                        if (element$iv$iv4 instanceof AgentContentPart.Text) {
                            destination$iv$iv5.add(element$iv$iv4);
                        }
                        i4 = i5;
                        i3 = i6;
                    }
                    i = i3;
                    content = CollectionsKt.joinToString$default((List) destination$iv$iv5, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ContextTrimPlanner.indexText$lambda$21$lambda$20((AgentContentPart.Text) obj);
                        }
                    }, 30, (Object) null);
                } else {
                    i = i3;
                }
                String note = content;
                if (!StringsKt.isBlank(note)) {
                    lines.add("#" + (n2 + 1) + " note: " + StringsKt.take((String) SequencesKt.first(StringsKt.lineSequence(note)), 100));
                }
            } else {
                i = i3;
                Iterator it6 = uses2.iterator();
                while (it6.hasNext()) {
                    AgentContentPart.ToolUse u = (AgentContentPart.ToolUse) it6.next();
                    LinkedHashMap linkedHashMap = counts;
                    String name = u.getName();
                    Integer num = (Integer) counts.get(u.getName());
                    linkedHashMap.put(name, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    String strOptString = u.getInput().optString("tool_title");
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = u.getInput().optString("title");
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                    String title = StringsKt.take(strOptString, 60);
                    AgentContentPart.ToolResult r = (AgentContentPart.ToolResult) results2.get(u.getId());
                    String status = r == null ? "no result" : r.isError() ? "error" : "ok";
                    if (r == null || (it2 = r.getContent()) == null) {
                        results = results2;
                        uses = uses2;
                        it = it6;
                        pair = pair2;
                        str = null;
                    } else {
                        results = results2;
                        uses = uses2;
                        it = it6;
                        pair = pair2;
                        MatchResult matchResultFind$default = Regex.find$default(new Regex("saved to: (\\S+)"), it2, 0, 2, (Object) null);
                        str = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
                    }
                    String path2 = str;
                    List list = lines;
                    int i7 = n2 + 1;
                    String name2 = u.getName();
                    String str2 = !StringsKt.isBlank(title) ? " «" + title + "»" : "";
                    if (path2 != null) {
                        n = n2;
                        path = " (" + path2 + ")";
                        if (path == null) {
                        }
                        list.add("#" + i7 + " " + name2 + str2 + " → " + status + path);
                        pair2 = pair;
                        results2 = results;
                        uses2 = uses;
                        it6 = it;
                        n2 = n;
                    } else {
                        n = n2;
                    }
                    path = "";
                    list.add("#" + i7 + " " + name2 + str2 + " → " + status + path);
                    pair2 = pair;
                    results2 = results;
                    uses2 = uses;
                    it6 = it;
                    n2 = n;
                }
            }
            it3 = it5;
            i2 = i;
        }
        List shown = CollectionsKt.takeLast(lines, 60);
        int hidden = lines.size() - shown.size();
        Set setEntrySet = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        String summary = CollectionsKt.joinToString$default(setEntrySet, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ContextTrimPlanner.indexText$lambda$25((Map.Entry) obj);
            }
        }, 30, (Object) null);
        StringBuilder $this$indexText_u24lambda_u2427 = new StringBuilder();
        $this$indexText_u24lambda_u2427.append("<system-reminder>").append('\n');
        $this$indexText_u24lambda_u2427.append("[Omega context] " + collapsed.size() + " earlier step(s) of this task were collapsed to save context. ");
        $this$indexText_u24lambda_u2427.append("Their full records stay in the chat history; large outputs are on disk at the paths shown. ");
        $this$indexText_u24lambda_u2427.append("Do not redo a step listed as ok - read its output path if you need the details.\n");
        $this$indexText_u24lambda_u2427.append("Tool calls collapsed: " + summary + "\n");
        if (hidden > 0) {
            $this$indexText_u24lambda_u2427.append("(" + hidden + " older line(s) not listed)\n");
        }
        List $this$forEach$iv = shown;
        for (Object element$iv : $this$forEach$iv) {
            $this$indexText_u24lambda_u2427.append((String) element$iv).append('\n');
        }
        $this$indexText_u24lambda_u2427.append("</system-reminder>");
        return $this$indexText_u24lambda_u2427.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence indexText$lambda$21$lambda$20(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence indexText$lambda$25(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + " " + it.getValue();
    }

    /* JADX INFO: compiled from: ContextTrimPlanner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTrimPlanner$Level;", "", "label", "", "max", "", "set", "Lkotlin/Function2;", "Lcom/openminis/app/ui/chat/ContextTrimPlanner$State;", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;)V", "getLabel", "()Ljava/lang/String;", "getMax", "()I", "getSet", "()Lkotlin/jvm/functions/Function2;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final class Level {
        private final String label;
        private final int max;
        private final Function2<State, String, State> set;

        /* JADX WARN: Multi-variable type inference failed */
        public Level(String label, int max, Function2<? super State, ? super String, State> function2) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(function2, "set");
            this.label = label;
            this.max = max;
            this.set = function2;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getMax() {
            return this.max;
        }

        public final Function2<State, String, State> getSet() {
            return this.set;
        }
    }

    public final Result plan(List<LLMMessage> messages, int target, Options options, Function1<? super List<LLMMessage>, Integer> measure, Offloader offloader) {
        String str;
        List levels;
        int[] extent;
        List<Iteration> list;
        int li;
        String str2;
        int li2;
        int was;
        int iPlan$smallest;
        List levels2;
        int i;
        int li3;
        int[] extent2;
        int li4 = target;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(measure, "measure");
        Intrinsics.checkNotNullParameter(offloader, "offloader");
        List<Iteration> listIterations$app_githubDebug = iterations$app_githubDebug(messages);
        int before = ((Number) measure.invoke(messages)).intValue();
        List steps = new ArrayList();
        if (before <= li4 || listIterations$app_githubDebug.isEmpty()) {
            return new Result(new State(null, null, null, null, 15, null), messages, before, before, target, steps);
        }
        int older = RangesKt.coerceAtLeast(listIterations$app_githubDebug.size() - RangesKt.coerceIn(options.getKeepRecentIterations(), 0, listIterations$app_githubDebug.size()), 0);
        Level[] levelArr = new Level[4];
        levelArr[0] = new Level("L1", options.getStripReasoning() ? RangesKt.coerceAtLeast(listIterations$app_githubDebug.size() - RangesKt.coerceAtLeast(options.getReasoningFloor(), 0), 0) : 0, new Function2() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2) {
                return ContextTrimPlanner.plan$lambda$28((ContextTrimPlanner.State) obj, (String) obj2);
            }
        });
        levelArr[1] = new Level("L2L3", older, new Function2() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda3
            public final Object invoke(Object obj, Object obj2) {
                return ContextTrimPlanner.plan$lambda$29((ContextTrimPlanner.State) obj, (String) obj2);
            }
        });
        levelArr[2] = new Level("SK", older, new Function2() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda4
            public final Object invoke(Object obj, Object obj2) {
                return ContextTrimPlanner.plan$lambda$30((ContextTrimPlanner.State) obj, (String) obj2);
            }
        });
        levelArr[3] = new Level("L4", options.getAllowCollapse() ? older : 0, new Function2() { // from class: com.openminis.app.ui.chat.ContextTrimPlanner$$ExternalSyntheticLambda5
            public final Object invoke(Object obj, Object obj2) {
                return ContextTrimPlanner.plan$lambda$31((ContextTrimPlanner.State) obj, (String) obj2);
            }
        });
        List levels3 = CollectionsKt.listOf(levelArr);
        int[] extent3 = new int[levels3.size()];
        HashMap memo = new HashMap();
        int size = -1;
        int size2 = levels3.size();
        int size3 = before;
        int li5 = 0;
        while (true) {
            if (li5 >= size2) {
                str = "copyOf(...)";
                levels = levels3;
                extent = extent3;
                list = listIterations$app_githubDebug;
                li = size;
                break;
            }
            Level lv = (Level) levels3.get(li5);
            if (lv.getMax() > 0) {
                int last = li5;
                int[] it = Arrays.copyOf(extent3, extent3.length);
                Intrinsics.checkNotNullExpressionValue(it, "copyOf(...)");
                it[li5] = lv.getMax();
                i = size2;
                int li6 = li5;
                int size4 = size3;
                int[] extent4 = extent3;
                List levels4 = levels3;
                int fullSize = ((Number) plan$eval(memo, messages, offloader, measure, levels3, listIterations$app_githubDebug, it).getSecond()).intValue();
                if (fullSize >= size4) {
                    extent2 = extent4;
                    li3 = li6;
                    levels2 = levels4;
                    size = last;
                    size3 = size4;
                } else {
                    if (fullSize <= li4) {
                        list = listIterations$app_githubDebug;
                        extent = extent4;
                        str = "copyOf(...)";
                        extent[li6] = plan$smallest(extent4, target, memo, messages, offloader, measure, levels4, list, li6, 1, lv.getMax());
                        size3 = ((Number) plan$eval(memo, messages, offloader, measure, levels4, list, extent).getSecond()).intValue();
                        levels = levels4;
                        steps.add(plan$label(levels, extent, list, li6) + ":" + (size4 - size3));
                        li = last;
                        break;
                    }
                    extent4[li6] = lv.getMax();
                    steps.add(plan$label(levels4, extent4, listIterations$app_githubDebug, li6) + ":" + (size4 - fullSize));
                    size3 = fullSize;
                    extent2 = extent4;
                    li3 = li6;
                    size = last;
                    levels2 = levels4;
                }
            } else {
                levels2 = levels3;
                i = size2;
                li3 = li5;
                extent2 = extent3;
            }
            li5 = li3 + 1;
            listIterations$app_githubDebug = listIterations$app_githubDebug;
            extent3 = extent2;
            li4 = li4;
            levels3 = levels2;
            size2 = i;
            before = before;
            older = older;
        }
        if (size3 <= li4 && li > 0) {
            IntProgression intProgressionReversed = RangesKt.reversed(RangesKt.until(0, li));
            int li7 = intProgressionReversed.getFirst();
            int last2 = intProgressionReversed.getLast();
            int step = intProgressionReversed.getStep();
            if ((step > 0 && li7 <= last2) || (step < 0 && last2 <= li7)) {
                int size5 = size3;
                int li8 = li7;
                while (true) {
                    if (extent[li8] != 0) {
                        int was2 = extent[li8];
                        int[] zero = Arrays.copyOf(extent, extent.length);
                        Intrinsics.checkNotNullExpressionValue(zero, str);
                        zero[li8] = 0;
                        str2 = str;
                        List<Iteration> list2 = list;
                        extent = extent;
                        if (((Number) plan$eval(memo, messages, offloader, measure, levels, list2, zero).getSecond()).intValue() <= li4) {
                            list = list2;
                            was = was2;
                            li2 = li8;
                            iPlan$smallest = 0;
                        } else {
                            list = list2;
                            was = was2;
                            li2 = li8;
                            iPlan$smallest = plan$smallest(extent, target, memo, messages, offloader, measure, levels, list, li2, 0, was);
                        }
                        extent[li2] = iPlan$smallest;
                        if (extent[li2] != was) {
                            int m = ((Number) plan$eval(memo, messages, offloader, measure, levels, list, extent).getSecond()).intValue();
                            steps.add(((Level) levels.get(li2)).getLabel() + "-restore(n=" + extent[li2] + "/" + list.size() + "):" + (size5 - m));
                            size5 = m;
                        }
                    } else {
                        str2 = str;
                        extent = extent;
                        li2 = li8;
                        last2 = last2;
                        li = li;
                        list = list;
                        levels = levels;
                    }
                    if (li2 == last2) {
                        break;
                    }
                    li8 = li2 + step;
                    last2 = last2;
                    levels = levels;
                    list = list;
                    extent = extent;
                    str = str2;
                    li = li;
                    li4 = target;
                }
            }
            List levels5 = levels;
            List<Iteration> list3 = list;
            int[] extent5 = extent;
            Pair<List<LLMMessage>, Integer> pairPlan$eval = plan$eval(memo, messages, offloader, measure, levels5, list3, extent5);
            List current = (List) pairPlan$eval.component1();
            int after = ((Number) pairPlan$eval.component2()).intValue();
            return new Result(plan$stateOf(levels5, list3, extent5), current, before, after, target, steps);
        }
        List levels6 = levels;
        List<Iteration> list4 = list;
        int[] extent6 = extent;
        Pair<List<LLMMessage>, Integer> pairPlan$eval2 = plan$eval(memo, messages, offloader, measure, levels6, list4, extent6);
        List current2 = (List) pairPlan$eval2.component1();
        int after2 = ((Number) pairPlan$eval2.component2()).intValue();
        return new Result(plan$stateOf(levels6, list4, extent6), current2, before, after2, target, steps);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State plan$lambda$28(State s, String k) {
        Intrinsics.checkNotNullParameter(s, "s");
        return State.copy$default(s, k, null, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State plan$lambda$29(State s, String k) {
        Intrinsics.checkNotNullParameter(s, "s");
        return State.copy$default(s, null, k, null, null, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State plan$lambda$30(State s, String k) {
        Intrinsics.checkNotNullParameter(s, "s");
        return State.copy$default(s, null, null, k, null, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State plan$lambda$31(State s, String k) {
        Intrinsics.checkNotNullParameter(s, "s");
        return State.copy$default(s, null, null, null, k, 7, null);
    }

    private static final State plan$stateOf(List<Level> list, List<Iteration> list2, int[] ext) {
        Iterable $this$fold$iv = CollectionsKt.getIndices(list);
        State state = new State(null, null, null, null, 15, null);
        IntIterator it = $this$fold$iv.iterator();
        while (it.hasNext()) {
            int element$iv = it.nextInt();
            State s = state;
            state = (State) list.get(element$iv).getSet().invoke(s, INSTANCE.keyFor$app_githubDebug(ext[element$iv], list2));
        }
        return state;
    }

    private static final Pair<List<LLMMessage>, Integer> plan$eval(HashMap<List<Integer>, Pair<List<LLMMessage>, Integer>> map, List<LLMMessage> list, Offloader $offloader, Function1<? super List<LLMMessage>, Integer> function1, List<Level> list2, List<Iteration> list3, int[] ext) {
        Pair<List<LLMMessage>, Integer> pair;
        HashMap<List<Integer>, Pair<List<LLMMessage>, Integer>> $this$getOrPut$iv = map;
        List<Integer> list4 = ArraysKt.toList(ext);
        Pair<List<LLMMessage>, Integer> pair2 = $this$getOrPut$iv.get(list4);
        if (pair2 == null) {
            List<LLMMessage> listApply = INSTANCE.apply(list, plan$stateOf(list2, list3, ext), $offloader);
            if (listApply == null) {
                listApply = list;
            }
            pair = TuplesKt.to(listApply, function1.invoke(listApply));
            $this$getOrPut$iv.put(list4, pair);
        } else {
            pair = pair2;
        }
        return pair;
    }

    private static final int plan$smallest(int[] extent, int $target, HashMap<List<Integer>, Pair<List<LLMMessage>, Integer>> map, List<LLMMessage> list, Offloader $offloader, Function1<? super List<LLMMessage>, Integer> function1, List<Level> list2, List<Iteration> list3, int li, int lo, int hi) {
        int a = lo;
        int b = hi;
        while (a < b) {
            int mid = (a + b) / 2;
            int[] e = Arrays.copyOf(extent, extent.length);
            Intrinsics.checkNotNullExpressionValue(e, "copyOf(...)");
            e[li] = mid;
            if (((Number) plan$eval(map, list, $offloader, function1, list2, list3, e).getSecond()).intValue() <= $target) {
                b = mid;
            } else {
                a = mid + 1;
            }
        }
        return b;
    }

    private static final String plan$label(List<Level> list, int[] extent, List<Iteration> list2, int li) {
        return list.get(li).getLabel() + "(n=" + extent[li] + "/" + list2.size() + ")";
    }
}
