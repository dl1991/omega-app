package com.mibot.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidScreen$findField$editable$1 extends FunctionReferenceImpl implements Function1<AccessibilityNodeInfo, Boolean> {
    AndroidScreen$findField$editable$1(Object obj) {
        super(1, obj, ScreenReader.class, "canSetText", "canSetText(Landroid/view/accessibility/AccessibilityNodeInfo;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(AccessibilityNodeInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((ScreenReader) this.receiver).canSetText(p0));
    }
}
