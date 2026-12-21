package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.usage.ModelHttpAttempts;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.serialization.json.JsonObject;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: InferenceRequest.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0080H¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"postInference", "Lokhttp3/Request$Builder;", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "payload", "Lkotlinx/serialization/json/JsonObject;", "provider", "Lkotlin/Function0;", "", "(Lokhttp3/Request$Builder;Lcom/mibot/core/model/InferenceProtocol;Lkotlinx/serialization/json/JsonObject;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InferenceRequestKt {
    public static /* synthetic */ Object postInference$default(Request.Builder $this$postInference_u24default, final InferenceProtocol protocol, JsonObject payload, Function0 provider, Continuation $completion, int i, Object obj) {
        if ((i & 4) != 0) {
            new Function0<String>() { // from class: com.mibot.core.model.InferenceRequestKt.postInference.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return protocol.getProvider();
                }
            };
        }
        InlineMarker.mark(3);
        Continuation continuation = null;
        continuation.getContext();
        throw null;
    }

    public static final Object postInference(Request.Builder $this$postInference, InferenceProtocol protocol, JsonObject payload, Function0<String> function0, Continuation<? super Request.Builder> continuation) {
        CoroutineContext context = continuation.getContext();
        if (context.get(TraceCall.INSTANCE) != null || context.get(ModelHttpAttempts.INSTANCE) != null) {
            $this$postInference.tag(InferenceRequest.class, new InferenceRequest(protocol, payload, function0.invoke()));
        }
        return $this$postInference.post(RequestBody.INSTANCE.create(payload.toString(), MediaType.INSTANCE.get("application/json")));
    }

    private static final Object postInference$$forInline(Request.Builder $this$postInference, InferenceProtocol protocol, JsonObject payload, Function0<String> function0, Continuation<? super Request.Builder> continuation) {
        InlineMarker.mark(3);
        Continuation continuation2 = null;
        continuation2.getContext();
        throw null;
    }
}
