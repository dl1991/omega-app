package com.openminis.app.data.model;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceModality.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/model/VoiceModality;", "", "<init>", "()V", "asrInferencePatterns", "", "", "ttsInferencePatterns", "inferDedicatedVoiceModality", "Lkotlin/Pair;", "id", "displayName", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModality {
    public static final VoiceModality INSTANCE = new VoiceModality();
    private static final List<String> asrInferencePatterns = CollectionsKt.listOf((Object[]) new String[]{"-asr", "asr-", "_asr", "asr_", "whisper", "transcrib", "speech-to-text", "speech2text", "stt-", "-stt", "_stt", "stt_", "voice-input", "voice_input", "paraformer", "sensevoice", "fun-asr", "qwen-asr"});
    private static final List<String> ttsInferencePatterns = CollectionsKt.listOf((Object[]) new String[]{VoiceRole.TTS, "-tts", "_tts", "text-to-speech", "text2speech", "audio-gen", "audio-generation", "seed-tts", "voice-output", "voice_output"});
    public static final int $stable = 8;

    private VoiceModality() {
    }

    public final Pair<List<String>, List<String>> inferDedicatedVoiceModality(String id, String displayName) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        String hay = (id + StringUtils.SPACE + displayName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        Iterable $this$any$iv = asrInferencePatterns;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return TuplesKt.to(CollectionsKt.listOf("audio"), CollectionsKt.listOf("text"));
        }
        Iterable $this$any$iv2 = ttsInferencePatterns;
        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
            z2 = false;
        } else {
            for (Object element$iv2 : $this$any$iv2) {
                String it3 = (String) element$iv2;
                if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it3, false, 2, (Object) null)) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        if (z2) {
            return TuplesKt.to(CollectionsKt.listOf("text"), CollectionsKt.listOf("audio"));
        }
        return null;
    }
}
