package com.openminis.app.backup.remote;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RcloneRemoteStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RcloneRemoteStore$syncToRclone$1$params$1 extends FunctionReferenceImpl implements Function1<String, String> {
    RcloneRemoteStore$syncToRclone$1$params$1(Object obj) {
        super(1, obj, RcloneRemoteStore.class, "obscureViaRclone", "obscureViaRclone(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((RcloneRemoteStore) this.receiver).obscureViaRclone(p0);
    }
}
