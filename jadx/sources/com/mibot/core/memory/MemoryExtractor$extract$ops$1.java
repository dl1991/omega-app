package com.mibot.core.memory;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: MemoryExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MemoryExtractor$extract$ops$1 extends FunctionReferenceImpl implements Function1<String, List<? extends JsonObject>> {
    MemoryExtractor$extract$ops$1(Object obj) {
        super(1, obj, MemoryExtractor.Companion.class, "parse", "parse$core(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<JsonObject> invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((MemoryExtractor.Companion) this.receiver).parse$core(p0);
    }
}
