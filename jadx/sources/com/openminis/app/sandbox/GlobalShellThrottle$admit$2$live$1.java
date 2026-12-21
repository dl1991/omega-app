package com.openminis.app.sandbox;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: GlobalShellThrottle.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GlobalShellThrottle$admit$2$live$1 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    final /* synthetic */ Ref.BooleanRef $announced;
    final /* synthetic */ Function1<Integer, Unit> $onQueued;
    final /* synthetic */ String $tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    GlobalShellThrottle$admit$2$live$1(Ref.BooleanRef booleanRef, Function1<? super Integer, Unit> function1, String str) {
        super(2, Intrinsics.Kotlin.class, "announce", "admit$announce(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ILjava/lang/String;)V", 0);
        this.$announced = booleanRef;
        this.$onQueued = function1;
        this.$tag = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int p0, String p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        GlobalShellThrottle.admit$announce(this.$announced, this.$onQueued, this.$tag, p0, p1);
    }
}
