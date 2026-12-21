package com.openminis.app.speech;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: TtsLocaleResolver.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/speech/TtsLocaleResolver;", "", "<init>", "()V", "HAN", "Lkotlin/text/Regex;", "KANA", "HANGUL", "CYRILLIC", "GREEK", "THAI", "HEBREW", "ARABIC", "DEVANAGARI", "resolve", "Ljava/util/Locale;", "text", "", "appLanguageTag", "systemLocale", "scriptLocale", "parseTag", "tag", "candidates", "", "locale", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TtsLocaleResolver {
    public static final TtsLocaleResolver INSTANCE = new TtsLocaleResolver();
    private static final Regex HAN = new Regex("[\\u4e00-\\u9fff\\u3400-\\u4dbf]");
    private static final Regex KANA = new Regex("[\\u3040-\\u309f\\u30a0-\\u30ff]");
    private static final Regex HANGUL = new Regex("[\\uac00-\\ud7af\\u1100-\\u11ff\\u3130-\\u318f]");
    private static final Regex CYRILLIC = new Regex("[\\u0400-\\u04ff]");
    private static final Regex GREEK = new Regex("[\\u0370-\\u03ff]");
    private static final Regex THAI = new Regex("[\\u0e00-\\u0e7f]");
    private static final Regex HEBREW = new Regex("[\\u0590-\\u05ff]");
    private static final Regex ARABIC = new Regex("[\\u0600-\\u06ff]");
    private static final Regex DEVANAGARI = new Regex("[\\u0900-\\u097f]");
    public static final int $stable = 8;

    private TtsLocaleResolver() {
    }

    public static /* synthetic */ Locale resolve$default(TtsLocaleResolver ttsLocaleResolver, String str, String str2, Locale locale, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        return ttsLocaleResolver.resolve(str, str2, locale);
    }

    public final Locale resolve(String text, String appLanguageTag, Locale systemLocale) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(systemLocale, "systemLocale");
        Locale it = parseTag(appLanguageTag);
        if (it != null) {
            return it;
        }
        Locale it2 = scriptLocale(text);
        if (it2 != null) {
            return it2;
        }
        String language = systemLocale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        if (!StringsKt.isBlank(language)) {
            return systemLocale;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        return US;
    }

    public final Locale scriptLocale(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return null;
        }
        if (KANA.containsMatchIn(text)) {
            return Locale.JAPANESE;
        }
        if (HANGUL.containsMatchIn(text)) {
            return Locale.KOREAN;
        }
        if (HAN.containsMatchIn(text)) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        if (CYRILLIC.containsMatchIn(text)) {
            return new Locale("ru");
        }
        if (GREEK.containsMatchIn(text)) {
            return new Locale("el");
        }
        if (THAI.containsMatchIn(text)) {
            return new Locale("th");
        }
        if (HEBREW.containsMatchIn(text)) {
            return new Locale("he");
        }
        if (ARABIC.containsMatchIn(text)) {
            return new Locale(ArchiveStreamFactory.AR);
        }
        if (DEVANAGARI.containsMatchIn(text)) {
            return new Locale("hi");
        }
        return null;
    }

    public final Locale parseTag(String tag) {
        Object objM13175constructorimpl;
        String code = tag != null ? StringsKt.trim((CharSequence) tag).toString() : null;
        if (code == null) {
            code = "";
        }
        if (code.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TtsLocaleResolver ttsLocaleResolver = this;
            objM13175constructorimpl = Result.m13175constructorimpl((StringsKt.contains$default((CharSequence) code, Soundex.SILENT_MARKER, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) code, '_', false, 2, (Object) null)) ? Locale.forLanguageTag(StringsKt.replace$default(code, '_', Soundex.SILENT_MARKER, false, 4, (Object) null)) : new Locale(code));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Locale it = (Locale) objM13175constructorimpl;
        if (it == null) {
            return null;
        }
        String language = it.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        if (StringsKt.isBlank(language)) {
            return null;
        }
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002f  */
    public final List<Locale> candidates(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        LinkedHashSet out = new LinkedHashSet();
        out.add(locale);
        String country = locale.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        if (StringsKt.isBlank(country)) {
            String variant = locale.getVariant();
            Intrinsics.checkNotNullExpressionValue(variant, "getVariant(...)");
            if (!StringsKt.isBlank(variant)) {
                out.add(new Locale(locale.getLanguage()));
            }
        } else {
            out.add(new Locale(locale.getLanguage()));
        }
        return CollectionsKt.toList(out);
    }
}
