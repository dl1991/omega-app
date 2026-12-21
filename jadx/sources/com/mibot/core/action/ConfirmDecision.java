package com.mibot.core.action;

import com.mibot.core.gate.ConfirmationGate;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.gate.Irreversible;
import com.mibot.core.gate.IrreversibleDetector;
import com.mibot.core.gate.Permit;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionTarget;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ConfirmDecision.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u00013BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\"\u0010%\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002JR\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020)2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010*\u001a\u0004\u0018\u00010\u00112\b\u0010+\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0011J'\u0010.\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00064"}, d2 = {"Lcom/mibot/core/action/ConfirmDecision;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "confirmations", "Lcom/mibot/core/gate/ConfirmationGate;", "approvals", "Lcom/mibot/core/action/ApprovalSettings;", "risks", "Lcom/mibot/core/action/RiskJudge;", "recorder", "Lcom/mibot/core/action/ActionRecorder;", "provenance", "Lcom/mibot/core/run/RunProvenance;", "autonomous", "", "selfPackage", "", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/gate/ConfirmationGate;Lcom/mibot/core/action/ApprovalSettings;Lcom/mibot/core/action/RiskJudge;Lcom/mibot/core/action/ActionRecorder;Lcom/mibot/core/run/RunProvenance;ZLjava/lang/String;)V", "value", "outwardSite", "getOutwardSite", "()Ljava/lang/String;", "judge", "Lcom/mibot/core/action/Decision;", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", "origin", "Lcom/mibot/core/action/Origin;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lcom/mibot/core/action/Origin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outward", "hit", "Lcom/mibot/core/gate/Irreversible;", "screen", "Lcom/mibot/core/uistate/ScreenSnapshot;", "ownApp", "approve", "checked", "risk", "Lcom/mibot/core/action/Risk;", "typing", "seen", "noteWrite", "", "unresolvedDetail", "readAgeMs", "", "freshRead", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/Long;Z)Ljava/lang/String;", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmDecision {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ApprovalSettings approvals;
    private final boolean autonomous;
    private final ConfirmationGate confirmations;
    private String outwardSite;
    private final RunProvenance provenance;
    private final ActionRecorder recorder;
    private final RiskJudge risks;
    private final String selfPackage;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.mibot.core.action.ConfirmDecision$judge$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ConfirmDecision", f = "ConfirmDecision.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {88}, m = "judge", n = {"this", "tool", "args", "origin", "policy", "target", "aim", "checked", "verb", "typing", "snap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfirmDecision.this.judge(null, null, null, (Continuation) this);
        }
    }

    public ConfirmDecision(ToolDispatcher tools, ConfirmationGate confirmations, ApprovalSettings approvals, RiskJudge risks, ActionRecorder recorder, RunProvenance provenance, boolean autonomous, String selfPackage) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(risks, "risks");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.tools = tools;
        this.confirmations = confirmations;
        this.approvals = approvals;
        this.risks = risks;
        this.recorder = recorder;
        this.provenance = provenance;
        this.autonomous = autonomous;
        this.selfPackage = selfPackage;
    }

    public /* synthetic */ ConfirmDecision(ToolDispatcher toolDispatcher, ConfirmationGate confirmationGate, ApprovalSettings approvalSettings, RiskJudge riskJudge, ActionRecorder actionRecorder, RunProvenance runProvenance, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, confirmationGate, (i & 4) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i & 8) != 0 ? ClassifiedRisk.INSTANCE : riskJudge, (i & 16) != 0 ? null : actionRecorder, (i & 32) != 0 ? new RunProvenance((RunOrigin) null, (Attendance) null, 3, (DefaultConstructorMarker) null) : runProvenance, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str);
    }

    public final String getOutwardSite() {
        return this.outwardSite;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object judge(String tool, JsonObject args, Origin origin, Continuation<? super Decision> continuation) {
        AnonymousClass1 anonymousClass1;
        Verb verb;
        String typing;
        Object objNow;
        final ScreenSnapshot snap;
        ActionTarget aim;
        OriginPolicy policy;
        String tool2;
        ConfirmDecision confirmDecision;
        String tool3;
        JsonObject checked;
        Origin origin2;
        JsonObject args2;
        GateTarget target;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.outwardSite = null;
                if (this.autonomous || this.approvals.autonomous()) {
                    GateTarget target2 = this.tools.gateTarget(tool);
                    if (IrreversibleDetector.INSTANCE.needsCheck(target2, args)) {
                        ActionTarget aim2 = ScreenContextKt.getInterfaces(this.tools).actionTarget(this.tools.declared$core(tool), args);
                        this.outwardSite = outward(IrreversibleDetector.classify$default(IrreversibleDetector.INSTANCE, target2, aim2.getArgs(), aim2.getAimed(), (ScreenSnapshot) null, 8, (Object) null), aim2.getAimed());
                    }
                    return Decision.Clear.INSTANCE;
                }
                OriginPolicy policy2 = origin.getPolicy();
                GateTarget target3 = this.tools.gateTarget(tool);
                ActionTarget aim3 = ScreenContextKt.getInterfaces(this.tools).actionTarget(this.tools.declared$core(tool), args);
                JsonObject checked2 = aim3.getArgs();
                if (ownApp(tool, args, aim3.getAimed())) {
                    return Decision.OwnApp.INSTANCE;
                }
                Risk declared = this.tools.approvalRisk(tool, checked2);
                if (declared != null) {
                    Decision decisionApprove = approve(tool, checked2, origin, null, declared, null, null, null);
                    return decisionApprove == null ? Decision.Clear.INSTANCE : decisionApprove;
                }
                if (this.confirmations == null && !policy2.getJudgeWithoutGate()) {
                    return Decision.Clear.INSTANCE;
                }
                verb = this.tools.verb(tool);
                if (verb == Verb.TypeText) {
                    Object obj = args.get("text");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    if (jsonPrimitive != null) {
                        typing = JsonElementKt.getContentOrNull(jsonPrimitive);
                    } else {
                        typing = null;
                    }
                } else {
                    typing = null;
                }
                if (!IrreversibleDetector.INSTANCE.needsCheck(target3, args)) {
                    return Decision.Clear.INSTANCE;
                }
                ScreenSnapshot snap2 = aim3.getAimed();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = tool;
                anonymousClass1.L$2 = args;
                anonymousClass1.L$3 = origin;
                anonymousClass1.L$4 = policy2;
                anonymousClass1.L$5 = target3;
                anonymousClass1.L$6 = aim3;
                anonymousClass1.L$7 = checked2;
                anonymousClass1.L$8 = verb;
                anonymousClass1.L$9 = typing;
                anonymousClass1.L$10 = snap2;
                anonymousClass1.label = 1;
                objNow = aim3.now(anonymousClass1);
                if (objNow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                snap = snap2;
                aim = aim3;
                policy = policy2;
                tool2 = tool;
                confirmDecision = this;
                tool3 = typing;
                checked = checked2;
                origin2 = origin;
                args2 = args;
                target = target3;
                break;
                break;
            case 1:
                snap = (ScreenSnapshot) anonymousClass1.L$10;
                String typing2 = (String) anonymousClass1.L$9;
                verb = (Verb) anonymousClass1.L$8;
                JsonObject checked3 = (JsonObject) anonymousClass1.L$7;
                ActionTarget aim4 = (ActionTarget) anonymousClass1.L$6;
                GateTarget target4 = (GateTarget) anonymousClass1.L$5;
                OriginPolicy policy3 = (OriginPolicy) anonymousClass1.L$4;
                Origin origin3 = (Origin) anonymousClass1.L$3;
                JsonObject args3 = (JsonObject) anonymousClass1.L$2;
                String tool4 = (String) anonymousClass1.L$1;
                ConfirmDecision confirmDecision2 = (ConfirmDecision) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objNow = $result;
                aim = aim4;
                policy = policy3;
                tool2 = tool4;
                confirmDecision = confirmDecision2;
                tool3 = typing2;
                checked = checked3;
                origin2 = origin3;
                args2 = args3;
                target = target4;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final ScreenSnapshot fresh = (ScreenSnapshot) objNow;
        if (confirmDecision.ownApp(tool2, args2, fresh)) {
            return Decision.OwnApp.INSTANCE;
        }
        String seen = aim.getSeen();
        Irreversible hit = IrreversibleDetector.INSTANCE.classify(target, checked, snap, fresh);
        Risk riskAssess = confirmDecision.risks.assess(verb, hit, new Function0() { // from class: com.mibot.core.action.ConfirmDecision$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ConfirmDecision.judge$lambda$1(fresh, snap);
            }
        });
        confirmDecision.outwardSite = confirmDecision.outward(hit, fresh == null ? snap : fresh);
        ConfirmDecision confirmDecision3 = confirmDecision;
        JsonObject jsonObject = args2;
        GateTarget target5 = target;
        Decision it = confirmDecision.approve(tool2, checked, origin2, hit, riskAssess, fresh == null ? snap : fresh, tool3, seen);
        if (it != null) {
            return it;
        }
        if (hit != null || !IrreversibleDetector.INSTANCE.unresolved(target5, checked, snap, fresh)) {
            return Decision.Clear.INSTANCE;
        }
        if (policy.getRefuseUnresolved()) {
            return Decision.Unresolved.INSTANCE;
        }
        return new Decision.Traced(confirmDecision3.unresolvedDetail(jsonObject, aim.getReadAgeMs(), fresh != null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScreenSnapshot judge$lambda$1(ScreenSnapshot $fresh, ScreenSnapshot $snap) {
        return $fresh == null ? $snap : $fresh;
    }

    private final String outward(Irreversible hit, ScreenSnapshot screen) {
        if ((hit != null ? hit.getAction() : null) != IrrevAction.send) {
            if ((hit != null ? hit.getAction() : null) != IrrevAction.submit) {
                return null;
            }
        }
        return OutwardPacing.INSTANCE.siteOf(screen != null ? screen.getPackageName() : null, (screen != null ? screen.getWeb() : null) != null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007e A[PHI: r6
      0x007e: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v6 boolean) binds: [B:27:0x0066, B:29:0x006c, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    private final boolean ownApp(String tool, JsonObject args, ScreenSnapshot screen) {
        boolean z;
        String it;
        String self = this.selfPackage;
        if (self == null || !this.tools.writesScreen(tool)) {
            return false;
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(screen != null ? screen.getPackageName() : null, self)) {
            return true;
        }
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"package", "uri"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String k = (String) element$iv;
            Object obj = args.get(k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                z = false;
            } else {
                z2 = true;
                if (StringsKt.contains$default(it, self, false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return z2;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Decision approve(String tool, JsonObject checked, Origin origin, Irreversible hit, Risk risk, ScreenSnapshot screen, String typing, String seen) throws NoWhenBranchMatchedException {
        Irreversible irreversible;
        Permit permitPermits;
        String str;
        String it;
        String name;
        OriginPolicy policy = origin.getPolicy();
        if (hit == null) {
            ConfirmationRequest it2 = risk.getAsk();
            irreversible = it2 != null ? new Irreversible(it2.getAction(), it2.getContent()) : null;
            if (irreversible == null) {
                IrrevAction irrevAction = IrrevAction.other;
                if (screen != null) {
                    str = tool;
                    UiElement uiElementTarget = ClassifiedRisk.INSTANCE.target(this.tools.verb(str), checked, screen);
                    if (uiElementTarget != null && (name = uiElementTarget.getName()) != null && (it = StringsKt.trim(name).toString()) != null) {
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        if (it == null) {
                        }
                    }
                    irreversible = new Irreversible(irrevAction, it);
                } else {
                    str = tool;
                }
                it = str;
                irreversible = new Irreversible(irrevAction, it);
            }
        } else {
            irreversible = hit;
        }
        Irreversible asked = irreversible;
        Approval approvalDecide = ApprovalPolicy.INSTANCE.decide(risk, this.provenance);
        if (Intrinsics.areEqual(approvalDecide, Approval.Allow.INSTANCE)) {
            approve$audit(risk, this, origin, tool, asked, "allowed");
            return null;
        }
        if (Intrinsics.areEqual(approvalDecide, Approval.Deny.INSTANCE)) {
            Decision.Denied denied = new Decision.Denied(asked);
            approve$audit(risk, this, origin, tool, asked, "denied");
            return denied;
        }
        if (!Intrinsics.areEqual(approvalDecide, Approval.Ask.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Decision.Required required = new Decision.Required(asked, risk.getAsk());
        ConfirmationGate confirmationGate = this.confirmations;
        if (confirmationGate != null) {
            if (!policy.getUsesGrant()) {
                confirmationGate = null;
            }
            if (confirmationGate != null) {
                ConfirmationGate gate = confirmationGate;
                ConfirmationRequest it3 = risk.getAsk();
                if (it3 == null || (permitPermits = gate.permitsExactly(it3, origin.getStep())) == null) {
                    permitPermits = gate.permits(asked, screen, origin.getStep(), typing, CollectionsKt.listOfNotNull(seen));
                }
                Permit permit = permitPermits;
                if (Intrinsics.areEqual(permit, Permit.Allowed.INSTANCE)) {
                    approve$audit(risk, this, origin, tool, asked, "allowed");
                    return null;
                }
                if (Intrinsics.areEqual(permit, Permit.NoGrant.INSTANCE)) {
                    approve$audit(risk, this, origin, tool, asked, "required");
                    return required;
                }
                if (!(permit instanceof Permit.Mismatch)) {
                    throw new NoWhenBranchMatchedException();
                }
                Decision.Mismatch mismatch = new Decision.Mismatch(asked, ((Permit.Mismatch) permit).getReason());
                approve$audit(risk, this, origin, tool, asked, "mismatch");
                return mismatch;
            }
        }
        approve$audit(risk, this, origin, tool, asked, "required");
        return required;
    }

    private static final void approve$audit(Risk $risk, ConfirmDecision this$0, Origin $origin, String $tool, Irreversible asked, String decision) {
        ActionRecorder actionRecorder;
        if ((!Intrinsics.areEqual(decision, "allowed") || $risk.getLevel().getOutward() || $risk.getPayment()) && (actionRecorder = this$0.recorder) != null) {
            actionRecorder.approval($origin, $tool, asked, $risk, decision);
        }
    }

    public final void noteWrite(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        ConfirmationGate confirmationGate = this.confirmations;
        if (confirmationGate != null) {
            confirmationGate.noteWrite(this.tools.verb(tool));
        }
    }

    private static final String unresolvedDetail$arg(JsonObject $args, String k) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive = (JsonElement) $args.get(k);
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
        return (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) ? jsonPrimitive.toString() : contentOrNull;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    private final String unresolvedDetail(JsonObject args, Long readAgeMs, boolean freshRead) {
        String str;
        String ref = unresolvedDetail$arg(args, "ref");
        if (ref != null) {
            String sid = unresolvedDetail$arg(args, "snapshotId");
            if (readAgeMs != null) {
                long it = readAgeMs.longValue();
                str = it + "ms";
                if (str == null) {
                    str = "unknown";
                }
            } else {
                str = "unknown";
            }
            return "ref=" + ref + " snapshotId=" + sid + " age=" + str;
        }
        return "x=" + unresolvedDetail$arg(args, "x") + ",y=" + unresolvedDetail$arg(args, "y") + " freshRead=" + freshRead;
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/action/ConfirmDecision$Companion;", "", "<init>", "()V", "mayBeIrreversible", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "tool", "", "args", "Lkotlinx/serialization/json/JsonObject;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean mayBeIrreversible(ToolDispatcher tools, String tool, JsonObject args) {
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(args, "args");
            GateTarget target = tools.gateTarget(tool);
            if (!IrreversibleDetector.INSTANCE.needsCheck(target, args)) {
                return false;
            }
            ActionTarget aim = ScreenContextKt.getInterfaces(tools).actionTarget(tools.declared$core(tool), args);
            JsonObject checked = aim.getArgs();
            ScreenSnapshot snap = aim.getAimed();
            return aim.getBySight() || IrreversibleDetector.classify$default(IrreversibleDetector.INSTANCE, target, checked, snap, (ScreenSnapshot) null, 8, (Object) null) != null || IrreversibleDetector.unresolved$default(IrreversibleDetector.INSTANCE, target, checked, snap, (ScreenSnapshot) null, 8, (Object) null);
        }
    }
}
