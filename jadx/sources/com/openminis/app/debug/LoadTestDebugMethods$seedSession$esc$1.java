package com.openminis.app.debug;

import com.openminis.app.ui.chat.ChatPartsJson;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadTestDebugMethods.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class LoadTestDebugMethods$seedSession$esc$1 extends FunctionReferenceImpl implements Function1<String, String> {
    LoadTestDebugMethods$seedSession$esc$1(Object obj) {
        super(1, obj, ChatPartsJson.class, "escapeJson", "escapeJson(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ChatPartsJson) this.receiver).escapeJson(p0);
    }
}
