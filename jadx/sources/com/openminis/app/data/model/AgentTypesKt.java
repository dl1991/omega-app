package com.openminis.app.data.model;

import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: AgentTypes.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0016\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0004\u001a\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"sanitizeToolId", "", "id", "WIRE_TOOL_ID_MAX", "", "wireToolId", "raw", "KIMI_NATIVE_TOOL_ID", "Lkotlin/text/Regex;", "KIMI_NATIVE_TOOL_ID_MAX", "isKimiNativeToolId", "", "wireToolIdWithSuffix", "base", "n", "logWireToolIds", "", "protocol", "ids", "Lcom/openminis/app/data/model/WireToolIdMap;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentTypesKt {
    private static final Regex KIMI_NATIVE_TOOL_ID = new Regex("^functions\\.[A-Za-z0-9_-]+:[0-9]+$");
    public static final int KIMI_NATIVE_TOOL_ID_MAX = 80;
    public static final int WIRE_TOOL_ID_MAX = 40;

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    public static final String sanitizeToolId(String id) {
        char c;
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder $this$sanitizeToolId_u24lambda_u240 = new StringBuilder(id.length());
        int length = id.length();
        for (int i = 0; i < length; i++) {
            char ch = id.charAt(i);
            if (Character.isLetterOrDigit(ch) || ch == '_') {
                c = ch;
            } else {
                c = Soundex.SILENT_MARKER;
                if (ch == '-') {
                    c = ch;
                }
            }
            $this$sanitizeToolId_u24lambda_u240.append(c);
        }
        return $this$sanitizeToolId_u24lambda_u240.toString();
    }

    public static final String wireToolId(String raw) throws NoSuchAlgorithmException {
        boolean ok;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String head = StringsKt.substringBefore$default(raw, '|', (String) null, 2, (Object) null);
        StringBuilder $this$wireToolId_u24lambda_u241 = new StringBuilder(head.length());
        int i = 0;
        while (true) {
            ok = true;
            if (i >= head.length()) {
                break;
            }
            int cp = head.codePointAt(i);
            boolean z = 97 <= cp && cp < 123;
            char c = Soundex.SILENT_MARKER;
            if (!z) {
                if (!(65 <= cp && cp < 91)) {
                    if (!(48 <= cp && cp < 58) && cp != 95 && cp != 45) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                c = (char) cp;
            }
            $this$wireToolId_u24lambda_u241.append(c);
            i += Character.charCount(cp);
        }
        String clean = $this$wireToolId_u24lambda_u241.toString();
        ok = clean.length() > 0;
        if (ok && clean.length() <= 40) {
            return clean;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = raw.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        String hex = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.data.model.AgentTypesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentTypesKt.wireToolId$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        return "call_" + StringsKt.take(hex, 35);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence wireToolId$lambda$2(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean isKimiNativeToolId(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return raw.length() <= 80 && KIMI_NATIVE_TOOL_ID.matches(raw);
    }

    public static final String wireToolIdWithSuffix(String base, int n) {
        Intrinsics.checkNotNullParameter(base, "base");
        String suffix = "-" + n;
        return StringsKt.take(base, RangesKt.coerceAtLeast(40 - suffix.length(), 0)) + suffix;
    }

    public static final void logWireToolIds(String protocol, WireToolIdMap ids) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(ids, "ids");
        List<Pair<String, String>> listChanged = ids.changed();
        if (listChanged.isEmpty()) {
            return;
        }
        int size = listChanged.size();
        Iterator<T> it = listChanged.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair it2 = (Pair) it.next();
        Integer numValueOf = Integer.valueOf(((String) it2.getFirst()).length());
        while (it.hasNext()) {
            Pair it3 = (Pair) it.next();
            Integer numValueOf2 = Integer.valueOf(((String) it3.getFirst()).length());
            if (numValueOf.compareTo(numValueOf2) < 0) {
                numValueOf = numValueOf2;
            }
        }
        Iterator<T> it4 = listChanged.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair it5 = (Pair) it4.next();
        Integer numValueOf3 = Integer.valueOf(((String) it5.getSecond()).length());
        while (it4.hasNext()) {
            Pair it6 = (Pair) it4.next();
            Integer numValueOf4 = Integer.valueOf(((String) it6.getSecond()).length());
            if (numValueOf3.compareTo(numValueOf4) < 0) {
                numValueOf3 = numValueOf4;
            }
        }
        Log.i("ToolId", "[ToolId] protocol=" + protocol + " rewritten=" + size + " rawLen=" + numValueOf + " wireLen=" + numValueOf3);
    }
}
