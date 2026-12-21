package com.mibot.core.cap.web;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WebCapability$surface$1$1 extends FunctionReferenceImpl implements Function1<String, String> {
    WebCapability$surface$1$1(Object obj) {
        super(1, obj, WebCapability.class, "declaredHost", "declaredHost(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((WebCapability) this.receiver).declaredHost(p0);
    }
}
