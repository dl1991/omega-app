package com.openminis.app.sandbox.offload;

import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: OffloadOutput.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/sandbox/offload/OffloadOutput;", "", "<init>", "()V", "TAG", "", "OUTPUT_FLAGS", "", "getOUTPUT_FLAGS", "()Ljava/util/Set;", "formatBody", ChatSearchUnits.BODY, "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "extractEnvelopeField", "obj", "Lorg/json/JSONObject;", "parseObjectOrNull", "s", "parseArrayOrNull", "Lorg/json/JSONArray;", "serialize", "payload", "compact", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadOutput {
    private static final String TAG = "OffloadOutput";
    public static final OffloadOutput INSTANCE = new OffloadOutput();
    private static final Set<String> OUTPUT_FLAGS = SetsKt.setOf((Object[]) new String[]{"compact", "quiet", "q"});
    public static final int $stable = 8;

    private OffloadOutput() {
    }

    public final Set<String> getOUTPUT_FLAGS() {
        return OUTPUT_FLAGS;
    }

    public final String formatBody(String body, OffloadArgs args) {
        Object payload;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(args, "args");
        boolean compact = args.hasFlag("compact");
        boolean quiet = args.hasFlag("q", "quiet");
        if (!compact && !quiet) {
            return body;
        }
        String trimmed = StringsKt.trimEnd(body, '\n');
        JSONObject obj = parseObjectOrNull(trimmed);
        if (obj != null) {
            if (!quiet || (payload = extractEnvelopeField(obj)) == null) {
                payload = obj;
            }
            return serialize(payload, compact);
        }
        JSONArray arr = parseArrayOrNull(trimmed);
        if (arr != null) {
            return serialize(arr, compact);
        }
        return body;
    }

    private final Object extractEnvelopeField(JSONObject obj) {
        if (obj.has("error")) {
            return obj.opt("error");
        }
        if (obj.has("data")) {
            return obj.opt("data");
        }
        return null;
    }

    private final JSONObject parseObjectOrNull(String s) {
        Character chValueOf;
        String $this$firstOrNull$iv = s;
        int i = 0;
        while (true) {
            if (i >= $this$firstOrNull$iv.length()) {
                chValueOf = null;
                break;
            }
            char element$iv = $this$firstOrNull$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv)) {
                chValueOf = Character.valueOf(element$iv);
                break;
            }
            i++;
        }
        if (chValueOf == null) {
            return null;
        }
        char first = chValueOf.charValue();
        if (first != '{') {
            return null;
        }
        try {
            return new JSONObject(s);
        } catch (Exception e) {
            return null;
        }
    }

    private final JSONArray parseArrayOrNull(String s) {
        Character chValueOf;
        String $this$firstOrNull$iv = s;
        int i = 0;
        while (true) {
            if (i >= $this$firstOrNull$iv.length()) {
                chValueOf = null;
                break;
            }
            char element$iv = $this$firstOrNull$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv)) {
                chValueOf = Character.valueOf(element$iv);
                break;
            }
            i++;
        }
        if (chValueOf == null) {
            return null;
        }
        char first = chValueOf.charValue();
        if (first != '[') {
            return null;
        }
        try {
            return new JSONArray(s);
        } catch (Exception e) {
            return null;
        }
    }

    private final String serialize(Object payload, boolean compact) {
        String string;
        try {
            if (payload instanceof JSONObject) {
                string = compact ? ((JSONObject) payload).toString() : ((JSONObject) payload).toString(2);
            } else if (payload instanceof JSONArray) {
                string = compact ? ((JSONArray) payload).toString() : ((JSONArray) payload).toString(2);
            } else {
                string = payload instanceof String ? (String) payload : payload.toString();
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "serialize failed: " + e.getMessage());
            return payload.toString();
        }
    }
}
