package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: LLMStreamChunk.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk;", "", "<init>", "()V", "Started", "Text", "Usage", "Finished", "ThinkingDelta", "ReasoningContent", "ToolUseStart", "ToolInputDelta", "ToolCallComplete", "MediaAttachment", "Lcom/openminis/app/data/model/LLMStreamChunk$Finished;", "Lcom/openminis/app/data/model/LLMStreamChunk$MediaAttachment;", "Lcom/openminis/app/data/model/LLMStreamChunk$ReasoningContent;", "Lcom/openminis/app/data/model/LLMStreamChunk$Started;", "Lcom/openminis/app/data/model/LLMStreamChunk$Text;", "Lcom/openminis/app/data/model/LLMStreamChunk$ThinkingDelta;", "Lcom/openminis/app/data/model/LLMStreamChunk$ToolCallComplete;", "Lcom/openminis/app/data/model/LLMStreamChunk$ToolInputDelta;", "Lcom/openminis/app/data/model/LLMStreamChunk$ToolUseStart;", "Lcom/openminis/app/data/model/LLMStreamChunk$Usage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LLMStreamChunk {
    public static final int $stable = 0;

    public /* synthetic */ LLMStreamChunk(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$Started;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started extends LLMStreamChunk {
        public static final int $stable = 0;
        public static final Started INSTANCE = new Started();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Started)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 4886886;
        }

        public String toString() {
            return "Started";
        }

        private Started() {
            super(null);
        }
    }

    private LLMStreamChunk() {
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$Text;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Text(text=" + this.text + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$Usage;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "usage", "Lcom/openminis/app/data/model/LLMUsage;", "<init>", "(Lcom/openminis/app/data/model/LLMUsage;)V", "getUsage", "()Lcom/openminis/app/data/model/LLMUsage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Usage extends LLMStreamChunk {
        public static final int $stable = 0;
        private final LLMUsage usage;

        public static /* synthetic */ Usage copy$default(Usage usage, LLMUsage lLMUsage, int i, Object obj) {
            if ((i & 1) != 0) {
                lLMUsage = usage.usage;
            }
            return usage.copy(lLMUsage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LLMUsage getUsage() {
            return this.usage;
        }

        public final Usage copy(LLMUsage usage) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            return new Usage(usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Usage) && Intrinsics.areEqual(this.usage, ((Usage) other).usage);
        }

        public int hashCode() {
            return this.usage.hashCode();
        }

        public String toString() {
            return "Usage(usage=" + this.usage + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Usage(LLMUsage usage) {
            super(null);
            Intrinsics.checkNotNullParameter(usage, "usage");
            this.usage = usage;
        }

        public final LLMUsage getUsage() {
            return this.usage;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$Finished;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "stopReason", "", "refusalCategory", "refusalExplanation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStopReason", "()Ljava/lang/String;", "getRefusalCategory", "getRefusalExplanation", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Finished extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String refusalCategory;
        private final String refusalExplanation;
        private final String stopReason;

        public static /* synthetic */ Finished copy$default(Finished finished, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = finished.stopReason;
            }
            if ((i & 2) != 0) {
                str2 = finished.refusalCategory;
            }
            if ((i & 4) != 0) {
                str3 = finished.refusalExplanation;
            }
            return finished.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopReason() {
            return this.stopReason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRefusalCategory() {
            return this.refusalCategory;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRefusalExplanation() {
            return this.refusalExplanation;
        }

        public final Finished copy(String stopReason, String refusalCategory, String refusalExplanation) {
            return new Finished(stopReason, refusalCategory, refusalExplanation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Finished)) {
                return false;
            }
            Finished finished = (Finished) other;
            return Intrinsics.areEqual(this.stopReason, finished.stopReason) && Intrinsics.areEqual(this.refusalCategory, finished.refusalCategory) && Intrinsics.areEqual(this.refusalExplanation, finished.refusalExplanation);
        }

        public int hashCode() {
            return ((((this.stopReason == null ? 0 : this.stopReason.hashCode()) * 31) + (this.refusalCategory == null ? 0 : this.refusalCategory.hashCode())) * 31) + (this.refusalExplanation != null ? this.refusalExplanation.hashCode() : 0);
        }

        public String toString() {
            return "Finished(stopReason=" + this.stopReason + ", refusalCategory=" + this.refusalCategory + ", refusalExplanation=" + this.refusalExplanation + ")";
        }

        public /* synthetic */ Finished(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getStopReason() {
            return this.stopReason;
        }

        public final String getRefusalCategory() {
            return this.refusalCategory;
        }

        public final String getRefusalExplanation() {
            return this.refusalExplanation;
        }

        public Finished(String stopReason, String refusalCategory, String refusalExplanation) {
            super(null);
            this.stopReason = stopReason;
            this.refusalCategory = refusalCategory;
            this.refusalExplanation = refusalExplanation;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$ThinkingDelta;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ThinkingDelta extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String text;

        public static /* synthetic */ ThinkingDelta copy$default(ThinkingDelta thinkingDelta, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thinkingDelta.text;
            }
            return thinkingDelta.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final ThinkingDelta copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ThinkingDelta(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThinkingDelta) && Intrinsics.areEqual(this.text, ((ThinkingDelta) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "ThinkingDelta(text=" + this.text + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThinkingDelta(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$ReasoningContent;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "content", "", "<init>", "(Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReasoningContent extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String content;

        public static /* synthetic */ ReasoningContent copy$default(ReasoningContent reasoningContent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reasoningContent.content;
            }
            return reasoningContent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final ReasoningContent copy(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new ReasoningContent(content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasoningContent) && Intrinsics.areEqual(this.content, ((ReasoningContent) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        public String toString() {
            return "ReasoningContent(content=" + this.content + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasoningContent(String content) {
            super(null);
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$ToolUseStart;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolUseStart extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String id;
        private final String name;

        public static /* synthetic */ ToolUseStart copy$default(ToolUseStart toolUseStart, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolUseStart.id;
            }
            if ((i & 2) != 0) {
                str2 = toolUseStart.name;
            }
            return toolUseStart.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final ToolUseStart copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new ToolUseStart(id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolUseStart)) {
                return false;
            }
            ToolUseStart toolUseStart = (ToolUseStart) other;
            return Intrinsics.areEqual(this.id, toolUseStart.id) && Intrinsics.areEqual(this.name, toolUseStart.name);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.name.hashCode();
        }

        public String toString() {
            return "ToolUseStart(id=" + this.id + ", name=" + this.name + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolUseStart(String id, String name) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$ToolInputDelta;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "id", "", "accumulated", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAccumulated", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolInputDelta extends LLMStreamChunk {
        public static final int $stable = 0;
        private final String accumulated;
        private final String id;

        public static /* synthetic */ ToolInputDelta copy$default(ToolInputDelta toolInputDelta, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolInputDelta.id;
            }
            if ((i & 2) != 0) {
                str2 = toolInputDelta.accumulated;
            }
            return toolInputDelta.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccumulated() {
            return this.accumulated;
        }

        public final ToolInputDelta copy(String id, String accumulated) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accumulated, "accumulated");
            return new ToolInputDelta(id, accumulated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolInputDelta)) {
                return false;
            }
            ToolInputDelta toolInputDelta = (ToolInputDelta) other;
            return Intrinsics.areEqual(this.id, toolInputDelta.id) && Intrinsics.areEqual(this.accumulated, toolInputDelta.accumulated);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.accumulated.hashCode();
        }

        public String toString() {
            return "ToolInputDelta(id=" + this.id + ", accumulated=" + this.accumulated + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolInputDelta(String id, String accumulated) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accumulated, "accumulated");
            this.id = id;
            this.accumulated = accumulated;
        }

        public final String getAccumulated() {
            return this.accumulated;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$ToolCallComplete;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "args", "Lorg/json/JSONObject;", "thoughtSignature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getArgs", "()Lorg/json/JSONObject;", "getThoughtSignature", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolCallComplete extends LLMStreamChunk {
        public static final int $stable = 8;
        private final JSONObject args;
        private final String id;
        private final String name;
        private final String thoughtSignature;

        public static /* synthetic */ ToolCallComplete copy$default(ToolCallComplete toolCallComplete, String str, String str2, JSONObject jSONObject, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolCallComplete.id;
            }
            if ((i & 2) != 0) {
                str2 = toolCallComplete.name;
            }
            if ((i & 4) != 0) {
                jSONObject = toolCallComplete.args;
            }
            if ((i & 8) != 0) {
                str3 = toolCallComplete.thoughtSignature;
            }
            return toolCallComplete.copy(str, str2, jSONObject, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JSONObject getArgs() {
            return this.args;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        public final ToolCallComplete copy(String id, String name, JSONObject args, String thoughtSignature) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            return new ToolCallComplete(id, name, args, thoughtSignature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolCallComplete)) {
                return false;
            }
            ToolCallComplete toolCallComplete = (ToolCallComplete) other;
            return Intrinsics.areEqual(this.id, toolCallComplete.id) && Intrinsics.areEqual(this.name, toolCallComplete.name) && Intrinsics.areEqual(this.args, toolCallComplete.args) && Intrinsics.areEqual(this.thoughtSignature, toolCallComplete.thoughtSignature);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.args.hashCode()) * 31) + (this.thoughtSignature == null ? 0 : this.thoughtSignature.hashCode());
        }

        public String toString() {
            return "ToolCallComplete(id=" + this.id + ", name=" + this.name + ", args=" + this.args + ", thoughtSignature=" + this.thoughtSignature + ")";
        }

        public /* synthetic */ ToolCallComplete(String str, String str2, JSONObject jSONObject, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, jSONObject, (i & 8) != 0 ? null : str3);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final JSONObject getArgs() {
            return this.args;
        }

        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolCallComplete(String id, String name, JSONObject args, String thoughtSignature) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            this.id = id;
            this.name = name;
            this.args = args;
            this.thoughtSignature = thoughtSignature;
        }
    }

    /* JADX INFO: compiled from: LLMStreamChunk.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/model/LLMStreamChunk$MediaAttachment;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "attachment", "Lcom/openminis/app/data/model/LLMMediaAttachment;", "<init>", "(Lcom/openminis/app/data/model/LLMMediaAttachment;)V", "getAttachment", "()Lcom/openminis/app/data/model/LLMMediaAttachment;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MediaAttachment extends LLMStreamChunk {
        public static final int $stable = 8;
        private final LLMMediaAttachment attachment;

        public static /* synthetic */ MediaAttachment copy$default(MediaAttachment mediaAttachment, LLMMediaAttachment lLMMediaAttachment, int i, Object obj) {
            if ((i & 1) != 0) {
                lLMMediaAttachment = mediaAttachment.attachment;
            }
            return mediaAttachment.copy(lLMMediaAttachment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LLMMediaAttachment getAttachment() {
            return this.attachment;
        }

        public final MediaAttachment copy(LLMMediaAttachment attachment) {
            Intrinsics.checkNotNullParameter(attachment, "attachment");
            return new MediaAttachment(attachment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MediaAttachment) && Intrinsics.areEqual(this.attachment, ((MediaAttachment) other).attachment);
        }

        public int hashCode() {
            return this.attachment.hashCode();
        }

        public String toString() {
            return "MediaAttachment(attachment=" + this.attachment + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MediaAttachment(LLMMediaAttachment attachment) {
            super(null);
            Intrinsics.checkNotNullParameter(attachment, "attachment");
            this.attachment = attachment;
        }

        public final LLMMediaAttachment getAttachment() {
            return this.attachment;
        }
    }
}
