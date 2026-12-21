package com.mibot.core.model;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ModelAccessErrors.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bJ \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0016\u0010 \u001a\u0004\u0018\u00010\b*\u00020!2\u0006\u0010\"\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mibot/core/model/ModelAccessErrors;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "TOOLS_UNSUPPORTED", "", "", "NOT_AVAILABLE", "ENDPOINT_MISMATCH", "MODEL_RETIRED", "Lkotlin/text/Regex;", "QUOTA_ZERO", "NOT_FOUND", "of", "Lcom/mibot/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", ChatSearchUnits.BODY, "model", "aboutTheModel", "", "lower", "detail", "detail$core", "jsonDetail", "jsonDetail$core", "clip", "text", "clip$core", "said", "str", "Lkotlinx/serialization/json/JsonObject;", "k", "DETAIL_MAX", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelAccessErrors {
    private static final int DETAIL_MAX = 160;
    public static final ModelAccessErrors INSTANCE = new ModelAccessErrors();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.ModelAccessErrors$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelAccessErrors.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final List<String> TOOLS_UNSUPPORTED = CollectionsKt.listOf((Object[]) new String[]{"does not support tools", "does not support tool", "doesn't support tools", "tools is not supported", "tools are not supported", "tool use is not supported", "tool calling is not supported", "function calling is not supported", "does not support function calling", "不支持工具", "不支持函数调用", "不支持 function call"});
    private static final List<String> NOT_AVAILABLE = CollectionsKt.listOf((Object[]) new String[]{"not activated", "not been activated", "model.accessdenied", "model access denied", "accessdenied.unpurchased", "not authorized to access this model", "not authorized to use this model", "not authorized to access the model", "do not have access to the model", "does not have access to the model", "does not have access to model", "do not have access to model", "no access to model", "no permission to access the model", "no permission to use the model", "model_not_available", "model is not available", "model not available", "not available for your account", "未开通", "没有开通", "尚未开通", "无权限", "没有权限使用", "无权访问", "无权使用", "no longer available", "has been retired", "has been discontinued", "has been shut down", "已下线", "已停用", "已下架", "已停止服务"});
    private static final List<String> ENDPOINT_MISMATCH = CollectionsKt.listOf((Object[]) new String[]{"unsupported_model", "must be called via", "only supported in v1/", "not supported for this endpoint", "unsupported for this endpoint"});
    private static final Regex MODEL_RETIRED = new Regex("\\bmodels?\\b[^;,\\n]{0,80}?\\b(?:is|has been|was)\\s+(?:deprecated|retired)|\\bdeprecated\\s+models?\\b");
    private static final Regex QUOTA_ZERO = new Regex("\\blimit\\s*:\\s*0(?![\\d.])|\"quotavalue\"\\s*:\\s*\"?0\"?\\s*[,}]|(?:doesn't|does not|don't|do not) have (?:a |any )?free quota tier|has no free quota tier");
    private static final List<String> NOT_FOUND = CollectionsKt.listOf((Object[]) new String[]{"model_not_found", "model not found", "model does not exist", "model not exist", "no such model", "unknown model", "not found for api version", "模型不存在", "找不到模型"});

    private ModelAccessErrors() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final ModelError of(int status, String body, String model) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(model, "model");
        String lower = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (status == 429) {
            if (QUOTA_ZERO.containsMatchIn(lower)) {
                return new ModelError.ModelNotAvailable(model, detail$core(body));
            }
            return null;
        }
        if (status != 400 && status != 403 && status != 404) {
            return null;
        }
        Iterable $this$any$iv = TOOLS_UNSUPPORTED;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (StringsKt.contains$default((CharSequence) lower, (CharSequence) it2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return new ModelError.ToolsUnsupported(model);
        }
        Iterable $this$any$iv2 = ENDPOINT_MISMATCH;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv2 = it3.next();
                String it4 = (String) element$iv2;
                if (StringsKt.contains$default((CharSequence) lower, (CharSequence) it4, false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2 && aboutTheModel(lower, body, model)) {
            return new ModelError.ModelNotAvailable(model, detail$core(body));
        }
        Iterable $this$any$iv3 = NOT_AVAILABLE;
        if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
            Iterator it5 = $this$any$iv3.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z3 = false;
                    break;
                }
                Object element$iv3 = it5.next();
                String it6 = (String) element$iv3;
                if (StringsKt.contains$default((CharSequence) lower, (CharSequence) it6, false, 2, (Object) null)) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        if (z3 || MODEL_RETIRED.containsMatchIn(lower)) {
            return new ModelError.ModelNotAvailable(model, detail$core(body));
        }
        if (status == 404) {
            return null;
        }
        Iterable $this$any$iv4 = NOT_FOUND;
        if (($this$any$iv4 instanceof Collection) && ((Collection) $this$any$iv4).isEmpty()) {
            z4 = false;
        } else {
            for (Object element$iv4 : $this$any$iv4) {
                String it7 = (String) element$iv4;
                if (StringsKt.contains$default((CharSequence) lower, (CharSequence) it7, false, 2, (Object) null)) {
                    z4 = true;
                }
            }
            z4 = false;
        }
        if (z4) {
            return new ModelError.ModelNotFound(model, jsonDetail$core(body));
        }
        return null;
    }

    private final boolean aboutTheModel(String lower, String body, String model) {
        if (!StringsKt.contains$default((CharSequence) lower, (CharSequence) "model", false, 2, (Object) null)) {
            if (StringsKt.isBlank(model)) {
                return false;
            }
            String strSaid = said(body);
            if (strSaid == null) {
                strSaid = body;
            }
            String lowerCase = strSaid.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = model.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final String detail$core(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String strSaid = said(body);
        if (strSaid == null) {
            strSaid = body;
        }
        return clip$core(strSaid);
    }

    public final String jsonDetail$core(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String p0 = said(body);
        String p1 = p0 != null ? clip$core(p0) : null;
        return p1 == null ? "" : p1;
    }

    public final String clip$core(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String it = StringsKt.trim((CharSequence) text).toString();
        if (it.length() <= 160) {
            return it;
        }
        return StringsKt.trimEnd((CharSequence) StringsKt.take(it, 160)).toString() + ToolTextTail.ELLIPSIS;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    private final String said(String body) {
        Object objM13175constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            ModelAccessErrors modelAccessErrors = this;
            objM13175constructorimpl = Result.m13175constructorimpl(json.parseToJsonElement(body));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonElement parsed = (JsonElement) objM13175constructorimpl;
        JsonObject root = parsed instanceof JsonObject ? (JsonObject) parsed : null;
        if (root == null) {
            JsonArray jsonArray = parsed instanceof JsonArray ? (JsonArray) parsed : null;
            JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
            root = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        }
        JsonElement err = root != null ? (JsonElement) root.get("error") : null;
        JsonObject jsonObject = err instanceof JsonObject ? (JsonObject) err : null;
        if (jsonObject == null || (str = str(jsonObject, "message")) == null) {
            JsonPrimitive jsonPrimitive = err instanceof JsonPrimitive ? (JsonPrimitive) err : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                if (!it.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    str = JsonElementKt.getContentOrNull(jsonPrimitive);
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (str == null) {
                str = root != null ? str(root, "message") : null;
                if (str == null) {
                    str = root != null ? str(root, NotificationCompat.CATEGORY_MESSAGE) : null;
                    if (str == null) {
                        if (root != null) {
                            return str(root, "detail");
                        }
                        return null;
                    }
                }
            }
        }
        return str;
    }

    private final String str(JsonObject $this$str, String k) {
        Object obj = $this$str.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
