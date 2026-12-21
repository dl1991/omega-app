package com.openminis.app.config.fields;

import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ReadableArg;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkConfigFields.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NetworkConfigFields$routing$8$1 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
    NetworkConfigFields$routing$8$1(Object obj) {
        super(1, obj, NetworkConfigRoute.class, "phrase", "phrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ReadableArg invoke(ConfigValue p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((NetworkConfigRoute) this.receiver).phrase(p0);
    }
}
