package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiTree.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010$\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010/\u001a\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000301J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005HÆ\u0003JÓ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005HÆ\u0001J\u0013\u0010E\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0006HÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001d¨\u0006I"}, d2 = {"Lcom/mibot/core/uistate/UiTreeNode;", "", InterfacesKt.DESCRIBED_ROLE, "", "bounds", "", "", "ref", "text", "description", "hintText", "resourceId", "clickable", "", "editable", "scrollable", "checkable", UiStates.CHECKED, UiStates.SELECTED, "enabled", "focused", "secret", "wheel", "children", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZZZZZLjava/util/List;)V", "getRole", "()Ljava/lang/String;", "getBounds", "()Ljava/util/List;", "getRef", "getText", "getDescription", "getHintText", "getResourceId", "getClickable", "()Z", "getEditable", "getScrollable", "getCheckable", "getChecked", "getSelected", "getEnabled", "getFocused", "getSecret", "getWheel", "getChildren", "withRefs", "refs", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UiTreeNode {
    private final List<Integer> bounds;
    private final boolean checkable;
    private final boolean checked;
    private final List<UiTreeNode> children;
    private final boolean clickable;
    private final String description;
    private final boolean editable;
    private final boolean enabled;
    private final boolean focused;
    private final String hintText;
    private final String ref;
    private final String resourceId;
    private final String role;
    private final boolean scrollable;
    private final boolean secret;
    private final boolean selected;
    private final String text;
    private final boolean wheel;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UiTreeNode copy$default(UiTreeNode uiTreeNode, String str, List list, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, List list2, int i, Object obj) {
        return uiTreeNode.copy((i & 1) != 0 ? uiTreeNode.role : str, (i & 2) != 0 ? uiTreeNode.bounds : list, (i & 4) != 0 ? uiTreeNode.ref : str2, (i & 8) != 0 ? uiTreeNode.text : str3, (i & 16) != 0 ? uiTreeNode.description : str4, (i & 32) != 0 ? uiTreeNode.hintText : str5, (i & 64) != 0 ? uiTreeNode.resourceId : str6, (i & 128) != 0 ? uiTreeNode.clickable : z, (i & 256) != 0 ? uiTreeNode.editable : z2, (i & 512) != 0 ? uiTreeNode.scrollable : z3, (i & 1024) != 0 ? uiTreeNode.checkable : z4, (i & 2048) != 0 ? uiTreeNode.checked : z5, (i & 4096) != 0 ? uiTreeNode.selected : z6, (i & 8192) != 0 ? uiTreeNode.enabled : z7, (i & 16384) != 0 ? uiTreeNode.focused : z8, (i & 32768) != 0 ? uiTreeNode.secret : z9, (i & 65536) != 0 ? uiTreeNode.wheel : z10, (i & 131072) != 0 ? uiTreeNode.children : list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getScrollable() {
        return this.scrollable;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getCheckable() {
        return this.checkable;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getFocused() {
        return this.focused;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getWheel() {
        return this.wheel;
    }

    public final List<UiTreeNode> component18() {
        return this.children;
    }

    public final List<Integer> component2() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHintText() {
        return this.hintText;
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

    public final UiTreeNode copy(String role, List<Integer> bounds, String ref, String text, String description, String hintText, String resourceId, boolean clickable, boolean editable, boolean scrollable, boolean checkable, boolean checked, boolean selected, boolean enabled, boolean focused, boolean secret, boolean wheel, List<UiTreeNode> children) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(children, "children");
        return new UiTreeNode(role, bounds, ref, text, description, hintText, resourceId, clickable, editable, scrollable, checkable, checked, selected, enabled, focused, secret, wheel, children);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiTreeNode)) {
            return false;
        }
        UiTreeNode uiTreeNode = (UiTreeNode) other;
        return Intrinsics.areEqual(this.role, uiTreeNode.role) && Intrinsics.areEqual(this.bounds, uiTreeNode.bounds) && Intrinsics.areEqual(this.ref, uiTreeNode.ref) && Intrinsics.areEqual(this.text, uiTreeNode.text) && Intrinsics.areEqual(this.description, uiTreeNode.description) && Intrinsics.areEqual(this.hintText, uiTreeNode.hintText) && Intrinsics.areEqual(this.resourceId, uiTreeNode.resourceId) && this.clickable == uiTreeNode.clickable && this.editable == uiTreeNode.editable && this.scrollable == uiTreeNode.scrollable && this.checkable == uiTreeNode.checkable && this.checked == uiTreeNode.checked && this.selected == uiTreeNode.selected && this.enabled == uiTreeNode.enabled && this.focused == uiTreeNode.focused && this.secret == uiTreeNode.secret && this.wheel == uiTreeNode.wheel && Intrinsics.areEqual(this.children, uiTreeNode.children);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.role.hashCode() * 31) + this.bounds.hashCode()) * 31) + (this.ref == null ? 0 : this.ref.hashCode())) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.hintText == null ? 0 : this.hintText.hashCode())) * 31) + (this.resourceId != null ? this.resourceId.hashCode() : 0)) * 31) + Boolean.hashCode(this.clickable)) * 31) + Boolean.hashCode(this.editable)) * 31) + Boolean.hashCode(this.scrollable)) * 31) + Boolean.hashCode(this.checkable)) * 31) + Boolean.hashCode(this.checked)) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.focused)) * 31) + Boolean.hashCode(this.secret)) * 31) + Boolean.hashCode(this.wheel)) * 31) + this.children.hashCode();
    }

    public String toString() {
        return "UiTreeNode(role=" + this.role + ", bounds=" + this.bounds + ", ref=" + this.ref + ", text=" + this.text + ", description=" + this.description + ", hintText=" + this.hintText + ", resourceId=" + this.resourceId + ", clickable=" + this.clickable + ", editable=" + this.editable + ", scrollable=" + this.scrollable + ", checkable=" + this.checkable + ", checked=" + this.checked + ", selected=" + this.selected + ", enabled=" + this.enabled + ", focused=" + this.focused + ", secret=" + this.secret + ", wheel=" + this.wheel + ", children=" + this.children + ")";
    }

    public UiTreeNode(String role, List<Integer> bounds, String ref, String text, String description, String hintText, String resourceId, boolean clickable, boolean editable, boolean scrollable, boolean checkable, boolean checked, boolean selected, boolean enabled, boolean focused, boolean secret, boolean wheel, List<UiTreeNode> children) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(children, "children");
        this.role = role;
        this.bounds = bounds;
        this.ref = ref;
        this.text = text;
        this.description = description;
        this.hintText = hintText;
        this.resourceId = resourceId;
        this.clickable = clickable;
        this.editable = editable;
        this.scrollable = scrollable;
        this.checkable = checkable;
        this.checked = checked;
        this.selected = selected;
        this.enabled = enabled;
        this.focused = focused;
        this.secret = secret;
        this.wheel = wheel;
        this.children = children;
    }

    public /* synthetic */ UiTreeNode(String str, List list, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? false : z4, (i & 2048) != 0 ? false : z5, (i & 4096) != 0 ? false : z6, (i & 8192) != 0 ? true : z7, (i & 16384) != 0 ? false : z8, (32768 & i) != 0 ? false : z9, (65536 & i) != 0 ? false : z10, (i & 131072) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getRole() {
        return this.role;
    }

    public final List<Integer> getBounds() {
        return this.bounds;
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getText() {
        return this.text;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHintText() {
        return this.hintText;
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

    public final boolean getCheckable() {
        return this.checkable;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getFocused() {
        return this.focused;
    }

    public final boolean getSecret() {
        return this.secret;
    }

    public final boolean getWheel() {
        return this.wheel;
    }

    public final List<UiTreeNode> getChildren() {
        return this.children;
    }

    public final UiTreeNode withRefs(Map<String, String> refs) {
        Intrinsics.checkNotNullParameter(refs, "refs");
        String it = this.ref;
        if (it != null) {
            String str = refs.get(it);
            if (str != null) {
                it = str;
            }
        } else {
            it = null;
        }
        String str2 = it;
        Iterable $this$map$iv = this.children;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((UiTreeNode) item$iv$iv).withRefs(refs));
        }
        return copy$default(this, null, null, str2, null, null, null, null, false, false, false, false, false, false, false, false, false, false, (List) destination$iv$iv, 131067, null);
    }
}
