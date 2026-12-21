package com.openminis.app.ui.chat;

import com.openminis.app.data.SpeedTiers;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/SpeedEligibility;", "entryId", "", "config", "Lcom/openminis/app/data/model/ProviderConfig;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$speedEligibility$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$speedEligibility$1 extends SuspendLambda implements Function3<String, ProviderConfig, Continuation<? super SpeedEligibility>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    ChatViewModel$speedEligibility$1(Continuation<? super ChatViewModel$speedEligibility$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, ProviderConfig providerConfig, Continuation<? super SpeedEligibility> continuation) {
        ChatViewModel$speedEligibility$1 chatViewModel$speedEligibility$1 = new ChatViewModel$speedEligibility$1(continuation);
        chatViewModel$speedEligibility$1.L$0 = str;
        chatViewModel$speedEligibility$1.L$1 = providerConfig;
        return chatViewModel$speedEligibility$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ModelEntry modelEntry;
        ProviderInstance instance;
        boolean isCodexOAuth;
        Object next;
        ProviderInstance it;
        Object next2;
        ModelEntry it2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String entryId = (String) this.L$0;
                ProviderConfig config = (ProviderConfig) this.L$1;
                if (entryId != null) {
                    Iterator<T> it3 = config.getModelEntries().iterator();
                    do {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            it2 = (ModelEntry) next2;
                        } else {
                            next2 = null;
                        }
                        modelEntry = (ModelEntry) next2;
                    } while (!Intrinsics.areEqual(it2.getId(), entryId));
                    modelEntry = (ModelEntry) next2;
                } else {
                    modelEntry = null;
                }
                ModelEntry entry = modelEntry;
                if (entry != null) {
                    Iterator<T> it4 = config.getInstances().iterator();
                    do {
                        if (it4.hasNext()) {
                            next = it4.next();
                            it = (ProviderInstance) next;
                        } else {
                            next = null;
                        }
                        instance = (ProviderInstance) next;
                    } while (!Intrinsics.areEqual(it.getId(), entry.getProviderInstanceId()));
                    instance = (ProviderInstance) next;
                } else {
                    instance = null;
                }
                boolean z = false;
                if (instance != null && instance.getProviderType() == ProviderType.openAI && instance.getCredentialType() == ProviderCredential.oauth) {
                    String customBaseURL = instance.getCustomBaseURL();
                    if (customBaseURL == null || StringsKt.isBlank(customBaseURL)) {
                        isCodexOAuth = true;
                    } else {
                        isCodexOAuth = false;
                    }
                } else {
                    isCodexOAuth = false;
                }
                boolean isXAI = (instance != null ? instance.getProviderType() : null) == ProviderType.xAI;
                boolean isCodexOAuth2 = (entry == null || instance == null || isXAI || !StringsKt.contains((CharSequence) entry.getModel().getId(), (CharSequence) "gpt", true) || (!instance.getUseResponsesAPI() && !isCodexOAuth)) ? false : true;
                boolean z2 = (entry == null || instance == null || (!isXAI && !isCodexOAuth2)) ? false : true;
                if (isCodexOAuth2) {
                    SpeedTiers speedTiers = SpeedTiers.INSTANCE;
                    Intrinsics.checkNotNull(entry);
                    if (SpeedTiers.supportsUltrafast$default(speedTiers, entry.getModel(), null, 2, null)) {
                        z = true;
                    }
                }
                return new SpeedEligibility(z2, z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
