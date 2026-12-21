package com.mibot.core.action;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: FollowUp.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/action/FollowUp;", "", "resolve", "Lcom/mibot/core/tool/ToolExecution;", "exec", "(Lcom/mibot/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "Lcom/mibot/core/action/Presented;", "verdicts", "", "Lcom/mibot/core/guard/GuardVerdict;", "(Lcom/mibot/core/tool/ToolExecution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refused", "", "content", "Lkotlinx/serialization/json/JsonObject;", "approve", "request", "Lcom/mibot/core/gate/ConfirmationRequest;", "(Lcom/mibot/core/gate/ConfirmationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FollowUp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    Object approve(ConfirmationRequest confirmationRequest, Continuation<? super ToolExecution> continuation);

    Object present(ToolExecution toolExecution, List<GuardVerdict> list, Continuation<? super Presented> continuation);

    void refused(JsonObject content);

    Object resolve(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation);

    /* JADX INFO: compiled from: FollowUp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object resolve(FollowUp $this, ToolExecution exec, Continuation<? super ToolExecution> continuation) {
            return exec;
        }

        public static Object present(FollowUp $this, ToolExecution exec, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
            return new Presented(exec, exec.getContent());
        }

        public static void refused(FollowUp $this, JsonObject content) {
            Intrinsics.checkNotNullParameter(content, "content");
        }

        public static Object approve(FollowUp $this, ConfirmationRequest request, Continuation<? super ToolExecution> continuation) {
            return null;
        }
    }

    /* JADX INFO: compiled from: FollowUp.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/action/FollowUp$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/mibot/core/action/FollowUp;", "getNONE", "()Lcom/mibot/core/action/FollowUp;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final FollowUp NONE = new FollowUp() { // from class: com.mibot.core.action.FollowUp$Companion$NONE$1
            @Override // com.mibot.core.action.FollowUp
            public Object approve(ConfirmationRequest request, Continuation<? super ToolExecution> continuation) {
                return FollowUp.DefaultImpls.approve(this, request, continuation);
            }

            @Override // com.mibot.core.action.FollowUp
            public Object present(ToolExecution exec, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
                return FollowUp.DefaultImpls.present(this, exec, list, continuation);
            }

            @Override // com.mibot.core.action.FollowUp
            public void refused(JsonObject content) {
                FollowUp.DefaultImpls.refused(this, content);
            }

            @Override // com.mibot.core.action.FollowUp
            public Object resolve(ToolExecution exec, Continuation<? super ToolExecution> continuation) {
                return FollowUp.DefaultImpls.resolve(this, exec, continuation);
            }
        };

        private Companion() {
        }

        public final FollowUp getNONE() {
            return NONE;
        }
    }
}
