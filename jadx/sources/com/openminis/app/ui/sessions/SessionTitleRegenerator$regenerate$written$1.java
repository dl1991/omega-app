package com.openminis.app.ui.sessions;

import android.util.Log;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.TitleCandidates;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionTitleRegenerator.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "entry", "Lcom/openminis/app/data/model/ModelEntry;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionTitleRegenerator$regenerate$written$1", f = "SessionTitleRegenerator.kt", i = {0, 1, 1, 2}, l = {104, 117, 142}, m = "invokeSuspend", n = {"entry", "entry", "titleMaxTokens", "entry"}, s = {"L$0", "L$0", "I$0", "L$0"})
final class SessionTitleRegenerator$regenerate$written$1 extends SuspendLambda implements Function2<ModelEntry, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $origin;
    final /* synthetic */ String $prompt;
    final /* synthetic */ long $startedAt;
    int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SessionTitleRegenerator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionTitleRegenerator$regenerate$written$1(SessionTitleRegenerator sessionTitleRegenerator, String str, String str2, String str3, long j, Continuation<? super SessionTitleRegenerator$regenerate$written$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionTitleRegenerator;
        this.$id = str;
        this.$origin = str2;
        this.$prompt = str3;
        this.$startedAt = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> sessionTitleRegenerator$regenerate$written$1 = new SessionTitleRegenerator$regenerate$written$1(this.this$0, this.$id, this.$origin, this.$prompt, this.$startedAt, continuation);
        sessionTitleRegenerator$regenerate$written$1.L$0 = obj;
        return sessionTitleRegenerator$regenerate$written$1;
    }

    public final Object invoke(ModelEntry modelEntry, Continuation<? super Boolean> continuation) {
        return create(modelEntry, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:19:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:22:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:26:0x0125  */
    /* JADX WARN: Code duplicated, block: B:27:0x0127  */
    /* JADX WARN: Code duplicated, block: B:29:0x012b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0188  */
    /* JADX WARN: Code duplicated, block: B:33:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x019f  */
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Object $result3;
        ModelEntry entry;
        LLMProvider lLMProvider;
        int titleMaxTokens;
        Object objSendMessage$default;
        int titleMaxTokens2;
        Object $result4;
        LLMResponse response;
        String title;
        String category;
        boolean z;
        ModelEntry entry2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelEntry entry3 = (ModelEntry) this.L$0;
                this.L$0 = entry3;
                this.label = 1;
                Object objProviderFor = TitleCandidates.INSTANCE.providerFor(this.this$0.providerRepository, this.this$0.context, entry3, this.$id, (Continuation) this);
                if (objProviderFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = $result;
                $result3 = objProviderFor;
                entry = entry3;
                lLMProvider = (LLMProvider) $result3;
                if (lLMProvider == null) {
                    return null;
                }
                AppLogger.INSTANCE.info("TitleGen", "dispatch origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry.getModel().getId());
                if (Intrinsics.areEqual(entry.getModel().getSupportsReasoning(), Boxing.boxBoolean(true))) {
                    titleMaxTokens = 2048;
                } else {
                    titleMaxTokens = 100;
                }
                this.L$0 = entry;
                this.I$0 = titleMaxTokens;
                this.label = 2;
                objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(lLMProvider, CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, this.$prompt, (List) null, (List) null, (List) null, (String) null, (String) null, ConfigOffloadHandler.EXIT_TIMEOUT, (DefaultConstructorMarker) null)), "You generate concise titles for conversations. You MUST respond with a single valid JSON object: {\"title\": \"...\", \"category\": \"...\"}. No other text.", titleMaxTokens, (Double) null, (List) null, (List) null, ThinkingLevel.OFF, (Continuation) this, 48, (Object) null);
                if (objSendMessage$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Object obj = $result2;
                titleMaxTokens2 = titleMaxTokens;
                $result4 = obj;
                response = (LLMResponse) objSendMessage$default;
                Pair titleResponse = this.this$0.parseTitleResponse(response.getText());
                title = (String) titleResponse.component1();
                category = (String) titleResponse.component2();
                if (title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Log.w(SessionTitleRegenerator.TAG, "Title regen empty from " + entry.getModel().getDisplayName() + ": stopReason=" + response.getStopReason() + " textLen=" + response.getText().length() + " maxTokens=" + titleMaxTokens2 + " supportsReasoning=" + entry.getModel().getSupportsReasoning());
                    return null;
                }
                this.L$0 = entry;
                this.label = 3;
                if (this.this$0.chatRepository.updateSessionTitleAndCategory(this.$id, title, category, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                entry2 = entry;
                AppLogger.INSTANCE.info("TitleGen", "outcome=set origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry2.getModel().getId() + " elapsedMs=" + (System.currentTimeMillis() - this.$startedAt));
                return Boxing.boxBoolean(true);
            case 1:
                $result3 = $result;
                ModelEntry entry4 = (ModelEntry) this.L$0;
                ResultKt.throwOnFailure($result3);
                entry = entry4;
                $result2 = $result3;
                lLMProvider = (LLMProvider) $result3;
                if (lLMProvider == null) {
                    return null;
                }
                AppLogger.INSTANCE.info("TitleGen", "dispatch origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry.getModel().getId());
                if (Intrinsics.areEqual(entry.getModel().getSupportsReasoning(), Boxing.boxBoolean(true))) {
                    titleMaxTokens = 2048;
                } else {
                    titleMaxTokens = 100;
                }
                this.L$0 = entry;
                this.I$0 = titleMaxTokens;
                this.label = 2;
                objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(lLMProvider, CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, this.$prompt, (List) null, (List) null, (List) null, (String) null, (String) null, ConfigOffloadHandler.EXIT_TIMEOUT, (DefaultConstructorMarker) null)), "You generate concise titles for conversations. You MUST respond with a single valid JSON object: {\"title\": \"...\", \"category\": \"...\"}. No other text.", titleMaxTokens, (Double) null, (List) null, (List) null, ThinkingLevel.OFF, (Continuation) this, 48, (Object) null);
                if (objSendMessage$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Object obj2 = $result2;
                titleMaxTokens2 = titleMaxTokens;
                $result4 = obj2;
                response = (LLMResponse) objSendMessage$default;
                Pair titleResponse2 = this.this$0.parseTitleResponse(response.getText());
                title = (String) titleResponse2.component1();
                category = (String) titleResponse2.component2();
                if (title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Log.w(SessionTitleRegenerator.TAG, "Title regen empty from " + entry.getModel().getDisplayName() + ": stopReason=" + response.getStopReason() + " textLen=" + response.getText().length() + " maxTokens=" + titleMaxTokens2 + " supportsReasoning=" + entry.getModel().getSupportsReasoning());
                    return null;
                }
                this.L$0 = entry;
                this.label = 3;
                if (this.this$0.chatRepository.updateSessionTitleAndCategory(this.$id, title, category, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                entry2 = entry;
                AppLogger.INSTANCE.info("TitleGen", "outcome=set origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry2.getModel().getId() + " elapsedMs=" + (System.currentTimeMillis() - this.$startedAt));
                return Boxing.boxBoolean(true);
            case 2:
                $result4 = $result;
                titleMaxTokens2 = this.I$0;
                entry = (ModelEntry) this.L$0;
                ResultKt.throwOnFailure($result4);
                objSendMessage$default = $result4;
                response = (LLMResponse) objSendMessage$default;
                Pair titleResponse3 = this.this$0.parseTitleResponse(response.getText());
                title = (String) titleResponse3.component1();
                category = (String) titleResponse3.component2();
                if (title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Log.w(SessionTitleRegenerator.TAG, "Title regen empty from " + entry.getModel().getDisplayName() + ": stopReason=" + response.getStopReason() + " textLen=" + response.getText().length() + " maxTokens=" + titleMaxTokens2 + " supportsReasoning=" + entry.getModel().getSupportsReasoning());
                    return null;
                }
                this.L$0 = entry;
                this.label = 3;
                if (this.this$0.chatRepository.updateSessionTitleAndCategory(this.$id, title, category, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                entry2 = entry;
                AppLogger.INSTANCE.info("TitleGen", "outcome=set origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry2.getModel().getId() + " elapsedMs=" + (System.currentTimeMillis() - this.$startedAt));
                return Boxing.boxBoolean(true);
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                entry2 = (ModelEntry) this.L$0;
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info("TitleGen", "outcome=set origin=" + this.$origin + " session=" + StringsKt.take(this.$id, 8) + " model=" + entry2.getModel().getId() + " elapsedMs=" + (System.currentTimeMillis() - this.$startedAt));
                return Boxing.boxBoolean(true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
