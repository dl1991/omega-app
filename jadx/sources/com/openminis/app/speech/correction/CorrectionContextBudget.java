package com.openminis.app.speech.correction;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCorrectionConfig.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionContextBudget;", "", "<init>", "()V", "MESSAGE_CONTEXT_TOTAL", "", "RARE_DIGEST", "MESSAGE_EXCERPTS", "PER_MESSAGE_EXCERPT", "GROUNDING_EXCERPT", "CONFUSION_BLOCK", "VOCAB_BLOCK", "MAX_MESSAGES_SCANNED", "PER_MESSAGE_SCAN_CAP", "SCREEN_VIEWPORT", "SCREEN_LATEST_REPLY", "SCREEN_EXTENSION_SCREENS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CorrectionContextBudget {
    public static final int $stable = 0;
    public static final int CONFUSION_BLOCK = 800;
    public static final int GROUNDING_EXCERPT = 500;
    public static final CorrectionContextBudget INSTANCE = new CorrectionContextBudget();
    public static final int MAX_MESSAGES_SCANNED = 12;
    public static final int MESSAGE_CONTEXT_TOTAL = 5000;
    public static final int MESSAGE_EXCERPTS = 4800;
    public static final int PER_MESSAGE_EXCERPT = 600;
    public static final int PER_MESSAGE_SCAN_CAP = 2000;
    public static final int RARE_DIGEST = 200;
    public static final double SCREEN_EXTENSION_SCREENS = 0.5d;
    public static final int SCREEN_LATEST_REPLY = 2000;
    public static final int SCREEN_VIEWPORT = 2000;
    public static final int VOCAB_BLOCK = 400;

    private CorrectionContextBudget() {
    }
}
