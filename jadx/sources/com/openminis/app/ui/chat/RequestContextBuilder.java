package com.openminis.app.ui.chat;

import android.util.Log;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.data.BPETokenizer;
import com.openminis.app.data.ContextSizeMeter;
import com.openminis.app.data.PayloadSizeAudit;
import com.openminis.app.data.db.CompactMarkerEntity;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.provider.ToolPairing;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001:\u000bABCDEFGHIJKB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0010\u0012\u0004\u0012\u00020\u00110\u000fJ,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J>\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u000fJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fJ5\u0010!\u001a\u0004\u0018\u00010\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0002\u0010'J8\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u001f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0014J4\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0016J2\u0010-\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050/H\u0002J,\u00101\u001a\u0002022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u00020\u001fJ:\u00106\u001a\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010:\u001a\u00020\u00052\u000e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001aJ<\u0010<\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u000e\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001a2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder;", "", "<init>", "()V", "TAG", "", "isRealUserText", "", "msg", "Lcom/openminis/app/data/model/LLMMessage;", "build", "Lcom/openminis/app/ui/chat/RequestContextBuilder$RequestContext;", "input", "Lcom/openminis/app/ui/chat/RequestContextBuilder$Input;", "onOutbound", "Lkotlin/Function1;", "", "", "outbound", "compactionTrace", "Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionTrace;", "orphanTrace", "Lcom/openminis/app/ui/chat/RequestContextBuilder$OrphanTrace;", "applyRequestBudget", "messages", "resolveAttachmentsRoot", "Lkotlin/Function0;", "Ljava/io/File;", "onPlan", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "base64Size", "", "rawBytes", "simulatedSummaryGain", "history", "current", "Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;", "keepRecentUserTurns", "summaryTokens", "(Ljava/util/List;Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;II)Ljava/lang/Integer;", "compacted", "compaction", "trace", "dropOrphanedToolParts", "sessionId", "orphanRoleSummary", "orphanedResults", "", "orphanedUses", "walkBackUserTurnsBounded", "Lcom/openminis/app/ui/chat/RequestContextBuilder$WalkBackResult;", "anchorIdx", "maxUserTextTurns", "maxMessages", "trimWarmUpToFit", "Lcom/openminis/app/ui/chat/WarmUpTrim;", "warmUp", "rest", "summaryText", "warmUpBudget", "auditOutgoingPayload", "contextWindowTokens", "findings", "", "Lcom/openminis/app/ui/chat/RequestContextBuilder$PayloadFinding;", "Compaction", "Input", "CompactionMode", "WarmUpDecision", "CompactionTrace", "OrphanTrace", "PayloadFinding", "Diagnostics", "RequestContext", "Quad", "WalkBackResult", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class RequestContextBuilder {
    public static final int $stable = 0;
    public static final RequestContextBuilder INSTANCE = new RequestContextBuilder();
    private static final String TAG = "ChatViewModel";

    private RequestContextBuilder() {
    }

    public final boolean isRealUserText(LLMMessage msg) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getRole() != LLMMessage.Role.USER) {
            return false;
        }
        Iterable $this$any$iv = msg.getContentParts();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    AgentContentPart it2 = (AgentContentPart) element$iv;
                    if (it2 instanceof AgentContentPart.ToolResult) {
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
        if (z) {
            return false;
        }
        String content = msg.getContent();
        if (StringsKt.isBlank(content)) {
            Iterable $this$filterIsInstance$iv = msg.getContentParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof AgentContentPart.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            content = CollectionsKt.joinToString$default((List) destination$iv$iv, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return RequestContextBuilder.isRealUserText$lambda$2$lambda$1((AgentContentPart.Text) obj);
                }
            }, 30, (Object) null);
        }
        String text = StringsKt.trim(content).toString();
        return ((text.length() == 0) || StringsKt.startsWith$default(text, "<system-reminder>", false, 2, (Object) null) || StringsKt.startsWith$default(text, "<agent_callback", false, 2, (Object) null)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence isRealUserText$lambda$2$lambda$1(AgentContentPart.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008e\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012%\b\u0002\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007\u00128\b\u0002\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010 \u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007HÆ\u0003J9\u0010!\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011HÆ\u0003J\u0094\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052%\b\u0002\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000728\b\u0002\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R.\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019RA\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;", "", "summary", "", "marker", "Lcom/openminis/app/data/db/CompactMarkerEntity;", "cachedWarmUpDrop", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "markerId", "", "recordWarmUpDrop", "Lkotlin/Function2;", "drop", "", "warmUpBudget", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/db/CompactMarkerEntity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "getSummary", "()Ljava/lang/String;", "getMarker", "()Lcom/openminis/app/data/db/CompactMarkerEntity;", "getCachedWarmUpDrop", "()Lkotlin/jvm/functions/Function1;", "getRecordWarmUpDrop", "()Lkotlin/jvm/functions/Function2;", "getWarmUpBudget", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Compaction {
        public static final int $stable = 0;
        private final Function1<String, Integer> cachedWarmUpDrop;
        private final CompactMarkerEntity marker;
        private final Function2<String, Integer, Unit> recordWarmUpDrop;
        private final String summary;
        private final Function0<Integer> warmUpBudget;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Compaction copy$default(Compaction compaction, String str, CompactMarkerEntity compactMarkerEntity, Function1 function1, Function2 function2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = compaction.summary;
            }
            if ((i & 2) != 0) {
                compactMarkerEntity = compaction.marker;
            }
            CompactMarkerEntity compactMarkerEntity2 = compactMarkerEntity;
            if ((i & 4) != 0) {
                function1 = compaction.cachedWarmUpDrop;
            }
            Function1 function3 = function1;
            if ((i & 8) != 0) {
                function2 = compaction.recordWarmUpDrop;
            }
            Function2 function4 = function2;
            if ((i & 16) != 0) {
                function0 = compaction.warmUpBudget;
            }
            return compaction.copy(str, compactMarkerEntity2, function3, function4, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CompactMarkerEntity getMarker() {
            return this.marker;
        }

        public final Function1<String, Integer> component3() {
            return this.cachedWarmUpDrop;
        }

        public final Function2<String, Integer, Unit> component4() {
            return this.recordWarmUpDrop;
        }

        public final Function0<Integer> component5() {
            return this.warmUpBudget;
        }

        public final Compaction copy(String summary, CompactMarkerEntity marker, Function1<? super String, Integer> cachedWarmUpDrop, Function2<? super String, ? super Integer, Unit> recordWarmUpDrop, Function0<Integer> warmUpBudget) {
            Intrinsics.checkNotNullParameter(cachedWarmUpDrop, "cachedWarmUpDrop");
            Intrinsics.checkNotNullParameter(recordWarmUpDrop, "recordWarmUpDrop");
            Intrinsics.checkNotNullParameter(warmUpBudget, "warmUpBudget");
            return new Compaction(summary, marker, cachedWarmUpDrop, recordWarmUpDrop, warmUpBudget);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Compaction)) {
                return false;
            }
            Compaction compaction = (Compaction) other;
            return Intrinsics.areEqual(this.summary, compaction.summary) && Intrinsics.areEqual(this.marker, compaction.marker) && Intrinsics.areEqual(this.cachedWarmUpDrop, compaction.cachedWarmUpDrop) && Intrinsics.areEqual(this.recordWarmUpDrop, compaction.recordWarmUpDrop) && Intrinsics.areEqual(this.warmUpBudget, compaction.warmUpBudget);
        }

        public int hashCode() {
            return ((((((((this.summary == null ? 0 : this.summary.hashCode()) * 31) + (this.marker != null ? this.marker.hashCode() : 0)) * 31) + this.cachedWarmUpDrop.hashCode()) * 31) + this.recordWarmUpDrop.hashCode()) * 31) + this.warmUpBudget.hashCode();
        }

        public String toString() {
            return "Compaction(summary=" + this.summary + ", marker=" + this.marker + ", cachedWarmUpDrop=" + this.cachedWarmUpDrop + ", recordWarmUpDrop=" + this.recordWarmUpDrop + ", warmUpBudget=" + this.warmUpBudget + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Compaction(String summary, CompactMarkerEntity marker, Function1<? super String, Integer> function1, Function2<? super String, ? super Integer, Unit> function2, Function0<Integer> function0) {
            Intrinsics.checkNotNullParameter(function1, "cachedWarmUpDrop");
            Intrinsics.checkNotNullParameter(function2, "recordWarmUpDrop");
            Intrinsics.checkNotNullParameter(function0, "warmUpBudget");
            this.summary = summary;
            this.marker = marker;
            this.cachedWarmUpDrop = function1;
            this.recordWarmUpDrop = function2;
            this.warmUpBudget = function0;
        }

        public /* synthetic */ Compaction(String str, CompactMarkerEntity compactMarkerEntity, Function1 function1, Function2 function2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, compactMarkerEntity, (i & 4) != 0 ? new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder.Compaction.1
                public final Void invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            } : function1, (i & 8) != 0 ? new Function2() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$Compaction$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return RequestContextBuilder.Compaction._init_$lambda$0((String) obj, ((Integer) obj2).intValue());
                }
            } : function2, (i & 16) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.RequestContextBuilder.Compaction.3
                public final Void invoke() {
                    return null;
                }
            } : function0);
        }

        public final String getSummary() {
            return this.summary;
        }

        public final CompactMarkerEntity getMarker() {
            return this.marker;
        }

        public final Function1<String, Integer> getCachedWarmUpDrop() {
            return this.cachedWarmUpDrop;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            return Unit.INSTANCE;
        }

        public final Function2<String, Integer, Unit> getRecordWarmUpDrop() {
            return this.recordWarmUpDrop;
        }

        public final Function0<Integer> getWarmUpBudget() {
            return this.warmUpBudget;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u0012 \b\u0002\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\nHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nHÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010HÆ\u0003J!\u0010*\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0010HÆ\u0003J\u009b\u0001\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102 \b\u0002\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\bHÖ\u0001J\t\u00100\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R)\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00061"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$Input;", "", "history", "", "Lcom/openminis/app/data/model/LLMMessage;", "compaction", "Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;", "keepRecentUserTurns", "", "sessionId", "Lkotlin/Function0;", "", "contextWindowTokens", "resolveAttachmentsRoot", "Ljava/io/File;", "onRequestBudget", "Lkotlin/Function1;", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "", "trim", "<init>", "(Ljava/util/List;Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getHistory", "()Ljava/util/List;", "getCompaction", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$Compaction;", "getKeepRecentUserTurns", "()I", "getSessionId", "()Lkotlin/jvm/functions/Function0;", "getContextWindowTokens", "getResolveAttachmentsRoot", "getOnRequestBudget", "()Lkotlin/jvm/functions/Function1;", "getTrim", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final Compaction compaction;
        private final Function0<Integer> contextWindowTokens;
        private final List<LLMMessage> history;
        private final int keepRecentUserTurns;
        private final Function1<ImageBudget.RequestBudgetPlan, Unit> onRequestBudget;
        private final Function0<File> resolveAttachmentsRoot;
        private final Function0<String> sessionId;
        private final Function1<List<LLMMessage>, List<LLMMessage>> trim;

        public final List<LLMMessage> component1() {
            return this.history;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Compaction getCompaction() {
            return this.compaction;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getKeepRecentUserTurns() {
            return this.keepRecentUserTurns;
        }

        public final Function0<String> component4() {
            return this.sessionId;
        }

        public final Function0<Integer> component5() {
            return this.contextWindowTokens;
        }

        public final Function0<File> component6() {
            return this.resolveAttachmentsRoot;
        }

        public final Function1<ImageBudget.RequestBudgetPlan, Unit> component7() {
            return this.onRequestBudget;
        }

        public final Function1<List<LLMMessage>, List<LLMMessage>> component8() {
            return this.trim;
        }

        public final Input copy(List<LLMMessage> history, Compaction compaction, int keepRecentUserTurns, Function0<String> sessionId, Function0<Integer> contextWindowTokens, Function0<? extends File> resolveAttachmentsRoot, Function1<? super ImageBudget.RequestBudgetPlan, Unit> onRequestBudget, Function1<? super List<LLMMessage>, ? extends List<LLMMessage>> trim) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(contextWindowTokens, "contextWindowTokens");
            Intrinsics.checkNotNullParameter(resolveAttachmentsRoot, "resolveAttachmentsRoot");
            Intrinsics.checkNotNullParameter(onRequestBudget, "onRequestBudget");
            Intrinsics.checkNotNullParameter(trim, "trim");
            return new Input(history, compaction, keepRecentUserTurns, sessionId, contextWindowTokens, resolveAttachmentsRoot, onRequestBudget, trim);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.history, input.history) && Intrinsics.areEqual(this.compaction, input.compaction) && this.keepRecentUserTurns == input.keepRecentUserTurns && Intrinsics.areEqual(this.sessionId, input.sessionId) && Intrinsics.areEqual(this.contextWindowTokens, input.contextWindowTokens) && Intrinsics.areEqual(this.resolveAttachmentsRoot, input.resolveAttachmentsRoot) && Intrinsics.areEqual(this.onRequestBudget, input.onRequestBudget) && Intrinsics.areEqual(this.trim, input.trim);
        }

        public int hashCode() {
            return (((((((((((((this.history.hashCode() * 31) + (this.compaction == null ? 0 : this.compaction.hashCode())) * 31) + Integer.hashCode(this.keepRecentUserTurns)) * 31) + this.sessionId.hashCode()) * 31) + this.contextWindowTokens.hashCode()) * 31) + this.resolveAttachmentsRoot.hashCode()) * 31) + this.onRequestBudget.hashCode()) * 31) + this.trim.hashCode();
        }

        public String toString() {
            return "Input(history=" + this.history + ", compaction=" + this.compaction + ", keepRecentUserTurns=" + this.keepRecentUserTurns + ", sessionId=" + this.sessionId + ", contextWindowTokens=" + this.contextWindowTokens + ", resolveAttachmentsRoot=" + this.resolveAttachmentsRoot + ", onRequestBudget=" + this.onRequestBudget + ", trim=" + this.trim + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Input(List<LLMMessage> list, Compaction compaction, int keepRecentUserTurns, Function0<String> function0, Function0<Integer> function1, Function0<? extends File> function2, Function1<? super ImageBudget.RequestBudgetPlan, Unit> function3, Function1<? super List<LLMMessage>, ? extends List<LLMMessage>> function4) {
            Intrinsics.checkNotNullParameter(list, "history");
            Intrinsics.checkNotNullParameter(function0, "sessionId");
            Intrinsics.checkNotNullParameter(function1, "contextWindowTokens");
            Intrinsics.checkNotNullParameter(function2, "resolveAttachmentsRoot");
            Intrinsics.checkNotNullParameter(function3, "onRequestBudget");
            Intrinsics.checkNotNullParameter(function4, "trim");
            this.history = list;
            this.compaction = compaction;
            this.keepRecentUserTurns = keepRecentUserTurns;
            this.sessionId = function0;
            this.contextWindowTokens = function1;
            this.resolveAttachmentsRoot = function2;
            this.onRequestBudget = function3;
            this.trim = function4;
        }

        public /* synthetic */ Input(List list, Compaction compaction, int i, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i2 & 2) != 0 ? null : compaction, (i2 & 4) != 0 ? 3 : i, (i2 & 8) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$Input$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return RequestContextBuilder.Input._init_$lambda$0();
                }
            } : function0, (i2 & 16) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.RequestContextBuilder.Input.2
                public final Void invoke() {
                    return null;
                }
            } : function1, (i2 & 32) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.RequestContextBuilder.Input.3
                public final Void invoke() {
                    return null;
                }
            } : function2, (i2 & 64) != 0 ? new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$Input$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return RequestContextBuilder.Input._init_$lambda$1((ImageBudget.RequestBudgetPlan) obj);
                }
            } : function3, (i2 & 128) != 0 ? new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$Input$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return RequestContextBuilder.Input._init_$lambda$2((List) obj);
                }
            } : function4);
        }

        public final List<LLMMessage> getHistory() {
            return this.history;
        }

        public final Compaction getCompaction() {
            return this.compaction;
        }

        public final int getKeepRecentUserTurns() {
            return this.keepRecentUserTurns;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _init_$lambda$0() {
            return "";
        }

        public final Function0<String> getSessionId() {
            return this.sessionId;
        }

        public final Function0<Integer> getContextWindowTokens() {
            return this.contextWindowTokens;
        }

        public final Function0<File> getResolveAttachmentsRoot() {
            return this.resolveAttachmentsRoot;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(ImageBudget.RequestBudgetPlan it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        public final Function1<ImageBudget.RequestBudgetPlan, Unit> getOnRequestBudget() {
            return this.onRequestBudget;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List _init_$lambda$2(List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        public final Function1<List<LLMMessage>, List<LLMMessage>> getTrim() {
            return this.trim;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionMode;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "V2_ANCHOR_UNRESOLVED", "V2_PREPENDED_TO_TEXT", "V2_NEW_LEADING_TEXT", "V2_CONTENT_ONLY", "V2_STANDALONE", "V2_APPENDED_AFTER_TOOL_RESULTS", "V1_HEAD", "V1_UNRESOLVED", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum CompactionMode {
        NONE,
        V2_ANCHOR_UNRESOLVED,
        V2_PREPENDED_TO_TEXT,
        V2_NEW_LEADING_TEXT,
        V2_CONTENT_ONLY,
        V2_STANDALONE,
        V2_APPENDED_AFTER_TOOL_RESULTS,
        V1_HEAD,
        V1_UNRESOLVED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CompactionMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$WarmUpDecision;", "", "<init>", "(Ljava/lang/String;I)V", "CACHED", "DECIDED", "UNDECIDED", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum WarmUpDecision {
        CACHED,
        DECIDED,
        UNDECIDED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<WarmUpDecision> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010,\u001a\u00020\u0015H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fR\u001e\u0010#\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000fR\u001e\u0010&\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000fR\u001e\u0010)\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000f¨\u0006-"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionTrace;", "", "<init>", "()V", "mode", "Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionMode;", "getMode", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionMode;", "setMode", "(Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionMode;)V", "anchorIdx", "", "getAnchorIdx", "()Ljava/lang/Integer;", "setAnchorIdx", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "priorIdx", "getPriorIdx", "setPriorIdx", "walkBackStop", "", "getWalkBackStop", "()Ljava/lang/String;", "setWalkBackStop", "(Ljava/lang/String;)V", "warmUp", "Lcom/openminis/app/ui/chat/RequestContextBuilder$WarmUpDecision;", "getWarmUp", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$WarmUpDecision;", "setWarmUp", "(Lcom/openminis/app/ui/chat/RequestContextBuilder$WarmUpDecision;)V", "preAnchorSent", "getPreAnchorSent", "setPreAnchorSent", "warmUpSent", "getWarmUpSent", "setWarmUpSent", "postAnchorCount", "getPostAnchorCount", "setPostAnchorCount", "injectedAt", "getInjectedAt", "setInjectedAt", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class CompactionTrace {
        public static final int $stable = 8;
        private Integer anchorIdx;
        private Integer injectedAt;
        private CompactionMode mode;
        private Integer postAnchorCount;
        private Integer preAnchorSent;
        private Integer priorIdx;
        private String walkBackStop;
        private WarmUpDecision warmUp;
        private Integer warmUpSent;

        public final CompactionMode getMode() {
            return this.mode;
        }

        public final void setMode(CompactionMode compactionMode) {
            this.mode = compactionMode;
        }

        public final Integer getAnchorIdx() {
            return this.anchorIdx;
        }

        public final void setAnchorIdx(Integer num) {
            this.anchorIdx = num;
        }

        public final Integer getPriorIdx() {
            return this.priorIdx;
        }

        public final void setPriorIdx(Integer num) {
            this.priorIdx = num;
        }

        public final String getWalkBackStop() {
            return this.walkBackStop;
        }

        public final void setWalkBackStop(String str) {
            this.walkBackStop = str;
        }

        public final WarmUpDecision getWarmUp() {
            return this.warmUp;
        }

        public final void setWarmUp(WarmUpDecision warmUpDecision) {
            this.warmUp = warmUpDecision;
        }

        public final Integer getPreAnchorSent() {
            return this.preAnchorSent;
        }

        public final void setPreAnchorSent(Integer num) {
            this.preAnchorSent = num;
        }

        public final Integer getWarmUpSent() {
            return this.warmUpSent;
        }

        public final void setWarmUpSent(Integer num) {
            this.warmUpSent = num;
        }

        public final Integer getPostAnchorCount() {
            return this.postAnchorCount;
        }

        public final void setPostAnchorCount(Integer num) {
            this.postAnchorCount = num;
        }

        public final Integer getInjectedAt() {
            return this.injectedAt;
        }

        public final void setInjectedAt(Integer num) {
            this.injectedAt = num;
        }

        public String toString() {
            return "mode=" + this.mode + " anchorIdx=" + this.anchorIdx + " priorIdx=" + this.priorIdx + " walkBackStop=" + this.walkBackStop + " warmUp=" + this.warmUp + " preAnchorSent=" + this.preAnchorSent + " warmUpSent=" + this.warmUpSent + " postAnchor=" + this.postAnchorCount + " injectedAt=" + this.injectedAt;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$OrphanTrace;", "", "<init>", "()V", "orphanedResults", "", "", "getOrphanedResults", "()Ljava/util/List;", "setOrphanedResults", "(Ljava/util/List;)V", "orphanedUses", "getOrphanedUses", "setOrphanedUses", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class OrphanTrace {
        public static final int $stable = 8;
        private List<String> orphanedResults = CollectionsKt.emptyList();
        private List<String> orphanedUses = CollectionsKt.emptyList();

        public final List<String> getOrphanedResults() {
            return this.orphanedResults;
        }

        public final void setOrphanedResults(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.orphanedResults = list;
        }

        public final List<String> getOrphanedUses() {
            return this.orphanedUses;
        }

        public final void setOrphanedUses(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.orphanedUses = list;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$PayloadFinding;", "", "msgIdx", "", "kind", "", "id", "finding", "Lcom/openminis/app/data/PayloadSizeAudit$Finding;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/PayloadSizeAudit$Finding;)V", "getMsgIdx", "()I", "getKind", "()Ljava/lang/String;", "getId", "getFinding", "()Lcom/openminis/app/data/PayloadSizeAudit$Finding;", "component1", "component2", "component3", "component4", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class PayloadFinding {
        public static final int $stable = 0;
        private final PayloadSizeAudit.Finding finding;
        private final String id;
        private final String kind;
        private final int msgIdx;

        public static /* synthetic */ PayloadFinding copy$default(PayloadFinding payloadFinding, int i, String str, String str2, PayloadSizeAudit.Finding finding, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = payloadFinding.msgIdx;
            }
            if ((i2 & 2) != 0) {
                str = payloadFinding.kind;
            }
            if ((i2 & 4) != 0) {
                str2 = payloadFinding.id;
            }
            if ((i2 & 8) != 0) {
                finding = payloadFinding.finding;
            }
            return payloadFinding.copy(i, str, str2, finding);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMsgIdx() {
            return this.msgIdx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PayloadSizeAudit.Finding getFinding() {
            return this.finding;
        }

        public final PayloadFinding copy(int msgIdx, String kind, String id, PayloadSizeAudit.Finding finding) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(finding, "finding");
            return new PayloadFinding(msgIdx, kind, id, finding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayloadFinding)) {
                return false;
            }
            PayloadFinding payloadFinding = (PayloadFinding) other;
            return this.msgIdx == payloadFinding.msgIdx && Intrinsics.areEqual(this.kind, payloadFinding.kind) && Intrinsics.areEqual(this.id, payloadFinding.id) && Intrinsics.areEqual(this.finding, payloadFinding.finding);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.msgIdx) * 31) + this.kind.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + this.finding.hashCode();
        }

        public String toString() {
            return "PayloadFinding(msgIdx=" + this.msgIdx + ", kind=" + this.kind + ", id=" + this.id + ", finding=" + this.finding + ")";
        }

        public PayloadFinding(int msgIdx, String kind, String id, PayloadSizeAudit.Finding finding) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(finding, "finding");
            this.msgIdx = msgIdx;
            this.kind = kind;
            this.id = id;
            this.finding = finding;
        }

        public final PayloadSizeAudit.Finding getFinding() {
            return this.finding;
        }

        public final String getId() {
            return this.id;
        }

        public final String getKind() {
            return this.kind;
        }

        public final int getMsgIdx() {
            return this.msgIdx;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$Diagnostics;", "", "compaction", "Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionTrace;", "orphans", "Lcom/openminis/app/ui/chat/RequestContextBuilder$OrphanTrace;", "budget", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "audit", "", "Lcom/openminis/app/ui/chat/RequestContextBuilder$PayloadFinding;", "<init>", "(Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionTrace;Lcom/openminis/app/ui/chat/RequestContextBuilder$OrphanTrace;Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;Ljava/util/List;)V", "getCompaction", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$CompactionTrace;", "getOrphans", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$OrphanTrace;", "getBudget", "()Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "getAudit", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Diagnostics {
        public static final int $stable = 8;
        private final List<PayloadFinding> audit;
        private final ImageBudget.RequestBudgetPlan budget;
        private final CompactionTrace compaction;
        private final OrphanTrace orphans;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Diagnostics copy$default(Diagnostics diagnostics, CompactionTrace compactionTrace, OrphanTrace orphanTrace, ImageBudget.RequestBudgetPlan requestBudgetPlan, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                compactionTrace = diagnostics.compaction;
            }
            if ((i & 2) != 0) {
                orphanTrace = diagnostics.orphans;
            }
            if ((i & 4) != 0) {
                requestBudgetPlan = diagnostics.budget;
            }
            if ((i & 8) != 0) {
                list = diagnostics.audit;
            }
            return diagnostics.copy(compactionTrace, orphanTrace, requestBudgetPlan, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CompactionTrace getCompaction() {
            return this.compaction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrphanTrace getOrphans() {
            return this.orphans;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ImageBudget.RequestBudgetPlan getBudget() {
            return this.budget;
        }

        public final List<PayloadFinding> component4() {
            return this.audit;
        }

        public final Diagnostics copy(CompactionTrace compaction, OrphanTrace orphans, ImageBudget.RequestBudgetPlan budget, List<PayloadFinding> audit) {
            Intrinsics.checkNotNullParameter(compaction, "compaction");
            Intrinsics.checkNotNullParameter(orphans, "orphans");
            Intrinsics.checkNotNullParameter(audit, "audit");
            return new Diagnostics(compaction, orphans, budget, audit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Diagnostics)) {
                return false;
            }
            Diagnostics diagnostics = (Diagnostics) other;
            return Intrinsics.areEqual(this.compaction, diagnostics.compaction) && Intrinsics.areEqual(this.orphans, diagnostics.orphans) && Intrinsics.areEqual(this.budget, diagnostics.budget) && Intrinsics.areEqual(this.audit, diagnostics.audit);
        }

        public int hashCode() {
            return (((((this.compaction.hashCode() * 31) + this.orphans.hashCode()) * 31) + (this.budget == null ? 0 : this.budget.hashCode())) * 31) + this.audit.hashCode();
        }

        public String toString() {
            return "Diagnostics(compaction=" + this.compaction + ", orphans=" + this.orphans + ", budget=" + this.budget + ", audit=" + this.audit + ")";
        }

        public Diagnostics(CompactionTrace compaction, OrphanTrace orphans, ImageBudget.RequestBudgetPlan budget, List<PayloadFinding> list) {
            Intrinsics.checkNotNullParameter(compaction, "compaction");
            Intrinsics.checkNotNullParameter(orphans, "orphans");
            Intrinsics.checkNotNullParameter(list, "audit");
            this.compaction = compaction;
            this.orphans = orphans;
            this.budget = budget;
            this.audit = list;
        }

        public final CompactionTrace getCompaction() {
            return this.compaction;
        }

        public final OrphanTrace getOrphans() {
            return this.orphans;
        }

        public final ImageBudget.RequestBudgetPlan getBudget() {
            return this.budget;
        }

        public final List<PayloadFinding> getAudit() {
            return this.audit;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$RequestContext;", "", "outbound", "", "Lcom/openminis/app/data/model/LLMMessage;", "messages", "diagnostics", "Lcom/openminis/app/ui/chat/RequestContextBuilder$Diagnostics;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/openminis/app/ui/chat/RequestContextBuilder$Diagnostics;)V", "getOutbound", "()Ljava/util/List;", "getMessages", "getDiagnostics", "()Lcom/openminis/app/ui/chat/RequestContextBuilder$Diagnostics;", "component1", "component2", "component3", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class RequestContext {
        public static final int $stable = 8;
        private final Diagnostics diagnostics;
        private final List<LLMMessage> messages;
        private final List<LLMMessage> outbound;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestContext copy$default(RequestContext requestContext, List list, List list2, Diagnostics diagnostics, int i, Object obj) {
            if ((i & 1) != 0) {
                list = requestContext.outbound;
            }
            if ((i & 2) != 0) {
                list2 = requestContext.messages;
            }
            if ((i & 4) != 0) {
                diagnostics = requestContext.diagnostics;
            }
            return requestContext.copy(list, list2, diagnostics);
        }

        public final List<LLMMessage> component1() {
            return this.outbound;
        }

        public final List<LLMMessage> component2() {
            return this.messages;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Diagnostics getDiagnostics() {
            return this.diagnostics;
        }

        public final RequestContext copy(List<LLMMessage> outbound, List<LLMMessage> messages, Diagnostics diagnostics) {
            Intrinsics.checkNotNullParameter(outbound, "outbound");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            return new RequestContext(outbound, messages, diagnostics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestContext)) {
                return false;
            }
            RequestContext requestContext = (RequestContext) other;
            return Intrinsics.areEqual(this.outbound, requestContext.outbound) && Intrinsics.areEqual(this.messages, requestContext.messages) && Intrinsics.areEqual(this.diagnostics, requestContext.diagnostics);
        }

        public int hashCode() {
            return (((this.outbound.hashCode() * 31) + this.messages.hashCode()) * 31) + this.diagnostics.hashCode();
        }

        public String toString() {
            return "RequestContext(outbound=" + this.outbound + ", messages=" + this.messages + ", diagnostics=" + this.diagnostics + ")";
        }

        public RequestContext(List<LLMMessage> list, List<LLMMessage> list2, Diagnostics diagnostics) {
            Intrinsics.checkNotNullParameter(list, "outbound");
            Intrinsics.checkNotNullParameter(list2, "messages");
            Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            this.outbound = list;
            this.messages = list2;
            this.diagnostics = diagnostics;
        }

        public final List<LLMMessage> getOutbound() {
            return this.outbound;
        }

        public final List<LLMMessage> getMessages() {
            return this.messages;
        }

        public final Diagnostics getDiagnostics() {
            return this.diagnostics;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestContext build$default(RequestContextBuilder requestContextBuilder, Input input, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return RequestContextBuilder.build$lambda$3((List) obj2);
                }
            };
        }
        return requestContextBuilder.build(input, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$3(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final RequestContext build(final Input input, Function1<? super List<LLMMessage>, Unit> onOutbound) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(onOutbound, "onOutbound");
        CompactionTrace compactionTrace = new CompactionTrace();
        OrphanTrace orphanTrace = new OrphanTrace();
        List<LLMMessage> listOutbound = outbound(input, compactionTrace, orphanTrace);
        onOutbound.invoke(listOutbound);
        final Ref.ObjectRef plan = new Ref.ObjectRef();
        List<LLMMessage> listApplyRequestBudget = applyRequestBudget(listOutbound, input.getResolveAttachmentsRoot(), new Function1() { // from class: com.openminis.app.ui.chat.RequestContextBuilder$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return RequestContextBuilder.build$lambda$4(plan, input, (ImageBudget.RequestBudgetPlan) obj);
            }
        });
        List findings = new ArrayList();
        return new RequestContext(listOutbound, auditOutgoingPayload(listApplyRequestBudget, input.getContextWindowTokens(), findings), new Diagnostics(compactionTrace, orphanTrace, (ImageBudget.RequestBudgetPlan) plan.element, findings));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$4(Ref.ObjectRef $plan, Input $input, ImageBudget.RequestBudgetPlan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $plan.element = it;
        $input.getOnRequestBudget().invoke(it);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List outbound$default(RequestContextBuilder requestContextBuilder, Input input, CompactionTrace compactionTrace, OrphanTrace orphanTrace, int i, Object obj) {
        if ((i & 2) != 0) {
            compactionTrace = null;
        }
        if ((i & 4) != 0) {
            orphanTrace = null;
        }
        return requestContextBuilder.outbound(input, compactionTrace, orphanTrace);
    }

    public final List<LLMMessage> outbound(Input input, CompactionTrace compactionTrace, OrphanTrace orphanTrace) {
        Intrinsics.checkNotNullParameter(input, "input");
        return dropOrphanedToolParts((List) input.getTrim().invoke(compacted(input.getHistory(), input.getCompaction(), input.getKeepRecentUserTurns(), compactionTrace)), input.getSessionId(), orphanTrace);
    }

    public final List<LLMMessage> applyRequestBudget(List<LLMMessage> messages, Function0<? extends File> resolveAttachmentsRoot, Function1<? super ImageBudget.RequestBudgetPlan, Unit> onPlan) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(resolveAttachmentsRoot, "resolveAttachmentsRoot");
        Intrinsics.checkNotNullParameter(onPlan, "onPlan");
        ImageBudget.RequestBudgetApplied applied = ImageBudget.INSTANCE.applyRequestBudget(messages, resolveAttachmentsRoot);
        ImageBudget.RequestBudgetPlan plan = applied.getPlan();
        if (plan == null) {
            return messages;
        }
        onPlan.invoke(plan);
        return applied.getMessages();
    }

    public final int base64Size(int rawBytes) {
        if (rawBytes <= 0) {
            return 0;
        }
        return ((rawBytes + 2) / 3) * 4;
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$Quad;", "", "a", "", "b", "c", "", "d", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getA", "()I", "getB", "getC", "()Ljava/lang/String;", "getD", "component1", "component2", "component3", "component4", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final /* data */ class Quad {
        private final int a;
        private final int b;
        private final String c;
        private final String d;

        public static /* synthetic */ Quad copy$default(Quad quad, int i, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = quad.a;
            }
            if ((i3 & 2) != 0) {
                i2 = quad.b;
            }
            if ((i3 & 4) != 0) {
                str = quad.c;
            }
            if ((i3 & 8) != 0) {
                str2 = quad.d;
            }
            return quad.copy(i, i2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getD() {
            return this.d;
        }

        public final Quad copy(int a, int b, String c, String d) {
            Intrinsics.checkNotNullParameter(c, "c");
            return new Quad(a, b, c, d);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Quad)) {
                return false;
            }
            Quad quad = (Quad) other;
            return this.a == quad.a && this.b == quad.b && Intrinsics.areEqual(this.c, quad.c) && Intrinsics.areEqual(this.d, quad.d);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + (this.d == null ? 0 : this.d.hashCode());
        }

        public String toString() {
            return "Quad(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ")";
        }

        public Quad(int a, int b, String c, String d) {
            Intrinsics.checkNotNullParameter(c, "c");
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
        }

        public final int getA() {
            return this.a;
        }

        public final int getB() {
            return this.b;
        }

        public final String getC() {
            return this.c;
        }

        public final String getD() {
            return this.d;
        }
    }

    public final Integer simulatedSummaryGain(List<LLMMessage> history, Compaction current, int keepRecentUserTurns, int summaryTokens) {
        String anchorId;
        Intrinsics.checkNotNullParameter(history, "history");
        LLMMessage lLMMessage = (LLMMessage) CollectionsKt.lastOrNull(history);
        if (lLMMessage == null || (anchorId = lLMMessage.getDbMessageId()) == null) {
            return null;
        }
        String summary = StringsKt.repeat("摘", summaryTokens);
        CompactMarkerEntity marker = new CompactMarkerEntity("simulated", "", summary, 0, 0, 0L, (Integer) null, (String) null, (String) null, anchorId, 2, 448, (DefaultConstructorMarker) null);
        List now = compacted$default(this, history, current, keepRecentUserTurns, null, 8, null);
        List after = compacted$default(this, history, new Compaction(summary, marker, null, null, null, 28, null), keepRecentUserTurns, null, 8, null);
        return Integer.valueOf(ContextSizeMeter.estimateTokens$default(ContextSizeMeter.INSTANCE, now, false, 2, (Object) null) - ContextSizeMeter.estimateTokens$default(ContextSizeMeter.INSTANCE, after, false, 2, (Object) null));
    }

    public static /* synthetic */ List compacted$default(RequestContextBuilder requestContextBuilder, List list, Compaction compaction, int i, CompactionTrace compactionTrace, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            compactionTrace = null;
        }
        return requestContextBuilder.compacted(list, compaction, i, compactionTrace);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:148:0x0406  */
    /* JADX WARN: Code duplicated, block: B:150:0x040c  */
    /* JADX WARN: Code duplicated, block: B:151:0x040f  */
    /* JADX WARN: Code duplicated, block: B:155:0x041c  */
    /* JADX WARN: Code duplicated, block: B:274:0x0852  */
    /* JADX WARN: Code duplicated, block: B:276:0x0858  */
    /* JADX WARN: Code duplicated, block: B:278:0x0863  */
    /* JADX WARN: Code duplicated, block: B:279:0x0865  */
    /* JADX WARN: Code duplicated, block: B:282:0x0869  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:312:0x0930  */
    public final List<LLMMessage> compacted(List<LLMMessage> history, Compaction compaction, int keepRecentUserTurns, CompactionTrace trace) {
        boolean z;
        String str;
        int iNextIndex;
        Object element$iv;
        List preAnchorRaw;
        WarmUpTrim trim;
        List<LLMMessage> kept;
        WarmUpDecision warmUpDecision;
        int keepN;
        String priorIdxSource;
        int iNextIndex2;
        List injectedParts;
        int firstTextIdx;
        AgentContentPart part;
        boolean z2;
        CompactionMode compactionMode;
        Iterator it;
        String strTake;
        Intrinsics.checkNotNullParameter(history, "history");
        String summary = compaction != null ? compaction.getSummary() : null;
        CompactMarkerEntity marker = compaction != null ? compaction.getMarker() : null;
        if (compaction != null) {
            String str2 = summary;
            if (!(str2 == null || StringsKt.isBlank(str2)) && marker != null) {
                String summaryWrappedText = "<context-summary>\nThe following is a summary of the earlier conversation that was compacted to save context space.\nTreat it as background context only. The user's most recent message (below or in the next turn) takes precedence — if it changes the task, the goal, or any numbers/scope, follow the new instruction and do not resume the old plan from this summary. Do not re-run discovery (reading memory, scanning skills, re-reading files) unless the new instruction requires it.\n\n" + summary + "\n</context-summary>";
                int iNextIndex3 = -1;
                if (marker.getVersion() < 2) {
                    CompactMarkerEntity marker2 = marker;
                    LLMMessage summaryHead = new LLMMessage(LLMMessage.Role.USER, summaryWrappedText, (List) null, (List) null, (List) null, (String) null, (String) null, 124, (DefaultConstructorMarker) null);
                    String firstKeptId = marker2.getFirstKeptMessageId();
                    if (firstKeptId == null) {
                        firstKeptId = marker2.getBoundaryMessageId();
                        if (firstKeptId == null) {
                            firstKeptId = null;
                        } else {
                            if (firstKeptId.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                firstKeptId = null;
                            }
                        }
                    } else {
                        if (!(firstKeptId.length() > 0)) {
                            firstKeptId = null;
                        }
                        if (firstKeptId == null) {
                            firstKeptId = marker2.getBoundaryMessageId();
                            if (firstKeptId == null) {
                                firstKeptId = null;
                            } else {
                                if (firstKeptId.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    firstKeptId = null;
                                }
                            }
                        }
                    }
                    if (firstKeptId != null) {
                        int index$iv = 0;
                        for (Object item$iv : history) {
                            if (Intrinsics.areEqual(((LLMMessage) item$iv).getDbMessageId(), firstKeptId)) {
                                iNextIndex3 = index$iv;
                                break;
                            }
                            index$iv++;
                        }
                        int keepStart = iNextIndex3;
                        if (keepStart < 0) {
                            if (trace != null) {
                                trace.setMode(CompactionMode.V1_UNRESOLVED);
                                Unit unit = Unit.INSTANCE;
                            }
                            Log.w("ChatViewModel", "[Compact] effectiveAgentHistory: marker " + StringsKt.take(marker2.getId(), 8) + " unresolvable in agentHistory (size=" + history.size() + "); returning full history");
                            return CollectionsKt.toList(history);
                        }
                        if (trace != null) {
                            trace.setInjectedAt(0);
                            trace.setMode(CompactionMode.V1_HEAD);
                        }
                        List $this$compacted_u24lambda_u2426 = CollectionsKt.createListBuilder((history.size() - keepStart) + 1);
                        $this$compacted_u24lambda_u2426.add(summaryHead);
                        $this$compacted_u24lambda_u2426.addAll(history.subList(keepStart, history.size()));
                        return CollectionsKt.build($this$compacted_u24lambda_u2426);
                    }
                    String it2 = marker2.getLastCompactedMessageId();
                    if (it2 == null) {
                        str = null;
                    } else if (it2.length() > 0) {
                        str = it2;
                    } else {
                        str = null;
                    }
                    String lcmId = str;
                    if (lcmId != null) {
                        ListIterator<LLMMessage> listIterator = history.listIterator(history.size());
                        while (listIterator.hasPrevious()) {
                            if (Intrinsics.areEqual(listIterator.previous().getDbMessageId(), lcmId)) {
                                iNextIndex3 = listIterator.nextIndex();
                                break;
                            }
                        }
                    }
                    int lcmIdx = iNextIndex3;
                    int postCompactStart = lcmIdx + 1;
                    if (trace != null) {
                        trace.setInjectedAt(0);
                        trace.setMode(CompactionMode.V1_HEAD);
                    }
                    List $this$compacted_u24lambda_u2431 = CollectionsKt.createListBuilder((history.size() - postCompactStart) + 1);
                    $this$compacted_u24lambda_u2431.add(summaryHead);
                    if (postCompactStart < history.size()) {
                        $this$compacted_u24lambda_u2431.addAll(history.subList(postCompactStart, history.size()));
                    }
                    return CollectionsKt.build($this$compacted_u24lambda_u2431);
                }
                String it3 = marker.getLastCompactedMessageId();
                if (it3 == null) {
                    it3 = null;
                } else if (!(it3.length() > 0)) {
                    it3 = null;
                }
                String anchorId = it3;
                if (anchorId != null) {
                    ListIterator<LLMMessage> listIterator2 = history.listIterator(history.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            iNextIndex = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(listIterator2.previous().getDbMessageId(), anchorId)) {
                            iNextIndex = listIterator2.nextIndex();
                            break;
                        }
                    }
                } else {
                    iNextIndex = -1;
                }
                int anchorIdx = iNextIndex;
                if (anchorIdx < 0) {
                    if (anchorId == null || (strTake = StringsKt.take(anchorId, 8)) == null) {
                        strTake = "nil";
                    }
                    Log.w("ChatViewModel", "[Compact] effectiveAgentHistory v2: anchorId=" + strTake + " not in agentHistory(size=" + history.size() + ") — degrading to full history (no summary)");
                    if (trace != null) {
                        trace.setMode(CompactionMode.V2_ANCHOR_UNRESOLVED);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    return CollectionsKt.toList(history);
                }
                int keepN2 = keepRecentUserTurns;
                WalkBackResult walkBack = walkBackUserTurnsBounded(history, anchorIdx, keepN2, 100);
                Integer priorIdxResolved = walkBack.getPriorIdx();
                Integer priorIdx = walkBack.getPriorIdx();
                int priorIdx2 = priorIdx != null ? priorIdx.intValue() : anchorIdx + 1;
                if (trace != null) {
                    trace.setAnchorIdx(Integer.valueOf(anchorIdx));
                    trace.setPriorIdx(Integer.valueOf(priorIdx2));
                    trace.setWalkBackStop(walkBack.getStopReason());
                }
                if (!Intrinsics.areEqual(walkBack.getStopReason(), "userTextTargetMet")) {
                    AppLogger.INSTANCE.info("ChatViewModel", "[CompactDiag] eAH v2 walkBack stopped: reason=" + walkBack.getStopReason() + " priorIdx=" + priorIdx2 + " userTextTurnsFound=" + walkBack.getUserTextTurnsFound() + " preAnchorMsgs=" + walkBack.getMessageCount());
                }
                if (priorIdx2 <= anchorIdx) {
                    preAnchorRaw = CollectionsKt.toList(history.subList(priorIdx2, anchorIdx + 1));
                } else {
                    Iterable $this$firstOrNull$iv = RangesKt.downTo(anchorIdx, 0);
                    int $i$f$firstOrNull = 0;
                    Iterator it4 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it4.next();
                        int i = ((Number) element$iv).intValue();
                        Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                        LLMMessage m = history.get(i);
                        int $i$f$firstOrNull2 = $i$f$firstOrNull;
                        Iterator it5 = it4;
                        if (m.getRole() == LLMMessage.Role.USER && INSTANCE.isRealUserText(m)) {
                            break;
                        }
                        $i$f$firstOrNull = $i$f$firstOrNull2;
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        it4 = it5;
                    }
                    Integer request = (Integer) element$iv;
                    if (request != null) {
                        AppLogger.INSTANCE.info("ChatViewModel", "[CompactDiag] eAH v2 pinned the current request (idx=" + request + ") — walk-back hit the cap");
                        preAnchorRaw = CollectionsKt.listOf(history.get(request.intValue()));
                    } else {
                        preAnchorRaw = CollectionsKt.emptyList();
                    }
                }
                Set droppedToolIds = new LinkedHashSet();
                Iterator it6 = preAnchorRaw.iterator();
                int droppedToolResultCount = 0;
                while (it6.hasNext()) {
                    LLMMessage msg = (LLMMessage) it6.next();
                    Iterator it7 = msg.getContentParts().iterator();
                    while (it7.hasNext()) {
                        msg = msg;
                        AgentContentPart.ToolResult toolResult = (AgentContentPart) it7.next();
                        it6 = it6;
                        if (toolResult instanceof AgentContentPart.ToolResult) {
                            it = it7;
                            if (toolResult.getContent().length() > 1000) {
                                droppedToolIds.add(toolResult.getId());
                                droppedToolResultCount++;
                                it7 = it;
                            }
                        } else {
                            it = it7;
                        }
                        it7 = it;
                    }
                }
                List preAnchorPruned = new ArrayList(preAnchorRaw.size());
                Iterator it8 = preAnchorRaw.iterator();
                while (it8.hasNext()) {
                    LLMMessage msg2 = (LLMMessage) it8.next();
                    if (msg2.getContentParts().isEmpty()) {
                        preAnchorPruned.add(msg2);
                    } else {
                        Iterable $this$filter$iv = msg2.getContentParts();
                        Iterator it9 = it8;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            String summary2 = summary;
                            int keepN3 = keepN2;
                            AgentContentPart.ToolUse toolUse = (AgentContentPart) element$iv$iv;
                            int priorIdx3 = priorIdx2;
                            boolean z3 = toolUse instanceof AgentContentPart.ToolUse ? !droppedToolIds.contains(toolUse.getId()) : ((toolUse instanceof AgentContentPart.ToolResult) && droppedToolIds.contains(((AgentContentPart.ToolResult) toolUse).getId())) ? false : true;
                            if (z3) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            summary = summary2;
                            keepN2 = keepN3;
                            priorIdx2 = priorIdx3;
                        }
                        String summary3 = summary;
                        int keepN4 = keepN2;
                        int priorIdx4 = priorIdx2;
                        List kept2 = (List) destination$iv$iv;
                        if (kept2.isEmpty()) {
                            it8 = it9;
                            summary = summary3;
                            keepN2 = keepN4;
                            priorIdx2 = priorIdx4;
                        } else {
                            preAnchorPruned.add(LLMMessage.copy$default(msg2, (LLMMessage.Role) null, (String) null, (List) null, (List) null, kept2, (String) null, (String) null, 111, (Object) null));
                            it8 = it9;
                            summary = summary3;
                            keepN2 = keepN4;
                            priorIdx2 = priorIdx4;
                        }
                    }
                }
                String summary4 = summary;
                int keepN5 = keepN2;
                int priorIdx5 = priorIdx2;
                if (droppedToolResultCount > 0) {
                    AppLogger.INSTANCE.info("ChatViewModel", "[CompactDiag] eAH v2 preAnchor prune: dropped " + droppedToolResultCount + " toolResult(>1kc) + paired toolUse, " + (preAnchorRaw.size() - preAnchorPruned.size()) + " messages emptied; pruned slice=" + preAnchorPruned.size());
                }
                while (!preAnchorPruned.isEmpty() && ((LLMMessage) CollectionsKt.first(preAnchorPruned)).getRole() != LLMMessage.Role.USER) {
                    preAnchorPruned.remove(0);
                }
                List<LLMMessage> listSubList = anchorIdx + 1 < history.size() ? history.subList(anchorIdx + 1, history.size()) : CollectionsKt.emptyList();
                Integer num = (Integer) compaction.getCachedWarmUpDrop().invoke(marker.getId());
                if (num != null) {
                    int drop = num.intValue();
                    if (trace != null) {
                        trace.setWarmUp(WarmUpDecision.CACHED);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    kept = CollectionsKt.drop(preAnchorPruned, Math.min(drop, preAnchorPruned.size()));
                    if (kept == null) {
                        trim = trimWarmUpToFit(preAnchorPruned, listSubList, summaryWrappedText, compaction.getWarmUpBudget());
                        if (trace != null) {
                            if (trim.getDecided()) {
                                warmUpDecision = WarmUpDecision.DECIDED;
                            } else {
                                warmUpDecision = WarmUpDecision.UNDECIDED;
                            }
                            trace.setWarmUp(warmUpDecision);
                            Unit unit4 = Unit.INSTANCE;
                        }
                        if (trim.getDecided()) {
                            compaction.getRecordWarmUpDrop().invoke(marker.getId(), Integer.valueOf(preAnchorPruned.size() - trim.getKept().size()));
                        }
                        kept = trim.getKept();
                    }
                } else {
                    trim = trimWarmUpToFit(preAnchorPruned, listSubList, summaryWrappedText, compaction.getWarmUpBudget());
                    if (trace != null) {
                        if (trim.getDecided()) {
                            warmUpDecision = WarmUpDecision.DECIDED;
                        } else {
                            warmUpDecision = WarmUpDecision.UNDECIDED;
                        }
                        trace.setWarmUp(warmUpDecision);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    if (trim.getDecided()) {
                        compaction.getRecordWarmUpDrop().invoke(marker.getId(), Integer.valueOf(preAnchorPruned.size() - trim.getKept().size()));
                    }
                    kept = trim.getKept();
                }
                List<LLMMessage> list = kept;
                if (trace != null) {
                    trace.setPreAnchorSent(Integer.valueOf(preAnchorPruned.size()));
                    trace.setWarmUpSent(Integer.valueOf(list.size()));
                    trace.setPostAnchorCount(Integer.valueOf(listSubList.size()));
                }
                List result = new ArrayList();
                result.addAll(list);
                int preAnchorRawCount = Math.max(0, (anchorIdx - priorIdx5) + 1);
                if (priorIdxResolved == null) {
                    keepN = keepN5;
                    priorIdxSource = "fallback=empty(<" + keepN + " user-text turns before anchor or cap hit)";
                } else {
                    keepN = keepN5;
                    priorIdxSource = "userTextWalkBack(N=" + keepN + ")";
                }
                AppLogger appLogger = AppLogger.INSTANCE;
                int size = history.size();
                int keepN6 = preAnchorPruned.size();
                int size2 = listSubList.size();
                int droppedToolResultCount2 = summary4.length();
                appLogger.info("ChatViewModel", "[CompactDiag] eAH v2 slice: priorIdx=" + priorIdx5 + " anchorIdx=" + anchorIdx + " agentHistory.size=" + size + " → preAnchorRaw=" + preAnchorRawCount + " preAnchorSent=" + keepN6 + " postAnchor=" + size2 + " summaryChars=" + droppedToolResultCount2 + " priorIdxSource=" + priorIdxSource + " markerId=" + StringsKt.take(marker.getId(), 8));
                int index$iv2 = 0;
                Iterator<LLMMessage> it10 = listSubList.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        index$iv2 = -1;
                        break;
                    }
                    Object item$iv2 = it10.next();
                    if (((LLMMessage) item$iv2).getRole() == LLMMessage.Role.USER) {
                        break;
                    }
                    index$iv2++;
                }
                int firstUserOffset = index$iv2;
                if (firstUserOffset >= 0) {
                    if (firstUserOffset > 0) {
                        result.addAll(listSubList.subList(0, firstUserOffset));
                    }
                    LLMMessage target = listSubList.get(firstUserOffset);
                    List $this$indexOfLast$iv = target.getContentParts();
                    ListIterator iterator$iv = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());
                    while (true) {
                        if (!iterator$iv.hasPrevious()) {
                            iNextIndex2 = -1;
                            break;
                        }
                        if (((AgentContentPart) iterator$iv.previous()) instanceof AgentContentPart.ToolResult) {
                            iNextIndex2 = iterator$iv.nextIndex();
                            break;
                        }
                    }
                    int lastToolResultIdx = iNextIndex2;
                    boolean isToolResultCarrier = lastToolResultIdx >= 0;
                    if (target.getContentParts().isEmpty()) {
                        injectedParts = target.getContentParts();
                    } else if (isToolResultCarrier) {
                        injectedParts = CollectionsKt.plus(CollectionsKt.plus(target.getContentParts().subList(0, lastToolResultIdx + 1), new AgentContentPart.Text(summaryWrappedText)), target.getContentParts().subList(lastToolResultIdx + 1, target.getContentParts().size()));
                    } else {
                        List $this$indexOfFirst$iv = target.getContentParts();
                        int index$iv3 = 0;
                        for (Object item$iv3 : $this$indexOfFirst$iv) {
                            String priorIdxSource2 = priorIdxSource;
                            if (((AgentContentPart) item$iv3) instanceof AgentContentPart.Text) {
                                iNextIndex3 = index$iv3;
                                break;
                            }
                            index$iv3++;
                            priorIdxSource = priorIdxSource2;
                        }
                        int firstTextIdx2 = iNextIndex3;
                        if (firstTextIdx2 < 0) {
                            injectedParts = CollectionsKt.plus(CollectionsKt.listOf(new AgentContentPart.Text(summaryWrappedText)), target.getContentParts());
                        } else {
                            Iterable $this$mapIndexed$iv = target.getContentParts();
                            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                            int index$iv$iv = 0;
                            for (Object item$iv$iv : $this$mapIndexed$iv) {
                                int index$iv$iv2 = index$iv$iv + 1;
                                if (index$iv$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                int anchorIdx2 = anchorIdx;
                                AgentContentPart part2 = (AgentContentPart) item$iv$iv;
                                int lastToolResultIdx2 = lastToolResultIdx;
                                if (index$iv$iv == firstTextIdx2) {
                                    firstTextIdx = firstTextIdx2;
                                    if (part2 instanceof AgentContentPart.Text) {
                                        part = new AgentContentPart.Text(summaryWrappedText + "\n\n" + ((AgentContentPart.Text) part2).getText());
                                    }
                                    destination$iv$iv2.add(part);
                                    index$iv$iv = index$iv$iv2;
                                    anchorIdx = anchorIdx2;
                                    firstTextIdx2 = firstTextIdx;
                                    lastToolResultIdx = lastToolResultIdx2;
                                } else {
                                    firstTextIdx = firstTextIdx2;
                                }
                                part = part2;
                                destination$iv$iv2.add(part);
                                index$iv$iv = index$iv$iv2;
                                anchorIdx = anchorIdx2;
                                firstTextIdx2 = firstTextIdx;
                                lastToolResultIdx = lastToolResultIdx2;
                            }
                            injectedParts = (List) destination$iv$iv2;
                        }
                    }
                    LLMMessage injected = LLMMessage.copy$default(target, (LLMMessage.Role) null, isToolResultCarrier ? target.getContent().length() == 0 ? summaryWrappedText : target.getContent() + "\n\n" + summaryWrappedText : summaryWrappedText + "\n\n" + target.getContent(), (List) null, (List) null, injectedParts, (String) null, (String) null, 109, (Object) null);
                    if (trace != null) {
                        trace.setInjectedAt(Integer.valueOf(result.size()));
                        if (target.getContentParts().isEmpty()) {
                            compactionMode = CompactionMode.V2_CONTENT_ONLY;
                        } else if (isToolResultCarrier) {
                            compactionMode = CompactionMode.V2_APPENDED_AFTER_TOOL_RESULTS;
                        } else {
                            Iterable $this$none$iv = target.getContentParts();
                            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                                Iterator it11 = $this$none$iv.iterator();
                                while (true) {
                                    if (!it11.hasNext()) {
                                        z2 = true;
                                        break;
                                    }
                                    Object element$iv2 = it11.next();
                                    if (((AgentContentPart) element$iv2) instanceof AgentContentPart.Text) {
                                        z2 = false;
                                        break;
                                    }
                                }
                            } else {
                                z2 = true;
                            }
                            compactionMode = z2 ? CompactionMode.V2_NEW_LEADING_TEXT : CompactionMode.V2_PREPENDED_TO_TEXT;
                        }
                        trace.setMode(compactionMode);
                    }
                    result.add(injected);
                    if (firstUserOffset + 1 < listSubList.size()) {
                        result.addAll(listSubList.subList(firstUserOffset + 1, listSubList.size()));
                    }
                    Unit unit6 = Unit.INSTANCE;
                } else {
                    result.addAll(listSubList);
                    if (trace != null) {
                        trace.setInjectedAt(Integer.valueOf(result.size()));
                        trace.setMode(CompactionMode.V2_STANDALONE);
                    }
                    Boolean.valueOf(result.add(new LLMMessage(LLMMessage.Role.USER, summaryWrappedText, (List) null, (List) null, (List) null, (String) null, (String) null, 124, (DefaultConstructorMarker) null)));
                }
                return result;
            }
        }
        List<LLMMessage> list2 = CollectionsKt.toList(history);
        if (trace != null) {
            trace.setMode(CompactionMode.NONE);
            Unit unit7 = Unit.INSTANCE;
        }
        return list2;
    }

    public static /* synthetic */ List dropOrphanedToolParts$default(RequestContextBuilder requestContextBuilder, List list, Function0 function0, OrphanTrace orphanTrace, int i, Object obj) {
        if ((i & 4) != 0) {
            orphanTrace = null;
        }
        return requestContextBuilder.dropOrphanedToolParts(list, function0, orphanTrace);
    }

    public final List<LLMMessage> dropOrphanedToolParts(List<LLMMessage> history, Function0<String> sessionId, OrphanTrace trace) {
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashSet toolUseIds = new HashSet();
        HashSet toolResultIds = new HashSet();
        Iterator<LLMMessage> it = history.iterator();
        while (it.hasNext()) {
            for (AgentContentPart.ToolResult toolResult : it.next().getContentParts()) {
                if (toolResult instanceof AgentContentPart.ToolUse) {
                    toolUseIds.add(ToolPairing.INSTANCE.key(((AgentContentPart.ToolUse) toolResult).getId()));
                } else if (toolResult instanceof AgentContentPart.ToolResult) {
                    toolResultIds.add(ToolPairing.INSTANCE.key(toolResult.getId()));
                }
            }
        }
        Set<String> setMinus = SetsKt.minus(toolResultIds, toolUseIds);
        HashSet orphanedUses = new HashSet(SetsKt.minus(toolUseIds, toolResultIds));
        LLMMessage last = (LLMMessage) CollectionsKt.lastOrNull(history);
        if (last != null && last.getRole() == LLMMessage.Role.ASSISTANT) {
            for (AgentContentPart.ToolUse toolUse : last.getContentParts()) {
                if (toolUse instanceof AgentContentPart.ToolUse) {
                    orphanedUses.remove(ToolPairing.INSTANCE.key(toolUse.getId()));
                }
            }
        }
        if (setMinus.isEmpty() && orphanedUses.isEmpty()) {
            return history;
        }
        if (trace != null) {
            trace.setOrphanedResults(CollectionsKt.sorted(setMinus));
            trace.setOrphanedUses(CollectionsKt.sorted(orphanedUses));
        }
        AppLogger.INSTANCE.warning("ChatViewModel", "[CompactDiag] orphan tool parts in OUTGOING history — repairing. session=" + sessionId.invoke() + " orphanedOutputs=" + setMinus.size() + " [" + CollectionsKt.joinToString$default(CollectionsKt.sorted(setMinus), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "] orphanedCalls=" + orphanedUses.size() + " [" + CollectionsKt.joinToString$default(CollectionsKt.sorted(orphanedUses), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "] orphanRoles=[" + orphanRoleSummary(history, setMinus, orphanedUses) + "] historyCount=" + history.size());
        ArrayList cleaned = new ArrayList(history.size());
        Iterator<LLMMessage> it2 = history.iterator();
        while (it2.hasNext()) {
            LLMMessage msg = it2.next();
            Iterable $this$filter$iv = msg.getContentParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Iterator<LLMMessage> it3 = it2;
                AgentContentPart.ToolResult toolResult2 = (AgentContentPart) element$iv$iv;
                boolean z = true;
                if ((toolResult2 instanceof AgentContentPart.ToolResult) && setMinus.contains(ToolPairing.INSTANCE.key(toolResult2.getId()))) {
                    z = false;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                it2 = it3;
            }
            it2 = it2;
            List kept = (List) destination$iv$iv;
            if (!kept.isEmpty() || msg.getContentParts().isEmpty()) {
                cleaned.add(kept.size() == msg.getContentParts().size() ? msg : LLMMessage.copy$default(msg, (LLMMessage.Role) null, (String) null, (List) null, (List) null, kept, (String) null, (String) null, 111, (Object) null));
                if (msg.getRole() == LLMMessage.Role.ASSISTANT) {
                    List $this$filterIsInstance$iv = kept;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filterIsInstance$iv) {
                        if (element$iv$iv2 instanceof AgentContentPart.ToolUse) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$filter$iv2 = (List) destination$iv$iv2;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv3 : $this$filter$iv2) {
                        List kept2 = kept;
                        Iterable $this$filter$iv3 = $this$filter$iv2;
                        if (orphanedUses.contains(ToolPairing.INSTANCE.key(((AgentContentPart.ToolUse) element$iv$iv3).getId()))) {
                            destination$iv$iv3.add(element$iv$iv3);
                        }
                        kept = kept2;
                        $this$filter$iv2 = $this$filter$iv3;
                    }
                    List unanswered = (List) destination$iv$iv3;
                    if (!unanswered.isEmpty()) {
                        LLMMessage.Role role = LLMMessage.Role.USER;
                        List $this$map$iv = unanswered;
                        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            AgentContentPart.ToolUse it4 = (AgentContentPart.ToolUse) item$iv$iv;
                            destination$iv$iv4.add(new AgentContentPart.ToolResult(it4.getId(), it4.getName(), "Tool execution was interrupted by an unexpected error.", true, (byte[]) null, (String) null, (String) null, 112, (DefaultConstructorMarker) null));
                            unanswered = unanswered;
                        }
                        cleaned.add(new LLMMessage(role, "", (List) null, (List) null, (List) destination$iv$iv4, (String) null, (String) null, 108, (DefaultConstructorMarker) null));
                    }
                }
            }
        }
        return cleaned;
    }

    private final String orphanRoleSummary(List<LLMMessage> history, Set<String> orphanedResults, Set<String> orphanedUses) {
        List out = new ArrayList();
        for (LLMMessage msg : history) {
            for (AgentContentPart.ToolUse toolUse : msg.getContentParts()) {
                String str = null;
                if (toolUse instanceof AgentContentPart.ToolUse) {
                    String it = toolUse.getId();
                    str = orphanedUses.contains(ToolPairing.INSTANCE.key(it)) ? it : null;
                } else if (toolUse instanceof AgentContentPart.ToolResult) {
                    String it2 = ((AgentContentPart.ToolResult) toolUse).getId();
                    if (orphanedResults.contains(ToolPairing.INSTANCE.key(it2))) {
                        str = it2;
                    }
                }
                if (str != null) {
                    String id = str;
                    out.add(msg.getRole() + ":" + id);
                }
            }
        }
        return CollectionsKt.joinToString$default(out, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/chat/RequestContextBuilder$WalkBackResult;", "", "priorIdx", "", "userTextTurnsFound", "messageCount", "stopReason", "", "<init>", "(Ljava/lang/Integer;IILjava/lang/String;)V", "getPriorIdx", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserTextTurnsFound", "()I", "getMessageCount", "getStopReason", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;IILjava/lang/String;)Lcom/openminis/app/ui/chat/RequestContextBuilder$WalkBackResult;", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class WalkBackResult {
        public static final int $stable = 0;
        private final int messageCount;
        private final Integer priorIdx;
        private final String stopReason;
        private final int userTextTurnsFound;

        public static /* synthetic */ WalkBackResult copy$default(WalkBackResult walkBackResult, Integer num, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                num = walkBackResult.priorIdx;
            }
            if ((i3 & 2) != 0) {
                i = walkBackResult.userTextTurnsFound;
            }
            if ((i3 & 4) != 0) {
                i2 = walkBackResult.messageCount;
            }
            if ((i3 & 8) != 0) {
                str = walkBackResult.stopReason;
            }
            return walkBackResult.copy(num, i, i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getPriorIdx() {
            return this.priorIdx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUserTextTurnsFound() {
            return this.userTextTurnsFound;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMessageCount() {
            return this.messageCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStopReason() {
            return this.stopReason;
        }

        public final WalkBackResult copy(Integer priorIdx, int userTextTurnsFound, int messageCount, String stopReason) {
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            return new WalkBackResult(priorIdx, userTextTurnsFound, messageCount, stopReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WalkBackResult)) {
                return false;
            }
            WalkBackResult walkBackResult = (WalkBackResult) other;
            return Intrinsics.areEqual(this.priorIdx, walkBackResult.priorIdx) && this.userTextTurnsFound == walkBackResult.userTextTurnsFound && this.messageCount == walkBackResult.messageCount && Intrinsics.areEqual(this.stopReason, walkBackResult.stopReason);
        }

        public int hashCode() {
            return ((((((this.priorIdx == null ? 0 : this.priorIdx.hashCode()) * 31) + Integer.hashCode(this.userTextTurnsFound)) * 31) + Integer.hashCode(this.messageCount)) * 31) + this.stopReason.hashCode();
        }

        public String toString() {
            return "WalkBackResult(priorIdx=" + this.priorIdx + ", userTextTurnsFound=" + this.userTextTurnsFound + ", messageCount=" + this.messageCount + ", stopReason=" + this.stopReason + ")";
        }

        public WalkBackResult(Integer priorIdx, int userTextTurnsFound, int messageCount, String stopReason) {
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            this.priorIdx = priorIdx;
            this.userTextTurnsFound = userTextTurnsFound;
            this.messageCount = messageCount;
            this.stopReason = stopReason;
        }

        public final Integer getPriorIdx() {
            return this.priorIdx;
        }

        public final int getUserTextTurnsFound() {
            return this.userTextTurnsFound;
        }

        public final int getMessageCount() {
            return this.messageCount;
        }

        public final String getStopReason() {
            return this.stopReason;
        }
    }

    public final WalkBackResult walkBackUserTurnsBounded(List<LLMMessage> history, int anchorIdx, int maxUserTextTurns, int maxMessages) {
        boolean z;
        Intrinsics.checkNotNullParameter(history, "history");
        if (anchorIdx < 0 || anchorIdx >= history.size()) {
            return new WalkBackResult(null, 0, 0, "invalidAnchor");
        }
        Integer acceptedPriorIdx = null;
        int acceptedUserTextTurns = 0;
        int acceptedMessageCount = 0;
        int i = anchorIdx;
        while (i >= 0) {
            LLMMessage msg = history.get(i);
            if (msg.getRole() != LLMMessage.Role.USER) {
                i--;
            } else {
                Iterable $this$any$iv = msg.getContentParts();
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    z = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            AgentContentPart it2 = (AgentContentPart) element$iv;
                            if (it2 instanceof AgentContentPart.ToolResult) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                }
                if (z) {
                    i--;
                } else {
                    int candidateMessageCount = (anchorIdx - i) + 1;
                    if (candidateMessageCount > maxMessages) {
                        return new WalkBackResult(acceptedPriorIdx, acceptedUserTextTurns, acceptedMessageCount, "messageCapWouldExceed");
                    }
                    acceptedPriorIdx = Integer.valueOf(i);
                    acceptedMessageCount = candidateMessageCount;
                    if (isRealUserText(msg) && (acceptedUserTextTurns = acceptedUserTextTurns + 1) >= maxUserTextTurns) {
                        return new WalkBackResult(acceptedPriorIdx, acceptedUserTextTurns, acceptedMessageCount, "userTextTargetMet");
                    }
                    i--;
                }
            }
        }
        return new WalkBackResult(acceptedPriorIdx, acceptedUserTextTurns, acceptedMessageCount, "reachedStart");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0103  */
    public final WarmUpTrim trimWarmUpToFit(List<LLMMessage> warmUp, List<LLMMessage> rest, String summaryText, Function0<Integer> warmUpBudget) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(warmUp, "warmUp");
        Intrinsics.checkNotNullParameter(rest, "rest");
        Intrinsics.checkNotNullParameter(summaryText, "summaryText");
        Intrinsics.checkNotNullParameter(warmUpBudget, "warmUpBudget");
        if (warmUp.isEmpty()) {
            return new WarmUpTrim(warmUp, true);
        }
        Integer num = (Integer) warmUpBudget.invoke();
        if (num == null) {
            return new WarmUpTrim(warmUp, false);
        }
        int budget = num.intValue();
        int restTokens = ContextSizeMeter.estimateTokens$default(ContextSizeMeter.INSTANCE, rest, false, 2, (Object) null) + ContextSizeMeter.INSTANCE.estimateTokens(summaryText);
        if (ContextSizeMeter.estimateTokens$default(ContextSizeMeter.INSTANCE, warmUp, false, 2, (Object) null) + restTokens < budget) {
            return new WarmUpTrim(warmUp, true);
        }
        ContextSizeMeter contextSizeMeter = ContextSizeMeter.INSTANCE;
        List<LLMMessage> $this$map$iv = warmUp;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            LLMMessage it = (LLMMessage) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(ContextSizeMeter.estimateTokens$default(ContextSizeMeter.INSTANCE, CollectionsKt.listOf(it), false, 2, (Object) null)));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        List<LLMMessage> $this$map$iv2 = warmUp;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            LLMMessage m = (LLMMessage) item$iv$iv2;
            if (m.getRole() == LLMMessage.Role.USER) {
                Iterable $this$none$iv = m.getContentParts();
                if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                    z2 = true;
                } else {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv = it2.next();
                        Iterable $this$none$iv2 = $this$none$iv;
                        AgentContentPart it3 = (AgentContentPart) element$iv;
                        if (it3 instanceof AgentContentPart.ToolResult) {
                            z2 = false;
                            break;
                        }
                        $this$none$iv = $this$none$iv2;
                    }
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            destination$iv$iv2.add(Boolean.valueOf(z));
        }
        int drop = contextSizeMeter.warmUpDrop(arrayList, (List) destination$iv$iv2, restTokens, budget);
        AppLogger.INSTANCE.info("ChatViewModel", "[CtxMeter] warmup trimmed to fit: kept " + (warmUp.size() - drop) + "/" + warmUp.size() + " message(s) (budget=" + budget + " raw tokens)");
        return new WarmUpTrim(CollectionsKt.drop(warmUp, drop), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List auditOutgoingPayload$default(RequestContextBuilder requestContextBuilder, List list, Function0 function0, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = null;
        }
        return requestContextBuilder.auditOutgoingPayload(list, function0, list2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<LLMMessage> auditOutgoingPayload(List<LLMMessage> messages, Function0<Integer> contextWindowTokens, List<PayloadFinding> findings) throws NoWhenBranchMatchedException {
        Quad quad;
        String str;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(contextWindowTokens, "contextWindowTokens");
        Integer num = (Integer) contextWindowTokens.invoke();
        int window = num != null ? num.intValue() : 0;
        Iterator it = messages.iterator();
        int i = 0;
        while (it.hasNext()) {
            int msgIdx = i;
            i++;
            LLMMessage msg = (LLMMessage) it.next();
            Iterator it2 = msg.getContentParts().iterator();
            while (it2.hasNext()) {
                AgentContentPart.ImageData imageData = (AgentContentPart) it2.next();
                if (imageData instanceof AgentContentPart.ImageData) {
                    quad = new Quad(base64Size(imageData.getData().length), BPETokenizer.INSTANCE.countImageTokens(imageData.getData()), "image", null);
                } else if (imageData instanceof AgentContentPart.ToolResult) {
                    byte[] imageData2 = ((AgentContentPart.ToolResult) imageData).getImageData();
                    int imgBytes = imageData2 != null ? imageData2.length : 0;
                    int length = ((AgentContentPart.ToolResult) imageData).getContent().length() + base64Size(imgBytes);
                    int iCountTokens = BPETokenizer.INSTANCE.countTokens(((AgentContentPart.ToolResult) imageData).getContent());
                    byte[] it3 = ((AgentContentPart.ToolResult) imageData).getImageData();
                    quad = new Quad(length, iCountTokens + (it3 != null ? BPETokenizer.INSTANCE.countImageTokens(it3) : 0), "tool_result", ((AgentContentPart.ToolResult) imageData).getId());
                } else if (imageData instanceof AgentContentPart.Text) {
                    quad = new Quad(((AgentContentPart.Text) imageData).getText().length(), BPETokenizer.INSTANCE.countTokens(((AgentContentPart.Text) imageData).getText()), "text", null);
                } else {
                    if (!(imageData instanceof AgentContentPart.ToolUse)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String raw = ((AgentContentPart.ToolUse) imageData).getInput().toString();
                    Intrinsics.checkNotNullExpressionValue(raw, "toString(...)");
                    quad = new Quad(raw.length(), BPETokenizer.INSTANCE.countTokens(raw), "tool_use", ((AgentContentPart.ToolUse) imageData).getId());
                }
                int bytes = quad.getA();
                int estTokens = quad.getB();
                String kind = quad.getC();
                String id = quad.getD();
                PayloadSizeAudit.Finding finding = PayloadSizeAudit.INSTANCE.audit(bytes, estTokens, window);
                if (finding.getSuspicious() || finding.getDangerous()) {
                    if (findings != null) {
                        findings.add(new PayloadFinding(msgIdx, kind, id, finding));
                    }
                    AppLogger appLogger = AppLogger.INSTANCE;
                    LLMMessage.Role role = msg.getRole();
                    String str2 = id == null ? "-" : id;
                    int bytes2 = finding.getBytes();
                    int estTokens2 = finding.getEstimatedTokens();
                    Iterator it4 = it;
                    int bytesPerToken = finding.getBytesPerToken();
                    int i2 = i;
                    boolean suspicious = finding.getSuspicious();
                    LLMMessage msg2 = msg;
                    boolean dangerous = finding.getDangerous();
                    if (finding.getDangerous()) {
                        str = " — this part alone could exhaust the window if measured as text; if the provider now 400s on context length the self-heal path ([T-android-context-overflow-selfheal]) will offload it.";
                    } else {
                        str = "";
                    }
                    appLogger.warning("ChatViewModel", "[PayloadAudit] GH#352 oversized part msgIdx=" + msgIdx + " role=" + role + " kind=" + kind + " id=" + str2 + " bytes=" + bytes2 + " estTokens=" + estTokens2 + " bytesPerToken=" + bytesPerToken + " window=" + window + " suspicious=" + suspicious + " dangerous=" + dangerous + str);
                    findings = findings;
                    it = it4;
                    i = i2;
                    msg = msg2;
                    it2 = it2;
                }
            }
        }
        return messages;
    }
}
