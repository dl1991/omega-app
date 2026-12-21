package com.mibot.cap.phone.setup;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BuiltinShellManager$AndroidPlatform$scan$1 extends FunctionReferenceImpl implements Function0<List<? extends String>> {
    BuiltinShellManager$AndroidPlatform$scan$1(Object obj) {
        super(0, obj, BuiltinShellManager.AndroidPlatform.class, "localHosts", "localHosts()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends String> invoke() {
        return ((BuiltinShellManager.AndroidPlatform) this.receiver).localHosts();
    }
}
