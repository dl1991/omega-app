package com.mibot.core.uistate.tools;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenSession;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadTools.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/uistate/tools/ListElements;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListElements extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListElements(ScreenFamily f) {
        super(f, "list_elements");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.ListElements;
        this.label = "读取界面元素";
        this.risk = Risk.Read;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.ListElements$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ListElements.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.mibot.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool, com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(ListElements this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), null, null, 12, null);
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.mibot.core.tool.AgentTool
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenSession.observe$default(ScreenContextKt.getSession(ctx), false, false, false, continuation, 2, null);
    }
}
