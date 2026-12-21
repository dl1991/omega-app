package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Described.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/ElementQuery;", "", "text", "", InterfacesKt.DESCRIBED_ROLE, "field", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getRole", "getField", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ElementQuery {
    private final boolean field;
    private final String role;
    private final String text;

    public static /* synthetic */ ElementQuery copy$default(ElementQuery elementQuery, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = elementQuery.text;
        }
        if ((i & 2) != 0) {
            str2 = elementQuery.role;
        }
        if ((i & 4) != 0) {
            z = elementQuery.field;
        }
        return elementQuery.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getField() {
        return this.field;
    }

    public final ElementQuery copy(String text, String role, boolean field) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ElementQuery(text, role, field);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ElementQuery)) {
            return false;
        }
        ElementQuery elementQuery = (ElementQuery) other;
        return Intrinsics.areEqual(this.text, elementQuery.text) && Intrinsics.areEqual(this.role, elementQuery.role) && this.field == elementQuery.field;
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + (this.role == null ? 0 : this.role.hashCode())) * 31) + Boolean.hashCode(this.field);
    }

    public String toString() {
        return "ElementQuery(text=" + this.text + ", role=" + this.role + ", field=" + this.field + ")";
    }

    public ElementQuery(String text, String role, boolean field) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.role = role;
        this.field = field;
    }

    public /* synthetic */ ElementQuery(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z);
    }

    public final boolean getField() {
        return this.field;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }
}
