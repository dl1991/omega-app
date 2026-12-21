package com.omegabot.core;

import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.service.ToolOutcome;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.tools.FileWriteTool;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaActivityFeed.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\r¨\u0006&"}, d2 = {"Lcom/omegabot/core/OmegaActivityFeed;", "", "<init>", "()V", "MAX", "", "_steps", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/omegabot/core/OmegaActivityFeed$Step;", "steps", "Lkotlinx/coroutines/flow/StateFlow;", "getSteps", "()Lkotlinx/coroutines/flow/StateFlow;", "started", "", "seq", "", RootControl.KEY_START, "", "onEvent", "sid", "", "tool", ChatSearchUnits.TITLE, "outcome", "Lcom/openminis/app/service/ToolOutcome;", "closeAll", "state", "Lcom/omegabot/core/OmegaActivityFeed$State;", "clear", "_demo", "demo", "getDemo", "setDemo", "on", "State", "Step", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaActivityFeed {
    private static final int MAX = 40;
    private static long seq;
    private static volatile boolean started;
    public static final OmegaActivityFeed INSTANCE = new OmegaActivityFeed();
    private static final MutableStateFlow<List<Step>> _steps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<Step>> steps = FlowKt.asStateFlow(_steps);
    private static final MutableStateFlow<Boolean> _demo = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> demo = FlowKt.asStateFlow(_demo);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OmegaActivityFeed.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToolOutcome.values().length];
            try {
                iArr[ToolOutcome.Error.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolOutcome.Timeout.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolOutcome.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: OmegaActivityFeed.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/core/OmegaActivityFeed$State;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "OK", "FAILED", "CANCELLED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        RUNNING,
        OK,
        FAILED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    private OmegaActivityFeed() {
    }

    /* JADX INFO: compiled from: OmegaActivityFeed.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010 \u001a\u00020\u000bHÆ\u0003JZ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/omegabot/core/OmegaActivityFeed$Step;", "", "id", "", "sessionId", "", "tool", ChatSearchUnits.TITLE, "startedAt", "endedAt", "state", "Lcom/omegabot/core/OmegaActivityFeed$State;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/omegabot/core/OmegaActivityFeed$State;)V", "getId", "()J", "getSessionId", "()Ljava/lang/String;", "getTool", "getTitle", "getStartedAt", "getEndedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getState", "()Lcom/omegabot/core/OmegaActivityFeed$State;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/omegabot/core/OmegaActivityFeed$State;)Lcom/omegabot/core/OmegaActivityFeed$Step;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        public static final int $stable = 0;
        private final Long endedAt;
        private final long id;
        private final String sessionId;
        private final long startedAt;
        private final State state;
        private final String title;
        private final String tool;

        public static /* synthetic */ Step copy$default(Step step, long j, String str, String str2, String str3, long j2, Long l, State state, int i, Object obj) {
            return step.copy((i & 1) != 0 ? step.id : j, (i & 2) != 0 ? step.sessionId : str, (i & 4) != 0 ? step.tool : str2, (i & 8) != 0 ? step.title : str3, (i & 16) != 0 ? step.startedAt : j2, (i & 32) != 0 ? step.endedAt : l, (i & 64) != 0 ? step.state : state);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getEndedAt() {
            return this.endedAt;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final State getState() {
            return this.state;
        }

        public final Step copy(long id, String sessionId, String tool, String title, long startedAt, Long endedAt, State state) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Step(id, sessionId, tool, title, startedAt, endedAt, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return this.id == step.id && Intrinsics.areEqual(this.sessionId, step.sessionId) && Intrinsics.areEqual(this.tool, step.tool) && Intrinsics.areEqual(this.title, step.title) && this.startedAt == step.startedAt && Intrinsics.areEqual(this.endedAt, step.endedAt) && this.state == step.state;
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.id) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + this.tool.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Long.hashCode(this.startedAt)) * 31) + (this.endedAt != null ? this.endedAt.hashCode() : 0)) * 31) + this.state.hashCode();
        }

        public String toString() {
            return "Step(id=" + this.id + ", sessionId=" + this.sessionId + ", tool=" + this.tool + ", title=" + this.title + ", startedAt=" + this.startedAt + ", endedAt=" + this.endedAt + ", state=" + this.state + ")";
        }

        public Step(long id, String sessionId, String tool, String title, long startedAt, Long endedAt, State state) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(state, "state");
            this.id = id;
            this.sessionId = sessionId;
            this.tool = tool;
            this.title = title;
            this.startedAt = startedAt;
            this.endedAt = endedAt;
            this.state = state;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Step(long j, String str, String str2, String str3, long j2, Long l, State state, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Long l2;
            State state2;
            if ((i & 32) == 0) {
                l2 = l;
            } else {
                l2 = null;
            }
            if ((i & 64) == 0) {
                state2 = state;
            } else {
                state2 = State.RUNNING;
            }
            this(j, str, str2, str3, j2, l2, state2);
        }

        public final long getId() {
            return this.id;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getTitle() {
            return this.title;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }

        public final Long getEndedAt() {
            return this.endedAt;
        }

        public final State getState() {
            return this.state;
        }
    }

    public final StateFlow<List<Step>> getSteps() {
        return steps;
    }

    public final void start() {
        if (started) {
            return;
        }
        started = true;
        SessionActivityTracker.INSTANCE.setToolEventListener(new Function4() { // from class: com.omegabot.core.OmegaActivityFeed$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return OmegaActivityFeed.start$lambda$0((String) obj, (String) obj2, (String) obj3, (ToolOutcome) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(String sid, String tool, String title, ToolOutcome outcome) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        INSTANCE.onEvent(sid, tool, title, outcome);
        return Unit.INSTANCE;
    }

    private final synchronized void onEvent(String sid, String tool, String title, ToolOutcome outcome) {
        List<Step> list;
        int iNextIndex;
        State st;
        List<Step> listTakeLast;
        long now = System.currentTimeMillis();
        MutableStateFlow<List<Step>> mutableStateFlow = _steps;
        do {
            List<Step> value = mutableStateFlow.getValue();
            List<Step> list2 = value;
            if (outcome == null) {
                Step last = (Step) CollectionsKt.lastOrNull((List) list2);
                if (last != null && last.getState() == State.RUNNING && Intrinsics.areEqual(last.getTool(), tool)) {
                    if (Intrinsics.areEqual(last.getSessionId(), sid) && (title == 0 || Intrinsics.areEqual(last.getTitle(), title))) {
                        list = value;
                        listTakeLast = list2;
                    }
                }
                seq++;
                list = value;
                listTakeLast = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends Step>) list2, new Step(seq, sid, tool, title, now, null, null, 96, null)), 40);
            } else {
                list = value;
                ListIterator<Step> listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Step it = listIterator.previous();
                        if (it.getState() == State.RUNNING && Intrinsics.areEqual(it.getTool(), tool)) {
                            iNextIndex = listIterator.nextIndex();
                        }
                    } else {
                        iNextIndex = -1;
                    }
                }
                int idx = iNextIndex;
                switch (WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()]) {
                    case 1:
                    case 2:
                        st = State.FAILED;
                        break;
                    case 3:
                        st = State.CANCELLED;
                        break;
                    default:
                        st = State.OK;
                        break;
                }
                if (idx >= 0) {
                    List<Step> mutableList = CollectionsKt.toMutableList((Collection) list2);
                    mutableList.set(idx, Step.copy$default(mutableList.get(idx), 0L, null, null, null, 0L, Long.valueOf(now), st, 31, null));
                    listTakeLast = mutableList;
                } else {
                    listTakeLast = list2;
                }
            }
        } while (!mutableStateFlow.compareAndSet(list, listTakeLast));
    }

    public static /* synthetic */ void closeAll$default(OmegaActivityFeed omegaActivityFeed, State state, int i, Object obj) {
        if ((i & 1) != 0) {
            state = State.CANCELLED;
        }
        omegaActivityFeed.closeAll(state);
    }

    public final void closeAll(State state) {
        List<Step> value;
        Collection destination$iv$iv;
        Intrinsics.checkNotNullParameter(state, "state");
        long now = System.currentTimeMillis();
        MutableStateFlow<List<Step>> mutableStateFlow = _steps;
        do {
            value = mutableStateFlow.getValue();
            List<Step> $this$map$iv = value;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Step it = (Step) item$iv$iv;
                Collection destination$iv$iv2 = destination$iv$iv;
                destination$iv$iv2.add(it.getState() == State.RUNNING ? Step.copy$default(it, 0L, null, null, null, 0L, Long.valueOf(now), state, 31, null) : it);
                destination$iv$iv = destination$iv$iv2;
                value = value;
                $this$map$iv = $this$map$iv;
            }
        } while (!mutableStateFlow.compareAndSet(value, (List) destination$iv$iv));
    }

    public final void clear() {
        _steps.setValue(CollectionsKt.emptyList());
    }

    public final StateFlow<Boolean> getDemo() {
        return demo;
    }

    public final void setDemo(boolean on) {
        _demo.setValue(Boolean.valueOf(on));
        if (on) {
            long now = System.currentTimeMillis();
            MutableStateFlow<List<Step>> mutableStateFlow = _steps;
            seq++;
            seq++;
            seq++;
            seq++;
            mutableStateFlow.setValue(CollectionsKt.listOf((Object[]) new Step[]{new Step(seq, null, "web_search", "搜索 杭州 明天 天气", now - ((long) 42000), Long.valueOf(now - ((long) 37000)), State.OK), new Step(seq, null, BrowserUseTool.NAME, "打开 天气网 页面", now - ((long) 36000), Long.valueOf(now - ((long) 20000)), State.OK), new Step(seq, null, FileWriteTool.NAME, null, now - ((long) 19000), Long.valueOf(now - ((long) 18000)), State.FAILED), new Step(seq, null, PrefilledToolCall.SHELL_TOOL, "python3 summarize.py", now - ((long) 12000), null, null, 96, null)}));
        }
    }
}
