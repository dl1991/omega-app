package com.mibot.cap.phone.a11y;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.mibot.core.cap.phone.WheelMath;
import com.mibot.core.uistate.AccuracyKt;
import com.mibot.core.uistate.ElementLocator;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.uistate.UiTreeNode;
import com.mibot.core.uistate.UiWindowTree;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenReader.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ$\u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010!\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0002J\u0014\u0010#\u001a\u00020$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0014\u0010/\u001a\u0004\u0018\u00010\u000f2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0002J-\u00103\u001a\u00020$2\u0006\u00104\u001a\u00020$2\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000106\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenReader;", "", "<init>", "()V", "MIN_SIZE", "", "MAX_DEPTH", "AGGREGATE_MAX", "SKIPPED_TYPES", "", "contentWindows", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "windows", "topPackage", "", "read", "Lcom/mibot/cap/phone/a11y/ScreenRead;", "width", "height", "locatorOf", "Lcom/mibot/core/uistate/ElementLocator;", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "isWheel", "", "isList", "inList", "clip", "", "rect", "Landroid/graphics/Rect;", "roleOf", "labelOf", "own", "hash", "", "uiStates", "states", "ownLabel", "showingHint", "placeholderOf", "canSetText", "fieldText", "placeholder", "typing", "descendantLabel", "readableResourceId", "id", "FNV_OFFSET", "FNV_PRIME", "mix", "h0", "parts", "", "(J[Ljava/lang/Object;)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenReader {
    private static final int AGGREGATE_MAX = 60;
    private static final long FNV_OFFSET = -3750763034362895579L;
    private static final long FNV_PRIME = 1099511628211L;
    private static final int MAX_DEPTH = 80;
    private static final int MIN_SIZE = 5;
    public static final ScreenReader INSTANCE = new ScreenReader();
    private static final Set<Integer> SKIPPED_TYPES = SetsKt.setOf((Object[]) new Integer[]{2, 4, 6, 5});
    public static final int $stable = 8;

    private ScreenReader() {
    }

    public final List<AccessibilityWindowInfo> contentWindows(List<AccessibilityWindowInfo> windows) {
        Intrinsics.checkNotNullParameter(windows, "windows");
        List<AccessibilityWindowInfo> $this$filter$iv = windows;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv$iv;
            if (!SKIPPED_TYPES.contains(Integer.valueOf(it.getType()))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.ScreenReader$contentWindows$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) t2;
                AccessibilityWindowInfo it3 = (AccessibilityWindowInfo) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it2.getLayer()), Integer.valueOf(it3.getLayer()));
            }
        });
    }

    public final String topPackage(List<AccessibilityWindowInfo> windows) {
        String string;
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(windows, "windows");
        Iterable $this$filter$iv = contentWindows(windows);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv$iv;
            if (it.getType() == 1) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterator it2 = ((List) destination$iv$iv).iterator();
        do {
            string = null;
            if (!it2.hasNext()) {
                break;
            }
            AccessibilityWindowInfo it3 = (AccessibilityWindowInfo) it2.next();
            AccessibilityNodeInfo root = it3.getRoot();
            if (root != null && (packageName = root.getPackageName()) != null) {
                string = packageName.toString();
            }
        } while (string == null);
        return string;
    }

    public final ScreenRead read(List<AccessibilityWindowInfo> windows, int width, int height) {
        boolean z;
        boolean z2;
        String str;
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(windows, "windows");
        List content = contentWindows(windows);
        List entries = new ArrayList();
        List texts = new ArrayList();
        HashSet seen = new HashSet();
        Ref.LongRef hash = new Ref.LongRef();
        hash.element = FNV_OFFSET;
        Ref.BooleanRef password = new Ref.BooleanRef();
        Ref.ObjectRef lastLabel = new Ref.ObjectRef();
        Rect rect = new Rect();
        List $this$map$iv = content;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object item$iv$iv : $this$map$iv) {
            AccessibilityWindowInfo w = (AccessibilityWindowInfo) item$iv$iv;
            AccessibilityNodeInfo root = w.getRoot();
            int id = w.getId();
            switch (w.getType()) {
                case 1:
                    str = "application";
                    break;
                case 2:
                default:
                    str = "other";
                    break;
                case 3:
                    str = "system";
                    break;
            }
            int layer = w.getLayer();
            CharSequence title = w.getTitle();
            List<UiTreeNode> list = null;
            String string = title != null ? title.toString() : null;
            String string2 = (root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString();
            boolean zIsActive = w.isActive();
            boolean zIsFocused = w.isFocused();
            if (root != null) {
                list = read$visit(rect, hash, password, texts, width, height, seen, entries, lastLabel, root, 0, false);
            }
            List<UiTreeNode> listEmptyList = list == null ? CollectionsKt.emptyList() : list;
            Collection destination$iv$iv3 = destination$iv$iv2;
            destination$iv$iv3.add(new UiWindowTree(id, str, layer, string, string2, zIsActive, zIsFocused, listEmptyList));
            password = password;
            destination$iv$iv2 = destination$iv$iv3;
            $this$map$iv = $this$map$iv;
        }
        List trees = (List) destination$iv$iv2;
        long j = hash.element;
        boolean z3 = password.element;
        List $this$any$iv = content;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv;
                    if (it2.getType() == 1 && it2.getRoot() != null) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        }
        List $this$any$iv2 = content;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z2 = false;
        } else {
            for (Object element$iv2 : $this$any$iv2) {
                List content2 = content;
                if (((AccessibilityWindowInfo) element$iv2).getType() == 1) {
                    z2 = true;
                } else {
                    content = content2;
                }
            }
            z2 = false;
        }
        return new ScreenRead(entries, j, texts, z3, z, topPackage(windows), trees, z2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027e  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v20, types: [T, java.lang.String] */
    private static final List<UiTreeNode> read$visit(Rect rect, Ref.LongRef hash, Ref.BooleanRef password, List<String> list, int $width, int $height, HashSet<String> hashSet, List<NodeEntry> list2, Ref.ObjectRef<String> objectRef, AccessibilityNodeInfo n, int depth, boolean inList) {
        List clippedBounds;
        String ref;
        String str;
        String str2;
        String it;
        String it2;
        String it3;
        List $this$read_u24visit_u24lambda_u247;
        String own;
        String str3;
        boolean z;
        boolean z2;
        String string;
        CharSequence hintText;
        String string2;
        String string3;
        String string4;
        String string5;
        AccessibilityNodeInfo accessibilityNodeInfo = n;
        int i = depth;
        if (i > 80) {
            return CollectionsKt.emptyList();
        }
        boolean visible = n.isVisibleToUser();
        boolean editable = visible && INSTANCE.canSetText(accessibilityNodeInfo);
        List clippedBounds2 = CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0});
        if (visible) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
            hash.element = INSTANCE.mix(hash.element, n.getClassName(), n.getText(), n.getContentDescription(), rect.flattenToString(), INSTANCE.states(accessibilityNodeInfo));
            if (n.isPassword()) {
                password.element = true;
            }
            if (n.isPassword()) {
                CharSequence hintText2 = n.getHintText();
                if (hintText2 == null || (string4 = hintText2.toString()) == null || (string5 = StringsKt.trim((CharSequence) string4).toString()) == null) {
                    own = null;
                } else {
                    String str4 = string5;
                    if (str4.length() == 0) {
                        str4 = null;
                    }
                    own = str4;
                }
            } else {
                own = INSTANCE.ownLabel(accessibilityNodeInfo);
            }
            if (own != null) {
                String p0 = own;
                Boolean.valueOf(list.add(p0));
            }
            INSTANCE.clip(rect, $width, $height);
            List clippedBounds3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(rect.left, $width)), Integer.valueOf(ScreenPortKt.normalize(rect.top, $height)), Integer.valueOf(ScreenPortKt.normalize(rect.right, $width)), Integer.valueOf(ScreenPortKt.normalize(rect.bottom, $height))});
            boolean usable = rect.width() >= 5 && rect.height() >= 5;
            boolean interactive = n.isClickable() || editable || n.isScrollable();
            if (!usable) {
                clippedBounds = clippedBounds3;
            } else if (own != null || interactive) {
                ?? LabelOf = INSTANCE.labelOf(accessibilityNodeInfo, own);
                String role = INSTANCE.roleOf(accessibilityNodeInfo);
                clippedBounds = clippedBounds3;
                if (hashSet.add(role + "|" + ((String) LabelOf) + "|" + rect.flattenToString())) {
                    String id = "@e" + (list2.size() + 1);
                    String rid = n.getViewIdResourceName();
                    int iCenterX = rect.centerX();
                    int iCenterY = rect.centerY();
                    ref = id;
                    List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(rect.left, $width)), Integer.valueOf(ScreenPortKt.normalize(rect.top, $height)), Integer.valueOf(ScreenPortKt.normalize(rect.right, $width)), Integer.valueOf(ScreenPortKt.normalize(rect.bottom, $height))});
                    String str5 = ((((CharSequence) LabelOf).length() == 0) || editable) ? INSTANCE.readableResourceId(rid) : null;
                    boolean zIsClickable = n.isClickable();
                    boolean zIsScrollable = n.isScrollable();
                    boolean z3 = own != null && INSTANCE.showingHint(accessibilityNodeInfo);
                    boolean zIsFocused = n.isFocused();
                    boolean zIsPassword = n.isPassword();
                    if (!editable || (hintText = n.getHintText()) == null || (string2 = hintText.toString()) == null || (string3 = StringsKt.trim((CharSequence) string2).toString()) == null) {
                        str3 = null;
                    } else {
                        String str6 = string3;
                        if (str6.length() == 0) {
                            str6 = null;
                        }
                        str3 = str6;
                    }
                    if (editable) {
                        CharSequence className = n.getClassName();
                        if (className == null || (string = className.toString()) == null) {
                            z2 = true;
                        } else {
                            z2 = true;
                            boolean z4 = StringsKt.contains((CharSequence) string, (CharSequence) "Search", true);
                            boolean z5 = z4 ? z2 : false;
                            UiElement element = new UiElement(id, role, LabelOf, iCenterX, iCenterY, listListOf, str5, zIsClickable, editable, zIsScrollable, z3, zIsFocused, null, zIsPassword, str3, z5, INSTANCE.uiStates(accessibilityNodeInfo), 4096, null);
                            ElementLocator locator = new ElementLocator(role, LabelOf, rid, rect.centerX(), rect.centerY(), objectRef.element, element.getHint(), inList);
                            list2.add(new NodeEntry(element, locator, accessibilityNodeInfo));
                            if (((CharSequence) LabelOf).length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                objectRef.element = LabelOf;
                            }
                        }
                        if (z4) {
                        }
                        UiElement element2 = new UiElement(id, role, LabelOf, iCenterX, iCenterY, listListOf, str5, zIsClickable, editable, zIsScrollable, z3, zIsFocused, null, zIsPassword, str3, z5, INSTANCE.uiStates(accessibilityNodeInfo), 4096, null);
                        ElementLocator locator2 = new ElementLocator(role, LabelOf, rid, rect.centerX(), rect.centerY(), objectRef.element, element2.getHint(), inList);
                        list2.add(new NodeEntry(element2, locator2, accessibilityNodeInfo));
                        if (((CharSequence) LabelOf).length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            objectRef.element = LabelOf;
                        }
                    }
                    UiElement element3 = new UiElement(id, role, LabelOf, iCenterX, iCenterY, listListOf, str5, zIsClickable, editable, zIsScrollable, z3, zIsFocused, null, zIsPassword, str3, z5, INSTANCE.uiStates(accessibilityNodeInfo), 4096, null);
                    ElementLocator locator3 = new ElementLocator(role, LabelOf, rid, rect.centerX(), rect.centerY(), objectRef.element, element3.getHint(), inList);
                    list2.add(new NodeEntry(element3, locator3, accessibilityNodeInfo));
                    if (((CharSequence) LabelOf).length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        objectRef.element = LabelOf;
                    }
                }
            } else {
                clippedBounds = clippedBounds3;
            }
            ref = null;
        } else {
            clippedBounds = clippedBounds2;
            ref = null;
        }
        boolean childrenInList = inList || INSTANCE.isList(accessibilityNodeInfo);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List $this$read_u24visit_u24lambda_u248 = listCreateListBuilder;
        int i2 = 0;
        for (int childCount = n.getChildCount(); i2 < childCount; childCount = childCount) {
            AccessibilityNodeInfo it4 = accessibilityNodeInfo.getChild(i2);
            if (it4 != null) {
                $this$read_u24visit_u24lambda_u247 = $this$read_u24visit_u24lambda_u248;
                Boolean.valueOf($this$read_u24visit_u24lambda_u247.addAll(read$visit(rect, hash, password, list, $width, $height, hashSet, list2, objectRef, it4, i + 1, childrenInList)));
            } else {
                $this$read_u24visit_u24lambda_u247 = $this$read_u24visit_u24lambda_u248;
            }
            i2++;
            i = depth;
            $this$read_u24visit_u24lambda_u248 = $this$read_u24visit_u24lambda_u247;
            accessibilityNodeInfo = accessibilityNodeInfo;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
        List<UiTreeNode> listBuild = CollectionsKt.build(listCreateListBuilder);
        if (!visible) {
            return listBuild;
        }
        String strRoleOf = INSTANCE.roleOf(accessibilityNodeInfo2);
        CharSequence text = n.getText();
        if (text == null || (it3 = text.toString()) == null) {
            str = null;
        } else if (n.isPassword() || StringsKt.isBlank(it3)) {
            str = null;
        } else {
            str = it3;
        }
        CharSequence contentDescription = n.getContentDescription();
        if (contentDescription == null || (it2 = contentDescription.toString()) == null) {
            str2 = null;
        } else if (n.isPassword() || StringsKt.isBlank(it2)) {
            str2 = null;
        } else {
            str2 = it2;
        }
        CharSequence hintText3 = n.getHintText();
        return CollectionsKt.listOf(new UiTreeNode(strRoleOf, clippedBounds, ref, str, str2, (hintText3 == null || (it = hintText3.toString()) == null || StringsKt.isBlank(it)) ? null : it, n.getViewIdResourceName(), n.isClickable(), editable, n.isScrollable(), n.isCheckable(), n.isChecked(), n.isSelected(), n.isEnabled(), n.isFocused(), n.isPassword(), INSTANCE.isWheel(accessibilityNodeInfo2), listBuild));
    }

    public final ElementLocator locatorOf(AccessibilityNodeInfo n, int width, int height) {
        Intrinsics.checkNotNullParameter(n, "n");
        if (!n.isVisibleToUser()) {
            return null;
        }
        Rect rect = new Rect();
        n.getBoundsInScreen(rect);
        clip(rect, width, height);
        if (rect.width() < 5 || rect.height() < 5) {
            return null;
        }
        String own = ownLabel(n);
        return new ElementLocator(roleOf(n), labelOf(n, own), n.getViewIdResourceName(), rect.centerX(), rect.centerY(), null, own != null && showingHint(n), inList(n));
    }

    public final boolean isWheel(AccessibilityNodeInfo n) {
        AccessibilityNodeInfo p0;
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence className = n.getClassName();
        String str = null;
        if ((className == null || (string = className.toString()) == null || !StringsKt.endsWith$default(string, "NumberPicker", false, 2, (Object) null)) ? false : true) {
            return true;
        }
        if (n.isScrollable()) {
            int childCount = n.getChildCount();
            if (3 <= childCount && childCount < 13) {
                Rect box = new Rect();
                n.getBoundsInScreen(box);
                Rect r = new Rect();
                Iterable items = (List) new ArrayList();
                int i = 0;
                int childCount2 = n.getChildCount();
                while (i < childCount2) {
                    AccessibilityNodeInfo c = n.getChild(i);
                    if (c != null && c.isVisibleToUser()) {
                        String strOwnLabel = ownLabel(c);
                        if (strOwnLabel == null) {
                            AccessibilityNodeInfo accessibilityNodeInfo = c.getChildCount() == 1 ? c : str;
                            strOwnLabel = (accessibilityNodeInfo == null || (p0 = accessibilityNodeInfo.getChild(0)) == null) ? str : ownLabel(p0);
                            if (strOwnLabel == null) {
                                return false;
                            }
                        }
                        String label = strOwnLabel;
                        c.getBoundsInScreen(r);
                        ((Collection) items).add(new WheelMath.Item(label, r.centerX(), r.centerY(), false, 0, 24, null));
                    }
                    i++;
                    str = null;
                }
                WheelMath wheelMath = WheelMath.INSTANCE;
                Iterable $this$sortedBy$iv = items;
                List<WheelMath.Item> listSortedWith = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.ScreenReader$isWheel$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        WheelMath.Item it = (WheelMath.Item) t;
                        WheelMath.Item it2 = (WheelMath.Item) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(it.getCenterY()), Integer.valueOf(it2.getCenterY()));
                    }
                });
                int $i$f$sortedBy = box.left;
                return wheelMath.looksLikeWheel(listSortedWith, $i$f$sortedBy, box.right);
            }
        }
        return false;
    }

    private final boolean isList(AccessibilityNodeInfo n) {
        String cls;
        if (n.getCollectionInfo() != null) {
            return true;
        }
        CharSequence className = n.getClassName();
        if (className == null || (cls = className.toString()) == null) {
            return false;
        }
        return StringsKt.endsWith$default(cls, "RecyclerView", false, 2, (Object) null) || StringsKt.endsWith$default(cls, "ListView", false, 2, (Object) null) || StringsKt.endsWith$default(cls, "GridView", false, 2, (Object) null);
    }

    private final boolean inList(AccessibilityNodeInfo n) {
        AccessibilityNodeInfo p = n.getParent();
        int depth = 0;
        while (p != null) {
            int depth2 = depth + 1;
            if (depth < 80) {
                if (isList(p)) {
                    return true;
                }
                p = p.getParent();
                depth = depth2;
            } else {
                return false;
            }
        }
        return false;
    }

    private final void clip(Rect rect, int width, int height) {
        if (!rect.intersect(0, 0, width, height)) {
            rect.setEmpty();
        }
    }

    private final String roleOf(AccessibilityNodeInfo n) {
        String string;
        CharSequence className = n.getClassName();
        if (className != null && (string = className.toString()) != null) {
            String str = null;
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null);
            if (strSubstringAfterLast$default != null) {
                String str2 = strSubstringAfterLast$default;
                if (!(str2.length() == 0)) {
                    str = str2;
                }
                String str3 = str;
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return "View";
    }

    private final String labelOf(AccessibilityNodeInfo n, String own) {
        if (own == null) {
            return n.isClickable() ? descendantLabel(n) : "";
        }
        return own;
    }

    public final long hash(List<AccessibilityWindowInfo> windows) {
        Intrinsics.checkNotNullParameter(windows, "windows");
        Ref.LongRef hash = new Ref.LongRef();
        hash.element = FNV_OFFSET;
        Rect rect = new Rect();
        for (AccessibilityWindowInfo w : contentWindows(windows)) {
            AccessibilityNodeInfo it = w.getRoot();
            if (it != null) {
                hash$visit$22(rect, hash, it, 0);
            }
        }
        return hash.element;
    }

    private static final void hash$visit$22(Rect rect, Ref.LongRef hash, AccessibilityNodeInfo n, int depth) {
        if (depth > 80) {
            return;
        }
        if (n.isVisibleToUser()) {
            n.getBoundsInScreen(rect);
            hash.element = INSTANCE.mix(hash.element, n.getClassName(), n.getText(), n.getContentDescription(), rect.flattenToString(), INSTANCE.states(n));
        }
        int childCount = n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo it = n.getChild(i);
            if (it != null) {
                hash$visit$22(rect, hash, it, depth + 1);
            }
        }
    }

    private final Set<String> uiStates(AccessibilityNodeInfo n) {
        Set $this$uiStates_u24lambda_u2424 = SetsKt.createSetBuilder();
        if (n.isChecked()) {
            $this$uiStates_u24lambda_u2424.add(UiStates.CHECKED);
        }
        if (n.isSelected()) {
            $this$uiStates_u24lambda_u2424.add(UiStates.SELECTED);
        }
        if (!n.isEnabled()) {
            $this$uiStates_u24lambda_u2424.add(UiStates.DISABLED);
        }
        return SetsKt.build($this$uiStates_u24lambda_u2424);
    }

    private final String states(AccessibilityNodeInfo n) {
        return n.isChecked() + n.isSelected() + n.isEnabled() + n.isFocused() + n.getTextSelectionStart() + ":" + n.getTextSelectionEnd();
    }

    public final String ownLabel(AccessibilityNodeInfo n) {
        String string;
        String string2;
        String string3;
        String string4;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence text = n.getText();
        String str = null;
        String text2 = (text == null || (string4 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string4).toString();
        String str2 = text2;
        if (!(str2 == null || str2.length() == 0)) {
            return text2;
        }
        CharSequence contentDescription = n.getContentDescription();
        String desc = (contentDescription == null || (string3 = contentDescription.toString()) == null) ? null : StringsKt.trim((CharSequence) string3).toString();
        String str3 = desc;
        if (!(str3 == null || str3.length() == 0)) {
            return desc;
        }
        CharSequence hintText = n.getHintText();
        if (hintText == null || (string = hintText.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null) {
            return null;
        }
        String str4 = string2;
        if (!(str4.length() == 0)) {
            str = str4;
        }
        return str;
    }

    private final boolean showingHint(AccessibilityNodeInfo n) {
        String string;
        String string2;
        if (n.isShowingHintText()) {
            return true;
        }
        CharSequence hintText = n.getHintText();
        String text = null;
        String hint = (hintText == null || (string2 = hintText.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
        String str = hint;
        if (str == null || str.length() == 0) {
            return false;
        }
        CharSequence text2 = n.getText();
        if (text2 != null && (string = text2.toString()) != null) {
            text = StringsKt.trim((CharSequence) string).toString();
        }
        String str2 = text;
        if (!(str2 == null || str2.length() == 0)) {
            return Intrinsics.areEqual(text, hint);
        }
        CharSequence contentDescription = n.getContentDescription();
        return contentDescription == null || StringsKt.isBlank(contentDescription);
    }

    public final String placeholderOf(AccessibilityNodeInfo n) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(n, "n");
        if (!showingHint(n)) {
            return null;
        }
        CharSequence text = n.getText();
        if (text != null && (string2 = text.toString()) != null && (string3 = StringsKt.trim((CharSequence) string2).toString()) != null) {
            String str = string3;
            if (str.length() == 0) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                return str2;
            }
        }
        CharSequence hintText = n.getHintText();
        if (hintText == null || (string = hintText.toString()) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) string).toString();
    }

    public final boolean canSetText(AccessibilityNodeInfo n) {
        boolean z;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isEditable()) {
            return true;
        }
        Iterable actionList = n.getActionList();
        Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
        Iterable $this$any$iv = actionList;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                AccessibilityNodeInfo.AccessibilityAction it = (AccessibilityNodeInfo.AccessibilityAction) element$iv;
                if (it.getId() == 2097152) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static /* synthetic */ String fieldText$default(ScreenReader screenReader, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return screenReader.fieldText(accessibilityNodeInfo, str, str2);
    }

    public final String fieldText(AccessibilityNodeInfo n, String placeholder, String typing) {
        CharSequence text;
        String text2;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isPassword()) {
            return null;
        }
        if (n.isShowingHintText() || (text = n.getText()) == null || (text2 = text.toString()) == null) {
            return "";
        }
        String shown = StringsKt.trim((CharSequence) text2).toString();
        if (typing != null && Intrinsics.areEqual(shown, StringsKt.trim((CharSequence) typing).toString())) {
            return text2;
        }
        if (showingHint(n) || (placeholder != null && Intrinsics.areEqual(shown, placeholder))) {
            return "";
        }
        if (AccuracyKt.ambiguousFieldReadback(shown, placeholder, typing)) {
            return null;
        }
        return text2;
    }

    private final String descendantLabel(AccessibilityNodeInfo n) {
        List parts = new ArrayList();
        descendantLabel$walk(parts, n, 0);
        String joined = CollectionsKt.joinToString$default(parts, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (joined.length() <= 60) {
            return joined;
        }
        return StringsKt.take(joined, 60) + ToolTextTail.ELLIPSIS;
    }

    private static final void descendantLabel$walk(List<String> list, AccessibilityNodeInfo c, int depth) {
        if (depth > 6 || CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, null, 62, null).length() > 60) {
            return;
        }
        int childCount = c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = c.getChild(i);
            if (child != null && child.isVisibleToUser()) {
                String it = INSTANCE.ownLabel(child);
                if (it != null && !list.contains(it)) {
                    list.add(it);
                }
                descendantLabel$walk(list, child, depth + 1);
            }
        }
    }

    private final String readableResourceId(String id) {
        String strSubstringAfterLast$default;
        if (id == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null) {
            return null;
        }
        if (new Regex("^[A-Za-z0-9_]{4,}$").matches(strSubstringAfterLast$default) && new Regex("[A-Za-z]{3}").containsMatchIn(strSubstringAfterLast$default)) {
            return strSubstringAfterLast$default;
        }
        return null;
    }

    private final long mix(long h0, Object... parts) {
        String s;
        long h = h0;
        for (Object p : parts) {
            if (p == null || (s = p.toString()) == null) {
                s = "\u0000";
            }
            int length = s.length();
            for (int i = 0; i < length; i++) {
                char c = s.charAt(i);
                h = (((long) c) ^ h) * FNV_PRIME;
            }
            h = (31 ^ h) * FNV_PRIME;
        }
        return h;
    }
}
