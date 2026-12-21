package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0015\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/PairingCode;", "", "<init>", "()V", "LENGTH", "", "DASHES", "", "normalize", "input", "port", "(Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCode {
    private static final String DASHES = "-－‐‑–—";
    public static final PairingCode INSTANCE = new PairingCode();
    public static final int LENGTH = 6;

    private PairingCode() {
    }

    public final String normalize(String input) {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        String $this$filterNotTo$iv$iv = input;
        Appendable destination$iv$iv = new StringBuilder();
        boolean z2 = false;
        int i = 0;
        while (true) {
            boolean z3 = true;
            if (i >= $this$filterNotTo$iv$iv.length()) {
                break;
            }
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv) && !StringsKt.contains$default((CharSequence) DASHES, element$iv$iv, false, 2, (Object) null)) {
                z3 = false;
            }
            if (!z3) {
                destination$iv$iv.append(element$iv$iv);
            }
            i++;
        }
        CharSequence $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        CharSequence $this$map$iv = $this$filterNot$iv;
        Collection destination$iv$iv2 = new ArrayList($this$map$iv.length());
        for (int i2 = 0; i2 < $this$map$iv.length(); i2++) {
            char item$iv$iv = $this$map$iv.charAt(i2);
            char c = item$iv$iv;
            if (65296 <= c && c < 65306) {
                c = (char) ((c - 65296) + 48);
            }
            destination$iv$iv2.add(Character.valueOf(c));
        }
        String digits = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, null, 62, null);
        if (digits.length() == 6) {
            String $this$all$iv = digits;
            int i3 = 0;
            while (true) {
                if (i3 >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i3);
                if ((('0' > element$iv || element$iv >= ':') ? (char) 0 : (char) 1) == 0) {
                    z = false;
                    break;
                }
                i3++;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            return digits;
        }
        return null;
    }

    public final Integer port(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) input).toString());
        if (intOrNull != null) {
            int it = intOrNull.intValue();
            boolean z = false;
            if (1 <= it && it < 65536) {
                z = true;
            }
            if (z) {
                return intOrNull;
            }
        }
        return null;
    }
}
