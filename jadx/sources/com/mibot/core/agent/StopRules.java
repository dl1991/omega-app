package com.mibot.core.agent;

import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.model.ModelError;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.Outcome;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StopRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/agent/StopRules;", "", "<init>", "()V", "afterAction", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/tool/Outcome;", "stop", "Lcom/mibot/core/guard/GuardVerdict;", "afterFinalTurn", "maxSteps", "", "stepLimit", "Lcom/mibot/core/agent/TaskState$Failed;", "closeoutFailed", HelperHandoff.KEY_REASON, "Lcom/mibot/core/agent/Closeout;", "noAnswer", "toolCallAsText", "modelFailed", "e", "", "guard", "v", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopRules {
    public static final StopRules INSTANCE = new StopRules();

    /* JADX INFO: compiled from: StopRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Closeout.values().length];
            try {
                iArr[Closeout.StepLimit.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Closeout.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Closeout.NoNewData.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private StopRules() {
    }

    public final TaskState afterAction(Outcome outcome, GuardVerdict stop) {
        if (outcome instanceof Outcome.Failure) {
            return new TaskState.Failed(((Outcome.Failure) outcome).getMessage(), FailKind.GaveUp);
        }
        return stop != null ? guard(stop) : null;
    }

    public final TaskState afterFinalTurn(Outcome outcome, int maxSteps) {
        return outcome instanceof Outcome.Failure ? new TaskState.Failed(((Outcome.Failure) outcome).getMessage(), FailKind.GaveUp) : stepLimit(maxSteps);
    }

    public final TaskState.Failed stepLimit(int maxSteps) {
        return new TaskState.Failed("已达到 " + maxSteps + " 步上限,任务没有完成。", FailKind.StepLimit);
    }

    public final TaskState.Failed closeoutFailed(Closeout reason, int maxSteps) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                return stepLimit(maxSteps);
            case 2:
                return new TaskState.Failed("任务进度已经完成,但模型没有给出结果。", FailKind.Model);
            case 3:
                return new TaskState.Failed("连续 3 次没有读到新数据,任务已停止。", FailKind.Guard);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final TaskState.Failed noAnswer() {
        return new TaskState.Failed("模型停止了操作,没有给出回答。", FailKind.Model);
    }

    public final TaskState.Failed toolCallAsText() {
        return new TaskState.Failed("模型的工具调用没有被服务端识别,原样作为文字返回了,没能执行。", FailKind.Model);
    }

    public final TaskState.Failed modelFailed(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ModelError) {
            return new TaskState.Failed(StopRulesKt.userReason((ModelError) e), FailKind.Model);
        }
        String message = e.getMessage();
        if (message == null) {
            message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
        }
        return new TaskState.Failed("模型调用异常:" + message, FailKind.Model);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final com.mibot.core.agent.TaskState.Failed guard(com.mibot.core.guard.GuardVerdict r7) {
        /*
            r6 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlinx.serialization.json.JsonObject r0 = r7.getEvidence()
            java.lang.String r1 = "treeBlind"
            java.lang.Object r0 = r0.get(r1)
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            kotlinx.serialization.json.JsonPrimitive r1 = kotlinx.serialization.json.JsonElementKt.JsonPrimitive(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            java.lang.String r1 = r7.getCode()
            int r2 = r1.hashCode()
            switch(r2) {
                case -1344876821: goto L58;
                case -1113672787: goto L4c;
                case 854575374: goto L40;
                case 963417694: goto L34;
                case 1207493916: goto L28;
                default: goto L27;
            }
        L27:
            goto L69
        L28:
            java.lang.String r2 = "sandbox_loop"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L31
            goto L27
        L31:
            java.lang.String r1 = "同一条命令原样重复仍然失败"
            goto L6b
        L34:
            java.lang.String r2 = "too_many_failures"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3d
            goto L27
        L3d:
            java.lang.String r1 = "操作连续失败"
            goto L6b
        L40:
            java.lang.String r2 = "repeating_action"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L49
            goto L27
        L49:
            java.lang.String r1 = "同一个操作反复执行仍没有效果"
            goto L6b
        L4c:
            java.lang.String r2 = "read_loop"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L55
            goto L27
        L55:
            java.lang.String r1 = "页面没有变化,反复读也读不出要找的内容"
            goto L6b
        L58:
            java.lang.String r2 = "no_progress"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L61
            goto L27
        L61:
            if (r0 == 0) goto L66
            java.lang.String r1 = "控件树读不到操作位置,连续操作后画面仍无可见变化,无法确认操作是否生效,已停止重试"
            goto L6b
        L66:
            java.lang.String r1 = "操作多次后画面一直没有变化"
            goto L6b
        L69:
            java.lang.String r1 = "触发了操作保护"
        L6b:
            com.mibot.core.agent.TaskState$Failed r2 = new com.mibot.core.agent.TaskState$Failed
            java.lang.String r3 = r7.getCode()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "已安全停止("
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = "):"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r4 = "。"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.mibot.core.agent.FailKind r4 = com.mibot.core.agent.FailKind.Guard
            r2.<init>(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.StopRules.guard(com.mibot.core.guard.GuardVerdict):com.mibot.core.agent.TaskState$Failed");
    }
}
