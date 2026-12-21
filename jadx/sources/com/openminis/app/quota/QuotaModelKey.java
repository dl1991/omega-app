package com.openminis.app.quota;

import androidx.webkit.ProxyConfig;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/quota/QuotaModelKey;", "", "<init>", "()V", "normalize", "", "s", "matches", "", "pattern", "key", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaModelKey {
    public static final int $stable = 0;
    public static final QuotaModelKey INSTANCE = new QuotaModelKey();

    private QuotaModelKey() {
    }

    public final String normalize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String lowerCase = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.replace$default(StringsKt.replace$default(lowerCase, StringUtils.SPACE, "-", false, 4, (Object) null), "_", "-", false, 4, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    public final boolean matches(String pattern, String key) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(key, "key");
        String p = normalize(pattern);
        String k = normalize(key);
        int i = 1;
        boolean z = false;
        List<String> parts = StringsKt.split$default((CharSequence) p, new String[]{ProxyConfig.MATCH_ALL_SCHEMES}, false, 0, 6, (Object) null);
        if (parts.size() <= 1) {
            return Intrinsics.areEqual(p, k);
        }
        String rest = k;
        int i2 = 0;
        for (String part : parts) {
            int i3 = i2;
            i2 += i;
            if ((part.length() == 0 ? i : z) != 0) {
                i = 1;
            } else if (i3 == 0) {
                if (!StringsKt.startsWith$default(rest, part, z, 2, (Object) null)) {
                    return z;
                }
                String strSubstring = rest.substring(part.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                rest = strSubstring;
            } else {
                if (i3 == parts.size() - 1) {
                    return StringsKt.endsWith$default(rest, part, false, 2, (Object) null);
                }
                int idx = StringsKt.indexOf$default((CharSequence) rest, part, 0, false, 6, (Object) null);
                if (idx < 0) {
                    return false;
                }
                String strSubstring2 = rest.substring(part.length() + idx);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                rest = strSubstring2;
                z = false;
                i = 1;
            }
        }
        return true;
    }
}
