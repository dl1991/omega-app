package com.openminis.app.provider.thinking;

import com.openminis.app.data.model.ThinkingLevel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingWireFormat.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\u0082\u0001\u000b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "", "OmitEverything", "ReasoningEffort", "ReasoningEffortNested", "DeepSeekSibling", "QwenDual", "AnthropicThinking", "GeminiBudget", "GeminiThinkingLevel", "BooleanToggle", "ExtraBodyToggle", "CustomPath", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$AnthropicThinking;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$BooleanToggle;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$CustomPath;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$DeepSeekSibling;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ExtraBodyToggle;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$GeminiBudget;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$GeminiThinkingLevel;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$OmitEverything;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$QwenDual;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ReasoningEffort;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ReasoningEffortNested;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ThinkingWireFormat {

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$OmitEverything;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OmitEverything implements ThinkingWireFormat {
        public static final int $stable = 0;
        public static final OmitEverything INSTANCE = new OmitEverything();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OmitEverything)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1366030983;
        }

        public String toString() {
            return "OmitEverything";
        }

        private OmitEverything() {
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ReasoningEffort;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "offValue", "", "<init>", "(Ljava/lang/String;)V", "getOffValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReasoningEffort implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final String offValue;

        public static /* synthetic */ ReasoningEffort copy$default(ReasoningEffort reasoningEffort, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reasoningEffort.offValue;
            }
            return reasoningEffort.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOffValue() {
            return this.offValue;
        }

        public final ReasoningEffort copy(String offValue) {
            return new ReasoningEffort(offValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasoningEffort) && Intrinsics.areEqual(this.offValue, ((ReasoningEffort) other).offValue);
        }

        public int hashCode() {
            if (this.offValue == null) {
                return 0;
            }
            return this.offValue.hashCode();
        }

        public String toString() {
            return "ReasoningEffort(offValue=" + this.offValue + ")";
        }

        public ReasoningEffort(String offValue) {
            this.offValue = offValue;
        }

        public final String getOffValue() {
            return this.offValue;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ReasoningEffortNested;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "offValue", "", "<init>", "(Ljava/lang/String;)V", "getOffValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReasoningEffortNested implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final String offValue;

        public static /* synthetic */ ReasoningEffortNested copy$default(ReasoningEffortNested reasoningEffortNested, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reasoningEffortNested.offValue;
            }
            return reasoningEffortNested.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOffValue() {
            return this.offValue;
        }

        public final ReasoningEffortNested copy(String offValue) {
            return new ReasoningEffortNested(offValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasoningEffortNested) && Intrinsics.areEqual(this.offValue, ((ReasoningEffortNested) other).offValue);
        }

        public int hashCode() {
            if (this.offValue == null) {
                return 0;
            }
            return this.offValue.hashCode();
        }

        public String toString() {
            return "ReasoningEffortNested(offValue=" + this.offValue + ")";
        }

        public ReasoningEffortNested(String offValue) {
            this.offValue = offValue;
        }

        public final String getOffValue() {
            return this.offValue;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$DeepSeekSibling;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepSeekSibling implements ThinkingWireFormat {
        public static final int $stable = 0;
        public static final DeepSeekSibling INSTANCE = new DeepSeekSibling();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeepSeekSibling)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1058567827;
        }

        public String toString() {
            return "DeepSeekSibling";
        }

        private DeepSeekSibling() {
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$QwenDual;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QwenDual implements ThinkingWireFormat {
        public static final int $stable = 0;
        public static final QwenDual INSTANCE = new QwenDual();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QwenDual)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 818516502;
        }

        public String toString() {
            return "QwenDual";
        }

        private QwenDual() {
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$AnthropicThinking;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "style", "Lcom/openminis/app/provider/thinking/AnthropicThinkingStyle;", "<init>", "(Lcom/openminis/app/provider/thinking/AnthropicThinkingStyle;)V", "getStyle", "()Lcom/openminis/app/provider/thinking/AnthropicThinkingStyle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AnthropicThinking implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final AnthropicThinkingStyle style;

        public static /* synthetic */ AnthropicThinking copy$default(AnthropicThinking anthropicThinking, AnthropicThinkingStyle anthropicThinkingStyle, int i, Object obj) {
            if ((i & 1) != 0) {
                anthropicThinkingStyle = anthropicThinking.style;
            }
            return anthropicThinking.copy(anthropicThinkingStyle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnthropicThinkingStyle getStyle() {
            return this.style;
        }

        public final AnthropicThinking copy(AnthropicThinkingStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            return new AnthropicThinking(style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnthropicThinking) && this.style == ((AnthropicThinking) other).style;
        }

        public int hashCode() {
            return this.style.hashCode();
        }

        public String toString() {
            return "AnthropicThinking(style=" + this.style + ")";
        }

        public AnthropicThinking(AnthropicThinkingStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.style = style;
        }

        public final AnthropicThinkingStyle getStyle() {
            return this.style;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$GeminiBudget;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "floor", "", "canDisable", "", "<init>", "(IZ)V", "getFloor", "()I", "getCanDisable", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GeminiBudget implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final boolean canDisable;
        private final int floor;

        public static /* synthetic */ GeminiBudget copy$default(GeminiBudget geminiBudget, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = geminiBudget.floor;
            }
            if ((i2 & 2) != 0) {
                z = geminiBudget.canDisable;
            }
            return geminiBudget.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFloor() {
            return this.floor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getCanDisable() {
            return this.canDisable;
        }

        public final GeminiBudget copy(int floor, boolean canDisable) {
            return new GeminiBudget(floor, canDisable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeminiBudget)) {
                return false;
            }
            GeminiBudget geminiBudget = (GeminiBudget) other;
            return this.floor == geminiBudget.floor && this.canDisable == geminiBudget.canDisable;
        }

        public int hashCode() {
            return (Integer.hashCode(this.floor) * 31) + Boolean.hashCode(this.canDisable);
        }

        public String toString() {
            return "GeminiBudget(floor=" + this.floor + ", canDisable=" + this.canDisable + ")";
        }

        public GeminiBudget(int floor, boolean canDisable) {
            this.floor = floor;
            this.canDisable = canDisable;
        }

        public final boolean getCanDisable() {
            return this.canDisable;
        }

        public final int getFloor() {
            return this.floor;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$GeminiThinkingLevel;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GeminiThinkingLevel implements ThinkingWireFormat {
        public static final int $stable = 0;
        public static final GeminiThinkingLevel INSTANCE = new GeminiThinkingLevel();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeminiThinkingLevel)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -599500044;
        }

        public String toString() {
            return "GeminiThinkingLevel";
        }

        private GeminiThinkingLevel() {
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$BooleanToggle;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "path", "", "<init>", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BooleanToggle implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final String path;

        public static /* synthetic */ BooleanToggle copy$default(BooleanToggle booleanToggle, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = booleanToggle.path;
            }
            return booleanToggle.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final BooleanToggle copy(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new BooleanToggle(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BooleanToggle) && Intrinsics.areEqual(this.path, ((BooleanToggle) other).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "BooleanToggle(path=" + this.path + ")";
        }

        public BooleanToggle(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$ExtraBodyToggle;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "path", "", "<init>", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExtraBodyToggle implements ThinkingWireFormat {
        public static final int $stable = 0;
        private final String path;

        public static /* synthetic */ ExtraBodyToggle copy$default(ExtraBodyToggle extraBodyToggle, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = extraBodyToggle.path;
            }
            return extraBodyToggle.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final ExtraBodyToggle copy(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new ExtraBodyToggle(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExtraBodyToggle) && Intrinsics.areEqual(this.path, ((ExtraBodyToggle) other).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "ExtraBodyToggle(path=" + this.path + ")";
        }

        public ExtraBodyToggle(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: ThinkingWireFormat.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingWireFormat$CustomPath;", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "path", "", "values", "", "Lcom/openminis/app/data/model/ThinkingLevel;", "offValue", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getValues", "()Ljava/util/Map;", "getOffValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CustomPath implements ThinkingWireFormat {
        public static final int $stable = 8;
        private final String offValue;
        private final String path;
        private final Map<ThinkingLevel, String> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CustomPath copy$default(CustomPath customPath, String str, Map map, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = customPath.path;
            }
            if ((i & 2) != 0) {
                map = customPath.values;
            }
            if ((i & 4) != 0) {
                str2 = customPath.offValue;
            }
            return customPath.copy(str, map, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final Map<ThinkingLevel, String> component2() {
            return this.values;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOffValue() {
            return this.offValue;
        }

        public final CustomPath copy(String path, Map<ThinkingLevel, String> values, String offValue) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(values, "values");
            return new CustomPath(path, values, offValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomPath)) {
                return false;
            }
            CustomPath customPath = (CustomPath) other;
            return Intrinsics.areEqual(this.path, customPath.path) && Intrinsics.areEqual(this.values, customPath.values) && Intrinsics.areEqual(this.offValue, customPath.offValue);
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + this.values.hashCode()) * 31) + (this.offValue == null ? 0 : this.offValue.hashCode());
        }

        public String toString() {
            return "CustomPath(path=" + this.path + ", values=" + this.values + ", offValue=" + this.offValue + ")";
        }

        public CustomPath(String path, Map<ThinkingLevel, String> values, String offValue) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(values, "values");
            this.path = path;
            this.values = values;
            this.offValue = offValue;
        }

        public final String getPath() {
            return this.path;
        }

        public final Map<ThinkingLevel, String> getValues() {
            return this.values;
        }

        public final String getOffValue() {
            return this.offValue;
        }
    }
}
