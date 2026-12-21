package com.openminis.app.ui.settings.backup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RestoreBrowseScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RestoreBrowseScreenKt$RestoreBrowseScreen$7$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    RestoreBrowseScreenKt$RestoreBrowseScreen$7$1$1(Object obj) {
        super(0, obj, BackupViewModel.class, "cancelDownload", "cancelDownload()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((BackupViewModel) this.receiver).cancelDownload();
    }
}
