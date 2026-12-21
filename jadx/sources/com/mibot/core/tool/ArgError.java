package com.mibot.core.tool;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Args.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/tool/ArgError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "field", "", NotificationCompat.CATEGORY_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArgError extends Exception {
    private final String field;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgError(String field, String msg) {
        super(field + ": " + msg);
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.field = field;
    }

    public final String getField() {
        return this.field;
    }
}
