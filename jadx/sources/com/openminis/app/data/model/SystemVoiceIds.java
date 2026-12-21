package com.openminis.app.data.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceModality.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/model/SystemVoiceIds;", "", "<init>", "()V", "BUILTIN_PROVIDER_ID", "", "SYSTEM_ASR_ONLINE", "SYSTEM_ASR_OFFLINE", "SYSTEM_TTS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemVoiceIds {
    public static final int $stable = 0;
    public static final String BUILTIN_PROVIDER_ID = "__builtin_system_speech__";
    public static final SystemVoiceIds INSTANCE = new SystemVoiceIds();
    public static final String SYSTEM_ASR_OFFLINE = "system-asr-offline";
    public static final String SYSTEM_ASR_ONLINE = "system-asr-online";
    public static final String SYSTEM_TTS = "system-tts";

    private SystemVoiceIds() {
    }
}
