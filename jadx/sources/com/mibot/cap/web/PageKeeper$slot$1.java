package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageKeeper.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class PageKeeper$slot$1 extends FunctionReferenceImpl implements Function1<PageKeeper.Held, Unit> {
    PageKeeper$slot$1(Object obj) {
        super(1, obj, PageKeeper.class, "release", "release(Lcom/mibot/cap/web/PageKeeper$Held;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PageKeeper.Held held) {
        invoke2(held);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PageKeeper.Held p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PageKeeper) this.receiver).release(p0);
    }
}
