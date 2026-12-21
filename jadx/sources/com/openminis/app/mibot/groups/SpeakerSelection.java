package com.openminis.app.mibot.groups;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0013J$\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/groups/SpeakerSelection;", "", "<init>", "()V", "AT", "", "mentions", "", "", "text", "members", "Lcom/openminis/app/mibot/groups/GroupBot;", "isNameChar", "", "c", "", "roundRobin", "lastSpeakerId", "count", "", "parseRanking", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeakerSelection {
    public static final SpeakerSelection INSTANCE = new SpeakerSelection();
    private static final char[] AT = {'@', 65312};
    public static final int $stable = 8;

    private SpeakerSelection() {
    }

    public final List<String> mentions(String text, List<GroupBot> members) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(members, "members");
        LinkedHashSet out = new LinkedHashSet();
        int i = StringsKt.indexOfAny$default((CharSequence) text, AT, 0, false, 6, (Object) null);
        while (i >= 0) {
            GroupBot best = null;
            int bestLen = 0;
            for (GroupBot m : members) {
                GroupBot best2 = best;
                int bestLen2 = bestLen;
                for (String n : CollectionsKt.plus((Collection) CollectionsKt.listOf(m.getName()), (Iterable) m.getAliases())) {
                    if (!StringsKt.isBlank(n) && n.length() > bestLen2 && StringsKt.regionMatches(text, i + 1, n, 0, n.length(), true)) {
                        int end = i + 1 + n.length();
                        boolean boundary = (end < text.length() && isNameChar(text.charAt(end)) && isNameChar(StringsKt.last(n))) ? false : true;
                        if (boundary) {
                            best2 = m;
                            bestLen2 = n.length();
                        }
                    }
                }
                best = best2;
                bestLen = bestLen2;
            }
            if (best != null) {
                GroupBot it = best;
                out.add(it.getId());
            }
            i = StringsKt.indexOfAny$default((CharSequence) text, AT, i + 1, false, 4, (Object) null);
        }
        return CollectionsKt.toList(out);
    }

    private final boolean isNameChar(char c) {
        return Character.isLetterOrDigit(c) || c == '_' || c == '-';
    }

    public final List<String> roundRobin(List<GroupBot> members, String lastSpeakerId, int count) {
        Intrinsics.checkNotNullParameter(members, "members");
        if (members.isEmpty() || count <= 0) {
            return CollectionsKt.emptyList();
        }
        int index$iv = 0;
        Iterator<GroupBot> it = members.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                GroupBot it2 = (GroupBot) item$iv;
                if (Intrinsics.areEqual(it2.getId(), lastSpeakerId)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int size = members.size();
        int i = (index$iv + 1) % size;
        int start = i + (size & (((i ^ size) & ((-i) | i)) >> 31));
        Iterable $this$map$iv = RangesKt.until(0, Math.min(count, members.size()));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it3 = $this$map$iv.iterator();
        while (it3.hasNext()) {
            int item$iv$iv = ((IntIterator) it3).nextInt();
            destination$iv$iv.add(members.get((start + item$iv$iv) % members.size()).getId());
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cb A[EDGE_INSN: B:103:0x01cb->B:77:0x01cb BREAK  A[LOOP:2: B:49:0x0153->B:75:0x01c1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1 A[LOOP:2: B:49:0x0153->B:75:0x01c1, LOOP_END] */
    public final List<String> parseRanking(String raw, List<GroupBot> members) {
        JsonArray arr;
        List listSplit$default;
        JsonArray arr2;
        boolean z;
        Object element$iv;
        boolean z2;
        boolean z3;
        int s;
        int e;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(members, "members");
        String body = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) body, AbstractJsonLexerKt.BEGIN_LIST, 0, false, 6, (Object) null));
        int it = numValueOf.intValue();
        boolean z4 = true;
        int it2 = it >= 0 ? 1 : 0;
        if (it2 == 0) {
            numValueOf = null;
        }
        if (numValueOf == null || (e = StringsKt.lastIndexOf$default((CharSequence) body, AbstractJsonLexerKt.END_LIST, 0, false, 6, (Object) null)) <= (s = numValueOf.intValue())) {
            arr = null;
        } else {
            SpeakerSelection speakerSelection = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json.Companion companion2 = Json.INSTANCE;
                String strSubstring = body.substring(s, e + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(JsonElementKt.getJsonArray(companion2.parseToJsonElement(strSubstring)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            arr = (JsonArray) objM13175constructorimpl;
        }
        if (arr != null) {
            JsonArray $this$mapNotNull$iv = arr;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement it3 = (JsonElement) element$iv$iv$iv;
                JsonPrimitive jsonPrimitive = it3 instanceof JsonPrimitive ? (JsonPrimitive) it3 : null;
                String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                if (content != null) {
                    destination$iv$iv.add(content);
                }
            }
            listSplit$default = (List) destination$iv$iv;
        } else {
            listSplit$default = StringsKt.split$default((CharSequence) body, new char[]{AbstractJsonLexerKt.COMMA, '\n', 12289, 65292}, false, 0, 6, (Object) null);
        }
        List<String> names = listSplit$default;
        LinkedHashSet ids = new LinkedHashSet();
        for (String n : names) {
            String key = StringsKt.trim((CharSequence) StringsKt.trim(StringsKt.trim((CharSequence) n).toString(), '\"', '\'', '@', 65312, Soundex.SILENT_MARKER, '*', ' ')).toString();
            if (!(key.length() == 0 ? z4 : false)) {
                List<GroupBot> $this$firstOrNull$iv = members;
                Iterator it4 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        arr2 = arr;
                        z = z4;
                        element$iv = null;
                        break;
                    }
                    element$iv = it4.next();
                    GroupBot m = (GroupBot) element$iv;
                    arr2 = arr;
                    if (StringsKt.equals(m.getName(), key, z4)) {
                        z = z4;
                    } else {
                        Iterable $this$any$iv = m.getAliases();
                        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                            z3 = false;
                            z = true;
                        } else {
                            Iterator it5 = $this$any$iv.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    z = true;
                                    z3 = false;
                                    break;
                                }
                                Object element$iv2 = it5.next();
                                Iterable $this$any$iv2 = $this$any$iv;
                                String it6 = (String) element$iv2;
                                z = true;
                                if (StringsKt.equals(it6, key, true)) {
                                    z3 = true;
                                    break;
                                }
                                $this$any$iv = $this$any$iv2;
                            }
                        }
                        if (!z3 && !Intrinsics.areEqual(m.getId(), key)) {
                            z2 = false;
                        }
                        if (z2) {
                            break;
                        }
                        z4 = z;
                        arr = arr2;
                    }
                    z2 = z;
                    if (z2) {
                        break;
                        break;
                    }
                    z4 = z;
                    arr = arr2;
                }
                GroupBot it7 = (GroupBot) element$iv;
                if (it7 != null) {
                    ids.add(it7.getId());
                    z4 = z;
                    arr = arr2;
                } else {
                    z4 = z;
                    arr = arr2;
                }
            }
        }
        List<String> list = CollectionsKt.toList(ids);
        if (list.isEmpty()) {
            list = null;
        }
        return list;
    }
}
