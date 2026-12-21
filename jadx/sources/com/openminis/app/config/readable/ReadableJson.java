package com.openminis.app.config.readable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/readable/ReadableJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "line", "Lcom/openminis/app/config/readable/ReadableLine;", "arg", "Lcom/openminis/app/config/readable/ReadableArg;", "decodeLine", "o", "decodeArg", "decodeArgs", "", "a", "Lorg/json/JSONArray;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadableJson {
    public static final int $stable = 0;
    public static final ReadableJson INSTANCE = new ReadableJson();

    private ReadableJson() {
    }

    public final JSONObject encode(ReadableLine line) throws JSONException {
        Intrinsics.checkNotNullParameter(line, "line");
        JSONObject $this$encode_u24lambda_u242 = new JSONObject();
        $this$encode_u24lambda_u242.put("key", line.getKey());
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = line.getArgs();
        for (Object element$iv : $this$forEach$iv) {
            ReadableArg it = (ReadableArg) element$iv;
            arr.put(INSTANCE.encode(it));
        }
        Unit unit = Unit.INSTANCE;
        $this$encode_u24lambda_u242.put("args", arr);
        return $this$encode_u24lambda_u242;
    }

    private final JSONObject encode(ReadableArg arg) throws JSONException {
        Pair pair;
        if (arg instanceof ReadableArg.Text) {
            pair = TuplesKt.to("text", ((ReadableArg.Text) arg).getValue());
        } else if (arg instanceof ReadableArg.Key) {
            pair = TuplesKt.to("key", ((ReadableArg.Key) arg).getKey());
        } else if (arg instanceof ReadableArg.Line) {
            pair = TuplesKt.to("line", encode(((ReadableArg.Line) arg).getLine()));
        } else if (arg instanceof ReadableArg.Items) {
            JSONArray a = new JSONArray();
            Iterable $this$forEach$iv = ((ReadableArg.Items) arg).getItems();
            for (Object element$iv : $this$forEach$iv) {
                ReadableArg it = (ReadableArg) element$iv;
                a.put(INSTANCE.encode(it));
            }
            pair = TuplesKt.to("list", a);
        } else {
            if (!(arg instanceof ReadableArg.Clauses)) {
                throw new NoWhenBranchMatchedException();
            }
            JSONArray a2 = new JSONArray();
            Iterable $this$forEach$iv2 = ((ReadableArg.Clauses) arg).getItems();
            for (Object element$iv2 : $this$forEach$iv2) {
                ReadableArg it2 = (ReadableArg) element$iv2;
                a2.put(INSTANCE.encode(it2));
            }
            pair = TuplesKt.to("clauses", a2);
        }
        String str = (String) pair.component1();
        Object payload = pair.component2();
        JSONObject jSONObjectPut = new JSONObject().put(str, new JSONObject().put("_0", payload));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final ReadableLine decodeLine(JSONObject o) throws JSONException {
        Intrinsics.checkNotNullParameter(o, "o");
        JSONArray args = o.optJSONArray("args");
        if (args == null) {
            args = new JSONArray();
        }
        String string = o.getString("key");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Iterable $this$map$iv = RangesKt.until(0, args.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            ReadableJson readableJson = INSTANCE;
            JSONObject jSONObject = args.getJSONObject(item$iv$iv);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            destination$iv$iv.add(readableJson.decodeArg(jSONObject));
        }
        return new ReadableLine(string, (List) destination$iv$iv);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ReadableArg decodeArg(JSONObject o) throws JSONException {
        String next = o.keys().next();
        JSONObject body = o.getJSONObject(next);
        if (next != null) {
            switch (next.hashCode()) {
                case 106079:
                    if (next.equals("key")) {
                        String string = body.getString("_0");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return new ReadableArg.Key(string);
                    }
                    break;
                case 3321844:
                    if (next.equals("line")) {
                        JSONObject jSONObject = body.getJSONObject("_0");
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                        return new ReadableArg.Line(decodeLine(jSONObject));
                    }
                    break;
                case 3322014:
                    if (next.equals("list")) {
                        JSONArray jSONArray = body.getJSONArray("_0");
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                        return new ReadableArg.Items(decodeArgs(jSONArray));
                    }
                    break;
                case 3556653:
                    if (next.equals("text")) {
                        String string2 = body.getString("_0");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return new ReadableArg.Text(string2);
                    }
                    break;
                case 853680356:
                    if (next.equals("clauses")) {
                        JSONArray jSONArray2 = body.getJSONArray("_0");
                        Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                        return new ReadableArg.Clauses(decodeArgs(jSONArray2));
                    }
                    break;
            }
        }
        throw new IllegalArgumentException("unknown ReadableArg case " + next);
    }

    private final List<ReadableArg> decodeArgs(JSONArray a) throws JSONException {
        Iterable $this$map$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            ReadableJson readableJson = INSTANCE;
            JSONObject jSONObject = a.getJSONObject(item$iv$iv);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            destination$iv$iv.add(readableJson.decodeArg(jSONObject));
        }
        return (List) destination$iv$iv;
    }
}
