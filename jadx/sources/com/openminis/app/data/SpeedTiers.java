package com.openminis.app.data;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.VoiceRole;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FastModePrefs.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u001e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J(\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\u001e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/SpeedTiers;", "", "<init>", "()V", "ULTRAFAST_MODEL_PREFIXES", "", "", "getULTRAFAST_MODEL_PREFIXES$app_githubDebug", "()Ljava/util/List;", "supportsUltrafast", "", "modelId", "catalogDeclaresUltrafast", "model", "Lcom/openminis/app/data/model/LLMModel;", "catalogIds", "", "effective", "Lcom/openminis/app/data/SpeedTier;", "chosen", "ultrafastPathAllowed", "ultrafastUnsupportedNote", "displayed", "fastEligible", "ultrafastEligible", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeedTiers {
    public static final SpeedTiers INSTANCE = new SpeedTiers();
    private static final List<String> ULTRAFAST_MODEL_PREFIXES = CollectionsKt.listOf("gpt-6-astra");
    public static final int $stable = 8;

    private SpeedTiers() {
    }

    public final List<String> getULTRAFAST_MODEL_PREFIXES$app_githubDebug() {
        return ULTRAFAST_MODEL_PREFIXES;
    }

    public final boolean supportsUltrafast(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        String id = modelId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        Iterable $this$any$iv = ULTRAFAST_MODEL_PREFIXES;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.startsWith$default(id, it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean catalogDeclaresUltrafast$default(SpeedTiers speedTiers, LLMModel lLMModel, Collection collection, int i, Object obj) {
        if ((i & 2) != 0) {
            collection = FastModePrefs.INSTANCE.catalogUltrafastIds();
        }
        return speedTiers.catalogDeclaresUltrafast(lLMModel, collection);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    public final boolean catalogDeclaresUltrafast(LLMModel model, Collection<String> catalogIds) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(catalogIds, "catalogIds");
        Iterable serviceTiers = model.getServiceTiers();
        if (serviceTiers != null) {
            Iterable $this$any$iv = serviceTiers;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (Intrinsics.areEqual(it2, SpeedTier.ULTRAFAST.getWireValue())) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        String lowerCase = model.getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return catalogIds.contains(lowerCase);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean supportsUltrafast$default(SpeedTiers speedTiers, LLMModel lLMModel, Collection collection, int i, Object obj) {
        if ((i & 2) != 0) {
            collection = FastModePrefs.INSTANCE.catalogUltrafastIds();
        }
        return speedTiers.supportsUltrafast(lLMModel, collection);
    }

    public final boolean supportsUltrafast(LLMModel model, Collection<String> catalogIds) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(catalogIds, "catalogIds");
        return catalogDeclaresUltrafast(model, catalogIds) || supportsUltrafast(model.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedTier effective$default(SpeedTiers speedTiers, SpeedTier speedTier, LLMModel lLMModel, boolean z, Collection collection, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            collection = FastModePrefs.INSTANCE.catalogUltrafastIds();
        }
        return speedTiers.effective(speedTier, lLMModel, z, collection);
    }

    public final SpeedTier effective(SpeedTier chosen, LLMModel model, boolean ultrafastPathAllowed, Collection<String> catalogIds) {
        Intrinsics.checkNotNullParameter(chosen, "chosen");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(catalogIds, "catalogIds");
        if (chosen == SpeedTier.ULTRAFAST && (!ultrafastPathAllowed || !supportsUltrafast(model, catalogIds))) {
            return SpeedTier.FAST;
        }
        return chosen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String ultrafastUnsupportedNote$default(SpeedTiers speedTiers, SpeedTier speedTier, LLMModel lLMModel, Collection collection, int i, Object obj) {
        if ((i & 4) != 0) {
            collection = FastModePrefs.INSTANCE.catalogUltrafastIds();
        }
        return speedTiers.ultrafastUnsupportedNote(speedTier, lLMModel, collection);
    }

    public final String ultrafastUnsupportedNote(SpeedTier chosen, LLMModel model, Collection<String> catalogIds) {
        Intrinsics.checkNotNullParameter(chosen, "chosen");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(catalogIds, "catalogIds");
        if (chosen != SpeedTier.ULTRAFAST || !StringsKt.contains((CharSequence) model.getId(), (CharSequence) "gpt", true)) {
            return null;
        }
        List declared = CollectionsKt.toList(catalogIds);
        String sent = effective$default(this, chosen, model, false, catalogIds, 4, null).getWireValue();
        if (sent == null) {
            sent = VoiceRole.NONE;
        }
        if (!supportsUltrafast(model, catalogIds)) {
            return "Ultrafast not supported for model=" + model.getId() + " (whitelist=" + ULTRAFAST_MODEL_PREFIXES + ", catalogue declares=" + declared + "); sending service_tier=" + sent;
        }
        if (catalogDeclaresUltrafast(model, catalogIds)) {
            return null;
        }
        return "Ultrafast for model=" + model.getId() + " comes from the fallback whitelist only; the account catalogue declares it for " + declared + " - an account without the entitlement is likely served at Standard (service_tier=" + sent + ")";
    }

    public final SpeedTier displayed(SpeedTier chosen, boolean fastEligible, boolean ultrafastEligible) {
        Intrinsics.checkNotNullParameter(chosen, "chosen");
        if (fastEligible) {
            return (chosen != SpeedTier.ULTRAFAST || ultrafastEligible) ? chosen : SpeedTier.FAST;
        }
        return SpeedTier.STANDARD;
    }
}
