package com.openminis.app.mibot.groups;

import com.mibot.core.uistate.InterfacesKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GroupChatStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000212BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JS\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000fHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00063"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupMessage;", "", "id", "", InterfacesKt.DESCRIBED_ROLE, "botId", "botName", "text", "ts", "", "error", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getRole", "getBotId", "getBotName", "getText", "getTs", "()J", "getError", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class GroupMessage {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ROLE_BOT = "bot";
    public static final String ROLE_USER = "user";
    private final String botId;
    private final String botName;
    private final boolean error;
    private final String id;
    private final String role;
    private final String text;
    private final long ts;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBotId() {
        return this.botId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBotName() {
        return this.botName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    public final GroupMessage copy(String id, String role, String botId, String botName, String text, long ts, boolean error) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        return new GroupMessage(id, role, botId, botName, text, ts, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupMessage)) {
            return false;
        }
        GroupMessage groupMessage = (GroupMessage) other;
        return Intrinsics.areEqual(this.id, groupMessage.id) && Intrinsics.areEqual(this.role, groupMessage.role) && Intrinsics.areEqual(this.botId, groupMessage.botId) && Intrinsics.areEqual(this.botName, groupMessage.botName) && Intrinsics.areEqual(this.text, groupMessage.text) && this.ts == groupMessage.ts && this.error == groupMessage.error;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.role.hashCode()) * 31) + (this.botId == null ? 0 : this.botId.hashCode())) * 31) + (this.botName != null ? this.botName.hashCode() : 0)) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.ts)) * 31) + Boolean.hashCode(this.error);
    }

    public String toString() {
        return "GroupMessage(id=" + this.id + ", role=" + this.role + ", botId=" + this.botId + ", botName=" + this.botName + ", text=" + this.text + ", ts=" + this.ts + ", error=" + this.error + ")";
    }

    public /* synthetic */ GroupMessage(int seen0, String id, String role, String botId, String botName, String text, long ts, boolean error, SerializationConstructorMarker serializationConstructorMarker) {
        if (50 != (seen0 & 50)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 50, GroupMessage$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.id = UUID.randomUUID().toString();
        } else {
            this.id = id;
        }
        this.role = role;
        if ((seen0 & 4) == 0) {
            this.botId = null;
        } else {
            this.botId = botId;
        }
        if ((seen0 & 8) == 0) {
            this.botName = null;
        } else {
            this.botName = botName;
        }
        this.text = text;
        this.ts = ts;
        if ((seen0 & 64) == 0) {
            this.error = false;
        } else {
            this.error = error;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(GroupMessage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.role);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.botId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.botId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.botName != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.botName);
        }
        output.encodeStringElement(serialDesc, 4, self.text);
        output.encodeLongElement(serialDesc, 5, self.ts);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.error) {
            output.encodeBooleanElement(serialDesc, 6, self.error);
        }
    }

    public GroupMessage(String id, String role, String botId, String botName, String text, long ts, boolean error) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.role = role;
        this.botId = botId;
        this.botName = botName;
        this.text = text;
        this.ts = ts;
        this.error = error;
    }

    public /* synthetic */ GroupMessage(String str, String str2, String str3, String str4, String str5, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, str5, j, (i & 64) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getBotId() {
        return this.botId;
    }

    public final String getBotName() {
        return this.botName;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTs() {
        return this.ts;
    }

    public final boolean getError() {
        return this.error;
    }

    /* JADX INFO: compiled from: GroupChatStore.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupMessage$Companion;", "", "<init>", "()V", "ROLE_USER", "", "ROLE_BOT", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/mibot/groups/GroupMessage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GroupMessage> serializer() {
            return GroupMessage$$serializer.INSTANCE;
        }
    }
}
