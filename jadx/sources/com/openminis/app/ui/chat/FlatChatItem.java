package com.openminis.app.ui.chat;

import com.mibot.core.uistate.UiStates;
import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.ui.chat.share.ChatShareContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatFlatItems.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u000e\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u000e\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem;", "", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "contentType", "getContentType", "UserBubble", "AssistantHeader", "ScheduledTaskCardItem", "AgentCallbackCard", "AssistantText", "AssistantMarkdownBlock", "AssistantThinking", "AssistantToolUse", "AssistantToolGroup", "AssistantInfo", "AssistantTyping", "AssistantError", "AssistantUsage", "AssistantLegacyContent", "Lcom/openminis/app/ui/chat/FlatChatItem$AgentCallbackCard;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantError;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantHeader;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantInfo;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantLegacyContent;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantMarkdownBlock;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantText;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantThinking;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolGroup;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolUse;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantTyping;", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantUsage;", "Lcom/openminis/app/ui/chat/FlatChatItem$ScheduledTaskCardItem;", "Lcom/openminis/app/ui/chat/FlatChatItem$UserBubble;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class FlatChatItem {
    public static final int $stable = 0;

    public /* synthetic */ FlatChatItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getContentType();

    public abstract String getKey();

    private FlatChatItem() {
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$UserBubble;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "precededByUser", "", "<init>", "(Lcom/openminis/app/ui/chat/ChatMessage;Z)V", "getMessage", "()Lcom/openminis/app/ui/chat/ChatMessage;", "getPrecededByUser", "()Z", "key", "", "getKey", "()Ljava/lang/String;", "contentType", "getContentType", "equals", "other", "", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserBubble extends FlatChatItem {
        public static final int $stable = 8;
        private final String contentType;
        private final String key;
        private final ChatMessage message;
        private final boolean precededByUser;

        public /* synthetic */ UserBubble(ChatMessage chatMessage, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatMessage, (i & 2) != 0 ? false : z);
        }

        public final ChatMessage getMessage() {
            return this.message;
        }

        public final boolean getPrecededByUser() {
            return this.precededByUser;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserBubble(ChatMessage message, boolean precededByUser) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.precededByUser = precededByUser;
            this.key = "user:" + this.message.getId();
            this.contentType = "user";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof UserBubble) {
                return Intrinsics.areEqual(this.message, ((UserBubble) other).message) && this.precededByUser == ((UserBubble) other).precededByUser;
            }
            return false;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + Boolean.hashCode(this.precededByUser);
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantHeader;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "<init>", "(Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "key", "getKey", "contentType", "getContentType", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantHeader extends FlatChatItem {
        public static final int $stable = 0;
        private final String contentType;
        private final String key;
        private final String messageId;

        public static /* synthetic */ AssistantHeader copy$default(AssistantHeader assistantHeader, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantHeader.messageId;
            }
            return assistantHeader.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantHeader copy(String messageId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return new AssistantHeader(messageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssistantHeader) && Intrinsics.areEqual(this.messageId, ((AssistantHeader) other).messageId);
        }

        public int hashCode() {
            return this.messageId.hashCode();
        }

        public String toString() {
            return "AssistantHeader(messageId=" + this.messageId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantHeader(String messageId) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            this.messageId = messageId;
            this.key = "header:" + this.messageId;
            this.contentType = "header";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$ScheduledTaskCardItem;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "marker", "Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "<init>", "(Lcom/openminis/app/ui/chat/ChatMessage;Lcom/openminis/app/scheduled/ScheduledTaskMarker;)V", "getMessage", "()Lcom/openminis/app/ui/chat/ChatMessage;", "getMarker", "()Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "key", "", "getKey", "()Ljava/lang/String;", "contentType", "getContentType", "equals", "", "other", "", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ScheduledTaskCardItem extends FlatChatItem {
        public static final int $stable = 8;
        private final String contentType;
        private final String key;
        private final ScheduledTaskMarker marker;
        private final ChatMessage message;

        public final ChatMessage getMessage() {
            return this.message;
        }

        public final ScheduledTaskMarker getMarker() {
            return this.marker;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduledTaskCardItem(ChatMessage message, ScheduledTaskMarker marker) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(marker, "marker");
            this.message = message;
            this.marker = marker;
            this.key = "scheduled:" + this.message.getId();
            this.contentType = "scheduled";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public boolean equals(Object other) {
            return this == other || ((other instanceof ScheduledTaskCardItem) && Intrinsics.areEqual(this.message, ((ScheduledTaskCardItem) other).message));
        }

        public int hashCode() {
            return this.message.hashCode();
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AgentCallbackCard;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "callback", "Lcom/openminis/app/agent/jobs/AgentCallback;", "<init>", "(Lcom/openminis/app/ui/chat/ChatMessage;Lcom/openminis/app/agent/jobs/AgentCallback;)V", "getMessage", "()Lcom/openminis/app/ui/chat/ChatMessage;", "getCallback", "()Lcom/openminis/app/agent/jobs/AgentCallback;", "key", "", "getKey", "()Ljava/lang/String;", "contentType", "getContentType", "equals", "", "other", "", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AgentCallbackCard extends FlatChatItem {
        public static final int $stable = 8;
        private final AgentCallback callback;
        private final String contentType;
        private final String key;
        private final ChatMessage message;

        public final ChatMessage getMessage() {
            return this.message;
        }

        public final AgentCallback getCallback() {
            return this.callback;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AgentCallbackCard(ChatMessage message, AgentCallback callback) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.message = message;
            this.callback = callback;
            this.key = "callback:" + this.message.getId();
            this.contentType = "callback";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public boolean equals(Object other) {
            return this == other || ((other instanceof AgentCallbackCard) && Intrinsics.areEqual(this.message, ((AgentCallbackCard) other).message));
        }

        public int hashCode() {
            return this.message.hashCode();
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantText;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "isStreaming", "", "messageMarkdown", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/AssistantBlock;ZLjava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getBlock", "()Lcom/openminis/app/ui/chat/AssistantBlock;", "()Z", "getMessageMarkdown", "key", "getKey", "contentType", "getContentType", "equals", "other", "", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AssistantText extends FlatChatItem {
        public static final int $stable = 0;
        private final AssistantBlock block;
        private final String contentType;
        private final boolean isStreaming;
        private final String key;
        private final String messageId;
        private final String messageMarkdown;

        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantBlock getBlock() {
            return this.block;
        }

        /* JADX INFO: renamed from: isStreaming, reason: from getter */
        public final boolean getIsStreaming() {
            return this.isStreaming;
        }

        public final String getMessageMarkdown() {
            return this.messageMarkdown;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantText(String messageId, AssistantBlock block, boolean isStreaming, String messageMarkdown) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(messageMarkdown, "messageMarkdown");
            this.messageId = messageId;
            this.block = block;
            this.isStreaming = isStreaming;
            this.messageMarkdown = messageMarkdown;
            this.key = "text:" + this.messageId + ":" + this.block.getId();
            this.contentType = "text";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof AssistantText) {
                return Intrinsics.areEqual(this.messageId, ((AssistantText) other).messageId) && this.block == ((AssistantText) other).block && this.isStreaming == ((AssistantText) other).isStreaming && this.messageMarkdown.length() == ((AssistantText) other).messageMarkdown.length();
            }
            return false;
        }

        public int hashCode() {
            int h = this.messageId.hashCode();
            return (((((h * 31) + System.identityHashCode(this.block)) * 31) + Boolean.hashCode(this.isStreaming)) * 31) + this.messageMarkdown.length();
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\u0007H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantMarkdownBlock;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "parentBlockId", "rawText", "blockIndex", "", "isLastBlockOfMessage", "", "messageIsStreaming", "messageMarkdown", "inFinalTextBlock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;Z)V", "getMessageId", "()Ljava/lang/String;", "getParentBlockId", "getRawText", "getBlockIndex", "()I", "()Z", "getMessageIsStreaming", "getMessageMarkdown", "getInFinalTextBlock", "key", "getKey", "contentType", "getContentType", "isStreaming", "equals", "other", "", "hashCode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AssistantMarkdownBlock extends FlatChatItem {
        public static final int $stable = 0;
        private final int blockIndex;
        private final String contentType;
        private final boolean inFinalTextBlock;
        private final boolean isLastBlockOfMessage;
        private final String key;
        private final String messageId;
        private final boolean messageIsStreaming;
        private final String messageMarkdown;
        private final String parentBlockId;
        private final String rawText;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AssistantMarkdownBlock(String str, String str2, String str3, int i, boolean z, boolean z2, String str4, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z4;
            if ((i2 & 128) == 0) {
                z4 = z3;
            } else {
                z4 = false;
            }
            this(str, str2, str3, i, z, z2, str4, z4);
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getParentBlockId() {
            return this.parentBlockId;
        }

        public final String getRawText() {
            return this.rawText;
        }

        public final int getBlockIndex() {
            return this.blockIndex;
        }

        /* JADX INFO: renamed from: isLastBlockOfMessage, reason: from getter */
        public final boolean getIsLastBlockOfMessage() {
            return this.isLastBlockOfMessage;
        }

        public final boolean getMessageIsStreaming() {
            return this.messageIsStreaming;
        }

        public final String getMessageMarkdown() {
            return this.messageMarkdown;
        }

        public final boolean getInFinalTextBlock() {
            return this.inFinalTextBlock;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantMarkdownBlock(String messageId, String parentBlockId, String rawText, int blockIndex, boolean isLastBlockOfMessage, boolean messageIsStreaming, String messageMarkdown, boolean inFinalTextBlock) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(parentBlockId, "parentBlockId");
            Intrinsics.checkNotNullParameter(rawText, "rawText");
            Intrinsics.checkNotNullParameter(messageMarkdown, "messageMarkdown");
            this.messageId = messageId;
            this.parentBlockId = parentBlockId;
            this.rawText = rawText;
            this.blockIndex = blockIndex;
            this.isLastBlockOfMessage = isLastBlockOfMessage;
            this.messageIsStreaming = messageIsStreaming;
            this.messageMarkdown = messageMarkdown;
            this.inFinalTextBlock = inFinalTextBlock;
            this.key = "mdblock:" + this.messageId + ":" + this.parentBlockId + ":" + this.blockIndex;
            this.contentType = "mdblock";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public final boolean isStreaming() {
            return this.messageIsStreaming && this.isLastBlockOfMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof AssistantMarkdownBlock) {
                return Intrinsics.areEqual(this.messageId, ((AssistantMarkdownBlock) other).messageId) && Intrinsics.areEqual(this.parentBlockId, ((AssistantMarkdownBlock) other).parentBlockId) && this.blockIndex == ((AssistantMarkdownBlock) other).blockIndex && this.isLastBlockOfMessage == ((AssistantMarkdownBlock) other).isLastBlockOfMessage && this.inFinalTextBlock == ((AssistantMarkdownBlock) other).inFinalTextBlock && this.messageIsStreaming == ((AssistantMarkdownBlock) other).messageIsStreaming && this.rawText.length() == ((AssistantMarkdownBlock) other).rawText.length() && this.messageMarkdown.length() == ((AssistantMarkdownBlock) other).messageMarkdown.length();
            }
            return false;
        }

        public int hashCode() {
            int h = this.messageId.hashCode();
            return (((((((((((((h * 31) + this.parentBlockId.hashCode()) * 31) + this.blockIndex) * 31) + Boolean.hashCode(this.isLastBlockOfMessage)) * 31) + Boolean.hashCode(this.inFinalTextBlock)) * 31) + Boolean.hashCode(this.messageIsStreaming)) * 31) + this.rawText.length()) * 31) + this.messageMarkdown.length();
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantThinking;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "isLast", "", "messageIsStreaming", "messageThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "isLastBlockOverall", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/AssistantBlock;ZZLcom/openminis/app/data/model/ThinkingLevel;Z)V", "getMessageId", "()Ljava/lang/String;", "getBlock", "()Lcom/openminis/app/ui/chat/AssistantBlock;", "()Z", "getMessageIsStreaming", "getMessageThinkingLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "key", "getKey", "contentType", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantThinking extends FlatChatItem {
        public static final int $stable = 0;
        private final AssistantBlock block;
        private final String contentType;
        private final boolean isLast;
        private final boolean isLastBlockOverall;
        private final String key;
        private final String messageId;
        private final boolean messageIsStreaming;
        private final ThinkingLevel messageThinkingLevel;

        public static /* synthetic */ AssistantThinking copy$default(AssistantThinking assistantThinking, String str, AssistantBlock assistantBlock, boolean z, boolean z2, ThinkingLevel thinkingLevel, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantThinking.messageId;
            }
            if ((i & 2) != 0) {
                assistantBlock = assistantThinking.block;
            }
            AssistantBlock assistantBlock2 = assistantBlock;
            if ((i & 4) != 0) {
                z = assistantThinking.isLast;
            }
            boolean z4 = z;
            if ((i & 8) != 0) {
                z2 = assistantThinking.messageIsStreaming;
            }
            boolean z5 = z2;
            if ((i & 16) != 0) {
                thinkingLevel = assistantThinking.messageThinkingLevel;
            }
            ThinkingLevel thinkingLevel2 = thinkingLevel;
            if ((i & 32) != 0) {
                z3 = assistantThinking.isLastBlockOverall;
            }
            return assistantThinking.copy(str, assistantBlock2, z4, z5, thinkingLevel2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AssistantBlock getBlock() {
            return this.block;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsLast() {
            return this.isLast;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getMessageIsStreaming() {
            return this.messageIsStreaming;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ThinkingLevel getMessageThinkingLevel() {
            return this.messageThinkingLevel;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsLastBlockOverall() {
            return this.isLastBlockOverall;
        }

        public final AssistantThinking copy(String messageId, AssistantBlock block, boolean isLast, boolean messageIsStreaming, ThinkingLevel messageThinkingLevel, boolean isLastBlockOverall) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            return new AssistantThinking(messageId, block, isLast, messageIsStreaming, messageThinkingLevel, isLastBlockOverall);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantThinking)) {
                return false;
            }
            AssistantThinking assistantThinking = (AssistantThinking) other;
            return Intrinsics.areEqual(this.messageId, assistantThinking.messageId) && Intrinsics.areEqual(this.block, assistantThinking.block) && this.isLast == assistantThinking.isLast && this.messageIsStreaming == assistantThinking.messageIsStreaming && this.messageThinkingLevel == assistantThinking.messageThinkingLevel && this.isLastBlockOverall == assistantThinking.isLastBlockOverall;
        }

        public int hashCode() {
            return (((((((((this.messageId.hashCode() * 31) + this.block.hashCode()) * 31) + Boolean.hashCode(this.isLast)) * 31) + Boolean.hashCode(this.messageIsStreaming)) * 31) + (this.messageThinkingLevel == null ? 0 : this.messageThinkingLevel.hashCode())) * 31) + Boolean.hashCode(this.isLastBlockOverall);
        }

        public String toString() {
            return "AssistantThinking(messageId=" + this.messageId + ", block=" + this.block + ", isLast=" + this.isLast + ", messageIsStreaming=" + this.messageIsStreaming + ", messageThinkingLevel=" + this.messageThinkingLevel + ", isLastBlockOverall=" + this.isLastBlockOverall + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AssistantThinking(String str, AssistantBlock assistantBlock, boolean z, boolean z2, ThinkingLevel thinkingLevel, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            ThinkingLevel thinkingLevel2;
            boolean z4;
            if ((i & 16) == 0) {
                thinkingLevel2 = thinkingLevel;
            } else {
                thinkingLevel2 = null;
            }
            if ((i & 32) == 0) {
                z4 = z3;
            } else {
                z4 = false;
            }
            this(str, assistantBlock, z, z2, thinkingLevel2, z4);
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantBlock getBlock() {
            return this.block;
        }

        public final boolean isLast() {
            return this.isLast;
        }

        public final boolean getMessageIsStreaming() {
            return this.messageIsStreaming;
        }

        public final ThinkingLevel getMessageThinkingLevel() {
            return this.messageThinkingLevel;
        }

        public final boolean isLastBlockOverall() {
            return this.isLastBlockOverall;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantThinking(String messageId, AssistantBlock block, boolean isLast, boolean messageIsStreaming, ThinkingLevel messageThinkingLevel, boolean isLastBlockOverall) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            this.messageId = messageId;
            this.block = block;
            this.isLast = isLast;
            this.messageIsStreaming = messageIsStreaming;
            this.messageThinkingLevel = messageThinkingLevel;
            this.isLastBlockOverall = isLastBlockOverall;
            this.key = "thinking:" + this.messageId + ":" + this.block.getId();
            this.contentType = "thinking";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolUse;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "allToolBlocks", "", "isLastCancelled", "", "repeatCount", "", "runFirstId", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/AssistantBlock;Ljava/util/List;ZILjava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getBlock", "()Lcom/openminis/app/ui/chat/AssistantBlock;", "getAllToolBlocks", "()Ljava/util/List;", "()Z", "getRepeatCount", "()I", "getRunFirstId", "key", "getKey", "contentType", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantToolUse extends FlatChatItem {
        public static final int $stable = 8;
        private final List<AssistantBlock> allToolBlocks;
        private final AssistantBlock block;
        private final String contentType;
        private final boolean isLastCancelled;
        private final String key;
        private final String messageId;
        private final int repeatCount;
        private final String runFirstId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssistantToolUse copy$default(AssistantToolUse assistantToolUse, String str, AssistantBlock assistantBlock, List list, boolean z, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = assistantToolUse.messageId;
            }
            if ((i2 & 2) != 0) {
                assistantBlock = assistantToolUse.block;
            }
            AssistantBlock assistantBlock2 = assistantBlock;
            if ((i2 & 4) != 0) {
                list = assistantToolUse.allToolBlocks;
            }
            List list2 = list;
            if ((i2 & 8) != 0) {
                z = assistantToolUse.isLastCancelled;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                i = assistantToolUse.repeatCount;
            }
            int i3 = i;
            if ((i2 & 32) != 0) {
                str2 = assistantToolUse.runFirstId;
            }
            return assistantToolUse.copy(str, assistantBlock2, list2, z2, i3, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AssistantBlock getBlock() {
            return this.block;
        }

        public final List<AssistantBlock> component3() {
            return this.allToolBlocks;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsLastCancelled() {
            return this.isLastCancelled;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getRepeatCount() {
            return this.repeatCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRunFirstId() {
            return this.runFirstId;
        }

        public final AssistantToolUse copy(String messageId, AssistantBlock block, List<AssistantBlock> allToolBlocks, boolean isLastCancelled, int repeatCount, String runFirstId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(allToolBlocks, "allToolBlocks");
            return new AssistantToolUse(messageId, block, allToolBlocks, isLastCancelled, repeatCount, runFirstId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantToolUse)) {
                return false;
            }
            AssistantToolUse assistantToolUse = (AssistantToolUse) other;
            return Intrinsics.areEqual(this.messageId, assistantToolUse.messageId) && Intrinsics.areEqual(this.block, assistantToolUse.block) && Intrinsics.areEqual(this.allToolBlocks, assistantToolUse.allToolBlocks) && this.isLastCancelled == assistantToolUse.isLastCancelled && this.repeatCount == assistantToolUse.repeatCount && Intrinsics.areEqual(this.runFirstId, assistantToolUse.runFirstId);
        }

        public int hashCode() {
            return (((((((((this.messageId.hashCode() * 31) + this.block.hashCode()) * 31) + this.allToolBlocks.hashCode()) * 31) + Boolean.hashCode(this.isLastCancelled)) * 31) + Integer.hashCode(this.repeatCount)) * 31) + (this.runFirstId == null ? 0 : this.runFirstId.hashCode());
        }

        public String toString() {
            return "AssistantToolUse(messageId=" + this.messageId + ", block=" + this.block + ", allToolBlocks=" + this.allToolBlocks + ", isLastCancelled=" + this.isLastCancelled + ", repeatCount=" + this.repeatCount + ", runFirstId=" + this.runFirstId + ")";
        }

        public /* synthetic */ AssistantToolUse(String str, AssistantBlock assistantBlock, List list, boolean z, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, assistantBlock, list, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? null : str2);
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantBlock getBlock() {
            return this.block;
        }

        public final List<AssistantBlock> getAllToolBlocks() {
            return this.allToolBlocks;
        }

        public final boolean isLastCancelled() {
            return this.isLastCancelled;
        }

        public final int getRepeatCount() {
            return this.repeatCount;
        }

        public final String getRunFirstId() {
            return this.runFirstId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantToolUse(String messageId, AssistantBlock block, List<AssistantBlock> allToolBlocks, boolean isLastCancelled, int repeatCount, String runFirstId) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(allToolBlocks, "allToolBlocks");
            this.messageId = messageId;
            this.block = block;
            this.allToolBlocks = allToolBlocks;
            this.isLastCancelled = isLastCancelled;
            this.repeatCount = repeatCount;
            this.runFirstId = runFirstId;
            String str = this.messageId;
            String str2 = this.runFirstId;
            this.key = "tool:" + str + ":" + (str2 == null ? this.block.getId() : str2);
            this.contentType = "tool";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010%\u001a\u00020\fHÆ\u0003JV\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010¨\u0006-"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolGroup;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "runKey", "toolCount", "", "failedCount", "cancelledCount", "durationMs", "", UiStates.EXPANDED, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Long;Z)V", "getMessageId", "()Ljava/lang/String;", "getRunKey", "getToolCount", "()I", "getFailedCount", "getCancelledCount", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpanded", "()Z", "key", "getKey", "contentType", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Long;Z)Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolGroup;", "equals", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantToolGroup extends FlatChatItem {
        public static final int $stable = 0;
        private final int cancelledCount;
        private final String contentType;
        private final Long durationMs;
        private final boolean expanded;
        private final int failedCount;
        private final String key;
        private final String messageId;
        private final String runKey;
        private final int toolCount;

        public static /* synthetic */ AssistantToolGroup copy$default(AssistantToolGroup assistantToolGroup, String str, String str2, int i, int i2, int i3, Long l, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = assistantToolGroup.messageId;
            }
            if ((i4 & 2) != 0) {
                str2 = assistantToolGroup.runKey;
            }
            String str3 = str2;
            if ((i4 & 4) != 0) {
                i = assistantToolGroup.toolCount;
            }
            int i5 = i;
            if ((i4 & 8) != 0) {
                i2 = assistantToolGroup.failedCount;
            }
            int i6 = i2;
            if ((i4 & 16) != 0) {
                i3 = assistantToolGroup.cancelledCount;
            }
            int i7 = i3;
            if ((i4 & 32) != 0) {
                l = assistantToolGroup.durationMs;
            }
            Long l2 = l;
            if ((i4 & 64) != 0) {
                z = assistantToolGroup.expanded;
            }
            return assistantToolGroup.copy(str, str3, i5, i6, i7, l2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRunKey() {
            return this.runKey;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getToolCount() {
            return this.toolCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getFailedCount() {
            return this.failedCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getCancelledCount() {
            return this.cancelledCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getExpanded() {
            return this.expanded;
        }

        public final AssistantToolGroup copy(String messageId, String runKey, int toolCount, int failedCount, int cancelledCount, Long durationMs, boolean expanded) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            return new AssistantToolGroup(messageId, runKey, toolCount, failedCount, cancelledCount, durationMs, expanded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantToolGroup)) {
                return false;
            }
            AssistantToolGroup assistantToolGroup = (AssistantToolGroup) other;
            return Intrinsics.areEqual(this.messageId, assistantToolGroup.messageId) && Intrinsics.areEqual(this.runKey, assistantToolGroup.runKey) && this.toolCount == assistantToolGroup.toolCount && this.failedCount == assistantToolGroup.failedCount && this.cancelledCount == assistantToolGroup.cancelledCount && Intrinsics.areEqual(this.durationMs, assistantToolGroup.durationMs) && this.expanded == assistantToolGroup.expanded;
        }

        public int hashCode() {
            return (((((((((((this.messageId.hashCode() * 31) + this.runKey.hashCode()) * 31) + Integer.hashCode(this.toolCount)) * 31) + Integer.hashCode(this.failedCount)) * 31) + Integer.hashCode(this.cancelledCount)) * 31) + (this.durationMs == null ? 0 : this.durationMs.hashCode())) * 31) + Boolean.hashCode(this.expanded);
        }

        public String toString() {
            return "AssistantToolGroup(messageId=" + this.messageId + ", runKey=" + this.runKey + ", toolCount=" + this.toolCount + ", failedCount=" + this.failedCount + ", cancelledCount=" + this.cancelledCount + ", durationMs=" + this.durationMs + ", expanded=" + this.expanded + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getRunKey() {
            return this.runKey;
        }

        public final int getToolCount() {
            return this.toolCount;
        }

        public final int getFailedCount() {
            return this.failedCount;
        }

        public final int getCancelledCount() {
            return this.cancelledCount;
        }

        public final Long getDurationMs() {
            return this.durationMs;
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantToolGroup(String messageId, String runKey, int toolCount, int failedCount, int cancelledCount, Long durationMs, boolean expanded) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            this.messageId = messageId;
            this.runKey = runKey;
            this.toolCount = toolCount;
            this.failedCount = failedCount;
            this.cancelledCount = cancelledCount;
            this.durationMs = durationMs;
            this.expanded = expanded;
            this.key = "toolgroup:" + this.messageId + ":" + this.runKey;
            this.contentType = "toolgroup";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantInfo;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/AssistantBlock;)V", "getMessageId", "()Ljava/lang/String;", "getBlock", "()Lcom/openminis/app/ui/chat/AssistantBlock;", "key", "getKey", "contentType", "getContentType", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantInfo extends FlatChatItem {
        public static final int $stable = 0;
        private final AssistantBlock block;
        private final String contentType;
        private final String key;
        private final String messageId;

        public static /* synthetic */ AssistantInfo copy$default(AssistantInfo assistantInfo, String str, AssistantBlock assistantBlock, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantInfo.messageId;
            }
            if ((i & 2) != 0) {
                assistantBlock = assistantInfo.block;
            }
            return assistantInfo.copy(str, assistantBlock);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AssistantBlock getBlock() {
            return this.block;
        }

        public final AssistantInfo copy(String messageId, AssistantBlock block) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            return new AssistantInfo(messageId, block);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantInfo)) {
                return false;
            }
            AssistantInfo assistantInfo = (AssistantInfo) other;
            return Intrinsics.areEqual(this.messageId, assistantInfo.messageId) && Intrinsics.areEqual(this.block, assistantInfo.block);
        }

        public int hashCode() {
            return (this.messageId.hashCode() * 31) + this.block.hashCode();
        }

        public String toString() {
            return "AssistantInfo(messageId=" + this.messageId + ", block=" + this.block + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantBlock getBlock() {
            return this.block;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantInfo(String messageId, AssistantBlock block) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(block, "block");
            this.messageId = messageId;
            this.block = block;
            this.key = "info:" + this.messageId + ":" + this.block.getId();
            this.contentType = "info";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantTyping;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "<init>", "(Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "key", "getKey", "contentType", "getContentType", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantTyping extends FlatChatItem {
        public static final int $stable = 0;
        private final String contentType;
        private final String key;
        private final String messageId;

        public static /* synthetic */ AssistantTyping copy$default(AssistantTyping assistantTyping, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantTyping.messageId;
            }
            return assistantTyping.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public final AssistantTyping copy(String messageId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return new AssistantTyping(messageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssistantTyping) && Intrinsics.areEqual(this.messageId, ((AssistantTyping) other).messageId);
        }

        public int hashCode() {
            return this.messageId.hashCode();
        }

        public String toString() {
            return "AssistantTyping(messageId=" + this.messageId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantTyping(String messageId) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            this.messageId = messageId;
            this.key = "typing:" + this.messageId;
            this.contentType = "typing";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantError;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getError", "key", "getKey", "contentType", "getContentType", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantError extends FlatChatItem {
        public static final int $stable = 0;
        private final String contentType;
        private final String error;
        private final String key;
        private final String messageId;

        public static /* synthetic */ AssistantError copy$default(AssistantError assistantError, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantError.messageId;
            }
            if ((i & 2) != 0) {
                str2 = assistantError.error;
            }
            return assistantError.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final AssistantError copy(String messageId, String error) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(error, "error");
            return new AssistantError(messageId, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantError)) {
                return false;
            }
            AssistantError assistantError = (AssistantError) other;
            return Intrinsics.areEqual(this.messageId, assistantError.messageId) && Intrinsics.areEqual(this.error, assistantError.error);
        }

        public int hashCode() {
            return (this.messageId.hashCode() * 31) + this.error.hashCode();
        }

        public String toString() {
            return "AssistantError(messageId=" + this.messageId + ", error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantError(String messageId, String error) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(error, "error");
            this.messageId = messageId;
            this.error = error;
            this.key = "error:" + this.messageId;
            this.contentType = "error";
        }

        public final String getError() {
            return this.error;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantUsage;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "usage", "Lcom/openminis/app/ui/chat/ChatTokenUsage;", "completedAt", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/ChatTokenUsage;Ljava/lang/Long;)V", "getMessageId", "()Ljava/lang/String;", "getUsage", "()Lcom/openminis/app/ui/chat/ChatTokenUsage;", "getCompletedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "key", "getKey", "contentType", "getContentType", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/ChatTokenUsage;Ljava/lang/Long;)Lcom/openminis/app/ui/chat/FlatChatItem$AssistantUsage;", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantUsage extends FlatChatItem {
        public static final int $stable = 0;
        private final Long completedAt;
        private final String contentType;
        private final String key;
        private final String messageId;
        private final ChatTokenUsage usage;

        public static /* synthetic */ AssistantUsage copy$default(AssistantUsage assistantUsage, String str, ChatTokenUsage chatTokenUsage, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantUsage.messageId;
            }
            if ((i & 2) != 0) {
                chatTokenUsage = assistantUsage.usage;
            }
            if ((i & 4) != 0) {
                l = assistantUsage.completedAt;
            }
            return assistantUsage.copy(str, chatTokenUsage, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ChatTokenUsage getUsage() {
            return this.usage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getCompletedAt() {
            return this.completedAt;
        }

        public final AssistantUsage copy(String messageId, ChatTokenUsage usage, Long completedAt) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(usage, "usage");
            return new AssistantUsage(messageId, usage, completedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantUsage)) {
                return false;
            }
            AssistantUsage assistantUsage = (AssistantUsage) other;
            return Intrinsics.areEqual(this.messageId, assistantUsage.messageId) && Intrinsics.areEqual(this.usage, assistantUsage.usage) && Intrinsics.areEqual(this.completedAt, assistantUsage.completedAt);
        }

        public int hashCode() {
            return (((this.messageId.hashCode() * 31) + this.usage.hashCode()) * 31) + (this.completedAt == null ? 0 : this.completedAt.hashCode());
        }

        public String toString() {
            return "AssistantUsage(messageId=" + this.messageId + ", usage=" + this.usage + ", completedAt=" + this.completedAt + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final ChatTokenUsage getUsage() {
            return this.usage;
        }

        public final Long getCompletedAt() {
            return this.completedAt;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantUsage(String messageId, ChatTokenUsage usage, Long completedAt) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(usage, "usage");
            this.messageId = messageId;
            this.usage = usage;
            this.completedAt = completedAt;
            this.key = "usage:" + this.messageId;
            this.contentType = "usage";
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }
    }

    /* JADX INFO: compiled from: ChatFlatItems.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/FlatChatItem$AssistantLegacyContent;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "messageId", "", "content", "isStreaming", "", "messageMarkdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getContent", "()Z", "getMessageMarkdown", "key", "getKey", "contentType", "getContentType", "equals", "other", "", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AssistantLegacyContent extends FlatChatItem {
        public static final int $stable = 0;
        private final String content;
        private final String contentType;
        private final boolean isStreaming;
        private final String key;
        private final String messageId;
        private final String messageMarkdown;

        public /* synthetic */ AssistantLegacyContent(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? str2 : str3);
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: isStreaming, reason: from getter */
        public final boolean getIsStreaming() {
            return this.isStreaming;
        }

        public final String getMessageMarkdown() {
            return this.messageMarkdown;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssistantLegacyContent(String messageId, String content, boolean isStreaming, String messageMarkdown) {
            super(null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(messageMarkdown, "messageMarkdown");
            this.messageId = messageId;
            this.content = content;
            this.isStreaming = isStreaming;
            this.messageMarkdown = messageMarkdown;
            this.key = "legacy:" + this.messageId;
            this.contentType = ChatShareContent.LEGACY_BLOCK_ID;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getKey() {
            return this.key;
        }

        @Override // com.openminis.app.ui.chat.FlatChatItem
        public String getContentType() {
            return this.contentType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof AssistantLegacyContent) {
                return Intrinsics.areEqual(this.messageId, ((AssistantLegacyContent) other).messageId) && this.isStreaming == ((AssistantLegacyContent) other).isStreaming && this.content.length() == ((AssistantLegacyContent) other).content.length() && this.messageMarkdown.length() == ((AssistantLegacyContent) other).messageMarkdown.length();
            }
            return false;
        }

        public int hashCode() {
            int h = this.messageId.hashCode();
            return (((((h * 31) + Boolean.hashCode(this.isStreaming)) * 31) + this.content.length()) * 31) + this.messageMarkdown.length();
        }
    }
}
