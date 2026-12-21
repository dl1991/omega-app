package com.openminis.app.ui.chat.search;

import com.openminis.app.ui.chat.FlatChatItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: ChatSearchController.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$PieceCacheEntry;", "Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.search.ChatSearchController$runSearch$1$outcome$1", f = "ChatSearchController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatSearchController$runSearch$1$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends Integer, ? extends Map<String, ? extends ChatSearchUnits.PieceCacheEntry>, ? extends ChatSearchResult>>, Object> {
    final /* synthetic */ Map<String, ChatSearchUnits.PieceCacheEntry> $cache;
    final /* synthetic */ String $q;
    final /* synthetic */ List<FlatChatItem> $snapshot;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChatSearchController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatSearchController$runSearch$1$outcome$1(List<? extends FlatChatItem> list, ChatSearchController chatSearchController, Map<String, ChatSearchUnits.PieceCacheEntry> map, String str, Continuation<? super ChatSearchController$runSearch$1$outcome$1> continuation) {
        super(2, continuation);
        this.$snapshot = list;
        this.this$0 = chatSearchController;
        this.$cache = map;
        this.$q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatSearchController$runSearch$1$outcome$1 chatSearchController$runSearch$1$outcome$1 = new ChatSearchController$runSearch$1$outcome$1(this.$snapshot, this.this$0, this.$cache, this.$q, continuation);
        chatSearchController$runSearch$1$outcome$1.L$0 = obj;
        return chatSearchController$runSearch$1$outcome$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Integer, ? extends Map<String, ? extends ChatSearchUnits.PieceCacheEntry>, ? extends ChatSearchResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<Integer, ? extends Map<String, ChatSearchUnits.PieceCacheEntry>, ChatSearchResult>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<Integer, ? extends Map<String, ChatSearchUnits.PieceCacheEntry>, ChatSearchResult>> continuation) {
        return ((ChatSearchController$runSearch$1$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChatSearchResult result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                Pair<List<ChatSearchUnit>, Map<String, ChatSearchUnits.PieceCacheEntry>> pairBuild = ChatSearchUnits.INSTANCE.build(this.$snapshot, this.this$0.source, this.$cache, new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchController$runSearch$1$outcome$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatSearchController$runSearch$1$outcome$1.invokeSuspend$lambda$0($this$withContext));
                    }
                });
                if (pairBuild == null || (result = ChatSearchEngine.INSTANCE.search(pairBuild.getFirst(), this.$q, (12 & 4) != 0 ? 200 : 0, (12 & 8) != 0 ? 2000 : 0, (12 & 16) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchEngine$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatSearchEngine.search$lambda$0());
                    }
                } : new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchController$runSearch$1$outcome$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatSearchController$runSearch$1$outcome$1.invokeSuspend$lambda$1($this$withContext));
                    }
                })) == null) {
                    return null;
                }
                return new Triple(Boxing.boxInt(pairBuild.getFirst().size()), pairBuild.getSecond(), result);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(CoroutineScope $$this$withContext) {
        return !CoroutineScopeKt.isActive($$this$withContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(CoroutineScope $$this$withContext) {
        return !CoroutineScopeKt.isActive($$this$withContext);
    }
}
