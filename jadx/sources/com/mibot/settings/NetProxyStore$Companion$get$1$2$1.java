package com.mibot.settings;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: NetProxyStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NetProxyStore$Companion$get$1$2$1 extends FunctionReferenceImpl implements Function0<String> {
    NetProxyStore$Companion$get$1$2$1(Object obj) {
        super(0, obj, NetProxyStore.class, "get", "get()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((NetProxyStore) this.receiver).get();
    }
}
