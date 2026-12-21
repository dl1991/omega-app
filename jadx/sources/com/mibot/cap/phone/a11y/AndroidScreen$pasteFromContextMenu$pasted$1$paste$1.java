package com.mibot.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidScreen$pasteFromContextMenu$pasted$1$paste$1 extends FunctionReferenceImpl implements Function1<AccessibilityNodeInfo, Boolean> {
    final /* synthetic */ ContextEditMenu $menu;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$pasteFromContextMenu$pasted$1$paste$1(ContextEditMenu contextEditMenu) {
        super(1, Intrinsics.Kotlin.class, "isPaste", "pasteFromContextMenu$isPaste(Lcom/mibot/cap/phone/a11y/ContextEditMenu;Landroid/view/accessibility/AccessibilityNodeInfo;)Z", 0);
        this.$menu = contextEditMenu;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(AccessibilityNodeInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AndroidScreen.pasteFromContextMenu$isPaste(this.$menu, p0));
    }
}
