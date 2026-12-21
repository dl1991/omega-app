package com.mibot.i18n;

import kotlin.Metadata;

/* JADX INFO: compiled from: UiText.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/mibot/i18n/UiText;", "", "<init>", "()V", "source", "Lcom/mibot/i18n/UiTexts;", "getSource", "()Lcom/mibot/i18n/UiTexts;", "setSource", "(Lcom/mibot/i18n/UiTexts;)V", "require", "require$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiText {
    private static volatile UiTexts source;
    public static final UiText INSTANCE = new UiText();
    public static final int $stable = 8;

    private UiText() {
    }

    public final UiTexts getSource() {
        return source;
    }

    public final void setSource(UiTexts uiTexts) {
        source = uiTexts;
    }

    public final UiTexts require$app_githubDebug() {
        UiTexts uiTexts = source;
        if (uiTexts != null) {
            return uiTexts;
        }
        throw new IllegalStateException("UiText.source is not installed".toString());
    }
}
