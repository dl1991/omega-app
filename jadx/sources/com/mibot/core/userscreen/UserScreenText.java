package com.mibot.core.userscreen;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.TreeAdequacy;
import com.mibot.core.uistate.TreeQuality;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.VisibleText;
import com.mibot.core.uistate.VisibleTextLine;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserScreenText.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJD\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\rH\u0002J$\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/userscreen/UserScreenText;", "", "<init>", "()V", "MAX_LINES", "", "MAX_CHARS", "needsOcr", "", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "lines", "Lkotlin/Pair;", "", "Lcom/mibot/core/userscreen/ScreenLine;", OptionalModuleUtils.OCR, "Lcom/mibot/core/uistate/VisibleTextLine;", "top", "bottom", "joinsChildren", "e", "Lcom/mibot/core/uistate/UiElement;", "all", "inside", "a", "b", "area", "", "ROW", "clip", "", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenText {
    public static final UserScreenText INSTANCE = new UserScreenText();
    public static final int MAX_CHARS = 200;
    public static final int MAX_LINES = 120;
    private static final int ROW = 12;

    private UserScreenText() {
    }

    public final boolean needsOcr(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        TreeQuality it = TreeAdequacy.INSTANCE.ofTree(s).getQuality();
        return (it == TreeQuality.Adequate || it == TreeQuality.Protected) ? false : true;
    }

    public static /* synthetic */ Pair lines$default(UserScreenText userScreenText, ScreenSnapshot screenSnapshot, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 999;
        }
        return userScreenText.lines(screenSnapshot, list, i, i2);
    }

    public final Pair<List<ScreenLine>, Boolean> lines(ScreenSnapshot s, List<VisibleTextLine> ocr, int top, int bottom) {
        boolean z;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if ((it.getSecret() || StringsKt.isBlank(it.getName())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List named = (List) destination$iv$iv;
        List $this$filterNot$iv = named;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            if (!INSTANCE.joinsChildren((UiElement) element$iv$iv2, named)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it2 = (UiElement) item$iv$iv;
            destination$iv$iv3.add(new ScreenLine(INSTANCE.clip(it2.getName()), ScreenPortKt.normalize(it2.getCenterX(), s.getWidth()), ScreenPortKt.normalize(it2.getCenterY(), s.getHeight())));
        }
        List tree = (List) destination$iv$iv3;
        List it3 = ocr != null ? VisibleText.INSTANCE.missing(s, VisibleText.INSTANCE.legible(ocr)) : null;
        if (it3 == null) {
            it3 = CollectionsKt.emptyList();
        }
        List $this$map$iv2 = it3;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            VisibleTextLine it4 = (VisibleTextLine) item$iv$iv2;
            destination$iv$iv4.add(new ScreenLine(INSTANCE.clip(it4.getText()), (it4.getBounds().get(0).intValue() + it4.getBounds().get(2).intValue()) / 2, (it4.getBounds().get(1).intValue() + it4.getBounds().get(3).intValue()) / 2));
            named = named;
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv4;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            int y = ((ScreenLine) element$iv$iv3).getY();
            if (top <= y && y <= bottom) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        Iterable extra = (List) destination$iv$iv5;
        Iterable $this$distinctBy$iv = CollectionsKt.plus((Collection) tree, extra);
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            ScreenLine it5 = (ScreenLine) e$iv;
            if (set$iv.add(new Triple(it5.getText(), Integer.valueOf(it5.getX() / 20), Integer.valueOf(it5.getY() / 20)))) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        List all = CollectionsKt.take(CollectionsKt.sortedWith($this$distinctBy$iv2, ComparisonsKt.compareBy(new Function1() { // from class: com.mibot.core.userscreen.UserScreenText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenText.lines$lambda$8((ScreenLine) obj);
            }
        }, new Function1() { // from class: com.mibot.core.userscreen.UserScreenText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenText.lines$lambda$9((ScreenLine) obj);
            }
        })), 120);
        Iterable $this$any$iv = extra;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                if (all.contains((ScreenLine) element$iv)) {
                    z = true;
                }
            }
            z = false;
        }
        return TuplesKt.to(all, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable lines$lambda$8(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getY() / 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable lines$lambda$9(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getX());
    }

    private final boolean joinsChildren(UiElement e, List<UiElement> all) {
        List<UiElement> $this$filter$iv = all;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            UiElement it2 = (UiElement) element$iv$iv;
            if (it2 != e && INSTANCE.inside(it2.getBounds(), e.getBounds()) && INSTANCE.area(it2.getBounds()) < INSTANCE.area(e.getBounds())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List inner = (List) destination$iv$iv;
        if (inner.isEmpty()) {
            return false;
        }
        String name = e.getName();
        List $this$map$iv = inner;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it3 = (UiElement) item$iv$iv;
            destination$iv$iv2.add(StringsKt.trim((CharSequence) it3.getName()).toString());
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv2;
        Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.userscreen.UserScreenText$joinsChildren$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it4 = (String) t2;
                String it5 = (String) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it4.length()), Integer.valueOf(it5.length()));
            }
        });
        for (Object element$iv : $this$forEach$iv) {
            String it4 = (String) element$iv;
            name = StringsKt.replace$default(name, it4, "", false, 4, (Object) null);
        }
        CharSequence $this$none$iv = name;
        for (int i = 0; i < $this$none$iv.length(); i++) {
            char element$iv2 = $this$none$iv.charAt(i);
            if (Character.isLetterOrDigit(element$iv2)) {
                return false;
            }
        }
        return true;
    }

    private final boolean inside(List<Integer> a, List<Integer> b) {
        return a.size() == 4 && b.size() == 4 && a.get(0).intValue() >= b.get(0).intValue() && a.get(1).intValue() >= b.get(1).intValue() && a.get(2).intValue() <= b.get(2).intValue() && a.get(3).intValue() <= b.get(3).intValue();
    }

    private final long area(List<Integer> b) {
        if (b.size() == 4) {
            return ((long) (b.get(2).intValue() - b.get(0).intValue())) * ((long) (b.get(3).intValue() - b.get(1).intValue()));
        }
        return 0L;
    }

    private final String clip(String t) {
        String one = StringsKt.trim((CharSequence) StringsKt.replace$default(t, '\n', ' ', false, 4, (Object) null)).toString();
        if (one.length() <= 200) {
            return one;
        }
        return StringsKt.take(one, 200) + ToolTextTail.ELLIPSIS;
    }
}
