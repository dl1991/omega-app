package com.mibot.core.action;

import com.mibot.core.gate.Irreversible;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ActionOutcome.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0007\b\tR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/action/ActionOutcome;", "", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "getBefore", "()Ljava/util/List;", "Refused", "Ran", "Cancelled", "Lcom/mibot/core/action/ActionOutcome$Cancelled;", "Lcom/mibot/core/action/ActionOutcome$Ran;", "Lcom/mibot/core/action/ActionOutcome$Refused;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ActionOutcome {
    List<GuardVerdict> getBefore();

    /* JADX INFO: compiled from: ActionOutcome.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/mibot/core/action/ActionOutcome$Refused;", "Lcom/mibot/core/action/ActionOutcome;", "code", "", "content", "Lkotlinx/serialization/json/JsonObject;", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "hit", "Lcom/mibot/core/gate/Irreversible;", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Lcom/mibot/core/gate/Irreversible;)V", "getCode", "()Ljava/lang/String;", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "getBefore", "()Ljava/util/List;", "getHit", "()Lcom/mibot/core/gate/Irreversible;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Refused implements ActionOutcome {
        private final List<GuardVerdict> before;
        private final String code;
        private final JsonObject content;
        private final Irreversible hit;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Refused copy$default(Refused refused, String str, JsonObject jsonObject, List list, Irreversible irreversible, int i, Object obj) {
            if ((i & 1) != 0) {
                str = refused.code;
            }
            if ((i & 2) != 0) {
                jsonObject = refused.content;
            }
            if ((i & 4) != 0) {
                list = refused.before;
            }
            if ((i & 8) != 0) {
                irreversible = refused.hit;
            }
            return refused.copy(str, jsonObject, list, irreversible);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonObject getContent() {
            return this.content;
        }

        public final List<GuardVerdict> component3() {
            return this.before;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Irreversible getHit() {
            return this.hit;
        }

        public final Refused copy(String code, JsonObject content, List<GuardVerdict> before, Irreversible hit) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(before, "before");
            return new Refused(code, content, before, hit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Refused)) {
                return false;
            }
            Refused refused = (Refused) other;
            return Intrinsics.areEqual(this.code, refused.code) && Intrinsics.areEqual(this.content, refused.content) && Intrinsics.areEqual(this.before, refused.before) && Intrinsics.areEqual(this.hit, refused.hit);
        }

        public int hashCode() {
            return (((((this.code.hashCode() * 31) + this.content.hashCode()) * 31) + this.before.hashCode()) * 31) + (this.hit == null ? 0 : this.hit.hashCode());
        }

        public String toString() {
            return "Refused(code=" + this.code + ", content=" + this.content + ", before=" + this.before + ", hit=" + this.hit + ")";
        }

        public Refused(String code, JsonObject content, List<GuardVerdict> before, Irreversible hit) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(before, "before");
            this.code = code;
            this.content = content;
            this.before = before;
            this.hit = hit;
        }

        public /* synthetic */ Refused(String str, JsonObject jsonObject, List list, Irreversible irreversible, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jsonObject, list, (i & 8) != 0 ? null : irreversible);
        }

        @Override // com.mibot.core.action.ActionOutcome
        public List<GuardVerdict> getBefore() {
            return this.before;
        }

        public final String getCode() {
            return this.code;
        }

        public final JsonObject getContent() {
            return this.content;
        }

        public final Irreversible getHit() {
            return this.hit;
        }
    }

    /* JADX INFO: compiled from: ActionOutcome.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jp\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\rHÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0017¨\u00067"}, d2 = {"Lcom/mibot/core/action/ActionOutcome$Ran;", "Lcom/mibot/core/action/ActionOutcome;", "exec", "Lcom/mibot/core/tool/ToolExecution;", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "after", "content", "Lkotlinx/serialization/json/JsonObject;", "durationMs", "", "shotId", "", "picture", "", "seen", "Lcom/mibot/core/uistate/ScreenSnapshot;", "<init>", "(Lcom/mibot/core/tool/ToolExecution;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/json/JsonObject;JLjava/lang/Integer;[BLcom/mibot/core/uistate/ScreenSnapshot;)V", "getExec", "()Lcom/mibot/core/tool/ToolExecution;", "getBefore", "()Ljava/util/List;", "getAfter", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "getDurationMs", "()J", "getShotId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPicture", "()[B", "getSeen", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "verdicts", "getVerdicts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/mibot/core/tool/ToolExecution;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/json/JsonObject;JLjava/lang/Integer;[BLcom/mibot/core/uistate/ScreenSnapshot;)Lcom/mibot/core/action/ActionOutcome$Ran;", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ran implements ActionOutcome {
        private final List<GuardVerdict> after;
        private final List<GuardVerdict> before;
        private final JsonObject content;
        private final long durationMs;
        private final ToolExecution exec;
        private final byte[] picture;
        private final ScreenSnapshot seen;
        private final Integer shotId;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ToolExecution getExec() {
            return this.exec;
        }

        public final List<GuardVerdict> component2() {
            return this.before;
        }

        public final List<GuardVerdict> component3() {
            return this.after;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final JsonObject getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getShotId() {
            return this.shotId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final byte[] getPicture() {
            return this.picture;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ScreenSnapshot getSeen() {
            return this.seen;
        }

        public final Ran copy(ToolExecution exec, List<GuardVerdict> before, List<GuardVerdict> after, JsonObject content, long durationMs, Integer shotId, byte[] picture, ScreenSnapshot seen) {
            Intrinsics.checkNotNullParameter(exec, "exec");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(after, "after");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Ran(exec, before, after, content, durationMs, shotId, picture, seen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ran)) {
                return false;
            }
            Ran ran = (Ran) other;
            return Intrinsics.areEqual(this.exec, ran.exec) && Intrinsics.areEqual(this.before, ran.before) && Intrinsics.areEqual(this.after, ran.after) && Intrinsics.areEqual(this.content, ran.content) && this.durationMs == ran.durationMs && Intrinsics.areEqual(this.shotId, ran.shotId) && Intrinsics.areEqual(this.picture, ran.picture) && Intrinsics.areEqual(this.seen, ran.seen);
        }

        public int hashCode() {
            return (((((((((((((this.exec.hashCode() * 31) + this.before.hashCode()) * 31) + this.after.hashCode()) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + (this.shotId == null ? 0 : this.shotId.hashCode())) * 31) + (this.picture == null ? 0 : Arrays.hashCode(this.picture))) * 31) + (this.seen != null ? this.seen.hashCode() : 0);
        }

        public String toString() {
            return "Ran(exec=" + this.exec + ", before=" + this.before + ", after=" + this.after + ", content=" + this.content + ", durationMs=" + this.durationMs + ", shotId=" + this.shotId + ", picture=" + Arrays.toString(this.picture) + ", seen=" + this.seen + ")";
        }

        public Ran(ToolExecution exec, List<GuardVerdict> before, List<GuardVerdict> after, JsonObject content, long durationMs, Integer shotId, byte[] picture, ScreenSnapshot seen) {
            Intrinsics.checkNotNullParameter(exec, "exec");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(after, "after");
            Intrinsics.checkNotNullParameter(content, "content");
            this.exec = exec;
            this.before = before;
            this.after = after;
            this.content = content;
            this.durationMs = durationMs;
            this.shotId = shotId;
            this.picture = picture;
            this.seen = seen;
        }

        public /* synthetic */ Ran(ToolExecution toolExecution, List list, List list2, JsonObject jsonObject, long j, Integer num, byte[] bArr, ScreenSnapshot screenSnapshot, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(toolExecution, list, list2, jsonObject, j, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : bArr, (i & 128) != 0 ? null : screenSnapshot);
        }

        public final List<GuardVerdict> getAfter() {
            return this.after;
        }

        @Override // com.mibot.core.action.ActionOutcome
        public List<GuardVerdict> getBefore() {
            return this.before;
        }

        public final JsonObject getContent() {
            return this.content;
        }

        public final ToolExecution getExec() {
            return this.exec;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final byte[] getPicture() {
            return this.picture;
        }

        public final ScreenSnapshot getSeen() {
            return this.seen;
        }

        public final Integer getShotId() {
            return this.shotId;
        }

        public final List<GuardVerdict> getVerdicts() {
            return CollectionsKt.plus((Collection) getBefore(), (Iterable) this.after);
        }
    }

    /* JADX INFO: compiled from: ActionOutcome.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/action/ActionOutcome$Cancelled;", "Lcom/mibot/core/action/ActionOutcome;", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "<init>", "(Ljava/util/List;)V", "getBefore", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled implements ActionOutcome {
        private final List<GuardVerdict> before;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Cancelled copy$default(Cancelled cancelled, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cancelled.before;
            }
            return cancelled.copy(list);
        }

        public final List<GuardVerdict> component1() {
            return this.before;
        }

        public final Cancelled copy(List<GuardVerdict> before) {
            Intrinsics.checkNotNullParameter(before, "before");
            return new Cancelled(before);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancelled) && Intrinsics.areEqual(this.before, ((Cancelled) other).before);
        }

        public int hashCode() {
            return this.before.hashCode();
        }

        public String toString() {
            return "Cancelled(before=" + this.before + ")";
        }

        public Cancelled(List<GuardVerdict> before) {
            Intrinsics.checkNotNullParameter(before, "before");
            this.before = before;
        }

        @Override // com.mibot.core.action.ActionOutcome
        public List<GuardVerdict> getBefore() {
            return this.before;
        }
    }
}
