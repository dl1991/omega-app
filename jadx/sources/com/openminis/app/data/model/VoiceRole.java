package com.openminis.app.data.model;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: VoiceModality.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/model/VoiceRole;", "", "<init>", "()V", "TTS", "", "STT", AppKnowledgeDrafter.NOTHING, "OPENROUTER_CHAT_AUDIO_MODELS", "", "getOPENROUTER_CHAT_AUDIO_MODELS", "()Ljava/util/Set;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceRole {
    public static final String NONE = "none";
    public static final String STT = "stt";
    public static final String TTS = "tts";
    public static final VoiceRole INSTANCE = new VoiceRole();
    private static final Set<String> OPENROUTER_CHAT_AUDIO_MODELS = SetsKt.setOf((Object[]) new String[]{"openai/gpt-audio", "openai/gpt-audio-mini"});
    public static final int $stable = 8;

    private VoiceRole() {
    }

    public final Set<String> getOPENROUTER_CHAT_AUDIO_MODELS() {
        return OPENROUTER_CHAT_AUDIO_MODELS;
    }
}
