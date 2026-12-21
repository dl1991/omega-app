package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a&\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"withHint", "Lcom/mibot/core/tool/ToolExecution;", "r", "hint", "", "unreadable", "ctx", "Lcom/mibot/core/tool/ToolContext;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;Lcom/mibot/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 2, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class AppToolsKt {

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.AppToolsKt$unreadable$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.AppToolsKt", f = "AppTools.kt", i = {0, 0}, l = {238}, m = "unreadable", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "r"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToolsKt.unreadable(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution withHint(ToolExecution r, String hint) {
        String[] strArr = new String[2];
        Object obj = r.getContent().get("hint");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        strArr[0] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        strArr[1] = hint;
        String all = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return new ToolExecution(new JsonObject(MapsKt.plus(r.getContent(), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(all)))), (byte[]) null, r.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object unreadable(ToolContext ctx, String str, ToolExecution r, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String p;
        Object objPeek;
        ToolExecution r2;
        boolean z;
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
                p = str;
                ScreenSession session = ScreenContextKt.getSession(ctx);
                anonymousClass1.L$0 = p;
                anonymousClass1.L$1 = r;
                anonymousClass1.label = 1;
                objPeek = session.peek(anonymousClass1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = r;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                r2 = (ToolExecution) anonymousClass1.L$1;
                String p2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                p = p2;
                objPeek = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot s = (ScreenSnapshot) objPeek;
        if (Intrinsics.areEqual(s != null ? s.getUnreadableApp() : null, p)) {
            Iterable $this$any$iv = s.getElements();
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    UiElement it = (UiElement) element$iv;
                    if (it.getMeaningful()) {
                        z = true;
                    }
                }
                z = false;
            }
            if (!z) {
                return withHint(new ToolExecution(new JsonObject(MapsKt.plus(r2.getContent(), TuplesKt.to("readable", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))))), (byte[]) null, r2.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null), Feedback.INSTANCE.format("unreadable_window", new Pair[]{TuplesKt.to(KnowledgeIndex.APP, p)}));
            }
        }
        return r2;
    }
}
