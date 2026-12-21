package com.openminis.app.speech;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: RecognizerLocales.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/openminis/app/speech/RecognizerLocales;", "", "<init>", "()V", "BUILTIN_TAGS", "", "", "getBUILTIN_TAGS", "()Ljava/util/List;", "recognizerTag", "locale", "Ljava/util/Locale;", "tag", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecognizerLocales {
    public static final RecognizerLocales INSTANCE = new RecognizerLocales();
    private static final List<String> BUILTIN_TAGS = CollectionsKt.listOf((Object[]) new String[]{"en-US", "zh-CN", "zh-TW", "ja-JP", "ko-KR", "es-ES", "fr-FR", "de-DE", "it-IT", "pt-BR", "ru-RU", "ar-SA", "hi-IN", "id-ID", "th-TH", "vi-VN", "tr-TR"});
    public static final int $stable = 8;

    private RecognizerLocales() {
    }

    public final List<String> getBUILTIN_TAGS() {
        return BUILTIN_TAGS;
    }

    public final String recognizerTag(Locale locale) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(locale, "locale");
        String lang = locale.getLanguage();
        String region = locale.getCountry();
        String str = region;
        if ((str == null || str.length() == 0) && Intrinsics.areEqual(lang, "zh")) {
            region = Intrinsics.areEqual(locale.getScript(), "Hant") ? "TW" : "CN";
        }
        String str2 = region;
        if (str2 == null || str2.length() == 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RecognizerLocales recognizerLocales = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new Locale.Builder().setLocale(locale).build());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Locale locale2 = (Locale) objM13175constructorimpl;
            String country = locale2 != null ? locale2.getCountry() : null;
            if (country == null) {
                country = "";
            }
            region = country;
        }
        if (!(region.length() == 0)) {
            return lang + "-" + region;
        }
        Intrinsics.checkNotNull(lang);
        return lang;
    }

    public final String recognizerTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Locale localeForLanguageTag = Locale.forLanguageTag(StringsKt.replace$default(StringsKt.trim((CharSequence) tag).toString(), '_', Soundex.SILENT_MARKER, false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        return recognizerTag(localeForLanguageTag);
    }
}
