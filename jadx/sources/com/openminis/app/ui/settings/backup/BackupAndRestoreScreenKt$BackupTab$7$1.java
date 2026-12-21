package com.openminis.app.ui.settings.backup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BackupAndRestoreScreenKt$BackupTab$7$1 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    BackupAndRestoreScreenKt$BackupTab$7$1(Object obj) {
        super(2, obj, BackupViewModel.class, "setDestinationEnabled", "setDestinationEnabled(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        invoke(str, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BackupViewModel) this.receiver).setDestinationEnabled(p0, p1);
    }
}
