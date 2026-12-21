package com.openminis.app.provider.xai;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.ModelsDevApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XAIModelsApi.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/provider/xai/XAIModelsApi;", "", "<init>", "()V", "TAG", "", "fetchModelsOAuth", "", "Lcom/openminis/app/data/model/LLMModel;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XAIModelsApi {
    public static final int $stable = 0;
    public static final XAIModelsApi INSTANCE = new XAIModelsApi();
    private static final String TAG = "XAIModelsApi";

    private XAIModelsApi() {
    }

    public final List<LLMModel> fetchModelsOAuth() {
        List<LLMModel> allXAI = LLMModel.INSTANCE.getAllXAI();
        AppLogger.INSTANCE.info(TAG, "xAI OAuth model list (" + allXAI.size() + " models): " + CollectionsKt.joinToString$default(allXAI, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.xai.XAIModelsApi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XAIModelsApi.fetchModelsOAuth$lambda$0((LLMModel) obj);
            }
        }, 31, null));
        return ModelsDevApi.INSTANCE.enrichModels(allXAI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fetchModelsOAuth$lambda$0(LLMModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }
}
