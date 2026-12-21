package com.mibot.core.wechat;

import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0002EFBq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011Bu\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\b\u0010-\u001a\u0004\u0018\u00010\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003Js\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\nHÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001¢\u0006\u0002\bDR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010%R\u001c\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010%R\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010*R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019¨\u0006G"}, d2 = {"Lcom/mibot/core/wechat/WechatMessage;", "", "messageId", "", "fromUserId", "toUserId", "clientId", "createTimeMs", "", "messageType", "", "messageState", "items", "", "Lcom/mibot/core/wechat/WechatItem;", "contextToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/util/List;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMessageId$annotations", "()V", "getMessageId", "()Ljava/lang/String;", "getFromUserId$annotations", "getFromUserId", "getToUserId$annotations", "getToUserId", "getClientId$annotations", "getClientId", "getCreateTimeMs$annotations", "getCreateTimeMs", "()J", "getMessageType$annotations", "getMessageType", "()I", "getMessageState$annotations", "getMessageState", "getItems$annotations", "getItems", "()Ljava/util/List;", "getContextToken$annotations", "getContextToken", "userText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatMessage {
    private final String clientId;
    private final String contextToken;
    private final long createTimeMs;
    private final String fromUserId;
    private final List<WechatItem> items;
    private final String messageId;
    private final int messageState;
    private final int messageType;
    private final String toUserId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, new ArrayListSerializer(WechatItem$$serializer.INSTANCE), null};

    public WechatMessage() {
        this((String) null, (String) null, (String) null, (String) null, 0L, 0, 0, (List) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    @SerialName("client_id")
    public static /* synthetic */ void getClientId$annotations() {
    }

    @SerialName("context_token")
    public static /* synthetic */ void getContextToken$annotations() {
    }

    @SerialName("create_time_ms")
    public static /* synthetic */ void getCreateTimeMs$annotations() {
    }

    @SerialName("from_user_id")
    public static /* synthetic */ void getFromUserId$annotations() {
    }

    @SerialName("item_list")
    public static /* synthetic */ void getItems$annotations() {
    }

    @SerialName("message_id")
    @Serializable(with = FlexibleStringSerializer.class)
    public static /* synthetic */ void getMessageId$annotations() {
    }

    @SerialName("message_state")
    public static /* synthetic */ void getMessageState$annotations() {
    }

    @SerialName("message_type")
    public static /* synthetic */ void getMessageType$annotations() {
    }

    @SerialName("to_user_id")
    public static /* synthetic */ void getToUserId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFromUserId() {
        return this.fromUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToUserId() {
        return this.toUserId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreateTimeMs() {
        return this.createTimeMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMessageState() {
        return this.messageState;
    }

    public final List<WechatItem> component8() {
        return this.items;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getContextToken() {
        return this.contextToken;
    }

    public final WechatMessage copy(String messageId, String fromUserId, String toUserId, String clientId, long createTimeMs, int messageType, int messageState, List<WechatItem> items, String contextToken) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new WechatMessage(messageId, fromUserId, toUserId, clientId, createTimeMs, messageType, messageState, items, contextToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatMessage)) {
            return false;
        }
        WechatMessage wechatMessage = (WechatMessage) other;
        return Intrinsics.areEqual(this.messageId, wechatMessage.messageId) && Intrinsics.areEqual(this.fromUserId, wechatMessage.fromUserId) && Intrinsics.areEqual(this.toUserId, wechatMessage.toUserId) && Intrinsics.areEqual(this.clientId, wechatMessage.clientId) && this.createTimeMs == wechatMessage.createTimeMs && this.messageType == wechatMessage.messageType && this.messageState == wechatMessage.messageState && Intrinsics.areEqual(this.items, wechatMessage.items) && Intrinsics.areEqual(this.contextToken, wechatMessage.contextToken);
    }

    public int hashCode() {
        return ((((((((((((((((this.messageId == null ? 0 : this.messageId.hashCode()) * 31) + (this.fromUserId == null ? 0 : this.fromUserId.hashCode())) * 31) + (this.toUserId == null ? 0 : this.toUserId.hashCode())) * 31) + (this.clientId == null ? 0 : this.clientId.hashCode())) * 31) + Long.hashCode(this.createTimeMs)) * 31) + Integer.hashCode(this.messageType)) * 31) + Integer.hashCode(this.messageState)) * 31) + this.items.hashCode()) * 31) + (this.contextToken != null ? this.contextToken.hashCode() : 0);
    }

    public String toString() {
        return "WechatMessage(messageId=" + this.messageId + ", fromUserId=" + this.fromUserId + ", toUserId=" + this.toUserId + ", clientId=" + this.clientId + ", createTimeMs=" + this.createTimeMs + ", messageType=" + this.messageType + ", messageState=" + this.messageState + ", items=" + this.items + ", contextToken=" + this.contextToken + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/wechat/WechatMessage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/wechat/WechatMessage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatMessage> serializer() {
            return WechatMessage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatMessage(int seen0, String messageId, String fromUserId, String toUserId, String clientId, long createTimeMs, int messageType, int messageState, List items, String contextToken, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            this.messageId = null;
        } else {
            this.messageId = messageId;
        }
        if ((seen0 & 2) == 0) {
            this.fromUserId = null;
        } else {
            this.fromUserId = fromUserId;
        }
        if ((seen0 & 4) == 0) {
            this.toUserId = null;
        } else {
            this.toUserId = toUserId;
        }
        if ((seen0 & 8) == 0) {
            this.clientId = null;
        } else {
            this.clientId = clientId;
        }
        if ((seen0 & 16) == 0) {
            this.createTimeMs = 0L;
        } else {
            this.createTimeMs = createTimeMs;
        }
        if ((seen0 & 32) == 0) {
            this.messageType = 0;
        } else {
            this.messageType = messageType;
        }
        if ((seen0 & 64) == 0) {
            this.messageState = 0;
        } else {
            this.messageState = messageState;
        }
        if ((seen0 & 128) == 0) {
            this.items = CollectionsKt.emptyList();
        } else {
            this.items = items;
        }
        if ((seen0 & 256) == 0) {
            this.contextToken = null;
        } else {
            this.contextToken = contextToken;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatMessage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.messageId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, FlexibleStringSerializer.INSTANCE, self.messageId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.fromUserId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.fromUserId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.toUserId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.toUserId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.clientId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.clientId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.createTimeMs != 0) {
            output.encodeLongElement(serialDesc, 4, self.createTimeMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.messageType != 0) {
            output.encodeIntElement(serialDesc, 5, self.messageType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.messageState != 0) {
            output.encodeIntElement(serialDesc, 6, self.messageState);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.items, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.items);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.contextToken != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.contextToken);
        }
    }

    public WechatMessage(String messageId, String fromUserId, String toUserId, String clientId, long createTimeMs, int messageType, int messageState, List<WechatItem> items, String contextToken) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.messageId = messageId;
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.clientId = clientId;
        this.createTimeMs = createTimeMs;
        this.messageType = messageType;
        this.messageState = messageState;
        this.items = items;
        this.contextToken = contextToken;
    }

    public /* synthetic */ WechatMessage(String str, String str2, String str3, String str4, long j, int i, int i2, List list, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? 0 : i, (i3 & 64) == 0 ? i2 : 0, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list, (i3 & 256) == 0 ? str5 : null);
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getFromUserId() {
        return this.fromUserId;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final long getCreateTimeMs() {
        return this.createTimeMs;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    public final int getMessageState() {
        return this.messageState;
    }

    public final List<WechatItem> getItems() {
        return this.items;
    }

    public final String getContextToken() {
        return this.contextToken;
    }

    public final String userText() {
        Object element$iv;
        WechatText textItem;
        String it;
        if (this.messageType == 1) {
            String str = this.messageId;
            if (!(str == null || StringsKt.isBlank(str))) {
                String str2 = this.fromUserId;
                if (!(str2 == null || StringsKt.isBlank(str2))) {
                    Iterable $this$firstOrNull$iv = this.items;
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it2.next();
                    } while (!(((WechatItem) element$iv).getType() == 1));
                    WechatItem wechatItem = (WechatItem) element$iv;
                    if (wechatItem == null || (textItem = wechatItem.getTextItem()) == null || (it = textItem.getText()) == null || StringsKt.isBlank(it)) {
                        return null;
                    }
                    return it;
                }
            }
        }
        return null;
    }
}
