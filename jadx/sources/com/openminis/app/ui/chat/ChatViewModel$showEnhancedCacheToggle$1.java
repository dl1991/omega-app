package com.openminis.app.ui.chat;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "entryId", "", "config", "Lcom/openminis/app/data/model/ProviderConfig;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$showEnhancedCacheToggle$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$showEnhancedCacheToggle$1 extends SuspendLambda implements Function3<String, ProviderConfig, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    ChatViewModel$showEnhancedCacheToggle$1(Continuation<? super ChatViewModel$showEnhancedCacheToggle$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, ProviderConfig providerConfig, Continuation<? super Boolean> continuation) {
        ChatViewModel$showEnhancedCacheToggle$1 chatViewModel$showEnhancedCacheToggle$1 = new ChatViewModel$showEnhancedCacheToggle$1(continuation);
        chatViewModel$showEnhancedCacheToggle$1.L$0 = str;
        chatViewModel$showEnhancedCacheToggle$1.L$1 = providerConfig;
        return chatViewModel$showEnhancedCacheToggle$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ModelEntry modelEntry;
        Object next;
        ModelEntry it;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String entryId = (String) this.L$0;
                ProviderConfig config = (ProviderConfig) this.L$1;
                Object obj2 = null;
                if (entryId != null) {
                    Iterator<T> it2 = config.getModelEntries().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            it = (ModelEntry) next;
                        } else {
                            next = null;
                        }
                        modelEntry = (ModelEntry) next;
                    } while (!Intrinsics.areEqual(it.getId(), entryId));
                    modelEntry = (ModelEntry) next;
                } else {
                    modelEntry = null;
                }
                ModelEntry entry = modelEntry;
                if (entry != null) {
                    for (Object obj3 : config.getInstances()) {
                        ProviderInstance it3 = (ProviderInstance) obj3;
                        if (Intrinsics.areEqual(it3.getId(), entry.getProviderInstanceId())) {
                            obj2 = obj3;
                            obj2 = (ProviderInstance) obj2;
                        }
                    }
                    obj2 = (ProviderInstance) obj2;
                }
                ProviderInstance providerInstance = obj2;
                boolean z = false;
                if (providerInstance != 0 && providerInstance.getProviderType() == ProviderType.anthropic) {
                    String customBaseURL = providerInstance.getCustomBaseURL();
                    if (customBaseURL == null || StringsKt.isBlank(customBaseURL)) {
                        z = true;
                    }
                }
                return Boxing.boxBoolean(z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
