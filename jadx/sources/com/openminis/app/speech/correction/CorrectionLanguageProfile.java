package com.openminis.app.speech.correction;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionLanguageProfile;", "", "<init>", "(Ljava/lang/String;I)V", "CHINESE", "JAPANESE", "KOREAN", "WESTERN", "GENERIC", "failureModes", "", "getFailureModes", "()Ljava/lang/String;", "errorKinds", "getErrorKinds", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CorrectionLanguageProfile {
    CHINESE,
    JAPANESE,
    KOREAN,
    WESTERN,
    GENERIC;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CorrectionLanguageProfile.values().length];
            try {
                iArr[CorrectionLanguageProfile.CHINESE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[CorrectionLanguageProfile.JAPANESE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[CorrectionLanguageProfile.KOREAN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[CorrectionLanguageProfile.WESTERN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[CorrectionLanguageProfile.GENERIC.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getFailureModes() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "- They speak Chinese mixed with English words, product names and code identifiers. A Chinese recognizer often writes such an English word as Chinese characters that only sound like it (for example \"遗穴\" for \"Issue\", \"扣米特\" for \"commit\", \"杰森\" for \"JSON\").\n- Chinese names, product names and jargon come back as common words with the same or a similar sound (同音字 / 近音词), often words that are valid on their own.\n- If the context says \"Issue\", write \"Issue\", not a Chinese word with the same meaning such as \"议题\" or \"问题\".";
            case 2:
                return "- They speak Japanese mixed with English words, product names and code identifiers. The recognizer often writes such a term in katakana (\"イシュー\" for \"Issue\", \"コミット\" for \"commit\") or splits it into unrelated words.\n- It picks the wrong kanji among homophones (同音異義語, e.g. 機能/昨日, 公開/後悔) and chooses between kana and kanji inconsistently.\n- Write a term the way the reference material writes it: Latin letters if it is written in Latin letters there, katakana if it is written in katakana there.";
            case 3:
                return "- They speak Korean mixed with English words, product names and code identifiers. The recognizer often writes such a term in Hangul (\"이슈\" for \"Issue\", \"커밋\" for \"commit\") or splits it into unrelated words.\n- It confuses words that sound alike, and misplaces word spacing (띄어쓰기) around terms. Fix spacing only around a term you restore.\n- Write a term the way the reference material writes it: Latin letters if it is written in Latin letters there, Hangul if it is written in Hangul there.";
            case 4:
                return "- Product names, code identifiers and file names are split into or merged with ordinary words (\"get hub\" for \"GitHub\", \"cube cuddle\" for \"kubectl\", \"read me dot MD\" for \"README.md\"), and lose their letter case and punctuation.\n- Names from other languages (often Chinese) are spelled out phonetically.\n- Homophones and near-homophones are swapped (their/there, accept/except, four/for). Leave spelling variants, grammar and style alone.";
            case 5:
                return "- Names, product names, code identifiers and words from other languages are misheard as ordinary words, or spelled out phonetically in the user's script.\n- Words that sound alike are swapped.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getErrorKinds() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "同音字、近音词，以及被识别成普通词或音译汉字的专有名词（中文或英文，英文请按参考信息中的原拼写还原，不要翻译成中文）";
            case 2:
                return "同音异义的汉字，以及被写成片假名、被拆开或被识别成普通词的术语和专有名词（按参考信息中的写法还原，不要翻译）";
            case 3:
                return "近音词，以及被写成韩文字母、被拆开或被识别成普通词的术语和专有名词及其周围的空格（按参考信息中的写法还原，不要翻译）";
            case 4:
                return "同音/近音词，以及被拆开、合并或按读音拼写的专有名词、产品名和代码标识符（按参考信息中的原写法还原，包括大小写和符号）";
            case 5:
                return "同音/近音词，以及被识别成普通词或按读音拼写的专有名词（按参考信息中的写法还原，不要翻译）";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionLanguageProfile$Companion;", "", "<init>", "()V", "resolve", "Lcom/openminis/app/speech/correction/CorrectionLanguageProfile;", "locale", "", "transcript", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:100:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:97:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:98:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:99:0x00d6  */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x010d, code lost:
        
            if (r0.equals("yue") == false) goto L138;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x0116, code lost:
        
            if (r0.equals("wuu") == false) goto L138;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x011f, code lost:
        
            if (r0.equals("zh") != false) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:147:?, code lost:
        
            return com.openminis.app.speech.correction.CorrectionLanguageProfile.CHINESE;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final CorrectionLanguageProfile resolve(String locale, String transcript) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(transcript, "transcript");
            String key = PhoneticNormalizerRegistry.INSTANCE.normalizedLocaleKey(locale);
            boolean han = false;
            boolean kana = false;
            boolean hangul = false;
            boolean western = false;
            int i = 0;
            while (i < transcript.length()) {
                int cp = transcript.codePointAt(i);
                if (12352 <= cp && cp < 12544) {
                    kana = true;
                } else {
                    if (12784 <= cp && cp < 12800) {
                        kana = true;
                    } else {
                        if (65382 <= cp && cp < 65438) {
                            kana = true;
                        } else {
                            if (44032 <= cp && cp < 55216) {
                                hangul = true;
                            } else {
                                if (4352 <= cp && cp < 4608) {
                                    hangul = true;
                                } else {
                                    if (12592 <= cp && cp < 12688) {
                                        hangul = true;
                                    } else {
                                        if (19968 <= cp && cp < 40960) {
                                            han = true;
                                        } else {
                                            if (13312 <= cp && cp < 19904) {
                                                han = true;
                                            } else {
                                                if (65 <= cp && cp < 91) {
                                                    western = true;
                                                } else {
                                                    if (97 <= cp && cp < 123) {
                                                        western = true;
                                                    } else {
                                                        if (192 <= cp && cp < 592) {
                                                            western = true;
                                                        } else {
                                                            if (880 <= cp && cp < 1024) {
                                                                western = true;
                                                            } else {
                                                                if (1024 <= cp && cp < 1280) {
                                                                    western = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i += Character.charCount(cp);
            }
            if (hangul) {
                return CorrectionLanguageProfile.KOREAN;
            }
            if (kana) {
                return CorrectionLanguageProfile.JAPANESE;
            }
            if (han) {
                return Intrinsics.areEqual(key, "ja") ? CorrectionLanguageProfile.JAPANESE : CorrectionLanguageProfile.CHINESE;
            }
            if (western) {
                return CorrectionLanguageProfile.WESTERN;
            }
            switch (key.hashCode()) {
                case 3383:
                    if (key.equals("ja")) {
                        return CorrectionLanguageProfile.JAPANESE;
                    }
                    return CorrectionLanguageProfile.GENERIC;
                case 3428:
                    if (key.equals("ko")) {
                        return CorrectionLanguageProfile.KOREAN;
                    }
                    return CorrectionLanguageProfile.GENERIC;
                case 3886:
                    break;
                case 118103:
                    break;
                case 120009:
                    break;
                default:
                    return CorrectionLanguageProfile.GENERIC;
            }
        }
    }

    public static EnumEntries<CorrectionLanguageProfile> getEntries() {
        return $ENTRIES;
    }
}
