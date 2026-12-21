package com.openminis.app.ui.chat;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ToggleAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"LocalChatToggleAnchor", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/ChatToggleAnchor;", "getLocalChatToggleAnchor", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "BUSY_TAIL_MS", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToggleAnchorKt {
    private static final long BUSY_TAIL_MS = 450;
    private static final ProvidableCompositionLocal<ChatToggleAnchor> LocalChatToggleAnchor = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.chat.ToggleAnchorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ToggleAnchorKt.LocalChatToggleAnchor$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatToggleAnchor LocalChatToggleAnchor$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<ChatToggleAnchor> getLocalChatToggleAnchor() {
        return LocalChatToggleAnchor;
    }
}
