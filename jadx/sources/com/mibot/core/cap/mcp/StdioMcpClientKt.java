package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"parseStdioCommand", "", "", "line", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StdioMcpClientKt {
    public static final List<String> parseStdioCommand(String line) throws McpClientException {
        Intrinsics.checkNotNullParameter(line, "line");
        List out = new ArrayList();
        StringBuilder token = new StringBuilder();
        Character quote = null;
        boolean escaped = false;
        Ref.BooleanRef started = new Ref.BooleanRef();
        int length = line.length();
        for (int i = 0; i < length; i++) {
            char c = line.charAt(i);
            if (escaped) {
                token.append(c);
                started.element = true;
                escaped = false;
            } else if (c == '\\' && (quote == null || quote.charValue() != '\'')) {
                escaped = true;
                started.element = true;
            } else if (quote != null) {
                if (c == quote.charValue()) {
                    quote = null;
                } else {
                    token.append(c);
                }
                started.element = true;
            } else if (c == '\'' || c == '\"') {
                quote = Character.valueOf(c);
                started.element = true;
            } else if (CharsKt.isWhitespace(c)) {
                parseStdioCommand$flush(started, token, out);
            } else {
                token.append(c);
                started.element = true;
            }
        }
        if (escaped) {
            token.append('\\');
        }
        if (quote != null) {
            throw new McpClientException("unclosed quote in stdio command", null, 2, null);
        }
        parseStdioCommand$flush(started, token, out);
        return out;
    }

    private static final void parseStdioCommand$flush(Ref.BooleanRef started, StringBuilder token, List<String> list) {
        if (!started.element) {
            if (!(token.length() > 0)) {
                return;
            }
        }
        list.add(token.toString());
        StringsKt.clear(token);
        started.element = false;
    }
}
