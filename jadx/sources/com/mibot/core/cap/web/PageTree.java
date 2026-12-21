package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.WebInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PageTree.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u001f\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u0007*\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0016\u0010 \u001a\u00020!*\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/web/PageTree;", "", "<init>", "()V", "parse", "Lcom/mibot/core/uistate/ScreenSnapshot;", "json", "", "viewportW", "", "viewportH", "snapshotId", "info", "Lcom/mibot/core/uistate/WebInfo;", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/mibot/core/uistate/UiElement;", "n", "o", "Lkotlinx/serialization/json/JsonObject;", "scale", "", "w", "h", "px", "css", "(Ljava/lang/Double;D)I", "PX_LIMIT", "MAX_SHORTCUTS", "num", "key", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Double;", "str", "flag", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageTree {
    public static final PageTree INSTANCE = new PageTree();
    private static final int MAX_SHORTCUTS = 8;
    private static final double PX_LIMIT = 1000000.0d;

    private PageTree() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    public final ScreenSnapshot parse(String json, int viewportW, int viewportH, String snapshotId, WebInfo info) {
        Object objM13175constructorimpl;
        Double dNum;
        double scale;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            Result.Companion companion = Result.INSTANCE;
            PageTree pageTree = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(json);
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonObject root = (JsonObject) objM13175constructorimpl;
        Double dNum2 = num(root, "vw");
        if (dNum2 != null) {
            if (!(dNum2.doubleValue() > 0.0d)) {
                dNum2 = null;
            }
        } else {
            dNum2 = null;
        }
        Double cssW = dNum2;
        if (cssW != null) {
            cssW.doubleValue();
            Double d = (viewportW > 0 ? 1 : 0) != 0 ? cssW : null;
            if (d != null) {
                scale = ((double) viewportW) / d.doubleValue();
            } else {
                dNum = num(root, "dpr");
                if (dNum != null) {
                    dNum = null;
                } else if (!(dNum.doubleValue() > 0.0d)) {
                    dNum = null;
                }
                if (dNum != null) {
                    scale = dNum.doubleValue();
                } else {
                    scale = 1.0d;
                }
            }
        } else {
            dNum = num(root, "dpr");
            if (dNum != null) {
                dNum = null;
            } else if (!(dNum.doubleValue() > 0.0d)) {
                dNum = null;
            }
            if (dNum != null) {
                scale = dNum.doubleValue();
            } else {
                scale = 1.0d;
            }
        }
        JsonElement jsonElement = root != null ? (JsonElement) root.get("els") : null;
        JsonArray jsonArrayEmptyList = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArrayEmptyList == null) {
            jsonArrayEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$mapIndexedNotNull$iv = jsonArrayEmptyList;
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$mapIndexedNotNull$iv) {
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            if (index$iv$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement e = (JsonElement) item$iv$iv$iv;
            int i = index$iv$iv$iv;
            JsonObject it = e instanceof JsonObject ? (JsonObject) e : null;
            UiElement uiElementElement = it != null ? INSTANCE.element(i + 1, it, scale, viewportW, viewportH) : null;
            if (uiElementElement != null) {
                destination$iv$iv.add(uiElementElement);
            }
            destination$iv$iv = destination$iv$iv;
            index$iv$iv$iv = index$iv$iv$iv2;
        }
        List elements = (List) destination$iv$iv;
        return new ScreenSnapshot(snapshotId, null, elements, viewportW, viewportH, false, false, false, WebInfo.copy$default(info, null, null, null, null, flag(root, "trunc"), 0, null, 111, null), null, null, null, null, 7904, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.util.List] */
    private final UiElement element(int n, JsonObject o, double scale, int w, int h) {
        String str;
        String str2;
        Object objEmptyList;
        Iterable iterableSplit$default;
        int l = px(num(o, "x"), scale);
        int t = px(num(o, "y"), scale);
        Double dNum = num(o, "x");
        double dDoubleValue = dNum != null ? dNum.doubleValue() : 0.0d;
        Double dNum2 = num(o, "w");
        int r = px(Double.valueOf(dDoubleValue + (dNum2 != null ? dNum2.doubleValue() : 0.0d)), scale);
        Double dNum3 = num(o, "y");
        double dDoubleValue2 = dNum3 != null ? dNum3.doubleValue() : 0.0d;
        Double dNum4 = num(o, "h");
        int b = px(Double.valueOf(dDoubleValue2 + (dNum4 != null ? dNum4.doubleValue() : 0.0d)), scale);
        String id = str(o, "id");
        if (id == null || StringsKt.isBlank(id)) {
            id = null;
        }
        String str3 = "@e" + n;
        String str4 = str(o, "r");
        if (str4 == null) {
            str4 = "text";
        }
        String str5 = str4;
        String str6 = str(o, "n");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = str6;
        int iCoerceIn = RangesKt.coerceIn((l + r) / 2, 0, Math.max(0, w - 1));
        int iCoerceIn2 = RangesKt.coerceIn((t + b) / 2, 0, Math.max(0, h - 1));
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(l, w)), Integer.valueOf(ScreenPortKt.normalize(t, h)), Integer.valueOf(ScreenPortKt.normalize(r, w)), Integer.valueOf(ScreenPortKt.normalize(b, h))});
        if (id != null) {
            String it = id;
            str = null;
            if (!StringsKt.startsWith$default(it, "#", false, 2, (Object) null)) {
                it = "#" + it;
            }
            str2 = it;
        } else {
            str = null;
            str2 = null;
        }
        boolean zFlag = flag(o, "c");
        boolean zFlag2 = flag(o, "e");
        boolean zFlag3 = flag(o, "s");
        boolean zFlag4 = flag(o, "ph");
        boolean zFlag5 = flag(o, "f");
        boolean zFlag6 = flag(o, "pw");
        String it2 = str(o, "ph");
        String str8 = (it2 == null || StringsKt.isBlank(it2)) ? str : it2;
        boolean zFlag7 = flag(o, "sr");
        String str9 = str(o, "k");
        if (str9 == null || (iterableSplit$default = StringsKt.split$default((CharSequence) str9, new char[]{' '}, false, 0, 6, (Object) null)) == null) {
            objEmptyList = str;
        } else {
            Iterable $this$filter$iv = iterableSplit$default;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String p0 = (String) element$iv$iv;
                if (!StringsKt.isBlank(p0)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            objEmptyList = CollectionsKt.take((List) destination$iv$iv, 8);
        }
        if (objEmptyList == null) {
            objEmptyList = CollectionsKt.emptyList();
        }
        return new UiElement(str3, str5, str7, iCoerceIn, iCoerceIn2, listListOf, str2, zFlag, zFlag2, zFlag3, zFlag4, zFlag5, objEmptyList, zFlag6, str8, zFlag7, null, 65536, null);
    }

    private final int px(Double css, double scale) {
        return MathKt.roundToInt(RangesKt.coerceIn((css != null ? css.doubleValue() : 0.0d) * scale, -1000000.0d, PX_LIMIT));
    }

    private final Double num(JsonObject $this$num, String key) {
        Double doubleOrNull;
        JsonElement jsonElement = $this$num != null ? (JsonElement) $this$num.get((Object) key) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return null;
        }
        double it = doubleOrNull.doubleValue();
        return Double.valueOf(!Double.isInfinite(it) && !Double.isNaN(it) ? RangesKt.coerceIn(it, -1000000.0d, PX_LIMIT) : 0.0d);
    }

    private final String str(JsonObject $this$str, String key) {
        Object obj = $this$str.get((Object) key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private final boolean flag(JsonObject $this$flag, String key) {
        JsonElement jsonElement = $this$flag != null ? (JsonElement) $this$flag.get((Object) key) : null;
        JsonPrimitive p = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (p == null) {
            return false;
        }
        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(p);
        if (booleanOrNull != null) {
            return booleanOrNull.booleanValue();
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(p);
        return (intOrNull != null ? intOrNull.intValue() : 0) != 0;
    }
}
