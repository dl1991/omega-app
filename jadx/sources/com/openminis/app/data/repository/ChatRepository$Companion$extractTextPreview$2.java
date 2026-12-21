package com.openminis.app.data.repository;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatRepository$Companion$extractTextPreview$2 extends FunctionReferenceImpl implements Function1<String, String> {
    ChatRepository$Companion$extractTextPreview$2(Object obj) {
        super(1, obj, ChatRepository.Companion.class, "cleanPreview", "cleanPreview(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ChatRepository.Companion) this.receiver).cleanPreview(p0);
    }
}
