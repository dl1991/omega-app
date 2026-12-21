package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AfterTaskMarks.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/AfterTaskMarks;", "", "<init>", "()V", "marks", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/core/uistate/AfterTaskMarks$Mark;", "Lkotlin/collections/LinkedHashMap;", "mark", "packageName", "userId", "", "keep", "", HelperHandoff.KEY_REASON, "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)Lcom/mibot/core/uistate/AfterTaskMarks$Mark;", "all", "", "keepKeys", "closeKeys", "Mark", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AfterTaskMarks {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LinkedHashMap<String, Mark> marks = new LinkedHashMap<>();

    /* JADX INFO: compiled from: AfterTaskMarks.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/uistate/AfterTaskMarks$Mark;", "", "packageName", "", "userId", "", "keep", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getUserId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getKeep", "()Z", "getReason", "key", "getKey", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)Lcom/mibot/core/uistate/AfterTaskMarks$Mark;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Mark {
        private final boolean keep;
        private final String packageName;
        private final String reason;
        private final Integer userId;

        public static /* synthetic */ Mark copy$default(Mark mark, String str, Integer num, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mark.packageName;
            }
            if ((i & 2) != 0) {
                num = mark.userId;
            }
            if ((i & 4) != 0) {
                z = mark.keep;
            }
            if ((i & 8) != 0) {
                str2 = mark.reason;
            }
            return mark.copy(str, num, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getKeep() {
            return this.keep;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Mark copy(String packageName, Integer userId, boolean keep, String reason) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Mark(packageName, userId, keep, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.areEqual(this.packageName, mark.packageName) && Intrinsics.areEqual(this.userId, mark.userId) && this.keep == mark.keep && Intrinsics.areEqual(this.reason, mark.reason);
        }

        public int hashCode() {
            return (((((this.packageName.hashCode() * 31) + (this.userId == null ? 0 : this.userId.hashCode())) * 31) + Boolean.hashCode(this.keep)) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Mark(packageName=" + this.packageName + ", userId=" + this.userId + ", keep=" + this.keep + ", reason=" + this.reason + ")";
        }

        public Mark(String packageName, Integer userId, boolean keep, String reason) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.packageName = packageName;
            this.userId = userId;
            this.keep = keep;
            this.reason = reason;
        }

        public final boolean getKeep() {
            return this.keep;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getReason() {
            return this.reason;
        }

        public final Integer getUserId() {
            return this.userId;
        }

        public final String getKey() {
            return AfterTaskMarks.INSTANCE.key(this.packageName, this.userId);
        }
    }

    public final synchronized Mark mark(String packageName, Integer userId, boolean keep, String reason) {
        Mark markRemove;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Mark m = new Mark(packageName, userId, keep, reason);
        markRemove = this.marks.remove(m.getKey());
        Mark mark = markRemove;
        this.marks.put(m.getKey(), m);
        return markRemove;
    }

    public final synchronized List<Mark> all() {
        Collection<Mark> collectionValues;
        collectionValues = this.marks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    public final List<String> keepKeys() {
        Iterable $this$filter$iv = all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Mark it = (Mark) element$iv$iv;
            if (it.getKeep()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Mark it2 = (Mark) item$iv$iv;
            destination$iv$iv2.add(it2.getKey());
        }
        return (List) destination$iv$iv2;
    }

    public final List<String> closeKeys() {
        Iterable $this$filter$iv = all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Mark it = (Mark) element$iv$iv;
            if (!it.getKeep()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Mark it2 = (Mark) item$iv$iv;
            destination$iv$iv2.add(it2.getKey());
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: compiled from: AfterTaskMarks.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/uistate/AfterTaskMarks$Companion;", "", "<init>", "()V", "key", "", "packageName", "userId", "", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String key(String packageName, Integer userId) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return userId == null ? packageName : packageName + "@" + userId;
        }
    }
}
