package com.mibot.cap.web.cdp;

import com.mibot.i18n.AppLanguage;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageLanguage.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\"\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\r"}, d2 = {"Lcom/mibot/cap/web/cdp/PageLanguage;", "", "<init>", "()V", "acceptLanguage", "", "tag", "withLanguage", "Lkotlinx/serialization/json/JsonObject;", "override", "mobileOverride", "defaultUa", "metadata", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageLanguage {
    public static final int $stable = 0;
    public static final PageLanguage INSTANCE = new PageLanguage();

    private PageLanguage() {
    }

    public final String acceptLanguage(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Locale l = Locale.forLanguageTag(tag);
        AppLanguage.Companion companion = AppLanguage.INSTANCE;
        String language = l.getLanguage();
        if (language.length() == 0) {
            return tag;
        }
        Intrinsics.checkNotNullExpressionValue(language, "ifEmpty(...)");
        String lang = companion.modernCode$app_githubDebug(language);
        String country = l.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        if (country.length() == 0) {
            return lang;
        }
        return lang + "-" + l.getCountry() + "," + lang;
    }

    public final JsonObject withLanguage(JsonObject override, String acceptLanguage) {
        Intrinsics.checkNotNullParameter(override, "override");
        return acceptLanguage == null ? override : new JsonObject(MapsKt.plus(override, TuplesKt.to("acceptLanguage", JsonElementKt.JsonPrimitive(acceptLanguage))));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    public final JsonObject mobileOverride(String defaultUa, JsonObject metadata, String acceptLanguage) {
        Intrinsics.checkNotNullParameter(defaultUa, "defaultUa");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (acceptLanguage == null) {
            JsonElementBuildersKt.put(builder$iv, "userAgent", "");
        } else {
            if (!(defaultUa.length() == 0)) {
                JsonElementBuildersKt.put(builder$iv, "userAgent", defaultUa);
                JsonElementBuildersKt.put(builder$iv, "acceptLanguage", acceptLanguage);
                if (metadata != null) {
                    builder$iv.put("userAgentMetadata", metadata);
                }
            } else {
                JsonElementBuildersKt.put(builder$iv, "userAgent", "");
            }
        }
        return builder$iv.build();
    }
}
