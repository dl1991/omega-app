package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.tools.ToolExecutionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u009d\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182[\u0010\u0019\u001aW\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001b\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001b\u0012\b\b\b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001b\u0012\b\b\b\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0086@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/chat/ToolResultWrap;", "", "<init>", "()V", "part", "Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "content", "result", "Lcom/openminis/app/tools/ToolExecutionResult;", "historyMessage", "Lcom/openminis/app/data/model/LLMMessage;", "resultParts", "", "Lcom/openminis/app/data/model/AgentContentPart;", "dbMessageId", "persist", "parts", "durationsMs", "", "", "sessionId", "Lkotlin/Function0;", "append", "Lkotlin/Function4;", "Lkotlin/ParameterName;", InterfacesKt.DESCRIBED_ROLE, "partsJson", "Lkotlin/coroutines/Continuation;", "(Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolResultWrap {
    public static final int $stable = 0;
    public static final ToolResultWrap INSTANCE = new ToolResultWrap();

    private ToolResultWrap() {
    }

    public final AgentContentPart.ToolResult part(String id, String name, String content, ToolExecutionResult result) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(result, "result");
        return new AgentContentPart.ToolResult(id, name, content, !result.getSuccess(), result.getImageData(), result.getImageMimeType(), result.getImageLinuxPath());
    }

    public final LLMMessage historyMessage(List<? extends AgentContentPart> resultParts, String dbMessageId) {
        Intrinsics.checkNotNullParameter(resultParts, "resultParts");
        return new LLMMessage(LLMMessage.Role.USER, "", null, null, resultParts, dbMessageId, null, 76, null);
    }

    public final Object persist(List<? extends AgentContentPart> list, Map<String, Long> map, Function0<String> function0, Function4<? super String, ? super String, ? super String, ? super Continuation<? super String>, ? extends Object> function4, Continuation<? super String> continuation) {
        List<? extends AgentContentPart> $this$filterIsInstance$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof AgentContentPart.ToolResult) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List results = (List) destination$iv$iv;
        if (results.isEmpty()) {
            return null;
        }
        String partsJson = ChatPartsJson.INSTANCE.toolResultPartsJson(results, map);
        return function4.invoke(function0.invoke(), "user", partsJson, continuation);
    }
}
