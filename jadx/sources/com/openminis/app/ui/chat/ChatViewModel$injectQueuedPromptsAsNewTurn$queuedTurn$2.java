package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
/* synthetic */ class ChatViewModel$injectQueuedPromptsAsNewTurn$queuedTurn$2 extends FunctionReferenceImpl implements Function1<String, String> {
    ChatViewModel$injectQueuedPromptsAsNewTurn$queuedTurn$2(Object obj) {
        super(1, obj, ChatViewModel.class, "visionPlaceholderFor", "visionPlaceholderFor(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final String invoke(String p0) {
        return ((ChatViewModel) this.receiver).visionPlaceholderFor(p0);
    }
}
