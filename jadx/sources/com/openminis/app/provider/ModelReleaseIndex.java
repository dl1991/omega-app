package com.openminis.app.provider;

import com.openminis.app.logging.AppLogger;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelReleaseIndex.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J%\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0017\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/provider/ModelReleaseIndex;", "", "<init>", "()V", "TAG", "", "comparator", "Ljava/util/Comparator;", "Lcom/openminis/app/provider/ModelReleaseIndex$Rank;", "Lkotlin/Comparator;", "getComparator", "()Ljava/util/Comparator;", "byFullId", "", "Lcom/openminis/app/provider/ModelReleaseIndex$Entry;", "byTail", "built", "", "ensureIndex", "", "warmUp", "invalidate", "rank", "modelId", "displayName", "contextWindow", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/openminis/app/provider/ModelReleaseIndex$Rank;", "resolve", "raw", "clean", "stripVendorDotPrefix", "s", "stripDateSuffix", "parseReleaseDay", "(Ljava/lang/String;)Ljava/lang/Integer;", "Rank", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelReleaseIndex {
    private static final String TAG = "ModelReleaseIndex";
    private static boolean built;
    public static final ModelReleaseIndex INSTANCE = new ModelReleaseIndex();
    private static final Comparator<Rank> comparator = new Comparator() { // from class: com.openminis.app.provider.ModelReleaseIndex$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ModelReleaseIndex.comparator$lambda$0((ModelReleaseIndex.Rank) obj, (ModelReleaseIndex.Rank) obj2);
        }
    };
    private static Map<String, Entry> byFullId = MapsKt.emptyMap();
    private static Map<String, Entry> byTail = MapsKt.emptyMap();
    public static final int $stable = 8;

    private ModelReleaseIndex() {
    }

    /* JADX INFO: compiled from: ModelReleaseIndex.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J8\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/provider/ModelReleaseIndex$Rank;", "", "releaseDay", "", "outputCostPerMTok", "", "contextWindow", "displayName", "", "<init>", "(Ljava/lang/Integer;DILjava/lang/String;)V", "getReleaseDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOutputCostPerMTok", "()D", "getContextWindow", "()I", "getDisplayName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;DILjava/lang/String;)Lcom/openminis/app/provider/ModelReleaseIndex$Rank;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rank {
        public static final int $stable = 0;
        private final int contextWindow;
        private final String displayName;
        private final double outputCostPerMTok;
        private final Integer releaseDay;

        public static /* synthetic */ Rank copy$default(Rank rank, Integer num, double d, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = rank.releaseDay;
            }
            if ((i2 & 2) != 0) {
                d = rank.outputCostPerMTok;
            }
            double d2 = d;
            if ((i2 & 4) != 0) {
                i = rank.contextWindow;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                str = rank.displayName;
            }
            return rank.copy(num, d2, i3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getReleaseDay() {
            return this.releaseDay;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getOutputCostPerMTok() {
            return this.outputCostPerMTok;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getContextWindow() {
            return this.contextWindow;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        public final Rank copy(Integer releaseDay, double outputCostPerMTok, int contextWindow, String displayName) {
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            return new Rank(releaseDay, outputCostPerMTok, contextWindow, displayName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rank)) {
                return false;
            }
            Rank rank = (Rank) other;
            return Intrinsics.areEqual(this.releaseDay, rank.releaseDay) && Double.compare(this.outputCostPerMTok, rank.outputCostPerMTok) == 0 && this.contextWindow == rank.contextWindow && Intrinsics.areEqual(this.displayName, rank.displayName);
        }

        public int hashCode() {
            return ((((((this.releaseDay == null ? 0 : this.releaseDay.hashCode()) * 31) + Double.hashCode(this.outputCostPerMTok)) * 31) + Integer.hashCode(this.contextWindow)) * 31) + this.displayName.hashCode();
        }

        public String toString() {
            return "Rank(releaseDay=" + this.releaseDay + ", outputCostPerMTok=" + this.outputCostPerMTok + ", contextWindow=" + this.contextWindow + ", displayName=" + this.displayName + ")";
        }

        public Rank(Integer releaseDay, double outputCostPerMTok, int contextWindow, String displayName) {
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.releaseDay = releaseDay;
            this.outputCostPerMTok = outputCostPerMTok;
            this.contextWindow = contextWindow;
            this.displayName = displayName;
        }

        public final Integer getReleaseDay() {
            return this.releaseDay;
        }

        public final double getOutputCostPerMTok() {
            return this.outputCostPerMTok;
        }

        public final int getContextWindow() {
            return this.contextWindow;
        }

        public final String getDisplayName() {
            return this.displayName;
        }
    }

    public final Comparator<Rank> getComparator() {
        return comparator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int comparator$lambda$0(Rank a, Rank b) {
        Integer ad = a.getReleaseDay();
        Integer bd = b.getReleaseDay();
        if (Intrinsics.areEqual(ad, bd)) {
            if (!(a.getOutputCostPerMTok() == b.getOutputCostPerMTok())) {
                return Double.compare(b.getOutputCostPerMTok(), a.getOutputCostPerMTok());
            }
            if (a.getContextWindow() != b.getContextWindow()) {
                return Intrinsics.compare(b.getContextWindow(), a.getContextWindow());
            }
            return StringsKt.compareTo(a.getDisplayName(), b.getDisplayName(), true);
        }
        if (ad == null) {
            return 1;
        }
        if (bd == null) {
            return -1;
        }
        return Intrinsics.compare(bd.intValue(), ad.intValue());
    }

    /* JADX INFO: compiled from: ModelReleaseIndex.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/ModelReleaseIndex$Entry;", "", "day", "", "outputCost", "", "context", "<init>", "(ILjava/lang/Double;Ljava/lang/Integer;)V", "getDay", "()I", "getOutputCost", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getContext", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final Integer context;
        private final int day;
        private final Double outputCost;

        public Entry(int day, Double outputCost, Integer context) {
            this.day = day;
            this.outputCost = outputCost;
            this.context = context;
        }

        public final Integer getContext() {
            return this.context;
        }

        public final int getDay() {
            return this.day;
        }

        public final Double getOutputCost() {
            return this.outputCost;
        }
    }

    private final synchronized void ensureIndex() {
        if (built) {
            return;
        }
        HashMap full = new HashMap();
        HashMap tail = new HashMap();
        for (ModelsDevApi.ProviderEntry provider : ModelsDevApi.INSTANCE.registrySnapshot().values()) {
            for (Map.Entry<String, ModelsDevApi.ModelDevEntry> entry : provider.getModels().entrySet()) {
                String rawId = entry.getKey();
                ModelsDevApi.ModelDevEntry m = entry.getValue();
                Integer releaseDay = parseReleaseDay(m.getReleaseDate());
                if (releaseDay != null) {
                    int day = releaseDay.intValue();
                    Entry e = new Entry(day, m.getOutputCost(), m.getContextWindow());
                    String id = rawId.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
                    Entry it = (Entry) full.get(id);
                    if (it == null) {
                        ModelReleaseIndex modelReleaseIndex = this;
                        full.put(id, e);
                    } else if (it.getDay() < day) {
                        full.put(id, e);
                    }
                    String t = StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                    Entry it2 = (Entry) tail.get(t);
                    if (it2 == null) {
                        ModelReleaseIndex modelReleaseIndex2 = this;
                        tail.put(t, e);
                    } else if (it2.getDay() < day) {
                        tail.put(t, e);
                    }
                }
            }
        }
        byFullId = full;
        byTail = tail;
        built = true;
        AppLogger.INSTANCE.info(TAG, "release index built: full=" + full.size() + " tail=" + tail.size());
    }

    public final void warmUp() {
        ensureIndex();
    }

    public final synchronized void invalidate() {
        built = false;
        byFullId = MapsKt.emptyMap();
        byTail = MapsKt.emptyMap();
    }

    public final Rank rank(String modelId, String displayName, Integer contextWindow) {
        int iIntValue;
        Double outputCost;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        ensureIndex();
        Entry hit = resolve(modelId);
        Integer numValueOf = hit != null ? Integer.valueOf(hit.getDay()) : null;
        double dDoubleValue = (hit == null || (outputCost = hit.getOutputCost()) == null) ? 0.0d : outputCost.doubleValue();
        if (contextWindow != null) {
            iIntValue = contextWindow.intValue();
        } else {
            Integer context = hit != null ? hit.getContext() : null;
            iIntValue = context != null ? context.intValue() : 0;
        }
        return new Rank(numValueOf, dDoubleValue, iIntValue, displayName);
    }

    private final Entry resolve(String raw) {
        Entry it;
        String cleaned = clean(raw);
        Entry it2 = byFullId.get(cleaned);
        if (it2 != null) {
            return it2;
        }
        String tail = stripVendorDotPrefix(StringsKt.substringAfterLast$default(cleaned, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null));
        Entry it3 = byTail.get(tail);
        if (it3 != null) {
            return it3;
        }
        String undated = stripDateSuffix(tail);
        if (!Intrinsics.areEqual(undated, tail) && (it = byTail.get(undated)) != null) {
            return it;
        }
        List parts = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) undated, new char[]{Soundex.SILENT_MARKER}, false, 0, 6, (Object) null));
        while (parts.size() > 1) {
            parts.remove(parts.size() - 1);
            Entry it4 = byTail.get(CollectionsKt.joinToString$default(parts, "-", null, null, 0, null, null, 62, null));
            if (it4 != null) {
                return it4;
            }
        }
        return null;
    }

    private final String clean(String raw) {
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String s = StringsKt.substringBefore$default(StringsKt.substringBefore$default(lowerCase, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), '@', (String) null, 2, (Object) null);
        for (String region : CollectionsKt.listOf((Object[]) new String[]{"us.", "eu.", "apac.", "global."})) {
            if (StringsKt.startsWith$default(s, region, false, 2, (Object) null)) {
                return StringsKt.removePrefix(s, (CharSequence) region);
            }
        }
        return s;
    }

    private final String stripVendorDotPrefix(String s) {
        int dot = StringsKt.indexOf$default((CharSequence) s, '.', 0, false, 6, (Object) null);
        if (dot <= 0) {
            return s;
        }
        boolean z = false;
        CharSequence head = s.substring(0, dot);
        Intrinsics.checkNotNullExpressionValue(head, "substring(...)");
        CharSequence $this$all$iv = head;
        int i = 0;
        while (true) {
            if (i < $this$all$iv.length()) {
                char element$iv = $this$all$iv.charAt(i);
                if (!Character.isLetter(element$iv)) {
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (!z) {
            return s;
        }
        String strSubstring = s.substring(dot + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final String stripDateSuffix(String s) {
        if (s.length() <= 9) {
            return s;
        }
        String tail = StringsKt.takeLast(s, 9);
        if (tail.charAt(0) != '-') {
            return s;
        }
        boolean z = true;
        String digits = StringsKt.drop(tail, 1);
        if (digits.length() == 8) {
            String $this$all$iv = digits;
            for (int i = 0; i < $this$all$iv.length(); i++) {
                char element$iv = $this$all$iv.charAt(i);
                if (!Character.isDigit(element$iv)) {
                    z = false;
                    break;
                }
            }
            if (z && StringsKt.startsWith$default(digits, "20", false, 2, (Object) null)) {
                return StringsKt.dropLast(s, 9);
            }
        }
        return s;
    }

    public final Integer parseReleaseDay(String raw) {
        Integer intOrNull;
        int iIntValue;
        String s = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (s == null) {
            s = "";
        }
        boolean z = false;
        if (s.length() == 0) {
            return null;
        }
        List parts = StringsKt.split$default((CharSequence) s, new char[]{Soundex.SILENT_MARKER}, false, 0, 6, (Object) null);
        if (parts.size() != 2 && parts.size() != 3) {
            return null;
        }
        Object obj = parts.get(0);
        if (!(((String) obj).length() == 4)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return null;
        }
        int year = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) parts.get(1));
        if (intOrNull2 != null) {
            int it = intOrNull2.intValue();
            if (((1 > it || it >= 13) ? 0 : 1) == 0) {
                intOrNull2 = null;
            }
            if (intOrNull2 != null) {
                int month = intOrNull2.intValue();
                if (parts.size() == 3) {
                    Integer intOrNull3 = StringsKt.toIntOrNull((String) parts.get(2));
                    if (intOrNull3 != null) {
                        int it2 = intOrNull3.intValue();
                        if (1 <= it2 && it2 < 32) {
                            z = true;
                        }
                        if (!z) {
                            intOrNull3 = null;
                        }
                        iIntValue = intOrNull3 != null ? intOrNull3.intValue() : 1;
                    }
                    return null;
                }
                int day = iIntValue;
                return Integer.valueOf((year * 10000) + (month * 100) + day);
            }
        }
        return null;
    }
}
