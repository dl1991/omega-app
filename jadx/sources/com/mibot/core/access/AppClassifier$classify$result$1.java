package com.mibot.core.access;

import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.prompt.Prompts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AppClassifier.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "Lcom/mibot/core/access/AppClassification;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.access.AppClassifier$classify$result$1", f = "AppClassifier.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
final class AppClassifier$classify$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends AppClassification>>, Object> {
    final /* synthetic */ List<Pair<String, String>> $apps;
    final /* synthetic */ ChatModel $candidate;
    final /* synthetic */ JsonObject $input;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppClassifier$classify$result$1(ChatModel chatModel, JsonObject jsonObject, List<Pair<String, String>> list, Continuation<? super AppClassifier$classify$result$1> continuation) {
        super(2, continuation);
        this.$candidate = chatModel;
        this.$input = jsonObject;
        this.$apps = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppClassifier$classify$result$1(this.$candidate, this.$input, this.$apps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends AppClassification>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, AppClassification>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, AppClassification>> continuation) {
        return ((AppClassifier$classify$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objComplete = this.$candidate.complete(Prompts.INSTANCE.role("app_classifier"), CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(this.$input.toString())), Author.User)), CollectionsKt.emptyList(), this);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objComplete;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ModelReply reply = (ModelReply) $result;
        AppClassifier.Companion companion = AppClassifier.INSTANCE;
        Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.access.AppClassifier$classify$result$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppClassifier$classify$result$1.invokeSuspend$lambda$0((Part.Text) obj);
            }
        }, 30, null);
        Iterable $this$map$iv = this.$apps;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv2.add((String) it.getFirst());
        }
        return companion.parse(strJoinToString$default, CollectionsKt.toSet((List) destination$iv$iv2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(Part.Text it) {
        return it.getText();
    }
}
