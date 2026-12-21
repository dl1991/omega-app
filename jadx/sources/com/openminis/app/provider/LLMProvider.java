package com.openminis.app.provider;

import androidx.autofill.HintConstants;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMStreamChunk;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: LLMProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016Jd\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00182\b\b\u0002\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$Ji\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00182\b\b\u0002\u0010\"\u001a\u00020#H\u0016¢\u0006\u0002\u0010(J\\\u0010)\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00182\u0006\u0010\"\u001a\u00020#H¦@¢\u0006\u0002\u0010$Ja\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00182\u0006\u0010\"\u001a\u00020#H&¢\u0006\u0002\u0010(J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020#H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006."}, d2 = {"Lcom/openminis/app/provider/LLMProvider;", "", HintConstants.AUTOFILL_HINT_NAME, "", "getName", "()Ljava/lang/String;", "model", "Lcom/openminis/app/data/model/LLMModel;", "getModel", "()Lcom/openminis/app/data/model/LLMModel;", "setModel", "(Lcom/openminis/app/data/model/LLMModel;)V", "effectiveMaxOutputTokens", "", "defaultMaxOutputTokens", "getDefaultMaxOutputTokens", "()I", "streamTextIsMonolithic", "", "getStreamTextIsMonolithic", "()Z", "sendMessage", "Lcom/openminis/app/data/model/LLMResponse;", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "systemPrompt", "maxTokens", "temperature", "", "imageParts", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamMessage", "Lkotlinx/coroutines/flow/Flow;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lkotlinx/coroutines/flow/Flow;", "sendMessageClamped", "streamMessageClamped", "echoesReasoningContent", "clampThinkingLevel", "level", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LLMProvider {
    ThinkingLevel clampThinkingLevel(ThinkingLevel level);

    boolean echoesReasoningContent(ThinkingLevel thinkingLevel);

    int effectiveMaxOutputTokens(LLMModel model);

    int getDefaultMaxOutputTokens();

    LLMModel getModel();

    String getName();

    boolean getStreamTextIsMonolithic();

    Object sendMessage(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation);

    Object sendMessageClamped(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation);

    void setModel(LLMModel lLMModel);

    Flow<LLMStreamChunk> streamMessage(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel);

    Flow<LLMStreamChunk> streamMessageClamped(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel);

    /* JADX INFO: compiled from: LLMProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static int effectiveMaxOutputTokens(LLMProvider $this, LLMModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            Integer maxOutputTokens = model.getMaxOutputTokens();
            return maxOutputTokens != null ? maxOutputTokens.intValue() : $this.getDefaultMaxOutputTokens();
        }

        public static int getDefaultMaxOutputTokens(LLMProvider $this) {
            return 16384;
        }

        public static boolean getStreamTextIsMonolithic(LLMProvider $this) {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object sendMessage$default(LLMProvider lLMProvider, List list, String str, int i, Double d, List list2, List list3, ThinkingLevel thinkingLevel, Continuation continuation, int i2, Object obj) {
            if (obj == null) {
                return lLMProvider.sendMessage(list, str, i, (i2 & 8) != 0 ? null : d, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 64) != 0 ? ThinkingLevel.OFF : thinkingLevel, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessage");
        }

        public static Object sendMessage(LLMProvider $this, List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation) {
            return $this.sendMessageClamped(list, systemPrompt, maxTokens, temperature, list2, list3, $this.clampThinkingLevel(thinkingLevel), continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Flow streamMessage$default(LLMProvider lLMProvider, List list, String str, int i, Double d, List list2, List list3, ThinkingLevel thinkingLevel, int i2, Object obj) {
            if (obj == null) {
                return lLMProvider.streamMessage(list, str, i, (i2 & 8) != 0 ? null : d, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 64) != 0 ? ThinkingLevel.OFF : thinkingLevel);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: streamMessage");
        }

        public static Flow<LLMStreamChunk> streamMessage(LLMProvider $this, List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(imageParts, "imageParts");
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
            return $this.streamMessageClamped(messages, systemPrompt, maxTokens, temperature, imageParts, tools, $this.clampThinkingLevel(thinkingLevel));
        }

        public static boolean echoesReasoningContent(LLMProvider $this, ThinkingLevel thinkingLevel) {
            Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
            return false;
        }

        public static ThinkingLevel clampThinkingLevel(LLMProvider $this, ThinkingLevel level) {
            Intrinsics.checkNotNullParameter(level, "level");
            ThinkingLevel ceiling = ThinkingLevelCatalogKt.getCatalogMaxThinkingLevel($this.getModel());
            return level.getRank() > ceiling.getRank() ? ceiling : level;
        }
    }
}
