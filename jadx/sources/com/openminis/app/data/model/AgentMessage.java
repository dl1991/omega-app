package com.openminis.app.data.model;

import com.mibot.core.uistate.InterfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentTypes.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006)"}, d2 = {"Lcom/openminis/app/data/model/AgentMessage;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/data/model/AgentMessage$Role;", "parts", "", "Lcom/openminis/app/data/model/AgentContentPart;", "isInterrupted", "", "reasoningContent", "", "dbMessageId", "<init>", "(Lcom/openminis/app/data/model/AgentMessage$Role;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "getRole", "()Lcom/openminis/app/data/model/AgentMessage$Role;", "getParts", "()Ljava/util/List;", "setParts", "(Ljava/util/List;)V", "()Z", "setInterrupted", "(Z)V", "getReasoningContent", "()Ljava/lang/String;", "setReasoningContent", "(Ljava/lang/String;)V", "getDbMessageId", "setDbMessageId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Role", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgentMessage {
    public static final int $stable = 8;
    private String dbMessageId;
    private boolean isInterrupted;
    private List<? extends AgentContentPart> parts;
    private String reasoningContent;
    private final Role role;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgentMessage copy$default(AgentMessage agentMessage, Role role, List list, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            role = agentMessage.role;
        }
        if ((i & 2) != 0) {
            list = agentMessage.parts;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            z = agentMessage.isInterrupted;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str = agentMessage.reasoningContent;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = agentMessage.dbMessageId;
        }
        return agentMessage.copy(role, list2, z2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    public final List<AgentContentPart> component2() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsInterrupted() {
        return this.isInterrupted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDbMessageId() {
        return this.dbMessageId;
    }

    public final AgentMessage copy(Role role, List<? extends AgentContentPart> parts, boolean isInterrupted, String reasoningContent, String dbMessageId) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return new AgentMessage(role, parts, isInterrupted, reasoningContent, dbMessageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentMessage)) {
            return false;
        }
        AgentMessage agentMessage = (AgentMessage) other;
        return this.role == agentMessage.role && Intrinsics.areEqual(this.parts, agentMessage.parts) && this.isInterrupted == agentMessage.isInterrupted && Intrinsics.areEqual(this.reasoningContent, agentMessage.reasoningContent) && Intrinsics.areEqual(this.dbMessageId, agentMessage.dbMessageId);
    }

    public int hashCode() {
        return (((((((this.role.hashCode() * 31) + this.parts.hashCode()) * 31) + Boolean.hashCode(this.isInterrupted)) * 31) + (this.reasoningContent == null ? 0 : this.reasoningContent.hashCode())) * 31) + (this.dbMessageId != null ? this.dbMessageId.hashCode() : 0);
    }

    public String toString() {
        return "AgentMessage(role=" + this.role + ", parts=" + this.parts + ", isInterrupted=" + this.isInterrupted + ", reasoningContent=" + this.reasoningContent + ", dbMessageId=" + this.dbMessageId + ")";
    }

    public AgentMessage(Role role, List<? extends AgentContentPart> parts, boolean isInterrupted, String reasoningContent, String dbMessageId) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.role = role;
        this.parts = parts;
        this.isInterrupted = isInterrupted;
        this.reasoningContent = reasoningContent;
        this.dbMessageId = dbMessageId;
    }

    public /* synthetic */ AgentMessage(Role role, List list, boolean z, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(role, list, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }

    public final Role getRole() {
        return this.role;
    }

    public final List<AgentContentPart> getParts() {
        return this.parts;
    }

    public final void setParts(List<? extends AgentContentPart> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.parts = list;
    }

    public final boolean isInterrupted() {
        return this.isInterrupted;
    }

    public final void setInterrupted(boolean z) {
        this.isInterrupted = z;
    }

    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    public final void setReasoningContent(String str) {
        this.reasoningContent = str;
    }

    public final String getDbMessageId() {
        return this.dbMessageId;
    }

    public final void setDbMessageId(String str) {
        this.dbMessageId = str;
    }

    /* JADX INFO: compiled from: AgentTypes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/data/model/AgentMessage$Role;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "USER", "ASSISTANT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Role {
        USER("user"),
        ASSISTANT("assistant");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Role(String value) {
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }
    }
}
