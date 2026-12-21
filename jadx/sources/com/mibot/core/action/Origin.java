package com.mibot.core.action;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Origin.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000f2\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/Origin;", "", "step", "", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", ExifInterface.TAG_MODEL, "Batch", "Script", "Replay", "McpTool", "Companion", "Lcom/mibot/core/action/Origin$Batch;", "Lcom/mibot/core/action/Origin$McpTool;", "Lcom/mibot/core/action/Origin$Model;", "Lcom/mibot/core/action/Origin$Replay;", "Lcom/mibot/core/action/Origin$Script;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Origin {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final long SCRIPT_ACTION_CAP_MS = 40000;

    OriginPolicy getPolicy();

    int getStep();

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/Origin$Model;", "Lcom/mibot/core/action/Origin;", "step", "", "<init>", "(I)V", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Model implements Origin {
        private final int step;

        public static /* synthetic */ Model copy$default(Model model, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = model.step;
            }
            return model.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final Model copy(int step) {
            return new Model(step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && this.step == ((Model) other).step;
        }

        public int hashCode() {
            return Integer.hashCode(this.step);
        }

        public String toString() {
            return "Model(step=" + this.step + ")";
        }

        public Model(int step) {
            this.step = step;
        }

        @Override // com.mibot.core.action.Origin
        public int getStep() {
            return this.step;
        }

        @Override // com.mibot.core.action.Origin
        public OriginPolicy getPolicy() {
            return Companion.MODEL;
        }
    }

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/Origin$Batch;", "Lcom/mibot/core/action/Origin;", "step", "", "<init>", "(I)V", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Batch implements Origin {
        private final int step;

        public static /* synthetic */ Batch copy$default(Batch batch, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = batch.step;
            }
            return batch.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final Batch copy(int step) {
            return new Batch(step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Batch) && this.step == ((Batch) other).step;
        }

        public int hashCode() {
            return Integer.hashCode(this.step);
        }

        public String toString() {
            return "Batch(step=" + this.step + ")";
        }

        public Batch(int step) {
            this.step = step;
        }

        @Override // com.mibot.core.action.Origin
        public int getStep() {
            return this.step;
        }

        @Override // com.mibot.core.action.Origin
        public OriginPolicy getPolicy() {
            return Companion.BATCH;
        }
    }

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/Origin$Script;", "Lcom/mibot/core/action/Origin;", "step", "", "<init>", "(I)V", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Script implements Origin {
        private final int step;

        public static /* synthetic */ Script copy$default(Script script, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = script.step;
            }
            return script.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final Script copy(int step) {
            return new Script(step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Script) && this.step == ((Script) other).step;
        }

        public int hashCode() {
            return Integer.hashCode(this.step);
        }

        public String toString() {
            return "Script(step=" + this.step + ")";
        }

        public Script(int step) {
            this.step = step;
        }

        @Override // com.mibot.core.action.Origin
        public int getStep() {
            return this.step;
        }

        @Override // com.mibot.core.action.Origin
        public OriginPolicy getPolicy() {
            return Companion.SCRIPT;
        }
    }

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/action/Origin$Replay;", "Lcom/mibot/core/action/Origin;", "<init>", "()V", "step", "", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Replay implements Origin {
        public static final Replay INSTANCE = new Replay();
        private static final int step = 0;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Replay)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 753078006;
        }

        public String toString() {
            return "Replay";
        }

        private Replay() {
        }

        @Override // com.mibot.core.action.Origin
        public int getStep() {
            return step;
        }

        @Override // com.mibot.core.action.Origin
        public OriginPolicy getPolicy() {
            return Companion.REPLAY;
        }
    }

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/Origin$McpTool;", "Lcom/mibot/core/action/Origin;", "step", "", "<init>", "(I)V", "getStep", "()I", "policy", "Lcom/mibot/core/action/OriginPolicy;", "getPolicy", "()Lcom/mibot/core/action/OriginPolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class McpTool implements Origin {
        private final int step;

        public static /* synthetic */ McpTool copy$default(McpTool mcpTool, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mcpTool.step;
            }
            return mcpTool.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final McpTool copy(int step) {
            return new McpTool(step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof McpTool) && this.step == ((McpTool) other).step;
        }

        public int hashCode() {
            return Integer.hashCode(this.step);
        }

        public String toString() {
            return "McpTool(step=" + this.step + ")";
        }

        public McpTool(int step) {
            this.step = step;
        }

        @Override // com.mibot.core.action.Origin
        public int getStep() {
            return this.step;
        }

        @Override // com.mibot.core.action.Origin
        public OriginPolicy getPolicy() {
            return Companion.MCP_TOOL;
        }
    }

    /* JADX INFO: compiled from: Origin.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/action/Origin$Companion;", "", "<init>", "()V", "SCRIPT_ACTION_CAP_MS", "", "MODEL", "Lcom/mibot/core/action/OriginPolicy;", "BATCH", "SCRIPT", "REPLAY", "MCP_TOOL", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final long SCRIPT_ACTION_CAP_MS = 40000;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final OriginPolicy MODEL = new OriginPolicy("model", true, false, false, false, false, false, null, Frames.Caller, true, true, RefusalStyle.Model);
        private static final OriginPolicy BATCH = new OriginPolicy("batch", false, true, true, false, false, false, null, Frames.WhenChanged, true, false, RefusalStyle.Code);
        private static final OriginPolicy SCRIPT = new OriginPolicy("script", false, true, true, false, false, true, 40000L, Frames.WhenChanged, false, false, RefusalStyle.Script);
        private static final OriginPolicy REPLAY = new OriginPolicy("replay", false, false, true, true, true, false, null, Frames.None, true, false, RefusalStyle.Code);
        private static final OriginPolicy MCP_TOOL = new OriginPolicy("mcp_tool", false, true, true, true, false, false, null, Frames.None, false, true, RefusalStyle.Code);

        private Companion() {
        }
    }
}
