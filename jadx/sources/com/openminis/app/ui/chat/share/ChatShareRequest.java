package com.openminis.app.ui.chat.share;

import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001Bo\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012*\u0010\f\u001a&\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R7\u0010\f\u001a&\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareRequest;", "", "cells", "", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", "initialSelection", "", "", ChatSearchUnits.TITLE, "modelName", "loadDate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "getCells", "()Ljava/util/List;", "getMessages", "getInitialSelection", "()Ljava/util/Set;", "getTitle", "()Ljava/lang/String;", "getModelName", "getLoadDate", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareRequest {
    public static final int $stable = 8;
    private final List<ChatShareCell> cells;
    private final Set<String> initialSelection;
    private final Function2<List<ChatMessage>, Continuation<? super Long>, Object> loadDate;
    private final List<ChatMessage> messages;
    private final String modelName;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatShareRequest(List<ChatShareCell> cells, List<ChatMessage> messages, Set<String> initialSelection, String title, String modelName, Function2<? super List<ChatMessage>, ? super Continuation<? super Long>, ? extends Object> loadDate) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(initialSelection, "initialSelection");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(loadDate, "loadDate");
        this.cells = cells;
        this.messages = messages;
        this.initialSelection = initialSelection;
        this.title = title;
        this.modelName = modelName;
        this.loadDate = loadDate;
    }

    public final List<ChatShareCell> getCells() {
        return this.cells;
    }

    public final List<ChatMessage> getMessages() {
        return this.messages;
    }

    public final Set<String> getInitialSelection() {
        return this.initialSelection;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final Function2<List<ChatMessage>, Continuation<? super Long>, Object> getLoadDate() {
        return this.loadDate;
    }
}
