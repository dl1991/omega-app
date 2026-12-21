package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.usage.ModelHttpAttempts;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0002CDBg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0096@¢\u0006\u0002\u0010#JF\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020'0&H\u0096@¢\u0006\u0002\u0010(J;\u0010)\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\b\b\u0002\u0010+\u001a\u00020\fH\u0000¢\u0006\u0002\b,JD\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\u0006\u0010+\u001a\u00020\fH\u0082@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\"H\u0002J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\u0006\u00104\u001a\u00020 H\u0002J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\u0006\u00104\u001a\u00020 H\u0002J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0003H\u0002J&\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010\u00032\u0006\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0003H\u0002J,\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u00032\b\u0010B\u001a\u0004\u0018\u000107H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/mibot/core/model/ResponsesModel;", "Lcom/mibot/core/model/StreamingChatModel;", "baseUrl", "", HelperHandoff.KEY_TOKEN, "Lcom/mibot/core/model/BearerToken;", "model", "capabilities", "Lcom/mibot/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "chatGptPlan", "", "headers", "", "reasoningEffort", "accountLogin", "<init>", "(Ljava/lang/String;Lcom/mibot/core/model/BearerToken;Ljava/lang/String;Lcom/mibot/core/model/Capabilities;Lokhttp3/OkHttpClient;ZLjava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getCapabilities", "()Lcom/mibot/core/model/Capabilities;", HintConstants.AUTOFILL_HINT_NAME, "getName", "()Ljava/lang/String;", "endpoint", "json", "Lkotlinx/serialization/json/Json;", "complete", "Lcom/mibot/core/model/ModelReply;", "system", "messages", "", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ChatSearchUnits.BODY, "Lkotlinx/serialization/json/JsonObject;", "includeReasoning", "body$core", "request", "Lokhttp3/Request;", "bearer", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toolJson", "t", "serialize", "m", "assistantItems", "errorBody", "Lcom/mibot/core/model/ResponsesModel$ErrorBody;", "text", "errorOf", "Lcom/mibot/core/model/ModelError;", "code", "message", "param", "httpError", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", NotificationCompat.CATEGORY_ERROR, "ErrorBody", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponsesModel implements StreamingChatModel {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String ENCRYPTED_REASONING = "reasoning.encrypted_content";

    @Deprecated
    public static final String IMAGE_OMITTED = "[screenshot omitted: the current model cannot see images]";
    private final String accountLogin;
    private final Capabilities capabilities;
    private final boolean chatGptPlan;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;
    private final String reasoningEffort;
    private final BearerToken token;

    /* JADX INFO: renamed from: com.mibot.core.model.ResponsesModel$completeStreaming$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ResponsesModel", f = "ResponsesModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {77, 78, 78}, m = "completeStreaming", n = {"this", "system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh", "this", "system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh", "this", "system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResponsesModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    public ResponsesModel(String baseUrl, BearerToken token, String model, Capabilities capabilities, OkHttpClient http, boolean chatGptPlan, Map<String, String> headers, String reasoningEffort, String accountLogin) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.token = token;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.chatGptPlan = chatGptPlan;
        this.headers = headers;
        this.reasoningEffort = reasoningEffort;
        this.accountLogin = accountLogin;
        this.endpoint = StringsKt.trimEnd(StringsKt.trim((CharSequence) baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX) + "/responses";
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ ResponsesModel(String str, BearerToken bearerToken, String str2, Capabilities capabilities, OkHttpClient okHttpClient, boolean z, Map map, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bearerToken, str2, capabilities, okHttpClient, (i & 32) != 0 ? false : z, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4);
    }

    @Override // com.mibot.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.mibot.core.model.ChatModel
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit complete$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.model.ChatModel
    public Object complete(String system, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return completeStreaming(system, list, list2, new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.complete$lambda$1((String) obj);
            }
        }, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:19:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:26:0x0118  */
    /* JADX WARN: Code duplicated, block: B:27:0x011b  */
    /* JADX WARN: Code duplicated, block: B:30:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x014e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0188  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x01da  */
    /* JADX WARN: Code duplicated, block: B:56:0x0215  */
    /* JADX WARN: Code duplicated, block: B:57:0x0217  */
    /* JADX WARN: Code duplicated, block: B:59:0x021a  */
    /* JADX WARN: Code duplicated, block: B:60:0x021c  */
    /* JADX WARN: Code duplicated, block: B:62:0x021f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0224  */
    /* JADX WARN: Code duplicated, block: B:67:0x0229  */
    /* JADX WARN: Code duplicated, block: B:69:0x0232  */
    /* JADX WARN: Code duplicated, block: B:73:0x0249  */
    /* JADX WARN: Code duplicated, block: B:75:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x0291  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0188 -> B:36:0x0191). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.mibot.core.model.StreamingChatModel
    public java.lang.Object completeStreaming(java.lang.String r28, java.util.List<com.mibot.core.model.Message> r29, java.util.List<com.mibot.core.model.ToolSpec> r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super com.mibot.core.model.ModelReply> r32) {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.model.ResponsesModel.completeStreaming(java.lang.String, java.util.List, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.model.ResponsesModel$completeStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass2(Object obj) {
            super(1, obj, ResponsesStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((ResponsesStream) this.receiver).accept(p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$3$lambda$2(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static /* synthetic */ JsonObject body$core$default(ResponsesModel responsesModel, String str, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return responsesModel.body$core(str, list, list2, z);
    }

    public final JsonObject body$core(String system, List<Message> messages, final List<ToolSpec> tools, boolean includeReasoning) {
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(tools, "tools");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "model", this.model);
        if (system.length() > 0) {
            JsonElementBuildersKt.put(builder$iv, "instructions", system);
        }
        List<Message> $this$flatMap$iv = messages;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            Message p0 = (Message) element$iv$iv;
            Iterable list$iv$iv = serialize(p0);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        builder$iv.put("input", new JsonArray((List) destination$iv$iv));
        if (!tools.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "tools", new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$10$lambda$6(tools, this, (JsonArrayBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.put(builder$iv, "store", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "stream", (Boolean) true);
        final String effort = this.reasoningEffort;
        if (effort != null) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "reasoning", new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$10$lambda$8$lambda$7(effort, (JsonObjectBuilder) obj);
                }
            });
        }
        if (includeReasoning) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "include", new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$10$lambda$9((JsonArrayBuilder) obj);
                }
            });
        }
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$10$lambda$6(List $tools, ResponsesModel this$0, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $tools;
        for (Object element$iv : $this$forEach$iv) {
            ToolSpec it = (ToolSpec) element$iv;
            putJsonArray.add(this$0.toolJson(it));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$10$lambda$8$lambda$7(String $effort, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "effort", $effort);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$10$lambda$9(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, ENCRYPTED_REASONING);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    public final Object request(String bearer, String system, List<Message> list, List<ToolSpec> list2, boolean includeReasoning, Continuation<? super Request> continuation) {
        String str;
        Request.Builder $this$request_u24lambda_u2411 = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers);
        String str2 = bearer;
        if (!(str2 == null || str2.length() == 0)) {
            $this$request_u24lambda_u2411.header(HttpHeaders.AUTHORIZATION, "Bearer " + bearer);
        }
        Request.Builder $this$postInference$iv = $this$request_u24lambda_u2411.header(HttpHeaders.ACCEPT, "text/event-stream");
        InferenceProtocol protocol$iv = InferenceProtocol.Responses;
        JsonObject payload$iv = body$core(system, list, list2, includeReasoning);
        CoroutineContext context$iv = continuation.getContext();
        if (context$iv.get(TraceCall.INSTANCE) != null || context$iv.get(ModelHttpAttempts.INSTANCE) != null) {
            if (this.chatGptPlan) {
                str = "openai";
            } else {
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.endpoint);
                if (Intrinsics.areEqual(httpUrl != null ? httpUrl.host() : null, "api.openai.com")) {
                    str = "openai";
                } else {
                    str = "openai_compatible";
                }
            }
            $this$postInference$iv.tag(InferenceRequest.class, new InferenceRequest(protocol$iv, payload$iv, str));
        }
        return $this$postInference$iv.post(RequestBody.INSTANCE.create(payload$iv.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    private final JsonObject toolJson(ToolSpec t) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, t.getName());
        JsonElementBuildersKt.put(builder$iv, "description", t.getDescription());
        try {
            builder$iv.put("parameters", this.json.parseToJsonElement(t.getParametersJsonSchema()));
            JsonElementBuildersKt.put(builder$iv, "strict", (Boolean) false);
            return builder$iv.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    private final List<JsonObject> serialize(Message m) {
        if (m.getRole() == Role.Assistant) {
            return assistantItems(m);
        }
        List out = new ArrayList();
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolResult) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            Part.ToolResult r = (Part.ToolResult) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function_call_output");
            JsonElementBuildersKt.put(builder$iv, "call_id", r.getCallId());
            JsonElementBuildersKt.put(builder$iv, "output", r.getContent());
            out.add(builder$iv.build());
        }
        Iterable $this$forEach$iv2 = m.getParts();
        Iterable $this$filter$iv = $this$forEach$iv2;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            Part it = (Part) element$iv$iv2;
            if ((it instanceof Part.Text) || (it instanceof Part.Image)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        final List rest = (List) destination$iv$iv2;
        if (!rest.isEmpty()) {
            List list = out;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "message");
            JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, m.getRole() == Role.System ? "developer" : "user");
            JsonElementBuildersKt.putJsonArray(builder$iv2, "content", new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.serialize$lambda$20$lambda$19(rest, this, (JsonArrayBuilder) obj);
                }
            });
            list.add(builder$iv2.build());
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$20$lambda$19(List $rest, final ResponsesModel this$0, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $rest;
        for (Object element$iv : $this$forEach$iv) {
            final Part p = (Part) element$iv;
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.serialize$lambda$20$lambda$19$lambda$18$lambda$17(p, this$0, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$20$lambda$19$lambda$18$lambda$17(Part $p, ResponsesModel this$0, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        if (($p instanceof Part.Image) && this$0.getCapabilities().getVision()) {
            JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_image");
            JsonElementBuildersKt.put(addJsonObject, "image_url", "data:" + ((Part.Image) $p).getMime() + ";base64," + ((Part.Image) $p).getPngBase64());
        } else {
            JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_text");
            JsonElementBuildersKt.put(addJsonObject, "text", $p instanceof Part.Text ? ((Part.Text) $p).getText() : IMAGE_OMITTED);
        }
        return Unit.INSTANCE;
    }

    private final List<JsonObject> assistantItems(Message m) {
        Object objM13175constructorimpl;
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolCall) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List calls = (List) destination$iv$iv;
        List $this$mapNotNull$iv = calls;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part.ToolCall it = (Part.ToolCall) element$iv$iv$iv;
            String opaque = it.getOpaque();
            if (opaque != null) {
                destination$iv$iv2.add(opaque);
            }
        }
        Iterable<String> $this$flatMap$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (String o : $this$flatMap$iv) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ResponsesModel $this$assistantItems_u24lambda_u2423_u24lambda_u2422 = this;
                JsonElement toJsonElement = $this$assistantItems_u24lambda_u2423_u24lambda_u2422.json.parseToJsonElement(o);
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Iterable iterableEmptyList = (List) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$filterIsInstance$iv2 = iterableEmptyList;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                Iterable $this$filterIsInstance$iv3 = $this$filterIsInstance$iv2;
                Iterable $this$flatMap$iv2 = $this$flatMap$iv;
                if (element$iv$iv2 instanceof JsonObject) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                $this$filterIsInstance$iv2 = $this$filterIsInstance$iv3;
                $this$flatMap$iv = $this$flatMap$iv2;
            }
            Iterable list$iv$iv = (List) destination$iv$iv4;
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv);
        }
        List reasoning = (List) destination$iv$iv3;
        Iterable $this$filterIsInstance$iv4 = m.getParts();
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filterIsInstance$iv4) {
            if (element$iv$iv3 instanceof Part.Text) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        final String text = CollectionsKt.joinToString$default((List) destination$iv$iv5, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.assistantItems$lambda$24((Part.Text) obj);
            }
        }, 30, null);
        List $this$assistantItems_u24lambda_u2430 = CollectionsKt.createListBuilder();
        $this$assistantItems_u24lambda_u2430.addAll(reasoning);
        if (text.length() > 0) {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "message");
            JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, "assistant");
            JsonElementBuildersKt.putJsonArray(builder$iv, "content", new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.assistantItems$lambda$30$lambda$27$lambda$26(text, (JsonArrayBuilder) obj);
                }
            });
            $this$assistantItems_u24lambda_u2430.add(builder$iv.build());
        }
        List $this$forEach$iv = calls;
        for (Object element$iv : $this$forEach$iv) {
            Part.ToolCall c = (Part.ToolCall) element$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function_call");
            JsonElementBuildersKt.put(builder$iv2, "call_id", c.getId());
            JsonElementBuildersKt.put(builder$iv2, HintConstants.AUTOFILL_HINT_NAME, c.getName());
            JsonElementBuildersKt.put(builder$iv2, "arguments", c.getArgsJson());
            $this$assistantItems_u24lambda_u2430.add(builder$iv2.build());
            reasoning = reasoning;
            calls = calls;
        }
        return CollectionsKt.build($this$assistantItems_u24lambda_u2430);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assistantItems$lambda$24(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantItems$lambda$30$lambda$27$lambda$26(final String $text, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.mibot.core.model.ResponsesModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.assistantItems$lambda$30$lambda$27$lambda$26$lambda$25($text, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantItems$lambda$30$lambda$27$lambda$26$lambda$25(String $text, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "output_text");
        JsonElementBuildersKt.put(addJsonObject, "text", $text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/model/ResponsesModel$ErrorBody;", "", "code", "", "message", "param", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getParam", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ErrorBody {
        private final String code;
        private final String message;
        private final String param;

        public static /* synthetic */ ErrorBody copy$default(ErrorBody errorBody, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBody.code;
            }
            if ((i & 2) != 0) {
                str2 = errorBody.message;
            }
            if ((i & 4) != 0) {
                str3 = errorBody.param;
            }
            return errorBody.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParam() {
            return this.param;
        }

        public final ErrorBody copy(String code, String message, String param) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorBody(code, message, param);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBody)) {
                return false;
            }
            ErrorBody errorBody = (ErrorBody) other;
            return Intrinsics.areEqual(this.code, errorBody.code) && Intrinsics.areEqual(this.message, errorBody.message) && Intrinsics.areEqual(this.param, errorBody.param);
        }

        public int hashCode() {
            return ((((this.code == null ? 0 : this.code.hashCode()) * 31) + this.message.hashCode()) * 31) + (this.param != null ? this.param.hashCode() : 0);
        }

        public String toString() {
            return "ErrorBody(code=" + this.code + ", message=" + this.message + ", param=" + this.param + ")";
        }

        public ErrorBody(String code, String message, String param) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = code;
            this.message = message;
            this.param = param;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getParam() {
            return this.param;
        }
    }

    private final ErrorBody errorBody(String text) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ResponsesModel $this$errorBody_u24lambda_u2431 = this;
            JsonElement toJsonElement = $this$errorBody_u24lambda_u2431.json.parseToJsonElement(text);
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonObject root = (JsonObject) objM13175constructorimpl;
        if (root == null) {
            return null;
        }
        Object obj = root.get((Object) "error");
        JsonObject e = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (e != null) {
            String str = ResponsesModelKt.str(e, "code");
            if (str == null) {
                str = ResponsesModelKt.str(e, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            }
            String str2 = ResponsesModelKt.str(e, "message");
            if (str2 == null) {
                str2 = "";
            }
            return new ErrorBody(str, str2, ResponsesModelKt.str(e, "param"));
        }
        String it = ResponsesModelKt.str(root, "detail");
        if (it == null) {
            return null;
        }
        return new ErrorBody(null, it, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelError errorOf(String code, String message, String param) {
        if (code == null) {
            return null;
        }
        switch (code.hashCode()) {
            case -2054838772:
                if (code.equals("server_error")) {
                    return new ModelError.Server(500);
                }
                return null;
            case -1821691790:
                if (code.equals("subscription_sharing_user_not_eligible")) {
                    return new ModelError.ChatGptNotEligible(StringsKt.take(message, 200));
                }
                return null;
            case -1745575786:
                if (code.equals("rate_limit_exceeded")) {
                    return this.chatGptPlan ? new ModelError.ChatGptLimitReached() : new ModelError.RateLimited(null);
                }
                return null;
            case -1489253580:
                if (!code.equals("chatpass_v2_invalid_authorization_context")) {
                    return null;
                }
                return new ModelError.Auth();
            case -1173218820:
                if (code.equals("context_length_exceeded")) {
                    return new ModelError.ContextTooLong();
                }
                return null;
            case -1082931942:
                if (code.equals("subscription_sharing_usage_limit_exceeded")) {
                    return new ModelError.ChatGptLimitReached();
                }
                return null;
            case -1049092217:
                if (code.equals("subscription_sharing_unsupported_capability")) {
                    return new ModelError.BadResponse("服务端不支持请求里的 " + (param == null ? "某项内容" : param), null, 2, null);
                }
                return null;
            case -733901113:
                if (code.equals("subscription_sharing_route_not_supported")) {
                    return new ModelError.BadResponse("服务端不支持这个接口", null, 2, null);
                }
                return null;
            case -114928703:
                if (!code.equals("subscription_sharing_user_unavailable")) {
                    return null;
                }
                return new ModelError.Server(503);
            case 664665453:
                if (!code.equals("subscription_sharing_usage_unavailable")) {
                    return null;
                }
                return new ModelError.Server(503);
            case 711956856:
                if (!code.equals("subscription_sharing_invalid_user")) {
                    return null;
                }
                return new ModelError.Auth();
            case 1038274944:
                if (code.equals("model_not_found")) {
                    return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.clip$core(message));
                }
                return null;
            case 1708344031:
                if (!code.equals("chatpass_v2_scope_not_authorized")) {
                    return null;
                }
                return new ModelError.Auth();
            case 1715548988:
                if (code.equals("insufficient_quota")) {
                    return new ModelError.QuotaExceeded();
                }
                return null;
            default:
                return null;
        }
    }

    private final ModelError httpError(int status, String retryAfter, String body, ErrorBody err) {
        ModelError.AccountPlanNotAllowed accountPlanNotAllowedOf;
        ModelError modelErrorErrorOf;
        if (err != null && (modelErrorErrorOf = errorOf(err.getCode(), err.getMessage(), err.getParam())) != null) {
            return modelErrorErrorOf;
        }
        if (status != 403 || this.accountLogin == null) {
            accountPlanNotAllowedOf = null;
        } else {
            String str = this.accountLogin;
            String message = err != null ? err.getMessage() : null;
            if (message == null) {
                message = "";
            }
            accountPlanNotAllowedOf = new ModelError.AccountPlanNotAllowed(str, StringsKt.take(message, 200));
        }
        if (accountPlanNotAllowedOf == null) {
            ModelError.ReasoningEffortRejected reasoningEffortRejected = ModelHttp.INSTANCE.reasoningEffortRejected(status, body);
            if (reasoningEffortRejected != null) {
                return reasoningEffortRejected;
            }
            accountPlanNotAllowedOf = ModelAccessErrors.INSTANCE.of(status, body, this.model);
            if (accountPlanNotAllowedOf == null) {
                if (status == 401) {
                    return new ModelError.Auth();
                }
                if (status == 403) {
                    if (!this.chatGptPlan) {
                        return new ModelError.Auth();
                    }
                    String message2 = err != null ? err.getMessage() : null;
                    return new ModelError.ChatGptNotEligible(StringsKt.take(message2 != null ? message2 : "", 200));
                }
                if (status == 429) {
                    return this.chatGptPlan ? new ModelError.ChatGptLimitReached() : new ModelError.RateLimited(HttpSupport.INSTANCE.retryAfterMs(retryAfter));
                }
                if (status == 402) {
                    return new ModelError.QuotaExceeded();
                }
                if (ModelHttp.INSTANCE.contextTooLong(status, body)) {
                    return new ModelError.ContextTooLong();
                }
                if (status == 404) {
                    return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
                }
                boolean z = false;
                if (500 <= status && status < 600) {
                    z = true;
                }
                return z ? new ModelError.Server(status) : new ModelError.BadResponse("HTTP " + status + StringUtils.SPACE + StringsKt.take(body, 200), null, 2, null);
            }
        }
        return accountPlanNotAllowedOf;
    }

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/model/ResponsesModel$Companion;", "", "<init>", "()V", "ENCRYPTED_REASONING", "", "IMAGE_OMITTED", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
