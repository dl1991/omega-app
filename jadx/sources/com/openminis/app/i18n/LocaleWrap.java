package com.openminis.app.i18n;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: LocaleWrap.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/openminis/app/i18n/LocaleWrap;", "", "<init>", "()V", "wrap", "Landroid/content/Context;", "base", "forceLtr", "parseLocale", "Ljava/util/Locale;", "code", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocaleWrap {
    public static final int $stable = 0;
    public static final LocaleWrap INSTANCE = new LocaleWrap();

    private LocaleWrap() {
    }

    public final Context wrap(Context base) {
        Locale locale;
        Intrinsics.checkNotNullParameter(base, "base");
        if (Build.VERSION.SDK_INT >= 33) {
            return forceLtr(base);
        }
        String string = base.getSharedPreferences(AppearanceScreenKt.PREF_APPEARANCE, 0).getString(AppearanceScreenKt.KEY_LANGUAGE, "");
        String code = string != null ? string : "";
        if (!(code.length() == 0) && (locale = parseLocale(code)) != null) {
            Configuration config = new Configuration(base.getResources().getConfiguration());
            Locale.setDefault(locale);
            LocaleList list = new LocaleList(locale);
            LocaleList.setDefault(list);
            config.setLocales(list);
            config.setLayoutDirection(Locale.ENGLISH);
            Context contextCreateConfigurationContext = base.createConfigurationContext(config);
            Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
            return contextCreateConfigurationContext;
        }
        return forceLtr(base);
    }

    private final Context forceLtr(Context base) {
        if (base.getResources().getConfiguration().getLayoutDirection() != 1) {
            return base;
        }
        Configuration ltr = new Configuration();
        ltr.fontScale = 0.0f;
        ltr.setLayoutDirection(Locale.ENGLISH);
        Context contextCreateConfigurationContext = base.createConfigurationContext(ltr);
        Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    private final Locale parseLocale(String code) {
        if (StringsKt.isBlank(code)) {
            return null;
        }
        if (StringsKt.contains$default((CharSequence) code, Soundex.SILENT_MARKER, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) code, '_', false, 2, (Object) null)) {
            return Locale.forLanguageTag(StringsKt.replace$default(code, '_', Soundex.SILENT_MARKER, false, 4, (Object) null));
        }
        return new Locale(code);
    }
}
