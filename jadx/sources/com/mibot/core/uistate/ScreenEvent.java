package com.mibot.core.uistate;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/uistate/ScreenEvent;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "packageName", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getPackageName", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenEvent {
    private final String packageName;
    private final String text;
    private final String type;

    public static /* synthetic */ ScreenEvent copy$default(ScreenEvent screenEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = screenEvent.type;
        }
        if ((i & 2) != 0) {
            str2 = screenEvent.packageName;
        }
        if ((i & 4) != 0) {
            str3 = screenEvent.text;
        }
        return screenEvent.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ScreenEvent copy(String type, String packageName, String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ScreenEvent(type, packageName, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenEvent)) {
            return false;
        }
        ScreenEvent screenEvent = (ScreenEvent) other;
        return Intrinsics.areEqual(this.type, screenEvent.type) && Intrinsics.areEqual(this.packageName, screenEvent.packageName) && Intrinsics.areEqual(this.text, screenEvent.text);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + (this.text != null ? this.text.hashCode() : 0);
    }

    public String toString() {
        return "ScreenEvent(type=" + this.type + ", packageName=" + this.packageName + ", text=" + this.text + ")";
    }

    public ScreenEvent(String type, String packageName, String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.packageName = packageName;
        this.text = text;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }
}
