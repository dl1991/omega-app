package com.mibot.core.action;

import com.mibot.core.gate.Irreversible;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ActionOutcome.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\tJ\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J3\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0019\b\u0002\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0002\b\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/action/Refusals;", "", "<init>", "()V", "SINGLE_USE", "", "OWN_APP", "PAYMENT_TAKEOVER", "content", "Lkotlinx/serialization/json/JsonObject;", "code", "style", "Lcom/mibot/core/action/RefusalStyle;", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "hit", "Lcom/mibot/core/gate/Irreversible;", HelperHandoff.KEY_REASON, "unavailable", "required", "mismatch", "notRun", "error", "message", "extra", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Refusals {
    public static final Refusals INSTANCE = new Refusals();
    public static final String OWN_APP = "own_app";
    public static final String PAYMENT_TAKEOVER = "The user completes payment with their own hands; do not use request_confirmation: after opening the payment page, call hand_to_user(reason=payment), with item as the product (variant, quantity), amount as the amount due shown on screen, and address as the delivery address.";
    public static final String SINGLE_USE = "One approval lets through only the next matching action, and that action uses it up whether it succeeds or not.";

    /* JADX INFO: compiled from: ActionOutcome.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RefusalStyle.values().length];
            try {
                iArr[RefusalStyle.Model.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RefusalStyle.Script.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RefusalStyle.Code.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Refusals() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final JsonObject content(String code, RefusalStyle style, List<GuardVerdict> before, final Irreversible hit, String reason) {
        String message;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(before, "before");
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                if (Intrinsics.areEqual(code, "approval_unavailable")) {
                    return notRun(code, "This step spends money, but this run cannot collect the user's approval. The action was not run. Do not retry this action in this run; explain the limitation to the user.", new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Refusals.content$lambda$1(hit, (JsonObjectBuilder) obj);
                        }
                    });
                }
                if (hit == null) {
                    return notRun$default(this, code, Intrinsics.areEqual(code, OWN_APP) ? Feedback.INSTANCE.get(OWN_APP) : code, null, 4, null);
                }
                JsonObject blocked = reason != null ? mismatch(hit, reason) : required(hit);
                if (before.isEmpty()) {
                    return blocked;
                }
                JsonObject jsonObject = blocked;
                List<GuardVerdict> $this$map$iv = before;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    GuardVerdict it = (GuardVerdict) item$iv$iv;
                    destination$iv$iv.add(it.toJson());
                }
                return new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("guard", new JsonArray((List) destination$iv$iv))));
            case 2:
                switch (code.hashCode()) {
                    case -1254170061:
                        if (code.equals("guard_stopped")) {
                            message = "Omega's operation guard stopped the task.";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case -1054923288:
                        if (code.equals(OWN_APP)) {
                            message = Feedback.INSTANCE.get(OWN_APP);
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case -884387756:
                        if (code.equals("approval_unavailable")) {
                            message = "this step spends money and this run cannot get the user's approval; the action was not run";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case -556653928:
                        if (code.equals("confirmation_mismatch")) {
                            message = "this payment step (" + (hit != null ? hit.getMatched() : null) + ") does not match what the user approved (" + reason + ")";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case 115216639:
                        if (code.equals("target_unresolved")) {
                            message = "that ref is not on the latest snapshot; call mika.snapshot() again";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case 262782057:
                        if (code.equals("confirmation_required")) {
                            message = "this step spends money (" + (hit != null ? hit.getMatched() : null) + ")";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    case 1754595330:
                        if (code.equals("guard_warning")) {
                            message = "Omega's operation guard flagged this action; it was not run.";
                            return notRun(code, message, new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Refusals.content$lambda$4(hit, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                    default:
                        throw new IllegalStateException(("unknown refusal " + code).toString());
                }
            case 3:
                return notRun$default(this, code, code, null, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit content$lambda$1(Irreversible $hit, JsonObjectBuilder notRun) {
        Intrinsics.checkNotNullParameter(notRun, "$this$notRun");
        if ($hit != null) {
            JsonElementBuildersKt.put(notRun, "action", $hit.getAction().name());
            JsonElementBuildersKt.put(notRun, "matched", $hit.getMatched());
        }
        JsonElementBuildersKt.put(notRun, "counts_as_failure", (Boolean) false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit content$lambda$4(Irreversible $hit, JsonObjectBuilder notRun) {
        Intrinsics.checkNotNullParameter(notRun, "$this$notRun");
        if ($hit != null) {
            JsonElementBuildersKt.put(notRun, "action", $hit.getAction().name());
            JsonElementBuildersKt.put(notRun, "matched", $hit.getMatched());
        }
        return Unit.INSTANCE;
    }

    public final JsonObject unavailable() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "approval_unavailable");
        JsonElementBuildersKt.put(builder$iv, "message", Feedback.INSTANCE.get("approval.unavailable"));
        JsonElementBuildersKt.put(builder$iv, "executed", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", (Boolean) false);
        return builder$iv.build();
    }

    private final JsonObject required(Irreversible hit) {
        String str;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "confirmation_required");
        JsonElementBuildersKt.put(builder$iv, "action", hit.getAction().name());
        JsonElementBuildersKt.put(builder$iv, "matched", hit.getMatched());
        if (hit.getAction() == IrrevAction.pay) {
            str = "This step is a payment, so it was not run. The user completes payment with their own hands; do not use request_confirmation: after opening the payment page, call hand_to_user(reason=payment), with item as the product (variant, quantity), amount as the amount due shown on screen, and address as the delivery address.";
        } else {
            str = "This step spends money (" + hit.getAction().name() + "), so it was not run. First call request_confirmation saying where, what is bought and how much it costs, and do it after the user approves. One approval lets through only the next matching action, and that action uses it up whether it succeeds or not.";
        }
        JsonElementBuildersKt.put(builder$iv, "message", str);
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) true);
        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", (Boolean) false);
        return builder$iv.build();
    }

    private final JsonObject mismatch(Irreversible hit, String reason) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "confirmation_mismatch");
        JsonElementBuildersKt.put(builder$iv, "action", hit.getAction().name());
        JsonElementBuildersKt.put(builder$iv, "matched", hit.getMatched());
        JsonElementBuildersKt.put(builder$iv, HelperHandoff.KEY_REASON, reason);
        JsonElementBuildersKt.put(builder$iv, "message", "This step does not match the action the user approved (" + reason + "). That approval is void, and this step was not run. If it still needs doing, call request_confirmation again describing this step truthfully, and do it right after the user approves.");
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) true);
        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", (Boolean) false);
        return builder$iv.build();
    }

    private final JsonObject notRun(String error, String message, Function1<? super JsonObjectBuilder, Unit> extra) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        JsonElementBuildersKt.put(builder$iv, "executed", (Boolean) false);
        extra.invoke(builder$iv);
        return builder$iv.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ JsonObject notRun$default(Refusals refusals, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.mibot.core.action.Refusals$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Refusals.notRun$lambda$8((JsonObjectBuilder) obj2);
                }
            };
        }
        return refusals.notRun(str, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notRun$lambda$8(JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        return Unit.INSTANCE;
    }
}
