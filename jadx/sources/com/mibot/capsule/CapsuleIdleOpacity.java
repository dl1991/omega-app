package com.mibot.capsule;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CapsuleMode.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0011"}, d2 = {"Lcom/mibot/capsule/CapsuleIdleOpacity;", "", "percent", "", "<init>", "(Ljava/lang/String;II)V", "getPercent", "()I", "P20", "P40", "P70", "P100", "alpha", "", "getAlpha", "()F", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CapsuleIdleOpacity {
    P20(20),
    P40(40),
    P70(70),
    P100(100);

    private final int percent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapsuleIdleOpacity DEFAULT = P40;

    CapsuleIdleOpacity(int percent) {
        this.percent = percent;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final float getAlpha() {
        return this.percent / 100.0f;
    }

    /* JADX INFO: compiled from: CapsuleMode.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/mibot/capsule/CapsuleIdleOpacity$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/mibot/capsule/CapsuleIdleOpacity;", "getDEFAULT", "()Lcom/mibot/capsule/CapsuleIdleOpacity;", "snap", "percent", "", "parse", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapsuleIdleOpacity getDEFAULT() {
            return CapsuleIdleOpacity.DEFAULT;
        }

        public final CapsuleIdleOpacity snap(int percent) {
            Iterable $this$minBy$iv = CapsuleIdleOpacity.getEntries();
            Iterator<CapsuleIdleOpacity> it = $this$minBy$iv.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object minElem$iv = it.next();
            if (it.hasNext()) {
                CapsuleIdleOpacity it2 = (CapsuleIdleOpacity) minElem$iv;
                int minValue$iv = Math.abs(it2.getPercent() - percent);
                do {
                    Object e$iv = it.next();
                    CapsuleIdleOpacity it3 = (CapsuleIdleOpacity) e$iv;
                    int v$iv = Math.abs(it3.getPercent() - percent);
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (it.hasNext());
            }
            return (CapsuleIdleOpacity) minElem$iv;
        }

        public final CapsuleIdleOpacity parse(int percent) {
            Object element$iv;
            CapsuleIdleOpacity it;
            Iterable $this$firstOrNull$iv = CapsuleIdleOpacity.getEntries();
            Iterator<CapsuleIdleOpacity> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (CapsuleIdleOpacity) element$iv;
            } while (!(it.getPercent() == percent));
            CapsuleIdleOpacity capsuleIdleOpacity = (CapsuleIdleOpacity) element$iv;
            return capsuleIdleOpacity == null ? getDEFAULT() : capsuleIdleOpacity;
        }
    }

    public static EnumEntries<CapsuleIdleOpacity> getEntries() {
        return $ENTRIES;
    }
}
