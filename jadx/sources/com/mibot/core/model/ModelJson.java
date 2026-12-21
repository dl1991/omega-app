package com.mibot.core.model;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ModelJson.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J%\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00072\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013\"\u00020\t¢\u0006\u0002\u0010\u0014JN\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u00170\u001fH\u0086@¢\u0006\u0002\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/core/model/ModelJson;", "", "<init>", "()V", "lenient", "Lkotlinx/serialization/json/Json;", "firstObject", "Lkotlinx/serialization/json/JsonObject;", "text", "", "balancedEnd", "", "s", RootControl.KEY_START, "key", "k", "field", "Lkotlinx/serialization/json/JsonElement;", "names", "", "(Lkotlinx/serialization/json/JsonObject;[Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "JSON_ONLY", "completeParsed", ExifInterface.GPS_DIRECTION_TRUE, "model", "Lcom/mibot/core/model/ChatModel;", "system", "messages", "", "Lcom/mibot/core/model/Message;", "parse", "Lkotlin/Function1;", "(Lcom/mibot/core/model/ChatModel;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelJson {
    public static final String JSON_ONLY = "上一条回复读不出 JSON。请只输出一个 JSON 对象,不要代码块标记,不要任何其他文字,格式照系统提示。";
    public static final ModelJson INSTANCE = new ModelJson();
    private static final Json lenient = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelJson.lenient$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.mibot.core.model.ModelJson$completeParsed$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelJson.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ModelJson", f = "ModelJson.kt", i = {0, 0, 0, 0, 1}, l = {74, 79}, m = "completeParsed", n = {"model", "system", "messages", "parse", "parse"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelJson.this.completeParsed(null, null, null, null, this);
        }
    }

    private ModelJson() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lenient$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setLenient(true);
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final JsonObject firstObject(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int from = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
        while (true) {
            JsonObject obj = null;
            if (from < 0) {
                return null;
            }
            int end = balancedEnd(text, from);
            if (end > from) {
                try {
                    Json json = lenient;
                    String strSubstring = text.substring(from, end + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    JsonElement toJsonElement = json.parseToJsonElement(strSubstring);
                    if (toJsonElement instanceof JsonObject) {
                        obj = (JsonObject) toJsonElement;
                    }
                } catch (Exception e) {
                }
                if (obj != null) {
                    return obj;
                }
            }
            from = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.BEGIN_OBJ, from + 1, false, 4, (Object) null);
        }
    }

    private final int balancedEnd(String s, int start) {
        int depth = 0;
        boolean inString = false;
        boolean escaped = false;
        int length = s.length();
        for (int i = start; i < length; i++) {
            char c = s.charAt(i);
            if (inString) {
                if (escaped) {
                    escaped = false;
                } else if (c == '\\') {
                    escaped = true;
                } else if (c == '\"') {
                    inString = false;
                }
            } else {
                switch (c) {
                    case '\"':
                        inString = true;
                        break;
                    case '{':
                        depth++;
                        break;
                    case ConfigOffloadHandler.EXIT_USER_REJECTED /* 125 */:
                        depth--;
                        if (depth == 0) {
                            return i;
                        }
                        break;
                        break;
                }
            }
        }
        return -1;
    }

    private final String key(String k) throws IOException {
        CharSequence $this$filter$iv = k.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toLowerCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        return ((StringBuilder) destination$iv$iv).toString();
    }

    public final JsonElement field(JsonObject $this$field, String... names) throws IOException {
        Intrinsics.checkNotNullParameter($this$field, "<this>");
        Intrinsics.checkNotNullParameter(names, "names");
        int length = names.length;
        int i = 0;
        while (true) {
            Object obj = null;
            if (i >= length) {
                return null;
            }
            String n = names[i];
            JsonElement it = (JsonElement) $this$field.get((Object) n);
            if (it != null) {
                return it;
            }
            String want = key(n);
            Iterable $this$firstOrNull$iv = $this$field.entrySet();
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(INSTANCE.key((String) ((Map.Entry) element$iv).getKey()), want)) {
                    obj = element$iv;
                    break;
                }
            }
            Map.Entry it2 = (Map.Entry) obj;
            if (it2 != null) {
                return (JsonElement) it2.getValue();
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x011c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0139  */
    /* JADX WARN: Code duplicated, block: B:43:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final <T> Object completeParsed(ChatModel chatModel, String str, List<Message> list, Function1<? super String, ? extends T> function1, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        String system;
        Function1<? super String, ? extends T> function2;
        ChatModel model;
        List<Message> list2;
        Object objComplete;
        Collection destination$iv$iv;
        String firstText;
        Object it;
        String str2;
        Object objComplete2;
        Function1<? super String, ? extends T> function3;
        Collection destination$iv$iv2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                system = str;
                function2 = function1;
                model = chatModel;
                list2 = list;
                List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                anonymousClass1.L$0 = model;
                anonymousClass1.L$1 = system;
                anonymousClass1.L$2 = list2;
                anonymousClass1.L$3 = function2;
                anonymousClass1.label = 1;
                objComplete = model.complete(system, list2, listEmptyList, anonymousClass1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ModelReply first = (ModelReply) objComplete;
                Iterable $this$filterIsInstanceTo$iv$iv = first.getParts();
                destination$iv$iv = new ArrayList();
                for (T t : $this$filterIsInstanceTo$iv$iv) {
                    if (t instanceof Part.Text) {
                        destination$iv$iv.add(t);
                    }
                }
                firstText = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelJson.completeParsed$lambda$5((Part.Text) obj);
                    }
                }, 30, null);
                it = function2.invoke(firstText);
                if (it != null) {
                    return it;
                }
                List<Message> list3 = list2;
                Role role = Role.Assistant;
                str2 = firstText;
                if (StringsKt.isBlank(str2)) {
                    str2 = "(空)";
                }
                List<Message> listPlus = CollectionsKt.plus((Collection<? extends Message>) CollectionsKt.plus((Collection<? extends Message>) list3, new Message(role, CollectionsKt.listOf(new Part.Text(str2)), Author.Mika)), new Message(Role.User, CollectionsKt.listOf(new Part.Text(JSON_ONLY)), Author.Mika));
                List<ToolSpec> listEmptyList2 = CollectionsKt.emptyList();
                anonymousClass1.L$0 = function2;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                objComplete2 = model.complete(system, listPlus, listEmptyList2, anonymousClass1);
                if (objComplete2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function3 = function2;
                ModelReply second = (ModelReply) objComplete2;
                Iterable $this$filterIsInstanceTo$iv$iv2 = second.getParts();
                destination$iv$iv2 = new ArrayList();
                for (T t2 : $this$filterIsInstanceTo$iv$iv2) {
                    if (t2 instanceof Part.Text) {
                        destination$iv$iv2.add(t2);
                    }
                }
                return function3.invoke(CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelJson.completeParsed$lambda$8((Part.Text) obj);
                    }
                }, 30, null));
            case 1:
                function2 = (Function1) anonymousClass1.L$3;
                list2 = (List) anonymousClass1.L$2;
                system = (String) anonymousClass1.L$1;
                model = (ChatModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objComplete = $result;
                ModelReply first2 = (ModelReply) objComplete;
                Iterable $this$filterIsInstanceTo$iv$iv3 = first2.getParts();
                destination$iv$iv = new ArrayList();
                while (r14.hasNext()) {
                    if (t instanceof Part.Text) {
                        destination$iv$iv.add(t);
                    }
                }
                firstText = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelJson.completeParsed$lambda$5((Part.Text) obj);
                    }
                }, 30, null);
                it = function2.invoke(firstText);
                if (it != null) {
                    return it;
                }
                List<Message> list4 = list2;
                Role role2 = Role.Assistant;
                str2 = firstText;
                if (StringsKt.isBlank(str2)) {
                    str2 = "(空)";
                }
                List<Message> listPlus2 = CollectionsKt.plus((Collection<? extends Message>) CollectionsKt.plus((Collection<? extends Message>) list4, new Message(role2, CollectionsKt.listOf(new Part.Text(str2)), Author.Mika)), new Message(Role.User, CollectionsKt.listOf(new Part.Text(JSON_ONLY)), Author.Mika));
                List<ToolSpec> listEmptyList3 = CollectionsKt.emptyList();
                anonymousClass1.L$0 = function2;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                objComplete2 = model.complete(system, listPlus2, listEmptyList3, anonymousClass1);
                if (objComplete2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function3 = function2;
                ModelReply second2 = (ModelReply) objComplete2;
                Iterable $this$filterIsInstanceTo$iv$iv4 = second2.getParts();
                destination$iv$iv2 = new ArrayList();
                while (r10.hasNext()) {
                    if (t2 instanceof Part.Text) {
                        destination$iv$iv2.add(t2);
                    }
                }
                return function3.invoke(CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelJson.completeParsed$lambda$8((Part.Text) obj);
                    }
                }, 30, null));
            case 2:
                function3 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objComplete2 = $result;
                ModelReply second3 = (ModelReply) objComplete2;
                Iterable $this$filterIsInstanceTo$iv$iv5 = second3.getParts();
                destination$iv$iv2 = new ArrayList();
                while (r10.hasNext()) {
                    if (t2 instanceof Part.Text) {
                        destination$iv$iv2.add(t2);
                    }
                }
                return function3.invoke(CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.ModelJson$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelJson.completeParsed$lambda$8((Part.Text) obj);
                    }
                }, 30, null));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeParsed$lambda$5(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeParsed$lambda$8(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
