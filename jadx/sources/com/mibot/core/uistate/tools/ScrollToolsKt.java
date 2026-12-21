package com.mibot.core.uistate.tools;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScrollTools.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"swipeNormalized", "Lcom/mibot/core/tool/ToolExecution;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "x1", "", "y1", "x2", "y2", "durationMs", "", "(Lcom/mibot/core/tool/ToolContext;IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScrollToolsKt {

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.ScrollToolsKt$swipeNormalized$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.ScrollToolsKt", f = "ScrollTools.kt", i = {0, 0, 0, 0, 0, 0}, l = {99, 100}, m = "swipeNormalized", n = {"ctx", "x1", "y1", "x2", "y2", "durationMs"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScrollToolsKt.swipeNormalized(null, 0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object swipeNormalized(ToolContext ctx, int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objLastOrSnapshot;
        ToolContext ctx2;
        int y3;
        long durationMs2;
        int x3;
        int x4;
        int x5;
        Object objSwipe;
        ToolContext toolContext;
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
                anonymousClass1.L$0 = ctx;
                anonymousClass1.I$0 = x1;
                anonymousClass1.I$1 = y1;
                anonymousClass1.I$2 = x2;
                anonymousClass1.I$3 = y2;
                anonymousClass1.J$0 = durationMs;
                anonymousClass1.label = 1;
                objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx, anonymousClass1);
                if (objLastOrSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                y3 = y2;
                durationMs2 = durationMs;
                x3 = x2;
                x4 = x1;
                x5 = y1;
                ScreenSnapshot s = (ScreenSnapshot) objLastOrSnapshot;
                ScreenPort screen = ScreenContextKt.getScreen(ctx2);
                int px = ScreenSessionKt.toPx(x4, s.getWidth());
                int px2 = ScreenSessionKt.toPx(x5, s.getHeight());
                int px3 = ScreenSessionKt.toPx(x3, s.getWidth());
                int px4 = ScreenSessionKt.toPx(y3, s.getHeight());
                anonymousClass1.L$0 = ctx2;
                anonymousClass1.label = 2;
                objSwipe = screen.swipe(px, px2, px3, px4, durationMs2, anonymousClass1);
                if (objSwipe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = ctx2;
                return ScreenContextKt.action(toolContext, (ActionResult) objSwipe);
            case 1:
                long durationMs3 = anonymousClass1.J$0;
                int y4 = anonymousClass1.I$3;
                int x6 = anonymousClass1.I$2;
                int y5 = anonymousClass1.I$1;
                int x7 = anonymousClass1.I$0;
                ToolContext ctx3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                durationMs2 = durationMs3;
                y3 = y4;
                x3 = x6;
                ctx2 = ctx3;
                objLastOrSnapshot = $result;
                x4 = x7;
                x5 = y5;
                ScreenSnapshot s2 = (ScreenSnapshot) objLastOrSnapshot;
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx2);
                int px5 = ScreenSessionKt.toPx(x4, s2.getWidth());
                int px6 = ScreenSessionKt.toPx(x5, s2.getHeight());
                int px7 = ScreenSessionKt.toPx(x3, s2.getWidth());
                int px8 = ScreenSessionKt.toPx(y3, s2.getHeight());
                anonymousClass1.L$0 = ctx2;
                anonymousClass1.label = 2;
                objSwipe = screen2.swipe(px5, px6, px7, px8, durationMs2, anonymousClass1);
                if (objSwipe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = ctx2;
                return ScreenContextKt.action(toolContext, (ActionResult) objSwipe);
            case 2:
                toolContext = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objSwipe = $result;
                return ScreenContextKt.action(toolContext, (ActionResult) objSwipe);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
