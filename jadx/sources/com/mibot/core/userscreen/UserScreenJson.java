package com.mibot.core.userscreen;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UserScreenText.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/mibot/core/userscreen/UserScreenJson;", "", "<init>", "()V", "encode", "", "s", "Lcom/mibot/core/userscreen/UserScreen;", "decode", "text", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenJson {
    public static final UserScreenJson INSTANCE = new UserScreenJson();

    private UserScreenJson() {
    }

    public final String encode(UserScreen s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, "id", s.getId());
        JsonElementBuildersKt.put(builder$iv, "takenAt", Long.valueOf(s.getTakenAt()));
        String it = s.getPackageName();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, MainScreenWatch.KEY_PACKAGE, it);
        }
        String it2 = s.getAppLabel();
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "label", it2);
        }
        if (s.getBlocked()) {
            JsonElementBuildersKt.put(builder$iv, "blocked", (Boolean) true);
        }
        if (s.getFromOcr()) {
            JsonElementBuildersKt.put(builder$iv, OptionalModuleUtils.OCR, (Boolean) true);
        }
        Iterable $this$map$iv = s.getLines();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ScreenLine l = (ScreenLine) item$iv$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "t", l.getText());
            JsonElementBuildersKt.put(builder$iv2, "x", Integer.valueOf(l.getX()));
            JsonElementBuildersKt.put(builder$iv2, "y", Integer.valueOf(l.getY()));
            destination$iv$iv.add(builder$iv2.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject;
            i = i;
        }
        builder$iv.put("lines", new JsonArray((List) destination$iv$iv));
        return builder$iv.build().toString();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c  */
    public final UserScreen decode(String text) {
        Object obj;
        Object objM13175constructorimpl;
        Object obj2;
        UserScreenJson $this$decode_u24lambda_u246;
        ScreenLine screenLine;
        String contentOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            UserScreenJson $this$decode_u24lambda_u247 = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(text);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject o = (JsonObject) toJsonElement;
            String strDecode$lambda$6$str = decode$lambda$6$str(o, "id");
            if (strDecode$lambda$6$str == null) {
                return null;
            }
            Object obj3 = o.get((Object) "takenAt");
            JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            if (jsonPrimitive != null) {
                try {
                    Long longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
                    if (longOrNull != null) {
                        long jLongValue = longOrNull.longValue();
                        String strDecode$lambda$6$str2 = decode$lambda$6$str(o, MainScreenWatch.KEY_PACKAGE);
                        String strDecode$lambda$6$str3 = decode$lambda$6$str(o, "label");
                        Object obj4 = o.get((Object) "blocked");
                        JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        boolean zAreEqual = jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false;
                        Object obj5 = o.get((Object) "lines");
                        JsonArray jsonArrayEmptyList = obj5 instanceof JsonArray ? (JsonArray) obj5 : null;
                        if (jsonArrayEmptyList == null) {
                            jsonArrayEmptyList = CollectionsKt.emptyList();
                        }
                        Iterable $this$mapNotNull$iv = jsonArrayEmptyList;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            JsonElement e = (JsonElement) element$iv$iv$iv;
                            JsonObject l = e instanceof JsonObject ? (JsonObject) e : null;
                            if (l == null) {
                                $this$decode_u24lambda_u246 = $this$decode_u24lambda_u247;
                                screenLine = null;
                            } else {
                                Object obj6 = l.get((Object) "t");
                                $this$decode_u24lambda_u246 = $this$decode_u24lambda_u247;
                                JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                                if (jsonPrimitive3 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                                    screenLine = null;
                                } else {
                                    Object obj7 = l.get((Object) "x");
                                    JsonPrimitive jsonPrimitive4 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                                    int iIntValue = (jsonPrimitive4 == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive4)) == null) ? 0 : intOrNull2.intValue();
                                    Object obj8 = l.get((Object) "y");
                                    JsonPrimitive jsonPrimitive5 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                                    screenLine = new ScreenLine(contentOrNull, iIntValue, (jsonPrimitive5 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive5)) == null) ? 0 : intOrNull.intValue());
                                }
                            }
                            if (screenLine != null) {
                                destination$iv$iv.add(screenLine);
                            }
                            $this$decode_u24lambda_u247 = $this$decode_u24lambda_u246;
                        }
                        ArrayList arrayList = (List) destination$iv$iv;
                        Object obj9 = o.get((Object) OptionalModuleUtils.OCR);
                        JsonPrimitive jsonPrimitive6 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
                        objM13175constructorimpl = Result.m13175constructorimpl(new UserScreen(strDecode$lambda$6$str, jLongValue, strDecode$lambda$6$str2, strDecode$lambda$6$str3, zAreEqual, arrayList, jsonPrimitive6 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive6), (Object) true) : false));
                        obj = null;
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            obj2 = obj;
                        } else {
                            obj2 = objM13175constructorimpl;
                        }
                        return (UserScreen) obj2;
                    }
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj2 = obj;
        } else {
            obj2 = objM13175constructorimpl;
        }
        return (UserScreen) obj2;
    }

    private static final String decode$lambda$6$str(JsonObject o, String k) {
        Object obj = o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
