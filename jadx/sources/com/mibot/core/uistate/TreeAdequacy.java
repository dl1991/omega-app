package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TreeQuality.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0002J\u0016\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0002J$\u0010\u001b\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/uistate/TreeAdequacy;", "", "<init>", "()V", "ENOUGH_NAMED", "", "BLIND_AREA", "", "NAMED_INSIDE", "MISSING_LINES", "APPLICATION", "", "ofTree", "Lcom/mibot/core/uistate/TreeCheck;", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "withText", "tree", "missing", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "blindArea", "", "named", "Lcom/mibot/core/uistate/UiElement;", "area", "b", "inside", "e", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TreeAdequacy {
    private static final String APPLICATION = "application";
    private static final double BLIND_AREA = 0.2d;
    private static final int ENOUGH_NAMED = 6;
    public static final TreeAdequacy INSTANCE = new TreeAdequacy();
    private static final int MISSING_LINES = 3;
    private static final int NAMED_INSIDE = 3;

    private TreeAdequacy() {
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0140  */
    public final TreeCheck ofTree(ScreenSnapshot s) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getProtected()) {
            return new TreeCheck(TreeQuality.Protected, null, 2, null);
        }
        int namedControls = 0;
        if (s.getUnreadableApp() != null) {
            Iterable $this$none$iv = s.getElements();
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (((UiElement) element$iv).getMeaningful()) {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = true;
            }
            if (z2) {
                return new TreeCheck(TreeQuality.Unusable, "unreadable_window");
            }
        }
        if (!s.getHasWindow() && s.getWeb() == null) {
            return new TreeCheck(TreeQuality.Adequate, null, 2, null);
        }
        if (s.getElements().isEmpty()) {
            return new TreeCheck(TreeQuality.Unusable, "empty_elements");
        }
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!StringsKt.isBlank(((UiElement) element$iv$iv).getName())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List named = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = s.getElements();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            UiElement it2 = (UiElement) element$iv$iv2;
            if (it2.getClickable() || it2.getEditable()) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List controls = (List) destination$iv$iv2;
        List $this$count$iv = controls;
        if (!($this$count$iv instanceof Collection) || !$this$count$iv.isEmpty()) {
            int count$iv = 0;
            for (Object element$iv2 : $this$count$iv) {
                UiElement it3 = (UiElement) element$iv2;
                if (StringsKt.isBlank(it3.getName())) {
                    String placeholder = it3.getPlaceholder();
                    if (placeholder == null || StringsKt.isBlank(placeholder)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                if (z && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            namedControls = count$iv;
        }
        if (!controls.isEmpty() && (namedControls == 0 || (controls.size() >= 4 && namedControls * 3 <= controls.size()))) {
            return new TreeCheck(named.isEmpty() ? TreeQuality.Unusable : TreeQuality.Partial, "unlabeled_controls");
        }
        if (named.isEmpty()) {
            return new TreeCheck(TreeQuality.Unusable, "no_text");
        }
        if (named.size() >= 6 && !blindArea(s, named)) {
            return new TreeCheck(TreeQuality.Adequate, null, 2, null);
        }
        return new TreeCheck(null, null, 2, null);
    }

    public final TreeCheck withText(TreeCheck tree, List<VisibleTextLine> missing) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        if (tree.getQuality() != null || missing == null) {
            return tree;
        }
        return missing.size() >= 3 ? new TreeCheck(TreeQuality.Partial, "text_outside_tree") : new TreeCheck(TreeQuality.Adequate, null, 2, null);
    }

    private final boolean blindArea(ScreenSnapshot s, List<UiElement> named) {
        Ref.BooleanRef found = new Ref.BooleanRef();
        Iterable $this$filter$iv = s.getWindows();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiWindowTree it = (UiWindowTree) element$iv$iv;
            if (Intrinsics.areEqual(it.getType(), APPLICATION)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            UiWindowTree w = (UiWindowTree) element$iv;
            Iterable $this$forEach$iv2 = w.getNodes();
            for (Object element$iv2 : $this$forEach$iv2) {
                UiTreeNode it2 = (UiTreeNode) element$iv2;
                blindArea$visit(found, named, it2);
            }
        }
        return found.element;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0041  */
    private static final boolean blindArea$visit(Ref.BooleanRef found, List<UiElement> list, UiTreeNode node) {
        boolean text;
        String text2 = node.getText();
        int count$iv = 0;
        if (text2 == null || StringsKt.isBlank(text2)) {
            String description = node.getDescription();
            if (description == null || StringsKt.isBlank(description)) {
                String hintText = node.getHintText();
                if (hintText == null || StringsKt.isBlank(hintText)) {
                    text = false;
                } else {
                    text = true;
                }
            } else {
                text = true;
            }
        } else {
            text = true;
        }
        for (UiTreeNode child : node.getChildren()) {
            if (blindArea$visit(found, list, child)) {
                text = true;
            }
        }
        if (!text && !found.element && INSTANCE.area(node.getBounds()) >= BLIND_AREA) {
            List<UiElement> $this$count$iv = list;
            if (!($this$count$iv instanceof Collection) || !$this$count$iv.isEmpty()) {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    UiElement it = (UiElement) element$iv;
                    if (INSTANCE.inside(it.getBounds(), node.getBounds()) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (count$iv < 3) {
                found.element = true;
            }
        }
        return text;
    }

    private final double area(List<Integer> b) {
        if (b.size() != 4) {
            return 0.0d;
        }
        return (((double) RangesKt.coerceAtLeast(b.get(2).intValue() - b.get(0).intValue(), 0)) * ((double) RangesKt.coerceAtLeast(b.get(3).intValue() - b.get(1).intValue(), 0))) / 998001.0d;
    }

    private final boolean inside(List<Integer> e, List<Integer> b) {
        if (e.size() != 4 || b.size() != 4) {
            return false;
        }
        int x = (e.get(0).intValue() + e.get(2).intValue()) / 2;
        int y = (e.get(1).intValue() + e.get(3).intValue()) / 2;
        if (x <= b.get(2).intValue() && b.get(0).intValue() <= x) {
            return y <= b.get(3).intValue() && b.get(1).intValue() <= y;
        }
        return false;
    }
}
