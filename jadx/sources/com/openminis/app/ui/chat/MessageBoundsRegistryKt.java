package com.openminis.app.ui.chat;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: MessageBoundsRegistry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LocalMessageBoundsRegistry", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/MessageBoundsRegistry;", "getLocalMessageBoundsRegistry", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MessageBoundsRegistryKt {
    private static final ProvidableCompositionLocal<MessageBoundsRegistry> LocalMessageBoundsRegistry = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.chat.MessageBoundsRegistryKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MessageBoundsRegistryKt.LocalMessageBoundsRegistry$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageBoundsRegistry LocalMessageBoundsRegistry$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<MessageBoundsRegistry> getLocalMessageBoundsRegistry() {
        return LocalMessageBoundsRegistry;
    }
}
