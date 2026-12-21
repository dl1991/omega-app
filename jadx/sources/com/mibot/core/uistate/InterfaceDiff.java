package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014¨\u0006*"}, d2 = {"Lcom/mibot/core/uistate/InterfaceDiff;", "", "added", "", UsageReportBuilder.REMOVED_INSTANCE, "moved", "edited", "toggled", "focusMoved", "", "total", "<init>", "(IIIIIZI)V", "getAdded", "()I", "getRemoved", "getMoved", "getEdited", "getToggled", "getFocusMoved", "()Z", "getTotal", "changes", "getChanges", VoiceRole.NONE, "getNone", "major", "getMajor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InterfaceDiff {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int added;
    private final int edited;
    private final boolean focusMoved;
    private final int moved;
    private final int removed;
    private final int toggled;
    private final int total;

    public static /* synthetic */ InterfaceDiff copy$default(InterfaceDiff interfaceDiff, int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = interfaceDiff.added;
        }
        if ((i7 & 2) != 0) {
            i2 = interfaceDiff.removed;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = interfaceDiff.moved;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = interfaceDiff.edited;
        }
        int i10 = i4;
        if ((i7 & 16) != 0) {
            i5 = interfaceDiff.toggled;
        }
        int i11 = i5;
        if ((i7 & 32) != 0) {
            z = interfaceDiff.focusMoved;
        }
        boolean z2 = z;
        if ((i7 & 64) != 0) {
            i6 = interfaceDiff.total;
        }
        return interfaceDiff.copy(i, i8, i9, i10, i11, z2, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdded() {
        return this.added;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemoved() {
        return this.removed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMoved() {
        return this.moved;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEdited() {
        return this.edited;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getToggled() {
        return this.toggled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getFocusMoved() {
        return this.focusMoved;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final InterfaceDiff copy(int added, int removed, int moved, int edited, int toggled, boolean focusMoved, int total) {
        return new InterfaceDiff(added, removed, moved, edited, toggled, focusMoved, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterfaceDiff)) {
            return false;
        }
        InterfaceDiff interfaceDiff = (InterfaceDiff) other;
        return this.added == interfaceDiff.added && this.removed == interfaceDiff.removed && this.moved == interfaceDiff.moved && this.edited == interfaceDiff.edited && this.toggled == interfaceDiff.toggled && this.focusMoved == interfaceDiff.focusMoved && this.total == interfaceDiff.total;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.added) * 31) + Integer.hashCode(this.removed)) * 31) + Integer.hashCode(this.moved)) * 31) + Integer.hashCode(this.edited)) * 31) + Integer.hashCode(this.toggled)) * 31) + Boolean.hashCode(this.focusMoved)) * 31) + Integer.hashCode(this.total);
    }

    public String toString() {
        return "InterfaceDiff(added=" + this.added + ", removed=" + this.removed + ", moved=" + this.moved + ", edited=" + this.edited + ", toggled=" + this.toggled + ", focusMoved=" + this.focusMoved + ", total=" + this.total + ")";
    }

    public InterfaceDiff(int added, int removed, int moved, int edited, int toggled, boolean focusMoved, int total) {
        this.added = added;
        this.removed = removed;
        this.moved = moved;
        this.edited = edited;
        this.toggled = toggled;
        this.focusMoved = focusMoved;
        this.total = total;
    }

    public final int getAdded() {
        return this.added;
    }

    public final int getRemoved() {
        return this.removed;
    }

    public final int getMoved() {
        return this.moved;
    }

    public final int getEdited() {
        return this.edited;
    }

    public final int getToggled() {
        return this.toggled;
    }

    public final boolean getFocusMoved() {
        return this.focusMoved;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getChanges() {
        return this.added + this.removed + this.moved + this.edited + this.toggled;
    }

    public final boolean getNone() {
        return getChanges() == 0 && !this.focusMoved;
    }

    public final boolean getMajor() {
        return getChanges() >= Math.max(3, (int) Math.ceil(((double) this.total) * 0.1d));
    }

    /* JADX INFO: compiled from: ActionEffect.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J>\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\rH\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\rH\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/uistate/InterfaceDiff$Companion;", "", "<init>", "()V", "between", "Lcom/mibot/core/uistate/InterfaceDiff;", "before", "Lcom/mibot/core/uistate/ScreenSnapshot;", "after", "pairOff", "", "a", "", "Lcom/mibot/core/uistate/UiElement;", "b", "match", "Lkotlin/Function2;", "", "key", "", "", "e", "place", "near", "x", "y", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InterfaceDiff between(ScreenSnapshot before, ScreenSnapshot after) {
            Object element$iv;
            Object element$iv2;
            UiElement it;
            UiElement it2;
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(after, "after");
            Iterable $this$filter$iv = before.getElements();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UiElement it3 = (UiElement) element$iv$iv;
                if (it3.getMeaningful()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List a = (List) destination$iv$iv;
            Iterable $this$filter$iv2 = after.getElements();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                UiElement it4 = (UiElement) element$iv$iv2;
                if (it4.getMeaningful()) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            List b = (List) destination$iv$iv2;
            List<UiElement> mutableList = CollectionsKt.toMutableList((Collection) a);
            List<UiElement> mutableList2 = CollectionsKt.toMutableList((Collection) b);
            pairOff(mutableList, mutableList2, new Function2() { // from class: com.mibot.core.uistate.InterfaceDiff$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(InterfaceDiff.Companion.between$lambda$2((UiElement) obj, (UiElement) obj2));
                }
            });
            int toggled = pairOff(mutableList, mutableList2, new Function2() { // from class: com.mibot.core.uistate.InterfaceDiff$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(InterfaceDiff.Companion.between$lambda$3((UiElement) obj, (UiElement) obj2));
                }
            });
            int moved = pairOff(mutableList, mutableList2, new Function2() { // from class: com.mibot.core.uistate.InterfaceDiff$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(InterfaceDiff.Companion.between$lambda$4((UiElement) obj, (UiElement) obj2));
                }
            });
            int edited = pairOff(mutableList, mutableList2, new Function2() { // from class: com.mibot.core.uistate.InterfaceDiff$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(InterfaceDiff.Companion.between$lambda$5((UiElement) obj, (UiElement) obj2));
                }
            });
            List $this$firstOrNull$iv = a;
            Iterator it5 = $this$firstOrNull$iv.iterator();
            do {
                if (!it5.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it5.next();
                it2 = (UiElement) element$iv;
            } while (!it2.getFocused());
            UiElement p0 = (UiElement) element$iv;
            List<String> listPlace = p0 != null ? place(p0) : null;
            List $this$firstOrNull$iv2 = b;
            Iterator it6 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it6.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it6.next();
                it = (UiElement) element$iv2;
            } while (!it.getFocused());
            UiElement p1 = (UiElement) element$iv2;
            return new InterfaceDiff(mutableList2.size(), mutableList.size(), moved, edited, toggled, !Intrinsics.areEqual(listPlace, p1 != null ? place(p1) : null), Math.max(a.size(), b.size()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean between$lambda$2(UiElement x, UiElement y) {
            Intrinsics.checkNotNullParameter(x, "x");
            Intrinsics.checkNotNullParameter(y, "y");
            return Intrinsics.areEqual(InterfaceDiff.INSTANCE.key(x), InterfaceDiff.INSTANCE.key(y)) && Intrinsics.areEqual(x.getBounds(), y.getBounds()) && Intrinsics.areEqual(x.getStates(), y.getStates());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean between$lambda$3(UiElement x, UiElement y) {
            Intrinsics.checkNotNullParameter(x, "x");
            Intrinsics.checkNotNullParameter(y, "y");
            return Intrinsics.areEqual(InterfaceDiff.INSTANCE.key(x), InterfaceDiff.INSTANCE.key(y)) && Intrinsics.areEqual(x.getBounds(), y.getBounds());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean between$lambda$4(UiElement x, UiElement y) {
            Intrinsics.checkNotNullParameter(x, "x");
            Intrinsics.checkNotNullParameter(y, "y");
            return Intrinsics.areEqual(InterfaceDiff.INSTANCE.key(x), InterfaceDiff.INSTANCE.key(y));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean between$lambda$5(UiElement x, UiElement y) {
            Intrinsics.checkNotNullParameter(x, "x");
            Intrinsics.checkNotNullParameter(y, "y");
            return x.getEditable() && y.getEditable() && Intrinsics.areEqual(x.getRole(), y.getRole()) && Intrinsics.areEqual(x.getResourceId(), y.getResourceId()) && InterfaceDiff.INSTANCE.near(x, y);
        }

        private final int pairOff(List<UiElement> a, List<UiElement> b, Function2<? super UiElement, ? super UiElement, Boolean> match) {
            int n = 0;
            Iterator<UiElement> it = a.iterator();
            while (it.hasNext()) {
                UiElement x = it.next();
                int index$iv = 0;
                Iterator<UiElement> it2 = b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object item$iv = it2.next();
                        UiElement y = (UiElement) item$iv;
                        if (match.invoke(x, y).booleanValue()) {
                            break;
                        }
                        index$iv++;
                    } else {
                        index$iv = -1;
                        break;
                    }
                }
                int j = index$iv;
                if (j >= 0) {
                    b.remove(j);
                    it.remove();
                    n++;
                }
            }
            return n;
        }

        private final List<String> key(UiElement e) {
            String[] strArr = new String[4];
            strArr[0] = e.getRole();
            strArr[1] = e.getName();
            String resourceId = e.getResourceId();
            if (resourceId == null) {
                resourceId = "";
            }
            strArr[2] = resourceId;
            strArr[3] = String.valueOf(e.getHint());
            return CollectionsKt.listOf((Object[]) strArr);
        }

        private final List<String> place(UiElement e) {
            String[] strArr = new String[3];
            strArr[0] = e.getRole();
            String resourceId = e.getResourceId();
            if (resourceId == null) {
                resourceId = "";
            }
            strArr[1] = resourceId;
            strArr[2] = e.getBounds().toString();
            return CollectionsKt.listOf((Object[]) strArr);
        }

        private final boolean near(UiElement x, UiElement y) {
            if (x.getBounds().size() == 4 && y.getBounds().size() == 4) {
                return ActionEffectKt.distance(x, y) <= 50;
            }
            return x.getResourceId() != null;
        }
    }
}
