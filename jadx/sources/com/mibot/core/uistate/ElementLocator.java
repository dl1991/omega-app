package com.mibot.core.uistate;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Accuracy.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/mibot/core/uistate/ElementLocator;", "", InterfacesKt.DESCRIBED_ROLE, "", HintConstants.AUTOFILL_HINT_NAME, "resourceId", "centerX", "", "centerY", "context", "hint", "", "inList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZZ)V", "getRole", "()Ljava/lang/String;", "getName", "getResourceId", "getCenterX", "()I", "getCenterY", "getContext", "getHint", "()Z", "getInList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ElementLocator {
    private final int centerX;
    private final int centerY;
    private final String context;
    private final boolean hint;
    private final boolean inList;
    private final String name;
    private final String resourceId;
    private final String role;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCenterX() {
        return this.centerX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCenterY() {
        return this.centerY;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHint() {
        return this.hint;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getInList() {
        return this.inList;
    }

    public final ElementLocator copy(String role, String name, String resourceId, int centerX, int centerY, String context, boolean hint, boolean inList) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ElementLocator(role, name, resourceId, centerX, centerY, context, hint, inList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ElementLocator)) {
            return false;
        }
        ElementLocator elementLocator = (ElementLocator) other;
        return Intrinsics.areEqual(this.role, elementLocator.role) && Intrinsics.areEqual(this.name, elementLocator.name) && Intrinsics.areEqual(this.resourceId, elementLocator.resourceId) && this.centerX == elementLocator.centerX && this.centerY == elementLocator.centerY && Intrinsics.areEqual(this.context, elementLocator.context) && this.hint == elementLocator.hint && this.inList == elementLocator.inList;
    }

    public int hashCode() {
        return (((((((((((((this.role.hashCode() * 31) + this.name.hashCode()) * 31) + (this.resourceId == null ? 0 : this.resourceId.hashCode())) * 31) + Integer.hashCode(this.centerX)) * 31) + Integer.hashCode(this.centerY)) * 31) + (this.context != null ? this.context.hashCode() : 0)) * 31) + Boolean.hashCode(this.hint)) * 31) + Boolean.hashCode(this.inList);
    }

    public String toString() {
        return "ElementLocator(role=" + this.role + ", name=" + this.name + ", resourceId=" + this.resourceId + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", context=" + this.context + ", hint=" + this.hint + ", inList=" + this.inList + ")";
    }

    public ElementLocator(String role, String name, String resourceId, int centerX, int centerY, String context, boolean hint, boolean inList) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        this.role = role;
        this.name = name;
        this.resourceId = resourceId;
        this.centerX = centerX;
        this.centerY = centerY;
        this.context = context;
        this.hint = hint;
        this.inList = inList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ElementLocator(String str, String str2, String str3, int i, int i2, String str4, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        boolean z4;
        if ((i3 & 64) == 0) {
            z3 = z;
        } else {
            z3 = false;
        }
        if ((i3 & 128) == 0) {
            z4 = z2;
        } else {
            z4 = false;
        }
        this(str, str2, str3, i, i2, str4, z3, z4);
    }

    public final String getRole() {
        return this.role;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final String getContext() {
        return this.context;
    }

    public final boolean getHint() {
        return this.hint;
    }

    public final boolean getInList() {
        return this.inList;
    }
}
