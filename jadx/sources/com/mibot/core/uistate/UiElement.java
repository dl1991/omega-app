package com.mibot.core.uistate;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017HÆ\u0003JÉ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\r2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017HÆ\u0001J\u0013\u0010D\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0007HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b1\u0010%¨\u0006H"}, d2 = {"Lcom/mibot/core/uistate/UiElement;", "", "ref", "", InterfacesKt.DESCRIBED_ROLE, HintConstants.AUTOFILL_HINT_NAME, "centerX", "", "centerY", "bounds", "", "resourceId", "clickable", "", "editable", "scrollable", "hint", "focused", "keyShortcuts", "secret", "placeholder", "searchField", "states", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;ZZZZZLjava/util/List;ZLjava/lang/String;ZLjava/util/Set;)V", "getRef", "()Ljava/lang/String;", "getRole", "getName", "getCenterX", "()I", "getCenterY", "getBounds", "()Ljava/util/List;", "getResourceId", "getClickable", "()Z", "getEditable", "getScrollable", "getHint", "getFocused", "getKeyShortcuts", "getSecret", "getPlaceholder", "getSearchField", "getStates", "()Ljava/util/Set;", "meaningful", "getMeaningful", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UiElement {
    private final List<Integer> bounds;
    private final int centerX;
    private final int centerY;
    private final boolean clickable;
    private final boolean editable;
    private final boolean focused;
    private final boolean hint;
    private final List<String> keyShortcuts;
    private final String name;
    private final String placeholder;
    private final String ref;
    private final String resourceId;
    private final String role;
    private final boolean scrollable;
    private final boolean searchField;
    private final boolean secret;
    private final Set<String> states;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getScrollable() {
        return this.scrollable;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHint() {
        return this.hint;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getFocused() {
        return this.focused;
    }

    public final List<String> component13() {
        return this.keyShortcuts;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getSearchField() {
        return this.searchField;
    }

    public final Set<String> component17() {
        return this.states;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCenterX() {
        return this.centerX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCenterY() {
        return this.centerY;
    }

    public final List<Integer> component6() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getEditable() {
        return this.editable;
    }

    public final UiElement copy(String ref, String role, String name, int centerX, int centerY, List<Integer> bounds, String resourceId, boolean clickable, boolean editable, boolean scrollable, boolean hint, boolean focused, List<String> keyShortcuts, boolean secret, String placeholder, boolean searchField, Set<String> states) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(keyShortcuts, "keyShortcuts");
        Intrinsics.checkNotNullParameter(states, "states");
        return new UiElement(ref, role, name, centerX, centerY, bounds, resourceId, clickable, editable, scrollable, hint, focused, keyShortcuts, secret, placeholder, searchField, states);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiElement)) {
            return false;
        }
        UiElement uiElement = (UiElement) other;
        return Intrinsics.areEqual(this.ref, uiElement.ref) && Intrinsics.areEqual(this.role, uiElement.role) && Intrinsics.areEqual(this.name, uiElement.name) && this.centerX == uiElement.centerX && this.centerY == uiElement.centerY && Intrinsics.areEqual(this.bounds, uiElement.bounds) && Intrinsics.areEqual(this.resourceId, uiElement.resourceId) && this.clickable == uiElement.clickable && this.editable == uiElement.editable && this.scrollable == uiElement.scrollable && this.hint == uiElement.hint && this.focused == uiElement.focused && Intrinsics.areEqual(this.keyShortcuts, uiElement.keyShortcuts) && this.secret == uiElement.secret && Intrinsics.areEqual(this.placeholder, uiElement.placeholder) && this.searchField == uiElement.searchField && Intrinsics.areEqual(this.states, uiElement.states);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.ref.hashCode() * 31) + this.role.hashCode()) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.centerX)) * 31) + Integer.hashCode(this.centerY)) * 31) + this.bounds.hashCode()) * 31) + (this.resourceId == null ? 0 : this.resourceId.hashCode())) * 31) + Boolean.hashCode(this.clickable)) * 31) + Boolean.hashCode(this.editable)) * 31) + Boolean.hashCode(this.scrollable)) * 31) + Boolean.hashCode(this.hint)) * 31) + Boolean.hashCode(this.focused)) * 31) + this.keyShortcuts.hashCode()) * 31) + Boolean.hashCode(this.secret)) * 31) + (this.placeholder != null ? this.placeholder.hashCode() : 0)) * 31) + Boolean.hashCode(this.searchField)) * 31) + this.states.hashCode();
    }

    public String toString() {
        return "UiElement(ref=" + this.ref + ", role=" + this.role + ", name=" + this.name + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", bounds=" + this.bounds + ", resourceId=" + this.resourceId + ", clickable=" + this.clickable + ", editable=" + this.editable + ", scrollable=" + this.scrollable + ", hint=" + this.hint + ", focused=" + this.focused + ", keyShortcuts=" + this.keyShortcuts + ", secret=" + this.secret + ", placeholder=" + this.placeholder + ", searchField=" + this.searchField + ", states=" + this.states + ")";
    }

    public UiElement(String ref, String role, String name, int centerX, int centerY, List<Integer> bounds, String resourceId, boolean clickable, boolean editable, boolean scrollable, boolean hint, boolean focused, List<String> keyShortcuts, boolean secret, String placeholder, boolean searchField, Set<String> states) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(keyShortcuts, "keyShortcuts");
        Intrinsics.checkNotNullParameter(states, "states");
        this.ref = ref;
        this.role = role;
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
        this.bounds = bounds;
        this.resourceId = resourceId;
        this.clickable = clickable;
        this.editable = editable;
        this.scrollable = scrollable;
        this.hint = hint;
        this.focused = focused;
        this.keyShortcuts = keyShortcuts;
        this.secret = secret;
        this.placeholder = placeholder;
        this.searchField = searchField;
        this.states = states;
    }

    public /* synthetic */ UiElement(String str, String str2, String str3, int i, int i2, List list, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List list2, boolean z6, String str5, boolean z7, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, i2, list, str4, z, z2, z3, (i3 & 1024) != 0 ? false : z4, (i3 & 2048) != 0 ? false : z5, (i3 & 4096) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 8192) != 0 ? false : z6, (i3 & 16384) != 0 ? null : str5, (32768 & i3) != 0 ? false : z7, (i3 & 65536) != 0 ? SetsKt.emptySet() : set);
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final List<Integer> getBounds() {
        return this.bounds;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final boolean getScrollable() {
        return this.scrollable;
    }

    public final boolean getHint() {
        return this.hint;
    }

    public final boolean getFocused() {
        return this.focused;
    }

    public final List<String> getKeyShortcuts() {
        return this.keyShortcuts;
    }

    public final boolean getSecret() {
        return this.secret;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getSearchField() {
        return this.searchField;
    }

    public final Set<String> getStates() {
        return this.states;
    }

    public final boolean getMeaningful() {
        return !StringsKt.isBlank(this.name) || this.clickable || this.editable || this.scrollable;
    }
}
