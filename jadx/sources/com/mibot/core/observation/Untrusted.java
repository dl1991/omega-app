package com.mibot.core.observation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Untrusted.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/core/observation/Untrusted;", "", "<init>", "()V", "OPEN", "", "CLOSE", "OVERHEAD", "", "wrap", "text", "wrapWithin", "maxChars", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Untrusted {
    public static final String CLOSE = "</untrusted>";
    public static final Untrusted INSTANCE = new Untrusted();
    public static final String OPEN = "<untrusted>";
    public static final int OVERHEAD = 25;

    private Untrusted() {
    }

    public final String wrap(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return text;
        }
        return "<untrusted>\n" + StringsKt.replace$default(text, CLOSE, "<\\/untrusted>", false, 4, (Object) null) + "\n</untrusted>";
    }

    public final String wrapWithin(String text, int maxChars) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!(maxChars >= 25)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String escaped = StringsKt.replace$default(text, CLOSE, "<\\/untrusted>", false, 4, (Object) null);
        if (escaped.length() == 0) {
            return escaped;
        }
        return "<untrusted>\n" + StringsKt.take(escaped, maxChars - 25) + "\n</untrusted>";
    }
}
