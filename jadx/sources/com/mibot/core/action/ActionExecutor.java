package com.mibot.core.action;

import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.capability.Paced;
import com.mibot.core.gate.ConfirmationGate;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.gate.Irreversible;
import com.mibot.core.guard.FingerprintsKt;
import com.mibot.core.guard.GuardScope;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.guard.OperationGuards;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.replay.Anchors;
import com.mibot.core.replay.RouteKt;
import com.mibot.core.replay.Selector;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.SteerSignalKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.ActionPass;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolInfo;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.Described;
import com.mibot.core.uistate.Interfaces;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.openminis.app.data.model.VoiceRole;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001XB\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u000201H\u0086@¢\u0006\u0002\u00102J0\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00103\u001a\u0004\u0018\u000104H\u0082@¢\u0006\u0002\u00105JJ\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00103\u001a\u0004\u0018\u0001042\u0006\u00108\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010;H\u0082@¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020+2\u0006\u0010>\u001a\u00020?H\u0082@¢\u0006\u0002\u0010@J \u0010A\u001a\u00020B2\u0006\u0010>\u001a\u00020?2\b\u0010C\u001a\u0004\u0018\u00010DH\u0082@¢\u0006\u0002\u0010EJ2\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010,\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010.\u001a\u00020/2\u0006\u0010H\u001a\u00020BH\u0082@¢\u0006\u0002\u0010IJ6\u0010J\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010K\u001a\u0002092\u0006\u0010.\u001a\u00020/2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0006\u00100\u001a\u000201H\u0002J&\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020'0MH\u0002J>\u0010Q\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010K\u001a\u0002092\u0006\u0010.\u001a\u00020/2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0006\u0010R\u001a\u00020S2\u0006\u00100\u001a\u000201H\u0002JN\u0010T\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010K\u001a\u0002092\u0006\u0010.\u001a\u00020/2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0006\u0010R\u001a\u00020S2\u0006\u0010U\u001a\u00020B2\u0006\u00100\u001a\u0002012\u0006\u0010P\u001a\u00020\u0015H\u0002JH\u0010V\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010K\u001a\u0002092\u0006\u0010.\u001a\u00020/2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0006\u0010R\u001a\u00020S2\b\u0010W\u001a\u0004\u0018\u00010\u00152\u0006\u00100\u001a\u000201H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006Y"}, d2 = {"Lcom/mibot/core/action/ActionExecutor;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "guards", "Lcom/mibot/core/guard/OperationGuards;", "confirmations", "Lcom/mibot/core/gate/ConfirmationGate;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "recorder", "Lcom/mibot/core/action/ActionRecorder;", "offScreen", "Lcom/mibot/core/guard/OffScreenGuard;", "approvals", "Lcom/mibot/core/action/ApprovalSettings;", "provenance", "Lcom/mibot/core/run/RunProvenance;", "selfPackage", "", "autonomous", "", "pacing", "Lcom/mibot/core/action/OutwardPacing;", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/guard/OperationGuards;Lcom/mibot/core/gate/ConfirmationGate;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/action/ActionRecorder;Lcom/mibot/core/guard/OffScreenGuard;Lcom/mibot/core/action/ApprovalSettings;Lcom/mibot/core/run/RunProvenance;Ljava/lang/String;ZLcom/mibot/core/action/OutwardPacing;)V", "Lkotlin/jvm/functions/Function1;", "getRecorder", "()Lcom/mibot/core/action/ActionRecorder;", "decision", "Lcom/mibot/core/action/ConfirmDecision;", "pass", "Lcom/mibot/core/tool/ActionPass;", "confirms", "getConfirms", "()Z", "offScreenStop", "Lcom/mibot/core/guard/GuardVerdict;", "getOffScreenStop", "()Lcom/mibot/core/guard/GuardVerdict;", "run", "Lcom/mibot/core/action/ActionOutcome;", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/mibot/core/action/Origin;", "followUp", "Lcom/mibot/core/action/FollowUp;", "(Lcom/mibot/core/model/Part$ToolCall;Lcom/mibot/core/action/Origin;Lcom/mibot/core/action/FollowUp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reads", "Lcom/mibot/core/guard/GuardScope;", "(Lcom/mibot/core/model/Part$ToolCall;Lcom/mibot/core/action/Origin;Lcom/mibot/core/action/FollowUp;Lcom/mibot/core/guard/GuardScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aimed", "given", "givenArgs", "Lkotlinx/serialization/json/JsonObject;", "verb", "Lcom/mibot/core/tool/Verb;", "(Lcom/mibot/core/model/Part$ToolCall;Lcom/mibot/core/action/Origin;Lcom/mibot/core/action/FollowUp;Lcom/mibot/core/guard/GuardScope;Lkotlinx/serialization/json/JsonObject;ZLcom/mibot/core/tool/Verb;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ran", "s", "Lcom/mibot/core/action/ActionExecutor$Step;", "(Lcom/mibot/core/action/ActionExecutor$Step;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "sub", "Lcom/mibot/core/tool/SubActions;", "(Lcom/mibot/core/action/ActionExecutor$Step;Lcom/mibot/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routeTarget", "Lcom/mibot/core/uistate/ScreenSnapshot;", "exec", "(Lcom/mibot/core/model/Part$ToolCall;Lcom/mibot/core/tool/Verb;Lcom/mibot/core/action/Origin;Lcom/mibot/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownApp", "args", "before", "", "refuse", "Lcom/mibot/core/action/ActionOutcome$Refused;", "code", "approvalUnavailable", "hit", "Lcom/mibot/core/gate/Irreversible;", "declined", "answer", "blocked", HelperHandoff.KEY_REASON, "Step", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionExecutor {
    private final boolean confirms;
    private final ConfirmDecision decision;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private final OperationGuards guards;
    private final OffScreenGuard offScreen;
    private final OutwardPacing pacing;
    private final ActionPass pass;
    private final ActionRecorder recorder;
    private final ToolDispatcher tools;

    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Frames.values().length];
            try {
                iArr[Frames.Caller.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Frames.WhenChanged.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Frames.None.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$aimed$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12}, l = {112, 113, 114, 128, 130, 136, 139, 153, 154, 159, 161, 174, 174}, m = "aimed", n = {"this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", "offScreen", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", "offScreen", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "hit", "offScreen", "writing", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "d", KnowledgeIndex.SITE, "offScreen", "writing", "paced", "this", HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "d", KnowledgeIndex.SITE, "offScreen", "writing", "paced", "screenPaced", "this", NotificationCompat.CATEGORY_CALL, KnowledgeIndex.SITE, "done", "screenPaced", "this", NotificationCompat.CATEGORY_CALL, KnowledgeIndex.SITE, "done", "screenPaced"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "Z$1", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.aimed(null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {1}, l = {274, 276}, m = "execute", n = {"cap"}, s = {"J$0"})
    static final class C11211 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C11211(Continuation<? super C11211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$ran$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {221, 229, 230, 255, 267}, m = "ran", n = {"this", "s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "n", "started", "changes", "mark", "this", "s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "n", "durationMs", "this", "s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "resolved", "n", "durationMs", "this", "s", NotificationCompat.CATEGORY_CALL, "policy", "after", "n", "durationMs", "this", "s", NotificationCompat.CATEGORY_CALL, "after", "exec", "content", "picture", "shotId", "durationMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0"})
    static final class C11231 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C11231(Continuation<? super C11231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.ran(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$routeTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {300}, m = "routeTarget", n = {"this", NotificationCompat.CATEGORY_CALL, HttpHeaders.ReferrerPolicyValues.ORIGIN, "args", "source", VoiceRole.NONE, "ui", "captured", "effective"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0"})
    static final class C11241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11241(Continuation<? super C11241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.routeTarget(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {1, 1, 1, 1, 1}, l = {84, 89}, m = "run", n = {"this", NotificationCompat.CATEGORY_CALL, HttpHeaders.ReferrerPolicyValues.ORIGIN, "followUp", "verb"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C11252 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C11252(Continuation<? super C11252> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.run(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionExecutor(ToolDispatcher tools, OperationGuards guards, ConfirmationGate confirmations, Function1<? super Continuation<? super Unit>, ? extends Object> gate, ActionRecorder recorder, OffScreenGuard offScreen, ApprovalSettings approvals, RunProvenance provenance, String selfPackage, boolean autonomous, OutwardPacing pacing) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(guards, "guards");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        this.tools = tools;
        this.guards = guards;
        this.gate = gate;
        this.recorder = recorder;
        this.offScreen = offScreen;
        this.pacing = pacing;
        this.decision = new ConfirmDecision(this.tools, confirmations, approvals, null, this.recorder, provenance, autonomous, selfPackage, 8, null);
        this.pass = new ActionPass();
        this.confirms = confirmations != null;
    }

    public /* synthetic */ ActionExecutor(ToolDispatcher toolDispatcher, OperationGuards operationGuards, ConfirmationGate confirmationGate, Function1 function1, ActionRecorder actionRecorder, OffScreenGuard offScreenGuard, ApprovalSettings approvalSettings, RunProvenance runProvenance, String str, boolean z, OutwardPacing outwardPacing, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, operationGuards, confirmationGate, function1, actionRecorder, (i & 32) != 0 ? null : offScreenGuard, (i & 64) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i & 128) != 0 ? new RunProvenance(null, null, 3, null) : runProvenance, (i & 256) != 0 ? null : str, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? OutwardPacing.INSTANCE.getOff() : outwardPacing);
    }

    public final ActionRecorder getRecorder() {
        return this.recorder;
    }

    public final boolean getConfirms() {
        return this.confirms;
    }

    public final GuardVerdict getOffScreenStop() {
        OffScreenGuard offScreenGuard = this.offScreen;
        if (offScreenGuard != null) {
            return offScreenGuard.getStop();
        }
        return null;
    }

    public static /* synthetic */ Object run$default(ActionExecutor actionExecutor, Part.ToolCall toolCall, Origin origin, FollowUp followUp, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            followUp = FollowUp.INSTANCE.getNONE();
        }
        return actionExecutor.run(toolCall, origin, followUp, continuation);
    }

    public final Object run(Part.ToolCall call, Origin origin, FollowUp followUp, Continuation<? super ActionOutcome> continuation) {
        return run(call, origin, followUp, null, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object run(com.mibot.core.model.Part.ToolCall r36, com.mibot.core.action.Origin r37, com.mibot.core.action.FollowUp r38, com.mibot.core.guard.GuardScope r39, kotlin.coroutines.Continuation<? super com.mibot.core.action.ActionOutcome> r40) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.action.ActionExecutor.run(com.mibot.core.model.Part$ToolCall, com.mibot.core.action.Origin, com.mibot.core.action.FollowUp, com.mibot.core.guard.GuardScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x054a  */
    /* JADX WARN: Code duplicated, block: B:103:0x055d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0588 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0589  */
    /* JADX WARN: Code duplicated, block: B:108:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x0601  */
    /* JADX WARN: Code duplicated, block: B:114:0x061f  */
    /* JADX WARN: Code duplicated, block: B:116:0x063c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0672 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0673  */
    /* JADX WARN: Code duplicated, block: B:121:0x067f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0698  */
    /* JADX WARN: Code duplicated, block: B:126:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:128:0x06be  */
    /* JADX WARN: Code duplicated, block: B:130:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:132:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x070c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0714  */
    /* JADX WARN: Code duplicated, block: B:138:0x071b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0723  */
    /* JADX WARN: Code duplicated, block: B:142:0x073c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0747  */
    /* JADX WARN: Code duplicated, block: B:146:0x076f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0771  */
    /* JADX WARN: Code duplicated, block: B:150:0x0775  */
    /* JADX WARN: Code duplicated, block: B:152:0x0778  */
    /* JADX WARN: Code duplicated, block: B:153:0x077d  */
    /* JADX WARN: Code duplicated, block: B:157:0x078b  */
    /* JADX WARN: Code duplicated, block: B:159:0x07c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:162:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:164:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:165:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:168:0x0836 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x0838  */
    /* JADX WARN: Code duplicated, block: B:171:0x084c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0860 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x0876  */
    /* JADX WARN: Code duplicated, block: B:181:0x087c  */
    /* JADX WARN: Code duplicated, block: B:183:0x088a  */
    /* JADX WARN: Code duplicated, block: B:184:0x088d  */
    /* JADX WARN: Code duplicated, block: B:187:0x08c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:188:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:190:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:193:0x0901  */
    /* JADX WARN: Code duplicated, block: B:195:0x0912  */
    /* JADX WARN: Code duplicated, block: B:196:0x0915  */
    /* JADX WARN: Code duplicated, block: B:199:0x095b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:200:0x095c  */
    /* JADX WARN: Code duplicated, block: B:202:0x095f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0961  */
    /* JADX WARN: Code duplicated, block: B:206:0x097f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0982  */
    /* JADX WARN: Code duplicated, block: B:209:0x0986  */
    /* JADX WARN: Code duplicated, block: B:210:0x0989  */
    /* JADX WARN: Code duplicated, block: B:213:0x098f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0993  */
    /* JADX WARN: Code duplicated, block: B:216:0x0996  */
    /* JADX WARN: Code duplicated, block: B:217:0x099d  */
    /* JADX WARN: Code duplicated, block: B:220:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:221:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:224:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:228:0x09db A[Catch: all -> 0x0aa4, TRY_LEAVE, TryCatch #0 {all -> 0x0aa4, blocks: (B:226:0x09d5, B:228:0x09db, B:236:0x0a0a), top: B:263:0x09d5 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0a00 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:231:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:236:0x0a0a A[Catch: all -> 0x0aa4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0aa4, blocks: (B:226:0x09d5, B:228:0x09db, B:236:0x0a0a), top: B:263:0x09d5 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0a3b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:239:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0a44 A[Catch: all -> 0x0a07, TryCatch #1 {all -> 0x0a07, blocks: (B:240:0x0a3f, B:243:0x0a44, B:245:0x0a48, B:247:0x0a62, B:249:0x0a66, B:251:0x0a86, B:232:0x0a04), top: B:264:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0a62 A[Catch: all -> 0x0a07, TryCatch #1 {all -> 0x0a07, blocks: (B:240:0x0a3f, B:243:0x0a44, B:245:0x0a48, B:247:0x0a62, B:249:0x0a66, B:251:0x0a86, B:232:0x0a04), top: B:264:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:261:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0336 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0337  */
    /* JADX WARN: Code duplicated, block: B:41:0x0349  */
    /* JADX WARN: Code duplicated, block: B:43:0x035d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0360  */
    /* JADX WARN: Code duplicated, block: B:47:0x039e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x03e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x040a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x040c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0431  */
    /* JADX WARN: Code duplicated, block: B:68:0x0470  */
    /* JADX WARN: Code duplicated, block: B:70:0x0477  */
    /* JADX WARN: Code duplicated, block: B:72:0x047d  */
    /* JADX WARN: Code duplicated, block: B:78:0x049d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:88:0x050b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x050c  */
    /* JADX WARN: Code duplicated, block: B:92:0x051f  */
    /* JADX WARN: Code duplicated, block: B:96:0x052a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0542  */
    /* JADX WARN: Code duplicated, block: B:99:0x0547  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v53, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r9v15, types: [T, com.mibot.core.model.Part$ToolCall] */
    public final Object aimed(Part.ToolCall toolCall, Origin origin, FollowUp followUp, GuardScope guardScope, JsonObject jsonObject, boolean z, Verb verb, Continuation<? super ActionOutcome> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ActionExecutor actionExecutor;
        String str;
        ActionExecutor actionExecutor2;
        Origin origin2;
        boolean z2;
        GuardScope guardScope2;
        FollowUp followUp2;
        Verb verb2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        JsonObject jsonObject2;
        boolean z3;
        Object objDescribed;
        JsonObject jsonObject3;
        FollowUp followUp3;
        boolean z4;
        Ref.ObjectRef objectRef3;
        Origin origin3;
        Verb verb3;
        Ref.ObjectRef objectRef4;
        GuardScope guardScope3;
        Described described;
        JsonObject note;
        OriginPolicy policy;
        GuardScope guardScope4;
        List<GuardVerdict> listBeforeAction$default;
        List<GuardVerdict> list;
        boolean zWritesScreen;
        Object obj;
        Origin origin4;
        OriginPolicy originPolicy;
        ActionExecutor actionExecutor3;
        GuardScope guardScope5;
        List<GuardVerdict> list2;
        boolean z5;
        Object objRan;
        List<GuardVerdict> list3;
        Object objJudge;
        Object obj2;
        FollowUp followUp4;
        GuardScope guardScope6;
        List<GuardVerdict> list4;
        OriginPolicy originPolicy2;
        ActionExecutor actionExecutor4;
        Verb verb4;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        JsonObject jsonObject4;
        Decision decision;
        Object obj3;
        boolean z6;
        Risk riskApprovalRisk;
        ConfirmationRequest ask;
        boolean z7;
        Object obj4;
        String str2;
        JsonObject jsonObject5;
        Ref.ObjectRef objectRef7;
        Decision decision2;
        List<GuardVerdict> list5;
        Ref.ObjectRef objectRef8;
        Verb verb5;
        GuardScope guardScope7;
        FollowUp followUp5;
        Irreversible irreversible;
        boolean z8;
        Object obj5;
        ToolExecution toolExecution;
        Origin origin5;
        OriginPolicy originPolicy3;
        JsonObject jsonObject6;
        Ref.ObjectRef objectRef9;
        Ref.ObjectRef objectRef10;
        Object objApprove;
        Object obj6;
        Irreversible irreversible2;
        List<GuardVerdict> list6;
        Object obj7;
        String str3;
        ActionExecutor actionExecutor5;
        Object objJudge2;
        String outwardSite;
        Object obj8;
        boolean z9;
        boolean z10;
        String str4;
        long jLongValue;
        long j;
        Object obj9;
        String str5;
        Decision decision3;
        List<GuardVerdict> list7;
        boolean z11;
        Ref.ObjectRef objectRef11;
        boolean z12;
        String str6;
        JsonObject jsonObject7;
        Object objWaitOrSteer;
        Object obj10;
        ActionExecutor actionExecutor6;
        boolean z13;
        Origin origin6;
        String str7;
        long j2;
        OriginPolicy originPolicy4;
        boolean z14;
        List<GuardVerdict> list8;
        Long lBoxLong;
        boolean z15;
        boolean z16;
        int i;
        Object obj11;
        Paced none;
        boolean z17;
        Origin origin7;
        Ref.ObjectRef objectRef12;
        Verb verb6;
        GuardScope guardScope8;
        FollowUp followUp6;
        JsonObject jsonObject8;
        List<GuardVerdict> list9;
        boolean z18;
        Ref.ObjectRef objectRef13;
        boolean z19;
        JsonObject jsonObject9;
        ActionExecutor actionExecutor7;
        Object objBeforeWrite$core;
        boolean z20;
        Object objRan2;
        ToolExecution stop;
        Step step;
        boolean z21;
        boolean z22;
        Decision.Traced traced;
        String detail;
        boolean z23;
        Ref.BooleanRef booleanRef;
        int i2;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        boolean z24;
        Object objRan3;
        ActionOutcome actionOutcome;
        ActionOutcome actionOutcome2;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithContext = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Ref.BooleanRef booleanRef4 = anonymousClass2.label;
        String str8 = "ok";
        try {
            try {
                switch (booleanRef4) {
                    case 0:
                        ResultKt.throwOnFailure(objWithContext);
                        actionExecutor2 = this;
                        origin2 = origin;
                        z2 = z;
                        guardScope2 = guardScope;
                        followUp2 = followUp;
                        verb2 = verb;
                        objectRef = new Ref.ObjectRef();
                        objectRef.element = toolCall;
                        Ref.ObjectRef objectRef14 = new Ref.ObjectRef();
                        objectRef14.element = jsonObject;
                        Interfaces interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                        AgentTool agentToolDeclared$core = actionExecutor2.tools.declared$core(((Part.ToolCall) objectRef.element).getName());
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin2;
                        anonymousClass2.L$2 = followUp2;
                        anonymousClass2.L$3 = guardScope2;
                        anonymousClass2.L$4 = verb2;
                        anonymousClass2.L$5 = objectRef;
                        anonymousClass2.L$6 = objectRef14;
                        anonymousClass2.Z$0 = z2;
                        anonymousClass2.label = 1;
                        if (Interfaces.checkAppAccess$default(interfaces, agentToolDeclared$core, false, anonymousClass2, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef2 = objectRef14;
                        jsonObject2 = null;
                        Interfaces interfaces2 = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                        AgentTool agentToolDeclared$core2 = actionExecutor2.tools.declared$core(((Part.ToolCall) objectRef.element).getName());
                        JsonObject jsonObject10 = (JsonObject) objectRef2.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin2;
                        anonymousClass2.L$2 = followUp2;
                        anonymousClass2.L$3 = guardScope2;
                        anonymousClass2.L$4 = verb2;
                        anonymousClass2.L$5 = objectRef;
                        anonymousClass2.L$6 = objectRef2;
                        anonymousClass2.Z$0 = z2;
                        z3 = z2;
                        anonymousClass2.label = 2;
                        objDescribed = interfaces2.described(agentToolDeclared$core2, jsonObject10, anonymousClass2);
                        if (objDescribed == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        jsonObject3 = jsonObject2;
                        followUp3 = followUp2;
                        z4 = z3;
                        objectRef3 = objectRef;
                        origin3 = origin2;
                        verb3 = verb2;
                        GuardScope guardScope9 = guardScope2;
                        objectRef4 = objectRef2;
                        guardScope3 = guardScope9;
                        described = (Described) objDescribed;
                        if (described instanceof Described.Failed) {
                            Part.ToolCall toolCall2 = (Part.ToolCall) objectRef3.element;
                            JsonObject jsonObject11 = (JsonObject) objectRef4.element;
                            List listEmptyList = CollectionsKt.emptyList();
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Step step2 = new Step(toolCall2, jsonObject11, origin3, listEmptyList, false, z5, verb3, null, followUp3, guardScope3, ((Described.Failed) described).getResult(), null, 0L, 0, false, 30720, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.label = 3;
                            objRan = actionExecutor2.ran(step2, anonymousClass2);
                            if (objRan == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objRan;
                        }
                        if (described instanceof Described.Resolved) {
                            objectRef4.element = ((Described.Resolved) described).getArgs();
                            objectRef3.element = Part.ToolCall.copy$default((Part.ToolCall) objectRef3.element, null, null, ((Described.Resolved) described).getArgs().toString(), null, 11, null);
                            note = ((Described.Resolved) described).getNote();
                        } else {
                            if (described != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            note = jsonObject3;
                        }
                        policy = origin3.getPolicy();
                        if (guardScope3 == null && CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), verb3)) {
                            guardScope4 = guardScope3;
                        } else {
                            guardScope4 = null;
                        }
                        if (z4) {
                            listBeforeAction$default = CollectionsKt.emptyList();
                        } else if (guardScope4 != null) {
                            listBeforeAction$default = actionExecutor2.guards.beforeAction(((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), guardScope4);
                        } else {
                            listBeforeAction$default = OperationGuards.beforeAction$default(actionExecutor2.guards, ((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), null, 8, null);
                        }
                        list = listBeforeAction$default;
                        if (actionExecutor2.guards.getStop() != null) {
                            return actionExecutor2.refuse("guard_stopped", origin3, list);
                        }
                        if (!policy.getStopOnGuardWarning() && !list.isEmpty()) {
                            return actionExecutor2.refuse("guard_warning", origin3, list);
                        }
                        zWritesScreen = actionExecutor2.tools.writesScreen(((Part.ToolCall) objectRef3.element).getName());
                        if (zWritesScreen || policy.getGatedByCaller()) {
                            obj = coroutine_suspended;
                        } else {
                            Function1<Continuation<? super Unit>, Object> function1 = actionExecutor2.gate;
                            anonymousClass2.L$0 = actionExecutor2;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp3;
                            anonymousClass2.L$3 = guardScope3;
                            anonymousClass2.L$4 = verb3;
                            anonymousClass2.L$5 = objectRef3;
                            anonymousClass2.L$6 = objectRef4;
                            anonymousClass2.L$7 = note;
                            anonymousClass2.L$8 = policy;
                            anonymousClass2.L$9 = list;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = zWritesScreen;
                            anonymousClass2.label = 4;
                            obj = coroutine_suspended;
                            if (function1.invoke(anonymousClass2) == obj) {
                                return obj;
                            }
                            origin4 = origin3;
                            originPolicy = policy;
                            actionExecutor3 = actionExecutor2;
                            guardScope5 = guardScope3;
                            list2 = list;
                            list = list2;
                            guardScope3 = guardScope5;
                            actionExecutor2 = actionExecutor3;
                            policy = originPolicy;
                            origin3 = origin4;
                        }
                        ConfirmDecision confirmDecision = actionExecutor2.decision;
                        String name = ((Part.ToolCall) objectRef3.element).getName();
                        Object obj12 = obj;
                        JsonObject jsonObject12 = (JsonObject) objectRef4.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin3;
                        anonymousClass2.L$2 = followUp3;
                        anonymousClass2.L$3 = guardScope3;
                        anonymousClass2.L$4 = verb3;
                        anonymousClass2.L$5 = objectRef3;
                        anonymousClass2.L$6 = objectRef4;
                        anonymousClass2.L$7 = note;
                        anonymousClass2.L$8 = policy;
                        anonymousClass2.L$9 = list;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.Z$1 = zWritesScreen;
                        list3 = list;
                        anonymousClass2.label = 5;
                        objJudge = confirmDecision.judge(name, jsonObject12, origin3, anonymousClass2);
                        obj2 = obj12;
                        if (objJudge == obj2) {
                            return obj2;
                        }
                        followUp4 = followUp3;
                        guardScope6 = guardScope3;
                        list4 = list3;
                        JsonObject jsonObject13 = note;
                        originPolicy2 = policy;
                        actionExecutor4 = actionExecutor2;
                        verb4 = verb3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef4;
                        jsonObject4 = jsonObject13;
                        decision = (Decision) objJudge;
                        if (!(decision instanceof Decision.Required) || (decision instanceof Decision.Denied)) {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        } else {
                            z6 = zWritesScreen;
                            obj3 = obj2;
                            ask = null;
                        }
                        if (ask != null) {
                            z8 = z4;
                            irreversible = new Irreversible(ask.getAction(), ask.getContent());
                            if (decision instanceof Decision.Required) {
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp4;
                                anonymousClass2.L$3 = guardScope6;
                                anonymousClass2.L$4 = verb4;
                                anonymousClass2.L$5 = objectRef5;
                                anonymousClass2.L$6 = objectRef6;
                                anonymousClass2.L$7 = jsonObject4;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list4;
                                anonymousClass2.L$10 = irreversible;
                                z4 = z8;
                                anonymousClass2.Z$0 = z4;
                                z7 = z6;
                                anonymousClass2.Z$1 = z7;
                                anonymousClass2.label = 6;
                                objApprove = followUp4.approve(ask, anonymousClass2);
                                obj6 = obj3;
                                if (objApprove == obj6) {
                                    return obj6;
                                }
                                List<GuardVerdict> list10 = list4;
                                irreversible2 = irreversible;
                                list6 = list10;
                                toolExecution = (ToolExecution) objApprove;
                                obj5 = obj6;
                                Irreversible irreversible3 = irreversible2;
                                list4 = list6;
                                irreversible = irreversible3;
                                FollowUp followUp7 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp7;
                            } else {
                                z7 = z6;
                                obj5 = obj3;
                                z4 = z8;
                                toolExecution = null;
                                FollowUp followUp8 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp8;
                            }
                            if (toolExecution == null) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                            }
                            obj7 = obj5;
                            str3 = str8;
                            str2 = str3;
                            if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                            }
                            ConfirmDecision confirmDecision2 = actionExecutor4.decision;
                            String name2 = ((Part.ToolCall) objectRef10.element).getName();
                            JsonObject jsonObject14 = (JsonObject) objectRef9.element;
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin5;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef10;
                            anonymousClass2.L$6 = objectRef9;
                            anonymousClass2.L$7 = jsonObject6;
                            anonymousClass2.L$8 = originPolicy3;
                            anonymousClass2.L$9 = list4;
                            actionExecutor5 = actionExecutor4;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = z7;
                            anonymousClass2.label = 7;
                            objJudge2 = confirmDecision2.judge(name2, jsonObject14, origin5, anonymousClass2);
                            obj4 = obj7;
                            if (objJudge2 == obj4) {
                                return obj4;
                            }
                            actionExecutor4 = actionExecutor5;
                            objectRef7 = objectRef9;
                            decision2 = (Decision) objJudge2;
                            jsonObject5 = jsonObject6;
                            originPolicy2 = originPolicy3;
                            origin3 = origin5;
                            objectRef8 = objectRef10;
                            list5 = list4;
                        } else {
                            z7 = z6;
                            obj4 = obj3;
                            str2 = str8;
                            jsonObject5 = jsonObject4;
                            objectRef7 = objectRef6;
                            decision2 = decision;
                            list5 = list4;
                            FollowUp followUp9 = followUp4;
                            objectRef8 = objectRef5;
                            verb5 = verb4;
                            guardScope7 = guardScope6;
                            followUp5 = followUp9;
                        }
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass3 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass3, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef15 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list11 = list5;
                                objectRef11 = objectRef15;
                                OriginPolicy originPolicy5 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy5;
                                z14 = z9;
                                list8 = list11;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall3 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject15 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step3 = new Step(toolCall3, jsonObject15, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step3, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor8 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor8;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12 && !z11) {
                                z16 = z12;
                                int i3 = actionExecutor4.tools.composite(((Part.ToolCall) objectRef8.element).getName()) ? 0 : 1;
                                i = i3;
                                if (i != 0) {
                                    ToolDispatcher toolDispatcher = actionExecutor4.tools;
                                    String name3 = ((Part.ToolCall) objectRef8.element).getName();
                                    if (str5 != null) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    anonymousClass2.L$0 = actionExecutor4;
                                    anonymousClass2.L$1 = origin3;
                                    anonymousClass2.L$2 = followUp5;
                                    anonymousClass2.L$3 = guardScope7;
                                    anonymousClass2.L$4 = verb5;
                                    anonymousClass2.L$5 = objectRef8;
                                    anonymousClass2.L$6 = objectRef11;
                                    anonymousClass2.L$7 = jsonObject5;
                                    anonymousClass2.L$8 = originPolicy2;
                                    anonymousClass2.L$9 = list7;
                                    anonymousClass2.L$10 = decision3;
                                    anonymousClass2.L$11 = str5;
                                    anonymousClass2.Z$0 = z11;
                                    jsonObject9 = jsonObject5;
                                    anonymousClass2.Z$1 = z16;
                                    actionExecutor7 = actionExecutor4;
                                    anonymousClass2.J$0 = j;
                                    anonymousClass2.I$0 = i;
                                    anonymousClass2.label = 10;
                                    objBeforeWrite$core = toolDispatcher.beforeWrite$core(name3, z19, anonymousClass2);
                                    obj11 = obj9;
                                    if (objBeforeWrite$core == obj11) {
                                        return obj11;
                                    }
                                    z17 = z16;
                                    none = (Paced) objBeforeWrite$core;
                                    origin7 = origin3;
                                    objectRef12 = objectRef11;
                                    verb6 = verb5;
                                    guardScope8 = guardScope7;
                                    followUp6 = followUp5;
                                    jsonObject8 = jsonObject9;
                                    actionExecutor = actionExecutor7;
                                    list9 = list7;
                                    z18 = z11;
                                    objectRef13 = objectRef8;
                                } else {
                                    JsonObject jsonObject16 = jsonObject5;
                                    ActionExecutor actionExecutor9 = actionExecutor4;
                                    obj11 = obj9;
                                    none = Paced.INSTANCE.getNONE();
                                    z17 = z16;
                                    origin7 = origin3;
                                    objectRef12 = objectRef11;
                                    verb6 = verb5;
                                    guardScope8 = guardScope7;
                                    followUp6 = followUp5;
                                    jsonObject8 = jsonObject16;
                                    actionExecutor = actionExecutor9;
                                    list9 = list7;
                                    z18 = z11;
                                    objectRef13 = objectRef8;
                                }
                                stop = none.getStop();
                                if (stop != null) {
                                    Part.ToolCall toolCall4 = (Part.ToolCall) objectRef13.element;
                                    JsonObject jsonObject17 = (JsonObject) objectRef12.element;
                                    if (z18) {
                                        z24 = true;
                                    } else {
                                        z24 = false;
                                    }
                                    Step step4 = new Step(toolCall4, jsonObject17, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 11;
                                    objRan3 = actionExecutor.ran(step4, anonymousClass2);
                                    if (objRan3 == obj11) {
                                        return obj11;
                                    }
                                    return objRan3;
                                }
                                if (z17) {
                                    actionExecutor.guards.noteAction();
                                    actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                                }
                                Part.ToolCall toolCall5 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject18 = (JsonObject) objectRef12.element;
                                if (z17) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                if (z18) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (decision3 instanceof Decision.Traced) {
                                    traced = (Decision.Traced) decision3;
                                } else {
                                    traced = null;
                                }
                                if (traced != null) {
                                    detail = traced.getDetail();
                                } else {
                                    detail = null;
                                }
                                long waitMs = j + none.getWaitMs();
                                int idleScrolls = none.getIdleScrolls();
                                if (str5 != null) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                step = new Step(toolCall5, jsonObject18, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs, idleScrolls, z23, 1024, null);
                                if (str5 != null) {
                                    actionExecutor.tools.outwardStart(str5);
                                    Unit unit = Unit.INSTANCE;
                                }
                                booleanRef = new Ref.BooleanRef();
                                try {
                                    if (originPolicy2.getActionCapMs() != null) {
                                        NonCancellable nonCancellable = NonCancellable.INSTANCE;
                                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$1 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                                        anonymousClass2.L$0 = actionExecutor;
                                        anonymousClass2.L$1 = objectRef13;
                                        anonymousClass2.L$2 = str5;
                                        anonymousClass2.L$3 = booleanRef;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.L$5 = null;
                                        anonymousClass2.L$6 = null;
                                        anonymousClass2.L$7 = null;
                                        anonymousClass2.L$8 = null;
                                        anonymousClass2.L$9 = null;
                                        anonymousClass2.L$10 = null;
                                        anonymousClass2.L$11 = null;
                                        anonymousClass2.I$0 = i;
                                        anonymousClass2.label = 13;
                                        objWithContext = BuildersKt.withContext(nonCancellable, actionExecutor$aimed$outcome$1, anonymousClass2);
                                        if (objWithContext == obj11) {
                                            return obj11;
                                        }
                                        i2 = i;
                                        str = str5;
                                        booleanRef2 = booleanRef;
                                        actionOutcome = (ActionOutcome) objWithContext;
                                        booleanRef4 = booleanRef2;
                                        actionOutcome2 = actionOutcome;
                                        if (i2 != 0) {
                                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                        }
                                        if (str != null) {
                                            booleanRef4.element = true;
                                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                            break;
                                        }
                                        if (str != null) {
                                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        return actionOutcome2;
                                    }
                                    anonymousClass2.L$0 = actionExecutor;
                                    anonymousClass2.L$1 = objectRef13;
                                    anonymousClass2.L$2 = str5;
                                    anonymousClass2.L$3 = booleanRef;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.I$0 = i;
                                    anonymousClass2.label = 12;
                                    objWithContext = actionExecutor.ran(step, anonymousClass2);
                                    if (objWithContext == obj11) {
                                        return obj11;
                                    }
                                    i2 = i;
                                    str = str5;
                                    booleanRef3 = booleanRef;
                                    actionOutcome = (ActionOutcome) objWithContext;
                                    booleanRef4 = booleanRef3;
                                    actionOutcome2 = actionOutcome;
                                    if (i2 != 0 && (actionOutcome2 instanceof ActionOutcome.Ran)) {
                                        actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                    }
                                    if (str != null && (actionOutcome2 instanceof ActionOutcome.Ran) && !Intrinsics.areEqual(((ActionOutcome.Ran) actionOutcome2).getExec().getContent().get((Object) str2), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                                        booleanRef4.element = true;
                                        actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                        break;
                                    }
                                    if (str != null) {
                                        actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                    return actionOutcome2;
                                } catch (Throwable th) {
                                    th = th;
                                    booleanRef4 = booleanRef;
                                    str = str5;
                                    if (str != null) {
                                        actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    throw th;
                                }
                            }
                            z16 = z12;
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher2 = actionExecutor4.tools;
                                String name4 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher2.beforeWrite$core(name4, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject19 = jsonObject5;
                                ActionExecutor actionExecutor10 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject19;
                                actionExecutor = actionExecutor10;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall6 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject110 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step5 = new Step(toolCall6, jsonObject110, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step5, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall7 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject111 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs2 = j + none.getWaitMs();
                            int idleScrolls2 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall7, jsonObject111, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs2, idleScrolls2, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit5 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$2 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable2, actionExecutor$aimed$outcome$2, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit7 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass4 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass4, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef16 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list12 = list5;
                            objectRef11 = objectRef16;
                            OriginPolicy originPolicy6 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy6;
                            z14 = z9;
                            list8 = list12;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall8 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject112 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step6 = new Step(toolCall8, jsonObject112, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step6, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor11 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor11;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher3 = actionExecutor4.tools;
                            String name5 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher3.beforeWrite$core(name5, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject113 = jsonObject5;
                            ActionExecutor actionExecutor12 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject113;
                            actionExecutor = actionExecutor12;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall9 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject114 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step7 = new Step(toolCall9, jsonObject114, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step7, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall10 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject115 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs3 = j + none.getWaitMs();
                        int idleScrolls3 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall10, jsonObject115, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs3, idleScrolls3, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit8 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit9 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$3 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable3, actionExecutor$aimed$outcome$3, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit10 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 1:
                        z2 = anonymousClass2.Z$0;
                        jsonObject2 = null;
                        objectRef2 = (Ref.ObjectRef) anonymousClass2.L$6;
                        objectRef = (Ref.ObjectRef) anonymousClass2.L$5;
                        verb2 = (Verb) anonymousClass2.L$4;
                        guardScope2 = (GuardScope) anonymousClass2.L$3;
                        followUp2 = (FollowUp) anonymousClass2.L$2;
                        origin2 = (Origin) anonymousClass2.L$1;
                        actionExecutor2 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        Interfaces interfaces3 = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                        AgentTool agentToolDeclared$core3 = actionExecutor2.tools.declared$core(((Part.ToolCall) objectRef.element).getName());
                        JsonObject jsonObject116 = (JsonObject) objectRef2.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin2;
                        anonymousClass2.L$2 = followUp2;
                        anonymousClass2.L$3 = guardScope2;
                        anonymousClass2.L$4 = verb2;
                        anonymousClass2.L$5 = objectRef;
                        anonymousClass2.L$6 = objectRef2;
                        anonymousClass2.Z$0 = z2;
                        z3 = z2;
                        anonymousClass2.label = 2;
                        objDescribed = interfaces3.described(agentToolDeclared$core3, jsonObject116, anonymousClass2);
                        if (objDescribed == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        jsonObject3 = jsonObject2;
                        followUp3 = followUp2;
                        z4 = z3;
                        objectRef3 = objectRef;
                        origin3 = origin2;
                        verb3 = verb2;
                        GuardScope guardScope10 = guardScope2;
                        objectRef4 = objectRef2;
                        guardScope3 = guardScope10;
                        described = (Described) objDescribed;
                        if (described instanceof Described.Failed) {
                            Part.ToolCall toolCall11 = (Part.ToolCall) objectRef3.element;
                            JsonObject jsonObject117 = (JsonObject) objectRef4.element;
                            List listEmptyList2 = CollectionsKt.emptyList();
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Step step8 = new Step(toolCall11, jsonObject117, origin3, listEmptyList2, false, z5, verb3, null, followUp3, guardScope3, ((Described.Failed) described).getResult(), null, 0L, 0, false, 30720, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.label = 3;
                            objRan = actionExecutor2.ran(step8, anonymousClass2);
                            if (objRan == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objRan;
                        }
                        if (described instanceof Described.Resolved) {
                            objectRef4.element = ((Described.Resolved) described).getArgs();
                            objectRef3.element = Part.ToolCall.copy$default((Part.ToolCall) objectRef3.element, null, null, ((Described.Resolved) described).getArgs().toString(), null, 11, null);
                            note = ((Described.Resolved) described).getNote();
                        } else {
                            if (described != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            note = jsonObject3;
                        }
                        policy = origin3.getPolicy();
                        if (guardScope3 == null) {
                            guardScope4 = null;
                        } else {
                            guardScope4 = null;
                        }
                        if (z4) {
                            listBeforeAction$default = CollectionsKt.emptyList();
                        } else if (guardScope4 != null) {
                            listBeforeAction$default = actionExecutor2.guards.beforeAction(((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), guardScope4);
                        } else {
                            listBeforeAction$default = OperationGuards.beforeAction$default(actionExecutor2.guards, ((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), null, 8, null);
                        }
                        list = listBeforeAction$default;
                        if (actionExecutor2.guards.getStop() != null) {
                            return actionExecutor2.refuse("guard_stopped", origin3, list);
                        }
                        if (!policy.getStopOnGuardWarning()) {
                            break;
                        }
                        zWritesScreen = actionExecutor2.tools.writesScreen(((Part.ToolCall) objectRef3.element).getName());
                        if (zWritesScreen) {
                            break;
                        }
                        obj = coroutine_suspended;
                        ConfirmDecision confirmDecision3 = actionExecutor2.decision;
                        String name6 = ((Part.ToolCall) objectRef3.element).getName();
                        Object obj13 = obj;
                        JsonObject jsonObject118 = (JsonObject) objectRef4.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin3;
                        anonymousClass2.L$2 = followUp3;
                        anonymousClass2.L$3 = guardScope3;
                        anonymousClass2.L$4 = verb3;
                        anonymousClass2.L$5 = objectRef3;
                        anonymousClass2.L$6 = objectRef4;
                        anonymousClass2.L$7 = note;
                        anonymousClass2.L$8 = policy;
                        anonymousClass2.L$9 = list;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.Z$1 = zWritesScreen;
                        list3 = list;
                        anonymousClass2.label = 5;
                        objJudge = confirmDecision3.judge(name6, jsonObject118, origin3, anonymousClass2);
                        obj2 = obj13;
                        if (objJudge == obj2) {
                            return obj2;
                        }
                        followUp4 = followUp3;
                        guardScope6 = guardScope3;
                        list4 = list3;
                        JsonObject jsonObject119 = note;
                        originPolicy2 = policy;
                        actionExecutor4 = actionExecutor2;
                        verb4 = verb3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef4;
                        jsonObject4 = jsonObject119;
                        decision = (Decision) objJudge;
                        if (decision instanceof Decision.Required) {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        } else {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        }
                        if (ask != null) {
                            z8 = z4;
                            irreversible = new Irreversible(ask.getAction(), ask.getContent());
                            if (decision instanceof Decision.Required) {
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp4;
                                anonymousClass2.L$3 = guardScope6;
                                anonymousClass2.L$4 = verb4;
                                anonymousClass2.L$5 = objectRef5;
                                anonymousClass2.L$6 = objectRef6;
                                anonymousClass2.L$7 = jsonObject4;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list4;
                                anonymousClass2.L$10 = irreversible;
                                z4 = z8;
                                anonymousClass2.Z$0 = z4;
                                z7 = z6;
                                anonymousClass2.Z$1 = z7;
                                anonymousClass2.label = 6;
                                objApprove = followUp4.approve(ask, anonymousClass2);
                                obj6 = obj3;
                                if (objApprove == obj6) {
                                    return obj6;
                                }
                                List<GuardVerdict> list13 = list4;
                                irreversible2 = irreversible;
                                list6 = list13;
                                toolExecution = (ToolExecution) objApprove;
                                obj5 = obj6;
                                Irreversible irreversible4 = irreversible2;
                                list4 = list6;
                                irreversible = irreversible4;
                                FollowUp followUp10 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp10;
                            } else {
                                z7 = z6;
                                obj5 = obj3;
                                z4 = z8;
                                toolExecution = null;
                                FollowUp followUp11 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp11;
                            }
                            if (toolExecution == null) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                            }
                            obj7 = obj5;
                            str3 = str8;
                            str2 = str3;
                            if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                            }
                            ConfirmDecision confirmDecision4 = actionExecutor4.decision;
                            String name7 = ((Part.ToolCall) objectRef10.element).getName();
                            JsonObject jsonObject120 = (JsonObject) objectRef9.element;
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin5;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef10;
                            anonymousClass2.L$6 = objectRef9;
                            anonymousClass2.L$7 = jsonObject6;
                            anonymousClass2.L$8 = originPolicy3;
                            anonymousClass2.L$9 = list4;
                            actionExecutor5 = actionExecutor4;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = z7;
                            anonymousClass2.label = 7;
                            objJudge2 = confirmDecision4.judge(name7, jsonObject120, origin5, anonymousClass2);
                            obj4 = obj7;
                            if (objJudge2 == obj4) {
                                return obj4;
                            }
                            actionExecutor4 = actionExecutor5;
                            objectRef7 = objectRef9;
                            decision2 = (Decision) objJudge2;
                            jsonObject5 = jsonObject6;
                            originPolicy2 = originPolicy3;
                            origin3 = origin5;
                            objectRef8 = objectRef10;
                            list5 = list4;
                        } else {
                            z7 = z6;
                            obj4 = obj3;
                            str2 = str8;
                            jsonObject5 = jsonObject4;
                            objectRef7 = objectRef6;
                            decision2 = decision;
                            list5 = list4;
                            FollowUp followUp12 = followUp4;
                            objectRef8 = objectRef5;
                            verb5 = verb4;
                            guardScope7 = guardScope6;
                            followUp5 = followUp12;
                        }
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass5 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass5, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef17 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list14 = list5;
                                objectRef11 = objectRef17;
                                OriginPolicy originPolicy7 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy7;
                                z14 = z9;
                                list8 = list14;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall12 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject1110 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step9 = new Step(toolCall12, jsonObject1110, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step9, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor13 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor13;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher4 = actionExecutor4.tools;
                                String name8 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher4.beforeWrite$core(name8, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject1111 = jsonObject5;
                                ActionExecutor actionExecutor14 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject1111;
                                actionExecutor = actionExecutor14;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall13 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject1112 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step10 = new Step(toolCall13, jsonObject1112, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step10, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall14 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject1113 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs4 = j + none.getWaitMs();
                            int idleScrolls4 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall14, jsonObject1113, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs4, idleScrolls4, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit11 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit12 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$4 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable4, actionExecutor$aimed$outcome$4, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit13 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass6 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass6, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef18 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list15 = list5;
                            objectRef11 = objectRef18;
                            OriginPolicy originPolicy8 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy8;
                            z14 = z9;
                            list8 = list15;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall15 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject1114 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step11 = new Step(toolCall15, jsonObject1114, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step11, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor15 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor15;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher5 = actionExecutor4.tools;
                            String name9 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher5.beforeWrite$core(name9, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject1115 = jsonObject5;
                            ActionExecutor actionExecutor16 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject1115;
                            actionExecutor = actionExecutor16;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall16 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject1116 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step12 = new Step(toolCall16, jsonObject1116, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step12, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall17 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject1117 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs5 = j + none.getWaitMs();
                        int idleScrolls5 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall17, jsonObject1117, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs5, idleScrolls5, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit14 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit15 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable5 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$5 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable5, actionExecutor$aimed$outcome$5, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit16 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 2:
                        boolean z25 = anonymousClass2.Z$0;
                        Ref.ObjectRef objectRef19 = (Ref.ObjectRef) anonymousClass2.L$6;
                        Ref.ObjectRef objectRef20 = (Ref.ObjectRef) anonymousClass2.L$5;
                        Verb verb7 = (Verb) anonymousClass2.L$4;
                        GuardScope guardScope11 = (GuardScope) anonymousClass2.L$3;
                        FollowUp followUp13 = (FollowUp) anonymousClass2.L$2;
                        Origin origin8 = (Origin) anonymousClass2.L$1;
                        actionExecutor2 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        jsonObject3 = null;
                        followUp3 = followUp13;
                        z4 = z25;
                        objDescribed = objWithContext;
                        objectRef3 = objectRef20;
                        origin3 = origin8;
                        verb3 = verb7;
                        objectRef4 = objectRef19;
                        guardScope3 = guardScope11;
                        described = (Described) objDescribed;
                        if (described instanceof Described.Failed) {
                            Part.ToolCall toolCall18 = (Part.ToolCall) objectRef3.element;
                            JsonObject jsonObject1118 = (JsonObject) objectRef4.element;
                            List listEmptyList3 = CollectionsKt.emptyList();
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Step step13 = new Step(toolCall18, jsonObject1118, origin3, listEmptyList3, false, z5, verb3, null, followUp3, guardScope3, ((Described.Failed) described).getResult(), null, 0L, 0, false, 30720, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.label = 3;
                            objRan = actionExecutor2.ran(step13, anonymousClass2);
                            if (objRan == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objRan;
                        }
                        if (described instanceof Described.Resolved) {
                            objectRef4.element = ((Described.Resolved) described).getArgs();
                            objectRef3.element = Part.ToolCall.copy$default((Part.ToolCall) objectRef3.element, null, null, ((Described.Resolved) described).getArgs().toString(), null, 11, null);
                            note = ((Described.Resolved) described).getNote();
                        } else {
                            if (described != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            note = jsonObject3;
                        }
                        policy = origin3.getPolicy();
                        if (guardScope3 == null) {
                            guardScope4 = null;
                        } else {
                            guardScope4 = null;
                        }
                        if (z4) {
                            listBeforeAction$default = CollectionsKt.emptyList();
                        } else if (guardScope4 != null) {
                            listBeforeAction$default = actionExecutor2.guards.beforeAction(((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), guardScope4);
                        } else {
                            listBeforeAction$default = OperationGuards.beforeAction$default(actionExecutor2.guards, ((Part.ToolCall) objectRef3.element).getName(), (JsonObject) objectRef4.element, CollectionsKt.contains(FingerprintsKt.getDIAGNOSTIC_VERBS(), verb3), null, 8, null);
                        }
                        list = listBeforeAction$default;
                        if (actionExecutor2.guards.getStop() != null) {
                            return actionExecutor2.refuse("guard_stopped", origin3, list);
                        }
                        if (!policy.getStopOnGuardWarning()) {
                            break;
                        }
                        zWritesScreen = actionExecutor2.tools.writesScreen(((Part.ToolCall) objectRef3.element).getName());
                        if (zWritesScreen) {
                            break;
                        }
                        obj = coroutine_suspended;
                        ConfirmDecision confirmDecision5 = actionExecutor2.decision;
                        String name10 = ((Part.ToolCall) objectRef3.element).getName();
                        Object obj14 = obj;
                        JsonObject jsonObject1119 = (JsonObject) objectRef4.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin3;
                        anonymousClass2.L$2 = followUp3;
                        anonymousClass2.L$3 = guardScope3;
                        anonymousClass2.L$4 = verb3;
                        anonymousClass2.L$5 = objectRef3;
                        anonymousClass2.L$6 = objectRef4;
                        anonymousClass2.L$7 = note;
                        anonymousClass2.L$8 = policy;
                        anonymousClass2.L$9 = list;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.Z$1 = zWritesScreen;
                        list3 = list;
                        anonymousClass2.label = 5;
                        objJudge = confirmDecision5.judge(name10, jsonObject1119, origin3, anonymousClass2);
                        obj2 = obj14;
                        if (objJudge == obj2) {
                            return obj2;
                        }
                        followUp4 = followUp3;
                        guardScope6 = guardScope3;
                        list4 = list3;
                        JsonObject jsonObject1120 = note;
                        originPolicy2 = policy;
                        actionExecutor4 = actionExecutor2;
                        verb4 = verb3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef4;
                        jsonObject4 = jsonObject1120;
                        decision = (Decision) objJudge;
                        if (decision instanceof Decision.Required) {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        } else {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        }
                        if (ask != null) {
                            z8 = z4;
                            irreversible = new Irreversible(ask.getAction(), ask.getContent());
                            if (decision instanceof Decision.Required) {
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp4;
                                anonymousClass2.L$3 = guardScope6;
                                anonymousClass2.L$4 = verb4;
                                anonymousClass2.L$5 = objectRef5;
                                anonymousClass2.L$6 = objectRef6;
                                anonymousClass2.L$7 = jsonObject4;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list4;
                                anonymousClass2.L$10 = irreversible;
                                z4 = z8;
                                anonymousClass2.Z$0 = z4;
                                z7 = z6;
                                anonymousClass2.Z$1 = z7;
                                anonymousClass2.label = 6;
                                objApprove = followUp4.approve(ask, anonymousClass2);
                                obj6 = obj3;
                                if (objApprove == obj6) {
                                    return obj6;
                                }
                                List<GuardVerdict> list16 = list4;
                                irreversible2 = irreversible;
                                list6 = list16;
                                toolExecution = (ToolExecution) objApprove;
                                obj5 = obj6;
                                Irreversible irreversible5 = irreversible2;
                                list4 = list6;
                                irreversible = irreversible5;
                                FollowUp followUp14 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp14;
                            } else {
                                z7 = z6;
                                obj5 = obj3;
                                z4 = z8;
                                toolExecution = null;
                                FollowUp followUp15 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp15;
                            }
                            if (toolExecution == null) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                            }
                            obj7 = obj5;
                            str3 = str8;
                            str2 = str3;
                            if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                            }
                            ConfirmDecision confirmDecision6 = actionExecutor4.decision;
                            String name11 = ((Part.ToolCall) objectRef10.element).getName();
                            JsonObject jsonObject121 = (JsonObject) objectRef9.element;
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin5;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef10;
                            anonymousClass2.L$6 = objectRef9;
                            anonymousClass2.L$7 = jsonObject6;
                            anonymousClass2.L$8 = originPolicy3;
                            anonymousClass2.L$9 = list4;
                            actionExecutor5 = actionExecutor4;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = z7;
                            anonymousClass2.label = 7;
                            objJudge2 = confirmDecision6.judge(name11, jsonObject121, origin5, anonymousClass2);
                            obj4 = obj7;
                            if (objJudge2 == obj4) {
                                return obj4;
                            }
                            actionExecutor4 = actionExecutor5;
                            objectRef7 = objectRef9;
                            decision2 = (Decision) objJudge2;
                            jsonObject5 = jsonObject6;
                            originPolicy2 = originPolicy3;
                            origin3 = origin5;
                            objectRef8 = objectRef10;
                            list5 = list4;
                        } else {
                            z7 = z6;
                            obj4 = obj3;
                            str2 = str8;
                            jsonObject5 = jsonObject4;
                            objectRef7 = objectRef6;
                            decision2 = decision;
                            list5 = list4;
                            FollowUp followUp16 = followUp4;
                            objectRef8 = objectRef5;
                            verb5 = verb4;
                            guardScope7 = guardScope6;
                            followUp5 = followUp16;
                        }
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass7 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass7, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef110 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list17 = list5;
                                objectRef11 = objectRef110;
                                OriginPolicy originPolicy9 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy9;
                                z14 = z9;
                                list8 = list17;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall19 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject11110 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step14 = new Step(toolCall19, jsonObject11110, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step14, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor17 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor17;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher6 = actionExecutor4.tools;
                                String name12 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher6.beforeWrite$core(name12, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject11111 = jsonObject5;
                                ActionExecutor actionExecutor18 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject11111;
                                actionExecutor = actionExecutor18;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall110 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject11112 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step15 = new Step(toolCall110, jsonObject11112, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step15, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall111 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject11113 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs6 = j + none.getWaitMs();
                            int idleScrolls6 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall111, jsonObject11113, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs6, idleScrolls6, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit17 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit18 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable6 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$6 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable6, actionExecutor$aimed$outcome$6, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit19 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass8 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass8, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef111 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list18 = list5;
                            objectRef11 = objectRef111;
                            OriginPolicy originPolicy10 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy10;
                            z14 = z9;
                            list8 = list18;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall112 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject11114 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step16 = new Step(toolCall112, jsonObject11114, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step16, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor19 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor19;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher7 = actionExecutor4.tools;
                            String name13 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher7.beforeWrite$core(name13, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject11115 = jsonObject5;
                            ActionExecutor actionExecutor110 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject11115;
                            actionExecutor = actionExecutor110;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall113 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject11116 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step17 = new Step(toolCall113, jsonObject11116, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step17, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall114 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject11117 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs7 = j + none.getWaitMs();
                        int idleScrolls7 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall114, jsonObject11117, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs7, idleScrolls7, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit110 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit111 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable7 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$7 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable7, actionExecutor$aimed$outcome$7, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit112 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 3:
                        ResultKt.throwOnFailure(objWithContext);
                        return objWithContext;
                    case 4:
                        boolean z26 = anonymousClass2.Z$1;
                        z4 = anonymousClass2.Z$0;
                        list2 = (List) anonymousClass2.L$9;
                        originPolicy = (OriginPolicy) anonymousClass2.L$8;
                        note = (JsonObject) anonymousClass2.L$7;
                        objectRef4 = (Ref.ObjectRef) anonymousClass2.L$6;
                        objectRef3 = (Ref.ObjectRef) anonymousClass2.L$5;
                        verb3 = (Verb) anonymousClass2.L$4;
                        guardScope5 = (GuardScope) anonymousClass2.L$3;
                        followUp3 = (FollowUp) anonymousClass2.L$2;
                        origin4 = (Origin) anonymousClass2.L$1;
                        actionExecutor3 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        zWritesScreen = z26;
                        str8 = "ok";
                        obj = coroutine_suspended;
                        list = list2;
                        guardScope3 = guardScope5;
                        actionExecutor2 = actionExecutor3;
                        policy = originPolicy;
                        origin3 = origin4;
                        ConfirmDecision confirmDecision7 = actionExecutor2.decision;
                        String name14 = ((Part.ToolCall) objectRef3.element).getName();
                        Object obj15 = obj;
                        JsonObject jsonObject11118 = (JsonObject) objectRef4.element;
                        anonymousClass2.L$0 = actionExecutor2;
                        anonymousClass2.L$1 = origin3;
                        anonymousClass2.L$2 = followUp3;
                        anonymousClass2.L$3 = guardScope3;
                        anonymousClass2.L$4 = verb3;
                        anonymousClass2.L$5 = objectRef3;
                        anonymousClass2.L$6 = objectRef4;
                        anonymousClass2.L$7 = note;
                        anonymousClass2.L$8 = policy;
                        anonymousClass2.L$9 = list;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.Z$1 = zWritesScreen;
                        list3 = list;
                        anonymousClass2.label = 5;
                        objJudge = confirmDecision7.judge(name14, jsonObject11118, origin3, anonymousClass2);
                        obj2 = obj15;
                        if (objJudge == obj2) {
                            return obj2;
                        }
                        followUp4 = followUp3;
                        guardScope6 = guardScope3;
                        list4 = list3;
                        JsonObject jsonObject1121 = note;
                        originPolicy2 = policy;
                        actionExecutor4 = actionExecutor2;
                        verb4 = verb3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef4;
                        jsonObject4 = jsonObject1121;
                        decision = (Decision) objJudge;
                        if (decision instanceof Decision.Required) {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        } else {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        }
                        if (ask != null) {
                            z8 = z4;
                            irreversible = new Irreversible(ask.getAction(), ask.getContent());
                            if (decision instanceof Decision.Required) {
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp4;
                                anonymousClass2.L$3 = guardScope6;
                                anonymousClass2.L$4 = verb4;
                                anonymousClass2.L$5 = objectRef5;
                                anonymousClass2.L$6 = objectRef6;
                                anonymousClass2.L$7 = jsonObject4;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list4;
                                anonymousClass2.L$10 = irreversible;
                                z4 = z8;
                                anonymousClass2.Z$0 = z4;
                                z7 = z6;
                                anonymousClass2.Z$1 = z7;
                                anonymousClass2.label = 6;
                                objApprove = followUp4.approve(ask, anonymousClass2);
                                obj6 = obj3;
                                if (objApprove == obj6) {
                                    return obj6;
                                }
                                List<GuardVerdict> list19 = list4;
                                irreversible2 = irreversible;
                                list6 = list19;
                                toolExecution = (ToolExecution) objApprove;
                                obj5 = obj6;
                                Irreversible irreversible6 = irreversible2;
                                list4 = list6;
                                irreversible = irreversible6;
                                FollowUp followUp17 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp17;
                            } else {
                                z7 = z6;
                                obj5 = obj3;
                                z4 = z8;
                                toolExecution = null;
                                FollowUp followUp18 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp18;
                            }
                            if (toolExecution == null) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                            }
                            obj7 = obj5;
                            str3 = str8;
                            str2 = str3;
                            if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                            }
                            ConfirmDecision confirmDecision8 = actionExecutor4.decision;
                            String name15 = ((Part.ToolCall) objectRef10.element).getName();
                            JsonObject jsonObject122 = (JsonObject) objectRef9.element;
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin5;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef10;
                            anonymousClass2.L$6 = objectRef9;
                            anonymousClass2.L$7 = jsonObject6;
                            anonymousClass2.L$8 = originPolicy3;
                            anonymousClass2.L$9 = list4;
                            actionExecutor5 = actionExecutor4;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = z7;
                            anonymousClass2.label = 7;
                            objJudge2 = confirmDecision8.judge(name15, jsonObject122, origin5, anonymousClass2);
                            obj4 = obj7;
                            if (objJudge2 == obj4) {
                                return obj4;
                            }
                            actionExecutor4 = actionExecutor5;
                            objectRef7 = objectRef9;
                            decision2 = (Decision) objJudge2;
                            jsonObject5 = jsonObject6;
                            originPolicy2 = originPolicy3;
                            origin3 = origin5;
                            objectRef8 = objectRef10;
                            list5 = list4;
                        } else {
                            z7 = z6;
                            obj4 = obj3;
                            str2 = str8;
                            jsonObject5 = jsonObject4;
                            objectRef7 = objectRef6;
                            decision2 = decision;
                            list5 = list4;
                            FollowUp followUp19 = followUp4;
                            objectRef8 = objectRef5;
                            verb5 = verb4;
                            guardScope7 = guardScope6;
                            followUp5 = followUp19;
                        }
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass9 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass9, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef112 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list110 = list5;
                                objectRef11 = objectRef112;
                                OriginPolicy originPolicy11 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy11;
                                z14 = z9;
                                list8 = list110;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall115 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject11119 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step18 = new Step(toolCall115, jsonObject11119, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step18, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor111 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor111;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher8 = actionExecutor4.tools;
                                String name16 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher8.beforeWrite$core(name16, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject111110 = jsonObject5;
                                ActionExecutor actionExecutor112 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject111110;
                                actionExecutor = actionExecutor112;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall116 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject111111 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step19 = new Step(toolCall116, jsonObject111111, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step19, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall117 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject111112 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs8 = j + none.getWaitMs();
                            int idleScrolls8 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall117, jsonObject111112, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs8, idleScrolls8, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit113 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit114 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable8 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$8 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable8, actionExecutor$aimed$outcome$8, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit115 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass10 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass10, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef113 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list111 = list5;
                            objectRef11 = objectRef113;
                            OriginPolicy originPolicy12 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy12;
                            z14 = z9;
                            list8 = list111;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall118 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject111113 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step110 = new Step(toolCall118, jsonObject111113, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step110, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor113 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor113;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher9 = actionExecutor4.tools;
                            String name17 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher9.beforeWrite$core(name17, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject111114 = jsonObject5;
                            ActionExecutor actionExecutor114 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject111114;
                            actionExecutor = actionExecutor114;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall119 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject111115 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step111 = new Step(toolCall119, jsonObject111115, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step111, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall1110 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject111116 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs9 = j + none.getWaitMs();
                        int idleScrolls9 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall1110, jsonObject111116, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs9, idleScrolls9, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit116 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit117 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable9 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$9 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable9, actionExecutor$aimed$outcome$9, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit118 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 5:
                        boolean z27 = anonymousClass2.Z$1;
                        z4 = anonymousClass2.Z$0;
                        list4 = (List) anonymousClass2.L$9;
                        OriginPolicy originPolicy13 = (OriginPolicy) anonymousClass2.L$8;
                        JsonObject jsonObject20 = (JsonObject) anonymousClass2.L$7;
                        Ref.ObjectRef objectRef21 = (Ref.ObjectRef) anonymousClass2.L$6;
                        Ref.ObjectRef objectRef22 = (Ref.ObjectRef) anonymousClass2.L$5;
                        Verb verb8 = (Verb) anonymousClass2.L$4;
                        GuardScope guardScope12 = (GuardScope) anonymousClass2.L$3;
                        FollowUp followUp20 = (FollowUp) anonymousClass2.L$2;
                        Origin origin9 = (Origin) anonymousClass2.L$1;
                        actionExecutor4 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        zWritesScreen = z27;
                        str8 = "ok";
                        obj2 = coroutine_suspended;
                        objJudge = objWithContext;
                        originPolicy2 = originPolicy13;
                        origin3 = origin9;
                        followUp4 = followUp20;
                        guardScope6 = guardScope12;
                        verb4 = verb8;
                        objectRef5 = objectRef22;
                        objectRef6 = objectRef21;
                        jsonObject4 = jsonObject20;
                        decision = (Decision) objJudge;
                        if (decision instanceof Decision.Required) {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        } else {
                            obj3 = obj2;
                            z6 = zWritesScreen;
                            riskApprovalRisk = actionExecutor4.tools.approvalRisk(((Part.ToolCall) objectRef5.element).getName(), (JsonObject) objectRef6.element);
                            if (riskApprovalRisk != null) {
                                ask = riskApprovalRisk.getAsk();
                            } else {
                                ask = null;
                            }
                        }
                        if (ask != null) {
                            z8 = z4;
                            irreversible = new Irreversible(ask.getAction(), ask.getContent());
                            if (decision instanceof Decision.Required) {
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp4;
                                anonymousClass2.L$3 = guardScope6;
                                anonymousClass2.L$4 = verb4;
                                anonymousClass2.L$5 = objectRef5;
                                anonymousClass2.L$6 = objectRef6;
                                anonymousClass2.L$7 = jsonObject4;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list4;
                                anonymousClass2.L$10 = irreversible;
                                z4 = z8;
                                anonymousClass2.Z$0 = z4;
                                z7 = z6;
                                anonymousClass2.Z$1 = z7;
                                anonymousClass2.label = 6;
                                objApprove = followUp4.approve(ask, anonymousClass2);
                                obj6 = obj3;
                                if (objApprove == obj6) {
                                    return obj6;
                                }
                                List<GuardVerdict> list112 = list4;
                                irreversible2 = irreversible;
                                list6 = list112;
                                toolExecution = (ToolExecution) objApprove;
                                obj5 = obj6;
                                Irreversible irreversible7 = irreversible2;
                                list4 = list6;
                                irreversible = irreversible7;
                                FollowUp followUp110 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp110;
                            } else {
                                z7 = z6;
                                obj5 = obj3;
                                z4 = z8;
                                toolExecution = null;
                                FollowUp followUp111 = followUp4;
                                origin5 = origin3;
                                originPolicy3 = originPolicy2;
                                jsonObject6 = jsonObject4;
                                objectRef9 = objectRef6;
                                objectRef10 = objectRef5;
                                verb5 = verb4;
                                guardScope7 = guardScope6;
                                followUp5 = followUp111;
                            }
                            if (toolExecution == null) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                            }
                            obj7 = obj5;
                            str3 = str8;
                            str2 = str3;
                            if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                            }
                            ConfirmDecision confirmDecision9 = actionExecutor4.decision;
                            String name18 = ((Part.ToolCall) objectRef10.element).getName();
                            JsonObject jsonObject123 = (JsonObject) objectRef9.element;
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin5;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef10;
                            anonymousClass2.L$6 = objectRef9;
                            anonymousClass2.L$7 = jsonObject6;
                            anonymousClass2.L$8 = originPolicy3;
                            anonymousClass2.L$9 = list4;
                            actionExecutor5 = actionExecutor4;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = z4;
                            anonymousClass2.Z$1 = z7;
                            anonymousClass2.label = 7;
                            objJudge2 = confirmDecision9.judge(name18, jsonObject123, origin5, anonymousClass2);
                            obj4 = obj7;
                            if (objJudge2 == obj4) {
                                return obj4;
                            }
                            actionExecutor4 = actionExecutor5;
                            objectRef7 = objectRef9;
                            decision2 = (Decision) objJudge2;
                            jsonObject5 = jsonObject6;
                            originPolicy2 = originPolicy3;
                            origin3 = origin5;
                            objectRef8 = objectRef10;
                            list5 = list4;
                        } else {
                            z7 = z6;
                            obj4 = obj3;
                            str2 = str8;
                            jsonObject5 = jsonObject4;
                            objectRef7 = objectRef6;
                            decision2 = decision;
                            list5 = list4;
                            FollowUp followUp112 = followUp4;
                            objectRef8 = objectRef5;
                            verb5 = verb4;
                            guardScope7 = guardScope6;
                            followUp5 = followUp112;
                        }
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass11 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass11, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef114 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list113 = list5;
                                objectRef11 = objectRef114;
                                OriginPolicy originPolicy14 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy14;
                                z14 = z9;
                                list8 = list113;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall1111 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject111117 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step112 = new Step(toolCall1111, jsonObject111117, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step112, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor115 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor115;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher10 = actionExecutor4.tools;
                                String name19 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher10.beforeWrite$core(name19, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject111118 = jsonObject5;
                                ActionExecutor actionExecutor116 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject111118;
                                actionExecutor = actionExecutor116;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall1112 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject111119 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step113 = new Step(toolCall1112, jsonObject111119, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step113, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall1113 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject1111110 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs10 = j + none.getWaitMs();
                            int idleScrolls10 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall1113, jsonObject1111110, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs10, idleScrolls10, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit119 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit1110 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable10 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$10 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable10, actionExecutor$aimed$outcome$10, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit1111 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass12 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass12, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef115 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list114 = list5;
                            objectRef11 = objectRef115;
                            OriginPolicy originPolicy15 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy15;
                            z14 = z9;
                            list8 = list114;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall1114 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject1111111 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step114 = new Step(toolCall1114, jsonObject1111111, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step114, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor117 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor117;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher11 = actionExecutor4.tools;
                            String name110 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher11.beforeWrite$core(name110, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject1111112 = jsonObject5;
                            ActionExecutor actionExecutor118 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject1111112;
                            actionExecutor = actionExecutor118;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall1115 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject1111113 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step115 = new Step(toolCall1115, jsonObject1111113, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step115, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall1116 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject1111114 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs11 = j + none.getWaitMs();
                        int idleScrolls11 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall1116, jsonObject1111114, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs11, idleScrolls11, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit1112 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit1113 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable11 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$11 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable11, actionExecutor$aimed$outcome$11, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit1114 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 6:
                        boolean z28 = anonymousClass2.Z$1;
                        z4 = anonymousClass2.Z$0;
                        irreversible2 = (Irreversible) anonymousClass2.L$10;
                        List<GuardVerdict> list20 = (List) anonymousClass2.L$9;
                        originPolicy2 = (OriginPolicy) anonymousClass2.L$8;
                        jsonObject4 = (JsonObject) anonymousClass2.L$7;
                        objectRef6 = (Ref.ObjectRef) anonymousClass2.L$6;
                        objectRef5 = (Ref.ObjectRef) anonymousClass2.L$5;
                        verb4 = (Verb) anonymousClass2.L$4;
                        guardScope6 = (GuardScope) anonymousClass2.L$3;
                        followUp4 = (FollowUp) anonymousClass2.L$2;
                        Origin origin10 = (Origin) anonymousClass2.L$1;
                        actionExecutor4 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        obj6 = coroutine_suspended;
                        objApprove = objWithContext;
                        str8 = "ok";
                        list6 = list20;
                        z7 = z28;
                        origin3 = origin10;
                        toolExecution = (ToolExecution) objApprove;
                        obj5 = obj6;
                        Irreversible irreversible8 = irreversible2;
                        list4 = list6;
                        irreversible = irreversible8;
                        FollowUp followUp113 = followUp4;
                        origin5 = origin3;
                        originPolicy3 = originPolicy2;
                        jsonObject6 = jsonObject4;
                        objectRef9 = objectRef6;
                        objectRef10 = objectRef5;
                        verb5 = verb4;
                        guardScope7 = guardScope6;
                        followUp5 = followUp113;
                        if (toolExecution == null) {
                            return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, new ToolExecution(Refusals.INSTANCE.unavailable(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null), followUp5, "approval_unavailable");
                        }
                        obj7 = obj5;
                        str3 = str8;
                        str2 = str3;
                        if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str3), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            return actionExecutor4.declined((Part.ToolCall) objectRef10.element, (JsonObject) objectRef9.element, origin5, list4, irreversible, toolExecution, followUp5, "confirmation_declined");
                        }
                        ConfirmDecision confirmDecision10 = actionExecutor4.decision;
                        String name111 = ((Part.ToolCall) objectRef10.element).getName();
                        JsonObject jsonObject124 = (JsonObject) objectRef9.element;
                        anonymousClass2.L$0 = actionExecutor4;
                        anonymousClass2.L$1 = origin5;
                        anonymousClass2.L$2 = followUp5;
                        anonymousClass2.L$3 = guardScope7;
                        anonymousClass2.L$4 = verb5;
                        anonymousClass2.L$5 = objectRef10;
                        anonymousClass2.L$6 = objectRef9;
                        anonymousClass2.L$7 = jsonObject6;
                        anonymousClass2.L$8 = originPolicy3;
                        anonymousClass2.L$9 = list4;
                        actionExecutor5 = actionExecutor4;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.Z$0 = z4;
                        anonymousClass2.Z$1 = z7;
                        anonymousClass2.label = 7;
                        objJudge2 = confirmDecision10.judge(name111, jsonObject124, origin5, anonymousClass2);
                        obj4 = obj7;
                        if (objJudge2 == obj4) {
                            return obj4;
                        }
                        actionExecutor4 = actionExecutor5;
                        objectRef7 = objectRef9;
                        decision2 = (Decision) objJudge2;
                        jsonObject5 = jsonObject6;
                        originPolicy2 = originPolicy3;
                        origin3 = origin5;
                        objectRef8 = objectRef10;
                        list5 = list4;
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass13 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass13, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef116 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list115 = list5;
                                objectRef11 = objectRef116;
                                OriginPolicy originPolicy16 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy16;
                                z14 = z9;
                                list8 = list115;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall1117 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject1111115 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step116 = new Step(toolCall1117, jsonObject1111115, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step116, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor119 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor119;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher12 = actionExecutor4.tools;
                                String name112 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher12.beforeWrite$core(name112, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject1111116 = jsonObject5;
                                ActionExecutor actionExecutor1110 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject1111116;
                                actionExecutor = actionExecutor1110;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall1118 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject1111117 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step117 = new Step(toolCall1118, jsonObject1111117, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step117, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall1119 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject1111118 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs12 = j + none.getWaitMs();
                            int idleScrolls12 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall1119, jsonObject1111118, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs12, idleScrolls12, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit1115 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit1116 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable12 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$12 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable12, actionExecutor$aimed$outcome$12, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit1117 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass14 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass14, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef117 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list116 = list5;
                            objectRef11 = objectRef117;
                            OriginPolicy originPolicy17 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy17;
                            z14 = z9;
                            list8 = list116;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall11110 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject1111119 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step118 = new Step(toolCall11110, jsonObject1111119, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step118, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor1111 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor1111;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher13 = actionExecutor4.tools;
                            String name113 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher13.beforeWrite$core(name113, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject11111110 = jsonObject5;
                            ActionExecutor actionExecutor1112 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject11111110;
                            actionExecutor = actionExecutor1112;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall11111 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject11111111 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step119 = new Step(toolCall11111, jsonObject11111111, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step119, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall11112 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject11111112 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs13 = j + none.getWaitMs();
                        int idleScrolls13 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall11112, jsonObject11111112, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs13, idleScrolls13, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit1118 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit1119 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable13 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$13 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable13, actionExecutor$aimed$outcome$13, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit11110 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 7:
                        boolean z29 = anonymousClass2.Z$1;
                        z4 = anonymousClass2.Z$0;
                        list4 = (List) anonymousClass2.L$9;
                        originPolicy3 = (OriginPolicy) anonymousClass2.L$8;
                        jsonObject6 = (JsonObject) anonymousClass2.L$7;
                        objectRef9 = (Ref.ObjectRef) anonymousClass2.L$6;
                        objectRef10 = (Ref.ObjectRef) anonymousClass2.L$5;
                        verb5 = (Verb) anonymousClass2.L$4;
                        guardScope7 = (GuardScope) anonymousClass2.L$3;
                        followUp5 = (FollowUp) anonymousClass2.L$2;
                        origin5 = (Origin) anonymousClass2.L$1;
                        actionExecutor4 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        str2 = "ok";
                        z7 = z29;
                        obj4 = coroutine_suspended;
                        objJudge2 = objWithContext;
                        objectRef7 = objectRef9;
                        decision2 = (Decision) objJudge2;
                        jsonObject5 = jsonObject6;
                        originPolicy2 = originPolicy3;
                        origin3 = origin5;
                        objectRef8 = objectRef10;
                        list5 = list4;
                        if (decision2 instanceof Decision.Required) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Required) decision2).getHit(), null, followUp5);
                        }
                        if (decision2 instanceof Decision.Mismatch) {
                            return actionExecutor4.blocked((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Mismatch) decision2).getHit(), ((Decision.Mismatch) decision2).getReason(), followUp5);
                        }
                        if (decision2 instanceof Decision.Denied) {
                            return actionExecutor4.approvalUnavailable((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, ((Decision.Denied) decision2).getHit(), followUp5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.Unresolved.INSTANCE)) {
                            return actionExecutor4.refuse("target_unresolved", origin3, list5);
                        }
                        if (Intrinsics.areEqual(decision2, Decision.OwnApp.INSTANCE)) {
                            return actionExecutor4.ownApp((Part.ToolCall) objectRef8.element, (JsonObject) objectRef7.element, origin3, list5, followUp5);
                        }
                        outwardSite = actionExecutor4.decision.getOutwardSite();
                        if (outwardSite != null) {
                            obj8 = obj4;
                            z10 = z7;
                            z9 = z4;
                            str4 = outwardSite;
                            lBoxLong = Boxing.boxLong(actionExecutor4.pacing.waitBefore(outwardSite, actionExecutor4.recorder.now()));
                            if (lBoxLong.longValue() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                lBoxLong = null;
                            }
                            if (lBoxLong != null) {
                                jLongValue = lBoxLong.longValue();
                            }
                            if (jLongValue > 0) {
                                AnonymousClass2 anonymousClass15 = new AnonymousClass2(jLongValue, null);
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef7;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list5;
                                anonymousClass2.L$10 = decision2;
                                str6 = str4;
                                anonymousClass2.L$11 = str6;
                                jsonObject7 = jsonObject5;
                                anonymousClass2.Z$0 = z9;
                                anonymousClass2.Z$1 = z10;
                                anonymousClass2.J$0 = jLongValue;
                                anonymousClass2.label = 8;
                                objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass15, anonymousClass2);
                                obj10 = obj8;
                                if (objWaitOrSteer == obj10) {
                                    return obj10;
                                }
                                Ref.ObjectRef objectRef118 = objectRef7;
                                actionExecutor6 = actionExecutor4;
                                z13 = z10;
                                origin6 = origin3;
                                List<GuardVerdict> list117 = list5;
                                objectRef11 = objectRef118;
                                OriginPolicy originPolicy18 = originPolicy2;
                                str7 = str6;
                                j2 = jLongValue;
                                originPolicy4 = originPolicy18;
                                z14 = z9;
                                list8 = list117;
                                if (objWaitOrSteer == null) {
                                    Part.ToolCall toolCall11113 = (Part.ToolCall) objectRef8.element;
                                    JsonObject jsonObject11111113 = (JsonObject) objectRef11.element;
                                    if (z14) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    Step step1110 = new Step(toolCall11113, jsonObject11111113, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.L$11 = null;
                                    anonymousClass2.label = 9;
                                    objRan2 = actionExecutor6.ran(step1110, anonymousClass2);
                                    if (objRan2 == obj10) {
                                        return obj10;
                                    }
                                    return objRan2;
                                }
                                obj9 = obj10;
                                j = j2;
                                str5 = str7;
                                jsonObject5 = jsonObject7;
                                origin3 = origin6;
                                list7 = list8;
                                originPolicy2 = originPolicy4;
                                decision3 = decision2;
                                z11 = z14;
                                ActionExecutor actionExecutor1113 = actionExecutor6;
                                z12 = z13;
                                actionExecutor4 = actionExecutor1113;
                            } else {
                                j = jLongValue;
                                obj9 = obj8;
                                str5 = str4;
                                decision3 = decision2;
                                list7 = list5;
                                z11 = z9;
                                objectRef11 = objectRef7;
                                z12 = z10;
                            }
                            if (!z12) {
                                z16 = z12;
                            } else {
                                z16 = z12;
                            }
                            i = i3;
                            if (i != 0) {
                                ToolDispatcher toolDispatcher14 = actionExecutor4.tools;
                                String name114 = ((Part.ToolCall) objectRef8.element).getName();
                                if (str5 != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                anonymousClass2.L$0 = actionExecutor4;
                                anonymousClass2.L$1 = origin3;
                                anonymousClass2.L$2 = followUp5;
                                anonymousClass2.L$3 = guardScope7;
                                anonymousClass2.L$4 = verb5;
                                anonymousClass2.L$5 = objectRef8;
                                anonymousClass2.L$6 = objectRef11;
                                anonymousClass2.L$7 = jsonObject5;
                                anonymousClass2.L$8 = originPolicy2;
                                anonymousClass2.L$9 = list7;
                                anonymousClass2.L$10 = decision3;
                                anonymousClass2.L$11 = str5;
                                anonymousClass2.Z$0 = z11;
                                jsonObject9 = jsonObject5;
                                anonymousClass2.Z$1 = z16;
                                actionExecutor7 = actionExecutor4;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 10;
                                objBeforeWrite$core = toolDispatcher14.beforeWrite$core(name114, z19, anonymousClass2);
                                obj11 = obj9;
                                if (objBeforeWrite$core == obj11) {
                                    return obj11;
                                }
                                z17 = z16;
                                none = (Paced) objBeforeWrite$core;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject9;
                                actionExecutor = actionExecutor7;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            } else {
                                JsonObject jsonObject11111114 = jsonObject5;
                                ActionExecutor actionExecutor1114 = actionExecutor4;
                                obj11 = obj9;
                                none = Paced.INSTANCE.getNONE();
                                z17 = z16;
                                origin7 = origin3;
                                objectRef12 = objectRef11;
                                verb6 = verb5;
                                guardScope8 = guardScope7;
                                followUp6 = followUp5;
                                jsonObject8 = jsonObject11111114;
                                actionExecutor = actionExecutor1114;
                                list9 = list7;
                                z18 = z11;
                                objectRef13 = objectRef8;
                            }
                            stop = none.getStop();
                            if (stop != null) {
                                Part.ToolCall toolCall11114 = (Part.ToolCall) objectRef13.element;
                                JsonObject jsonObject11111115 = (JsonObject) objectRef12.element;
                                if (z18) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                Step step1111 = new Step(toolCall11114, jsonObject11111115, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 11;
                                objRan3 = actionExecutor.ran(step1111, anonymousClass2);
                                if (objRan3 == obj11) {
                                    return obj11;
                                }
                                return objRan3;
                            }
                            if (z17) {
                                actionExecutor.guards.noteAction();
                                actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                            }
                            Part.ToolCall toolCall11115 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject11111116 = (JsonObject) objectRef12.element;
                            if (z17) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z18) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (decision3 instanceof Decision.Traced) {
                                traced = (Decision.Traced) decision3;
                            } else {
                                traced = null;
                            }
                            if (traced != null) {
                                detail = traced.getDetail();
                            } else {
                                detail = null;
                            }
                            long waitMs14 = j + none.getWaitMs();
                            int idleScrolls14 = none.getIdleScrolls();
                            if (str5 != null) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            step = new Step(toolCall11115, jsonObject11111116, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs14, idleScrolls14, z23, 1024, null);
                            if (str5 != null) {
                                actionExecutor.tools.outwardStart(str5);
                                Unit unit11111 = Unit.INSTANCE;
                            }
                            booleanRef = new Ref.BooleanRef();
                            if (originPolicy2.getActionCapMs() != null) {
                                anonymousClass2.L$0 = actionExecutor;
                                anonymousClass2.L$1 = objectRef13;
                                anonymousClass2.L$2 = str5;
                                anonymousClass2.L$3 = booleanRef;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.label = 12;
                                objWithContext = actionExecutor.ran(step, anonymousClass2);
                                if (objWithContext == obj11) {
                                    return obj11;
                                }
                                i2 = i;
                                str = str5;
                                booleanRef3 = booleanRef;
                                actionOutcome = (ActionOutcome) objWithContext;
                                booleanRef4 = booleanRef3;
                                actionOutcome2 = actionOutcome;
                                if (i2 != 0) {
                                    actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                                }
                                if (str != null) {
                                    booleanRef4.element = true;
                                    actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                    break;
                                }
                                if (str != null) {
                                    actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                    Unit unit11112 = Unit.INSTANCE;
                                }
                                return actionOutcome2;
                            }
                            NonCancellable nonCancellable14 = NonCancellable.INSTANCE;
                            ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$14 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 13;
                            objWithContext = BuildersKt.withContext(nonCancellable14, actionExecutor$aimed$outcome$14, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef2 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef2;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit11113 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        obj8 = obj4;
                        z9 = z4;
                        z10 = z7;
                        str4 = outwardSite;
                        jLongValue = 0;
                        if (jLongValue > 0) {
                            AnonymousClass2 anonymousClass16 = new AnonymousClass2(jLongValue, null);
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef7;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list5;
                            anonymousClass2.L$10 = decision2;
                            str6 = str4;
                            anonymousClass2.L$11 = str6;
                            jsonObject7 = jsonObject5;
                            anonymousClass2.Z$0 = z9;
                            anonymousClass2.Z$1 = z10;
                            anonymousClass2.J$0 = jLongValue;
                            anonymousClass2.label = 8;
                            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass16, anonymousClass2);
                            obj10 = obj8;
                            if (objWaitOrSteer == obj10) {
                                return obj10;
                            }
                            Ref.ObjectRef objectRef119 = objectRef7;
                            actionExecutor6 = actionExecutor4;
                            z13 = z10;
                            origin6 = origin3;
                            List<GuardVerdict> list118 = list5;
                            objectRef11 = objectRef119;
                            OriginPolicy originPolicy19 = originPolicy2;
                            str7 = str6;
                            j2 = jLongValue;
                            originPolicy4 = originPolicy19;
                            z14 = z9;
                            list8 = list118;
                            if (objWaitOrSteer == null) {
                                Part.ToolCall toolCall11116 = (Part.ToolCall) objectRef8.element;
                                JsonObject jsonObject11111117 = (JsonObject) objectRef11.element;
                                if (z14) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                Step step1112 = new Step(toolCall11116, jsonObject11111117, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.L$10 = null;
                                anonymousClass2.L$11 = null;
                                anonymousClass2.label = 9;
                                objRan2 = actionExecutor6.ran(step1112, anonymousClass2);
                                if (objRan2 == obj10) {
                                    return obj10;
                                }
                                return objRan2;
                            }
                            obj9 = obj10;
                            j = j2;
                            str5 = str7;
                            jsonObject5 = jsonObject7;
                            origin3 = origin6;
                            list7 = list8;
                            originPolicy2 = originPolicy4;
                            decision3 = decision2;
                            z11 = z14;
                            ActionExecutor actionExecutor1115 = actionExecutor6;
                            z12 = z13;
                            actionExecutor4 = actionExecutor1115;
                        } else {
                            j = jLongValue;
                            obj9 = obj8;
                            str5 = str4;
                            decision3 = decision2;
                            list7 = list5;
                            z11 = z9;
                            objectRef11 = objectRef7;
                            z12 = z10;
                        }
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher15 = actionExecutor4.tools;
                            String name115 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher15.beforeWrite$core(name115, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject11111118 = jsonObject5;
                            ActionExecutor actionExecutor1116 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject11111118;
                            actionExecutor = actionExecutor1116;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall11117 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject11111119 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step1113 = new Step(toolCall11117, jsonObject11111119, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step1113, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall11118 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject111111110 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs15 = j + none.getWaitMs();
                        int idleScrolls15 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall11118, jsonObject111111110, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs15, idleScrolls15, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit11114 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit11115 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable15 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$15 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable15, actionExecutor$aimed$outcome$15, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit11116 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 8:
                        j2 = anonymousClass2.J$0;
                        boolean z30 = anonymousClass2.Z$1;
                        z14 = anonymousClass2.Z$0;
                        str7 = (String) anonymousClass2.L$11;
                        decision2 = (Decision) anonymousClass2.L$10;
                        List<GuardVerdict> list21 = (List) anonymousClass2.L$9;
                        OriginPolicy originPolicy20 = (OriginPolicy) anonymousClass2.L$8;
                        JsonObject jsonObject21 = (JsonObject) anonymousClass2.L$7;
                        Ref.ObjectRef objectRef23 = (Ref.ObjectRef) anonymousClass2.L$6;
                        objectRef8 = (Ref.ObjectRef) anonymousClass2.L$5;
                        Verb verb9 = (Verb) anonymousClass2.L$4;
                        GuardScope guardScope13 = (GuardScope) anonymousClass2.L$3;
                        FollowUp followUp21 = (FollowUp) anonymousClass2.L$2;
                        Origin origin11 = (Origin) anonymousClass2.L$1;
                        ActionExecutor actionExecutor20 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        origin6 = origin11;
                        actionExecutor6 = actionExecutor20;
                        str2 = "ok";
                        list8 = list21;
                        jsonObject7 = jsonObject21;
                        objectRef11 = objectRef23;
                        z13 = z30;
                        guardScope7 = guardScope13;
                        followUp5 = followUp21;
                        obj10 = coroutine_suspended;
                        objWaitOrSteer = objWithContext;
                        originPolicy4 = originPolicy20;
                        verb5 = verb9;
                        if (objWaitOrSteer == null) {
                            Part.ToolCall toolCall11119 = (Part.ToolCall) objectRef8.element;
                            JsonObject jsonObject111111111 = (JsonObject) objectRef11.element;
                            if (z14) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            Step step1114 = new Step(toolCall11119, jsonObject111111111, origin6, list8, false, z20, verb5, null, followUp5, guardScope7, ToolResultsKt.failCode("skipped_for_new_message"), null, 0L, 0, false, 30720, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 9;
                            objRan2 = actionExecutor6.ran(step1114, anonymousClass2);
                            if (objRan2 == obj10) {
                                return obj10;
                            }
                            return objRan2;
                        }
                        obj9 = obj10;
                        j = j2;
                        str5 = str7;
                        jsonObject5 = jsonObject7;
                        origin3 = origin6;
                        list7 = list8;
                        originPolicy2 = originPolicy4;
                        decision3 = decision2;
                        z11 = z14;
                        ActionExecutor actionExecutor1117 = actionExecutor6;
                        z12 = z13;
                        actionExecutor4 = actionExecutor1117;
                        if (!z12) {
                            z16 = z12;
                        } else {
                            z16 = z12;
                        }
                        i = i3;
                        if (i != 0) {
                            ToolDispatcher toolDispatcher16 = actionExecutor4.tools;
                            String name116 = ((Part.ToolCall) objectRef8.element).getName();
                            if (str5 != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            anonymousClass2.L$0 = actionExecutor4;
                            anonymousClass2.L$1 = origin3;
                            anonymousClass2.L$2 = followUp5;
                            anonymousClass2.L$3 = guardScope7;
                            anonymousClass2.L$4 = verb5;
                            anonymousClass2.L$5 = objectRef8;
                            anonymousClass2.L$6 = objectRef11;
                            anonymousClass2.L$7 = jsonObject5;
                            anonymousClass2.L$8 = originPolicy2;
                            anonymousClass2.L$9 = list7;
                            anonymousClass2.L$10 = decision3;
                            anonymousClass2.L$11 = str5;
                            anonymousClass2.Z$0 = z11;
                            jsonObject9 = jsonObject5;
                            anonymousClass2.Z$1 = z16;
                            actionExecutor7 = actionExecutor4;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 10;
                            objBeforeWrite$core = toolDispatcher16.beforeWrite$core(name116, z19, anonymousClass2);
                            obj11 = obj9;
                            if (objBeforeWrite$core == obj11) {
                                return obj11;
                            }
                            z17 = z16;
                            none = (Paced) objBeforeWrite$core;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject9;
                            actionExecutor = actionExecutor7;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        } else {
                            JsonObject jsonObject111111112 = jsonObject5;
                            ActionExecutor actionExecutor1118 = actionExecutor4;
                            obj11 = obj9;
                            none = Paced.INSTANCE.getNONE();
                            z17 = z16;
                            origin7 = origin3;
                            objectRef12 = objectRef11;
                            verb6 = verb5;
                            guardScope8 = guardScope7;
                            followUp6 = followUp5;
                            jsonObject8 = jsonObject111111112;
                            actionExecutor = actionExecutor1118;
                            list9 = list7;
                            z18 = z11;
                            objectRef13 = objectRef8;
                        }
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall111110 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject111111113 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step1115 = new Step(toolCall111110, jsonObject111111113, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step1115, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall111111 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject111111114 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs16 = j + none.getWaitMs();
                        int idleScrolls16 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall111111, jsonObject111111114, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs16, idleScrolls16, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit11117 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit11118 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable16 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$16 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable16, actionExecutor$aimed$outcome$16, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit11119 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 9:
                        ResultKt.throwOnFailure(objWithContext);
                        return objWithContext;
                    case 10:
                        i = anonymousClass2.I$0;
                        long j3 = anonymousClass2.J$0;
                        boolean z31 = anonymousClass2.Z$1;
                        boolean z32 = anonymousClass2.Z$0;
                        String str9 = (String) anonymousClass2.L$11;
                        Decision decision4 = (Decision) anonymousClass2.L$10;
                        list7 = (List) anonymousClass2.L$9;
                        originPolicy2 = (OriginPolicy) anonymousClass2.L$8;
                        JsonObject jsonObject22 = (JsonObject) anonymousClass2.L$7;
                        Ref.ObjectRef objectRef24 = (Ref.ObjectRef) anonymousClass2.L$6;
                        Ref.ObjectRef objectRef25 = (Ref.ObjectRef) anonymousClass2.L$5;
                        Verb verb10 = (Verb) anonymousClass2.L$4;
                        GuardScope guardScope14 = (GuardScope) anonymousClass2.L$3;
                        FollowUp followUp22 = (FollowUp) anonymousClass2.L$2;
                        Origin origin12 = (Origin) anonymousClass2.L$1;
                        ActionExecutor actionExecutor21 = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        actionExecutor7 = actionExecutor21;
                        str2 = "ok";
                        jsonObject9 = jsonObject22;
                        j = j3;
                        z17 = z31;
                        z11 = z32;
                        str5 = str9;
                        objectRef11 = objectRef24;
                        verb5 = verb10;
                        guardScope7 = guardScope14;
                        followUp5 = followUp22;
                        origin3 = origin12;
                        obj11 = coroutine_suspended;
                        objBeforeWrite$core = objWithContext;
                        decision3 = decision4;
                        objectRef8 = objectRef25;
                        none = (Paced) objBeforeWrite$core;
                        origin7 = origin3;
                        objectRef12 = objectRef11;
                        verb6 = verb5;
                        guardScope8 = guardScope7;
                        followUp6 = followUp5;
                        jsonObject8 = jsonObject9;
                        actionExecutor = actionExecutor7;
                        list9 = list7;
                        z18 = z11;
                        objectRef13 = objectRef8;
                        stop = none.getStop();
                        if (stop != null) {
                            Part.ToolCall toolCall111112 = (Part.ToolCall) objectRef13.element;
                            JsonObject jsonObject111111115 = (JsonObject) objectRef12.element;
                            if (z18) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            Step step1116 = new Step(toolCall111112, jsonObject111111115, origin7, list9, false, z24, verb6, null, followUp6, guardScope8, stop, null, j + none.getWaitMs(), 0, false, 26624, null);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.label = 11;
                            objRan3 = actionExecutor.ran(step1116, anonymousClass2);
                            if (objRan3 == obj11) {
                                return obj11;
                            }
                            return objRan3;
                        }
                        if (z17) {
                            actionExecutor.guards.noteAction();
                            actionExecutor.decision.noteWrite(((Part.ToolCall) objectRef13.element).getName());
                        }
                        Part.ToolCall toolCall111113 = (Part.ToolCall) objectRef13.element;
                        JsonObject jsonObject111111116 = (JsonObject) objectRef12.element;
                        if (z17) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (decision3 instanceof Decision.Traced) {
                            traced = (Decision.Traced) decision3;
                        } else {
                            traced = null;
                        }
                        if (traced != null) {
                            detail = traced.getDetail();
                        } else {
                            detail = null;
                        }
                        long waitMs17 = j + none.getWaitMs();
                        int idleScrolls17 = none.getIdleScrolls();
                        if (str5 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        step = new Step(toolCall111113, jsonObject111111116, origin7, list9, z21, z22, verb6, detail, followUp6, guardScope8, null, jsonObject8, waitMs17, idleScrolls17, z23, 1024, null);
                        if (str5 != null) {
                            actionExecutor.tools.outwardStart(str5);
                            Unit unit111110 = Unit.INSTANCE;
                        }
                        booleanRef = new Ref.BooleanRef();
                        if (originPolicy2.getActionCapMs() != null) {
                            anonymousClass2.L$0 = actionExecutor;
                            anonymousClass2.L$1 = objectRef13;
                            anonymousClass2.L$2 = str5;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.L$11 = null;
                            anonymousClass2.I$0 = i;
                            anonymousClass2.label = 12;
                            objWithContext = actionExecutor.ran(step, anonymousClass2);
                            if (objWithContext == obj11) {
                                return obj11;
                            }
                            i2 = i;
                            str = str5;
                            booleanRef3 = booleanRef;
                            actionOutcome = (ActionOutcome) objWithContext;
                            booleanRef4 = booleanRef3;
                            actionOutcome2 = actionOutcome;
                            if (i2 != 0) {
                                actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                            }
                            if (str != null) {
                                booleanRef4.element = true;
                                actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                                break;
                            }
                            if (str != null) {
                                actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                                Unit unit111111 = Unit.INSTANCE;
                            }
                            return actionOutcome2;
                        }
                        NonCancellable nonCancellable17 = NonCancellable.INSTANCE;
                        ActionExecutor$aimed$outcome$1 actionExecutor$aimed$outcome$17 = new ActionExecutor$aimed$outcome$1(actionExecutor, step, null);
                        anonymousClass2.L$0 = actionExecutor;
                        anonymousClass2.L$1 = objectRef13;
                        anonymousClass2.L$2 = str5;
                        anonymousClass2.L$3 = booleanRef;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.L$11 = null;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 13;
                        objWithContext = BuildersKt.withContext(nonCancellable17, actionExecutor$aimed$outcome$17, anonymousClass2);
                        if (objWithContext == obj11) {
                            return obj11;
                        }
                        i2 = i;
                        str = str5;
                        booleanRef2 = booleanRef;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit111112 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 11:
                        ResultKt.throwOnFailure(objWithContext);
                        return objWithContext;
                    case 12:
                        i2 = anonymousClass2.I$0;
                        Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) anonymousClass2.L$3;
                        str = (String) anonymousClass2.L$2;
                        objectRef13 = (Ref.ObjectRef) anonymousClass2.L$1;
                        actionExecutor = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        str2 = "ok";
                        booleanRef3 = booleanRef5;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef3;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit111113 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    case 13:
                        i2 = anonymousClass2.I$0;
                        Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) anonymousClass2.L$3;
                        str = (String) anonymousClass2.L$2;
                        objectRef13 = (Ref.ObjectRef) anonymousClass2.L$1;
                        actionExecutor = (ActionExecutor) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        str2 = "ok";
                        booleanRef2 = booleanRef6;
                        actionOutcome = (ActionOutcome) objWithContext;
                        booleanRef4 = booleanRef2;
                        actionOutcome2 = actionOutcome;
                        if (i2 != 0) {
                            actionExecutor.tools.afterWrite$core(((Part.ToolCall) objectRef13.element).getName(), ((ActionOutcome.Ran) actionOutcome2).getExec().getContent());
                        }
                        if (str != null) {
                            booleanRef4.element = true;
                            actionExecutor.pacing.noteDone(str, actionExecutor.recorder.now());
                            break;
                        }
                        if (str != null) {
                            actionExecutor.tools.outwardEnd(str, booleanRef4.element);
                            Unit unit111114 = Unit.INSTANCE;
                        }
                        return actionOutcome2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$aimed$2, reason: invalid class name */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor$aimed$2", f = "ActionExecutor.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $paced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$paced = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$paced, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(this.$paced, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)¨\u0006;"}, d2 = {"Lcom/mibot/core/action/ActionExecutor$Step;", "", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", "args", "Lkotlinx/serialization/json/JsonObject;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/mibot/core/action/Origin;", "before", "", "Lcom/mibot/core/guard/GuardVerdict;", "writing", "", "offScreen", "verb", "Lcom/mibot/core/tool/Verb;", "traced", "", "followUp", "Lcom/mibot/core/action/FollowUp;", "reads", "Lcom/mibot/core/guard/GuardScope;", "preset", "Lcom/mibot/core/tool/ToolExecution;", AppsAfterTask.KEY_NOTE, "pacedMs", "", "idleScrolls", "", "outward", "<init>", "(Lcom/mibot/core/model/Part$ToolCall;Lkotlinx/serialization/json/JsonObject;Lcom/mibot/core/action/Origin;Ljava/util/List;ZZLcom/mibot/core/tool/Verb;Ljava/lang/String;Lcom/mibot/core/action/FollowUp;Lcom/mibot/core/guard/GuardScope;Lcom/mibot/core/tool/ToolExecution;Lkotlinx/serialization/json/JsonObject;JIZ)V", "getCall", "()Lcom/mibot/core/model/Part$ToolCall;", "getArgs", "()Lkotlinx/serialization/json/JsonObject;", "getOrigin", "()Lcom/mibot/core/action/Origin;", "getBefore", "()Ljava/util/List;", "getWriting", "()Z", "getOffScreen", "getVerb", "()Lcom/mibot/core/tool/Verb;", "getTraced", "()Ljava/lang/String;", "getFollowUp", "()Lcom/mibot/core/action/FollowUp;", "getReads", "()Lcom/mibot/core/guard/GuardScope;", "getPreset", "()Lcom/mibot/core/tool/ToolExecution;", "getNote", "getPacedMs", "()J", "getIdleScrolls", "()I", "getOutward", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Step {
        private final JsonObject args;
        private final List<GuardVerdict> before;
        private final Part.ToolCall call;
        private final FollowUp followUp;
        private final int idleScrolls;
        private final JsonObject note;
        private final boolean offScreen;
        private final Origin origin;
        private final boolean outward;
        private final long pacedMs;
        private final ToolExecution preset;
        private final GuardScope reads;
        private final String traced;
        private final Verb verb;
        private final boolean writing;

        public Step(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, boolean writing, boolean offScreen, Verb verb, String traced, FollowUp followUp, GuardScope reads, ToolExecution preset, JsonObject note, long pacedMs, int idleScrolls, boolean outward) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(followUp, "followUp");
            this.call = call;
            this.args = args;
            this.origin = origin;
            this.before = before;
            this.writing = writing;
            this.offScreen = offScreen;
            this.verb = verb;
            this.traced = traced;
            this.followUp = followUp;
            this.reads = reads;
            this.preset = preset;
            this.note = note;
            this.pacedMs = pacedMs;
            this.idleScrolls = idleScrolls;
            this.outward = outward;
        }

        public /* synthetic */ Step(Part.ToolCall toolCall, JsonObject jsonObject, Origin origin, List list, boolean z, boolean z2, Verb verb, String str, FollowUp followUp, GuardScope guardScope, ToolExecution toolExecution, JsonObject jsonObject2, long j, int i, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(toolCall, jsonObject, origin, list, z, z2, verb, str, followUp, guardScope, (i2 & 1024) != 0 ? null : toolExecution, (i2 & 2048) != 0 ? null : jsonObject2, (i2 & 4096) != 0 ? 0L : j, (i2 & 8192) != 0 ? 0 : i, (i2 & 16384) != 0 ? false : z3);
        }

        public final JsonObject getArgs() {
            return this.args;
        }

        public final List<GuardVerdict> getBefore() {
            return this.before;
        }

        public final Part.ToolCall getCall() {
            return this.call;
        }

        public final Origin getOrigin() {
            return this.origin;
        }

        public final boolean getWriting() {
            return this.writing;
        }

        public final FollowUp getFollowUp() {
            return this.followUp;
        }

        public final boolean getOffScreen() {
            return this.offScreen;
        }

        public final GuardScope getReads() {
            return this.reads;
        }

        public final String getTraced() {
            return this.traced;
        }

        public final Verb getVerb() {
            return this.verb;
        }

        public final ToolExecution getPreset() {
            return this.preset;
        }

        public final JsonObject getNote() {
            return this.note;
        }

        public final long getPacedMs() {
            return this.pacedMs;
        }

        public final int getIdleScrolls() {
            return this.idleScrolls;
        }

        public final boolean getOutward() {
            return this.outward;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:101:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:103:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:110:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:111:0x03db  */
    /* JADX WARN: Code duplicated, block: B:113:0x03de  */
    /* JADX WARN: Code duplicated, block: B:124:0x041f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:126:0x0428  */
    /* JADX WARN: Code duplicated, block: B:129:0x0430  */
    /* JADX WARN: Code duplicated, block: B:131:0x043e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0441  */
    /* JADX WARN: Code duplicated, block: B:135:0x044e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0489  */
    /* JADX WARN: Code duplicated, block: B:139:0x0499  */
    /* JADX WARN: Code duplicated, block: B:142:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:147:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:151:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:154:0x052c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0536  */
    /* JADX WARN: Code duplicated, block: B:158:0x053c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0568  */
    /* JADX WARN: Code duplicated, block: B:164:0x056a  */
    /* JADX WARN: Code duplicated, block: B:167:0x05a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:171:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:181:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:183:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:184:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:186:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:188:0x0600  */
    /* JADX WARN: Code duplicated, block: B:191:0x0613  */
    /* JADX WARN: Code duplicated, block: B:193:0x0616  */
    /* JADX WARN: Code duplicated, block: B:194:0x061e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0622  */
    /* JADX WARN: Code duplicated, block: B:198:0x0626  */
    /* JADX WARN: Code duplicated, block: B:199:0x0632  */
    /* JADX WARN: Code duplicated, block: B:202:0x0689  */
    /* JADX WARN: Code duplicated, block: B:205:0x069c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x06da  */
    /* JADX WARN: Code duplicated, block: B:210:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:212:0x071d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:213:0x071e  */
    /* JADX WARN: Code duplicated, block: B:215:0x0737  */
    /* JADX WARN: Code duplicated, block: B:218:0x0751  */
    /* JADX WARN: Code duplicated, block: B:221:0x078b  */
    /* JADX WARN: Code duplicated, block: B:222:0x078d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0791  */
    /* JADX WARN: Code duplicated, block: B:225:0x0794  */
    /* JADX WARN: Code duplicated, block: B:52:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0236  */
    /* JADX WARN: Code duplicated, block: B:56:0x0239  */
    /* JADX WARN: Code duplicated, block: B:60:0x024b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0272  */
    /* JADX WARN: Code duplicated, block: B:64:0x027c  */
    /* JADX WARN: Code duplicated, block: B:65:0x02be  */
    /* JADX WARN: Code duplicated, block: B:68:0x02da  */
    /* JADX WARN: Code duplicated, block: B:71:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:79:0x031f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0320  */
    /* JADX WARN: Code duplicated, block: B:83:0x0327  */
    /* JADX WARN: Code duplicated, block: B:85:0x0331  */
    /* JADX WARN: Code duplicated, block: B:87:0x035b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x035c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0370  */
    /* JADX WARN: Code duplicated, block: B:93:0x0374  */
    /* JADX WARN: Code duplicated, block: B:94:0x0387  */
    /* JADX WARN: Code duplicated, block: B:96:0x038c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0391  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v78, types: [com.mibot.core.action.ActionRecorder] */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r9v42, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object ran(Step step, Continuation<? super ActionOutcome> continuation) {
        C11231 c11231;
        ActionExecutor actionExecutor;
        Step step2;
        Part.ToolCall call;
        OriginPolicy policy;
        int step3;
        ArrayList arrayList;
        ActionExecutor$ran$sub$1 actionExecutor$ran$sub$1;
        long jNow;
        int i;
        int iLedgerMark;
        int i2;
        OriginPolicy originPolicy;
        ToolExecution toolExecution;
        Object objExecute;
        int i3;
        JsonObject jsonObjectExhausted;
        JsonObject note;
        Object obj;
        ToolExecution toolExecution2;
        ToolExecution toolExecutionWith$default;
        ToolExecution toolExecutionWith$default2;
        boolean z;
        long jNow2;
        Object objResolve;
        Object obj2;
        long j;
        List list;
        ActionExecutor actionExecutor2;
        ToolExecution toolExecutionWith$default3;
        ToolExecution toolExecution3;
        Interfaces interfaces;
        AgentTool agentToolDeclared$core;
        OriginPolicy originPolicy2;
        List list2;
        long j2;
        int i4;
        List mutableList;
        List<GuardVerdict> listResult$default;
        Object obj3;
        JsonObject jsonObject;
        JsonArray screenElements;
        long progressVersion;
        Long lElementsHash;
        C11231 c11232;
        OriginPolicy originPolicy3;
        byte[] bArr;
        int i5;
        long j3;
        Object objPresent;
        Object obj4;
        int i6;
        ActionExecutor actionExecutor3;
        OriginPolicy originPolicy4;
        List list3;
        Part.ToolCall toolCall;
        long j4;
        Step step4;
        Long lElementsHash2;
        long jResultFingerprint;
        long progressVersion2;
        List<GuardVerdict> list4;
        Object obj5;
        Object obj6;
        JsonPrimitive jsonPrimitive;
        String content;
        OffScreenGuard offScreenGuard;
        ToolExecution exec;
        JsonObject content2;
        byte[] image;
        byte[] bArr2;
        boolean z2;
        Object objBoxInt;
        byte[] image2;
        ?? r9;
        RunEvent.Activity activityOf;
        byte[] bArr3;
        JsonObject jsonObject2;
        ToolExecution toolExecution4;
        Part.ToolCall toolCall2;
        ActionExecutor actionExecutor4;
        byte[] bArr4;
        Step step5;
        List list5;
        long j5;
        ScreenSnapshot screenSnapshot;
        ?? r10;
        long j6;
        ActionExecutor actionExecutor5;
        Object objRouteTarget;
        Object obj7;
        JsonObject jsonObject3;
        ToolExecution toolExecution5;
        ?? r5;
        byte[] bArr5;
        Step step6;
        Part.ToolCall toolCall3;
        ActionExecutor actionExecutor6;
        String traced;
        boolean z3;
        ?? r30;
        if (continuation instanceof C11231) {
            c11231 = (C11231) continuation;
            if ((c11231.label & Integer.MIN_VALUE) != 0) {
                c11231.label -= Integer.MIN_VALUE;
            } else {
                c11231 = new C11231(continuation);
            }
        } else {
            c11231 = new C11231(continuation);
        }
        Object obj8 = c11231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11231.label) {
            case 0:
                ResultKt.throwOnFailure(obj8);
                actionExecutor = this;
                step2 = step;
                call = step2.getCall();
                policy = step2.getOrigin().getPolicy();
                step3 = step2.getOrigin().getStep();
                arrayList = new ArrayList();
                if (actionExecutor.tools.composite(call.getName())) {
                    Origin.Script script = new Origin.Script(step3);
                    actionExecutor$ran$sub$1 = new ActionExecutor$ran$sub$1(actionExecutor, script, script.getPolicy().getIsolatedReads() ? new GuardScope(false) : null, arrayList);
                } else {
                    actionExecutor$ran$sub$1 = null;
                }
                SubActions subActions = actionExecutor$ran$sub$1;
                jNow = actionExecutor.recorder.now();
                i = (actionExecutor.tools.declaredRisk(call.getName()) == com.mibot.core.tool.Risk.Read || !(step2.getOffScreen() || ClassifiedRisk.INSTANCE.changesState(step2.getVerb()))) ? 0 : 1;
                iLedgerMark = actionExecutor.tools.ledgerMark();
                ToolExecution preset = step2.getPreset();
                if (preset == null) {
                    OffScreenGuard offScreenGuard2 = actionExecutor.offScreen;
                    preset = (offScreenGuard2 == null || (jsonObjectExhausted = offScreenGuard2.exhausted(call.getName())) == null) ? null : new ToolExecution(jsonObjectExhausted, null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
                    if (preset == null) {
                        c11231.L$0 = actionExecutor;
                        c11231.L$1 = step2;
                        c11231.L$2 = call;
                        c11231.L$3 = policy;
                        c11231.L$4 = arrayList;
                        c11231.I$0 = step3;
                        c11231.J$0 = jNow;
                        c11231.I$1 = i;
                        c11231.I$2 = iLedgerMark;
                        c11231.label = 1;
                        objExecute = actionExecutor.execute(step2, subActions, c11231);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = iLedgerMark;
                        iLedgerMark = i3;
                        i2 = step3;
                        originPolicy = policy;
                        toolExecution = (ToolExecution) objExecute;
                    }
                    note = step2.getNote();
                    if (note != null) {
                        obj = coroutine_suspended;
                        toolExecutionWith$default3 = ToolExecution.with$default(toolExecution, new JsonObject(MapsKt.plus(toolExecution.getContent(), note)), null, null, null, null, null, null, null, null, 0L, 1022, null);
                        if (toolExecutionWith$default3 != null) {
                            toolExecution2 = toolExecutionWith$default3;
                        }
                        if (step2.getPacedMs() > 0) {
                            toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                        } else {
                            toolExecutionWith$default = toolExecution2;
                        }
                        if (step2.getIdleScrolls() > 0) {
                            toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                        } else {
                            toolExecutionWith$default2 = toolExecutionWith$default;
                        }
                        if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))) || Intrinsics.areEqual(toolExecutionWith$default2.getChanged(), Boxing.boxBoolean(true))) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (i != 0 && step2.getPreset() == null && !z) {
                            actionExecutor.recorder.noteChange(iLedgerMark);
                        }
                        jNow2 = actionExecutor.recorder.now() - jNow;
                        FollowUp followUp = step2.getFollowUp();
                        c11231.L$0 = actionExecutor;
                        c11231.L$1 = step2;
                        c11231.L$2 = call;
                        c11231.L$3 = originPolicy;
                        c11231.L$4 = arrayList;
                        c11231.I$0 = i2;
                        c11231.J$0 = jNow2;
                        c11231.label = 2;
                        objResolve = followUp.resolve(toolExecutionWith$default2, c11231);
                        obj2 = obj;
                        if (objResolve == obj2) {
                            return obj2;
                        }
                        j = jNow2;
                        list = arrayList;
                        actionExecutor2 = actionExecutor;
                        toolExecution3 = (ToolExecution) objResolve;
                        if (toolExecution3 == null) {
                            return new ActionOutcome.Cancelled(step2.getBefore());
                        }
                        interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                        agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                        c11231.L$0 = actionExecutor2;
                        c11231.L$1 = step2;
                        c11231.L$2 = call;
                        c11231.L$3 = originPolicy;
                        c11231.L$4 = list;
                        c11231.L$5 = toolExecution3;
                        c11231.I$0 = i2;
                        c11231.J$0 = j;
                        c11231.label = 3;
                        if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                            return obj2;
                        }
                        originPolicy2 = originPolicy;
                        list2 = list;
                        j2 = j;
                        i4 = i2;
                        mutableList = CollectionsKt.toMutableList((Collection) list2);
                        List list6 = mutableList;
                        if (step2.getOffScreen()) {
                            offScreenGuard = actionExecutor2.offScreen;
                            if (offScreenGuard != null) {
                                listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                            } else {
                                listResult$default = null;
                            }
                            if (listResult$default == null) {
                                listResult$default = CollectionsKt.emptyList();
                            }
                        } else {
                            obj2 = obj2;
                            listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                        }
                        CollectionsKt.addAll(list6, listResult$default);
                        obj3 = toolExecution3.getContent().get((Object) "effect");
                        if (obj3 instanceof JsonObject) {
                            jsonObject = (JsonObject) obj3;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            j2 = j2;
                        } else {
                            if (step2.getOffScreen()) {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                obj6 = jsonObject.get((Object) "kind");
                                if (obj6 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj6;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null || (content = jsonPrimitive.getContent()) == null) {
                                    j2 = j2;
                                } else {
                                    List list7 = mutableList;
                                    OperationGuards operationGuards = actionExecutor2.guards;
                                    Object obj9 = jsonObject.get((Object) "treeBlind");
                                    JsonPrimitive jsonPrimitive2 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
                                    CollectionsKt.addAll(list7, operationGuards.effect(content, jsonPrimitive2 != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive2), Boxing.boxBoolean(true)) : false));
                                }
                                Unit unit = Unit.INSTANCE;
                            } else {
                                j2 = j2;
                            }
                        }
                        screenElements = toolExecution3.getScreenElements();
                        if (screenElements == null) {
                            obj5 = toolExecution3.getContent().get((Object) "elements");
                            if (obj5 instanceof JsonArray) {
                                screenElements = (JsonArray) obj5;
                            } else {
                                screenElements = null;
                            }
                        }
                        progressVersion = actionExecutor2.guards.getProgressVersion();
                        lElementsHash = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash != null) {
                            CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                            Unit unit2 = Unit.INSTANCE;
                        }
                        if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                                }
                            });
                        }
                        if (step2.getOffScreen()) {
                            if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                                lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                                if (lElementsHash2 != null) {
                                    jResultFingerprint = lElementsHash2.longValue();
                                } else {
                                    jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                                }
                                progressVersion2 = actionExecutor2.guards.getProgressVersion();
                                List list8 = mutableList;
                                if (step2.getReads() != null) {
                                    list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                                } else {
                                    list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                                }
                                CollectionsKt.addAll(list8, list4);
                                if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                        }
                                    });
                                }
                            } else if (!step2.getWriting() && !Intrinsics.areEqual(toolExecution3.getChanged(), Boxing.boxBoolean(false))) {
                                if (Intrinsics.areEqual(toolExecution3.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                    actionExecutor2.guards.pageChanged();
                                }
                            }
                        }
                        FollowUp followUp2 = step2.getFollowUp();
                        List<GuardVerdict> listPlus = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                        c11232 = c11231;
                        c11232.L$0 = actionExecutor2;
                        c11232.L$1 = step2;
                        c11232.L$2 = call;
                        originPolicy3 = originPolicy2;
                        c11232.L$3 = originPolicy3;
                        c11232.L$4 = mutableList;
                        bArr = null;
                        c11232.L$5 = null;
                        i5 = i4;
                        c11232.I$0 = i5;
                        j3 = j2;
                        c11232.J$0 = j3;
                        c11232.label = 4;
                        objPresent = followUp2.present(toolExecution3, listPlus, c11232);
                        obj4 = obj2;
                        if (objPresent == obj4) {
                            return obj4;
                        }
                        i6 = i5;
                        actionExecutor3 = actionExecutor2;
                        originPolicy4 = originPolicy3;
                        Step step7 = step2;
                        list3 = mutableList;
                        toolCall = call;
                        j4 = j3;
                        step4 = step7;
                        Presented presented = (Presented) objPresent;
                        exec = presented.getExec();
                        content2 = presented.getContent();
                        if (originPolicy4.getFrames() == Frames.Caller || step4.getVerb() == Verb.ViewPastScreens || step4.getOffScreen()) {
                            image = bArr;
                        } else {
                            image = exec.getImage();
                            if (image == null) {
                                image = exec.getFrame();
                            }
                        }
                        bArr2 = image;
                        switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                            case 1:
                                z2 = false;
                                if (bArr2 == null) {
                                    objBoxInt = null;
                                } else {
                                    objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                                }
                                break;
                            case 2:
                                image2 = exec.getImage();
                                if (image2 == null) {
                                    image2 = exec.getFrame();
                                }
                                if (image2 != null) {
                                    z2 = false;
                                    if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                        image2 = null;
                                    }
                                    if (image2 != null) {
                                        objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                                    }
                                } else {
                                    z2 = false;
                                }
                                objBoxInt = null;
                                break;
                            case 3:
                                objBoxInt = bArr;
                                z2 = false;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        r9 = objBoxInt;
                        actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                        activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                        if (activityOf != null) {
                            actionExecutor3.recorder.event(activityOf);
                            Unit unit3 = Unit.INSTANCE;
                        }
                        if (originPolicy4.getFrames() == Frames.WhenChanged || r9 == 0) {
                            bArr3 = bArr2;
                        } else {
                            bArr3 = bArr2;
                            actionExecutor3.recorder.event(new RunEvent.Media(actionExecutor3.recorder.now(), r9.intValue(), i6, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
                        }
                        if (originPolicy4.getRouteTargets()) {
                            Verb verb = step4.getVerb();
                            Origin origin = step4.getOrigin();
                            c11232.L$0 = actionExecutor3;
                            c11232.L$1 = step4;
                            c11232.L$2 = toolCall;
                            c11232.L$3 = list3;
                            c11232.L$4 = exec;
                            c11232.L$5 = content2;
                            c11232.L$6 = bArr3;
                            c11232.L$7 = r9;
                            long j7 = j4;
                            c11232.J$0 = j7;
                            c11232.label = 5;
                            j6 = j7;
                            actionExecutor5 = actionExecutor3;
                            objRouteTarget = actionExecutor3.routeTarget(toolCall, verb, origin, exec, c11232);
                            obj7 = obj4;
                            if (objRouteTarget == obj7) {
                                return obj7;
                            }
                            jsonObject3 = content2;
                            toolExecution5 = exec;
                            r5 = r9;
                            bArr5 = bArr3;
                            step6 = step4;
                            toolCall3 = toolCall;
                            actionExecutor6 = actionExecutor5;
                            screenSnapshot = (ScreenSnapshot) objRouteTarget;
                            r10 = r5;
                            bArr4 = bArr5;
                            jsonObject2 = jsonObject3;
                            toolExecution4 = toolExecution5;
                            actionExecutor4 = actionExecutor6;
                            toolCall2 = toolCall3;
                            list5 = list3;
                            j5 = j6;
                            step5 = step6;
                        } else {
                            jsonObject2 = content2;
                            toolExecution4 = exec;
                            toolCall2 = toolCall;
                            actionExecutor4 = actionExecutor3;
                            bArr4 = bArr3;
                            step5 = step4;
                            list5 = list3;
                            j5 = j4;
                            screenSnapshot = null;
                            r10 = r9;
                        }
                        traced = step5.getTraced();
                        if (traced != null) {
                            actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                            Unit unit4 = Unit.INSTANCE;
                        }
                        List<GuardVerdict> before = step5.getBefore();
                        if (bArr4 != null) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (z3) {
                            r30 = r10;
                        } else {
                            r30 = 0;
                        }
                        return new ActionOutcome.Ran(toolExecution4, before, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
                    }
                    obj = coroutine_suspended;
                    toolExecution2 = toolExecution;
                    if (step2.getPacedMs() > 0) {
                        toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                    } else {
                        toolExecutionWith$default = toolExecution2;
                    }
                    if (step2.getIdleScrolls() > 0) {
                        toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                    } else {
                        toolExecutionWith$default2 = toolExecutionWith$default;
                    }
                    if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (i != 0) {
                        actionExecutor.recorder.noteChange(iLedgerMark);
                    }
                    jNow2 = actionExecutor.recorder.now() - jNow;
                    FollowUp followUp3 = step2.getFollowUp();
                    c11231.L$0 = actionExecutor;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = arrayList;
                    c11231.I$0 = i2;
                    c11231.J$0 = jNow2;
                    c11231.label = 2;
                    objResolve = followUp3.resolve(toolExecutionWith$default2, c11231);
                    obj2 = obj;
                    if (objResolve == obj2) {
                        return obj2;
                    }
                    j = jNow2;
                    list = arrayList;
                    actionExecutor2 = actionExecutor;
                    toolExecution3 = (ToolExecution) objResolve;
                    if (toolExecution3 == null) {
                        return new ActionOutcome.Cancelled(step2.getBefore());
                    }
                    interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                    agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                    c11231.L$0 = actionExecutor2;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = list;
                    c11231.L$5 = toolExecution3;
                    c11231.I$0 = i2;
                    c11231.J$0 = j;
                    c11231.label = 3;
                    if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                        return obj2;
                    }
                    originPolicy2 = originPolicy;
                    list2 = list;
                    j2 = j;
                    i4 = i2;
                    mutableList = CollectionsKt.toMutableList((Collection) list2);
                    List list9 = mutableList;
                    if (step2.getOffScreen()) {
                        offScreenGuard = actionExecutor2.offScreen;
                        if (offScreenGuard != null) {
                            listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                        } else {
                            listResult$default = null;
                        }
                        if (listResult$default == null) {
                            listResult$default = CollectionsKt.emptyList();
                        }
                    } else {
                        obj2 = obj2;
                        listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                    }
                    CollectionsKt.addAll(list9, listResult$default);
                    obj3 = toolExecution3.getContent().get((Object) "effect");
                    if (obj3 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj3;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        j2 = j2;
                    } else {
                        if (step2.getOffScreen()) {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            obj6 = jsonObject.get((Object) "kind");
                            if (obj6 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj6;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                j2 = j2;
                            } else {
                                j2 = j2;
                            }
                            Unit unit5 = Unit.INSTANCE;
                        } else {
                            j2 = j2;
                        }
                    }
                    screenElements = toolExecution3.getScreenElements();
                    if (screenElements == null) {
                        obj5 = toolExecution3.getContent().get((Object) "elements");
                        if (obj5 instanceof JsonArray) {
                            screenElements = (JsonArray) obj5;
                        } else {
                            screenElements = null;
                        }
                    }
                    progressVersion = actionExecutor2.guards.getProgressVersion();
                    lElementsHash = FingerprintsKt.elementsHash(screenElements);
                    if (lElementsHash != null) {
                        CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                        Unit unit6 = Unit.INSTANCE;
                    }
                    if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                        CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                            }
                        });
                    }
                    if (step2.getOffScreen()) {
                        if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                            lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                            if (lElementsHash2 != null) {
                                jResultFingerprint = lElementsHash2.longValue();
                            } else {
                                jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                            }
                            progressVersion2 = actionExecutor2.guards.getProgressVersion();
                            List list10 = mutableList;
                            if (step2.getReads() != null) {
                                list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                            } else {
                                list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                            }
                            CollectionsKt.addAll(list10, list4);
                            if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                                CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj10) {
                                        return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                    }
                                });
                            }
                        } else if (!step2.getWriting()) {
                        }
                    }
                    FollowUp followUp4 = step2.getFollowUp();
                    List<GuardVerdict> listPlus2 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                    c11232 = c11231;
                    c11232.L$0 = actionExecutor2;
                    c11232.L$1 = step2;
                    c11232.L$2 = call;
                    originPolicy3 = originPolicy2;
                    c11232.L$3 = originPolicy3;
                    c11232.L$4 = mutableList;
                    bArr = null;
                    c11232.L$5 = null;
                    i5 = i4;
                    c11232.I$0 = i5;
                    j3 = j2;
                    c11232.J$0 = j3;
                    c11232.label = 4;
                    objPresent = followUp4.present(toolExecution3, listPlus2, c11232);
                    obj4 = obj2;
                    if (objPresent == obj4) {
                        return obj4;
                    }
                    i6 = i5;
                    actionExecutor3 = actionExecutor2;
                    originPolicy4 = originPolicy3;
                    Step step8 = step2;
                    list3 = mutableList;
                    toolCall = call;
                    j4 = j3;
                    step4 = step8;
                    Presented presented2 = (Presented) objPresent;
                    exec = presented2.getExec();
                    content2 = presented2.getContent();
                    if (originPolicy4.getFrames() == Frames.Caller) {
                        image = bArr;
                    } else {
                        image = bArr;
                    }
                    bArr2 = image;
                    switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                        case 1:
                            z2 = false;
                            if (bArr2 == null) {
                                objBoxInt = null;
                            } else {
                                objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                            }
                            break;
                        case 2:
                            image2 = exec.getImage();
                            if (image2 == null) {
                                image2 = exec.getFrame();
                            }
                            if (image2 != null) {
                                z2 = false;
                                if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                    image2 = null;
                                }
                                if (image2 != null) {
                                    objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                                }
                            } else {
                                z2 = false;
                            }
                            objBoxInt = null;
                            break;
                        case 3:
                            objBoxInt = bArr;
                            z2 = false;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    r9 = objBoxInt;
                    actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                    activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                    if (activityOf != null) {
                        actionExecutor3.recorder.event(activityOf);
                        Unit unit7 = Unit.INSTANCE;
                    }
                    if (originPolicy4.getFrames() == Frames.WhenChanged) {
                        bArr3 = bArr2;
                    } else {
                        bArr3 = bArr2;
                    }
                    if (originPolicy4.getRouteTargets()) {
                        Verb verb2 = step4.getVerb();
                        Origin origin2 = step4.getOrigin();
                        c11232.L$0 = actionExecutor3;
                        c11232.L$1 = step4;
                        c11232.L$2 = toolCall;
                        c11232.L$3 = list3;
                        c11232.L$4 = exec;
                        c11232.L$5 = content2;
                        c11232.L$6 = bArr3;
                        c11232.L$7 = r9;
                        long j8 = j4;
                        c11232.J$0 = j8;
                        c11232.label = 5;
                        j6 = j8;
                        actionExecutor5 = actionExecutor3;
                        objRouteTarget = actionExecutor3.routeTarget(toolCall, verb2, origin2, exec, c11232);
                        obj7 = obj4;
                        if (objRouteTarget == obj7) {
                            return obj7;
                        }
                        jsonObject3 = content2;
                        toolExecution5 = exec;
                        r5 = r9;
                        bArr5 = bArr3;
                        step6 = step4;
                        toolCall3 = toolCall;
                        actionExecutor6 = actionExecutor5;
                        screenSnapshot = (ScreenSnapshot) objRouteTarget;
                        r10 = r5;
                        bArr4 = bArr5;
                        jsonObject2 = jsonObject3;
                        toolExecution4 = toolExecution5;
                        actionExecutor4 = actionExecutor6;
                        toolCall2 = toolCall3;
                        list5 = list3;
                        j5 = j6;
                        step5 = step6;
                    } else {
                        jsonObject2 = content2;
                        toolExecution4 = exec;
                        toolCall2 = toolCall;
                        actionExecutor4 = actionExecutor3;
                        bArr4 = bArr3;
                        step5 = step4;
                        list5 = list3;
                        j5 = j4;
                        screenSnapshot = null;
                        r10 = r9;
                    }
                    traced = step5.getTraced();
                    if (traced != null) {
                        actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                        Unit unit8 = Unit.INSTANCE;
                    }
                    List<GuardVerdict> before2 = step5.getBefore();
                    if (bArr4 != null) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        r30 = r10;
                    } else {
                        r30 = 0;
                    }
                    return new ActionOutcome.Ran(toolExecution4, before2, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
                }
                i2 = step3;
                originPolicy = policy;
                toolExecution = preset;
                note = step2.getNote();
                if (note != null) {
                    obj = coroutine_suspended;
                    toolExecutionWith$default3 = ToolExecution.with$default(toolExecution, new JsonObject(MapsKt.plus(toolExecution.getContent(), note)), null, null, null, null, null, null, null, null, 0L, 1022, null);
                    if (toolExecutionWith$default3 != null) {
                        toolExecution2 = toolExecutionWith$default3;
                    }
                    if (step2.getPacedMs() > 0) {
                        toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                    } else {
                        toolExecutionWith$default = toolExecution2;
                    }
                    if (step2.getIdleScrolls() > 0) {
                        toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                    } else {
                        toolExecutionWith$default2 = toolExecutionWith$default;
                    }
                    if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (i != 0) {
                        actionExecutor.recorder.noteChange(iLedgerMark);
                    }
                    jNow2 = actionExecutor.recorder.now() - jNow;
                    FollowUp followUp5 = step2.getFollowUp();
                    c11231.L$0 = actionExecutor;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = arrayList;
                    c11231.I$0 = i2;
                    c11231.J$0 = jNow2;
                    c11231.label = 2;
                    objResolve = followUp5.resolve(toolExecutionWith$default2, c11231);
                    obj2 = obj;
                    if (objResolve == obj2) {
                        return obj2;
                    }
                    j = jNow2;
                    list = arrayList;
                    actionExecutor2 = actionExecutor;
                    toolExecution3 = (ToolExecution) objResolve;
                    if (toolExecution3 == null) {
                        return new ActionOutcome.Cancelled(step2.getBefore());
                    }
                    interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                    agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                    c11231.L$0 = actionExecutor2;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = list;
                    c11231.L$5 = toolExecution3;
                    c11231.I$0 = i2;
                    c11231.J$0 = j;
                    c11231.label = 3;
                    if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                        return obj2;
                    }
                    originPolicy2 = originPolicy;
                    list2 = list;
                    j2 = j;
                    i4 = i2;
                    mutableList = CollectionsKt.toMutableList((Collection) list2);
                    List list11 = mutableList;
                    if (step2.getOffScreen()) {
                        offScreenGuard = actionExecutor2.offScreen;
                        if (offScreenGuard != null) {
                            listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                        } else {
                            listResult$default = null;
                        }
                        if (listResult$default == null) {
                            listResult$default = CollectionsKt.emptyList();
                        }
                    } else {
                        obj2 = obj2;
                        listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                    }
                    CollectionsKt.addAll(list11, listResult$default);
                    obj3 = toolExecution3.getContent().get((Object) "effect");
                    if (obj3 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj3;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        j2 = j2;
                    } else {
                        if (step2.getOffScreen()) {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            obj6 = jsonObject.get((Object) "kind");
                            if (obj6 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj6;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                j2 = j2;
                            } else {
                                j2 = j2;
                            }
                            Unit unit9 = Unit.INSTANCE;
                        } else {
                            j2 = j2;
                        }
                    }
                    screenElements = toolExecution3.getScreenElements();
                    if (screenElements == null) {
                        obj5 = toolExecution3.getContent().get((Object) "elements");
                        if (obj5 instanceof JsonArray) {
                            screenElements = (JsonArray) obj5;
                        } else {
                            screenElements = null;
                        }
                    }
                    progressVersion = actionExecutor2.guards.getProgressVersion();
                    lElementsHash = FingerprintsKt.elementsHash(screenElements);
                    if (lElementsHash != null) {
                        CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                        Unit unit10 = Unit.INSTANCE;
                    }
                    if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                        CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                            }
                        });
                    }
                    if (step2.getOffScreen()) {
                        if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                            lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                            if (lElementsHash2 != null) {
                                jResultFingerprint = lElementsHash2.longValue();
                            } else {
                                jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                            }
                            progressVersion2 = actionExecutor2.guards.getProgressVersion();
                            List list12 = mutableList;
                            if (step2.getReads() != null) {
                                list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                            } else {
                                list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                            }
                            CollectionsKt.addAll(list12, list4);
                            if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                                CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj10) {
                                        return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                    }
                                });
                            }
                        } else if (!step2.getWriting()) {
                        }
                    }
                    FollowUp followUp6 = step2.getFollowUp();
                    List<GuardVerdict> listPlus3 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                    c11232 = c11231;
                    c11232.L$0 = actionExecutor2;
                    c11232.L$1 = step2;
                    c11232.L$2 = call;
                    originPolicy3 = originPolicy2;
                    c11232.L$3 = originPolicy3;
                    c11232.L$4 = mutableList;
                    bArr = null;
                    c11232.L$5 = null;
                    i5 = i4;
                    c11232.I$0 = i5;
                    j3 = j2;
                    c11232.J$0 = j3;
                    c11232.label = 4;
                    objPresent = followUp6.present(toolExecution3, listPlus3, c11232);
                    obj4 = obj2;
                    if (objPresent == obj4) {
                        return obj4;
                    }
                    i6 = i5;
                    actionExecutor3 = actionExecutor2;
                    originPolicy4 = originPolicy3;
                    Step step9 = step2;
                    list3 = mutableList;
                    toolCall = call;
                    j4 = j3;
                    step4 = step9;
                    Presented presented3 = (Presented) objPresent;
                    exec = presented3.getExec();
                    content2 = presented3.getContent();
                    if (originPolicy4.getFrames() == Frames.Caller) {
                        image = bArr;
                    } else {
                        image = bArr;
                    }
                    bArr2 = image;
                    switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                        case 1:
                            z2 = false;
                            if (bArr2 == null) {
                                objBoxInt = null;
                            } else {
                                objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                            }
                            break;
                        case 2:
                            image2 = exec.getImage();
                            if (image2 == null) {
                                image2 = exec.getFrame();
                            }
                            if (image2 != null) {
                                z2 = false;
                                if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                    image2 = null;
                                }
                                if (image2 != null) {
                                    objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                                }
                            } else {
                                z2 = false;
                            }
                            objBoxInt = null;
                            break;
                        case 3:
                            objBoxInt = bArr;
                            z2 = false;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    r9 = objBoxInt;
                    actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                    activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                    if (activityOf != null) {
                        actionExecutor3.recorder.event(activityOf);
                        Unit unit11 = Unit.INSTANCE;
                    }
                    if (originPolicy4.getFrames() == Frames.WhenChanged) {
                        bArr3 = bArr2;
                    } else {
                        bArr3 = bArr2;
                    }
                    if (originPolicy4.getRouteTargets()) {
                        Verb verb3 = step4.getVerb();
                        Origin origin3 = step4.getOrigin();
                        c11232.L$0 = actionExecutor3;
                        c11232.L$1 = step4;
                        c11232.L$2 = toolCall;
                        c11232.L$3 = list3;
                        c11232.L$4 = exec;
                        c11232.L$5 = content2;
                        c11232.L$6 = bArr3;
                        c11232.L$7 = r9;
                        long j9 = j4;
                        c11232.J$0 = j9;
                        c11232.label = 5;
                        j6 = j9;
                        actionExecutor5 = actionExecutor3;
                        objRouteTarget = actionExecutor3.routeTarget(toolCall, verb3, origin3, exec, c11232);
                        obj7 = obj4;
                        if (objRouteTarget == obj7) {
                            return obj7;
                        }
                        jsonObject3 = content2;
                        toolExecution5 = exec;
                        r5 = r9;
                        bArr5 = bArr3;
                        step6 = step4;
                        toolCall3 = toolCall;
                        actionExecutor6 = actionExecutor5;
                        screenSnapshot = (ScreenSnapshot) objRouteTarget;
                        r10 = r5;
                        bArr4 = bArr5;
                        jsonObject2 = jsonObject3;
                        toolExecution4 = toolExecution5;
                        actionExecutor4 = actionExecutor6;
                        toolCall2 = toolCall3;
                        list5 = list3;
                        j5 = j6;
                        step5 = step6;
                    } else {
                        jsonObject2 = content2;
                        toolExecution4 = exec;
                        toolCall2 = toolCall;
                        actionExecutor4 = actionExecutor3;
                        bArr4 = bArr3;
                        step5 = step4;
                        list5 = list3;
                        j5 = j4;
                        screenSnapshot = null;
                        r10 = r9;
                    }
                    traced = step5.getTraced();
                    if (traced != null) {
                        actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                        Unit unit12 = Unit.INSTANCE;
                    }
                    List<GuardVerdict> before3 = step5.getBefore();
                    if (bArr4 != null) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        r30 = r10;
                    } else {
                        r30 = 0;
                    }
                    return new ActionOutcome.Ran(toolExecution4, before3, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
                }
                obj = coroutine_suspended;
                toolExecution2 = toolExecution;
                if (step2.getPacedMs() > 0) {
                    toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                } else {
                    toolExecutionWith$default = toolExecution2;
                }
                if (step2.getIdleScrolls() > 0) {
                    toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                } else {
                    toolExecutionWith$default2 = toolExecutionWith$default;
                }
                if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                    z = false;
                } else {
                    z = false;
                }
                if (i != 0) {
                    actionExecutor.recorder.noteChange(iLedgerMark);
                }
                jNow2 = actionExecutor.recorder.now() - jNow;
                FollowUp followUp7 = step2.getFollowUp();
                c11231.L$0 = actionExecutor;
                c11231.L$1 = step2;
                c11231.L$2 = call;
                c11231.L$3 = originPolicy;
                c11231.L$4 = arrayList;
                c11231.I$0 = i2;
                c11231.J$0 = jNow2;
                c11231.label = 2;
                objResolve = followUp7.resolve(toolExecutionWith$default2, c11231);
                obj2 = obj;
                if (objResolve == obj2) {
                    return obj2;
                }
                j = jNow2;
                list = arrayList;
                actionExecutor2 = actionExecutor;
                toolExecution3 = (ToolExecution) objResolve;
                if (toolExecution3 == null) {
                    return new ActionOutcome.Cancelled(step2.getBefore());
                }
                interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                c11231.L$0 = actionExecutor2;
                c11231.L$1 = step2;
                c11231.L$2 = call;
                c11231.L$3 = originPolicy;
                c11231.L$4 = list;
                c11231.L$5 = toolExecution3;
                c11231.I$0 = i2;
                c11231.J$0 = j;
                c11231.label = 3;
                if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                    return obj2;
                }
                originPolicy2 = originPolicy;
                list2 = list;
                j2 = j;
                i4 = i2;
                mutableList = CollectionsKt.toMutableList((Collection) list2);
                List list13 = mutableList;
                if (step2.getOffScreen()) {
                    offScreenGuard = actionExecutor2.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    obj2 = obj2;
                    listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list13, listResult$default);
                obj3 = toolExecution3.getContent().get((Object) "effect");
                if (obj3 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj3;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step2.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj6 = jsonObject.get((Object) "kind");
                        if (obj6 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj6;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            j2 = j2;
                        } else {
                            j2 = j2;
                        }
                        Unit unit13 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj5 = toolExecution3.getContent().get((Object) "elements");
                    if (obj5 instanceof JsonArray) {
                        screenElements = (JsonArray) obj5;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = actionExecutor2.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                    Unit unit14 = Unit.INSTANCE;
                }
                if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                        }
                    });
                }
                if (step2.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = actionExecutor2.guards.getProgressVersion();
                        List list14 = mutableList;
                        if (step2.getReads() != null) {
                            list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list14, list4);
                        if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                }
                            });
                        }
                    } else if (!step2.getWriting()) {
                    }
                }
                FollowUp followUp8 = step2.getFollowUp();
                List<GuardVerdict> listPlus4 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                c11232 = c11231;
                c11232.L$0 = actionExecutor2;
                c11232.L$1 = step2;
                c11232.L$2 = call;
                originPolicy3 = originPolicy2;
                c11232.L$3 = originPolicy3;
                c11232.L$4 = mutableList;
                bArr = null;
                c11232.L$5 = null;
                i5 = i4;
                c11232.I$0 = i5;
                j3 = j2;
                c11232.J$0 = j3;
                c11232.label = 4;
                objPresent = followUp8.present(toolExecution3, listPlus4, c11232);
                obj4 = obj2;
                if (objPresent == obj4) {
                    return obj4;
                }
                i6 = i5;
                actionExecutor3 = actionExecutor2;
                originPolicy4 = originPolicy3;
                Step step10 = step2;
                list3 = mutableList;
                toolCall = call;
                j4 = j3;
                step4 = step10;
                Presented presented4 = (Presented) objPresent;
                exec = presented4.getExec();
                content2 = presented4.getContent();
                if (originPolicy4.getFrames() == Frames.Caller) {
                    image = bArr;
                } else {
                    image = bArr;
                }
                bArr2 = image;
                switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                    case 1:
                        z2 = false;
                        if (bArr2 == null) {
                            objBoxInt = null;
                        } else {
                            objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                        }
                        break;
                    case 2:
                        image2 = exec.getImage();
                        if (image2 == null) {
                            image2 = exec.getFrame();
                        }
                        if (image2 != null) {
                            z2 = false;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                image2 = null;
                            }
                            if (image2 != null) {
                                objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                            }
                        } else {
                            z2 = false;
                        }
                        objBoxInt = null;
                        break;
                    case 3:
                        objBoxInt = bArr;
                        z2 = false;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                r9 = objBoxInt;
                actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    actionExecutor3.recorder.event(activityOf);
                    Unit unit15 = Unit.INSTANCE;
                }
                if (originPolicy4.getFrames() == Frames.WhenChanged) {
                    bArr3 = bArr2;
                } else {
                    bArr3 = bArr2;
                }
                if (originPolicy4.getRouteTargets()) {
                    Verb verb4 = step4.getVerb();
                    Origin origin4 = step4.getOrigin();
                    c11232.L$0 = actionExecutor3;
                    c11232.L$1 = step4;
                    c11232.L$2 = toolCall;
                    c11232.L$3 = list3;
                    c11232.L$4 = exec;
                    c11232.L$5 = content2;
                    c11232.L$6 = bArr3;
                    c11232.L$7 = r9;
                    long j10 = j4;
                    c11232.J$0 = j10;
                    c11232.label = 5;
                    j6 = j10;
                    actionExecutor5 = actionExecutor3;
                    objRouteTarget = actionExecutor3.routeTarget(toolCall, verb4, origin4, exec, c11232);
                    obj7 = obj4;
                    if (objRouteTarget == obj7) {
                        return obj7;
                    }
                    jsonObject3 = content2;
                    toolExecution5 = exec;
                    r5 = r9;
                    bArr5 = bArr3;
                    step6 = step4;
                    toolCall3 = toolCall;
                    actionExecutor6 = actionExecutor5;
                    screenSnapshot = (ScreenSnapshot) objRouteTarget;
                    r10 = r5;
                    bArr4 = bArr5;
                    jsonObject2 = jsonObject3;
                    toolExecution4 = toolExecution5;
                    actionExecutor4 = actionExecutor6;
                    toolCall2 = toolCall3;
                    list5 = list3;
                    j5 = j6;
                    step5 = step6;
                } else {
                    jsonObject2 = content2;
                    toolExecution4 = exec;
                    toolCall2 = toolCall;
                    actionExecutor4 = actionExecutor3;
                    bArr4 = bArr3;
                    step5 = step4;
                    list5 = list3;
                    j5 = j4;
                    screenSnapshot = null;
                    r10 = r9;
                }
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit16 = Unit.INSTANCE;
                }
                List<GuardVerdict> before4 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before4, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            case 1:
                i3 = c11231.I$2;
                i = c11231.I$1;
                jNow = c11231.J$0;
                step3 = c11231.I$0;
                arrayList = (List) c11231.L$4;
                policy = (OriginPolicy) c11231.L$3;
                call = (Part.ToolCall) c11231.L$2;
                step2 = (Step) c11231.L$1;
                actionExecutor = (ActionExecutor) c11231.L$0;
                ResultKt.throwOnFailure(obj8);
                objExecute = obj8;
                iLedgerMark = i3;
                i2 = step3;
                originPolicy = policy;
                toolExecution = (ToolExecution) objExecute;
                note = step2.getNote();
                if (note != null) {
                    obj = coroutine_suspended;
                    toolExecutionWith$default3 = ToolExecution.with$default(toolExecution, new JsonObject(MapsKt.plus(toolExecution.getContent(), note)), null, null, null, null, null, null, null, null, 0L, 1022, null);
                    if (toolExecutionWith$default3 != null) {
                        toolExecution2 = toolExecutionWith$default3;
                    }
                    if (step2.getPacedMs() > 0) {
                        toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                    } else {
                        toolExecutionWith$default = toolExecution2;
                    }
                    if (step2.getIdleScrolls() > 0) {
                        toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                    } else {
                        toolExecutionWith$default2 = toolExecutionWith$default;
                    }
                    if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (i != 0) {
                        actionExecutor.recorder.noteChange(iLedgerMark);
                    }
                    jNow2 = actionExecutor.recorder.now() - jNow;
                    FollowUp followUp9 = step2.getFollowUp();
                    c11231.L$0 = actionExecutor;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = arrayList;
                    c11231.I$0 = i2;
                    c11231.J$0 = jNow2;
                    c11231.label = 2;
                    objResolve = followUp9.resolve(toolExecutionWith$default2, c11231);
                    obj2 = obj;
                    if (objResolve == obj2) {
                        return obj2;
                    }
                    j = jNow2;
                    list = arrayList;
                    actionExecutor2 = actionExecutor;
                    toolExecution3 = (ToolExecution) objResolve;
                    if (toolExecution3 == null) {
                        return new ActionOutcome.Cancelled(step2.getBefore());
                    }
                    interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                    agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                    c11231.L$0 = actionExecutor2;
                    c11231.L$1 = step2;
                    c11231.L$2 = call;
                    c11231.L$3 = originPolicy;
                    c11231.L$4 = list;
                    c11231.L$5 = toolExecution3;
                    c11231.I$0 = i2;
                    c11231.J$0 = j;
                    c11231.label = 3;
                    if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                        return obj2;
                    }
                    originPolicy2 = originPolicy;
                    list2 = list;
                    j2 = j;
                    i4 = i2;
                    mutableList = CollectionsKt.toMutableList((Collection) list2);
                    List list15 = mutableList;
                    if (step2.getOffScreen()) {
                        offScreenGuard = actionExecutor2.offScreen;
                        if (offScreenGuard != null) {
                            listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                        } else {
                            listResult$default = null;
                        }
                        if (listResult$default == null) {
                            listResult$default = CollectionsKt.emptyList();
                        }
                    } else {
                        obj2 = obj2;
                        listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                    }
                    CollectionsKt.addAll(list15, listResult$default);
                    obj3 = toolExecution3.getContent().get((Object) "effect");
                    if (obj3 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj3;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        j2 = j2;
                    } else {
                        if (step2.getOffScreen()) {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            obj6 = jsonObject.get((Object) "kind");
                            if (obj6 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj6;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                j2 = j2;
                            } else {
                                j2 = j2;
                            }
                            Unit unit17 = Unit.INSTANCE;
                        } else {
                            j2 = j2;
                        }
                    }
                    screenElements = toolExecution3.getScreenElements();
                    if (screenElements == null) {
                        obj5 = toolExecution3.getContent().get((Object) "elements");
                        if (obj5 instanceof JsonArray) {
                            screenElements = (JsonArray) obj5;
                        } else {
                            screenElements = null;
                        }
                    }
                    progressVersion = actionExecutor2.guards.getProgressVersion();
                    lElementsHash = FingerprintsKt.elementsHash(screenElements);
                    if (lElementsHash != null) {
                        CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                        Unit unit18 = Unit.INSTANCE;
                    }
                    if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                        CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                            }
                        });
                    }
                    if (step2.getOffScreen()) {
                        if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                            lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                            if (lElementsHash2 != null) {
                                jResultFingerprint = lElementsHash2.longValue();
                            } else {
                                jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                            }
                            progressVersion2 = actionExecutor2.guards.getProgressVersion();
                            List list16 = mutableList;
                            if (step2.getReads() != null) {
                                list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                            } else {
                                list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                            }
                            CollectionsKt.addAll(list16, list4);
                            if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                                CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj10) {
                                        return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                    }
                                });
                            }
                        } else if (!step2.getWriting()) {
                        }
                    }
                    FollowUp followUp10 = step2.getFollowUp();
                    List<GuardVerdict> listPlus5 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                    c11232 = c11231;
                    c11232.L$0 = actionExecutor2;
                    c11232.L$1 = step2;
                    c11232.L$2 = call;
                    originPolicy3 = originPolicy2;
                    c11232.L$3 = originPolicy3;
                    c11232.L$4 = mutableList;
                    bArr = null;
                    c11232.L$5 = null;
                    i5 = i4;
                    c11232.I$0 = i5;
                    j3 = j2;
                    c11232.J$0 = j3;
                    c11232.label = 4;
                    objPresent = followUp10.present(toolExecution3, listPlus5, c11232);
                    obj4 = obj2;
                    if (objPresent == obj4) {
                        return obj4;
                    }
                    i6 = i5;
                    actionExecutor3 = actionExecutor2;
                    originPolicy4 = originPolicy3;
                    Step step11 = step2;
                    list3 = mutableList;
                    toolCall = call;
                    j4 = j3;
                    step4 = step11;
                    Presented presented5 = (Presented) objPresent;
                    exec = presented5.getExec();
                    content2 = presented5.getContent();
                    if (originPolicy4.getFrames() == Frames.Caller) {
                        image = bArr;
                    } else {
                        image = bArr;
                    }
                    bArr2 = image;
                    switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                        case 1:
                            z2 = false;
                            if (bArr2 == null) {
                                objBoxInt = null;
                            } else {
                                objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                            }
                            break;
                        case 2:
                            image2 = exec.getImage();
                            if (image2 == null) {
                                image2 = exec.getFrame();
                            }
                            if (image2 != null) {
                                z2 = false;
                                if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                    image2 = null;
                                }
                                if (image2 != null) {
                                    objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                                }
                            } else {
                                z2 = false;
                            }
                            objBoxInt = null;
                            break;
                        case 3:
                            objBoxInt = bArr;
                            z2 = false;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    r9 = objBoxInt;
                    actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                    activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                    if (activityOf != null) {
                        actionExecutor3.recorder.event(activityOf);
                        Unit unit19 = Unit.INSTANCE;
                    }
                    if (originPolicy4.getFrames() == Frames.WhenChanged) {
                        bArr3 = bArr2;
                    } else {
                        bArr3 = bArr2;
                    }
                    if (originPolicy4.getRouteTargets()) {
                        Verb verb5 = step4.getVerb();
                        Origin origin5 = step4.getOrigin();
                        c11232.L$0 = actionExecutor3;
                        c11232.L$1 = step4;
                        c11232.L$2 = toolCall;
                        c11232.L$3 = list3;
                        c11232.L$4 = exec;
                        c11232.L$5 = content2;
                        c11232.L$6 = bArr3;
                        c11232.L$7 = r9;
                        long j11 = j4;
                        c11232.J$0 = j11;
                        c11232.label = 5;
                        j6 = j11;
                        actionExecutor5 = actionExecutor3;
                        objRouteTarget = actionExecutor3.routeTarget(toolCall, verb5, origin5, exec, c11232);
                        obj7 = obj4;
                        if (objRouteTarget == obj7) {
                            return obj7;
                        }
                        jsonObject3 = content2;
                        toolExecution5 = exec;
                        r5 = r9;
                        bArr5 = bArr3;
                        step6 = step4;
                        toolCall3 = toolCall;
                        actionExecutor6 = actionExecutor5;
                        screenSnapshot = (ScreenSnapshot) objRouteTarget;
                        r10 = r5;
                        bArr4 = bArr5;
                        jsonObject2 = jsonObject3;
                        toolExecution4 = toolExecution5;
                        actionExecutor4 = actionExecutor6;
                        toolCall2 = toolCall3;
                        list5 = list3;
                        j5 = j6;
                        step5 = step6;
                    } else {
                        jsonObject2 = content2;
                        toolExecution4 = exec;
                        toolCall2 = toolCall;
                        actionExecutor4 = actionExecutor3;
                        bArr4 = bArr3;
                        step5 = step4;
                        list5 = list3;
                        j5 = j4;
                        screenSnapshot = null;
                        r10 = r9;
                    }
                    traced = step5.getTraced();
                    if (traced != null) {
                        actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                        Unit unit110 = Unit.INSTANCE;
                    }
                    List<GuardVerdict> before5 = step5.getBefore();
                    if (bArr4 != null) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        r30 = r10;
                    } else {
                        r30 = 0;
                    }
                    return new ActionOutcome.Ran(toolExecution4, before5, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
                }
                obj = coroutine_suspended;
                toolExecution2 = toolExecution;
                if (step2.getPacedMs() > 0) {
                    toolExecutionWith$default = ToolExecution.with$default(toolExecution2, null, null, null, null, null, null, null, null, null, toolExecution2.getWaitMs() + step2.getPacedMs(), 511, null);
                } else {
                    toolExecutionWith$default = toolExecution2;
                }
                if (step2.getIdleScrolls() > 0) {
                    toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step2.getIdleScrolls()))))), null, null, null, null, 0L, PointerIconCompat.TYPE_CROSSHAIR, null);
                } else {
                    toolExecutionWith$default2 = toolExecutionWith$default;
                }
                if (Intrinsics.areEqual(toolExecutionWith$default2.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                    z = false;
                } else {
                    z = false;
                }
                if (i != 0) {
                    actionExecutor.recorder.noteChange(iLedgerMark);
                }
                jNow2 = actionExecutor.recorder.now() - jNow;
                FollowUp followUp11 = step2.getFollowUp();
                c11231.L$0 = actionExecutor;
                c11231.L$1 = step2;
                c11231.L$2 = call;
                c11231.L$3 = originPolicy;
                c11231.L$4 = arrayList;
                c11231.I$0 = i2;
                c11231.J$0 = jNow2;
                c11231.label = 2;
                objResolve = followUp11.resolve(toolExecutionWith$default2, c11231);
                obj2 = obj;
                if (objResolve == obj2) {
                    return obj2;
                }
                j = jNow2;
                list = arrayList;
                actionExecutor2 = actionExecutor;
                toolExecution3 = (ToolExecution) objResolve;
                if (toolExecution3 == null) {
                    return new ActionOutcome.Cancelled(step2.getBefore());
                }
                interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                c11231.L$0 = actionExecutor2;
                c11231.L$1 = step2;
                c11231.L$2 = call;
                c11231.L$3 = originPolicy;
                c11231.L$4 = list;
                c11231.L$5 = toolExecution3;
                c11231.I$0 = i2;
                c11231.J$0 = j;
                c11231.label = 3;
                if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                    return obj2;
                }
                originPolicy2 = originPolicy;
                list2 = list;
                j2 = j;
                i4 = i2;
                mutableList = CollectionsKt.toMutableList((Collection) list2);
                List list17 = mutableList;
                if (step2.getOffScreen()) {
                    offScreenGuard = actionExecutor2.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    obj2 = obj2;
                    listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list17, listResult$default);
                obj3 = toolExecution3.getContent().get((Object) "effect");
                if (obj3 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj3;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step2.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj6 = jsonObject.get((Object) "kind");
                        if (obj6 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj6;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            j2 = j2;
                        } else {
                            j2 = j2;
                        }
                        Unit unit111 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj5 = toolExecution3.getContent().get((Object) "elements");
                    if (obj5 instanceof JsonArray) {
                        screenElements = (JsonArray) obj5;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = actionExecutor2.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                    Unit unit112 = Unit.INSTANCE;
                }
                if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                        }
                    });
                }
                if (step2.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = actionExecutor2.guards.getProgressVersion();
                        List list18 = mutableList;
                        if (step2.getReads() != null) {
                            list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list18, list4);
                        if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                }
                            });
                        }
                    } else if (!step2.getWriting()) {
                    }
                }
                FollowUp followUp12 = step2.getFollowUp();
                List<GuardVerdict> listPlus6 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                c11232 = c11231;
                c11232.L$0 = actionExecutor2;
                c11232.L$1 = step2;
                c11232.L$2 = call;
                originPolicy3 = originPolicy2;
                c11232.L$3 = originPolicy3;
                c11232.L$4 = mutableList;
                bArr = null;
                c11232.L$5 = null;
                i5 = i4;
                c11232.I$0 = i5;
                j3 = j2;
                c11232.J$0 = j3;
                c11232.label = 4;
                objPresent = followUp12.present(toolExecution3, listPlus6, c11232);
                obj4 = obj2;
                if (objPresent == obj4) {
                    return obj4;
                }
                i6 = i5;
                actionExecutor3 = actionExecutor2;
                originPolicy4 = originPolicy3;
                Step step12 = step2;
                list3 = mutableList;
                toolCall = call;
                j4 = j3;
                step4 = step12;
                Presented presented6 = (Presented) objPresent;
                exec = presented6.getExec();
                content2 = presented6.getContent();
                if (originPolicy4.getFrames() == Frames.Caller) {
                    image = bArr;
                } else {
                    image = bArr;
                }
                bArr2 = image;
                switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                    case 1:
                        z2 = false;
                        if (bArr2 == null) {
                            objBoxInt = null;
                        } else {
                            objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                        }
                        break;
                    case 2:
                        image2 = exec.getImage();
                        if (image2 == null) {
                            image2 = exec.getFrame();
                        }
                        if (image2 != null) {
                            z2 = false;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                image2 = null;
                            }
                            if (image2 != null) {
                                objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                            }
                        } else {
                            z2 = false;
                        }
                        objBoxInt = null;
                        break;
                    case 3:
                        objBoxInt = bArr;
                        z2 = false;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                r9 = objBoxInt;
                actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    actionExecutor3.recorder.event(activityOf);
                    Unit unit113 = Unit.INSTANCE;
                }
                if (originPolicy4.getFrames() == Frames.WhenChanged) {
                    bArr3 = bArr2;
                } else {
                    bArr3 = bArr2;
                }
                if (originPolicy4.getRouteTargets()) {
                    Verb verb6 = step4.getVerb();
                    Origin origin6 = step4.getOrigin();
                    c11232.L$0 = actionExecutor3;
                    c11232.L$1 = step4;
                    c11232.L$2 = toolCall;
                    c11232.L$3 = list3;
                    c11232.L$4 = exec;
                    c11232.L$5 = content2;
                    c11232.L$6 = bArr3;
                    c11232.L$7 = r9;
                    long j12 = j4;
                    c11232.J$0 = j12;
                    c11232.label = 5;
                    j6 = j12;
                    actionExecutor5 = actionExecutor3;
                    objRouteTarget = actionExecutor3.routeTarget(toolCall, verb6, origin6, exec, c11232);
                    obj7 = obj4;
                    if (objRouteTarget == obj7) {
                        return obj7;
                    }
                    jsonObject3 = content2;
                    toolExecution5 = exec;
                    r5 = r9;
                    bArr5 = bArr3;
                    step6 = step4;
                    toolCall3 = toolCall;
                    actionExecutor6 = actionExecutor5;
                    screenSnapshot = (ScreenSnapshot) objRouteTarget;
                    r10 = r5;
                    bArr4 = bArr5;
                    jsonObject2 = jsonObject3;
                    toolExecution4 = toolExecution5;
                    actionExecutor4 = actionExecutor6;
                    toolCall2 = toolCall3;
                    list5 = list3;
                    j5 = j6;
                    step5 = step6;
                } else {
                    jsonObject2 = content2;
                    toolExecution4 = exec;
                    toolCall2 = toolCall;
                    actionExecutor4 = actionExecutor3;
                    bArr4 = bArr3;
                    step5 = step4;
                    list5 = list3;
                    j5 = j4;
                    screenSnapshot = null;
                    r10 = r9;
                }
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit114 = Unit.INSTANCE;
                }
                List<GuardVerdict> before6 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before6, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            case 2:
                j = c11231.J$0;
                i2 = c11231.I$0;
                list = (List) c11231.L$4;
                originPolicy = (OriginPolicy) c11231.L$3;
                Part.ToolCall toolCall4 = (Part.ToolCall) c11231.L$2;
                Step step13 = (Step) c11231.L$1;
                ActionExecutor actionExecutor7 = (ActionExecutor) c11231.L$0;
                ResultKt.throwOnFailure(obj8);
                objResolve = obj8;
                obj2 = coroutine_suspended;
                step2 = step13;
                call = toolCall4;
                actionExecutor2 = actionExecutor7;
                toolExecution3 = (ToolExecution) objResolve;
                if (toolExecution3 == null) {
                    return new ActionOutcome.Cancelled(step2.getBefore());
                }
                interfaces = ScreenContextKt.getInterfaces(actionExecutor2.tools);
                agentToolDeclared$core = actionExecutor2.tools.declared$core(call.getName());
                c11231.L$0 = actionExecutor2;
                c11231.L$1 = step2;
                c11231.L$2 = call;
                c11231.L$3 = originPolicy;
                c11231.L$4 = list;
                c11231.L$5 = toolExecution3;
                c11231.I$0 = i2;
                c11231.J$0 = j;
                c11231.label = 3;
                if (interfaces.checkAppAccess(agentToolDeclared$core, true, c11231) == obj2) {
                    return obj2;
                }
                originPolicy2 = originPolicy;
                list2 = list;
                j2 = j;
                i4 = i2;
                mutableList = CollectionsKt.toMutableList((Collection) list2);
                List list19 = mutableList;
                if (step2.getOffScreen()) {
                    offScreenGuard = actionExecutor2.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    obj2 = obj2;
                    listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list19, listResult$default);
                obj3 = toolExecution3.getContent().get((Object) "effect");
                if (obj3 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj3;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step2.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj6 = jsonObject.get((Object) "kind");
                        if (obj6 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj6;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            j2 = j2;
                        } else {
                            j2 = j2;
                        }
                        Unit unit115 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj5 = toolExecution3.getContent().get((Object) "elements");
                    if (obj5 instanceof JsonArray) {
                        screenElements = (JsonArray) obj5;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = actionExecutor2.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                    Unit unit116 = Unit.INSTANCE;
                }
                if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                        }
                    });
                }
                if (step2.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = actionExecutor2.guards.getProgressVersion();
                        List list110 = mutableList;
                        if (step2.getReads() != null) {
                            list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list110, list4);
                        if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                }
                            });
                        }
                    } else if (!step2.getWriting()) {
                    }
                }
                FollowUp followUp13 = step2.getFollowUp();
                List<GuardVerdict> listPlus7 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                c11232 = c11231;
                c11232.L$0 = actionExecutor2;
                c11232.L$1 = step2;
                c11232.L$2 = call;
                originPolicy3 = originPolicy2;
                c11232.L$3 = originPolicy3;
                c11232.L$4 = mutableList;
                bArr = null;
                c11232.L$5 = null;
                i5 = i4;
                c11232.I$0 = i5;
                j3 = j2;
                c11232.J$0 = j3;
                c11232.label = 4;
                objPresent = followUp13.present(toolExecution3, listPlus7, c11232);
                obj4 = obj2;
                if (objPresent == obj4) {
                    return obj4;
                }
                i6 = i5;
                actionExecutor3 = actionExecutor2;
                originPolicy4 = originPolicy3;
                Step step14 = step2;
                list3 = mutableList;
                toolCall = call;
                j4 = j3;
                step4 = step14;
                Presented presented7 = (Presented) objPresent;
                exec = presented7.getExec();
                content2 = presented7.getContent();
                if (originPolicy4.getFrames() == Frames.Caller) {
                    image = bArr;
                } else {
                    image = bArr;
                }
                bArr2 = image;
                switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                    case 1:
                        z2 = false;
                        if (bArr2 == null) {
                            objBoxInt = null;
                        } else {
                            objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                        }
                        break;
                    case 2:
                        image2 = exec.getImage();
                        if (image2 == null) {
                            image2 = exec.getFrame();
                        }
                        if (image2 != null) {
                            z2 = false;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                image2 = null;
                            }
                            if (image2 != null) {
                                objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                            }
                        } else {
                            z2 = false;
                        }
                        objBoxInt = null;
                        break;
                    case 3:
                        objBoxInt = bArr;
                        z2 = false;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                r9 = objBoxInt;
                actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    actionExecutor3.recorder.event(activityOf);
                    Unit unit117 = Unit.INSTANCE;
                }
                if (originPolicy4.getFrames() == Frames.WhenChanged) {
                    bArr3 = bArr2;
                } else {
                    bArr3 = bArr2;
                }
                if (originPolicy4.getRouteTargets()) {
                    Verb verb7 = step4.getVerb();
                    Origin origin7 = step4.getOrigin();
                    c11232.L$0 = actionExecutor3;
                    c11232.L$1 = step4;
                    c11232.L$2 = toolCall;
                    c11232.L$3 = list3;
                    c11232.L$4 = exec;
                    c11232.L$5 = content2;
                    c11232.L$6 = bArr3;
                    c11232.L$7 = r9;
                    long j13 = j4;
                    c11232.J$0 = j13;
                    c11232.label = 5;
                    j6 = j13;
                    actionExecutor5 = actionExecutor3;
                    objRouteTarget = actionExecutor3.routeTarget(toolCall, verb7, origin7, exec, c11232);
                    obj7 = obj4;
                    if (objRouteTarget == obj7) {
                        return obj7;
                    }
                    jsonObject3 = content2;
                    toolExecution5 = exec;
                    r5 = r9;
                    bArr5 = bArr3;
                    step6 = step4;
                    toolCall3 = toolCall;
                    actionExecutor6 = actionExecutor5;
                    screenSnapshot = (ScreenSnapshot) objRouteTarget;
                    r10 = r5;
                    bArr4 = bArr5;
                    jsonObject2 = jsonObject3;
                    toolExecution4 = toolExecution5;
                    actionExecutor4 = actionExecutor6;
                    toolCall2 = toolCall3;
                    list5 = list3;
                    j5 = j6;
                    step5 = step6;
                } else {
                    jsonObject2 = content2;
                    toolExecution4 = exec;
                    toolCall2 = toolCall;
                    actionExecutor4 = actionExecutor3;
                    bArr4 = bArr3;
                    step5 = step4;
                    list5 = list3;
                    j5 = j4;
                    screenSnapshot = null;
                    r10 = r9;
                }
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit118 = Unit.INSTANCE;
                }
                List<GuardVerdict> before7 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before7, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            case 3:
                long j14 = c11231.J$0;
                int i7 = c11231.I$0;
                ToolExecution toolExecution6 = (ToolExecution) c11231.L$5;
                list2 = (List) c11231.L$4;
                originPolicy2 = (OriginPolicy) c11231.L$3;
                call = (Part.ToolCall) c11231.L$2;
                step2 = (Step) c11231.L$1;
                actionExecutor2 = (ActionExecutor) c11231.L$0;
                ResultKt.throwOnFailure(obj8);
                toolExecution3 = toolExecution6;
                obj2 = coroutine_suspended;
                j2 = j14;
                i4 = i7;
                mutableList = CollectionsKt.toMutableList((Collection) list2);
                List list111 = mutableList;
                if (step2.getOffScreen()) {
                    offScreenGuard = actionExecutor2.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(call.getName(), step2.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    obj2 = obj2;
                    listResult$default = OperationGuards.result$default(actionExecutor2.guards, call.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list111, listResult$default);
                obj3 = toolExecution3.getContent().get((Object) "effect");
                if (obj3 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj3;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step2.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj6 = jsonObject.get((Object) "kind");
                        if (obj6 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj6;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            j2 = j2;
                        } else {
                            j2 = j2;
                        }
                        Unit unit119 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj5 = toolExecution3.getContent().get((Object) "elements");
                    if (obj5 instanceof JsonArray) {
                        screenElements = (JsonArray) obj5;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = actionExecutor2.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    CollectionsKt.addAll(mutableList, actionExecutor2.guards.frame(i4 + ":" + call.getId(), lElementsHash.longValue()));
                    Unit unit1110 = Unit.INSTANCE;
                }
                if (actionExecutor2.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$15((GuardVerdict) obj10));
                        }
                    });
                }
                if (step2.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step2.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = actionExecutor2.guards.getProgressVersion();
                        List list112 = mutableList;
                        if (step2.getReads() != null) {
                            list4 = actionExecutor2.guards.read(call.getName(), actionExecutor2.guards.firstSeen(jResultFingerprint, step2.getReads()), step2.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(actionExecutor2.guards, call.getName(), OperationGuards.firstSeen$default(actionExecutor2.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list112, list4);
                        if (actionExecutor2.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.mibot.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$16((GuardVerdict) obj10));
                                }
                            });
                        }
                    } else if (!step2.getWriting()) {
                    }
                }
                FollowUp followUp14 = step2.getFollowUp();
                List<GuardVerdict> listPlus8 = CollectionsKt.plus((Collection) step2.getBefore(), (Iterable) mutableList);
                c11232 = c11231;
                c11232.L$0 = actionExecutor2;
                c11232.L$1 = step2;
                c11232.L$2 = call;
                originPolicy3 = originPolicy2;
                c11232.L$3 = originPolicy3;
                c11232.L$4 = mutableList;
                bArr = null;
                c11232.L$5 = null;
                i5 = i4;
                c11232.I$0 = i5;
                j3 = j2;
                c11232.J$0 = j3;
                c11232.label = 4;
                objPresent = followUp14.present(toolExecution3, listPlus8, c11232);
                obj4 = obj2;
                if (objPresent == obj4) {
                    return obj4;
                }
                i6 = i5;
                actionExecutor3 = actionExecutor2;
                originPolicy4 = originPolicy3;
                Step step15 = step2;
                list3 = mutableList;
                toolCall = call;
                j4 = j3;
                step4 = step15;
                Presented presented8 = (Presented) objPresent;
                exec = presented8.getExec();
                content2 = presented8.getContent();
                if (originPolicy4.getFrames() == Frames.Caller) {
                    image = bArr;
                } else {
                    image = bArr;
                }
                bArr2 = image;
                switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                    case 1:
                        z2 = false;
                        if (bArr2 == null) {
                            objBoxInt = null;
                        } else {
                            objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                        }
                        break;
                    case 2:
                        image2 = exec.getImage();
                        if (image2 == null) {
                            image2 = exec.getFrame();
                        }
                        if (image2 != null) {
                            z2 = false;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                image2 = null;
                            }
                            if (image2 != null) {
                                objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                            }
                        } else {
                            z2 = false;
                        }
                        objBoxInt = null;
                        break;
                    case 3:
                        objBoxInt = bArr;
                        z2 = false;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                r9 = objBoxInt;
                actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    actionExecutor3.recorder.event(activityOf);
                    Unit unit1111 = Unit.INSTANCE;
                }
                if (originPolicy4.getFrames() == Frames.WhenChanged) {
                    bArr3 = bArr2;
                } else {
                    bArr3 = bArr2;
                }
                if (originPolicy4.getRouteTargets()) {
                    Verb verb8 = step4.getVerb();
                    Origin origin8 = step4.getOrigin();
                    c11232.L$0 = actionExecutor3;
                    c11232.L$1 = step4;
                    c11232.L$2 = toolCall;
                    c11232.L$3 = list3;
                    c11232.L$4 = exec;
                    c11232.L$5 = content2;
                    c11232.L$6 = bArr3;
                    c11232.L$7 = r9;
                    long j15 = j4;
                    c11232.J$0 = j15;
                    c11232.label = 5;
                    j6 = j15;
                    actionExecutor5 = actionExecutor3;
                    objRouteTarget = actionExecutor3.routeTarget(toolCall, verb8, origin8, exec, c11232);
                    obj7 = obj4;
                    if (objRouteTarget == obj7) {
                        return obj7;
                    }
                    jsonObject3 = content2;
                    toolExecution5 = exec;
                    r5 = r9;
                    bArr5 = bArr3;
                    step6 = step4;
                    toolCall3 = toolCall;
                    actionExecutor6 = actionExecutor5;
                    screenSnapshot = (ScreenSnapshot) objRouteTarget;
                    r10 = r5;
                    bArr4 = bArr5;
                    jsonObject2 = jsonObject3;
                    toolExecution4 = toolExecution5;
                    actionExecutor4 = actionExecutor6;
                    toolCall2 = toolCall3;
                    list5 = list3;
                    j5 = j6;
                    step5 = step6;
                } else {
                    jsonObject2 = content2;
                    toolExecution4 = exec;
                    toolCall2 = toolCall;
                    actionExecutor4 = actionExecutor3;
                    bArr4 = bArr3;
                    step5 = step4;
                    list5 = list3;
                    j5 = j4;
                    screenSnapshot = null;
                    r10 = r9;
                }
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit1112 = Unit.INSTANCE;
                }
                List<GuardVerdict> before8 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before8, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            case 4:
                long j16 = c11231.J$0;
                int i8 = c11231.I$0;
                List list20 = (List) c11231.L$4;
                OriginPolicy originPolicy5 = (OriginPolicy) c11231.L$3;
                Part.ToolCall toolCall5 = (Part.ToolCall) c11231.L$2;
                Step step16 = (Step) c11231.L$1;
                ActionExecutor actionExecutor8 = (ActionExecutor) c11231.L$0;
                ResultKt.throwOnFailure(obj8);
                list3 = list20;
                originPolicy4 = originPolicy5;
                toolCall = toolCall5;
                objPresent = obj8;
                actionExecutor3 = actionExecutor8;
                bArr = null;
                i6 = i8;
                step4 = step16;
                j4 = j16;
                c11232 = c11231;
                obj4 = coroutine_suspended;
                Presented presented9 = (Presented) objPresent;
                exec = presented9.getExec();
                content2 = presented9.getContent();
                if (originPolicy4.getFrames() == Frames.Caller) {
                    image = bArr;
                } else {
                    image = bArr;
                }
                bArr2 = image;
                switch (WhenMappings.$EnumSwitchMapping$0[originPolicy4.getFrames().ordinal()]) {
                    case 1:
                        z2 = false;
                        if (bArr2 == null) {
                            objBoxInt = null;
                        } else {
                            objBoxInt = Boxing.boxInt(actionExecutor3.recorder.nextShot());
                        }
                        break;
                    case 2:
                        image2 = exec.getImage();
                        if (image2 == null) {
                            image2 = exec.getFrame();
                        }
                        if (image2 != null) {
                            z2 = false;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                image2 = null;
                            }
                            if (image2 != null) {
                                objBoxInt = actionExecutor3.recorder.saveFrame(image2);
                            }
                        } else {
                            z2 = false;
                        }
                        objBoxInt = null;
                        break;
                    case 3:
                        objBoxInt = bArr;
                        z2 = false;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                r9 = objBoxInt;
                actionExecutor3.recorder.result(i6, toolCall.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), r9, j4, originPolicy4.getSource(), toolCall.getId(), exec.getWaitMs());
                activityOf = ActivityRecord.INSTANCE.of(actionExecutor3.tools, toolCall.getName(), step4.getArgs(), exec, i6, originPolicy4.getSource(), toolCall.getId(), actionExecutor3.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    actionExecutor3.recorder.event(activityOf);
                    Unit unit1113 = Unit.INSTANCE;
                }
                if (originPolicy4.getFrames() == Frames.WhenChanged) {
                    bArr3 = bArr2;
                } else {
                    bArr3 = bArr2;
                }
                if (originPolicy4.getRouteTargets()) {
                    Verb verb9 = step4.getVerb();
                    Origin origin9 = step4.getOrigin();
                    c11232.L$0 = actionExecutor3;
                    c11232.L$1 = step4;
                    c11232.L$2 = toolCall;
                    c11232.L$3 = list3;
                    c11232.L$4 = exec;
                    c11232.L$5 = content2;
                    c11232.L$6 = bArr3;
                    c11232.L$7 = r9;
                    long j17 = j4;
                    c11232.J$0 = j17;
                    c11232.label = 5;
                    j6 = j17;
                    actionExecutor5 = actionExecutor3;
                    objRouteTarget = actionExecutor3.routeTarget(toolCall, verb9, origin9, exec, c11232);
                    obj7 = obj4;
                    if (objRouteTarget == obj7) {
                        return obj7;
                    }
                    jsonObject3 = content2;
                    toolExecution5 = exec;
                    r5 = r9;
                    bArr5 = bArr3;
                    step6 = step4;
                    toolCall3 = toolCall;
                    actionExecutor6 = actionExecutor5;
                    screenSnapshot = (ScreenSnapshot) objRouteTarget;
                    r10 = r5;
                    bArr4 = bArr5;
                    jsonObject2 = jsonObject3;
                    toolExecution4 = toolExecution5;
                    actionExecutor4 = actionExecutor6;
                    toolCall2 = toolCall3;
                    list5 = list3;
                    j5 = j6;
                    step5 = step6;
                } else {
                    jsonObject2 = content2;
                    toolExecution4 = exec;
                    toolCall2 = toolCall;
                    actionExecutor4 = actionExecutor3;
                    bArr4 = bArr3;
                    step5 = step4;
                    list5 = list3;
                    j5 = j4;
                    screenSnapshot = null;
                    r10 = r9;
                }
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit1114 = Unit.INSTANCE;
                }
                List<GuardVerdict> before9 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before9, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            case 5:
                long j18 = c11231.J$0;
                Integer num = (Integer) c11231.L$7;
                bArr5 = (byte[]) c11231.L$6;
                jsonObject3 = (JsonObject) c11231.L$5;
                toolExecution5 = (ToolExecution) c11231.L$4;
                List list21 = (List) c11231.L$3;
                toolCall3 = (Part.ToolCall) c11231.L$2;
                Step step17 = (Step) c11231.L$1;
                actionExecutor6 = (ActionExecutor) c11231.L$0;
                ResultKt.throwOnFailure(obj8);
                j6 = j18;
                objRouteTarget = obj8;
                step6 = step17;
                z2 = false;
                list3 = list21;
                r5 = num;
                screenSnapshot = (ScreenSnapshot) objRouteTarget;
                r10 = r5;
                bArr4 = bArr5;
                jsonObject2 = jsonObject3;
                toolExecution4 = toolExecution5;
                actionExecutor4 = actionExecutor6;
                toolCall2 = toolCall3;
                list5 = list3;
                j5 = j6;
                step5 = step6;
                traced = step5.getTraced();
                if (traced != null) {
                    actionExecutor4.recorder.event(new RunEvent.State(actionExecutor4.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit1115 = Unit.INSTANCE;
                }
                List<GuardVerdict> before10 = step5.getBefore();
                if (bArr4 != null) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    r30 = r10;
                } else {
                    r30 = 0;
                }
                return new ActionOutcome.Ran(toolExecution4, before10, list5, jsonObject2, j5, r30, bArr4, screenSnapshot);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ran$lambda$15(GuardVerdict it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCode(), "no_progress");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ran$lambda$16(GuardVerdict it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCode(), "no_progress");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(Step s, SubActions sub, Continuation<? super ToolExecution> continuation) {
        C11211 c11211;
        long cap;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C11211) {
            c11211 = (C11211) continuation;
            if ((c11211.label & Integer.MIN_VALUE) != 0) {
                c11211.label -= Integer.MIN_VALUE;
            } else {
                c11211 = new C11211(continuation);
            }
        } else {
            c11211 = new C11211(continuation);
        }
        Object $result = c11211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Part.ToolCall call = (!s.getOffScreen() || this.offScreen == null) ? s.getCall() : this.offScreen.capTimeout(s.getCall(), s.getArgs());
                Long actionCapMs = s.getOrigin().getPolicy().getActionCapMs();
                if (actionCapMs == null) {
                    ToolDispatcher toolDispatcher = this.tools;
                    ActionPass actionPass = this.pass;
                    Integer numBoxInt = Boxing.boxInt(s.getOrigin().getStep());
                    c11211.label = 1;
                    Object objExecute = toolDispatcher.execute(call, actionPass, numBoxInt, sub, c11211);
                    return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
                }
                cap = actionCapMs.longValue();
                C11222 c11222 = new C11222(call, s, sub, null);
                c11211.J$0 = cap;
                c11211.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(cap, c11222, c11211);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                cap = c11211.J$0;
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution toolExecution = (ToolExecution) objWithTimeoutOrNull;
        if (toolExecution != null) {
            return toolExecution;
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(builder$iv, "error", "action_timeout");
        JsonElementBuildersKt.put(builder$iv, "message", "the action did not finish within " + (cap / ((long) 1000)) + " s; read the screen before going on");
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    /* JADX INFO: renamed from: com.mibot.core.action.ActionExecutor$execute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.action.ActionExecutor$execute$2", f = "ActionExecutor.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
    static final class C11222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Part.ToolCall $call;
        final /* synthetic */ Step $s;
        final /* synthetic */ SubActions $sub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11222(Part.ToolCall toolCall, Step step, SubActions subActions, Continuation<? super C11222> continuation) {
            super(2, continuation);
            this.$call = toolCall;
            this.$s = step;
            this.$sub = subActions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionExecutor.this.new C11222(this.$call, this.$s, this.$sub, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecution> continuation) {
            return ((C11222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objExecute = ActionExecutor.this.tools.execute(this.$call, ActionExecutor.this.pass, Boxing.boxInt(this.$s.getOrigin().getStep()), this.$sub, this);
                    return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x0161  */
    /* JADX WARN: Code duplicated, block: B:55:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x018a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object routeTarget(Part.ToolCall toolCall, Verb verb, Origin origin, ToolExecution exec, Continuation<? super ScreenSnapshot> continuation) {
        C11241 c11241;
        ActionExecutor actionExecutor;
        Part.ToolCall call;
        Origin origin2;
        ScreenSnapshot screenSnapshot;
        boolean effective;
        String source;
        Anchors none;
        Interfaces ui;
        Pair<Selector, Anchors> pairLastActionTarget;
        String args;
        Object objPeek;
        boolean effective2;
        Pair<Selector, Anchors> pair;
        String source2;
        Interfaces ui2;
        String args2;
        Anchors none2;
        ScreenSnapshot seen;
        Anchors after;
        boolean z;
        Anchors anchorsAnchorsAfter;
        if (continuation instanceof C11241) {
            c11241 = (C11241) continuation;
            if ((c11241.label & Integer.MIN_VALUE) != 0) {
                c11241.label -= Integer.MIN_VALUE;
            } else {
                c11241 = new C11241(continuation);
            }
        } else {
            c11241 = new C11241(continuation);
        }
        Object $result = c11241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11241.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                actionExecutor = this;
                call = toolCall;
                origin2 = origin;
                screenSnapshot = null;
                if (actionExecutor.tools.getCaptureTargets()) {
                    ToolInfo toolInfo = actionExecutor.tools.getIndex().get(call.getName());
                    if (toolInfo != null && toolInfo.getRoutable()) {
                        Object obj = exec.getContent().get("secret");
                        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                        boolean secret = !(jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false)) : false);
                        Redactor redactor = Redactor.INSTANCE;
                        String argsJson = call.getArgsJson();
                        boolean secret2 = secret;
                        String args3 = redactor.args(verb, argsJson, secret2);
                        effective = RouteKt.effectiveWrite(verb, exec.getContent());
                        source = origin2.getPolicy().getSource();
                        none = new Anchors(null, CollectionsKt.emptyList());
                        ui = ScreenContextKt.getInterfaces(actionExecutor.tools);
                        pairLastActionTarget = ui.lastActionTarget();
                        if (pairLastActionTarget == null) {
                            if (effective) {
                                actionExecutor.recorder.event(new RunEvent.ActionTarget(actionExecutor.recorder.now(), origin2.getStep(), call.getName(), args3, (Selector) null, none, none, true, call.getId(), false, source, true, 512, (DefaultConstructorMarker) null));
                            }
                            return null;
                        }
                        if (effective) {
                            c11241.L$0 = actionExecutor;
                            c11241.L$1 = call;
                            c11241.L$2 = origin2;
                            c11241.L$3 = args3;
                            c11241.L$4 = source;
                            c11241.L$5 = none;
                            c11241.L$6 = ui;
                            c11241.L$7 = pairLastActionTarget;
                            c11241.Z$0 = effective;
                            c11241.label = 1;
                            objPeek = ui.peek(c11241);
                            if (objPeek == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            effective2 = effective;
                            pair = pairLastActionTarget;
                            source2 = source;
                            ui2 = ui;
                            args2 = args3;
                            none2 = none;
                            screenSnapshot = (ScreenSnapshot) objPeek;
                            ui = ui2;
                            args = args2;
                            source = source2;
                            none = none2;
                            pairLastActionTarget = pair;
                            effective = effective2;
                        } else {
                            args = args3;
                        }
                        seen = screenSnapshot;
                        if (seen != null || (anchorsAnchorsAfter = ui.anchorsAfter(seen)) == null) {
                            after = none;
                        } else {
                            after = anchorsAnchorsAfter;
                        }
                        ActionRecorder actionRecorder = actionExecutor.recorder;
                        long jNow = actionExecutor.recorder.now();
                        int step = origin2.getStep();
                        String name = call.getName();
                        Selector first = pairLastActionTarget.getFirst();
                        Anchors second = pairLastActionTarget.getSecond();
                        if (effective) {
                            z = true;
                        } else {
                            z = false;
                        }
                        actionRecorder.event(new RunEvent.ActionTarget(jNow, step, name, args, first, second, after, z, call.getId(), ui.lastActionProtected(), source, false, 2048, (DefaultConstructorMarker) null));
                        return seen;
                    }
                }
                return null;
            case 1:
                effective2 = c11241.Z$0;
                pair = (Pair) c11241.L$7;
                ui2 = (Interfaces) c11241.L$6;
                none2 = (Anchors) c11241.L$5;
                String source3 = (String) c11241.L$4;
                args2 = (String) c11241.L$3;
                origin2 = (Origin) c11241.L$2;
                call = (Part.ToolCall) c11241.L$1;
                actionExecutor = (ActionExecutor) c11241.L$0;
                ResultKt.throwOnFailure($result);
                source2 = source3;
                objPeek = $result;
                screenSnapshot = (ScreenSnapshot) objPeek;
                ui = ui2;
                args = args2;
                source = source2;
                none = none2;
                pairLastActionTarget = pair;
                effective = effective2;
                seen = screenSnapshot;
                if (seen != null) {
                    after = none;
                } else {
                    after = none;
                }
                ActionRecorder actionRecorder2 = actionExecutor.recorder;
                long jNow2 = actionExecutor.recorder.now();
                int step2 = origin2.getStep();
                String name2 = call.getName();
                Selector first2 = pairLastActionTarget.getFirst();
                Anchors second2 = pairLastActionTarget.getSecond();
                if (effective) {
                    z = true;
                } else {
                    z = false;
                }
                actionRecorder2.event(new RunEvent.ActionTarget(jNow2, step2, name2, args, first2, second2, after, z, call.getId(), ui.lastActionProtected(), source, false, 2048, (DefaultConstructorMarker) null));
                return seen;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final ActionOutcome ownApp(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, FollowUp followUp) {
        JsonObject content = Refusals.INSTANCE.content(Refusals.OWN_APP, origin.getPolicy().getRefusals(), before, null, null);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(content);
            ActionRecorder.result$default(this.recorder, origin.getStep(), call.getName(), this.tools.verb(call.getName()), content, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), 0L, 1024, null);
        }
        return new ActionOutcome.Refused(Refusals.OWN_APP, content, before, null, 8, null);
    }

    private final ActionOutcome.Refused refuse(String code, Origin origin, List<GuardVerdict> before) {
        return new ActionOutcome.Refused(code, Refusals.INSTANCE.content(code, origin.getPolicy().getRefusals(), before, null, null), before, null, 8, null);
    }

    private final ActionOutcome approvalUnavailable(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, FollowUp followUp) {
        JsonObject content = Refusals.INSTANCE.content("approval_unavailable", origin.getPolicy().getRefusals(), before, hit, null);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(content);
            ActionRecorder.result$default(this.recorder, origin.getStep(), call.getName(), this.tools.verb(call.getName()), content, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), 0L, 1024, null);
        }
        return new ActionOutcome.Refused("approval_unavailable", content, before, hit);
    }

    private final ActionOutcome declined(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, ToolExecution answer, FollowUp followUp, String code) {
        this.recorder.confirmation(hit, Intrinsics.areEqual(code, "confirmation_declined") ? "declined" : "denied");
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(answer.getContent());
            ActionRecorder.result$default(this.recorder, origin.getStep(), call.getName(), this.tools.verb(call.getName()), answer.getContent(), this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), 0L, 1024, null);
        }
        return new ActionOutcome.Refused(code, answer.getContent(), before, hit);
    }

    private final ActionOutcome blocked(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, String reason, FollowUp followUp) {
        this.recorder.confirmation(hit, reason != null ? "mismatch" : "required");
        String code = reason != null ? "confirmation_mismatch" : "confirmation_required";
        JsonObject content = Refusals.INSTANCE.content(code, origin.getPolicy().getRefusals(), before, hit, reason);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(content);
            ActionRecorder.result$default(this.recorder, origin.getStep(), call.getName(), this.tools.verb(call.getName()), content, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), 0L, 1024, null);
        }
        return new ActionOutcome.Refused(code, content, before, hit);
    }
}
