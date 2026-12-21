package com.openminis.app.sandbox.offload;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: compiled from: OffloadArgs.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010\u0018J!\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010\u001bJ!\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012\"\u00020\u0004¢\u0006\u0002\u0010 R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/sandbox/offload/OffloadArgs;", "", "argv", "", "", "booleanFlags", "", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "positional", "getPositional", "()Ljava/util/List;", "flags", "values", "", "hasFlag", "", "names", "", "([Ljava/lang/String;)Z", "get", "([Ljava/lang/String;)Ljava/lang/String;", "getInt", "", "([Ljava/lang/String;)Ljava/lang/Integer;", "getLong", "", "([Ljava/lang/String;)Ljava/lang/Long;", "getDouble", "", "([Ljava/lang/String;)Ljava/lang/Double;", "getBool", "([Ljava/lang/String;)Ljava/lang/Boolean;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadArgs {
    public static final int $stable = 8;
    private final Set<String> flags;
    private final List<String> positional;
    private final Map<String, String> values;

    public OffloadArgs(List<String> argv, Set<String> booleanFlags) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(booleanFlags, "booleanFlags");
        Set effectiveBooleanFlags = SetsKt.plus((Set) booleanFlags, (Iterable) OffloadOutput.INSTANCE.getOUTPUT_FLAGS());
        List pos = new ArrayList();
        Set fs = new LinkedHashSet();
        Map vs = new LinkedHashMap();
        int i = 0;
        while (i < argv.size()) {
            String a = argv.get(i);
            if (StringsKt.startsWith$default(a, "--", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) a, '=', false, 2, (Object) null)) {
                int eq = StringsKt.indexOf$default((CharSequence) a, '=', 0, false, 6, (Object) null);
                String strSubstring = a.substring(2, eq);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = a.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                vs.put(strSubstring, strSubstring2);
            } else if (StringsKt.startsWith$default(a, "--", false, 2, (Object) null)) {
                String key = a.substring(2);
                Intrinsics.checkNotNullExpressionValue(key, "substring(...)");
                String next = (String) CollectionsKt.getOrNull(argv, i + 1);
                if (effectiveBooleanFlags.contains(key) || next == null || StringsKt.startsWith$default(next, "-", false, 2, (Object) null)) {
                    fs.add(key);
                } else {
                    vs.put(key, next);
                    i++;
                }
            } else if (!StringsKt.startsWith$default(a, "-", false, 2, (Object) null) || a.length() <= 1) {
                pos.add(a);
            } else {
                String strSubstring3 = a.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                fs.add(strSubstring3);
            }
            i++;
        }
        this.positional = pos;
        this.flags = fs;
        this.values = vs;
    }

    public /* synthetic */ OffloadArgs(List list, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? SetsKt.emptySet() : set);
    }

    public final List<String> getPositional() {
        return this.positional;
    }

    public final boolean hasFlag(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        for (String str : names) {
            if (this.flags.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public final String get(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        for (String it : names) {
            String str = this.values.get(it);
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    public final Integer getInt(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String str = get((String[]) Arrays.copyOf(names, names.length));
        if (str != null) {
            return StringsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Long getLong(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String str = get((String[]) Arrays.copyOf(names, names.length));
        if (str != null) {
            return StringsKt.toLongOrNull(str);
        }
        return null;
    }

    public final Double getDouble(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String str = get((String[]) Arrays.copyOf(names, names.length));
        if (str != null) {
            return StringsKt.toDoubleOrNull(str);
        }
        return null;
    }

    public final Boolean getBool(String... names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String str = get((String[]) Arrays.copyOf(names, names.length));
        if (str != null) {
            String it = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
            if (it != null) {
                return Boolean.valueOf(Intrinsics.areEqual(it, "true") || Intrinsics.areEqual(it, "1") || Intrinsics.areEqual(it, BooleanUtils.YES));
            }
        }
        return null;
    }
}
