package com.openminis.app.mibot.plugins;

import android.content.Context;
import com.omegabot.core.OmegaControl;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.ui.chat.TitleCandidates;
import java.util.List;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: PluginTranslator.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "entry", "Lcom/openminis/app/data/model/ModelEntry;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginTranslator$ask$r$1", f = "PluginTranslator.kt", i = {}, l = {110, 111}, m = "invokeSuspend", n = {}, s = {})
final class PluginTranslator$ask$r$1 extends SuspendLambda implements Function2<ModelEntry, Continuation<? super String>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ int $maxTokens;
    final /* synthetic */ ProviderRepository $repo;
    final /* synthetic */ String $system;
    final /* synthetic */ String $user;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginTranslator$ask$r$1(ProviderRepository providerRepository, Context context, String str, String str2, int i, Continuation<? super PluginTranslator$ask$r$1> continuation) {
        super(2, continuation);
        this.$repo = providerRepository;
        this.$ctx = context;
        this.$user = str;
        this.$system = str2;
        this.$maxTokens = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> pluginTranslator$ask$r$1 = new PluginTranslator$ask$r$1(this.$repo, this.$ctx, this.$user, this.$system, this.$maxTokens, continuation);
        pluginTranslator$ask$r$1.L$0 = obj;
        return pluginTranslator$ask$r$1;
    }

    public final Object invoke(ModelEntry modelEntry, Continuation<? super String> continuation) {
        return create(modelEntry, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final Object invokeSuspend(Object $result) {
        Object objProviderFor;
        LLMProvider provider;
        int i;
        Object objSendMessage$default;
        Object $result2;
        String string;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelEntry entry = (ModelEntry) this.L$0;
                this.label = 1;
                objProviderFor = TitleCandidates.INSTANCE.providerFor(this.$repo, this.$ctx, entry, "mibot-plugin-translate", (Continuation) this);
                if (objProviderFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
                provider = (LLMProvider) objProviderFor;
                if (provider == null) {
                    return null;
                }
                List listListOf = CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, this.$user, (List) null, (List) null, (List) null, (String) null, (String) null, 124, (DefaultConstructorMarker) null));
                String str = this.$system;
                if (Intrinsics.areEqual(provider.getModel().getSupportsReasoning(), Boxing.boxBoolean(true))) {
                    i = this.$maxTokens + 2048;
                } else {
                    i = this.$maxTokens;
                }
                this.label = 2;
                objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(provider, listListOf, str, i, (Double) null, (List) null, (List) null, ThinkingLevel.OFF, (Continuation) this, 48, (Object) null);
                if (objSendMessage$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = objSendMessage$default;
                LLMResponse resp = (LLMResponse) $result2;
                string = StringsKt.trim(resp.getText()).toString();
                if (string.length() == 0) {
                    return null;
                }
                return string;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                objProviderFor = $result;
                provider = (LLMProvider) objProviderFor;
                if (provider == null) {
                    return null;
                }
                List listListOf2 = CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, this.$user, (List) null, (List) null, (List) null, (String) null, (String) null, 124, (DefaultConstructorMarker) null));
                String str2 = this.$system;
                if (Intrinsics.areEqual(provider.getModel().getSupportsReasoning(), Boxing.boxBoolean(true))) {
                    i = this.$maxTokens + 2048;
                } else {
                    i = this.$maxTokens;
                }
                this.label = 2;
                objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(provider, listListOf2, str2, i, (Double) null, (List) null, (List) null, ThinkingLevel.OFF, (Continuation) this, 48, (Object) null);
                if (objSendMessage$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = objSendMessage$default;
                LLMResponse resp2 = (LLMResponse) $result2;
                string = StringsKt.trim(resp2.getText()).toString();
                if (string.length() == 0) {
                    return null;
                }
                return string;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                $result2 = $result;
                ResultKt.throwOnFailure($result2);
                LLMResponse resp3 = (LLMResponse) $result2;
                string = StringsKt.trim(resp3.getText()).toString();
                if (string.length() == 0) {
                    return null;
                }
                return string;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
