package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: FastModePrefs.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J#\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u001a\u001a\u00020\fJ\u0006\u0010\u001b\u001a\u00020\u0015J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eJ\u001e\u0010\u001e\u001a\u00020\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eJ\u0015\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0001¢\u0006\u0002\b$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/openminis/app/data/FastModePrefs;", "", "<init>", "()V", "PREFS", "", "KEY_LEGACY_ENABLED", "KEY_TIER", "KEY_CATALOG_ULTRAFAST", "appContext", "Landroid/content/Context;", "cachedTier", "Lcom/openminis/app/data/SpeedTier;", "cachedCatalogUltrafast", "", "prefs", "Landroid/content/SharedPreferences;", "context", "resolveStoredTier", "storedTier", "legacyEnabled", "", "resolveStoredTier$app_githubDebug", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/openminis/app/data/SpeedTier;", "prime", "", "tier", "isEnabled", "setTier", "catalogUltrafastIds", "recordCatalogUltrafast", "ids", "setCachedEnabledForTest", "enabled", "setCachedEnabledForTest$app_githubDebug", "setCachedTierForTest", "setCachedTierForTest$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastModePrefs {
    private static final String KEY_CATALOG_ULTRAFAST = "codexCatalogUltrafastModels";
    private static final String KEY_LEGACY_ENABLED = "codexFastModeEnabled";
    private static final String KEY_TIER = "codexSpeedTier";
    private static final String PREFS = "minis_fast_mode_prefs";
    private static volatile Context appContext;
    public static final FastModePrefs INSTANCE = new FastModePrefs();
    private static volatile SpeedTier cachedTier = SpeedTier.STANDARD;
    private static volatile List<String> cachedCatalogUltrafast = CollectionsKt.emptyList();
    public static final int $stable = 8;

    private FastModePrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final SpeedTier resolveStoredTier$app_githubDebug(String storedTier, Boolean legacyEnabled) {
        SpeedTier speedTierFromStorage = SpeedTier.INSTANCE.fromStorage(storedTier);
        if (speedTierFromStorage == null) {
            return Intrinsics.areEqual((Object) legacyEnabled, (Object) true) ? SpeedTier.FAST : SpeedTier.STANDARD;
        }
        return speedTierFromStorage;
    }

    public final void prime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        SharedPreferences p = prefs(context);
        String stored = p.getString(KEY_TIER, null);
        Boolean legacy = p.contains(KEY_LEGACY_ENABLED) ? Boolean.valueOf(p.getBoolean(KEY_LEGACY_ENABLED, false)) : null;
        SpeedTier tier = resolveStoredTier$app_githubDebug(stored, legacy);
        cachedTier = tier;
        String string = p.getString(KEY_CATALOG_ULTRAFAST, null);
        if (string == null) {
            string = "";
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        cachedCatalogUltrafast = (List) destination$iv$iv;
        if (stored == null) {
            p.edit().putString(KEY_TIER, tier.getStorageValue()).apply();
        }
    }

    public final SpeedTier tier() {
        return cachedTier;
    }

    public final boolean isEnabled() {
        return cachedTier != SpeedTier.STANDARD;
    }

    public final void setTier(Context context, SpeedTier tier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tier, "tier");
        cachedTier = tier;
        prefs(context).edit().putString(KEY_TIER, tier.getStorageValue()).putBoolean(KEY_LEGACY_ENABLED, tier != SpeedTier.STANDARD).apply();
    }

    public final List<String> catalogUltrafastIds() {
        return cachedCatalogUltrafast;
    }

    public final void recordCatalogUltrafast(Context context, List<String> ids) {
        Context ctx;
        Intrinsics.checkNotNullParameter(ids, "ids");
        List<String> $this$map$iv = ids;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        List<String> listDistinct = CollectionsKt.distinct((List) destination$iv$iv);
        cachedCatalogUltrafast = listDistinct;
        if (context == null) {
            ctx = appContext;
            if (ctx == null) {
                return;
            }
        } else {
            ctx = context;
        }
        prefs(ctx).edit().putString(KEY_CATALOG_ULTRAFAST, CollectionsKt.joinToString$default(listDistinct, ",", null, null, 0, null, null, 62, null)).apply();
    }

    public final void setCachedEnabledForTest$app_githubDebug(boolean enabled) {
        cachedTier = enabled ? SpeedTier.FAST : SpeedTier.STANDARD;
    }

    public final void setCachedTierForTest$app_githubDebug(SpeedTier tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        cachedTier = tier;
    }
}
