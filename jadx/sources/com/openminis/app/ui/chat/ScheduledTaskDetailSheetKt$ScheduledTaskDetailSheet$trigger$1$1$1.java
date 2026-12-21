package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$trigger$1$1$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, String> {
    public static final ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$trigger$1$1$1 INSTANCE = new ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$trigger$1$1$1();

    ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$trigger$1$1$1() {
        super(2, ScheduledTaskDetailSheetKt.class, "formatHm", "formatHm(II)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ String invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final String invoke(int p0, int p1) {
        return ScheduledTaskDetailSheetKt.formatHm(p0, p1);
    }
}
