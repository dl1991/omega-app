package com.openminis.app.provider;

import com.openminis.app.data.model.AgentToolDefinition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolJsonRepair.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\u0012\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/provider/ToolJsonRepair;", "", "<init>", "()V", "repair", "", "", "toolName", "args", "Lorg/json/JSONObject;", "rawTail", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "tryParseObject", "s", "levenshteinAtMostOne", "", "a", "b", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolJsonRepair {
    public static final int $stable = 0;
    public static final ToolJsonRepair INSTANCE = new ToolJsonRepair();

    private ToolJsonRepair() {
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    public final List<String> repair(String toolName, JSONObject args, String rawTail, List<AgentToolDefinition> tools) throws JSONException {
        Object element$iv;
        Object element$iv2;
        boolean z;
        Object raw;
        AgentToolDefinition it;
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tools, "tools");
        List<AgentToolDefinition> $this$firstOrNull$iv = tools;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AgentToolDefinition) element$iv;
        } while (!Intrinsics.areEqual(it.getName(), toolName));
        AgentToolDefinition toolDef = (AgentToolDefinition) element$iv;
        if (toolDef == null) {
            return CollectionsKt.emptyList();
        }
        List repairs = new ArrayList();
        if (args.length() == 0) {
            String str = rawTail;
            if (!(str == null || StringsKt.isBlank(str))) {
                String tail = StringsKt.trim((CharSequence) rawTail).toString();
                List<String> suffixes = CollectionsKt.listOf((Object[]) new String[]{"", "\"", "\"}", "\"]}", "}", "}}", "]}", "]}}", "]", "]]"});
                for (String suffix : suffixes) {
                    JSONObject parsed = tryParseObject(tail + suffix);
                    if (parsed != null) {
                        Iterator<String> itKeys = parsed.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        List<String> keys = SequencesKt.toList(SequencesKt.asSequence(itKeys));
                        for (String k : keys) {
                            args.put(k, parsed.opt(k));
                        }
                        repairs.add("truncation+" + (suffix.length() == 0 ? "noop" : suffix));
                        break;
                    }
                }
            }
        }
        for (String field : toolDef.getRequired()) {
            if (args.has(field) && (raw = args.opt(field)) != null && !(raw instanceof String) && raw != JSONObject.NULL) {
                String coerced = raw.toString();
                if (StringsKt.trim((CharSequence) coerced).toString().length() > 0) {
                    args.put(field, coerced);
                    repairs.add("type-coerce:" + field);
                }
            }
        }
        Set<String> setKeySet = toolDef.getParameters().keySet();
        for (String field2 : toolDef.getRequired()) {
            if (!args.has(field2)) {
                Iterator<String> itKeys2 = args.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                Iterable keys2 = SequencesKt.toList(SequencesKt.asSequence(itKeys2));
                Iterable $this$firstOrNull$iv2 = keys2;
                Iterator it3 = $this$firstOrNull$iv2.iterator();
                do {
                    if (!it3.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it3.next();
                    String key = (String) element$iv2;
                    if (setKeySet.contains(key)) {
                        z = false;
                    } else {
                        ToolJsonRepair toolJsonRepair = INSTANCE;
                        Intrinsics.checkNotNull(key);
                        if (toolJsonRepair.levenshteinAtMostOne(key, field2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                } while (!z);
                String candidate = (String) element$iv2;
                if (candidate != null) {
                    args.put(field2, args.opt(candidate));
                    args.remove(candidate);
                    repairs.add("fuzzy:" + candidate + "->" + field2);
                }
            }
        }
        return repairs;
    }

    private final JSONObject tryParseObject(String s) {
        try {
            return new JSONObject(s);
        } catch (Throwable th) {
            return null;
        }
    }

    private final boolean levenshteinAtMostOne(String a, String b) {
        int diff;
        String al = a.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(al, "toLowerCase(...)");
        String bl = b.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(bl, "toLowerCase(...)");
        if (Intrinsics.areEqual(al, bl) || (diff = al.length() - bl.length()) > 1 || diff < -1) {
            return false;
        }
        if (al.length() == bl.length()) {
            int mismatches = 0;
            int length = al.length();
            for (int i = 0; i < length; i++) {
                if (al.charAt(i) != bl.charAt(i) && (mismatches = mismatches + 1) > 1) {
                    return false;
                }
            }
            return mismatches == 1;
        }
        int mismatches2 = al.length();
        String longer = mismatches2 > bl.length() ? al : bl;
        String shorter = al.length() > bl.length() ? bl : al;
        int i2 = 0;
        int j = 0;
        boolean skipped = false;
        while (i2 < longer.length() && j < shorter.length()) {
            if (longer.charAt(i2) == shorter.charAt(j)) {
                i2++;
                j++;
            } else {
                if (skipped) {
                    return false;
                }
                i2++;
                skipped = true;
            }
        }
        return true;
    }
}
