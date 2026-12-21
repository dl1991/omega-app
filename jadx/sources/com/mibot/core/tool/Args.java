package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Args.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u001aJ0\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0012J&\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/mibot/core/tool/Args;", "", "tool", "Lcom/mibot/core/tool/ToolDef;", "o", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lcom/mibot/core/tool/ToolDef;Lkotlinx/serialization/json/JsonObject;)V", "getTool", "()Lcom/mibot/core/tool/ToolDef;", "getO", "()Lkotlinx/serialization/json/JsonObject;", "prim", "Lkotlinx/serialization/json/JsonPrimitive;", "k", "", "str", "min", "", "max", "number", "", "(Ljava/lang/String;)Ljava/lang/Double;", "int", "(Ljava/lang/String;II)Ljava/lang/Integer;", "coord", "(Ljava/lang/String;)Ljava/lang/Integer;", "strList", "", "itemMax", "intList", "bool", "", "default", "ref", "Lkotlin/Pair;", "located", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Args {
    private final JsonObject o;
    private final ToolDef tool;

    public Args(ToolDef tool, JsonObject o) throws ArgError {
        Object obj;
        Object element$iv;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(o, "o");
        this.tool = tool;
        this.o = o;
        Iterable $this$firstOrNull$iv = this.o.keySet();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (this.tool.getAllowed().contains((String) element$iv));
        String it2 = (String) element$iv;
        if (it2 == null) {
            Iterable $this$firstOrNull$iv2 = this.tool.getRequired();
            for (Object element$iv2 : $this$firstOrNull$iv2) {
                String it3 = (String) element$iv2;
                if (this.o.get((Object) it3) == null || (this.o.get((Object) it3) instanceof JsonNull)) {
                    obj = element$iv2;
                    break;
                }
            }
            String it4 = (String) obj;
            if (it4 != null) {
                throw new ArgError(it4, "required");
            }
            return;
        }
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("tool", this.tool.getName());
        Iterable $this$filter$iv = this.tool.getAllowed();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String k = (String) element$iv$iv;
            if (!Intrinsics.areEqual(k, HelperHandoff.KEY_REASON)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        pairArr[1] = TuplesKt.to("allowed", CollectionsKt.joinToString$default((List) destination$iv$iv, null, null, null, 0, null, null, 63, null));
        String unknown = feedback.format("args.unknown", pairArr);
        throw new ArgError(it2, this.tool.getAllowed().contains("ref") ? Feedback.INSTANCE.format("args.unknown_ref", TuplesKt.to("unknown", unknown)) : unknown);
    }

    public final JsonObject getO() {
        return this.o;
    }

    public final ToolDef getTool() {
        return this.tool;
    }

    private final JsonPrimitive prim(String k) throws ArgError {
        JsonElement v = (JsonElement) this.o.get((Object) k);
        if (v == null || (v instanceof JsonNull)) {
            return null;
        }
        if (v instanceof JsonPrimitive) {
            return (JsonPrimitive) v;
        }
        throw new ArgError(k, "must be a scalar");
    }

    public static /* synthetic */ String str$default(Args args, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return args.str(str, i, i2);
    }

    public final String str(String k, int min, int max) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        JsonPrimitive p = prim(k);
        if (p == null) {
            return null;
        }
        if (!p.getIsString()) {
            throw new ArgError(k, "must be a string");
        }
        String s = p.getContent();
        if (StringsKt.trim((CharSequence) s).toString().length() < min) {
            throw new ArgError(k, "must not be blank");
        }
        if (s.length() > max) {
            throw new ArgError(k, "must be at most " + max + " characters");
        }
        return s;
    }

    public final Double number(String k) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        JsonPrimitive p = prim(k);
        if (p == null) {
            return null;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) p.getContent()).toString());
        if (doubleOrNull != null) {
            double it = doubleOrNull.doubleValue();
            Double d = !Double.isInfinite(it) && !Double.isNaN(it) ? doubleOrNull : null;
            if (d != null) {
                return Double.valueOf(d.doubleValue());
            }
        }
        throw new ArgError(k, "must be a number");
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m8853int(String k, int min, int max) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        Double dNumber = number(k);
        if (dNumber == null) {
            return null;
        }
        double d = dNumber.doubleValue();
        if (!(d == Math.floor(d))) {
            throw new ArgError(k, "must be an integer");
        }
        if (d < min || d > max) {
            throw new ArgError(k, "must be between " + min + " and " + max);
        }
        return Integer.valueOf((int) d);
    }

    public final Integer coord(String k) throws ArgError {
        String content;
        String content2;
        Intrinsics.checkNotNullParameter(k, "k");
        JsonElement v = (JsonElement) this.o.get((Object) k);
        boolean z = false;
        if ((v instanceof JsonArray) && ((JsonArray) v).size() == 2) {
            JsonElement jsonElement = ((JsonArray) v).get(0);
            Double doubleOrNull = null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            Double a = (jsonPrimitive == null || (content2 = jsonPrimitive.getContent()) == null) ? null : StringsKt.toDoubleOrNull(content2);
            JsonElement jsonElement2 = ((JsonArray) v).get(1);
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive2 != null && (content = jsonPrimitive2.getContent()) != null) {
                doubleOrNull = StringsKt.toDoubleOrNull(content);
            }
            Double b = doubleOrNull;
            if (a != null && b != null) {
                int c = MathKt.roundToInt((a.doubleValue() + b.doubleValue()) / ((double) 2));
                if (c >= 0 && c < 1000) {
                    z = true;
                }
                if (!z) {
                    throw new ArgError(k, "must be between 0 and 999");
                }
                return Integer.valueOf(c);
            }
        }
        return m8853int(k, 0, 999);
    }

    public static /* synthetic */ List strList$default(Args args, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 200;
        }
        return args.strList(str, i, i2, i3);
    }

    public final List<String> strList(String k, int min, int max, int itemMax) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = (JsonElement) this.o.get((Object) k);
        if (obj != null && !(obj instanceof JsonNull)) {
            if (!(obj instanceof JsonArray)) {
                throw new ArgError(k, "must be an array of strings");
            }
            if (((JsonArray) obj).size() < min || ((JsonArray) obj).size() > max) {
                throw new ArgError(k, "must have " + min + "-" + max + " items");
            }
            Iterable $this$map$iv = (Iterable) obj;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement e = (JsonElement) item$iv$iv;
                JsonPrimitive p = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
                if (p == null || !p.getIsString() || StringsKt.isBlank(p.getContent()) || p.getContent().length() > itemMax) {
                    throw new ArgError(k, "items must be non-blank strings up to " + itemMax + " characters");
                }
                destination$iv$iv.add(p.getContent());
            }
            return (List) destination$iv$iv;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    public final List<Integer> intList(String k, int min, int max) throws ArgError {
        Double d;
        String content;
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = (JsonElement) this.o.get((Object) k);
        if (obj == null || (obj instanceof JsonNull)) {
            return null;
        }
        if (!(obj instanceof JsonArray)) {
            throw new ArgError(k, "must be an array of integers");
        }
        if (((JsonArray) obj).size() < min || ((JsonArray) obj).size() > max) {
            throw new ArgError(k, "must have " + min + "-" + max + " items");
        }
        Iterable $this$map$iv = (Iterable) obj;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement e = (JsonElement) item$iv$iv;
            JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                if (it.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                    d = null;
                } else {
                    d = StringsKt.toDoubleOrNull(content);
                }
            } else {
                d = null;
            }
            if (d != null) {
                Iterable $this$map$iv2 = $this$map$iv;
                if (Intrinsics.areEqual(d, Math.floor(d.doubleValue())) && d.doubleValue() >= 1.0d && d.doubleValue() <= 2.147483647E9d) {
                    destination$iv$iv.add(Integer.valueOf((int) d.doubleValue()));
                    $this$map$iv = $this$map$iv2;
                }
            }
            throw new ArgError(k, "items must be positive integers");
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r1.equals("") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r1.equals("false") != false) goto L16;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean bool(String k, boolean z) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        JsonPrimitive p = prim(k);
        if (p == null) {
            return z;
        }
        String lowerCase = StringsKt.trim((CharSequence) p.getContent()).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 0:
                break;
            case 3569038:
                if (lowerCase.equals("true")) {
                    return true;
                }
                throw new ArgError(k, "must be a boolean");
            case 97196323:
                break;
            default:
                throw new ArgError(k, "must be a boolean");
        }
    }

    public static /* synthetic */ Pair ref$default(Args args, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return args.ref(z);
    }

    public final Pair<String, String> ref(boolean located) throws ArgError {
        String r = str$default(this, "ref", 0, 0, 6, null);
        String s = str$default(this, "snapshotId", 0, 0, 6, null);
        if (r == null && s == null) {
            return null;
        }
        if (r == null) {
            throw new ArgError("ref", "required when snapshotId is given");
        }
        if (s != null) {
            if (!ArgsKt.REF_RE.matches(r)) {
                throw new ArgError("ref", "must look like @e3");
            }
            if (!located && ArgsKt.getLOCATED_REF().matches(r)) {
                throw new ArgError("ref", "@vN from locating on screen can only be tapped or typed into; use an @eN ref from a screen read here");
            }
            return TuplesKt.to(r, s);
        }
        throw new ArgError("snapshotId", "required when ref is given");
    }
}
