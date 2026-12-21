package com.mibot.i18n;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.LocaleList;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.ui.chat.share.ChatShareContent;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: AppLanguage.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0018"}, d2 = {"Lcom/mibot/i18n/AppLanguage;", "", AppLanguage.KEY_TAG, "", "speechTag", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getSpeechTag", "System", "SimplifiedChinese", "TraditionalChinese", "Arabic", "English", "Japanese", "Korean", "Spanish", "Portuguese", "Russian", "Indonesian", "language", "getLanguage", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AppLanguage {
    System(null, null),
    SimplifiedChinese("zh-Hans", "zh-CN"),
    TraditionalChinese("zh-Hant", "zh-TW"),
    Arabic(ArchiveStreamFactory.AR, "ar-MA"),
    English("en", "en-US"),
    Japanese("ja", "ja-JP"),
    Korean("ko", "ko-KR"),
    Spanish("es", "es-ES"),
    Portuguese("pt", "pt-BR"),
    Russian("ru", "ru-RU"),
    Indonesian("id", "id-ID");

    private static final String KEY_TAG = "tag";
    private static final String PREFS = "app_language";
    private static volatile Pair<String, ? extends Resources> cached;
    private static volatile boolean legacyLoaded;
    private static volatile String legacyTag;
    private final String speechTag;
    private final String tag;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    AppLanguage(String tag, String speechTag) {
        this.tag = tag;
        this.speechTag = speechTag;
    }

    public final String getSpeechTag() {
        return this.speechTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getLanguage() {
        String it = this.tag;
        if (it == null) {
            return null;
        }
        String p0 = Locale.forLanguageTag(it).getLanguage();
        return INSTANCE.modernCode$app_githubDebug(p0);
    }

    /* JADX INFO: compiled from: AppLanguage.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J+\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017H\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013J\u000e\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0013J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010&\u001a\u0004\u0018\u00010'*\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lcom/mibot/i18n/AppLanguage$Companion;", "", "<init>", "()V", "PREFS", "", "KEY_TAG", "legacyTag", "legacyLoaded", "", "cached", "Lkotlin/Pair;", "Landroid/content/res/Resources;", "systemManaged", "getSystemManaged", "()Z", "current", "Lcom/mibot/i18n/AppLanguage;", "context", "Landroid/content/Context;", "fromTag", AppLanguage.KEY_TAG, "likelyScript", "Lkotlin/Function1;", "fromTag$app_githubDebug", "modernCode", "language", "modernCode$app_githubDebug", "set", "", "applyDefaultLocale", "wrap", "base", "resources", KnowledgeIndex.APP, "legacyLocales", "Landroid/os/LocaleList;", ChatShareContent.LEGACY_BLOCK_ID, MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final boolean getSystemManaged() {
            return Build.VERSION.SDK_INT >= 33;
        }

        public final AppLanguage current(Context context) {
            String strLegacy;
            Locale locale;
            Intrinsics.checkNotNullParameter(context, "context");
            if (getSystemManaged()) {
                LocaleList it = ((LocaleManager) context.getSystemService(LocaleManager.class)).getApplicationLocales();
                strLegacy = null;
                if (it.isEmpty()) {
                    it = null;
                }
                if (it != null && (locale = it.get(0)) != null) {
                    strLegacy = locale.toLanguageTag();
                }
            } else {
                strLegacy = legacy(context);
            }
            return fromTag(strLegacy);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromTag$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String script = ULocale.addLikelySubtags(ULocale.forLanguageTag(it)).getScript();
            Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
            return script;
        }

        public final AppLanguage fromTag(String tag) {
            return fromTag$app_githubDebug(tag, new Function1() { // from class: com.mibot.i18n.AppLanguage$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppLanguage.Companion.fromTag$lambda$1((String) obj);
                }
            });
        }

        public final AppLanguage fromTag$app_githubDebug(String tag, Function1<? super String, String> likelyScript) {
            Object element$iv;
            AppLanguage it;
            Intrinsics.checkNotNullParameter(likelyScript, "likelyScript");
            String str = tag;
            if (str == null || str.length() == 0) {
                return AppLanguage.System;
            }
            Locale l = Locale.forLanguageTag(tag);
            String language = l.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            String code = modernCode$app_githubDebug(language);
            if (Intrinsics.areEqual(code, "zh")) {
                String script = l.getScript();
                if (script.length() == 0) {
                    script = likelyScript.invoke(tag);
                }
                return Intrinsics.areEqual(script, "Hant") ? AppLanguage.TraditionalChinese : AppLanguage.SimplifiedChinese;
            }
            Iterable $this$firstOrNull$iv = AppLanguage.getEntries();
            Iterator<AppLanguage> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (AppLanguage) element$iv;
            } while (!(it.getTag() != null && Intrinsics.areEqual(it.getLanguage(), code)));
            AppLanguage appLanguage = (AppLanguage) element$iv;
            return appLanguage == null ? AppLanguage.English : appLanguage;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final String modernCode$app_githubDebug(String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            switch (language.hashCode()) {
                case 3365:
                    if (language.equals("in")) {
                        return "id";
                    }
                    return language;
                case 3374:
                    if (language.equals("iw")) {
                        return "he";
                    }
                    return language;
                case 3391:
                    if (language.equals("ji")) {
                        return "yi";
                    }
                    return language;
                default:
                    return language;
            }
        }

        public final void set(Context context, AppLanguage language) {
            LocaleList emptyLocaleList;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(language, "language");
            if (getSystemManaged()) {
                LocaleManager localeManager = (LocaleManager) context.getSystemService(LocaleManager.class);
                String p0 = language.getTag();
                if (p0 == null || (emptyLocaleList = LocaleList.forLanguageTags(p0)) == null) {
                    emptyLocaleList = LocaleList.getEmptyLocaleList();
                }
                localeManager.setApplicationLocales(emptyLocaleList);
                return;
            }
            context.getApplicationContext().getSharedPreferences("app_language", 0).edit().putString(AppLanguage.KEY_TAG, language.getTag()).commit();
            AppLanguage.legacyTag = language.getTag();
            AppLanguage.legacyLoaded = true;
            AppLanguage.cached = null;
            applyDefaultLocale(context);
            Activity activity = activity(context);
            if (activity != null) {
                activity.recreate();
            }
        }

        public final void applyDefaultLocale(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (getSystemManaged()) {
                return;
            }
            LocaleList locales = legacyLocales(context);
            if (locales == null) {
                locales = Resources.getSystem().getConfiguration().getLocales();
                Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
            }
            Locale.setDefault(locales.get(0));
        }

        public final Context wrap(Context base) {
            Intrinsics.checkNotNullParameter(base, "base");
            LocaleList locales = legacyLocales(base);
            if (locales == null) {
                return base;
            }
            Configuration $this$wrap_u24lambda_u244 = new Configuration();
            $this$wrap_u24lambda_u244.setLocales(locales);
            Context contextCreateConfigurationContext = base.createConfigurationContext($this$wrap_u24lambda_u244);
            Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
            return contextCreateConfigurationContext;
        }

        public final Resources resources(Context app) {
            String tag;
            Intrinsics.checkNotNullParameter(app, "app");
            if (getSystemManaged()) {
                LocaleList it = ((LocaleManager) app.getSystemService(LocaleManager.class)).getApplicationLocales();
                if (it.isEmpty()) {
                    it = null;
                }
                tag = it != null ? it.toLanguageTags() : null;
            } else {
                tag = legacy(app);
            }
            if (tag == null) {
                Resources resources = app.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                return resources;
            }
            Pair it2 = AppLanguage.cached;
            if (it2 != null) {
                Pair it3 = Intrinsics.areEqual(it2.getFirst(), tag) ? it2 : null;
                if (it3 != null) {
                    return (Resources) it3.getSecond();
                }
            }
            Configuration $this$resources_u24lambda_u248 = new Configuration();
            $this$resources_u24lambda_u248.setLocales(LocaleList.forLanguageTags(tag));
            Resources r = app.createConfigurationContext($this$resources_u24lambda_u248).getResources();
            AppLanguage.cached = TuplesKt.to(tag, r);
            Intrinsics.checkNotNull(r);
            return r;
        }

        private final LocaleList legacyLocales(Context context) {
            String p0;
            if (getSystemManaged() || (p0 = legacy(context)) == null) {
                return null;
            }
            return LocaleList.forLanguageTags(p0);
        }

        private final String legacy(Context context) {
            if (!AppLanguage.legacyLoaded) {
                AppLanguage.legacyTag = context.getApplicationContext().getSharedPreferences("app_language", 0).getString(AppLanguage.KEY_TAG, null);
                AppLanguage.legacyLoaded = true;
            }
            return AppLanguage.legacyTag;
        }

        private final Activity activity(Context $this$activity) {
            for (Context c = $this$activity; c instanceof ContextWrapper; c = ((ContextWrapper) c).getBaseContext()) {
                if (c instanceof Activity) {
                    return (Activity) c;
                }
            }
            return null;
        }
    }

    public static EnumEntries<AppLanguage> getEntries() {
        return $ENTRIES;
    }
}
