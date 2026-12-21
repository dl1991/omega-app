package com.openminis.app.data.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemVoiceEntries.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u0010\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/model/SystemVoiceEntries;", "", "<init>", "()V", "asrOnline", "Lcom/openminis/app/data/model/ModelEntry;", "getAsrOnline", "()Lcom/openminis/app/data/model/ModelEntry;", "asrOffline", "getAsrOffline", VoiceRole.TTS, "getTts", "all", "", "getAll", "()Ljava/util/List;", "resolve", "memberId", "", "isSystemEntryId", "", "id", "syntheticInstance", "Lcom/openminis/app/data/model/ProviderInstance;", "label", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemVoiceEntries {
    public static final SystemVoiceEntries INSTANCE = new SystemVoiceEntries();
    private static final ModelEntry asrOnline = new ModelEntry(SystemVoiceIds.BUILTIN_PROVIDER_ID, new LLMModel(SystemVoiceIds.SYSTEM_ASR_ONLINE, "System Recognition (Online)", "system", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf("audio"), (List) null, (String) null, (List) null, 15352, (DefaultConstructorMarker) null), (ModelOverrides) null, false, true, "__builtin_system_speech__/system-asr-online", (Long) null, (Long) null, 204, (DefaultConstructorMarker) null);
    private static final ModelEntry asrOffline = new ModelEntry(SystemVoiceIds.BUILTIN_PROVIDER_ID, new LLMModel(SystemVoiceIds.SYSTEM_ASR_OFFLINE, "System Recognition (Offline)", "system", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf("audio"), (List) null, (String) null, (List) null, 15352, (DefaultConstructorMarker) null), (ModelOverrides) null, false, true, "__builtin_system_speech__/system-asr-offline", (Long) null, (Long) null, 204, (DefaultConstructorMarker) null);
    private static final ModelEntry tts = new ModelEntry(SystemVoiceIds.BUILTIN_PROVIDER_ID, new LLMModel(SystemVoiceIds.SYSTEM_TTS, "System Voice (Auto)", "system", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, CollectionsKt.listOf("audio"), (String) null, (List) null, 14328, (DefaultConstructorMarker) null), (ModelOverrides) null, false, true, "__builtin_system_speech__/system-tts", (Long) null, (Long) null, 204, (DefaultConstructorMarker) null);
    private static final List<ModelEntry> all = CollectionsKt.listOf((Object[]) new ModelEntry[]{asrOnline, asrOffline, tts});
    public static final int $stable = 8;

    private SystemVoiceEntries() {
    }

    public final ModelEntry getAsrOnline() {
        return asrOnline;
    }

    public final ModelEntry getAsrOffline() {
        return asrOffline;
    }

    public final ModelEntry getTts() {
        return tts;
    }

    public final List<ModelEntry> getAll() {
        return all;
    }

    public final ModelEntry resolve(String memberId) {
        Object next;
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            next = it.next();
            ModelEntry it2 = (ModelEntry) next;
            if (Intrinsics.areEqual(it2.getId(), memberId)) {
                return (ModelEntry) next;
            }
        }
        next = null;
        return (ModelEntry) next;
    }

    public final boolean isSystemEntryId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return StringsKt.startsWith$default(id, SystemVoiceIds.BUILTIN_PROVIDER_ID, false, 2, (Object) null);
    }

    public static /* synthetic */ ProviderInstance syntheticInstance$default(SystemVoiceEntries systemVoiceEntries, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "System";
        }
        return systemVoiceEntries.syntheticInstance(str);
    }

    public final ProviderInstance syntheticInstance(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ProviderInstance(SystemVoiceIds.BUILTIN_PROVIDER_ID, label, ProviderType.openAI, ProviderCredential.apiKey, true, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8160, (DefaultConstructorMarker) null);
    }
}
