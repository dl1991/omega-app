package com.openminis.app.ui.chat;

import com.mibot.core.uistate.UiStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/TaskItem;", "", UiStates.CHECKED, "", "text", "", "children", "", "Lcom/openminis/app/ui/chat/MdBlock;", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "getChecked", "()Z", "getText", "()Ljava/lang/String;", "getChildren", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class TaskItem {
    private final boolean checked;
    private final List<MdBlock> children;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskItem copy$default(TaskItem taskItem, boolean z, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = taskItem.checked;
        }
        if ((i & 2) != 0) {
            str = taskItem.text;
        }
        if ((i & 4) != 0) {
            list = taskItem.children;
        }
        return taskItem.copy(z, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<MdBlock> component3() {
        return this.children;
    }

    public final TaskItem copy(boolean checked, String text, List<? extends MdBlock> children) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(children, "children");
        return new TaskItem(checked, text, children);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskItem)) {
            return false;
        }
        TaskItem taskItem = (TaskItem) other;
        return this.checked == taskItem.checked && Intrinsics.areEqual(this.text, taskItem.text) && Intrinsics.areEqual(this.children, taskItem.children);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.checked) * 31) + this.text.hashCode()) * 31) + this.children.hashCode();
    }

    public String toString() {
        return "TaskItem(checked=" + this.checked + ", text=" + this.text + ", children=" + this.children + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskItem(boolean checked, String text, List<? extends MdBlock> children) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(children, "children");
        this.checked = checked;
        this.text = text;
        this.children = children;
    }

    public /* synthetic */ TaskItem(boolean z, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final List<MdBlock> getChildren() {
        return this.children;
    }

    public final String getText() {
        return this.text;
    }
}
