package com.openminis.app.mibot.vault;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/Candidates;", "", "matcher", "Lcom/openminis/app/mibot/vault/KeyMatcher;", "sources", "", "", "<init>", "(Lcom/openminis/app/mibot/vault/KeyMatcher;Ljava/util/Set;)V", "list", "", "Lcom/openminis/app/mibot/vault/Candidates$C;", "offer", "", "text", "via", MainScreenWatch.KEY_NOW, "", "offerLoose", "", "all", "pick", "createdAt", "allowExisting", "(Ljava/lang/Long;Z)Lcom/openminis/app/mibot/vault/Candidates$C;", "C", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Candidates {
    private final List<C> list;
    private final KeyMatcher matcher;
    private final Set<String> sources;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> DIRECT = SetsKt.setOf((Object[]) new String[]{"clipboard", "clipboard-native", "paste"});

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/vault/Candidates$C;", "", "key", "", "via", "firstSeen", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getKey", "()Ljava/lang/String;", "getVia", "getFirstSeen", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class C {
        public static final int $stable = 0;
        private final long firstSeen;
        private final String key;
        private final String via;

        public static /* synthetic */ C copy$default(C c, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = c.key;
            }
            if ((i & 2) != 0) {
                str2 = c.via;
            }
            if ((i & 4) != 0) {
                j = c.firstSeen;
            }
            return c.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVia() {
            return this.via;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getFirstSeen() {
            return this.firstSeen;
        }

        public final C copy(String key, String via, long firstSeen) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(via, "via");
            return new C(key, via, firstSeen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C)) {
                return false;
            }
            C c = (C) other;
            return Intrinsics.areEqual(this.key, c.key) && Intrinsics.areEqual(this.via, c.via) && this.firstSeen == c.firstSeen;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.via.hashCode()) * 31) + Long.hashCode(this.firstSeen);
        }

        public String toString() {
            return "C(key=" + this.key + ", via=" + this.via + ", firstSeen=" + this.firstSeen + ")";
        }

        public C(String key, String via, long firstSeen) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(via, "via");
            this.key = key;
            this.via = via;
            this.firstSeen = firstSeen;
        }

        public final long getFirstSeen() {
            return this.firstSeen;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getVia() {
            return this.via;
        }
    }

    public Candidates(KeyMatcher matcher, Set<String> set) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.matcher = matcher;
        this.sources = set;
        this.list = new ArrayList();
    }

    public /* synthetic */ Candidates(KeyMatcher keyMatcher, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(keyMatcher, (i & 2) != 0 ? null : set);
    }

    public final synchronized List<String> offer(String text, String via, long now) {
        Intrinsics.checkNotNullParameter(via, "via");
        if (this.sources != null && !this.sources.contains(via) && !DIRECT.contains(via)) {
            return CollectionsKt.emptyList();
        }
        List added = new ArrayList();
        for (String k : this.matcher.findAll(text)) {
            Iterable $this$any$iv = this.list;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    C it = (C) element$iv;
                    if (Intrinsics.areEqual(it.getKey(), k)) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                this.list.add(new C(k, via, now));
                added.add(k);
            }
        }
        return added;
    }

    public final synchronized boolean offerLoose(String text, String via, long now) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(via, "via");
        String t = StringsKt.trim((CharSequence) text).toString();
        if (KeyMatcher.INSTANCE.looksLikeToken(t)) {
            Iterable $this$any$iv = this.list;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    C it2 = (C) element$iv;
                    if (Intrinsics.areEqual(it2.getKey(), t)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                this.list.add(new C(t, via, now));
                return true;
            }
        }
        return false;
    }

    public final synchronized List<C> all() {
        return CollectionsKt.toList(this.list);
    }

    public final synchronized C pick(Long createdAt, boolean allowExisting) {
        Object maxElem$iv;
        Iterable $this$filter$iv = this.list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            C it = (C) element$iv$iv;
            if (DIRECT.contains(it.getVia())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        Object minElem$iv = null;
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                C it2 = (C) maxElem$iv;
                long maxValue$iv = it2.getFirstSeen();
                do {
                    Object e$iv = iterator$iv.next();
                    C it3 = (C) e$iv;
                    long v$iv = it3.getFirstSeen();
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            maxElem$iv = null;
        }
        C it4 = (C) maxElem$iv;
        if (it4 != null) {
            return it4;
        }
        if (createdAt != null) {
            Iterable $this$filter$iv2 = this.list;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                C it5 = (C) element$iv$iv2;
                if (it5.getFirstSeen() >= createdAt.longValue()) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable fresh = (List) destination$iv$iv2;
            if (!((Collection) fresh).isEmpty()) {
                Iterable $this$minByOrNull$iv = fresh;
                Iterator iterator$iv2 = $this$minByOrNull$iv.iterator();
                if (iterator$iv2.hasNext()) {
                    minElem$iv = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        C it6 = (C) minElem$iv;
                        long minValue$iv = (((long) INSTANCE.rank(it6.getVia())) * RealConnection.IDLE_CONNECTION_HEALTHY_NS) - it6.getFirstSeen();
                        do {
                            Object e$iv2 = iterator$iv2.next();
                            C it7 = (C) e$iv2;
                            long v$iv2 = (((long) INSTANCE.rank(it7.getVia())) * RealConnection.IDLE_CONNECTION_HEALTHY_NS) - it7.getFirstSeen();
                            if (minValue$iv > v$iv2) {
                                minElem$iv = e$iv2;
                                minValue$iv = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                return (C) minElem$iv;
            }
        }
        if (!allowExisting) {
            return null;
        }
        Iterable $this$maxByOrNull$iv2 = this.list;
        Iterator iterator$iv3 = $this$maxByOrNull$iv2.iterator();
        if (iterator$iv3.hasNext()) {
            minElem$iv = iterator$iv3.next();
            if (iterator$iv3.hasNext()) {
                C it8 = (C) minElem$iv;
                long maxValue$iv2 = it8.getFirstSeen();
                do {
                    Object e$iv3 = iterator$iv3.next();
                    C it9 = (C) e$iv3;
                    long v$iv3 = it9.getFirstSeen();
                    if (maxValue$iv2 < v$iv3) {
                        minElem$iv = e$iv3;
                        maxValue$iv2 = v$iv3;
                    }
                } while (iterator$iv3.hasNext());
            }
        }
        return (C) minElem$iv;
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/vault/Candidates$Companion;", "", "<init>", "()V", "DIRECT", "", "", "getDIRECT", "()Ljava/util/Set;", "rank", "", "via", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getDIRECT() {
            return Candidates.DIRECT;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:16:0x0028 A[ORIG_RETURN, RETURN] */
        public final int rank(String via) {
            switch (via) {
                case "dialog":
                    return 1;
                case "page":
                    return 2;
                case "network":
                    return 0;
                default:
                    return 3;
            }
        }
    }
}
