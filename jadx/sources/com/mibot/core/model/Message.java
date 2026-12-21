package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\fHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/mibot/core/model/Message;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/mibot/core/model/Role;", "parts", "", "Lcom/mibot/core/model/Part;", "author", "Lcom/mibot/core/model/Author;", "<init>", "(Lcom/mibot/core/model/Role;Ljava/util/List;Lcom/mibot/core/model/Author;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/mibot/core/model/Role;Ljava/util/List;Lcom/mibot/core/model/Author;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRole", "()Lcom/mibot/core/model/Role;", "getParts", "()Ljava/util/List;", "getAuthor", "()Lcom/mibot/core/model/Author;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Message {
    private final Author author;
    private final List<Part> parts;
    private final Role role;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {Role.INSTANCE.serializer(), new ArrayListSerializer(new SealedClassSerializer("com.mibot.core.model.Part", Reflection.getOrCreateKotlinClass(Part.class), new KClass[]{Reflection.getOrCreateKotlinClass(Part.Image.class), Reflection.getOrCreateKotlinClass(Part.Text.class), Reflection.getOrCreateKotlinClass(Part.Thinking.class), Reflection.getOrCreateKotlinClass(Part.ToolCall.class), Reflection.getOrCreateKotlinClass(Part.ToolResult.class)}, new KSerializer[]{Part$Image$$serializer.INSTANCE, Part$Text$$serializer.INSTANCE, Part$Thinking$$serializer.INSTANCE, Part$ToolCall$$serializer.INSTANCE, Part$ToolResult$$serializer.INSTANCE}, new Annotation[0])), Author.INSTANCE.serializer()};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message copy$default(Message message, Role role, List list, Author author, int i, Object obj) {
        if ((i & 1) != 0) {
            role = message.role;
        }
        if ((i & 2) != 0) {
            list = message.parts;
        }
        if ((i & 4) != 0) {
            author = message.author;
        }
        return message.copy(role, list, author);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    public final List<Part> component2() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Author getAuthor() {
        return this.author;
    }

    public final Message copy(Role role, List<? extends Part> parts, Author author) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(author, "author");
        return new Message(role, parts, author);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return this.role == message.role && Intrinsics.areEqual(this.parts, message.parts) && this.author == message.author;
    }

    public int hashCode() {
        return (((this.role.hashCode() * 31) + this.parts.hashCode()) * 31) + this.author.hashCode();
    }

    public String toString() {
        return "Message(role=" + this.role + ", parts=" + this.parts + ", author=" + this.author + ")";
    }

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/model/Message$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Message> serializer() {
            return Message$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Message(int seen0, Role role, List parts, Author author, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, Message$$serializer.INSTANCE.getDescriptor());
        }
        this.role = role;
        this.parts = parts;
        this.author = author;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Message self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, kSerializerArr[0], self.role);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.parts);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.author);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Message(Role role, List<? extends Part> parts, Author author) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(author, "author");
        this.role = role;
        this.parts = parts;
        this.author = author;
    }

    public final Author getAuthor() {
        return this.author;
    }

    public final List<Part> getParts() {
        return this.parts;
    }

    public final Role getRole() {
        return this.role;
    }
}
