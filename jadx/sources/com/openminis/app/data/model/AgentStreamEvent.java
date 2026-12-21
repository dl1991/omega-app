package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentTypes.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent;", "", "<init>", "()V", "ContentBlockStart", "TextDelta", "ToolInputDelta", "ToolCallComplete", "Usage", "ThinkingDelta", "ReasoningContent", "Done", "Lcom/openminis/app/data/model/AgentStreamEvent$ContentBlockStart;", "Lcom/openminis/app/data/model/AgentStreamEvent$Done;", "Lcom/openminis/app/data/model/AgentStreamEvent$ReasoningContent;", "Lcom/openminis/app/data/model/AgentStreamEvent$TextDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent$ThinkingDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent$ToolCallComplete;", "Lcom/openminis/app/data/model/AgentStreamEvent$ToolInputDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent$Usage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentStreamEvent {
    public static final int $stable = 0;

    public /* synthetic */ AgentStreamEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AgentStreamEvent() {
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$ContentBlockStart;", "Lcom/openminis/app/data/model/AgentStreamEvent;", RootControl.KEY_START, "Lcom/openminis/app/data/model/AgentBlockStart;", "<init>", "(Lcom/openminis/app/data/model/AgentBlockStart;)V", "getStart", "()Lcom/openminis/app/data/model/AgentBlockStart;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ContentBlockStart extends AgentStreamEvent {
        public static final int $stable = 0;
        private final AgentBlockStart start;

        public static /* synthetic */ ContentBlockStart copy$default(ContentBlockStart contentBlockStart, AgentBlockStart agentBlockStart, int i, Object obj) {
            if ((i & 1) != 0) {
                agentBlockStart = contentBlockStart.start;
            }
            return contentBlockStart.copy(agentBlockStart);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AgentBlockStart getStart() {
            return this.start;
        }

        public final ContentBlockStart copy(AgentBlockStart start) {
            Intrinsics.checkNotNullParameter(start, "start");
            return new ContentBlockStart(start);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentBlockStart) && Intrinsics.areEqual(this.start, ((ContentBlockStart) other).start);
        }

        public int hashCode() {
            return this.start.hashCode();
        }

        public String toString() {
            return "ContentBlockStart(start=" + this.start + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentBlockStart(AgentBlockStart start) {
            super(null);
            Intrinsics.checkNotNullParameter(start, "start");
            this.start = start;
        }

        public final AgentBlockStart getStart() {
            return this.start;
        }
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$TextDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "delta", "", "<init>", "(Ljava/lang/String;)V", "getDelta", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TextDelta extends AgentStreamEvent {
        public static final int $stable = 0;
        private final String delta;

        public static /* synthetic */ TextDelta copy$default(TextDelta textDelta, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textDelta.delta;
            }
            return textDelta.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDelta() {
            return this.delta;
        }

        public final TextDelta copy(String delta) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            return new TextDelta(delta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextDelta) && Intrinsics.areEqual(this.delta, ((TextDelta) other).delta);
        }

        public int hashCode() {
            return this.delta.hashCode();
        }

        public String toString() {
            return "TextDelta(delta=" + this.delta + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextDelta(String delta) {
            super(null);
            Intrinsics.checkNotNullParameter(delta, "delta");
            this.delta = delta;
        }

        public final String getDelta() {
            return this.delta;
        }
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$ToolInputDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent;", HintConstants.AUTOFILL_HINT_NAME, "", "accumulated", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getAccumulated", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolInputDelta extends AgentStreamEvent {
        public static final int $stable = 0;
        private final String accumulated;
        private final String name;

        public static /* synthetic */ ToolInputDelta copy$default(ToolInputDelta toolInputDelta, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolInputDelta.name;
            }
            if ((i & 2) != 0) {
                str2 = toolInputDelta.accumulated;
            }
            return toolInputDelta.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccumulated() {
            return this.accumulated;
        }

        public final ToolInputDelta copy(String name, String accumulated) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(accumulated, "accumulated");
            return new ToolInputDelta(name, accumulated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolInputDelta)) {
                return false;
            }
            ToolInputDelta toolInputDelta = (ToolInputDelta) other;
            return Intrinsics.areEqual(this.name, toolInputDelta.name) && Intrinsics.areEqual(this.accumulated, toolInputDelta.accumulated);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.accumulated.hashCode();
        }

        public String toString() {
            return "ToolInputDelta(name=" + this.name + ", accumulated=" + this.accumulated + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolInputDelta(String name, String accumulated) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(accumulated, "accumulated");
            this.name = name;
            this.accumulated = accumulated;
        }

        public final String getAccumulated() {
            return this.accumulated;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$ToolCallComplete;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "args", "Lorg/json/JSONObject;", "metadata", "Lcom/openminis/app/data/model/ToolCallMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/openminis/app/data/model/ToolCallMetadata;)V", "getId", "()Ljava/lang/String;", "getName", "getArgs", "()Lorg/json/JSONObject;", "getMetadata", "()Lcom/openminis/app/data/model/ToolCallMetadata;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolCallComplete extends AgentStreamEvent {
        public static final int $stable = 8;
        private final JSONObject args;
        private final String id;
        private final ToolCallMetadata metadata;
        private final String name;

        public static /* synthetic */ ToolCallComplete copy$default(ToolCallComplete toolCallComplete, String str, String str2, JSONObject jSONObject, ToolCallMetadata toolCallMetadata, int i, Object obj) {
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
                toolCallMetadata = toolCallComplete.metadata;
            }
            return toolCallComplete.copy(str, str2, jSONObject, toolCallMetadata);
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
        public final ToolCallMetadata getMetadata() {
            return this.metadata;
        }

        public final ToolCallComplete copy(String id, String name, JSONObject args, ToolCallMetadata metadata) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            return new ToolCallComplete(id, name, args, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolCallComplete)) {
                return false;
            }
            ToolCallComplete toolCallComplete = (ToolCallComplete) other;
            return Intrinsics.areEqual(this.id, toolCallComplete.id) && Intrinsics.areEqual(this.name, toolCallComplete.name) && Intrinsics.areEqual(this.args, toolCallComplete.args) && Intrinsics.areEqual(this.metadata, toolCallComplete.metadata);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.args.hashCode()) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode());
        }

        public String toString() {
            return "ToolCallComplete(id=" + this.id + ", name=" + this.name + ", args=" + this.args + ", metadata=" + this.metadata + ")";
        }

        public /* synthetic */ ToolCallComplete(String str, String str2, JSONObject jSONObject, ToolCallMetadata toolCallMetadata, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, jSONObject, (i & 8) != 0 ? null : toolCallMetadata);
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

        public final ToolCallMetadata getMetadata() {
            return this.metadata;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolCallComplete(String id, String name, JSONObject args, ToolCallMetadata metadata) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            this.id = id;
            this.name = name;
            this.args = args;
            this.metadata = metadata;
        }
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$Usage;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "usage", "Lcom/openminis/app/data/model/LLMUsage;", "<init>", "(Lcom/openminis/app/data/model/LLMUsage;)V", "getUsage", "()Lcom/openminis/app/data/model/LLMUsage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Usage extends AgentStreamEvent {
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

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$ThinkingDelta;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "delta", "", "<init>", "(Ljava/lang/String;)V", "getDelta", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ThinkingDelta extends AgentStreamEvent {
        public static final int $stable = 0;
        private final String delta;

        public static /* synthetic */ ThinkingDelta copy$default(ThinkingDelta thinkingDelta, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thinkingDelta.delta;
            }
            return thinkingDelta.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDelta() {
            return this.delta;
        }

        public final ThinkingDelta copy(String delta) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            return new ThinkingDelta(delta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThinkingDelta) && Intrinsics.areEqual(this.delta, ((ThinkingDelta) other).delta);
        }

        public int hashCode() {
            return this.delta.hashCode();
        }

        public String toString() {
            return "ThinkingDelta(delta=" + this.delta + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThinkingDelta(String delta) {
            super(null);
            Intrinsics.checkNotNullParameter(delta, "delta");
            this.delta = delta;
        }

        public final String getDelta() {
            return this.delta;
        }
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$ReasoningContent;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "content", "", "<init>", "(Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReasoningContent extends AgentStreamEvent {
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

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/model/AgentStreamEvent$Done;", "Lcom/openminis/app/data/model/AgentStreamEvent;", "stopReason", "Lcom/openminis/app/data/model/AgentStopReason;", "<init>", "(Lcom/openminis/app/data/model/AgentStopReason;)V", "getStopReason", "()Lcom/openminis/app/data/model/AgentStopReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done extends AgentStreamEvent {
        public static final int $stable = 0;
        private final AgentStopReason stopReason;

        public static /* synthetic */ Done copy$default(Done done, AgentStopReason agentStopReason, int i, Object obj) {
            if ((i & 1) != 0) {
                agentStopReason = done.stopReason;
            }
            return done.copy(agentStopReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AgentStopReason getStopReason() {
            return this.stopReason;
        }

        public final Done copy(AgentStopReason stopReason) {
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            return new Done(stopReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Done) && this.stopReason == ((Done) other).stopReason;
        }

        public int hashCode() {
            return this.stopReason.hashCode();
        }

        public String toString() {
            return "Done(stopReason=" + this.stopReason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Done(AgentStopReason stopReason) {
            super(null);
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            this.stopReason = stopReason;
        }

        public final AgentStopReason getStopReason() {
            return this.stopReason;
        }
    }
}
