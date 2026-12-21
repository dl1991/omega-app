package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u00ad\u0001\u0010\u001f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R!\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006&"}, d2 = {"Lcom/openminis/app/ui/chat/SelectionToolbarActions;", "", "resolveSelectionMarkdown", "Lkotlin/Function0;", "", "onAddToInput", "Lkotlin/Function1;", "", "onReadAloud", "onReadFromStart", "onShareChat", "onRegenerate", "onDeleteMessage", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getResolveSelectionMarkdown", "()Lkotlin/jvm/functions/Function0;", "getOnAddToInput", "()Lkotlin/jvm/functions/Function1;", "getOnReadAloud", "getOnReadFromStart", "getOnShareChat", "getOnRegenerate", "getOnDeleteMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelectionToolbarActions {
    public static final int $stable = 0;
    private final Function1<String, Unit> onAddToInput;
    private final Function1<String, Unit> onDeleteMessage;
    private final Function1<String, Unit> onReadAloud;
    private final Function1<String, Unit> onReadFromStart;
    private final Function1<String, Unit> onRegenerate;
    private final Function1<String, Unit> onShareChat;
    private final Function0<String> resolveSelectionMarkdown;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectionToolbarActions copy$default(SelectionToolbarActions selectionToolbarActions, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = selectionToolbarActions.resolveSelectionMarkdown;
        }
        if ((i & 2) != 0) {
            function1 = selectionToolbarActions.onAddToInput;
        }
        Function1 function7 = function1;
        if ((i & 4) != 0) {
            function2 = selectionToolbarActions.onReadAloud;
        }
        Function1 function8 = function2;
        if ((i & 8) != 0) {
            function3 = selectionToolbarActions.onReadFromStart;
        }
        Function1 function9 = function3;
        if ((i & 16) != 0) {
            function4 = selectionToolbarActions.onShareChat;
        }
        Function1 function10 = function4;
        if ((i & 32) != 0) {
            function5 = selectionToolbarActions.onRegenerate;
        }
        Function1 function11 = function5;
        if ((i & 64) != 0) {
            function6 = selectionToolbarActions.onDeleteMessage;
        }
        return selectionToolbarActions.copy(function0, function7, function8, function9, function10, function11, function6);
    }

    public final Function0<String> component1() {
        return this.resolveSelectionMarkdown;
    }

    public final Function1<String, Unit> component2() {
        return this.onAddToInput;
    }

    public final Function1<String, Unit> component3() {
        return this.onReadAloud;
    }

    public final Function1<String, Unit> component4() {
        return this.onReadFromStart;
    }

    public final Function1<String, Unit> component5() {
        return this.onShareChat;
    }

    public final Function1<String, Unit> component6() {
        return this.onRegenerate;
    }

    public final Function1<String, Unit> component7() {
        return this.onDeleteMessage;
    }

    public final SelectionToolbarActions copy(Function0<String> resolveSelectionMarkdown, Function1<? super String, Unit> onAddToInput, Function1<? super String, Unit> onReadAloud, Function1<? super String, Unit> onReadFromStart, Function1<? super String, Unit> onShareChat, Function1<? super String, Unit> onRegenerate, Function1<? super String, Unit> onDeleteMessage) {
        Intrinsics.checkNotNullParameter(resolveSelectionMarkdown, "resolveSelectionMarkdown");
        return new SelectionToolbarActions(resolveSelectionMarkdown, onAddToInput, onReadAloud, onReadFromStart, onShareChat, onRegenerate, onDeleteMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionToolbarActions)) {
            return false;
        }
        SelectionToolbarActions selectionToolbarActions = (SelectionToolbarActions) other;
        return Intrinsics.areEqual(this.resolveSelectionMarkdown, selectionToolbarActions.resolveSelectionMarkdown) && Intrinsics.areEqual(this.onAddToInput, selectionToolbarActions.onAddToInput) && Intrinsics.areEqual(this.onReadAloud, selectionToolbarActions.onReadAloud) && Intrinsics.areEqual(this.onReadFromStart, selectionToolbarActions.onReadFromStart) && Intrinsics.areEqual(this.onShareChat, selectionToolbarActions.onShareChat) && Intrinsics.areEqual(this.onRegenerate, selectionToolbarActions.onRegenerate) && Intrinsics.areEqual(this.onDeleteMessage, selectionToolbarActions.onDeleteMessage);
    }

    public int hashCode() {
        return (((((((((((this.resolveSelectionMarkdown.hashCode() * 31) + (this.onAddToInput == null ? 0 : this.onAddToInput.hashCode())) * 31) + (this.onReadAloud == null ? 0 : this.onReadAloud.hashCode())) * 31) + (this.onReadFromStart == null ? 0 : this.onReadFromStart.hashCode())) * 31) + (this.onShareChat == null ? 0 : this.onShareChat.hashCode())) * 31) + (this.onRegenerate == null ? 0 : this.onRegenerate.hashCode())) * 31) + (this.onDeleteMessage != null ? this.onDeleteMessage.hashCode() : 0);
    }

    public String toString() {
        return "SelectionToolbarActions(resolveSelectionMarkdown=" + this.resolveSelectionMarkdown + ", onAddToInput=" + this.onAddToInput + ", onReadAloud=" + this.onReadAloud + ", onReadFromStart=" + this.onReadFromStart + ", onShareChat=" + this.onShareChat + ", onRegenerate=" + this.onRegenerate + ", onDeleteMessage=" + this.onDeleteMessage + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectionToolbarActions(Function0<String> resolveSelectionMarkdown, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Function1<? super String, Unit> function4, Function1<? super String, Unit> function5, Function1<? super String, Unit> function6) {
        Intrinsics.checkNotNullParameter(resolveSelectionMarkdown, "resolveSelectionMarkdown");
        this.resolveSelectionMarkdown = resolveSelectionMarkdown;
        this.onAddToInput = function1;
        this.onReadAloud = function2;
        this.onReadFromStart = function3;
        this.onShareChat = function4;
        this.onRegenerate = function5;
        this.onDeleteMessage = function6;
    }

    public /* synthetic */ SelectionToolbarActions(Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? null : function1, (i & 4) != 0 ? null : function2, (i & 8) != 0 ? null : function3, (i & 16) != 0 ? null : function4, (i & 32) != 0 ? null : function5, (i & 64) == 0 ? function6 : null);
    }

    public final Function0<String> getResolveSelectionMarkdown() {
        return this.resolveSelectionMarkdown;
    }

    public final Function1<String, Unit> getOnAddToInput() {
        return this.onAddToInput;
    }

    public final Function1<String, Unit> getOnReadAloud() {
        return this.onReadAloud;
    }

    public final Function1<String, Unit> getOnReadFromStart() {
        return this.onReadFromStart;
    }

    public final Function1<String, Unit> getOnShareChat() {
        return this.onShareChat;
    }

    public final Function1<String, Unit> getOnRegenerate() {
        return this.onRegenerate;
    }

    public final Function1<String, Unit> getOnDeleteMessage() {
        return this.onDeleteMessage;
    }
}
