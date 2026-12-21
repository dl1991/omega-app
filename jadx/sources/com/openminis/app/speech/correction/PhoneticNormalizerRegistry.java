package com.openminis.app.speech.correction;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: PhoneticNormalizer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/PhoneticNormalizerRegistry;", "", "<init>", "()V", "normalizer", "Lcom/openminis/app/speech/correction/PhoneticNormalizer;", "locale", "", "normalizedLocaleKey", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneticNormalizerRegistry {
    public static final int $stable = 0;
    public static final PhoneticNormalizerRegistry INSTANCE = new PhoneticNormalizerRegistry();

    private PhoneticNormalizerRegistry() {
    }

    public final PhoneticNormalizer normalizer(String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (Intrinsics.areEqual(normalizedLocaleKey(locale), "zh")) {
            return PinyinNormalizer.INSTANCE;
        }
        return null;
    }

    public final String normalizedLocaleKey(String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String lower = locale.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        String base = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) lower, new char[]{Soundex.SILENT_MARKER, '_'}, false, 0, 6, (Object) null));
        return base == null ? lower : base;
    }
}
