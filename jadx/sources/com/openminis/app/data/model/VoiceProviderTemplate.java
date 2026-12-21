package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.provider.voice.CloudAsrProtocols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceProviderTemplate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00062"}, d2 = {"Lcom/openminis/app/data/model/VoiceProviderTemplate;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "providerType", "Lcom/openminis/app/data/model/ProviderType;", "baseURL", "appendV1", "", "capability", "Lcom/openminis/app/data/model/VoiceProviderTemplate$Capability;", "baseURLMarkers", "", "mockModels", "Lcom/openminis/app/data/model/LLMModel;", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ProviderType;Ljava/lang/String;ZLcom/openminis/app/data/model/VoiceProviderTemplate$Capability;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getProviderType", "()Lcom/openminis/app/data/model/ProviderType;", "getBaseURL", "getAppendV1", "()Z", "getCapability", "()Lcom/openminis/app/data/model/VoiceProviderTemplate$Capability;", "getBaseURLMarkers", "()Ljava/util/List;", "getMockModels", "getNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Capability", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceProviderTemplate {
    private static final List<VoiceProviderTemplate> all;
    private final boolean appendV1;
    private final String baseURL;
    private final List<String> baseURLMarkers;
    private final Capability capability;
    private final String id;
    private final List<LLMModel> mockModels;
    private final String name;
    private final String note;
    private final ProviderType providerType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderType getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBaseURL() {
        return this.baseURL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAppendV1() {
        return this.appendV1;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Capability getCapability() {
        return this.capability;
    }

    public final List<String> component7() {
        return this.baseURLMarkers;
    }

    public final List<LLMModel> component8() {
        return this.mockModels;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final VoiceProviderTemplate copy(String id, String name, ProviderType providerType, String baseURL, boolean appendV1, Capability capability, List<String> baseURLMarkers, List<LLMModel> mockModels, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(baseURLMarkers, "baseURLMarkers");
        Intrinsics.checkNotNullParameter(mockModels, "mockModels");
        return new VoiceProviderTemplate(id, name, providerType, baseURL, appendV1, capability, baseURLMarkers, mockModels, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceProviderTemplate)) {
            return false;
        }
        VoiceProviderTemplate voiceProviderTemplate = (VoiceProviderTemplate) other;
        return Intrinsics.areEqual(this.id, voiceProviderTemplate.id) && Intrinsics.areEqual(this.name, voiceProviderTemplate.name) && this.providerType == voiceProviderTemplate.providerType && Intrinsics.areEqual(this.baseURL, voiceProviderTemplate.baseURL) && this.appendV1 == voiceProviderTemplate.appendV1 && this.capability == voiceProviderTemplate.capability && Intrinsics.areEqual(this.baseURLMarkers, voiceProviderTemplate.baseURLMarkers) && Intrinsics.areEqual(this.mockModels, voiceProviderTemplate.mockModels) && Intrinsics.areEqual(this.note, voiceProviderTemplate.note);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.providerType.hashCode()) * 31) + this.baseURL.hashCode()) * 31) + Boolean.hashCode(this.appendV1)) * 31) + this.capability.hashCode()) * 31) + this.baseURLMarkers.hashCode()) * 31) + this.mockModels.hashCode()) * 31) + (this.note == null ? 0 : this.note.hashCode());
    }

    public String toString() {
        return "VoiceProviderTemplate(id=" + this.id + ", name=" + this.name + ", providerType=" + this.providerType + ", baseURL=" + this.baseURL + ", appendV1=" + this.appendV1 + ", capability=" + this.capability + ", baseURLMarkers=" + this.baseURLMarkers + ", mockModels=" + this.mockModels + ", note=" + this.note + ")";
    }

    public VoiceProviderTemplate(String id, String name, ProviderType providerType, String baseURL, boolean appendV1, Capability capability, List<String> baseURLMarkers, List<LLMModel> mockModels, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(baseURLMarkers, "baseURLMarkers");
        Intrinsics.checkNotNullParameter(mockModels, "mockModels");
        this.id = id;
        this.name = name;
        this.providerType = providerType;
        this.baseURL = baseURL;
        this.appendV1 = appendV1;
        this.capability = capability;
        this.baseURLMarkers = baseURLMarkers;
        this.mockModels = mockModels;
        this.note = note;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VoiceProviderTemplate(String str, String str2, ProviderType providerType, String str3, boolean z, Capability capability, List list, List list2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        if ((i & 256) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        this(str, str2, providerType, str3, z, capability, list, list2, str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ProviderType getProviderType() {
        return this.providerType;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final boolean getAppendV1() {
        return this.appendV1;
    }

    public final Capability getCapability() {
        return this.capability;
    }

    public final List<String> getBaseURLMarkers() {
        return this.baseURLMarkers;
    }

    public final List<LLMModel> getMockModels() {
        return this.mockModels;
    }

    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: compiled from: VoiceProviderTemplate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/VoiceProviderTemplate$Capability;", "", "<init>", "(Ljava/lang/String;I)V", "TTS", "ASR", "BOTH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Capability {
        TTS,
        ASR,
        BOTH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Capability> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VoiceProviderTemplate.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J \u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/model/VoiceProviderTemplate$Companion;", "", "<init>", "()V", "template", "Lcom/openminis/app/data/model/VoiceProviderTemplate;", "forBaseURL", "", "mockEntries", "", "Lcom/openminis/app/data/model/ModelEntry;", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", VoiceRole.TTS, "Lcom/openminis/app/data/model/LLMModel;", "id", HintConstants.AUTOFILL_HINT_NAME, "provider", "asr", "all", "getAll", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceProviderTemplate template(String forBaseURL) {
            String base;
            boolean z;
            Object obj = null;
            if (forBaseURL != null) {
                String base2 = forBaseURL.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(base2, "toLowerCase(...)");
                if (base2 != null) {
                    if (!(base2.length() > 0)) {
                        base2 = null;
                    }
                    if (base2 != null) {
                        Iterable $this$firstOrNull$iv = getAll();
                        for (Object element$iv : $this$firstOrNull$iv) {
                            VoiceProviderTemplate tpl = (VoiceProviderTemplate) element$iv;
                            Iterable $this$any$iv = tpl.getBaseURLMarkers();
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                base = base2;
                                z = false;
                            } else {
                                Iterator it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        base = base2;
                                        z = false;
                                        break;
                                    }
                                    String it2 = (String) it.next();
                                    base = base2;
                                    if (StringsKt.contains$default((CharSequence) base2, (CharSequence) it2, false, 2, (Object) null)) {
                                        z = true;
                                        break;
                                    }
                                    base2 = base;
                                }
                            }
                            if (z) {
                                obj = element$iv;
                                break;
                            }
                            base2 = base;
                        }
                        return (VoiceProviderTemplate) obj;
                    }
                }
            }
            return null;
        }

        public final List<ModelEntry> mockEntries(ProviderInstance instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            VoiceProviderTemplate tpl = template(instance.getCustomBaseURL());
            if (tpl == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = tpl.getMockModels();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                LLMModel it = (LLMModel) item$iv$iv;
                destination$iv$iv.add(new ModelEntry(instance.getId(), it, (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 252, (DefaultConstructorMarker) null));
            }
            return (List) destination$iv$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LLMModel tts(String id, String name, String provider) {
            return new LLMModel(id, name, provider, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, CollectionsKt.listOf("audio"), (String) null, (List) null, 14328, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LLMModel asr(String id, String name, String provider) {
            return new LLMModel(id, name, provider, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf("audio"), (List) null, (String) null, (List) null, 15352, (DefaultConstructorMarker) null);
        }

        public final List<VoiceProviderTemplate> getAll() {
            return VoiceProviderTemplate.all;
        }
    }

    static {
        int i = 256;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        String str = null;
        all = CollectionsKt.listOf((Object[]) new VoiceProviderTemplate[]{new VoiceProviderTemplate("elevenlabs", "ElevenLabs", ProviderType.openAI, "https://api.elevenlabs.io", false, Capability.TTS, CollectionsKt.listOf("elevenlabs"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.tts("21m00Tcm4TlvDq8ikWAM", "Rachel (EN, F)", "elevenlabs"), INSTANCE.tts("pNInz6obpgDQGcFmaJgB", "Adam (EN, M)", "elevenlabs"), INSTANCE.tts("EXAVITQu4vr4xnSDxMaL", "Bella (EN, F)", "elevenlabs"), INSTANCE.tts("ErXwobaYiN019PkySvjV", "Antoni (EN, M)", "elevenlabs")}), null, 256, null), new VoiceProviderTemplate("deepgram", "Deepgram", ProviderType.openAI, "https://api.deepgram.com", z, Capability.BOTH, CollectionsKt.listOf("deepgram"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.asr("nova-2", "Nova-2 (ASR)", "deepgram"), INSTANCE.asr("nova-3", "Nova-3 (ASR)", "deepgram"), INSTANCE.tts("aura-asteria-en", "Aura Asteria (TTS, EN F)", "deepgram"), INSTANCE.tts("aura-luna-en", "Aura Luna (TTS, EN F)", "deepgram"), INSTANCE.tts("aura-orion-en", "Aura Orion (TTS, EN M)", "deepgram")}), str, i, defaultConstructorMarker), new VoiceProviderTemplate("azure-tts", "Azure TTS", ProviderType.openAI, "https://eastasia.tts.speech.microsoft.com", false, Capability.TTS, CollectionsKt.listOf("tts.speech.microsoft.com"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.tts("zh-CN-XiaoxiaoNeural", "Xiaoxiao (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-YunxiNeural", "Yunxi (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunyangNeural", "Yunyang (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-XiaoyiNeural", "Xiaoyi (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaochenNeural", "Xiaochen (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaohanNeural", "Xiaohan (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaomengNeural", "Xiaomeng (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaomoNeural", "Xiaomo (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaoruiNeural", "Xiaorui (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-XiaoshuangNeural", "Xiaoshuang (ZH, F, Child)", "azure-tts"), INSTANCE.tts("zh-CN-XiaoyouNeural", "Xiaoyou (ZH, F, Child)", "azure-tts"), INSTANCE.tts("zh-CN-XiaozhenNeural", "Xiaozhen (ZH, F)", "azure-tts"), INSTANCE.tts("zh-CN-YunfengNeural", "Yunfeng (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunhaoNeural", "Yunhao (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunjianNeural", "Yunjian (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunxiaNeural", "Yunxia (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunyeNeural", "Yunye (ZH, M)", "azure-tts"), INSTANCE.tts("zh-CN-YunzeNeural", "Yunze (ZH, M)", "azure-tts"), INSTANCE.tts("zh-HK-HiuMaanNeural", "HiuMaan (HK, F)", "azure-tts"), INSTANCE.tts("zh-HK-WanLungNeural", "WanLung (HK, M)", "azure-tts"), INSTANCE.tts("zh-HK-HiuGaaiNeural", "HiuGaai (HK, F)", "azure-tts"), INSTANCE.tts("zh-TW-HsiaoChenNeural", "HsiaoChen (TW, F)", "azure-tts"), INSTANCE.tts("zh-TW-YunJheNeural", "YunJhe (TW, M)", "azure-tts"), INSTANCE.tts("zh-TW-HsiaoYuNeural", "HsiaoYu (TW, F)", "azure-tts"), INSTANCE.tts("en-US-JennyNeural", "Jenny (EN, F)", "azure-tts"), INSTANCE.tts("en-US-GuyNeural", "Guy (EN, M)", "azure-tts"), INSTANCE.tts("en-US-AriaNeural", "Aria (EN, F)", "azure-tts"), INSTANCE.tts("en-US-DavisNeural", "Davis (EN, M)", "azure-tts"), INSTANCE.tts("en-US-AvaNeural", "Ava (EN, F)", "azure-tts"), INSTANCE.tts("en-US-AndrewNeural", "Andrew (EN, M)", "azure-tts"), INSTANCE.tts("en-US-EmmaNeural", "Emma (EN, F)", "azure-tts"), INSTANCE.tts("en-US-BrianNeural", "Brian (EN, M)", "azure-tts"), INSTANCE.tts("ja-JP-NanamiNeural", "Nanami (JA, F)", "azure-tts"), INSTANCE.tts("ja-JP-KeitaNeural", "Keita (JA, M)", "azure-tts"), INSTANCE.tts("ja-JP-AoiNeural", "Aoi (JA, F)", "azure-tts"), INSTANCE.tts("ja-JP-DaichiNeural", "Daichi (JA, M)", "azure-tts"), INSTANCE.tts("ja-JP-ShioriNeural", "Shiori (JA, F)", "azure-tts"), INSTANCE.tts("ko-KR-SunHiNeural", "SunHi (KO, F)", "azure-tts"), INSTANCE.tts("ko-KR-InJoonNeural", "InJoon (KO, M)", "azure-tts")}), "Enter the Azure Speech Services subscription key. Set the base URL to your region, e.g. https://eastasia.tts.speech.microsoft.com"), new VoiceProviderTemplate("minimax", "MiniMax", ProviderType.anthropic, "https://api.minimax.io", z, Capability.TTS, CollectionsKt.listOf("minimax"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.tts("speech-2.8-hd", "MiniMax Speech 2.8 HD", "minimax"), INSTANCE.tts("speech-2.8-turbo", "MiniMax Speech 2.8 Turbo", "minimax")}), str, i, defaultConstructorMarker), new VoiceProviderTemplate("alibaba", "Alibaba Bailian", ProviderType.openAI, "https://dashscope.aliyuncs.com/compatible-mode", true, Capability.BOTH, CollectionsKt.listOf("dashscope"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.asr(CloudAsrProtocols.BAILIAN_ASR_MODEL, "Qwen3 ASR Flash", "alibaba"), INSTANCE.tts("cosyvoice-v2", "CosyVoice v2", "alibaba")}), null, 256, null), new VoiceProviderTemplate("doubao", "Doubao (Volcano)", ProviderType.openAI, "https://openspeech.bytedance.com", false, Capability.BOTH, CollectionsKt.listOf((Object[]) new String[]{"openspeech.bytedance", "volcano"}), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.asr("bigmodel", "Doubao ASR (bigmodel)", "doubao"), INSTANCE.tts("zh_female_cancan_uranus_bigtts", "灿灿 (通用, 女)", "doubao"), INSTANCE.tts("zh_female_vv_uranus_bigtts", "Vivi (表现力, 女)", "doubao"), INSTANCE.tts("zh_male_liufei_uranus_bigtts", "刘飞 (通用, 男)", "doubao"), INSTANCE.tts("zh_male_m191_uranus_bigtts", "云舟 (清爽, 男)", "doubao"), INSTANCE.tts("zh_female_shuangkuaisisi_moon_bigtts", "爽快思思 (爽朗, 女)", "doubao"), INSTANCE.tts("zh_female_sajiaonvyou_moon_bigtts", "撒娇女友 (撒娇, 女)", "doubao"), INSTANCE.tts("zh_female_gaolengyujie_moon_bigtts", "高冷御姐 (御姐, 女)", "doubao"), INSTANCE.tts("multi_female_shuangkuaisisi_moon_bigtts", "爽快思思 (多语, 女)", "doubao")}), "Enter the API Key from the Volcano Engine new console."), new VoiceProviderTemplate("xunfei", "iFlytek (Xunfei)", ProviderType.openAI, "https://iat-api.xfyun.cn", false, Capability.BOTH, CollectionsKt.listOf("xfyun"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.asr("iat", "iFlytek IAT (ASR)", "xunfei"), INSTANCE.tts("xiaoyan", "讯飞·晓燕 (TTS, 中文女)", "xunfei"), INSTANCE.tts("aisjiuxu", "讯飞·许久 (TTS, 中文男)", "xunfei")}), "iFlytek needs App ID and API Secret — enter them as \"appId;apiKey;apiSecret\" in the API Key field."), new VoiceProviderTemplate("mimo", "Xiaomi MiMo", ProviderType.openAI, "https://api.xiaomimimo.com", true, Capability.BOTH, CollectionsKt.listOf("xiaomimimo"), CollectionsKt.listOf((Object[]) new LLMModel[]{INSTANCE.asr("mimo-v2.5-asr", "MiMo ASR v2.5", "mimo"), INSTANCE.tts("mimo_default", "MiMo 默认 (Auto)", "mimo"), INSTANCE.tts("冰糖", "冰糖 (中文, 女)", "mimo"), INSTANCE.tts("茉莉", "茉莉 (中文, 女)", "mimo"), INSTANCE.tts("苏打", "苏打 (中文, 男)", "mimo"), INSTANCE.tts("白桦", "白桦 (中文, 男)", "mimo"), INSTANCE.tts("Mia", "Mia (EN, F)", "mimo"), INSTANCE.tts("Chloe", "Chloe (EN, F)", "mimo"), INSTANCE.tts("Milo", "Milo (EN, M)", "mimo"), INSTANCE.tts("Dean", "Dean (EN, M)", "mimo")}), null, 256, null)});
    }
}
