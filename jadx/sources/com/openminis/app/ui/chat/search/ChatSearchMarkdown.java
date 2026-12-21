package com.openminis.app.ui.chat.search;

import androidx.compose.ui.text.AnnotatedString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchMarkdown.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchMarkdown;", "", "<init>", "()V", "INLINE_CONTENT_TAG", "", "searchable", "text", "Landroidx/compose/ui/text/AnnotatedString;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchMarkdown {
    public static final int $stable = 0;
    private static final String INLINE_CONTENT_TAG = "androidx.compose.foundation.text.inlineContent";
    public static final ChatSearchMarkdown INSTANCE = new ChatSearchMarkdown();

    private ChatSearchMarkdown() {
    }

    public final String searchable(AnnotatedString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<AnnotatedString.Range<String>> stringAnnotations = text.getStringAnnotations("androidx.compose.foundation.text.inlineContent", 0, text.length());
        if (stringAnnotations.isEmpty()) {
            return text.getText();
        }
        char[] chars = text.getText().toCharArray();
        Intrinsics.checkNotNullExpressionValue(chars, "toCharArray(...)");
        for (AnnotatedString.Range<String> range : stringAnnotations) {
            int iMin = Math.min(range.getEnd(), chars.length);
            for (int i = range.getStart(); i < iMin; i++) {
                chars[i] = 65532;
            }
        }
        return new String(chars);
    }
}
