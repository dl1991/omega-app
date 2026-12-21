package com.mibot.core.agent;

import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.userscreen.UserScreen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$loop$shots$3 extends FunctionReferenceImpl implements Function1<UserScreen, Unit> {
    AgentLoop$loop$shots$3(Object obj) {
        super(1, obj, ToolDispatcher.class, "noteUserScreen", "noteUserScreen(Lcom/mibot/core/userscreen/UserScreen;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UserScreen userScreen) {
        invoke2(userScreen);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UserScreen p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ToolDispatcher) this.receiver).noteUserScreen(p0);
    }
}
