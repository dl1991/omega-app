package com.mibot.core.wechat;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/mibot/core/wechat/SendRequest;", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/mibot/core/wechat/WechatMessage;", "baseInfo", "Lcom/mibot/core/wechat/WechatBaseInfo;", "<init>", "(Lcom/mibot/core/wechat/WechatMessage;Lcom/mibot/core/wechat/WechatBaseInfo;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/mibot/core/wechat/WechatMessage;Lcom/mibot/core/wechat/WechatBaseInfo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMsg", "()Lcom/mibot/core/wechat/WechatMessage;", "getBaseInfo$annotations", "()V", "getBaseInfo", "()Lcom/mibot/core/wechat/WechatBaseInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class SendRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WechatBaseInfo baseInfo;
    private final WechatMessage msg;

    public static /* synthetic */ SendRequest copy$default(SendRequest sendRequest, WechatMessage wechatMessage, WechatBaseInfo wechatBaseInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            wechatMessage = sendRequest.msg;
        }
        if ((i & 2) != 0) {
            wechatBaseInfo = sendRequest.baseInfo;
        }
        return sendRequest.copy(wechatMessage, wechatBaseInfo);
    }

    @SerialName("base_info")
    public static /* synthetic */ void getBaseInfo$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WechatMessage getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final SendRequest copy(WechatMessage msg, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new SendRequest(msg, baseInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendRequest)) {
            return false;
        }
        SendRequest sendRequest = (SendRequest) other;
        return Intrinsics.areEqual(this.msg, sendRequest.msg) && Intrinsics.areEqual(this.baseInfo, sendRequest.baseInfo);
    }

    public int hashCode() {
        return (this.msg.hashCode() * 31) + this.baseInfo.hashCode();
    }

    public String toString() {
        return "SendRequest(msg=" + this.msg + ", baseInfo=" + this.baseInfo + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/wechat/SendRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/wechat/SendRequest;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SendRequest> serializer() {
            return SendRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SendRequest(int seen0, WechatMessage msg, WechatBaseInfo baseInfo, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, SendRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.msg = msg;
        this.baseInfo = baseInfo;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(SendRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, WechatMessage$$serializer.INSTANCE, self.msg);
        output.encodeSerializableElement(serialDesc, 1, WechatBaseInfo$$serializer.INSTANCE, self.baseInfo);
    }

    public SendRequest(WechatMessage msg, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        this.msg = msg;
        this.baseInfo = baseInfo;
    }

    public final WechatMessage getMsg() {
        return this.msg;
    }

    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }
}
