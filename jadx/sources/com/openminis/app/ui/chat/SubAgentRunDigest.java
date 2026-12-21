package com.openminis.app.ui.chat;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0081\b\u0018\u0000 32\u00020\u0001:\u0003123BA\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010&\u001a\u00020\u0006J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010,\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010-\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0006HÖ\u0001J\t\u00100\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0019\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b!\u0010 R#\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060#0\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u000f¨\u00064"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunDigest;", "", "calls", "", "Lcom/openminis/app/ui/chat/SubAgentRunDigest$Call;", "turns", "", "tokensIn", "", "tokensOut", "latestText", "", "<init>", "(Ljava/util/List;IJJLjava/lang/String;)V", "getCalls", "()Ljava/util/List;", "getTurns", "()I", "getTokensIn", "()J", "getTokensOut", "getLatestText", "()Ljava/lang/String;", "total", "getTotal", "okCount", "getOkCount", "failedCount", "getFailedCount", "hasTokens", "", "getHasTokens", "()Z", "isEmpty", "byTool", "Lkotlin/Pair;", "getByTool", "recent", "limit", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "CallState", "Call", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentRunDigest {
    private final List<Call> calls;
    private final String latestText;
    private final long tokensIn;
    private final long tokensOut;
    private final int turns;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SubAgentRunDigest() {
        this(null, 0, 0L, 0L, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubAgentRunDigest copy$default(SubAgentRunDigest subAgentRunDigest, List list, int i, long j, long j2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = subAgentRunDigest.calls;
        }
        if ((i2 & 2) != 0) {
            i = subAgentRunDigest.turns;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = subAgentRunDigest.tokensIn;
        }
        long j3 = j;
        if ((i2 & 8) != 0) {
            j2 = subAgentRunDigest.tokensOut;
        }
        long j4 = j2;
        if ((i2 & 16) != 0) {
            str = subAgentRunDigest.latestText;
        }
        return subAgentRunDigest.copy(list, i3, j3, j4, str);
    }

    public final List<Call> component1() {
        return this.calls;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTurns() {
        return this.turns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTokensIn() {
        return this.tokensIn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTokensOut() {
        return this.tokensOut;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLatestText() {
        return this.latestText;
    }

    public final SubAgentRunDigest copy(List<Call> calls, int turns, long tokensIn, long tokensOut, String latestText) {
        Intrinsics.checkNotNullParameter(calls, "calls");
        return new SubAgentRunDigest(calls, turns, tokensIn, tokensOut, latestText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentRunDigest)) {
            return false;
        }
        SubAgentRunDigest subAgentRunDigest = (SubAgentRunDigest) other;
        return Intrinsics.areEqual(this.calls, subAgentRunDigest.calls) && this.turns == subAgentRunDigest.turns && this.tokensIn == subAgentRunDigest.tokensIn && this.tokensOut == subAgentRunDigest.tokensOut && Intrinsics.areEqual(this.latestText, subAgentRunDigest.latestText);
    }

    public int hashCode() {
        return (((((((this.calls.hashCode() * 31) + Integer.hashCode(this.turns)) * 31) + Long.hashCode(this.tokensIn)) * 31) + Long.hashCode(this.tokensOut)) * 31) + (this.latestText == null ? 0 : this.latestText.hashCode());
    }

    public String toString() {
        return "SubAgentRunDigest(calls=" + this.calls + ", turns=" + this.turns + ", tokensIn=" + this.tokensIn + ", tokensOut=" + this.tokensOut + ", latestText=" + this.latestText + ")";
    }

    public SubAgentRunDigest(List<Call> calls, int turns, long tokensIn, long tokensOut, String latestText) {
        Intrinsics.checkNotNullParameter(calls, "calls");
        this.calls = calls;
        this.turns = turns;
        this.tokensIn = tokensIn;
        this.tokensOut = tokensOut;
        this.latestText = latestText;
    }

    public /* synthetic */ SubAgentRunDigest(List list, int i, long j, long j2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0L : j, (i2 & 8) == 0 ? j2 : 0L, (i2 & 16) != 0 ? null : str);
    }

    public final List<Call> getCalls() {
        return this.calls;
    }

    public final int getTurns() {
        return this.turns;
    }

    public final long getTokensIn() {
        return this.tokensIn;
    }

    public final long getTokensOut() {
        return this.tokensOut;
    }

    public final String getLatestText() {
        return this.latestText;
    }

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunDigest$CallState;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "OK", "FAILED", "CANCELLED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CallState {
        RUNNING,
        OK,
        FAILED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CallState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunDigest$Call;", "", "id", "", "tool", ChatSearchUnits.TITLE, "state", "Lcom/openminis/app/ui/chat/SubAgentRunDigest$CallState;", "durationMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/chat/SubAgentRunDigest$CallState;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getTool", "getTitle", "getState", "()Lcom/openminis/app/ui/chat/SubAgentRunDigest$CallState;", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/chat/SubAgentRunDigest$CallState;Ljava/lang/Long;)Lcom/openminis/app/ui/chat/SubAgentRunDigest$Call;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Call {
        public static final int $stable = 0;
        private final Long durationMs;
        private final String id;
        private final CallState state;
        private final String title;
        private final String tool;

        public static /* synthetic */ Call copy$default(Call call, String str, String str2, String str3, CallState callState, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = call.id;
            }
            if ((i & 2) != 0) {
                str2 = call.tool;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = call.title;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                callState = call.state;
            }
            CallState callState2 = callState;
            if ((i & 16) != 0) {
                l = call.durationMs;
            }
            return call.copy(str, str4, str5, callState2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CallState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getDurationMs() {
            return this.durationMs;
        }

        public final Call copy(String id, String tool, String title, CallState state, Long durationMs) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Call(id, tool, title, state, durationMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Call)) {
                return false;
            }
            Call call = (Call) other;
            return Intrinsics.areEqual(this.id, call.id) && Intrinsics.areEqual(this.tool, call.tool) && Intrinsics.areEqual(this.title, call.title) && this.state == call.state && Intrinsics.areEqual(this.durationMs, call.durationMs);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.tool.hashCode()) * 31) + this.title.hashCode()) * 31) + this.state.hashCode()) * 31) + (this.durationMs == null ? 0 : this.durationMs.hashCode());
        }

        public String toString() {
            return "Call(id=" + this.id + ", tool=" + this.tool + ", title=" + this.title + ", state=" + this.state + ", durationMs=" + this.durationMs + ")";
        }

        public Call(String id, String tool, String title, CallState state, Long durationMs) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(state, "state");
            this.id = id;
            this.tool = tool;
            this.title = title;
            this.state = state;
            this.durationMs = durationMs;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getTitle() {
            return this.title;
        }

        public final CallState getState() {
            return this.state;
        }

        public final Long getDurationMs() {
            return this.durationMs;
        }
    }

    public final int getTotal() {
        return this.calls.size();
    }

    public final int getOkCount() {
        Iterable $this$count$iv = this.calls;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            Call it = (Call) element$iv;
            if ((it.getState() == CallState.OK) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final int getFailedCount() {
        Iterable $this$count$iv = this.calls;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            Call it = (Call) element$iv;
            if ((it.getState() == CallState.FAILED) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final boolean getHasTokens() {
        return this.tokensIn > 0 || this.tokensOut > 0;
    }

    public final boolean isEmpty() {
        return this.calls.isEmpty() && this.turns == 0 && !getHasTokens() && this.latestText == null;
    }

    public final List<Pair<String, Integer>> getByTool() {
        LinkedHashMap counts = new LinkedHashMap();
        for (Call c : this.calls) {
            LinkedHashMap linkedHashMap = counts;
            String tool = c.getTool();
            Integer num = (Integer) counts.get(c.getTool());
            linkedHashMap.put(tool, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        Iterable iterableEntrySet = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$map$iv = iterableEntrySet;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.getKey(), it.getValue()));
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.ui.chat.SubAgentRunDigest$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t2;
                Integer num2 = (Integer) it2.getSecond();
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(num2, (Integer) it3.getSecond());
            }
        });
    }

    public final List<Call> recent(int limit) {
        return CollectionsKt.asReversed(CollectionsKt.takeLast(this.calls, Math.max(0, limit)));
    }

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J2\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunDigest$Companion;", "", "<init>", "()V", "compact", "", "n", "", "durationLabel", "ms", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/ui/chat/SubAgentRunDigest;", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "turns", "", "tokensIn", "tokensOut", "callTitle", "b", "Lcom/openminis/app/ui/chat/AssistantBlock;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: SubAgentRunDetail.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ToolBlockStatus.values().length];
                try {
                    iArr[ToolBlockStatus.STREAMING.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ToolBlockStatus.PENDING.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ToolBlockStatus.RUNNING.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ToolBlockStatus.SUCCESS.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ToolBlockStatus.FAILED.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[ToolBlockStatus.CANCELLED.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String compact(long n) {
            if (n < 1000) {
                return String.valueOf(n);
            }
            if (n < 10000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(n / 1000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            if (n < 1000000) {
                return Math.round(n / 1000.0d) + "k";
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1fM", Arrays.copyOf(new Object[]{Double.valueOf(n / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final String durationLabel(long ms) {
            if (ms < 0) {
                return "0s";
            }
            if (ms < 10000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(ms / 1000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            long s = Math.round(ms / 1000.0d);
            if (s < 60) {
                return s + "s";
            }
            if (s >= 3600) {
                long j = 3600;
                return (s / j) + "h " + ((s % j) / ((long) 60)) + "m";
            }
            long j2 = 60;
            long j3 = s / j2;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{Long.valueOf(s % j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return j3 + "m " + str2 + "s";
        }

        public final SubAgentRunDigest from(List<ChatMessage> messages, int turns, long tokensIn, long tokensOut) {
            ToolBlockStatus status;
            CallState state;
            Intrinsics.checkNotNullParameter(messages, "messages");
            List calls = new ArrayList();
            Iterator<ChatMessage> it = messages.iterator();
            String str = null;
            while (it.hasNext()) {
                ChatMessage m = it.next();
                if (Intrinsics.areEqual(m.getRole(), "assistant")) {
                    boolean sawTextBlock = false;
                    Iterator<AssistantBlock> it2 = m.getToolBlocks().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            Iterator<ChatMessage> it3 = it;
                            if (!sawTextBlock) {
                                String it4 = StringsKt.trim((CharSequence) m.getContent()).toString();
                                String it5 = it4.length() > 0 ? it4 : null;
                                if (it5 != null) {
                                    str = it5;
                                    it = it3;
                                    break;
                                }
                            }
                            it = it3;
                            break;
                        }
                        AssistantBlock b = it2.next();
                        if (Intrinsics.areEqual(b.getKind(), "text")) {
                            sawTextBlock = true;
                            String it6 = StringsKt.trim((CharSequence) b.getContent()).toString();
                            String it7 = it6.length() > 0 ? it6 : null;
                            if (it7 != null) {
                                str = it7;
                            }
                        } else {
                            if (Intrinsics.areEqual(b.getKind(), ScriptedToolTurn.STOP_REASON) && (status = b.getToolStatus()) != null) {
                                switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                                    case 1:
                                    case 2:
                                    case 3:
                                        state = CallState.RUNNING;
                                        break;
                                    case 4:
                                        state = CallState.OK;
                                        break;
                                    case 5:
                                    case 6:
                                        state = CallState.FAILED;
                                        break;
                                    case 7:
                                        state = CallState.CANCELLED;
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                calls.add(new Call(b.getId(), b.getToolName(), callTitle(b), state, (state == CallState.RUNNING || b.getDurationMs() <= 0) ? null : Long.valueOf(b.getDurationMs())));
                            }
                            it = it;
                        }
                    }
                }
            }
            return new SubAgentRunDigest(calls, turns, tokensIn, tokensOut, str);
        }

        public final String callTitle(AssistantBlock b) {
            Object objM13175constructorimpl;
            String it;
            Intrinsics.checkNotNullParameter(b, "b");
            String str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(b.getToolTitle()));
            if (str != null && (it = StringsKt.trim((CharSequence) str).toString()) != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it != null) {
                    return it;
                }
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(b.getToolArgs()));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject o = (JSONObject) objM13175constructorimpl;
            if (o == null) {
                return "";
            }
            for (String key : CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.COMMAND_TOOL, "path", "file_path", ImagesContract.URL, SearchIntents.EXTRA_QUERY, "pattern"})) {
                String strOptString = o.optString(key, "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String str2 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(strOptString));
                String v = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
                if (v == null) {
                    v = "";
                }
                if (v.length() > 0) {
                    return v;
                }
            }
            return "";
        }
    }
}
