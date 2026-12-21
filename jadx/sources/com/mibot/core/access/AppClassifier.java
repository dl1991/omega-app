package com.mibot.core.access;

import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.model.ChatModel;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppClassifier.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\rH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/access/AppClassifier;", "", "model", "Lcom/mibot/core/model/ChatModel;", "fallback", "language", "", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/model/ChatModel;Ljava/lang/String;)V", "classify", "", "Lcom/mibot/core/access/AppClassification;", "apps", "", "Lkotlin/Pair;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppClassifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ChatModel fallback;
    private final String language;
    private final ChatModel model;

    /* JADX INFO: renamed from: com.mibot.core.access.AppClassifier$classify$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppClassifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.access.AppClassifier", f = "AppClassifier.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_RELATIVE_Y}, m = "classify", n = {"apps", "input"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppClassifier.this.classify(null, this);
        }
    }

    public AppClassifier(ChatModel model, ChatModel fallback, String language) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.fallback = fallback;
        this.language = language;
    }

    public /* synthetic */ AppClassifier(ChatModel chatModel, ChatModel chatModel2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? "English" : str);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d2 -> B:65:0x00db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e9 -> B:49:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object classify(final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r18, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.mibot.core.access.AppClassification>> r19) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.access.AppClassifier.classify(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit classify$lambda$3$lambda$2(List $apps, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $apps;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            String pkg = (String) pair.component1();
            String label = (String) pair.component2();
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, MainScreenWatch.KEY_PACKAGE, pkg);
            JsonElementBuildersKt.put(builder$iv, "label", label);
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AppClassifier.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/access/AppClassifier$Companion;", "", "<init>", "()V", "parse", "", "", "Lcom/mibot/core/access/AppClassification;", "raw", "packages", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0111  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Map<String, AppClassification> parse(String raw, Set<String> packages) {
            Object objM13175constructorimpl;
            Companion $this$parse_u24lambda_u243;
            JsonPrimitive jsonPrimitive;
            String pkg;
            AppCategory category;
            JsonElement jsonElement;
            JsonPrimitive jsonPrimitive2;
            JsonPrimitive jsonPrimitive3;
            String value;
            Object element$iv;
            Set<String> packages2 = packages;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(packages2, "packages");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion $this$parse_u24lambda_u244 = this;
                String json = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
                Iterable $this$mapNotNull$iv = JsonElementKt.getJsonArray(Json.INSTANCE.parseToJsonElement(json));
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    JsonElement item = (JsonElement) element$iv$iv$iv;
                    JsonObject o = JsonElementKt.getJsonObject(item);
                    String json2 = json;
                    JsonElement jsonElement2 = (JsonElement) o.get((Object) MainScreenWatch.KEY_PACKAGE);
                    Object content = null;
                    if (jsonElement2 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (pkg = jsonPrimitive.getContent()) == null || !packages2.contains(pkg)) {
                        $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                    } else {
                        JsonElement jsonElement3 = (JsonElement) o.get((Object) "category");
                        if (jsonElement3 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (value = jsonPrimitive3.getContent()) == null) {
                            $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                        } else {
                            Iterable $this$firstOrNull$iv = AppCategory.getEntries();
                            Iterator<AppCategory> it = $this$firstOrNull$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                                    element$iv = null;
                                    break;
                                }
                                element$iv = it.next();
                                AppCategory it2 = (AppCategory) element$iv;
                                $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                                if (Intrinsics.areEqual(it2.name(), value)) {
                                    break;
                                }
                                $this$parse_u24lambda_u244 = $this$parse_u24lambda_u243;
                            }
                            AppCategory appCategory = (AppCategory) element$iv;
                            if (appCategory != null) {
                                category = appCategory;
                            }
                            jsonElement = (JsonElement) o.get((Object) HelperHandoff.KEY_REASON);
                            if (jsonElement != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
                                content = jsonPrimitive2.getContent();
                            }
                            if (content == null) {
                                content = "";
                            }
                            content = TuplesKt.to(pkg, new AppClassification(category, StringsKt.take((String) content, 240), false, 4, null));
                        }
                        category = AppCategory.Unknown;
                        jsonElement = (JsonElement) o.get((Object) HelperHandoff.KEY_REASON);
                        if (jsonElement != null) {
                            content = jsonPrimitive2.getContent();
                        }
                        if (content == null) {
                            content = "";
                        }
                        content = TuplesKt.to(pkg, new AppClassification(category, StringsKt.take((String) content, 240), false, 4, null));
                    }
                    if (content != null) {
                        Object it$iv$iv = content;
                        destination$iv$iv.add(it$iv$iv);
                    }
                    packages2 = packages;
                    json = json2;
                    $this$parse_u24lambda_u244 = $this$parse_u24lambda_u243;
                }
                objM13175constructorimpl = Result.m13175constructorimpl(MapsKt.toMap((List) destination$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Map mapEmptyMap = MapsKt.emptyMap();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = mapEmptyMap;
            }
            return (Map) objM13175constructorimpl;
        }
    }
}
