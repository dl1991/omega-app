package com.openminis.app.mibot.groups;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GroupChatStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000234BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB_\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u00065"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChat;", "", "id", "", ChatSearchUnits.TITLE, "memberBotIds", "", "createdAt", "", "updatedAt", "maxRounds", "", "tokenBudget", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;JJIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getMemberBotIds", "()Ljava/util/List;", "getCreatedAt", "()J", "getUpdatedAt", "getMaxRounds", "()I", "getTokenBudget", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class GroupChat {
    public static final int DEFAULT_MAX_ROUNDS = 3;
    public static final int DEFAULT_TOKEN_BUDGET = 24000;
    public static final int MAX_ROUNDS_LIMIT = 8;
    private final long createdAt;
    private final String id;
    private final int maxRounds;
    private final List<String> memberBotIds;
    private final String title;
    private final int tokenBudget;
    private final long updatedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<String> component3() {
        return this.memberBotIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxRounds() {
        return this.maxRounds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTokenBudget() {
        return this.tokenBudget;
    }

    public final GroupChat copy(String id, String title, List<String> memberBotIds, long createdAt, long updatedAt, int maxRounds, int tokenBudget) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(memberBotIds, "memberBotIds");
        return new GroupChat(id, title, memberBotIds, createdAt, updatedAt, maxRounds, tokenBudget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupChat)) {
            return false;
        }
        GroupChat groupChat = (GroupChat) other;
        return Intrinsics.areEqual(this.id, groupChat.id) && Intrinsics.areEqual(this.title, groupChat.title) && Intrinsics.areEqual(this.memberBotIds, groupChat.memberBotIds) && this.createdAt == groupChat.createdAt && this.updatedAt == groupChat.updatedAt && this.maxRounds == groupChat.maxRounds && this.tokenBudget == groupChat.tokenBudget;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.memberBotIds.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + Integer.hashCode(this.maxRounds)) * 31) + Integer.hashCode(this.tokenBudget);
    }

    public String toString() {
        return "GroupChat(id=" + this.id + ", title=" + this.title + ", memberBotIds=" + this.memberBotIds + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", maxRounds=" + this.maxRounds + ", tokenBudget=" + this.tokenBudget + ")";
    }

    public /* synthetic */ GroupChat(int seen0, String id, String title, List memberBotIds, long createdAt, long updatedAt, int maxRounds, int tokenBudget, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (seen0 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, GroupChat$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.title = title;
        this.memberBotIds = memberBotIds;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        if ((seen0 & 32) == 0) {
            this.maxRounds = 3;
        } else {
            this.maxRounds = maxRounds;
        }
        if ((seen0 & 64) == 0) {
            this.tokenBudget = 24000;
        } else {
            this.tokenBudget = tokenBudget;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(GroupChat self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.title);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.memberBotIds);
        output.encodeLongElement(serialDesc, 3, self.createdAt);
        output.encodeLongElement(serialDesc, 4, self.updatedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.maxRounds != 3) {
            output.encodeIntElement(serialDesc, 5, self.maxRounds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.tokenBudget != 24000) {
            output.encodeIntElement(serialDesc, 6, self.tokenBudget);
        }
    }

    public GroupChat(String id, String title, List<String> memberBotIds, long createdAt, long updatedAt, int maxRounds, int tokenBudget) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(memberBotIds, "memberBotIds");
        this.id = id;
        this.title = title;
        this.memberBotIds = memberBotIds;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.maxRounds = maxRounds;
        this.tokenBudget = tokenBudget;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GroupChat(String str, String str2, List list, long j, long j2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4;
        int i5;
        if ((i3 & 32) == 0) {
            i4 = i;
        } else {
            i4 = 3;
        }
        if ((i3 & 64) == 0) {
            i5 = i2;
        } else {
            i5 = 24000;
        }
        this(str, str2, list, j, j2, i4, i5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<String> getMemberBotIds() {
        return this.memberBotIds;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getMaxRounds() {
        return this.maxRounds;
    }

    public final int getTokenBudget() {
        return this.tokenBudget;
    }

    /* JADX INFO: compiled from: GroupChatStore.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChat$Companion;", "", "<init>", "()V", "DEFAULT_MAX_ROUNDS", "", "MAX_ROUNDS_LIMIT", "DEFAULT_TOKEN_BUDGET", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/mibot/groups/GroupChat;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GroupChat> serializer() {
            return GroupChat$$serializer.INSTANCE;
        }
    }
}
