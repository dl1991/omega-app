package com.omegabot.ui;

import com.openminis.app.ui.settings.SubAgentsScreenKt;
import java.util.Collection;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u0012\u0010\u0019\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001b\u001a\u00020\u0017J\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u001e\u001a\u00020\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000b¨\u0006!"}, d2 = {"Lcom/omegabot/ui/OmegaHomeChat;", "", "<init>", "()V", "draft", "", "_sessionId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sessionId", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionId", "()Lkotlinx/coroutines/flow/StateFlow;", "_realId", "realId", "getRealId", "_prefill", "prefill", "getPrefill", "_inChat", "", "inChat", "getInChat", AbstractCircuitBreaker.PROPERTY_NAME, "", "id", "newChat", "prefillText", "showHome", "onCurrent", "consumePrefill", "onDeleted", "ids", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaHomeChat {
    public static final OmegaHomeChat INSTANCE = new OmegaHomeChat();
    private static final MutableStateFlow<String> _sessionId = StateFlowKt.MutableStateFlow(INSTANCE.draft());
    private static final StateFlow<String> sessionId = FlowKt.asStateFlow(_sessionId);
    private static final MutableStateFlow<String> _realId = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> realId = FlowKt.asStateFlow(_realId);
    private static final MutableStateFlow<String> _prefill = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> prefill = FlowKt.asStateFlow(_prefill);
    private static final MutableStateFlow<Boolean> _inChat = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> inChat = FlowKt.asStateFlow(_inChat);
    public static final int $stable = 8;

    private OmegaHomeChat() {
    }

    private final String draft() {
        return SubAgentsScreenKt.DRAFT_AGENT_ID + UUID.randomUUID();
    }

    public final StateFlow<String> getSessionId() {
        return sessionId;
    }

    public final StateFlow<String> getRealId() {
        return realId;
    }

    public final StateFlow<String> getPrefill() {
        return prefill;
    }

    public final StateFlow<Boolean> getInChat() {
        return inChat;
    }

    public final void open(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        _sessionId.setValue(id);
        _realId.setValue(id);
        _inChat.setValue(true);
    }

    public static /* synthetic */ void newChat$default(OmegaHomeChat omegaHomeChat, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        omegaHomeChat.newChat(str);
    }

    public final void newChat(String prefillText) {
        _sessionId.setValue(draft());
        _realId.setValue(null);
        _prefill.setValue(prefillText);
        _inChat.setValue(true);
    }

    public final void showHome() {
        _inChat.setValue(false);
        _sessionId.setValue(draft());
        _realId.setValue(null);
    }

    public final void onCurrent(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (StringsKt.startsWith$default(id, SubAgentsScreenKt.DRAFT_AGENT_ID, false, 2, (Object) null) || Intrinsics.areEqual(_realId.getValue(), id)) {
            return;
        }
        _realId.setValue(id);
    }

    public final String consumePrefill() {
        String value = _prefill.getValue();
        _prefill.setValue(null);
        return value;
    }

    public final void onDeleted(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (CollectionsKt.contains(ids, _realId.getValue()) || ids.contains(_sessionId.getValue())) {
            newChat$default(this, null, 1, null);
        }
    }
}
