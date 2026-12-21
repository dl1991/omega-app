package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LegacyNames.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000f\u001a\u00020\u0006J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006J&\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u001bJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lcom/mibot/core/tool/LegacyNames;", "", "index", "Lcom/mibot/core/tool/ToolIndex;", "formerPrefix", "", "", "renamed", "retired", "moved", "", "<init>", "(Lcom/mibot/core/tool/ToolIndex;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "table", "replacements", "old", "args", "Lkotlinx/serialization/json/JsonObject;", "text", "key", "retiredAs", "names", "", "getNames", "()Ljava/util/Set;", "resolve", "accept", "Lkotlin/Function1;", "", "rewrite", "retiredIn", "renamedIn", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyNames {
    private static final Companion Companion = new Companion(null);
    private static final Regex TICKED = new Regex("`([a-z][a-z0-9_]*)`");
    private static final Regex WORD = new Regex("(?<![A-Za-z0-9_`])[a-z][a-z0-9]*(?:_[a-z0-9]+)+(?![A-Za-z0-9_`])");
    private final ToolIndex index;
    private final Map<String, String> retired;
    private final Map<String, List<String>> table;

    /* JADX WARN: Code duplicated, block: B:103:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0191 A[LOOP:2: B:29:0x012c->B:47:0x0191, LOOP_END] */
    public LegacyNames(ToolIndex index, Map<String, String> map, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved) {
        Object answer$iv;
        String cap;
        String prefix;
        List infos;
        Iterator it;
        boolean z;
        Object answer$iv2;
        Map<String, String> formerPrefix = map;
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        this.index = index;
        this.retired = retired;
        Iterable $this$mapNotNull$iv = this.index.getNames();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ToolInfo toolInfo = this.index.get((String) element$iv$iv$iv);
            if (toolInfo != null) {
                destination$iv$iv.add(toolInfo);
            }
        }
        List infos2 = (List) destination$iv$iv;
        Map out = new LinkedHashMap();
        Iterator it2 = infos2.iterator();
        while (it2.hasNext()) {
            ToolInfo t = (ToolInfo) it2.next();
            boolean z2 = false;
            if (!SetsKt.setOf((Object[]) new Verb[]{Verb.Query, Verb.Collect, Verb.PhoneRun, Verb.PhoneFind, Verb.PhoneExtract, Verb.PhoneDialog, Verb.PhoneEvent, Verb.PhoneGesture, Verb.PhoneCommand}).contains(t.getVerb()) && (cap = t.getCapability()) != null && (prefix = formerPrefix.get(cap)) != null) {
                if (StringsKt.startsWith$default(t.getName(), cap + "_", false, 2, (Object) null)) {
                    String rest = StringsKt.removePrefix(t.getName(), (CharSequence) (cap + "_"));
                    Iterable $this$any$iv = infos2;
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        infos = infos2;
                        it = it2;
                    } else {
                        Iterator it3 = $this$any$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                infos = infos2;
                                it = it2;
                                z2 = false;
                                break;
                            }
                            Object element$iv = it3.next();
                            ToolInfo o = (ToolInfo) element$iv;
                            if (o != t) {
                                infos = infos2;
                                if (!Intrinsics.areEqual(o.getCapability(), cap) && formerPrefix.containsKey(o.getCapability()) && o.getVerb() == t.getVerb()) {
                                    it = it2;
                                    z = Intrinsics.areEqual(o.getName(), new StringBuilder().append(o.getCapability()).append("_").append(rest).toString());
                                    if (z) {
                                        z2 = true;
                                        break;
                                    } else {
                                        formerPrefix = map;
                                        infos2 = infos;
                                        it2 = it;
                                    }
                                } else {
                                    it = it2;
                                }
                            } else {
                                infos = infos2;
                                it = it2;
                            }
                            if (z) {
                                z2 = true;
                                break;
                            } else {
                                formerPrefix = map;
                                infos2 = infos;
                                it2 = it;
                            }
                        }
                    }
                    boolean shared = z2;
                    String old = renamed.get(t.getName());
                    old = old == null ? shared ? rest : prefix + rest : old;
                    if (!Intrinsics.areEqual(old, t.getName()) && !this.index.getNames().contains(old)) {
                        Map $this$getOrPut$iv = out;
                        Object value$iv = $this$getOrPut$iv.get(old);
                        if (value$iv == null) {
                            answer$iv2 = new ArrayList();
                            $this$getOrPut$iv.put(old, answer$iv2);
                        } else {
                            answer$iv2 = value$iv;
                        }
                        ((Collection) answer$iv2).add(t.getName());
                    }
                    formerPrefix = map;
                    infos2 = infos;
                    it2 = it;
                } else {
                    formerPrefix = map;
                }
            }
        }
        for (Map.Entry<String, ? extends List<String>> entry : moved.entrySet()) {
            String old2 = entry.getKey();
            Iterable $this$filter$iv = (List) entry.getValue();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (this.index.getNames().contains((String) element$iv$iv)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            List it4 = (List) destination$iv$iv2;
            it4 = it4.isEmpty() ? null : it4;
            if (it4 != null) {
                List it5 = it4;
                Map $this$getOrPut$iv2 = out;
                Object value$iv2 = $this$getOrPut$iv2.get(old2);
                if (value$iv2 == null) {
                    answer$iv = new ArrayList();
                    $this$getOrPut$iv2.put(old2, answer$iv);
                } else {
                    answer$iv = value$iv2;
                }
                CollectionsKt.addAll((Collection) answer$iv, it5);
            }
        }
        this.table = out;
    }

    public /* synthetic */ LegacyNames(ToolIndex toolIndex, Map map, Map map2, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolIndex, map, (i & 4) != 0 ? MapsKt.emptyMap() : map2, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? MapsKt.emptyMap() : map4);
    }

    public final List<String> replacements(String old) {
        Intrinsics.checkNotNullParameter(old, "old");
        List<String> list = this.table.get(old);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r4.equals(com.mibot.core.knowledge.GuideCatalogKt.PERSONAL_KIND) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r4.equals(com.mibot.core.knowledge.KnowledgeIndex.SKILL) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r5 = kotlin.collections.SetsKt.setOf((java.lang.Object[]) new com.mibot.core.tool.Verb[]{com.mibot.core.tool.Verb.SkillSearch, com.mibot.core.tool.Verb.SkillRead});
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r4.equals(com.mibot.core.knowledge.KnowledgeIndex.SITE) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r4.equals(com.mibot.core.knowledge.KnowledgeIndex.APP) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        r5 = kotlin.collections.SetsKt.setOf((java.lang.Object[]) new com.mibot.core.tool.Verb[]{com.mibot.core.tool.Verb.KnowledgeSearch, com.mibot.core.tool.Verb.KnowledgeRead});
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        r6 = r2;
        r8 = new java.util.ArrayList();
        r11 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        if (r11.hasNext() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009e, code lost:
    
        r12 = r11.next();
        r13 = (java.lang.String) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (kotlin.collections.CollectionsKt.contains(r5, r16.index.verb(r13)) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        r8.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        r1 = (java.util.List) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        if (r1.isEmpty() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        return r1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> replacements(String old, JsonObject args) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(args, "args");
        List<String> listReplacements = replacements(old);
        if (listReplacements.size() < 2) {
            return listReplacements;
        }
        String kind = text(args, "kind");
        if (kind == null) {
            String strText = text(args, HintConstants.AUTOFILL_HINT_NAME);
            kind = strText != null ? StringsKt.substringBefore(strText, AbstractJsonLexerKt.COLON, "") : null;
        }
        if (kind != null) {
            switch (kind.hashCode()) {
                case 96801:
                    break;
                case 3530567:
                    break;
                case 109496913:
                    break;
                case 443164224:
                    break;
            }
        }
        return listReplacements;
    }

    private final String text(JsonObject $this$text, String key) {
        Object obj = $this$text.get((Object) key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    public final String retiredAs(String old) {
        Intrinsics.checkNotNullParameter(old, "old");
        return this.retired.get(old);
    }

    public final Set<String> getNames() {
        return this.table.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String resolve$default(LegacyNames legacyNames, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mibot.core.tool.LegacyNames$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(LegacyNames.resolve$lambda$10((String) obj2));
                }
            };
        }
        return legacyNames.resolve(str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolve$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public final String resolve(String old, Function1<? super String, Boolean> accept) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Iterable $this$firstOrNull$iv = replacements(old);
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            if (accept.invoke(element$iv).booleanValue()) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    public final String rewrite(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return renamedIn(retiredIn(text));
    }

    private final String retiredIn(String text) {
        String out = text;
        for (Map.Entry<String, String> entry : this.retired.entrySet()) {
            String old = entry.getKey();
            final String instead = entry.getValue();
            String name = Regex.INSTANCE.escape(old);
            out = new Regex("(?<=[\\u4e00-\\u9fff])\\s*" + name + "(?![A-Za-z0-9_])|(?<![A-Za-z0-9_])" + name + "\\s*(?=[\\u4e00-\\u9fff])").replace(new Regex("(?:(?i:call)\\s+|调用\\s*)(?<![A-Za-z0-9_])" + name + "(?![A-Za-z0-9_])").replace(new Regex("(?:(?i:call)\\s+|调用\\s*)?`" + name + "`").replace(out, instead), instead), new Function1() { // from class: com.mibot.core.tool.LegacyNames$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNames.retiredIn$lambda$11(instead, (MatchResult) obj);
                }
            });
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence retiredIn$lambda$11(String $instead, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringUtils.SPACE + $instead + StringUtils.SPACE;
    }

    private final String renamedIn(String text) {
        if (this.table.isEmpty()) {
            return text;
        }
        String ticked = TICKED.replace(text, new Function1() { // from class: com.mibot.core.tool.LegacyNames$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$lambda$15(this.f$0, (MatchResult) obj);
            }
        });
        return WORD.replace(ticked, new Function1() { // from class: com.mibot.core.tool.LegacyNames$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$lambda$18(this.f$0, (MatchResult) obj);
            }
        });
    }

    private static final String renamedIn$joined$t(boolean $tick, String s) {
        return $tick ? "`" + s + "`" : s;
    }

    private static final String renamedIn$joined(List<String> list, final boolean tick) {
        return CollectionsKt.joinToString$default(list, " / ", null, null, 0, null, new Function1() { // from class: com.mibot.core.tool.LegacyNames$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$joined$lambda$12(tick, (String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$joined$lambda$12(boolean $tick, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return renamedIn$joined$t($tick, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$lambda$15(LegacyNames this$0, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        List<String> listReplacements = this$0.replacements(m.getGroupValues().get(1));
        if (listReplacements.isEmpty()) {
            listReplacements = null;
        }
        if (listReplacements == null || (value = renamedIn$joined(listReplacements, true)) == null) {
            value = m.getValue();
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$lambda$18(LegacyNames this$0, MatchResult m) {
        String strRenamedIn$joined;
        Intrinsics.checkNotNullParameter(m, "m");
        String w = m.getValue();
        if (!StringsKt.contains$default((CharSequence) w, '_', false, 2, (Object) null)) {
            return w;
        }
        List<String> listReplacements = this$0.replacements(w);
        List<String> list = listReplacements.isEmpty() ? null : listReplacements;
        if (list == null || (strRenamedIn$joined = renamedIn$joined(list, false)) == null) {
            strRenamedIn$joined = w;
        }
        return strRenamedIn$joined;
    }

    /* JADX INFO: compiled from: LegacyNames.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/mibot/core/tool/LegacyNames$Companion;", "", "<init>", "()V", "TICKED", "Lkotlin/text/Regex;", "getTICKED", "()Lkotlin/text/Regex;", "WORD", "getWORD", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getTICKED() {
            return LegacyNames.TICKED;
        }

        public final Regex getWORD() {
            return LegacyNames.WORD;
        }
    }
}
