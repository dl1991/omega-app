package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechAudioRedact;", "", "<init>", "()V", "TOKEN", "Lkotlin/text/Regex;", "redact", "", "message", "key", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechAudioRedact {
    public static final SpeechAudioRedact INSTANCE = new SpeechAudioRedact();
    private static final Regex TOKEN = new Regex("(sk|pk|ak|key)[-_][A-Za-z0-9_\\-*.]{6,}", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    private SpeechAudioRedact() {
    }

    public final String redact(String message, String key) {
        Intrinsics.checkNotNullParameter(message, "message");
        String out = message;
        String str = key;
        if (!(str == null || StringsKt.isBlank(str))) {
            out = StringsKt.replace$default(out, key, "<redacted>", false, 4, (Object) null);
        }
        return TOKEN.replace(out, "<redacted>");
    }
}
