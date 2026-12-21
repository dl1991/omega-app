package com.mibot.core.vision;

import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VisionService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/vision/VisionService;", "", "model", "Lcom/mibot/core/model/ChatModel;", "ops", "Lcom/mibot/core/vision/ImageOps;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/vision/ImageOps;)V", "getOps", "()Lcom/mibot/core/vision/ImageOps;", "groundingVerified", "", "getGroundingVerified", "()Z", "ask", "", "system", "text", "images", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisionService {
    private final ChatModel model;
    private final ImageOps ops;

    /* JADX INFO: renamed from: com.mibot.core.vision.VisionService$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.VisionService", f = "VisionService.kt", i = {}, l = {21}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VisionService.this.ask(null, null, null, this);
        }
    }

    public VisionService(ChatModel model, ImageOps ops) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(ops, "ops");
        this.model = model;
        this.ops = ops;
    }

    public final ImageOps getOps() {
        return this.ops;
    }

    public final boolean getGroundingVerified() {
        return this.model.getCapabilities().getGroundingVerified();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ask(String system, String text, List<byte[]> list, Continuation<? super String> continuation) throws ModelError.BadResponse {
        AnonymousClass1 anonymousClass1;
        Object objComplete;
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
                List listListOf = CollectionsKt.listOf(new Part.Text(text));
                List<byte[]> $this$map$iv = list;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    byte[] it = (byte[]) item$iv$iv;
                    destination$iv$iv.add(ModelImage.part$default(ModelImage.INSTANCE, it, this.ops, null, 4, null));
                }
                List parts = CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
                ChatModel chatModel = this.model;
                List<Message> listListOf2 = CollectionsKt.listOf(new Message(Role.User, parts, Author.Mika));
                List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                anonymousClass1.label = 1;
                objComplete = chatModel.complete(system, listListOf2, listEmptyList, anonymousClass1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objComplete = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ModelReply reply = (ModelReply) objComplete;
        Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        String answer = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.vision.VisionService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VisionService.ask$lambda$1((Part.Text) obj);
            }
        }, 30, null);
        if (StringsKt.isBlank(answer)) {
            throw new ModelError.BadResponse("视觉模型没有给出回答", null, 2, null);
        }
        return answer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ask$lambda$1(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
