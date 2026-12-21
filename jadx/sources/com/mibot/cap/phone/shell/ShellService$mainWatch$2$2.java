package com.mibot.cap.phone.shell;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellService$mainWatch$2$2 extends FunctionReferenceImpl implements Function0<List<? extends MainScreenLog.Task>> {
    ShellService$mainWatch$2$2(Object obj) {
        super(0, obj, ShellService.class, "taskRows", "taskRows()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends MainScreenLog.Task> invoke() {
        return ((ShellService) this.receiver).taskRows();
    }
}
