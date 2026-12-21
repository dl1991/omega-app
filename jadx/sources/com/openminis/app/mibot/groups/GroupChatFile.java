package com.openminis.app.mibot.groups;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GroupChatStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChatFile;", "", "version", "", "group", "Lcom/openminis/app/mibot/groups/GroupChat;", "messages", "", "Lcom/openminis/app/mibot/groups/GroupMessage;", "<init>", "(ILcom/openminis/app/mibot/groups/GroupChat;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/openminis/app/mibot/groups/GroupChat;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getGroup", "()Lcom/openminis/app/mibot/groups/GroupChat;", "getMessages", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class GroupChatFile {
    private final GroupChat group;
    private final List<GroupMessage> messages;
    private final int version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer(GroupMessage$$serializer.INSTANCE)};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupChatFile copy$default(GroupChatFile groupChatFile, int i, GroupChat groupChat, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = groupChatFile.version;
        }
        if ((i2 & 2) != 0) {
            groupChat = groupChatFile.group;
        }
        if ((i2 & 4) != 0) {
            list = groupChatFile.messages;
        }
        return groupChatFile.copy(i, groupChat, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GroupChat getGroup() {
        return this.group;
    }

    public final List<GroupMessage> component3() {
        return this.messages;
    }

    public final GroupChatFile copy(int version, GroupChat group, List<GroupMessage> messages) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new GroupChatFile(version, group, messages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupChatFile)) {
            return false;
        }
        GroupChatFile groupChatFile = (GroupChatFile) other;
        return this.version == groupChatFile.version && Intrinsics.areEqual(this.group, groupChatFile.group) && Intrinsics.areEqual(this.messages, groupChatFile.messages);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.version) * 31) + this.group.hashCode()) * 31) + this.messages.hashCode();
    }

    public String toString() {
        return "GroupChatFile(version=" + this.version + ", group=" + this.group + ", messages=" + this.messages + ")";
    }

    /* JADX INFO: compiled from: GroupChatStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChatFile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/mibot/groups/GroupChatFile;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<GroupChatFile> serializer() {
            return GroupChatFile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GroupChatFile(int seen0, int version, GroupChat group, List messages, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (seen0 & 2)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 2, GroupChatFile$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.version = 1;
        } else {
            this.version = version;
        }
        this.group = group;
        if ((seen0 & 4) == 0) {
            this.messages = CollectionsKt.emptyList();
        } else {
            this.messages = messages;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(GroupChatFile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.version != 1) {
            output.encodeIntElement(serialDesc, 0, self.version);
        }
        output.encodeSerializableElement(serialDesc, 1, GroupChat$$serializer.INSTANCE, self.group);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.messages, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.messages);
        }
    }

    public GroupChatFile(int version, GroupChat group, List<GroupMessage> messages) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.version = version;
        this.group = group;
        this.messages = messages;
    }

    public /* synthetic */ GroupChatFile(int i, GroupChat groupChat, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, groupChat, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final int getVersion() {
        return this.version;
    }

    public final GroupChat getGroup() {
        return this.group;
    }

    public final List<GroupMessage> getMessages() {
        return this.messages;
    }
}
