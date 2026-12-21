package com.mibot.cap.phone.shell;

import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellService$ensureOrientationWatch$watch$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    ShellService$ensureOrientationWatch$watch$1$4(Object obj) {
        super(0, obj, ShellService.class, "syncDisplayOrientations", "syncDisplayOrientations()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws IllegalAccessException, InvocationTargetException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IllegalAccessException, InvocationTargetException {
        ((ShellService) this.receiver).syncDisplayOrientations();
    }
}
