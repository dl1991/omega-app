package com.mibot.core.knowledge;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: KnowledgeIndex.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class KnowledgeIndex$parse$commands$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    final /* synthetic */ Ref.IntRef $bad;
    final /* synthetic */ Function1<String, Unit> $err;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    KnowledgeIndex$parse$commands$1(Ref.IntRef intRef, Function1<? super String, Unit> function1) {
        super(1, Intrinsics.Kotlin.class, "e", "parse$e(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
        this.$bad = intRef;
        this.$err = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        KnowledgeIndex.parse$e(this.$bad, this.$err, p0);
    }
}
