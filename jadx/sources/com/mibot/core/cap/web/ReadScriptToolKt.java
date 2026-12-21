package com.mibot.core.cap.web;

import com.mibot.cap.web.WebScreen;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.WebInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadScriptTool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"timeoutProp", "Lkotlinx/serialization/json/JsonObject;", "readScript", "Lcom/mibot/core/tool/ToolExecution;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "code", "", "args", "timeoutMs", "", "what", "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadScriptToolKt {

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ReadScriptToolKt$readScript$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.ReadScriptToolKt", f = "ReadScriptTool.kt", i = {0, 0}, l = {31}, m = "readScript", n = {"ctx", "what"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptToolKt.readScript(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject timeoutProp() {
        return ToolDefKt.m8855int("Time limit, 1000-30000 ms (default 10000).", 1000, 30000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object readScript(ToolContext ctx, String code, JsonObject args, int timeoutMs, String what, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objEvaluate;
        ToolContext ctx2;
        String str;
        WebInfo web;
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
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    WebPort web2 = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web2);
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = what;
                    anonymousClass1.label = 1;
                    objEvaluate = web2.evaluate(code, timeoutMs, args, anonymousClass1);
                    if (objEvaluate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx2 = ctx;
                    str = what;
                    break;
                    break;
                case 1:
                    str = (String) anonymousClass1.L$1;
                    ctx2 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objEvaluate = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final EvalJs r = (EvalJs) objEvaluate;
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
            String url = (lastSnapshot == null || (web = lastSnapshot.getWeb()) == null) ? null : web.getUrl();
            if (r instanceof EvalJs.Failed) {
                return ToolResultsKt.fail$default(((EvalJs.Failed) r).getError(), ((EvalJs.Failed) r).getMessage(), false, 4, null);
            }
            if (!(r instanceof EvalJs.Ok)) {
                throw new NoWhenBranchMatchedException();
            }
            ToolExecution toolExecutionOk = ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.ReadScriptToolKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadScriptToolKt.readScript$lambda$0(r, (JsonObjectBuilder) obj);
                }
            });
            Observation[] observationArr = new Observation[1];
            observationArr[0] = PageReadsKt.webRead$default(str + "(" + (url == null ? "当前网页" : url) + ")\n" + ((EvalJs.Ok) r).getJson(), url, null, 4, null);
            return toolExecutionOk.observing(observationArr);
        } catch (WebDialogOpen e) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed e2) {
            return ToolResultsKt.failCode(WebScreen.TAB_CRASHED);
        } catch (WebTabHandedOver e3) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readScript$lambda$0(EvalJs $r, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "result", Untrusted.INSTANCE.wrap(((EvalJs.Ok) $r).getJson()));
        JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(((EvalJs.Ok) $r).getTruncated()));
        if (((EvalJs.Ok) $r).getFresh()) {
            JsonElementBuildersKt.put(ok, "state", "new");
        }
        return Unit.INSTANCE;
    }
}
