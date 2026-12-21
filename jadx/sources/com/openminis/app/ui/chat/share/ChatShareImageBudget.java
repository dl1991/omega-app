package com.openminis.app.ui.chat.share;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareImageBudget;", "", "<init>", "()V", "MAX_PIXELS", "", "MAX_PIXEL_HEIGHT", "PREFERRED_SCALE", "scale", "width", "height", "preferred", "(FFF)Ljava/lang/Float;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareImageBudget {
    public static final int $stable = 0;
    public static final ChatShareImageBudget INSTANCE = new ChatShareImageBudget();
    public static final float MAX_PIXELS = 6.0E7f;
    public static final float MAX_PIXEL_HEIGHT = 50000.0f;
    public static final float PREFERRED_SCALE = 3.0f;

    private ChatShareImageBudget() {
    }

    public static /* synthetic */ Float scale$default(ChatShareImageBudget chatShareImageBudget, float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f3 = 3.0f;
        }
        return chatShareImageBudget.scale(f, f2, f3);
    }

    public final Float scale(float width, float height, float preferred) {
        if (width <= 0.0f || height <= 0.0f) {
            return Float.valueOf(preferred);
        }
        float fit = Math.min((float) Math.sqrt(6.0E7f / (width * height)), 50000.0f / height);
        if (fit >= preferred) {
            return Float.valueOf(preferred);
        }
        float floored = ((float) Math.floor(fit * 4.0f)) / 4.0f;
        if (floored >= 1.0f) {
            return Float.valueOf(floored);
        }
        return null;
    }
}
