package com.openminis.app.ui.chat;

import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: TitlePromptLocale.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u001a\u0012\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"TITLE_GEN_SYSTEM_PROMPT", "", "titleLanguageDirective", "locale", "Ljava/util/Locale;", "resolveTitleLanguageCode", "Lkotlin/Pair;", "humanReadable", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TitlePromptLocaleKt {
    public static final String TITLE_GEN_SYSTEM_PROMPT = "You generate concise titles for conversations. You MUST respond with a single valid JSON object: {\"title\": \"...\", \"category\": \"...\"}. No other text.";
    private static final Map<String, String> humanReadable = MapsKt.mapOf(TuplesKt.to("en", "English"), TuplesKt.to("ja", "日本語 / Japanese"), TuplesKt.to("ko", "한국어 / Korean"), TuplesKt.to("fr", "Français / French"), TuplesKt.to("de", "Deutsch / German"), TuplesKt.to("es", "Español / Spanish"), TuplesKt.to("it", "Italiano / Italian"), TuplesKt.to("pt", "Português / Portuguese"), TuplesKt.to("ru", "Русский / Russian"), TuplesKt.to(ArchiveStreamFactory.AR, "العربية / Arabic"), TuplesKt.to("hi", "हिन्दी / Hindi"), TuplesKt.to("vi", "Tiếng Việt / Vietnamese"), TuplesKt.to("th", "ไทย / Thai"), TuplesKt.to("id", "Bahasa Indonesia / Indonesian"), TuplesKt.to("tr", "Türkçe / Turkish"), TuplesKt.to("nl", "Nederlands / Dutch"), TuplesKt.to("pl", "Polski / Polish"), TuplesKt.to("hr", "Hrvatski / Croatian"), TuplesKt.to("hu", "Magyar / Hungarian"), TuplesKt.to("cs", "Čeština / Czech"), TuplesKt.to("fa", "فارسی / Persian"));

    public static /* synthetic */ String titleLanguageDirective$default(Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
        }
        return titleLanguageDirective(locale);
    }

    public static final String titleLanguageDirective(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Pair<String, String> pairResolveTitleLanguageCode = resolveTitleLanguageCode(locale);
        String code = pairResolveTitleLanguageCode.component1();
        String human = pairResolveTitleLanguageCode.component2();
        StringBuilder $this$titleLanguageDirective_u24lambda_u240 = new StringBuilder();
        $this$titleLanguageDirective_u24lambda_u240.append("\n\n");
        $this$titleLanguageDirective_u24lambda_u240.append("The user's app interface language is \"").append(code).append("\" (").append(human).append("). Generate the title primarily in this language. ");
        $this$titleLanguageDirective_u24lambda_u240.append("If the conversation content is in a different language, you may keep proper nouns ");
        $this$titleLanguageDirective_u24lambda_u240.append("from it, but the overall title language should match the interface language.\n");
        $this$titleLanguageDirective_u24lambda_u240.append("用户的 App 界面语言是 \"").append(code).append("\"（").append(human).append("）。");
        $this$titleLanguageDirective_u24lambda_u240.append("请优先使用该语言生成标题。如果对话内容是其他语言，可保留专有名词，但标题整体语言应与界面语言一致。");
        return $this$titleLanguageDirective_u24lambda_u240.toString();
    }

    private static final Pair<String, String> resolveTitleLanguageCode(Locale locale) {
        try {
            String lang = locale.getLanguage();
            Intrinsics.checkNotNull(lang);
            if (!(lang.length() > 0)) {
                lang = null;
            }
            if (lang == null) {
                return TuplesKt.to("en", "English");
            }
            if (Intrinsics.areEqual(lang, "zh")) {
                String script = locale.getScript();
                String region = locale.getCountry();
                boolean isTraditional = StringsKt.equals(script, "Hant", true) || SetsKt.setOf((Object[]) new String[]{"TW", "HK", "MO"}).contains(region);
                return isTraditional ? TuplesKt.to("zh-Hant", "繁體中文 / Traditional Chinese") : TuplesKt.to("zh-Hans", "简体中文 / Simplified Chinese");
            }
            String human = humanReadable.get(lang);
            if (human == null) {
                String displayLanguage = locale.getDisplayLanguage(Locale.ENGLISH);
                if (displayLanguage.length() == 0) {
                    displayLanguage = lang;
                }
                human = displayLanguage;
            }
            return TuplesKt.to(lang, human);
        } catch (Exception e) {
            return TuplesKt.to("en", "English");
        }
    }
}
