package com.mibot.core.mcp;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.RunEventBus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/mcp/McpTaskLink;", "", "id", "Lcom/mibot/core/run/RunId;", "events", "Lcom/mibot/core/run/RunEventBus;", "cancel", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/run/RunEventBus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-EeC5-jE", "()Ljava/lang/String;", "Ljava/lang/String;", "getEvents", "()Lcom/mibot/core/run/RunEventBus;", "getCancel", "()Lkotlin/jvm/functions/Function0;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpTaskLink {
    private final Function0<Unit> cancel;
    private final RunEventBus events;
    private final String id;

    public /* synthetic */ McpTaskLink(String str, RunEventBus runEventBus, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, runEventBus, function0);
    }

    private McpTaskLink(String id, RunEventBus events, Function0<Unit> cancel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        this.id = id;
        this.events = events;
        this.cancel = cancel;
    }

    public /* synthetic */ McpTaskLink(String str, RunEventBus runEventBus, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, runEventBus, (i & 4) != 0 ? new Function0() { // from class: com.mibot.core.mcp.McpTaskLink$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, null);
    }

    public final Function0<Unit> getCancel() {
        return this.cancel;
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: getId-EeC5-jE, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }
}
