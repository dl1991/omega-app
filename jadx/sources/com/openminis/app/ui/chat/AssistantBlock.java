package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0089\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00102\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u00067"}, d2 = {"Lcom/openminis/app/ui/chat/AssistantBlock;", "", "id", "", "kind", "content", "toolStatus", "Lcom/openminis/app/ui/chat/ToolBlockStatus;", "toolTitle", "toolName", "toolArgs", "durationMs", "", "startTimeMs", "browserURL", "imageFilePath", "thoughtSignature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/chat/ToolBlockStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKind", "getContent", "getToolStatus", "()Lcom/openminis/app/ui/chat/ToolBlockStatus;", "getToolTitle", "getToolName", "getToolArgs", "getDurationMs", "()J", "getStartTimeMs", "getBrowserURL", "getImageFilePath", "getThoughtSignature", "isText", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AssistantBlock {
    public static final int $stable = 0;
    private final String browserURL;
    private final String content;
    private final long durationMs;
    private final String id;
    private final String imageFilePath;
    private final String kind;
    private final long startTimeMs;
    private final String thoughtSignature;
    private final String toolArgs;
    private final String toolName;
    private final ToolBlockStatus toolStatus;
    private final String toolTitle;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBrowserURL() {
        return this.browserURL;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getThoughtSignature() {
        return this.thoughtSignature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ToolBlockStatus getToolStatus() {
        return this.toolStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToolTitle() {
        return this.toolTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getToolName() {
        return this.toolName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToolArgs() {
        return this.toolArgs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public final AssistantBlock copy(String id, String kind, String content, ToolBlockStatus toolStatus, String toolTitle, String toolName, String toolArgs, long durationMs, long startTimeMs, String browserURL, String imageFilePath, String thoughtSignature) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(toolArgs, "toolArgs");
        return new AssistantBlock(id, kind, content, toolStatus, toolTitle, toolName, toolArgs, durationMs, startTimeMs, browserURL, imageFilePath, thoughtSignature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssistantBlock)) {
            return false;
        }
        AssistantBlock assistantBlock = (AssistantBlock) other;
        return Intrinsics.areEqual(this.id, assistantBlock.id) && Intrinsics.areEqual(this.kind, assistantBlock.kind) && Intrinsics.areEqual(this.content, assistantBlock.content) && this.toolStatus == assistantBlock.toolStatus && Intrinsics.areEqual(this.toolTitle, assistantBlock.toolTitle) && Intrinsics.areEqual(this.toolName, assistantBlock.toolName) && Intrinsics.areEqual(this.toolArgs, assistantBlock.toolArgs) && this.durationMs == assistantBlock.durationMs && this.startTimeMs == assistantBlock.startTimeMs && Intrinsics.areEqual(this.browserURL, assistantBlock.browserURL) && Intrinsics.areEqual(this.imageFilePath, assistantBlock.imageFilePath) && Intrinsics.areEqual(this.thoughtSignature, assistantBlock.thoughtSignature);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.content.hashCode()) * 31) + (this.toolStatus == null ? 0 : this.toolStatus.hashCode())) * 31) + this.toolTitle.hashCode()) * 31) + this.toolName.hashCode()) * 31) + this.toolArgs.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.startTimeMs)) * 31) + (this.browserURL == null ? 0 : this.browserURL.hashCode())) * 31) + (this.imageFilePath == null ? 0 : this.imageFilePath.hashCode())) * 31) + (this.thoughtSignature != null ? this.thoughtSignature.hashCode() : 0);
    }

    public String toString() {
        return "AssistantBlock(id=" + this.id + ", kind=" + this.kind + ", content=" + this.content + ", toolStatus=" + this.toolStatus + ", toolTitle=" + this.toolTitle + ", toolName=" + this.toolName + ", toolArgs=" + this.toolArgs + ", durationMs=" + this.durationMs + ", startTimeMs=" + this.startTimeMs + ", browserURL=" + this.browserURL + ", imageFilePath=" + this.imageFilePath + ", thoughtSignature=" + this.thoughtSignature + ")";
    }

    public AssistantBlock(String id, String kind, String content, ToolBlockStatus toolStatus, String toolTitle, String toolName, String toolArgs, long durationMs, long startTimeMs, String browserURL, String imageFilePath, String thoughtSignature) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(toolArgs, "toolArgs");
        this.id = id;
        this.kind = kind;
        this.content = content;
        this.toolStatus = toolStatus;
        this.toolTitle = toolTitle;
        this.toolName = toolName;
        this.toolArgs = toolArgs;
        this.durationMs = durationMs;
        this.startTimeMs = startTimeMs;
        this.browserURL = browserURL;
        this.imageFilePath = imageFilePath;
        this.thoughtSignature = thoughtSignature;
    }

    public /* synthetic */ AssistantBlock(String str, String str2, String str3, ToolBlockStatus toolBlockStatus, String str4, String str5, String str6, long j, long j2, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : toolBlockStatus, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? 0L : j, (i & 256) != 0 ? 0L : j2, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9);
    }

    public final String getId() {
        return this.id;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getContent() {
        return this.content;
    }

    public final ToolBlockStatus getToolStatus() {
        return this.toolStatus;
    }

    public final String getToolTitle() {
        return this.toolTitle;
    }

    public final String getToolName() {
        return this.toolName;
    }

    public final String getToolArgs() {
        return this.toolArgs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public final String getBrowserURL() {
        return this.browserURL;
    }

    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    public final String getThoughtSignature() {
        return this.thoughtSignature;
    }

    public final boolean isText() {
        return Intrinsics.areEqual(this.kind, "text");
    }
}
