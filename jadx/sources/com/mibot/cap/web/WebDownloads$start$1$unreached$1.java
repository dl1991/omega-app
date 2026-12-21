package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebDownloads.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebDownloads$start$1$unreached$1", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebDownloads$start$1$unreached$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ WebDownloads.Entry $entry;
    final /* synthetic */ String $referer;
    final /* synthetic */ String $ua;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ WebDownloads this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebDownloads$start$1$unreached$1(WebDownloads webDownloads, String str, String str2, String str3, WebDownloads.Entry entry, Continuation<? super WebDownloads$start$1$unreached$1> continuation) {
        super(1, continuation);
        this.this$0 = webDownloads;
        this.$url = str;
        this.$ua = str2;
        this.$referer = str3;
        this.$entry = entry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebDownloads$start$1$unreached$1(this.this$0, this.$url, this.$ua, this.$referer, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((WebDownloads$start$1$unreached$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return this.this$0.fetch(this.$url, this.$ua, this.$referer, this.$entry);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
