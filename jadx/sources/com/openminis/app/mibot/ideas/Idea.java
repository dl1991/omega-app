package com.openminis.app.mibot.ideas;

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

/* JADX INFO: compiled from: IdeaStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J;\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/openminis/app/mibot/ideas/Idea;", "", "id", "", "text", "color", "", "pinned", "", "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;IZJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getText", "getColor", "()I", "getPinned", "()Z", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Idea {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int color;
    private final String id;
    private final boolean pinned;
    private final String text;
    private final long updatedAt;

    public static /* synthetic */ Idea copy$default(Idea idea, String str, String str2, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = idea.id;
        }
        if ((i2 & 2) != 0) {
            str2 = idea.text;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = idea.color;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = idea.pinned;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            j = idea.updatedAt;
        }
        return idea.copy(str, str3, i3, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPinned() {
        return this.pinned;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Idea copy(String id, String text, int color, boolean pinned, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Idea(id, text, color, pinned, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Idea)) {
            return false;
        }
        Idea idea = (Idea) other;
        return Intrinsics.areEqual(this.id, idea.id) && Intrinsics.areEqual(this.text, idea.text) && this.color == idea.color && this.pinned == idea.pinned && this.updatedAt == idea.updatedAt;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.color)) * 31) + Boolean.hashCode(this.pinned)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "Idea(id=" + this.id + ", text=" + this.text + ", color=" + this.color + ", pinned=" + this.pinned + ", updatedAt=" + this.updatedAt + ")";
    }

    /* JADX INFO: compiled from: IdeaStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mibot/ideas/Idea$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/mibot/ideas/Idea;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Idea> serializer() {
            return Idea$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Idea(int seen0, String id, String text, int color, boolean pinned, long updatedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (19 != (seen0 & 19)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 19, Idea$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.text = text;
        if ((seen0 & 4) == 0) {
            this.color = 0;
        } else {
            this.color = color;
        }
        if ((seen0 & 8) == 0) {
            this.pinned = false;
        } else {
            this.pinned = pinned;
        }
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(Idea self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.text);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.color != 0) {
            output.encodeIntElement(serialDesc, 2, self.color);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.pinned) {
            output.encodeBooleanElement(serialDesc, 3, self.pinned);
        }
        output.encodeLongElement(serialDesc, 4, self.updatedAt);
    }

    public Idea(String id, String text, int color, boolean pinned, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.text = text;
        this.color = color;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Idea(String str, String str2, int i, boolean z, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        boolean z2;
        if ((i2 & 4) == 0) {
            i3 = i;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(str, str2, i3, z2, j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}
