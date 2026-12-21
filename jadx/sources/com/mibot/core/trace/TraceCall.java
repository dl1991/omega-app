package com.mibot.core.trace;

import androidx.core.app.NotificationCompat;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.InferenceProtocol;
import com.mibot.core.model.InferenceRequest;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.ReportedTokens;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 -2\u00020\u0001:\u0002-.BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001d\u001a\u0004\u0018\u00010\nJ\u0014\u0010\u001e\u001a\b\u0018\u00010\u001bR\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%J2\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010*\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R!\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0018\u00010\u001bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/mibot/core/trace/TraceCall;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "run", "Lcom/mibot/core/trace/RunTrace;", "step", "", "model", "Lcom/mibot/core/model/ChatModel;", "verb", "Lkotlin/Function1;", "", "Lcom/mibot/core/tool/Verb;", "change", "messages", "", "Lcom/mibot/core/model/Message;", "<init>", "(Lcom/mibot/core/trace/RunTrace;ILcom/mibot/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;)V", "getRun", "()Lcom/mibot/core/trace/RunTrace;", "getStep", "()I", "getModel", "()Lcom/mibot/core/model/ChatModel;", "getVerb", "()Lkotlin/jvm/functions/Function1;", "current", "Lcom/mibot/core/trace/TraceCall$Attempt;", "pendingChange", "takeChange", "sending", "req", "Lcom/mibot/core/model/InferenceRequest;", RunFacts.LEGACY_FINISH, "", NotificationCompat.CATEGORY_STATUS, "reply", "Lcom/mibot/core/model/ModelReply;", "begin", "Lcom/mibot/core/trace/LocalSpan;", ChatSearchUnits.BODY, "Lkotlinx/serialization/json/JsonObject;", "provider", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "Key", "Attempt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceCall extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Attempt current;
    private final List<Message> messages;
    private final ChatModel model;
    private String pendingChange;
    private final RunTrace run;
    private final int step;
    private final Function1<String, Verb> verb;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TraceCall(RunTrace runTrace, int i, ChatModel chatModel, Function1 function1, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i2 & 32) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(runTrace, i, chatModel, function1, str, listEmptyList);
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final RunTrace getRun() {
        return this.run;
    }

    public final int getStep() {
        return this.step;
    }

    public final Function1<String, Verb> getVerb() {
        return this.verb;
    }

    /* JADX INFO: renamed from: com.mibot.core.trace.TraceCall$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/trace/TraceCall$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/mibot/core/trace/TraceCall;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<TraceCall> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TraceCall(RunTrace run, int step, ChatModel model, Function1<? super String, ? extends Verb> verb, String change, List<Message> messages) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.run = run;
        this.step = step;
        this.model = model;
        this.verb = verb;
        this.messages = messages;
        this.pendingChange = change;
    }

    public final String takeChange() {
        String str = this.pendingChange;
        this.pendingChange = null;
        return str;
    }

    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/trace/TraceCall$Attempt;", "", "span", "Lcom/mibot/core/trace/LocalSpan;", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "<init>", "(Lcom/mibot/core/trace/TraceCall;Lcom/mibot/core/trace/LocalSpan;Lcom/mibot/core/model/InferenceProtocol;)V", "getSpan", "()Lcom/mibot/core/trace/LocalSpan;", "httpStatus", "", "code", "", "value", "Lcom/mibot/core/model/ReportedTokens;", "usage", "getUsage", "()Lcom/mibot/core/model/ReportedTokens;", "packet", "data", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class Attempt {
        private final InferenceProtocol protocol;
        private final LocalSpan span;
        final /* synthetic */ TraceCall this$0;
        private volatile ReportedTokens usage;

        public Attempt(TraceCall this$0, LocalSpan span, InferenceProtocol protocol) {
            Intrinsics.checkNotNullParameter(span, "span");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            this.this$0 = this$0;
            this.span = span;
            this.protocol = protocol;
        }

        public final LocalSpan getSpan() {
            return this.span;
        }

        public final void httpStatus(int code) {
            this.this$0.getRun().httpStatus$core(this.span, code);
        }

        public final ReportedTokens getUsage() {
            return this.usage;
        }

        public final void packet(String data) {
            Integer cached;
            Character chValueOf;
            JsonObject packet;
            Intrinsics.checkNotNullParameter(data, "data");
            String $this$firstOrNull$iv = data;
            int i = 0;
            while (true) {
                cached = null;
                if (i < $this$firstOrNull$iv.length()) {
                    char element$iv = $this$firstOrNull$iv.charAt(i);
                    if (!CharsKt.isWhitespace(element$iv)) {
                        chValueOf = Character.valueOf(element$iv);
                        break;
                    }
                    i++;
                } else {
                    chValueOf = null;
                    break;
                }
            }
            if (chValueOf != null && chValueOf.charValue() == '{') {
                if (StringsKt.contains$default((CharSequence) data, (CharSequence) "usage", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) data, (CharSequence) "\\u", false, 2, (Object) null)) {
                    try {
                        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(data);
                        packet = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    } catch (IllegalArgumentException e) {
                        packet = null;
                    }
                    if (packet != null) {
                        JsonObject p0 = packet;
                        ReportedTokens next = this.protocol.usageIn(p0);
                        if (next == null) {
                            return;
                        }
                        ReportedTokens prev = this.usage;
                        Integer input = next.getInput();
                        if (input == null) {
                            input = prev != null ? prev.getInput() : null;
                        }
                        Integer output = next.getOutput();
                        if (output == null) {
                            output = prev != null ? prev.getOutput() : null;
                        }
                        Integer cached2 = next.getCached();
                        if (cached2 != null) {
                            cached = cached2;
                        } else if (prev != null) {
                            cached = prev.getCached();
                        }
                        this.usage = new ReportedTokens(input, output, cached);
                    }
                }
            }
        }
    }

    public final Attempt sending(InferenceRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        finish("error", null);
        LocalSpan span = begin(req.getPayload(), this.messages, req.getProvider(), req.getProtocol());
        if (span == null) {
            return null;
        }
        Attempt it = new Attempt(this, span, req.getProtocol());
        this.current = it;
        return it;
    }

    public final void finish(String status, final ModelReply reply) {
        Function0<CapturedReply> function0;
        Intrinsics.checkNotNullParameter(status, "status");
        Attempt attempt = this.current;
        if (attempt == null) {
            return;
        }
        this.current = null;
        ReportedTokens usage = attempt.getUsage();
        RunTrace runTrace = this.run;
        LocalSpan span = attempt.getSpan();
        Integer input = usage != null ? usage.getInput() : null;
        Integer cached = usage != null ? usage.getCached() : null;
        Integer output = usage != null ? usage.getOutput() : null;
        if (reply == null) {
            function0 = null;
        } else {
            function0 = new Function0() { // from class: com.mibot.core.trace.TraceCall$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TraceCall.finish$lambda$3$lambda$2(reply, this);
                }
            };
        }
        runTrace.end$core(span, status, input, cached, output, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CapturedReply finish$lambda$3$lambda$2(ModelReply $it, TraceCall this$0) {
        return TracePayload.INSTANCE.reply($it, this$0.verb);
    }

    public static /* synthetic */ LocalSpan begin$default(TraceCall traceCall, JsonObject jsonObject, List list, String str, InferenceProtocol inferenceProtocol, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "openai_compatible";
        }
        if ((i & 8) != 0) {
            inferenceProtocol = InferenceProtocol.Responses;
        }
        return traceCall.begin(jsonObject, list, str, inferenceProtocol);
    }

    public final LocalSpan begin(JsonObject body, List<Message> messages, String provider, InferenceProtocol protocol) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        return RunTrace.begin$core$default(this.run, this, body, messages, 0L, provider, protocol, 8, null);
    }
}
