package com.openminis.app.ui.chat.share;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatShareDebug.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge;", "", "<init>", "()V", "events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Event;", "getEvents", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "onScreen", "", "", "getOnScreen", "()Ljava/util/Set;", "Event", "OpenPicker", "Render", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareDebugBridge {
    public static final int $stable;
    public static final ChatShareDebugBridge INSTANCE = new ChatShareDebugBridge();
    private static final MutableSharedFlow<Event> events = SharedFlowKt.MutableSharedFlow$default(0, 8, null, 5, null);
    private static final Set<String> onScreen;

    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Event;", "", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$OpenPicker;", "Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Render;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;
        private final String sessionId;

        public /* synthetic */ Event(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private Event(String sessionId) {
            this.sessionId = sessionId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    private ChatShareDebugBridge() {
    }

    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$OpenPicker;", "Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Event;", "sessionId", "", "messageId", "reply", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/CompletableDeferred;)V", "getMessageId", "()Ljava/lang/String;", "getReply", "()Lkotlinx/coroutines/CompletableDeferred;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OpenPicker extends Event {
        public static final int $stable = 8;
        private final String messageId;
        private final CompletableDeferred<String> reply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenPicker(String sessionId, String messageId, CompletableDeferred<String> reply) {
            super(sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.messageId = messageId;
            this.reply = reply;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final CompletableDeferred<String> getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Render;", "Lcom/openminis/app/ui/chat/share/ChatShareDebugBridge$Event;", "sessionId", "", "params", "Lorg/json/JSONObject;", "reply", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlinx/coroutines/CompletableDeferred;)V", "getParams", "()Lorg/json/JSONObject;", "getReply", "()Lkotlinx/coroutines/CompletableDeferred;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Render extends Event {
        public static final int $stable = 8;
        private final JSONObject params;
        private final CompletableDeferred<JSONObject> reply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Render(String sessionId, JSONObject params, CompletableDeferred<JSONObject> reply) {
            super(sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.params = params;
            this.reply = reply;
        }

        public final JSONObject getParams() {
            return this.params;
        }

        public final CompletableDeferred<JSONObject> getReply() {
            return this.reply;
        }
    }

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        onScreen = setSynchronizedSet;
        $stable = 8;
    }

    public final MutableSharedFlow<Event> getEvents() {
        return events;
    }

    public final Set<String> getOnScreen() {
        return onScreen;
    }
}
