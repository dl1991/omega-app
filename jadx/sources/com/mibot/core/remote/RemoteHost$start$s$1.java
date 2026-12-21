package com.mibot.core.remote;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteHost.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RemoteHost$start$s$1 extends FunctionReferenceImpl implements Function1<HttpRequest, HttpResponse> {
    RemoteHost$start$s$1(Object obj) {
        super(1, obj, RemoteHost.class, "handle", "handle(Lcom/mibot/core/remote/HttpRequest;)Lcom/mibot/core/remote/HttpResponse;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final HttpResponse invoke(HttpRequest p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((RemoteHost) this.receiver).handle(p0);
    }
}
