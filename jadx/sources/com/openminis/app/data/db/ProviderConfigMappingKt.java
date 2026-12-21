package com.openminis.app.data.db;

import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ProviderConfigMapping.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"toSnapshot", "Lcom/openminis/app/data/db/ProviderConfigSnapshot;", "Lcom/openminis/app/data/model/ProviderConfig;", "jsonForBlobs", "Lkotlinx/serialization/json/Json;", "jsonSyncHash", "", "toProviderConfig", "compositeEntryKey", "instanceId", "modelId", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ProviderConfigMappingKt {
    public static /* synthetic */ ProviderConfigSnapshot toSnapshot$default(ProviderConfig providerConfig, Json json, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return toSnapshot(providerConfig, json, str);
    }

    public static final ProviderConfigSnapshot toSnapshot(ProviderConfig providerConfig, Json json, String str) {
        Object obj;
        Object arrayList;
        Intrinsics.checkNotNullParameter(providerConfig, "<this>");
        Intrinsics.checkNotNullParameter(json, "jsonForBlobs");
        HashMap map = new HashMap(providerConfig.getModelEntries().size());
        for (ModelEntry modelEntry : providerConfig.getModelEntries()) {
            map.put(modelEntry.getUuid(), compositeEntryKey(modelEntry.getProviderInstanceId(), modelEntry.getBaseModel().getId()));
        }
        List instances = providerConfig.getInstances();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(instances, 10));
        int i = 0;
        for (Object obj2 : instances) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProviderInstance providerInstance = (ProviderInstance) obj2;
            String id = providerInstance.getId();
            String label = providerInstance.getLabel();
            String strName = providerInstance.getProviderType().name();
            String strName2 = providerInstance.getCredentialType().name();
            String customBaseURL = providerInstance.getCustomBaseURL();
            boolean appendV1Suffix = providerInstance.getAppendV1Suffix();
            boolean useResponsesAPI = providerInstance.getUseResponsesAPI();
            boolean azureMode = providerInstance.getAzureMode();
            String strName3 = providerInstance.getImageEndpointMode().name();
            ImageEndpointMode imageEndpointResolved = providerInstance.getImageEndpointResolved();
            String strName4 = imageEndpointResolved != null ? imageEndpointResolved.name() : null;
            arrayList2.add(new ProviderInstanceEntity(id, label, strName, strName2, customBaseURL, appendV1Suffix ? 1 : 0, useResponsesAPI ? 1 : 0, azureMode ? 1 : 0, strName3, strName4, providerInstance.getCustomUserAgent(), providerInstance.isEnabled() ? 1 : 0, i, providerInstance.getCreatedAt()));
            i = i2;
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(providerConfig.getModelEntries().size());
        List modelEntries = providerConfig.getModelEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : modelEntries) {
            String providerInstanceId = ((ModelEntry) obj3).getProviderInstanceId();
            Object obj4 = linkedHashMap.get(providerInstanceId);
            if (obj4 == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(providerInstanceId, arrayList);
            } else {
                arrayList = obj4;
            }
            ((List) arrayList).add(obj3);
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            int i3 = 0;
            for (Object obj5 : (List) entry.getValue()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ModelEntry modelEntry2 = (ModelEntry) obj5;
                int i5 = i3;
                String strCompositeEntryKey = (String) map.get(modelEntry2.getUuid());
                if (strCompositeEntryKey == null) {
                    strCompositeEntryKey = compositeEntryKey(str2, modelEntry2.getBaseModel().getId());
                }
                arrayList4.add(new ProviderModelEntryEntity(strCompositeEntryKey, str2, json.encodeToString(LLMModel.Companion.serializer(), modelEntry2.getBaseModel()), modelEntry2.getOverrides().isEmpty() ? null : json.encodeToString(ModelOverrides.Companion.serializer(), modelEntry2.getOverrides()), modelEntry2.isCustom() ? 1 : 0, modelEntry2.isHidden() ? 1 : 0, i5, modelEntry2.getUserModifiedAt()));
                i3 = i4;
                it = it;
            }
        }
        List modelGroups = providerConfig.getModelGroups();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(modelGroups, 10));
        int i6 = 0;
        for (Object obj6 : modelGroups) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ModelGroup modelGroup = (ModelGroup) obj6;
            List<String> memberEntryIds = modelGroup.getMemberEntryIds();
            List list = modelGroups;
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(memberEntryIds, 10));
            for (String str3 : memberEntryIds) {
                String str4 = (String) map.get(str3);
                if (str4 != null) {
                    str3 = str4;
                }
                arrayList6.add(str3);
            }
            ArrayList arrayList7 = arrayList6;
            String id2 = modelGroup.getId();
            String name = modelGroup.getName();
            String strName5 = modelGroup.getStrategy().name();
            String strName6 = modelGroup.getFallbackStrategy().name();
            ThinkingLevel defaultThinkingLevel = modelGroup.getDefaultThinkingLevel();
            arrayList5.add(new ProviderModelGroupEntity(id2, name, strName5, strName6, defaultThinkingLevel != null ? defaultThinkingLevel.name() : null, modelGroup.getContextLimitTokens(), modelGroup.getLastContextLimitTokens(), json.encodeToString(BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE)), arrayList7), i6));
            i6 = i7;
            modelGroups = list;
            linkedHashMap2 = linkedHashMap3;
        }
        ArrayList arrayList8 = arrayList5;
        ArrayList arrayList9 = new ArrayList(providerConfig.getAgentLoopModelEntryIds().size() + providerConfig.getAgentLoopGroupIds().size());
        int i8 = 0;
        for (Object obj7 : providerConfig.getAgentLoopModelEntryIds()) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str5 = (String) obj7;
            String str6 = (String) map.get(str5);
            if (str6 == null) {
                str6 = str5;
            }
            arrayList9.add(new ProviderAgentLoopIdEntity("entry", str6, i8));
            i8 = i9;
        }
        int i10 = 0;
        for (Object obj8 : providerConfig.getAgentLoopGroupIds()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList9.add(new ProviderAgentLoopIdEntity("group", (String) obj8, i10));
            i10 = i11;
        }
        ArrayList arrayList10 = new ArrayList();
        String defaultPrimaryGroupId = providerConfig.getDefaultPrimaryGroupId();
        if (defaultPrimaryGroupId != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.DEFAULT_PRIMARY_GROUP_ID, defaultPrimaryGroupId));
        }
        String defaultSubGroupId = providerConfig.getDefaultSubGroupId();
        if (defaultSubGroupId != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.DEFAULT_SUB_GROUP_ID, defaultSubGroupId));
        }
        String voiceInputGroupId = providerConfig.getVoiceInputGroupId();
        if (voiceInputGroupId != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.VOICE_INPUT_GROUP_ID, voiceInputGroupId));
        }
        String voiceOutputGroupId = providerConfig.getVoiceOutputGroupId();
        if (voiceOutputGroupId != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.VOICE_OUTPUT_GROUP_ID, voiceOutputGroupId));
        }
        String visionGroupId = providerConfig.getVisionGroupId();
        if (visionGroupId != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.VISION_GROUP_ID, visionGroupId));
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(json.encodeToString(BuiltinSerializersKt.ListSerializer(SubAgentDefinition.Companion.serializer()), CollectionsKt.toList(providerConfig.getSubAgents())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "[]";
        }
        arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.SUB_AGENTS_JSON, (String) obj));
        if (str != null) {
            arrayList10.add(new ProviderConfigMetaEntity(ProviderConfigMetaKeys.JSON_SYNC_HASH, str));
        }
        return new ProviderConfigSnapshot(arrayList3, arrayList4, arrayList8, arrayList9, arrayList10);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    public static final ProviderConfig toProviderConfig(ProviderConfigSnapshot $this$toProviderConfig, Json jsonForBlobs) {
        List listEmptyList;
        Object obj;
        ModelOverrides modelOverrides;
        ImageEndpointMode imageEndpointMode;
        ImageEndpointMode imageEndpointMode2;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$toProviderConfig, "<this>");
        Intrinsics.checkNotNullParameter(jsonForBlobs, "jsonForBlobs");
        Iterable $this$map$iv = $this$toProviderConfig.getInstances();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstanceEntity row = (ProviderInstanceEntity) item$iv$iv;
            String id = row.getId();
            String label = row.getLabel();
            ProviderType providerTypeValueOf = ProviderType.valueOf(row.getProviderType());
            ProviderCredential providerCredentialValueOf = ProviderCredential.valueOf(row.getCredentialType());
            boolean z = row.isEnabled() != 0;
            long createdAt = row.getCreatedAt();
            String customBaseURL = row.getCustomBaseURL();
            boolean z2 = row.getAppendV1Suffix() != 0;
            String customUserAgent = row.getCustomUserAgent();
            boolean z3 = row.getUseResponsesAPI() != 0;
            boolean z4 = row.getAzureMode() != 0;
            String m = row.getImageEndpointMode();
            if (m != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj3 = Result.constructor-impl(ImageEndpointMode.valueOf(m));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                ImageEndpointMode imageEndpointMode3 = (ImageEndpointMode) obj3;
                if (imageEndpointMode3 == null) {
                    imageEndpointMode = ImageEndpointMode.auto;
                } else {
                    imageEndpointMode = imageEndpointMode3;
                }
            } else {
                imageEndpointMode = ImageEndpointMode.auto;
            }
            String m2 = row.getImageEndpointResolved();
            if (m2 != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ImageEndpointMode.valueOf(m2));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                imageEndpointMode2 = (ImageEndpointMode) (Result.isFailure-impl(obj2) ? null : obj2);
            } else {
                imageEndpointMode2 = null;
            }
            destination$iv$iv.add(new ProviderInstance(id, label, providerTypeValueOf, providerCredentialValueOf, z, createdAt, customBaseURL, z2, customUserAgent, z3, imageEndpointMode, imageEndpointMode2, z4));
        }
        List instances = CollectionsKt.toMutableList((List) destination$iv$iv);
        Iterable $this$map$iv2 = $this$toProviderConfig.getEntries();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            ProviderModelEntryEntity row2 = (ProviderModelEntryEntity) item$iv$iv2;
            LLMModel baseModel = (LLMModel) jsonForBlobs.decodeFromString(LLMModel.Companion.serializer(), row2.getBaseModelJson());
            String it = row2.getOverridesJson();
            ModelOverrides overrides = (it == null || (modelOverrides = (ModelOverrides) jsonForBlobs.decodeFromString(ModelOverrides.Companion.serializer(), it)) == null) ? new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null) : modelOverrides;
            destination$iv$iv2.add(new ModelEntry(row2.getProviderInstanceId(), baseModel, overrides, row2.isCustom() != 0, row2.isHidden() != 0, row2.getId(), row2.getUserModifiedAt(), (Long) null, 128, (DefaultConstructorMarker) null));
        }
        List entries = CollectionsKt.toMutableList((List) destination$iv$iv2);
        DeserializationStrategy deserializationStrategyListSerializer = BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
        Iterable $this$map$iv3 = $this$toProviderConfig.getGroups();
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            ProviderModelGroupEntity row3 = (ProviderModelGroupEntity) item$iv$iv3;
            String id2 = row3.getId();
            String name = row3.getName();
            List mutableList = CollectionsKt.toMutableList((Collection) jsonForBlobs.decodeFromString(deserializationStrategyListSerializer, row3.getMemberEntryIdsJson()));
            RoutingStrategy routingStrategyValueOf = RoutingStrategy.valueOf(row3.getStrategy());
            FallbackStrategy fallbackStrategyValueOf = FallbackStrategy.valueOf(row3.getFallbackStrategy());
            String it2 = row3.getDefaultThinkingLevel();
            destination$iv$iv3.add(new ModelGroup(id2, name, mutableList, routingStrategyValueOf, fallbackStrategyValueOf, it2 != null ? ThinkingLevel.Companion.decoded(it2) : null, row3.getContextLimitTokens(), row3.getLastContextLimitTokens()));
            $this$map$iv3 = $this$map$iv3;
        }
        List groups = CollectionsKt.toMutableList((List) destination$iv$iv3);
        Iterable $this$filter$iv = $this$toProviderConfig.getLoopIds();
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (Intrinsics.areEqual(((ProviderAgentLoopIdEntity) element$iv$iv).getKind(), "entry")) {
                destination$iv$iv4.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv4;
        Iterable $this$map$iv4 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.data.db.ProviderConfigMappingKt$toProviderConfig$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ProviderAgentLoopIdEntity it3 = (ProviderAgentLoopIdEntity) t;
                ProviderAgentLoopIdEntity it4 = (ProviderAgentLoopIdEntity) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it3.getSortOrder()), Integer.valueOf(it4.getSortOrder()));
            }
        });
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv4 : $this$map$iv4) {
            destination$iv$iv5.add(((ProviderAgentLoopIdEntity) item$iv$iv4).getTargetId());
        }
        List entryLoopIds = CollectionsKt.toMutableList((List) destination$iv$iv5);
        Iterable $this$filter$iv2 = $this$toProviderConfig.getLoopIds();
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (Intrinsics.areEqual(((ProviderAgentLoopIdEntity) element$iv$iv2).getKind(), "group")) {
                destination$iv$iv6.add(element$iv$iv2);
            }
        }
        Iterable $this$sortedBy$iv2 = (List) destination$iv$iv6;
        Iterable $this$map$iv5 = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.data.db.ProviderConfigMappingKt$toProviderConfig$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ProviderAgentLoopIdEntity it3 = (ProviderAgentLoopIdEntity) t;
                ProviderAgentLoopIdEntity it4 = (ProviderAgentLoopIdEntity) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it3.getSortOrder()), Integer.valueOf(it4.getSortOrder()));
            }
        });
        Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
        for (Object item$iv$iv5 : $this$map$iv5) {
            destination$iv$iv7.add(((ProviderAgentLoopIdEntity) item$iv$iv5).getTargetId());
        }
        List groupLoopIds = CollectionsKt.toMutableList((List) destination$iv$iv7);
        Iterable<ProviderConfigMetaEntity> $this$associate$iv = $this$toProviderConfig.getMeta();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv8 = new LinkedHashMap(capacity$iv);
        for (ProviderConfigMetaEntity it3 : $this$associate$iv) {
            Iterable $this$associate$iv2 = $this$associate$iv;
            Pair pair = TuplesKt.to(it3.getKey(), it3.getValue());
            destination$iv$iv8.put(pair.getFirst(), pair.getSecond());
            $this$associate$iv = $this$associate$iv2;
        }
        String str = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.DEFAULT_PRIMARY_GROUP_ID);
        String str2 = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.DEFAULT_SUB_GROUP_ID);
        String str3 = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.VOICE_INPUT_GROUP_ID);
        String str4 = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.VOICE_OUTPUT_GROUP_ID);
        String str5 = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.VISION_GROUP_ID);
        String raw = (String) destination$iv$iv8.get(ProviderConfigMetaKeys.SUB_AGENTS_JSON);
        if (raw != null) {
            try {
                Result.Companion companion5 = Result.Companion;
                obj = Result.constructor-impl((List) jsonForBlobs.decodeFromString(BuiltinSerializersKt.ListSerializer(SubAgentDefinition.Companion.serializer()), raw));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            List listEmptyList2 = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList2;
            }
            listEmptyList = (List) obj;
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new ProviderConfig(instances, entries, groups, str, str2, str3, str4, str5, CollectionsKt.toMutableList(listEmptyList), entryLoopIds, groupLoopIds, 0L, 2048, (DefaultConstructorMarker) null);
    }

    public static final String compositeEntryKey(String instanceId, String modelId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return instanceId + "/" + modelId;
    }
}
