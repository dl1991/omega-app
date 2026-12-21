package com.openminis.app.speech.correction;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCorrectionConfig.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionConfig;", "", "<init>", "()V", "MIN_CONFUSION_CONFIDENCE", "", "MAX_CANDIDATES", "", "RETRIEVAL_BUDGET_MS", "", "CORRECTION_BUDGET_MS", "MAX_CHAR_CHANGE_RATIO", "VOCAB_MIN_FREQUENCY", "VOCAB_MIN_DISTINCT_DAYS", "VOCAB_MIN_SCORE", "VOCAB_BACKGROUND_RANK_THRESHOLD", "CACHE_TTL_MS", "CACHE_LIMIT", "PHONETIC_SIMILARITY_THRESHOLD", "MAX_LENGTH_RATIO", "getMAX_LENGTH_RATIO$annotations", "CONTEXT_SAMPLE_CHARS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrectionConfig {
    public static final int $stable = 0;
    public static final int CACHE_LIMIT = 200;
    public static final long CACHE_TTL_MS = 300000;
    public static final int CONTEXT_SAMPLE_CHARS = 50;
    public static final long CORRECTION_BUDGET_MS = 15000;
    public static final VoiceCorrectionConfig INSTANCE = new VoiceCorrectionConfig();
    public static final int MAX_CANDIDATES = 20;
    public static final double MAX_CHAR_CHANGE_RATIO = 0.5d;
    public static final double MAX_LENGTH_RATIO = 2.0d;
    public static final double MIN_CONFUSION_CONFIDENCE = 0.3d;
    public static final double PHONETIC_SIMILARITY_THRESHOLD = 0.6d;
    public static final long RETRIEVAL_BUDGET_MS = 80;
    public static final int VOCAB_BACKGROUND_RANK_THRESHOLD = 3000;
    public static final int VOCAB_MIN_DISTINCT_DAYS = 2;
    public static final int VOCAB_MIN_FREQUENCY = 3;
    public static final int VOCAB_MIN_SCORE = 2;

    @Deprecated(message = "Superseded by CorrectionAdmission.Config.MAX_EDIT_LOCALITY")
    public static /* synthetic */ void getMAX_LENGTH_RATIO$annotations() {
    }

    private VoiceCorrectionConfig() {
    }
}
