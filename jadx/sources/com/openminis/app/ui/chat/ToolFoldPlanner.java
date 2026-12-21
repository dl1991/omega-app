package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.userask.UserAskPromptText;
import com.openminis.app.scheduled.ScriptedToolTurn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ToolFoldPlanner.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004,-./B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\rJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u0011J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0013J(\u0010\u0019\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001dJ,\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#J\u000e\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020&0\bJ\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020&0\bJ\u0014\u0010)\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020&0\bJ\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\b2\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner;", "", "<init>", "()V", "MINIMUM_TOOL_COUNT", "", "SEPARATOR_MINIMUM_LINES", "plan", "", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;", "blocks", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "enabled", "", "markingNotes", "inputs", "isSingleLine", "Lkotlin/Function1;", "text", "", "lines", "Lkotlin/sequences/Sequence;", "nonEmptyLineCount", "isFoldSeparator", "requestText", "foldHorizon", "ID", "blockIds", "separators", "", "holdsBack", "browsing", "alreadyFolded", "inRunningMessage", "shownAsRows", "Lkotlin/Function0;", "input", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "foldedRuns", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", "liveHorizon", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "ToolOutcome", "Input", "Group", "FoldedRun", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolFoldPlanner {
    public static final int $stable = 0;
    public static final ToolFoldPlanner INSTANCE = new ToolFoldPlanner();
    public static final int MINIMUM_TOOL_COUNT = 2;
    public static final int SEPARATOR_MINIMUM_LINES = 2;

    /* JADX INFO: compiled from: ToolFoldPlanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToolBlockStatus.values().length];
            try {
                iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolBlockStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ToolBlockStatus.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ToolBlockStatus.STREAMING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ToolBlockStatus.PENDING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ToolBlockStatus.RUNNING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ToolFoldPlanner() {
    }

    /* JADX INFO: compiled from: ToolFoldPlanner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$ToolOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "UNFINISHED", "SUCCEEDED", "FAILED", "CANCELLED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ToolOutcome {
        UNFINISHED,
        SUCCEEDED,
        FAILED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ToolOutcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ToolFoldPlanner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "", "<init>", "()V", "Tool", "Thinking", "Text", "Note", "Barrier", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Barrier;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Note;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Text;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Thinking;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Tool;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Input {
        public static final int $stable = 0;

        public /* synthetic */ Input(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ToolFoldPlanner.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Tool;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "outcome", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$ToolOutcome;", "<init>", "(Lcom/openminis/app/ui/chat/ToolFoldPlanner$ToolOutcome;)V", "getOutcome", "()Lcom/openminis/app/ui/chat/ToolFoldPlanner$ToolOutcome;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Tool extends Input {
            public static final int $stable = 0;
            private final ToolOutcome outcome;

            public static /* synthetic */ Tool copy$default(Tool tool, ToolOutcome toolOutcome, int i, Object obj) {
                if ((i & 1) != 0) {
                    toolOutcome = tool.outcome;
                }
                return tool.copy(toolOutcome);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ToolOutcome getOutcome() {
                return this.outcome;
            }

            public final Tool copy(ToolOutcome outcome) {
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                return new Tool(outcome);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Tool) && this.outcome == ((Tool) other).outcome;
            }

            public int hashCode() {
                return this.outcome.hashCode();
            }

            public String toString() {
                return "Tool(outcome=" + this.outcome + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Tool(ToolOutcome outcome) {
                super(null);
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                this.outcome = outcome;
            }

            public final ToolOutcome getOutcome() {
                return this.outcome;
            }
        }

        private Input() {
        }

        /* JADX INFO: compiled from: ToolFoldPlanner.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Thinking;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "<init>", "()V", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Thinking extends Input {
            public static final int $stable = 0;
            public static final Thinking INSTANCE = new Thinking();

            private Thinking() {
                super(null);
            }

            public String toString() {
                return "Thinking";
            }
        }

        /* JADX INFO: compiled from: ToolFoldPlanner.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Text;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "isEmpty", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Text extends Input {
            public static final int $stable = 0;
            private final boolean isEmpty;

            public static /* synthetic */ Text copy$default(Text text, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = text.isEmpty;
                }
                return text.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsEmpty() {
                return this.isEmpty;
            }

            public final Text copy(boolean isEmpty) {
                return new Text(isEmpty);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Text) && this.isEmpty == ((Text) other).isEmpty;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isEmpty);
            }

            public String toString() {
                return "Text(isEmpty=" + this.isEmpty + ")";
            }

            public Text(boolean isEmpty) {
                super(null);
                this.isEmpty = isEmpty;
            }

            public final boolean isEmpty() {
                return this.isEmpty;
            }
        }

        /* JADX INFO: compiled from: ToolFoldPlanner.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Note;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "<init>", "()V", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Note extends Input {
            public static final int $stable = 0;
            public static final Note INSTANCE = new Note();

            private Note() {
                super(null);
            }

            public String toString() {
                return "Note";
            }
        }

        /* JADX INFO: compiled from: ToolFoldPlanner.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input$Barrier;", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Input;", "<init>", "()V", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Barrier extends Input {
            public static final int $stable = 0;
            public static final Barrier INSTANCE = new Barrier();

            private Barrier() {
                super(null);
            }

            public String toString() {
                return "Barrier";
            }
        }
    }

    /* JADX INFO: compiled from: ToolFoldPlanner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;", "", "range", "Lkotlin/ranges/IntRange;", "toolCount", "", "failedCount", "cancelledCount", "<init>", "(Lkotlin/ranges/IntRange;III)V", "getRange", "()Lkotlin/ranges/IntRange;", "getToolCount", "()I", "getFailedCount", "getCancelledCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group {
        public static final int $stable = 8;
        private final int cancelledCount;
        private final int failedCount;
        private final IntRange range;
        private final int toolCount;

        public static /* synthetic */ Group copy$default(Group group, IntRange intRange, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                intRange = group.range;
            }
            if ((i4 & 2) != 0) {
                i = group.toolCount;
            }
            if ((i4 & 4) != 0) {
                i2 = group.failedCount;
            }
            if ((i4 & 8) != 0) {
                i3 = group.cancelledCount;
            }
            return group.copy(intRange, i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IntRange getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getToolCount() {
            return this.toolCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFailedCount() {
            return this.failedCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCancelledCount() {
            return this.cancelledCount;
        }

        public final Group copy(IntRange range, int toolCount, int failedCount, int cancelledCount) {
            Intrinsics.checkNotNullParameter(range, "range");
            return new Group(range, toolCount, failedCount, cancelledCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.range, group.range) && this.toolCount == group.toolCount && this.failedCount == group.failedCount && this.cancelledCount == group.cancelledCount;
        }

        public int hashCode() {
            return (((((this.range.hashCode() * 31) + Integer.hashCode(this.toolCount)) * 31) + Integer.hashCode(this.failedCount)) * 31) + Integer.hashCode(this.cancelledCount);
        }

        public String toString() {
            return "Group(range=" + this.range + ", toolCount=" + this.toolCount + ", failedCount=" + this.failedCount + ", cancelledCount=" + this.cancelledCount + ")";
        }

        public Group(IntRange range, int toolCount, int failedCount, int cancelledCount) {
            Intrinsics.checkNotNullParameter(range, "range");
            this.range = range;
            this.toolCount = toolCount;
            this.failedCount = failedCount;
            this.cancelledCount = cancelledCount;
        }

        public final IntRange getRange() {
            return this.range;
        }

        public final int getToolCount() {
            return this.toolCount;
        }

        public final int getFailedCount() {
            return this.failedCount;
        }

        public final int getCancelledCount() {
            return this.cancelledCount;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [T, com.openminis.app.ui.chat.ToolFoldPlanner$Group] */
    public final List<Group> plan(List<? extends Input> blocks, boolean enabled) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        if (!enabled) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Integer numValueOf = null;
        int i = 0;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Iterator it = blocks.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2;
            i2++;
            Input input = (Input) it.next();
            if (input instanceof Input.Barrier) {
                plan$closeAtSoftEnd(objectRef2, arrayList);
                plan$reset(objectRef, intRef, intRef2, intRef3, objectRef2);
                numValueOf = null;
            } else if (input instanceof Input.Tool) {
                if (((Input.Tool) input).getOutcome() == ToolOutcome.UNFINISHED) {
                    plan$closeAtSoftEnd(objectRef2, arrayList);
                    plan$reset(objectRef, intRef, intRef2, intRef3, objectRef2);
                    numValueOf = null;
                } else {
                    if (objectRef.element == 0) {
                        objectRef.element = numValueOf == null ? Integer.valueOf(i3) : numValueOf;
                    }
                    numValueOf = null;
                    i = i3;
                    intRef.element++;
                    if (((Input.Tool) input).getOutcome() == ToolOutcome.FAILED) {
                        intRef2.element++;
                    }
                    if (((Input.Tool) input).getOutcome() == ToolOutcome.CANCELLED) {
                        intRef3.element++;
                    }
                }
            } else if (input instanceof Input.Note) {
                Integer num = (Integer) objectRef.element;
                if (num == null) {
                    numValueOf = null;
                } else {
                    objectRef2.element = new Group(new IntRange(num.intValue(), i3), intRef.element, intRef2.element, intRef3.element);
                    i = i3;
                    it = it;
                }
            } else {
                Iterator it2 = it;
                if (input instanceof Input.Thinking) {
                    if (objectRef.element == 0 && numValueOf == null) {
                        numValueOf = Integer.valueOf(i3);
                        it = it2;
                    } else {
                        it = it2;
                    }
                } else {
                    if (!(input instanceof Input.Text)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (((Input.Text) input).isEmpty()) {
                        it = it2;
                    } else {
                        Integer num2 = (Integer) objectRef.element;
                        if (num2 != null && intRef.element >= 2) {
                            arrayList.add(new Group(new IntRange(num2.intValue(), i), intRef.element, intRef2.element, intRef3.element));
                        }
                        plan$reset(objectRef, intRef, intRef2, intRef3, objectRef2);
                        numValueOf = null;
                        it = it2;
                    }
                }
            }
        }
        plan$closeAtSoftEnd(objectRef2, arrayList);
        return arrayList;
    }

    private static final void plan$reset(Ref.ObjectRef<Integer> objectRef, Ref.IntRef tools, Ref.IntRef failed, Ref.IntRef cancelled, Ref.ObjectRef<Group> objectRef2) {
        objectRef.element = null;
        tools.element = 0;
        failed.element = 0;
        cancelled.element = 0;
        objectRef2.element = null;
    }

    private static final void plan$closeAtSoftEnd(Ref.ObjectRef<Group> objectRef, List<Group> list) {
        Group it = objectRef.element;
        if (it == null || it.getToolCount() < 2) {
            return;
        }
        list.add(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Input> markingNotes(List<? extends Input> inputs, Function1<? super Integer, Boolean> isSingleLine) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(isSingleLine, "isSingleLine");
        ListIterator iterator$iv = inputs.listIterator(inputs.size());
        while (true) {
            if (iterator$iv.hasPrevious()) {
                Input it = (Input) iterator$iv.previous();
                if (it instanceof Input.Tool) {
                    iNextIndex = iterator$iv.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int lastTool = iNextIndex;
        if (lastTool < 0) {
            return inputs;
        }
        List<Input> mutableList = CollectionsKt.toMutableList((Collection) inputs);
        for (int i = 0; i < lastTool; i++) {
            if (Intrinsics.areEqual(mutableList.get(i), new Input.Text(false)) && isSingleLine.invoke(Integer.valueOf(i)).booleanValue()) {
                mutableList.set(i, Input.Note.INSTANCE);
            }
        }
        return mutableList;
    }

    public final boolean isSingleLine(String text) {
        int i;
        Intrinsics.checkNotNullParameter(text, "text");
        String $this$indexOfFirst$iv = text;
        int index$iv = 0;
        int length = $this$indexOfFirst$iv.length();
        while (true) {
            i = -1;
            if (index$iv < length) {
                char it = $this$indexOfFirst$iv.charAt(index$iv);
                if (!CharsKt.isWhitespace(it)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int first = index$iv;
        if (first < 0) {
            return true;
        }
        String $this$indexOfLast$iv = text;
        int length2 = $this$indexOfLast$iv.length() - 1;
        if (length2 >= 0) {
            do {
                int index$iv2 = length2;
                length2--;
                char it2 = $this$indexOfLast$iv.charAt(index$iv2);
                if (!CharsKt.isWhitespace(it2)) {
                    i = index$iv2;
                    break;
                }
            } while (length2 >= 0);
        }
        int last = i;
        int i2 = first;
        if (i2 <= last) {
            while (text.charAt(i2) != '\n' && text.charAt(i2) != '\r') {
                if (i2 != last) {
                    i2++;
                }
            }
            return false;
        }
        return true;
    }

    private final Sequence<String> lines(String text) {
        return StringsKt.splitToSequence$default((CharSequence) text, new String[]{"\r\n", StringUtils.LF, StringUtils.CR}, false, 0, 6, (Object) null);
    }

    public final int nonEmptyLineCount(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int count$iv = 0;
        for (CharSequence element$iv : lines(text)) {
            CharSequence line = (String) element$iv;
            CharSequence $this$any$iv = line;
            boolean z = false;
            for (int i = 0; i < $this$any$iv.length(); i++) {
                char element$iv2 = $this$any$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv2)) {
                    z = true;
                    break;
                }
            }
            if (z && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final boolean isFoldSeparator(String requestText) {
        Intrinsics.checkNotNullParameter(requestText, "requestText");
        int n = 0;
        Iterator<String> it = lines(requestText).iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            CharSequence line = (String) it.next();
            CharSequence $this$any$iv = line;
            for (int i = 0; i < $this$any$iv.length(); i++) {
                char element$iv = $this$any$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv)) {
                    z = true;
                    break;
                }
            }
            if (z && (n = n + 1) >= 2) {
                return true;
            }
        }
    }

    public final <ID> int foldHorizon(List<? extends ID> blockIds, Set<? extends ID> separators) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(blockIds, "blockIds");
        Intrinsics.checkNotNullParameter(separators, "separators");
        if (separators.isEmpty()) {
            return 0;
        }
        ListIterator<? extends ID> listIterator = blockIds.listIterator(blockIds.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                Object it = listIterator.previous();
                if (separators.contains(it)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int last = iNextIndex;
        if (last < 0) {
            return 0;
        }
        return last + 1;
    }

    public final boolean holdsBack(boolean browsing, boolean alreadyFolded, boolean inRunningMessage, Function0<Boolean> shownAsRows) {
        Intrinsics.checkNotNullParameter(shownAsRows, "shownAsRows");
        if (!browsing || alreadyFolded) {
            return false;
        }
        return inRunningMessage || shownAsRows.invoke().booleanValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Input input(AssistantBlock block) {
        Input.Tool tool;
        Intrinsics.checkNotNullParameter(block, "block");
        String kind = block.getKind();
        switch (kind.hashCode()) {
            case 3237038:
                if (kind.equals("info")) {
                    return Input.Barrier.INSTANCE;
                }
                break;
            case 3556653:
                if (kind.equals("text")) {
                    CharSequence $this$none$iv = block.getContent();
                    boolean z = false;
                    for (int i = 0; i < $this$none$iv.length(); i++) {
                        char element$iv = $this$none$iv.charAt(i);
                        if (!CharsKt.isWhitespace(element$iv)) {
                            return new Input.Text(z);
                        }
                    }
                    z = true;
                    return new Input.Text(z);
                }
                break;
            case 1224578480:
                if (kind.equals("thinking")) {
                    return Input.Thinking.INSTANCE;
                }
                break;
        }
        if (!HelperRunner.INSTANCE.isSubAgentToolName(block.getToolName()) && !Intrinsics.areEqual(block.getToolName(), UserAskPromptText.TOOL_NAME)) {
            ToolBlockStatus toolStatus = block.getToolStatus();
            switch (toolStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[toolStatus.ordinal()]) {
                case -1:
                case 5:
                case 6:
                case 7:
                    tool = new Input.Tool(ToolOutcome.UNFINISHED);
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    tool = new Input.Tool(ToolOutcome.SUCCEEDED);
                    break;
                case 2:
                case 3:
                    tool = new Input.Tool(ToolOutcome.FAILED);
                    break;
                case 4:
                    tool = new Input.Tool(ToolOutcome.CANCELLED);
                    break;
            }
            return tool;
        }
        return Input.Barrier.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean inputs$lambda$9(List $blocks, int it) {
        return INSTANCE.isSingleLine(((AssistantBlock) $blocks.get(it)).getContent());
    }

    public final List<Input> inputs(final List<AssistantBlock> blocks) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        List<AssistantBlock> $this$map$iv = blocks;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AssistantBlock p0 = (AssistantBlock) item$iv$iv;
            destination$iv$iv.add(input(p0));
        }
        return markingNotes((List) destination$iv$iv, new Function1() { // from class: com.openminis.app.ui.chat.ToolFoldPlanner$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ToolFoldPlanner.inputs$lambda$9(blocks, ((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: compiled from: ToolFoldPlanner.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JH\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", "", "key", "", "firstBlockId", "memberIds", "", "group", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;", "durationMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;Ljava/lang/Long;)V", "getKey", "()Ljava/lang/String;", "getFirstBlockId", "getMemberIds", "()Ljava/util/List;", "getGroup", "()Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/ToolFoldPlanner$Group;Ljava/lang/Long;)Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FoldedRun {
        public static final int $stable = 8;
        private final Long durationMs;
        private final String firstBlockId;
        private final Group group;
        private final String key;
        private final List<String> memberIds;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FoldedRun copy$default(FoldedRun foldedRun, String str, String str2, List list, Group group, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = foldedRun.key;
            }
            if ((i & 2) != 0) {
                str2 = foldedRun.firstBlockId;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                list = foldedRun.memberIds;
            }
            List list2 = list;
            if ((i & 8) != 0) {
                group = foldedRun.group;
            }
            Group group2 = group;
            if ((i & 16) != 0) {
                l = foldedRun.durationMs;
            }
            return foldedRun.copy(str, str3, list2, group2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFirstBlockId() {
            return this.firstBlockId;
        }

        public final List<String> component3() {
            return this.memberIds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Group getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getDurationMs() {
            return this.durationMs;
        }

        public final FoldedRun copy(String key, String firstBlockId, List<String> memberIds, Group group, Long durationMs) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(firstBlockId, "firstBlockId");
            Intrinsics.checkNotNullParameter(memberIds, "memberIds");
            Intrinsics.checkNotNullParameter(group, "group");
            return new FoldedRun(key, firstBlockId, memberIds, group, durationMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FoldedRun)) {
                return false;
            }
            FoldedRun foldedRun = (FoldedRun) other;
            return Intrinsics.areEqual(this.key, foldedRun.key) && Intrinsics.areEqual(this.firstBlockId, foldedRun.firstBlockId) && Intrinsics.areEqual(this.memberIds, foldedRun.memberIds) && Intrinsics.areEqual(this.group, foldedRun.group) && Intrinsics.areEqual(this.durationMs, foldedRun.durationMs);
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.firstBlockId.hashCode()) * 31) + this.memberIds.hashCode()) * 31) + this.group.hashCode()) * 31) + (this.durationMs == null ? 0 : this.durationMs.hashCode());
        }

        public String toString() {
            return "FoldedRun(key=" + this.key + ", firstBlockId=" + this.firstBlockId + ", memberIds=" + this.memberIds + ", group=" + this.group + ", durationMs=" + this.durationMs + ")";
        }

        public FoldedRun(String key, String firstBlockId, List<String> memberIds, Group group, Long durationMs) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(firstBlockId, "firstBlockId");
            Intrinsics.checkNotNullParameter(memberIds, "memberIds");
            Intrinsics.checkNotNullParameter(group, "group");
            this.key = key;
            this.firstBlockId = firstBlockId;
            this.memberIds = memberIds;
            this.group = group;
            this.durationMs = durationMs;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getFirstBlockId() {
            return this.firstBlockId;
        }

        public final List<String> getMemberIds() {
            return this.memberIds;
        }

        public final Group getGroup() {
            return this.group;
        }

        public final Long getDurationMs() {
            return this.durationMs;
        }
    }

    public final List<FoldedRun> foldedRuns(List<AssistantBlock> blocks) {
        Long lValueOf;
        Object element$iv;
        AssistantBlock it;
        List<AssistantBlock> blocks2 = blocks;
        Intrinsics.checkNotNullParameter(blocks2, "blocks");
        int i = 1;
        Iterable $this$map$iv = plan(inputs(blocks), true);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Group g = (Group) item$iv$iv;
            List<AssistantBlock> listSubList = blocks2.subList(g.getRange().getFirst(), g.getRange().getLast() + i);
            List<AssistantBlock> $this$firstOrNull$iv = listSubList;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                lValueOf = null;
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (AssistantBlock) element$iv;
            } while (!Intrinsics.areEqual(it.getKind(), ScriptedToolTurn.STOP_REASON));
            AssistantBlock assistantBlock = (AssistantBlock) element$iv;
            if (assistantBlock == null) {
                assistantBlock = (AssistantBlock) CollectionsKt.first((List) listSubList);
            }
            AssistantBlock firstTool = assistantBlock;
            List<AssistantBlock> $this$filter$iv = listSubList;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                AssistantBlock it3 = (AssistantBlock) element$iv$iv;
                if (Intrinsics.areEqual(it3.getKind(), ScriptedToolTurn.STOP_REASON) && it3.getDurationMs() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv2;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                AssistantBlock it4 = (AssistantBlock) item$iv$iv2;
                destination$iv$iv3.add(Long.valueOf(it4.getDurationMs()));
                $this$map$iv2 = $this$map$iv2;
            }
            List durations = (List) destination$iv$iv3;
            String id = firstTool.getId();
            String id2 = ((AssistantBlock) CollectionsKt.first((List) listSubList)).getId();
            List<AssistantBlock> $this$map$iv3 = listSubList;
            Iterable $this$map$iv4 = $this$map$iv;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                AssistantBlock it5 = (AssistantBlock) item$iv$iv3;
                destination$iv$iv4.add(it5.getId());
            }
            ArrayList arrayList = (List) destination$iv$iv4;
            if (!durations.isEmpty()) {
                lValueOf = Long.valueOf(CollectionsKt.sumOfLong(durations));
            }
            destination$iv$iv.add(new FoldedRun(id, id2, arrayList, g, lValueOf));
            blocks2 = blocks;
            $this$map$iv = $this$map$iv4;
            i = 1;
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0124 A[SYNTHETIC] */
    public final int liveHorizon(List<AssistantBlock> blocks) {
        boolean z;
        boolean ended;
        Collection destination$iv$iv;
        String text;
        AssistantBlock it;
        boolean z2;
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        boolean z3 = false;
        if (blocks.isEmpty()) {
            return 0;
        }
        HashSet separators = new HashSet();
        int start = 0;
        while (start < blocks.size()) {
            int i = start;
            while (i < blocks.size() && !Intrinsics.areEqual(blocks.get(i).getKind(), ScriptedToolTurn.STOP_REASON)) {
                i++;
            }
            while (i < blocks.size() && Intrinsics.areEqual(blocks.get(i).getKind(), ScriptedToolTurn.STOP_REASON)) {
                i++;
            }
            int end = i - 1;
            Iterable iterableSubList = blocks.subList(start, end + 1);
            boolean isLast = i >= blocks.size() ? true : z3;
            Iterable $this$filter$iv = iterableSubList;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                AssistantBlock it2 = (AssistantBlock) element$iv$iv;
                if (Intrinsics.areEqual(it2.getKind(), ScriptedToolTurn.STOP_REASON)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            List tools = (List) destination$iv$iv2;
            if (isLast) {
                if (!tools.isEmpty()) {
                    List $this$none$iv = tools;
                    if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                        z2 = true;
                    } else {
                        Iterator it3 = $this$none$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z2 = true;
                                break;
                            }
                            Object element$iv = it3.next();
                            AssistantBlock it4 = (AssistantBlock) element$iv;
                            List tools2 = tools;
                            if (it4.getToolStatus() == ToolBlockStatus.STREAMING) {
                                z2 = false;
                                break;
                            }
                            tools = tools2;
                        }
                    }
                    if (z2) {
                    }
                    ended = z;
                    if (ended) {
                        Iterable $this$filter$iv2 = iterableSubList;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv2) {
                            it = (AssistantBlock) element$iv$iv2;
                            boolean ended2 = ended;
                            int start2 = start;
                            if (Intrinsics.areEqual(it.getKind(), "text")) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                            ended = ended2;
                            start = start2;
                        }
                        text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.ToolFoldPlanner$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ToolFoldPlanner.liveHorizon$lambda$18((AssistantBlock) obj);
                            }
                        }, 30, null);
                        if (isFoldSeparator(text)) {
                            separators.add(blocks.get(end).getId());
                        }
                    }
                    start = i;
                    z3 = false;
                }
                z = false;
                ended = z;
                if (ended) {
                    Iterable $this$filter$iv3 = iterableSubList;
                    destination$iv$iv = new ArrayList();
                    while (r14.hasNext()) {
                        it = (AssistantBlock) element$iv$iv2;
                        boolean ended3 = ended;
                        int start3 = start;
                        if (Intrinsics.areEqual(it.getKind(), "text")) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                        ended = ended3;
                        start = start3;
                    }
                    text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.ToolFoldPlanner$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ToolFoldPlanner.liveHorizon$lambda$18((AssistantBlock) obj);
                        }
                    }, 30, null);
                    if (isFoldSeparator(text)) {
                        separators.add(blocks.get(end).getId());
                    }
                }
                start = i;
                z3 = false;
            }
            z = true;
            ended = z;
            if (ended) {
                Iterable $this$filter$iv4 = iterableSubList;
                destination$iv$iv = new ArrayList();
                while (r14.hasNext()) {
                    it = (AssistantBlock) element$iv$iv2;
                    boolean ended4 = ended;
                    int start4 = start;
                    if (Intrinsics.areEqual(it.getKind(), "text")) {
                        destination$iv$iv.add(element$iv$iv2);
                    }
                    ended = ended4;
                    start = start4;
                }
                text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.ToolFoldPlanner$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ToolFoldPlanner.liveHorizon$lambda$18((AssistantBlock) obj);
                    }
                }, 30, null);
                if (isFoldSeparator(text)) {
                    separators.add(blocks.get(end).getId());
                }
            }
            start = i;
            z3 = false;
        }
        List<AssistantBlock> $this$map$iv = blocks;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AssistantBlock it5 = (AssistantBlock) item$iv$iv;
            destination$iv$iv3.add(it5.getId());
        }
        return foldHorizon((List) destination$iv$iv3, separators);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence liveHorizon$lambda$18(AssistantBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContent();
    }

    public final List<FoldedRun> foldedRuns(ChatMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List<AssistantBlock> toolBlocks = message.getToolBlocks();
        if (toolBlocks.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int horizon = message.isStreaming() ? liveHorizon(toolBlocks) : toolBlocks.size();
        if (horizon <= 0) {
            return CollectionsKt.emptyList();
        }
        return foldedRuns(horizon >= toolBlocks.size() ? toolBlocks : toolBlocks.subList(0, horizon));
    }
}
