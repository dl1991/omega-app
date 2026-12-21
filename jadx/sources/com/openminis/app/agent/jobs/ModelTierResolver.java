package com.openminis.app.agent.jobs;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelTierResolver.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J@\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/agent/jobs/ModelTierResolver;", "", "<init>", "()V", "TAG", "", "resolve", "Lcom/openminis/app/agent/jobs/HelperModelResolution;", "tier", "Lcom/openminis/app/agent/jobs/HelperModelTier;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "parentBindingJson", "parentModelId", "parentActiveEntryId", "resolveForSubAgent", "pinnedGroupId", "choice", "Lcom/openminis/app/agent/jobs/SubAgentModelChoice;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelTierResolver {
    public static final int $stable = 0;
    public static final ModelTierResolver INSTANCE = new ModelTierResolver();
    private static final String TAG = "ModelTierResolver";

    /* JADX INFO: compiled from: ModelTierResolver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HelperModelTier.values().length];
            try {
                iArr[HelperModelTier.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HelperModelTier.SUB.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SubAgentModelChoice.values().length];
            try {
                iArr2[SubAgentModelChoice.SAME_AS_PARENT.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[SubAgentModelChoice.DEFAULT_MODEL.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[SubAgentModelChoice.SUB_MODEL.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ModelTierResolver() {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2 A[SYNTHETIC] */
    private static final HelperModelResolution resolve$primary(ProviderRepository $repo, String $parentBindingJson, String $parentModelId, String $parentActiveEntryId) {
        ModelEntry modelEntry;
        Iterator it;
        Object element$iv;
        ModelEntry it2;
        Object element$iv2;
        ModelEntry it3;
        LLMModel model;
        String displayName;
        Iterable entries = ((ProviderConfig) $repo.getConfig().getValue()).getModelEntries();
        Object obj = null;
        if ($parentBindingJson != null && $parentModelId != null) {
            Iterable $this$firstOrNull$iv = entries;
            for (Object element$iv3 : $this$firstOrNull$iv) {
                ModelEntry it4 = (ModelEntry) element$iv3;
                if (Intrinsics.areEqual(it4.getModel().getId(), $parentModelId)) {
                    obj = element$iv3;
                    break;
                }
            }
            ModelEntry modelEntry2 = (ModelEntry) obj;
            String label = (modelEntry2 == null || (model = modelEntry2.getModel()) == null || (displayName = model.getDisplayName()) == null) ? $parentModelId : displayName;
            return new HelperModelResolution($parentBindingJson, $parentModelId, label, HelperModelTier.PRIMARY, null, false, null, null, null, null, null, null, 4080, null);
        }
        if ($parentActiveEntryId != null) {
            Iterable $this$firstOrNull$iv2 = entries;
            Iterator it5 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it5.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it5.next();
                it3 = (ModelEntry) element$iv2;
            } while (!Intrinsics.areEqual(it3.getId(), $parentActiveEntryId));
            modelEntry = (ModelEntry) element$iv2;
            if (modelEntry == null) {
                if ($parentModelId != null) {
                    Iterable $this$firstOrNull$iv3 = entries;
                    it = $this$firstOrNull$iv3.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                        it2 = (ModelEntry) element$iv;
                    } while (!Intrinsics.areEqual(it2.getModel().getId(), $parentModelId));
                    modelEntry = (ModelEntry) element$iv;
                } else {
                    modelEntry = null;
                }
            }
        } else if ($parentModelId != null) {
            Iterable $this$firstOrNull$iv4 = entries;
            it = $this$firstOrNull$iv4.iterator();
            do {
                if (it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                it2 = (ModelEntry) element$iv;
            } while (!Intrinsics.areEqual(it2.getModel().getId(), $parentModelId));
            modelEntry = (ModelEntry) element$iv;
        } else {
            modelEntry = null;
        }
        ModelEntry entry = modelEntry;
        if (entry == null) {
            AppLogger.INSTANCE.warning(TAG, "resolve(primary): parent has no resolvable model");
            return null;
        }
        String binding = new JSONObject().put("type", "entry").put("entryId", entry.getId()).toString();
        Intrinsics.checkNotNullExpressionValue(binding, "toString(...)");
        return new HelperModelResolution(binding, entry.getModel().getId(), entry.getModel().getDisplayName(), HelperModelTier.PRIMARY, null, false, null, null, null, null, null, null, 4080, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HelperModelResolution resolve(HelperModelTier tier, ProviderRepository repo, String parentBindingJson, String parentModelId, String parentActiveEntryId) throws NoWhenBranchMatchedException {
        ProviderType providerType;
        String strName;
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(repo, "repo");
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                return resolve$primary(repo, parentBindingJson, parentModelId, parentActiveEntryId);
            case 2:
                String gid = repo.getDefaultSubGroupId();
                String lowerCase = null;
                ModelGroup group = gid != null ? repo.group(gid) : null;
                if (group == null) {
                    AppLogger.INSTANCE.info(TAG, "resolve(sub): no Sub group configured — degrading to primary");
                    return resolve$primary(repo, parentBindingJson, parentModelId, parentActiveEntryId);
                }
                ModelEntry member = (ModelEntry) CollectionsKt.firstOrNull(repo.availableMemberEntries(group));
                if (member == null) {
                    AppLogger.INSTANCE.info(TAG, "resolve(sub): Sub group '" + group.getName() + "' has no usable member — degrading to primary");
                    return resolve$primary(repo, parentBindingJson, parentModelId, parentActiveEntryId);
                }
                String binding = new JSONObject().put("type", "group").put("groupId", gid).toString();
                Intrinsics.checkNotNullExpressionValue(binding, "toString(...)");
                String id = member.getModel().getId();
                String displayName = member.getModel().getDisplayName();
                HelperModelTier helperModelTier = HelperModelTier.SUB;
                HelperModelOrigin helperModelOrigin = HelperModelOrigin.SUB_GROUP;
                String name = group.getName();
                String id2 = member.getId();
                ProviderInstance providerInstanceInstance = repo.instance(member.getProviderInstanceId());
                String label = providerInstanceInstance != null ? providerInstanceInstance.getLabel() : null;
                ProviderInstance providerInstanceInstance2 = repo.instance(member.getProviderInstanceId());
                if (providerInstanceInstance2 != null && (providerType = providerInstanceInstance2.getProviderType()) != null && (strName = providerType.name()) != null) {
                    lowerCase = strName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                return new HelperModelResolution(binding, id, displayName, helperModelTier, helperModelOrigin, false, name, id2, label, lowerCase, member.getModel().getId(), member.getModel().getDisplayName(), 32, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final HelperModelResolution resolveForSubAgent$inherited(ProviderRepository $repo, String $parentBindingJson, String $parentModelId, String $parentActiveEntryId) {
        return INSTANCE.resolve(HelperModelTier.PRIMARY, $repo, $parentBindingJson, $parentModelId, $parentActiveEntryId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HelperModelResolution resolveForSubAgent(String pinnedGroupId, SubAgentModelChoice choice, ProviderRepository repo, String parentBindingJson, String parentModelId, String parentActiveEntryId) throws NoWhenBranchMatchedException {
        ModelEntry modelEntry;
        ProviderType providerType;
        String strName;
        ProviderType providerType2;
        String strName2;
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(repo, "repo");
        String lowerCase = null;
        if (pinnedGroupId != null) {
            ModelGroup group = repo.group(pinnedGroupId);
            ModelEntry member = group != null ? (ModelEntry) CollectionsKt.firstOrNull(repo.availableMemberEntries(group)) : null;
            if (group != null && member != null) {
                String binding = new JSONObject().put("type", "group").put("groupId", pinnedGroupId).toString();
                Intrinsics.checkNotNullExpressionValue(binding, "toString(...)");
                String id = member.getModel().getId();
                String displayName = member.getModel().getDisplayName();
                HelperModelTier helperModelTier = HelperModelTier.PRIMARY;
                HelperModelOrigin helperModelOrigin = HelperModelOrigin.PINNED;
                String name = group.getName();
                String id2 = member.getId();
                ProviderInstance providerInstanceInstance = repo.instance(member.getProviderInstanceId());
                String label = providerInstanceInstance != null ? providerInstanceInstance.getLabel() : null;
                ProviderInstance providerInstanceInstance2 = repo.instance(member.getProviderInstanceId());
                if (providerInstanceInstance2 != null && (providerType2 = providerInstanceInstance2.getProviderType()) != null && (strName2 = providerType2.name()) != null) {
                    lowerCase = strName2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                return new HelperModelResolution(binding, id, displayName, helperModelTier, helperModelOrigin, false, name, id2, label, lowerCase, member.getModel().getId(), member.getModel().getDisplayName(), 32, null);
            }
            AppLogger.INSTANCE.warning(TAG, "resolveForSubAgent: pinned group '" + pinnedGroupId + "' " + (group == null ? "no longer exists" : "has no usable member") + " — inheriting the parent's model instead");
            HelperModelResolution helperModelResolutionResolveForSubAgent$inherited = resolveForSubAgent$inherited(repo, parentBindingJson, parentModelId, parentActiveEntryId);
            if (helperModelResolutionResolveForSubAgent$inherited != null) {
                return helperModelResolutionResolveForSubAgent$inherited.copy((4063 & 1) != 0 ? helperModelResolutionResolveForSubAgent$inherited.bindingJson : null, (4063 & 2) != 0 ? helperModelResolutionResolveForSubAgent$inherited.seedModelId : null, (4063 & 4) != 0 ? helperModelResolutionResolveForSubAgent$inherited.modelLabel : null, (4063 & 8) != 0 ? helperModelResolutionResolveForSubAgent$inherited.tierUsed : null, (4063 & 16) != 0 ? helperModelResolutionResolveForSubAgent$inherited.origin : null, (4063 & 32) != 0 ? helperModelResolutionResolveForSubAgent$inherited.modelGroupUnavailable : true, (4063 & 64) != 0 ? helperModelResolutionResolveForSubAgent$inherited.modelGroupName : null, (4063 & 128) != 0 ? helperModelResolutionResolveForSubAgent$inherited.resolvedEntryId : null, (4063 & 256) != 0 ? helperModelResolutionResolveForSubAgent$inherited.resolvedProviderLabel : null, (4063 & 512) != 0 ? helperModelResolutionResolveForSubAgent$inherited.resolvedProviderType : null, (4063 & 1024) != 0 ? helperModelResolutionResolveForSubAgent$inherited.resolvedModelId : null, (4063 & 2048) != 0 ? helperModelResolutionResolveForSubAgent$inherited.resolvedModelName : null);
            }
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$1[choice.ordinal()]) {
            case 1:
                return resolveForSubAgent$inherited(repo, parentBindingJson, parentModelId, parentActiveEntryId);
            case 2:
                String gid = repo.getDefaultPrimaryGroupId();
                ModelGroup group2 = gid != null ? repo.group(gid) : null;
                if (group2 != null) {
                    ModelGroup it = group2;
                    modelEntry = (ModelEntry) CollectionsKt.firstOrNull(repo.availableMemberEntries(it));
                } else {
                    modelEntry = null;
                }
                ModelEntry member2 = modelEntry;
                if (gid == null || member2 == null) {
                    AppLogger.INSTANCE.info(TAG, "resolveForSubAgent(default_model): unroutable — inheriting");
                    return resolveForSubAgent$inherited(repo, parentBindingJson, parentModelId, parentActiveEntryId);
                }
                String binding2 = new JSONObject().put("type", "group").put("groupId", gid).toString();
                Intrinsics.checkNotNullExpressionValue(binding2, "toString(...)");
                String id3 = member2.getModel().getId();
                String displayName2 = member2.getModel().getDisplayName();
                HelperModelTier helperModelTier2 = HelperModelTier.PRIMARY;
                HelperModelOrigin helperModelOrigin2 = HelperModelOrigin.DEFAULT_GROUP;
                String name2 = group2.getName();
                String id4 = member2.getId();
                ProviderInstance providerInstanceInstance3 = repo.instance(member2.getProviderInstanceId());
                String label2 = providerInstanceInstance3 != null ? providerInstanceInstance3.getLabel() : null;
                ProviderInstance providerInstanceInstance4 = repo.instance(member2.getProviderInstanceId());
                if (providerInstanceInstance4 != null && (providerType = providerInstanceInstance4.getProviderType()) != null && (strName = providerType.name()) != null) {
                    lowerCase = strName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                return new HelperModelResolution(binding2, id3, displayName2, helperModelTier2, helperModelOrigin2, false, name2, id4, label2, lowerCase, member2.getModel().getId(), member2.getModel().getDisplayName(), 32, null);
            case 3:
                return resolve(HelperModelTier.SUB, repo, parentBindingJson, parentModelId, parentActiveEntryId);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
