package com.openminis.app.speech.correction;

import android.icu.text.Transliterator;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhoneticNormalizer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/correction/PinyinNormalizer;", "Lcom/openminis/app/speech/correction/PhoneticNormalizer;", "<init>", "()V", "locale", "", "getLocale", "()Ljava/lang/String;", "transliterator", "Landroid/icu/text/Transliterator;", "getTransliterator", "()Landroid/icu/text/Transliterator;", "transliterator$delegate", "Lkotlin/Lazy;", "normalize", "text", "similarity", "", "a", "b", "levenshtein", "", "TAG", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinyinNormalizer implements PhoneticNormalizer {
    private static final String TAG = "PinyinNormalizer";
    public static final PinyinNormalizer INSTANCE = new PinyinNormalizer();
    private static final String locale = "zh";

    /* JADX INFO: renamed from: transliterator$delegate, reason: from kotlin metadata */
    private static final Lazy transliterator = LazyKt.lazy(new Function0() { // from class: com.openminis.app.speech.correction.PinyinNormalizer$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PinyinNormalizer.transliterator_delegate$lambda$2();
        }
    });
    public static final int $stable = 8;

    private PinyinNormalizer() {
    }

    @Override // com.openminis.app.speech.correction.PhoneticNormalizer
    public String getLocale() {
        return locale;
    }

    private final Transliterator getTransliterator() {
        return (Transliterator) transliterator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Transliterator transliterator_delegate$lambda$2() {
        Object objM13175constructorimpl;
        PinyinNormalizer pinyinNormalizer = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Transliterator.getInstance("Han-Latin; nfd; [:nonspacing mark:] remove"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "ICU Han-Latin unavailable — phonetic keys disabled", it);
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (Transliterator) objM13175constructorimpl;
    }

    @Override // com.openminis.app.speech.correction.PhoneticNormalizer
    public String normalize(String text) {
        Transliterator t;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(text, "text");
        String trimmed = StringsKt.trim((CharSequence) text).toString();
        if ((trimmed.length() == 0) || (t = getTransliterator()) == null) {
            return "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PinyinNormalizer pinyinNormalizer = this;
            objM13175constructorimpl = Result.m13175constructorimpl(t.transliterate(trimmed));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String latin = (String) objM13175constructorimpl;
        if (latin == null) {
            return "";
        }
        String lowerCase = latin.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) lowerCase, new char[]{' ', '\t', '\n'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null);
    }

    public final double similarity(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.length() == 0) {
            if (b.length() == 0) {
                return 1.0d;
            }
        }
        if (a.length() == 0) {
            return 0.0d;
        }
        if (b.length() == 0) {
            return 0.0d;
        }
        if (Intrinsics.areEqual(a, b)) {
            return 1.0d;
        }
        int distance = levenshtein(a, b);
        return 1.0d - (((double) distance) / ((double) Math.max(a.length(), b.length())));
    }

    public final int levenshtein(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (Intrinsics.areEqual(a, b)) {
            return 0;
        }
        if (a.length() == 0) {
            return b.length();
        }
        if (b.length() == 0) {
            return a.length();
        }
        int length = b.length() + 1;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = i;
        }
        int[] prev = iArr;
        int[] cur = new int[b.length() + 1];
        int i2 = 1;
        int length2 = a.length();
        if (1 <= length2) {
            while (true) {
                cur[0] = i2;
                int j = 1;
                int length3 = b.length();
                if (1 <= length3) {
                    while (true) {
                        int cost = a.charAt(i2 + (-1)) == b.charAt(j + (-1)) ? 0 : 1;
                        cur[j] = Math.min(cur[j - 1] + 1, Math.min(prev[j] + 1, prev[j - 1] + cost));
                        if (j == length3) {
                            break;
                        }
                        j++;
                    }
                }
                int[] swap = prev;
                prev = cur;
                cur = swap;
                if (i2 == length2) {
                    break;
                }
                i2++;
            }
        }
        return prev[b.length()];
    }
}
