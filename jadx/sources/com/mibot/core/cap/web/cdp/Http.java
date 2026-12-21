package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/cap/web/cdp/Http;", "", "<init>", "()V", "MAX_LINE", "", "readLine", "", "input", "Ljava/io/InputStream;", "readHeaders", "", "readUpTo", "", "n", "readChunked", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Http {
    public static final Http INSTANCE = new Http();
    private static final int MAX_LINE = 16384;

    private Http() {
    }

    public final String readLine(InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        do {
            int b = input.read();
            if (b < 0) {
                if (buf.size() == 0) {
                    return null;
                }
                throw new IOException("unexpected end of stream in header");
            }
            if (b != 10) {
                buf.write(b);
            } else {
                byte[] byteArray = buf.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                String s = new String(byteArray, Charsets.ISO_8859_1);
                return StringsKt.removeSuffix(s, (CharSequence) StringUtils.CR);
            }
        } while (buf.size() <= 16384);
        throw new IOException("header line too long");
    }

    public final Map<String, String> readHeaders(InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        LinkedHashMap headers = new LinkedHashMap();
        while (true) {
            String line = readLine(input);
            if (line == null) {
                throw new IOException("unexpected end of stream in headers");
            }
            if (line.length() == 0) {
                return headers;
            }
            int colon = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (colon <= 0) {
                throw new IOException("bad header line: " + line);
            }
            String strSubstring = line.substring(0, colon);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = StringsKt.trim((CharSequence) strSubstring).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strSubstring2 = line.substring(colon + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            headers.put(lowerCase, StringsKt.trim((CharSequence) strSubstring2).toString());
        }
    }

    public final byte[] readUpTo(InputStream input, int n) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] out = new byte[n];
        int got = 0;
        while (got < n) {
            int r = input.read(out, got, n - got);
            if (r < 0) {
                break;
            }
            got += r;
        }
        if (got == n) {
            return out;
        }
        byte[] bArrCopyOf = Arrays.copyOf(out, got);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] readChunked(InputStream input) throws IOException {
        String strSubstringBefore$default;
        String string;
        Integer intOrNull;
        String line;
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        while (true) {
            String line2 = readLine(input);
            if (line2 == null || (strSubstringBefore$default = StringsKt.substringBefore$default(line2, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string, 16)) == null) {
                break;
            }
            int size = intOrNull.intValue();
            if (size == 0) {
                do {
                    line = readLine(input);
                } while (!(line == null || line.length() == 0));
                byte[] byteArray = out.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
            byte[] chunk = readUpTo(input, size);
            if (chunk.length < size) {
                throw new IOException("HTTP chunk truncated");
            }
            out.write(chunk);
            readLine(input);
        }
        throw new IOException("bad chunk size");
    }
}
