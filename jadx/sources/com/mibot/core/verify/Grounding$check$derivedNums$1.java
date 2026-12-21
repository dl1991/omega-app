package com.mibot.core.verify;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Grounding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class Grounding$check$derivedNums$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    final /* synthetic */ Set<String> $goalValues;
    final /* synthetic */ List<Grounding.Line> $ls;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Grounding$check$derivedNums$1(Set<String> set, List<Grounding.Line> list) {
        super(1, Intrinsics.Kotlin.class, "groundedRaw", "check$groundedRaw(Ljava/util/Set;Ljava/util/List;Ljava/lang/String;)Z", 0);
        this.$goalValues = set;
        this.$ls = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(Grounding.check$groundedRaw(this.$goalValues, this.$ls, p0));
    }
}
