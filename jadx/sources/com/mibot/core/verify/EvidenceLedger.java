package com.mibot.core.verify;

import androidx.webkit.ProxyConfig;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.record.Redactor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: EvidenceLedger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 12\u00020\u0001:\u00011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u000bJ\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020\u0000J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u0003J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bJ\u0012\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u00100\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00062"}, d2 = {"Lcom/mibot/core/verify/EvidenceLedger;", "", "capChars", "", "<init>", "(I)V", "entries", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/core/observation/Observation;", "typed", "", "", "total", "seq", "afterTakeover", "", "all", "", "getAll", "()Ljava/util/List;", "isEmpty", "()Z", "add", "o", "step", "atMs", "", "restore", "insert", "stored", "has", "kind", "Lcom/mibot/core/observation/ObsKind;", "text", "noteTyped", "", "noteTakeover", "copy", "forAnswer", "goal", "answer", "lastId", "getLastId", "()I", "readSince", "id", "supporting", "withoutEcho", "e", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvidenceLedger {
    public static final int EXCERPT_CHARS = 6000;
    public static final int EXCERPT_CONTEXT = 2;
    public static final int HEAD_CHARS = 600;
    public static final int MIN_EXCERPT = 300;
    public static final int OUTPUT_CHARS = 4000;
    public static final int READ_CHARS = 6000;
    public static final int RECENT = 1;
    public static final int STORE_CHARS = 400000;
    private boolean afterTakeover;
    private final int capChars;
    private final ArrayDeque<Observation> entries;
    private int seq;
    private int total;
    private final Set<String> typed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex WS = new Regex("\\s+");
    private static final Regex PLACE_SPLIT = new Regex("[^\\p{L}\\p{N}]+");
    private static final Set<String> PLACE_NOISE = SetsKt.setOf((Object[]) new String[]{"com", "cn", "net", "org", "www", ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, SystemPickers.SYSTEM_PACKAGE, KnowledgeIndex.APP, "html", "m"});

    public EvidenceLedger() {
        this(0, 1, null);
    }

    public EvidenceLedger(int capChars) {
        this.capChars = capChars;
        this.entries = new ArrayDeque<>();
        this.typed = new LinkedHashSet();
    }

    public /* synthetic */ EvidenceLedger(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 400000 : i);
    }

    public final List<Observation> getAll() {
        return CollectionsKt.toList(this.entries);
    }

    public final boolean isEmpty() {
        return this.entries.isEmpty();
    }

    public static /* synthetic */ Observation add$default(EvidenceLedger evidenceLedger, Observation observation, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = observation.getStep();
        }
        if ((i2 & 4) != 0) {
            j = observation.getAtMs();
        }
        return evidenceLedger.add(observation, i, j);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x012f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:99:0x0261  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.mibot.core.observation.InputHints] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v30, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.List] */
    public final Observation add(Observation o, int step, long atMs) {
        List list;
        int i;
        String str;
        int i2;
        Place place;
        ?? inputHints;
        String p0;
        String p1;
        String a;
        String a2;
        int i3;
        Iterable $this$filterNot$iv;
        int $i$f$filterNot;
        Iterable $this$filterNot$iv2;
        int $i$f$filterNot2;
        ?? r2;
        Iterable $this$filterNot$iv3;
        boolean z;
        boolean z2;
        Iterable names;
        Intrinsics.checkNotNullParameter(o, "o");
        InputHints inputs = o.getInputs();
        if (inputs == null || (names = inputs.getNames()) == null) {
            list = null;
        } else {
            Iterable $this$map$iv = names;
            Companion companion = INSTANCE;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(companion.norm((String) item$iv$iv));
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((String) element$iv$iv).length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            list = (List) destination$iv$iv2;
        }
        List ins = list;
        Ref.ObjectRef lines = new Ref.ObjectRef();
        lines.element = StringsKt.lines(Redactor.INSTANCE.evidence(o.getText()));
        if (this.afterTakeover && ins != null) {
            Iterable $this$filterNot$iv4 = (Iterable) lines.element;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterNot$iv4) {
                String l = (String) element$iv$iv2;
                String n = INSTANCE.norm(l);
                if (ins.contains(n)) {
                    Iterable $this$none$iv = this.typed;
                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                        $this$filterNot$iv3 = $this$filterNot$iv4;
                        z2 = true;
                    } else {
                        Iterator it = $this$none$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                $this$filterNot$iv3 = $this$filterNot$iv4;
                                z2 = true;
                                break;
                            }
                            Object element$iv = it.next();
                            Iterable $this$none$iv2 = $this$none$iv;
                            String n2 = n;
                            Iterator it2 = it;
                            $this$filterNot$iv3 = $this$filterNot$iv4;
                            if (StringsKt.contains$default((CharSequence) n, (CharSequence) element$iv, false, 2, (Object) null)) {
                                z2 = false;
                                break;
                            }
                            $this$none$iv = $this$none$iv2;
                            n = n2;
                            it = it2;
                            $this$filterNot$iv4 = $this$filterNot$iv3;
                        }
                    }
                    z = z2;
                    if (!z) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                    $this$filterNot$iv4 = $this$filterNot$iv3;
                } else {
                    $this$filterNot$iv3 = $this$filterNot$iv4;
                }
                if (!z) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$filterNot$iv4 = $this$filterNot$iv3;
            }
            lines.element = (List) destination$iv$iv3;
        }
        String p2 = o.getAuthored();
        if (p2 == null || (a = INSTANCE.norm(p2)) == null) {
            i = 0;
        } else {
            if (!(a.length() > 0)) {
                a = null;
            }
            if (a != null) {
                int i4 = 0;
                Iterable $this$filterNot$iv5 = (Iterable) lines.element;
                int $i$f$filterNot3 = 0;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv3 : $this$filterNot$iv5) {
                    String l2 = (String) element$iv$iv3;
                    String it3 = INSTANCE.norm(l2);
                    if (it3.length() > 0) {
                        i3 = i4;
                        a2 = a;
                        $this$filterNot$iv = $this$filterNot$iv5;
                        $i$f$filterNot = $i$f$filterNot3;
                        $this$filterNot$iv2 = null;
                        $i$f$filterNot2 = 2;
                        if (StringsKt.contains$default((CharSequence) a, (CharSequence) it3, false, 2, (Object) null)) {
                            r2 = 1;
                        }
                        if (r2 == 0) {
                            destination$iv$iv4.add(element$iv$iv3);
                        }
                        $i$f$filterNot3 = $i$f$filterNot;
                        i4 = i3;
                        a = a2;
                        $this$filterNot$iv5 = $this$filterNot$iv;
                    } else {
                        a2 = a;
                        i3 = i4;
                        $this$filterNot$iv = $this$filterNot$iv5;
                        $i$f$filterNot = $i$f$filterNot3;
                        $this$filterNot$iv2 = null;
                        $i$f$filterNot2 = 2;
                    }
                    r2 = $this$filterNot$iv2;
                    if (r2 == 0) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                    $i$f$filterNot3 = $i$f$filterNot;
                    i4 = i3;
                    a = a2;
                    $this$filterNot$iv5 = $this$filterNot$iv;
                }
                i = 0;
                lines.element = (List) destination$iv$iv4;
            } else {
                i = 0;
            }
        }
        String t = INSTANCE.clip(o.getKind(), CollectionsKt.joinToString$default((Iterable) lines.element, StringUtils.LF, null, null, 0, null, null, 62, null));
        if (StringsKt.isBlank(t)) {
            return null;
        }
        Place it4 = o.getPlace();
        if (it4 != null) {
            str = null;
            i2 = 1;
            place = Place.copy$default(it4, null, Redactor.INSTANCE.evidence(it4.getName()), 1, null);
        } else {
            str = null;
            i2 = 1;
            place = null;
        }
        this.seq += i2;
        int i5 = this.seq;
        if (ins != null) {
            String p3 = o.getInputs().getFocused();
            if (p3 == null || (p1 = INSTANCE.norm(p3)) == null) {
                p1 = str;
            } else {
                if (p1.length() > 0) {
                    i = i2;
                }
                if (i == 0) {
                    p1 = str;
                }
            }
            inputHints = new InputHints(ins, p1);
        } else {
            inputHints = str;
        }
        String p4 = o.getTitle();
        if (p4 != null && (p0 = Redactor.INSTANCE.evidence(p4)) != null && !StringsKt.isBlank(p0)) {
            str = p0;
        }
        return insert(o.copy((4091 & 1) != 0 ? o.kind : null, (4091 & 2) != 0 ? o.text : t, (4091 & 4) != 0 ? o.source : null, (4091 & 8) != 0 ? o.place : place, (4091 & 16) != 0 ? o.title : str, (4091 & 32) != 0 ? o.media : null, (4091 & 64) != 0 ? o.trust : null, (4091 & 128) != 0 ? o.authored : null, (4091 & 256) != 0 ? o.inputs : inputHints, (4091 & 512) != 0 ? o.step : step, (4091 & 1024) != 0 ? o.atMs : atMs, (4091 & 2048) != 0 ? o.id : i5));
    }

    public final Observation restore(Observation o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.seq = Math.max(this.seq, o.getId());
        return insert(o);
    }

    private final Observation insert(Observation stored) {
        List $this$indexOfFirst$iv = this.entries;
        int index$iv = 0;
        Iterator<Observation> it = $this$indexOfFirst$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            Observation it2 = (Observation) item$iv;
            if (Intrinsics.areEqual(it2.getText(), stored.getText()) && Intrinsics.areEqual(it2.getPlace(), stored.getPlace())) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it3 = numValueOf.intValue();
        if (!(it3 >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int it4 = numValueOf.intValue();
            this.total -= this.entries.remove(it4).getText().length();
        }
        this.entries.addLast(stored);
        this.total += stored.getText().length();
        while (this.total > this.capChars && this.entries.size() > 1) {
            this.total -= this.entries.removeFirst().getText().length();
        }
        return stored;
    }

    public final boolean has(ObsKind kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        String t = INSTANCE.clip(kind, Redactor.INSTANCE.evidence(text));
        Iterable $this$any$iv = this.entries;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Observation it = (Observation) element$iv;
            if (Intrinsics.areEqual(it.getText(), t)) {
                return true;
            }
        }
        return false;
    }

    public final void noteTyped(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String it = INSTANCE.norm(text);
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            this.typed.add(it);
        }
    }

    public final void noteTakeover() {
        this.afterTakeover = true;
    }

    public final EvidenceLedger copy() {
        EvidenceLedger c = new EvidenceLedger(this.capChars);
        c.entries.addAll(this.entries);
        c.typed.addAll(this.typed);
        c.total = this.total;
        c.seq = this.seq;
        c.afterTakeover = this.afterTakeover;
        return c;
    }

    public final List<Observation> forAnswer(String goal, String answer) {
        List places;
        int iNextIndex;
        String said;
        int $i$f$filter;
        Iterable $this$filterTo$iv$iv;
        int $i$f$filterTo;
        boolean z;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Iterable $this$mapNotNull$iv = this.entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Observation p0 = withoutEcho((Observation) element$iv$iv$iv);
            if (p0 != null) {
                destination$iv$iv.add(p0);
            }
        }
        List cands = (List) destination$iv$iv;
        Iterable $this$filter$iv = CollectionsKt.getIndices(cands);
        Collection destination$iv$iv2 = new ArrayList();
        Iterator<Integer> it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Integer next = it.next();
            int i = next.intValue();
            Grounding.Result it2 = Grounding.check$default(Grounding.INSTANCE, goal, answer, CollectionsKt.listOf(((Observation) cands.get(i)).getText()), null, 8, null);
            if (it2.getClaims().size() > it2.getUnmatched().size()) {
                destination$iv$iv2.add(next);
            }
        }
        Iterable holds = (List) destination$iv$iv2;
        String said2 = (goal + StringUtils.LF + answer).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(said2, "toLowerCase(...)");
        Iterable $this$mapNotNull$iv2 = holds;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
            int it3 = ((Number) element$iv$iv$iv2).intValue();
            String where = ((Observation) cands.get(it3)).getWhere();
            if (where != null) {
                destination$iv$iv3.add(where);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv3;
        List $this$mapNotNull$iv3 = cands;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv$iv3 : $this$mapNotNull$iv3) {
            Observation it4 = (Observation) element$iv$iv$iv3;
            String where2 = it4.getWhere();
            if (where2 != null) {
                destination$iv$iv4.add(where2);
            }
            $this$mapNotNull$iv3 = $this$mapNotNull$iv3;
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv4;
        int $i$f$filter2 = 0;
        Collection destination$iv$iv5 = new ArrayList();
        Iterable $this$filterTo$iv$iv2 = $this$filter$iv2;
        int $i$f$filterTo2 = 0;
        for (Object element$iv$iv : $this$filterTo$iv$iv2) {
            String w = (String) element$iv$iv;
            Iterable $this$any$iv = INSTANCE.placeNames(w);
            Iterable $this$filter$iv3 = $this$filter$iv2;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                said = said2;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                $i$f$filterTo = $i$f$filterTo2;
                z = false;
            } else {
                Iterator it5 = $this$any$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        said = said2;
                        $i$f$filter = $i$f$filter2;
                        $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                        $i$f$filterTo = $i$f$filterTo2;
                        z = false;
                        break;
                    }
                    Object element$iv = it5.next();
                    String it6 = (String) element$iv;
                    Iterator it7 = it5;
                    said = said2;
                    $i$f$filter = $i$f$filter2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filterTo = $i$f$filterTo2;
                    if (StringsKt.contains$default((CharSequence) said2, (CharSequence) it6, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    it5 = it7;
                    said2 = said;
                    $i$f$filter2 = $i$f$filter;
                    $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                    $i$f$filterTo2 = $i$f$filterTo;
                }
            }
            if (z) {
                destination$iv$iv5.add(element$iv$iv);
            }
            $this$filter$iv2 = $this$filter$iv3;
            said2 = said;
            $i$f$filter2 = $i$f$filter;
            $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            $i$f$filterTo2 = $i$f$filterTo;
        }
        List places2 = CollectionsKt.plus((Collection) arrayList, destination$iv$iv5);
        Iterable $this$map$iv = CollectionsKt.distinct(places2);
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String w2 = (String) item$iv$iv;
            ListIterator iterator$iv = cands.listIterator(cands.size());
            while (true) {
                if (!iterator$iv.hasPrevious()) {
                    places = places2;
                    iNextIndex = -1;
                    break;
                }
                Observation it8 = (Observation) iterator$iv.previous();
                places = places2;
                if (Intrinsics.areEqual(it8.getWhere(), w2)) {
                    iNextIndex = iterator$iv.nextIndex();
                    break;
                }
                places2 = places;
            }
            destination$iv$iv6.add(Integer.valueOf(iNextIndex));
            places2 = places;
        }
        List latest = (List) destination$iv$iv6;
        Iterable $this$filter$iv4 = RangesKt.until(cands.size() - 1, cands.size());
        Collection destination$iv$iv7 = new ArrayList();
        for (Integer num : $this$filter$iv4) {
            int it9 = num.intValue();
            int it10 = it9 >= 0 ? 1 : 0;
            if (it10 != 0) {
                destination$iv$iv7.add(num);
            }
        }
        List recent = (List) destination$iv$iv7;
        Iterable $this$map$iv2 = CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) holds, (Iterable) latest), (Iterable) recent)));
        Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            int it11 = ((Number) item$iv$iv2).intValue();
            destination$iv$iv8.add((Observation) cands.get(it11));
        }
        return (List) destination$iv$iv8;
    }

    /* JADX INFO: renamed from: getLastId, reason: from getter */
    public final int getSeq() {
        return this.seq;
    }

    public final boolean readSince(int id) {
        Iterable $this$any$iv = this.entries;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Observation it = (Observation) element$iv;
            if (it.getId() > id && it.getKind() != ObsKind.Fact) {
                return true;
            }
        }
        return false;
    }

    public final List<Observation> supporting(String goal, String answer) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Iterable $this$mapNotNull$iv = this.entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Observation p0 = withoutEcho((Observation) element$iv$iv$iv);
            if (p0 != null) {
                destination$iv$iv.add(p0);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Observation e = (Observation) element$iv$iv;
            Grounding.Result it = Grounding.check$default(Grounding.INSTANCE, goal, answer, CollectionsKt.listOf(e.getText()), null, 8, null);
            if (it.getClaims().size() > it.getUnmatched().size()) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    private final Observation withoutEcho(Observation e) {
        int i;
        List listEmptyList;
        List list;
        List suggesting;
        List<String> list2;
        Map left;
        Iterable $this$filterNot$iv;
        int i2;
        int i3;
        boolean z;
        String f;
        Iterable $this$filter$iv;
        int $i$f$filter;
        boolean z2;
        if (this.typed.isEmpty() || e.getKind() != ObsKind.Read) {
            return e;
        }
        List<String> $this$filterNot$iv2 = StringsKt.lines(e.getText());
        InputHints inputs = e.getInputs();
        List<String> names = inputs != null ? inputs.getNames() : null;
        if (names == null) {
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv2) {
                if (!this.typed.contains(INSTANCE.norm((String) element$iv$iv))) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            list = (List) destination$iv$iv;
        } else {
            Iterable $this$filter$iv2 = names;
            int $i$f$filter2 = 0;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it = $this$filter$iv2.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv2 = it.next();
                String n = (String) element$iv$iv2;
                Iterable $this$any$iv = this.typed;
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    z2 = false;
                } else {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            $this$filter$iv = $this$filter$iv2;
                            $i$f$filter = $i$f$filter2;
                            z2 = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        Iterator it3 = it2;
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                        if (StringsKt.contains$default((CharSequence) n, (CharSequence) element$iv, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                        it2 = it3;
                        $this$filter$iv2 = $this$filter$iv;
                        $i$f$filter2 = $i$f$filter;
                    }
                }
                if (z2) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv2 = $this$filter$iv;
                $i$f$filter2 = $i$f$filter;
            }
            final Iterable $this$groupingBy$iv = (List) destination$iv$iv2;
            Map left2 = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.mibot.core.verify.EvidenceLedger$withoutEcho$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<String> sourceIterator() {
                    return $this$groupingBy$iv.iterator();
                }

                @Override // kotlin.collections.Grouping
                public String keyOf(String element) {
                    String it4 = element;
                    return it4;
                }
            }));
            InputHints inputs2 = e.getInputs();
            if (inputs2 == null || (f = inputs2.getFocused()) == null) {
                listEmptyList = null;
            } else {
                int i4 = 0;
                Iterable $this$filter$iv3 = this.typed;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    String f2 = f;
                    int i5 = i4;
                    if (StringsKt.contains$default((CharSequence) f, (CharSequence) element$iv$iv3, false, 2, (Object) null)) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    f = f2;
                    i4 = i5;
                }
                listEmptyList = (List) destination$iv$iv3;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List suggesting2 = listEmptyList;
            List<String> $this$filterNot$iv3 = $this$filterNot$iv2;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv4 : $this$filterNot$iv3) {
                String l = (String) element$iv$iv4;
                String n2 = INSTANCE.norm(l);
                Integer num = (Integer) left2.get(n2);
                int k = num != null ? num.intValue() : i;
                if (k > 0) {
                    left2.put(n2, Integer.valueOf(k - 1));
                    suggesting = suggesting2;
                    list2 = names;
                    left = left2;
                    $this$filterNot$iv = $this$filterNot$iv3;
                    i2 = i;
                    i3 = 1;
                } else {
                    if (names.contains(n2)) {
                        suggesting = suggesting2;
                        list2 = names;
                        left = left2;
                        $this$filterNot$iv = $this$filterNot$iv3;
                        i2 = i;
                    } else {
                        List $this$any$iv2 = suggesting2;
                        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                            suggesting = suggesting2;
                            list2 = names;
                            left = left2;
                            $this$filterNot$iv = $this$filterNot$iv3;
                            z = false;
                            i2 = 0;
                        } else {
                            Iterator it4 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    suggesting = suggesting2;
                                    list2 = names;
                                    left = left2;
                                    $this$filterNot$iv = $this$filterNot$iv3;
                                    i2 = 0;
                                    z = false;
                                    break;
                                }
                                Object element$iv2 = it4.next();
                                suggesting = suggesting2;
                                String it5 = (String) element$iv2;
                                list2 = names;
                                left = left2;
                                $this$filterNot$iv = $this$filterNot$iv3;
                                i2 = 0;
                                if (StringsKt.startsWith$default(n2, it5, false, 2, (Object) null) && n2.length() > it5.length()) {
                                    z = true;
                                    break;
                                }
                                left2 = left;
                                $this$filterNot$iv3 = $this$filterNot$iv;
                                suggesting2 = suggesting;
                                names = list2;
                            }
                        }
                        if (z) {
                            i3 = 1;
                        }
                    }
                    i3 = i2;
                }
                if (i3 == 0) {
                    destination$iv$iv4.add(element$iv$iv4);
                }
                i = i2;
                left2 = left;
                $this$filterNot$iv3 = $this$filterNot$iv;
                suggesting2 = suggesting;
                names = list2;
            }
            list = (List) destination$iv$iv4;
        }
        List kept = list;
        if (kept.size() == $this$filterNot$iv2.size()) {
            return e;
        }
        String it6 = CollectionsKt.joinToString$default(kept, StringUtils.LF, null, null, 0, null, null, 62, null);
        String it7 = !StringsKt.isBlank(it6) ? it6 : null;
        if (it7 != null) {
            return e.copy((4091 & 1) != 0 ? e.kind : null, (4091 & 2) != 0 ? e.text : it7, (4091 & 4) != 0 ? e.source : null, (4091 & 8) != 0 ? e.place : null, (4091 & 16) != 0 ? e.title : null, (4091 & 32) != 0 ? e.media : null, (4091 & 64) != 0 ? e.trust : null, (4091 & 128) != 0 ? e.authored : null, (4091 & 256) != 0 ? e.inputs : null, (4091 & 512) != 0 ? e.step : 0, (4091 & 1024) != 0 ? e.atMs : 0L, (4091 & 2048) != 0 ? e.id : 0);
        }
        return null;
    }

    /* JADX INFO: compiled from: EvidenceLedger.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J8\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/verify/EvidenceLedger$Companion;", "", "<init>", "()V", "STORE_CHARS", "", "EXCERPT_CHARS", "EXCERPT_CONTEXT", "HEAD_CHARS", "MIN_EXCERPT", "RECENT", "READ_CHARS", "OUTPUT_CHARS", "WS", "Lkotlin/text/Regex;", "norm", "", "s", "PLACE_SPLIT", "PLACE_NOISE", "", "placeNames", "", "where", "excerpt", "text", "hits", "context", "cap", "withHead", "", "clip", "kind", "Lcom/mibot/core/observation/ObsKind;", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: EvidenceLedger.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ObsKind.values().length];
                try {
                    iArr[ObsKind.Read.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ObsKind.Reply.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ObsKind.UserSaid.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ObsKind.Attachment.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ObsKind.Output.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[ObsKind.Fact.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String norm(String s) {
            return EvidenceLedger.WS.replace(s, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> placeNames(String where) {
            String lowerCase = where.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Iterable $this$filter$iv = EvidenceLedger.PLACE_SPLIT.split(lowerCase, 0);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (it.length() >= 3 && !EvidenceLedger.PLACE_NOISE.contains(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }

        public static /* synthetic */ String excerpt$default(Companion companion, String str, Set set, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = Integer.MAX_VALUE;
            }
            int i4 = i2;
            if ((i3 & 16) != 0) {
                z = false;
            }
            return companion.excerpt(str, set, i, i4, z);
        }

        public final String excerpt(String text, Set<Integer> hits, int context, int cap, boolean withHead) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(hits, "hits");
            List<String> listLines = StringsKt.lines(text);
            int size = 0;
            Iterable $this$takeWhile$iv = CollectionsKt.getIndices(listLines);
            ArrayList list$iv = new ArrayList();
            for (Integer num : $this$takeWhile$iv) {
                int i = num.intValue();
                boolean z = size < 600;
                size += listLines.get(i).length() + 1;
                if (!z) {
                    break;
                }
                list$iv.add(num);
            }
            ArrayList $this$takeWhile$iv2 = list$iv;
            Set head = CollectionsKt.toSet($this$takeWhile$iv2);
            Set<Integer> $this$flatMap$iv = hits;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$flatMap$iv.iterator();
            while (it.hasNext()) {
                int h = ((Number) it.next()).intValue();
                Iterable list$iv$iv = new IntRange(h - context, h + context);
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                int it2 = ((Number) element$iv$iv).intValue();
                if (((it2 < 0 || it2 >= listLines.size()) ? 0 : 1) != 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Set near = CollectionsKt.toSet((List) destination$iv$iv2);
            Set keep = (hits.isEmpty() || withHead) ? SetsKt.plus(head, (Iterable) near) : near;
            StringBuilder out = new StringBuilder();
            Ref.IntRef skipped = new Ref.IntRef();
            int room = cap;
            int size2 = listLines.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!keep.contains(Integer.valueOf(i2)) || room <= 0) {
                    skipped.element++;
                } else {
                    excerpt$flush(skipped, out);
                    String l = listLines.get(i2);
                    if (l.length() <= room) {
                        out.append(l).append('\n');
                        room -= l.length() + 1;
                    } else {
                        out.append(StringsKt.take(l, room)).append("[本行后面省略 " + (l.length() - room) + " 字]\n");
                        room = 0;
                    }
                }
            }
            excerpt$flush(skipped, out);
            String string = out.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.trimEnd((CharSequence) string).toString();
        }

        private static final void excerpt$flush(Ref.IntRef skipped, StringBuilder out) {
            if (skipped.element > 0) {
                out.append("[省略 " + skipped.element + " 行]\n");
                skipped.element = 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String clip(ObsKind kind, String t) {
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return StringsKt.take(t, 6000);
                case 5:
                case 6:
                    if (t.length() <= 4000) {
                        return t;
                    }
                    return StringsKt.take(t, 3000) + "\n…(中间省略)…\n" + StringsKt.takeLast(t, 1000);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
