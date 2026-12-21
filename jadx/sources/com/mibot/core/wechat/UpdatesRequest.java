package com.mibot.core.wechat;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/mibot/core/wechat/UpdatesRequest;", "", "cursor", "", "baseInfo", "Lcom/mibot/core/wechat/WechatBaseInfo;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/wechat/WechatBaseInfo;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/mibot/core/wechat/WechatBaseInfo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCursor$annotations", "()V", "getCursor", "()Ljava/lang/String;", "getBaseInfo$annotations", "getBaseInfo", "()Lcom/mibot/core/wechat/WechatBaseInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class UpdatesRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WechatBaseInfo baseInfo;
    private final String cursor;

    public static /* synthetic */ UpdatesRequest copy$default(UpdatesRequest updatesRequest, String str, WechatBaseInfo wechatBaseInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updatesRequest.cursor;
        }
        if ((i & 2) != 0) {
            wechatBaseInfo = updatesRequest.baseInfo;
        }
        return updatesRequest.copy(str, wechatBaseInfo);
    }

    @SerialName("base_info")
    public static /* synthetic */ void getBaseInfo$annotations() {
    }

    @SerialName("get_updates_buf")
    public static /* synthetic */ void getCursor$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCursor() {
        return this.cursor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final UpdatesRequest copy(String cursor, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new UpdatesRequest(cursor, baseInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatesRequest)) {
            return false;
        }
        UpdatesRequest updatesRequest = (UpdatesRequest) other;
        return Intrinsics.areEqual(this.cursor, updatesRequest.cursor) && Intrinsics.areEqual(this.baseInfo, updatesRequest.baseInfo);
    }

    public int hashCode() {
        return (this.cursor.hashCode() * 31) + this.baseInfo.hashCode();
    }

    public String toString() {
        return "UpdatesRequest(cursor=" + this.cursor + ", baseInfo=" + this.baseInfo + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/wechat/UpdatesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/wechat/UpdatesRequest;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UpdatesRequest> serializer() {
            return UpdatesRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpdatesRequest(int seen0, String cursor, WechatBaseInfo baseInfo, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, UpdatesRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.cursor = cursor;
        this.baseInfo = baseInfo;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(UpdatesRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.cursor);
        output.encodeSerializableElement(serialDesc, 1, WechatBaseInfo$$serializer.INSTANCE, self.baseInfo);
    }

    public UpdatesRequest(String cursor, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        this.cursor = cursor;
        this.baseInfo = baseInfo;
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }
}
