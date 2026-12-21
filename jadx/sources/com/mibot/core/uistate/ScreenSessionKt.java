package com.mibot.core.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.verify.Grounding;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenSession.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002\u001a\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"MAX_ELEMENTS", "", "MAX_CHAIN_DIFFS", "INLINE_SETTLE_MS", "", "OCR_WAIT_MS", "OCR_WAIT_POOR_MS", "RECENT_SNAPSHOTS", "ISSUED_MEMORY", "LIMIT_TEXT_MAX", "inputFields", "Lcom/mibot/core/uistate/InputFields;", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "screenText", "", "observationText", OptionalModuleUtils.OCR, "", "Lcom/mibot/core/uistate/VisibleTextLine;", "toPx", "n", "size", "dialogJson", "Lkotlinx/serialization/json/JsonObject;", "d", "Lcom/mibot/core/uistate/PageDialog;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenSessionKt {
    private static final long INLINE_SETTLE_MS = 1500;
    private static final int ISSUED_MEMORY = 256;
    private static final int LIMIT_TEXT_MAX = 120;
    private static final int MAX_CHAIN_DIFFS = 5;
    public static final int MAX_ELEMENTS = 200;
    private static final long OCR_WAIT_MS = 2000;
    private static final long OCR_WAIT_POOR_MS = 5000;
    private static final int RECENT_SNAPSHOTS = 8;

    public static final InputFields inputFields(ScreenSnapshot s) {
        String strReplace$default;
        Object element$iv;
        String name;
        UiElement it;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it2 = (UiElement) element$iv$iv;
            if ((!it2.getEditable() || it2.getHint() || it2.getSecret() || StringsKt.isBlank(it2.getName())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable fields = (List) destination$iv$iv;
        Iterable $this$map$iv = fields;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it3 = (UiElement) item$iv$iv;
            destination$iv$iv2.add(StringsKt.replace$default(it3.getName(), '\n', ' ', false, 4, (Object) null));
        }
        ArrayList arrayList = (List) destination$iv$iv2;
        Iterable $this$firstOrNull$iv = fields;
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            strReplace$default = null;
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it4.next();
            it = (UiElement) element$iv;
        } while (!it.getFocused());
        UiElement uiElement = (UiElement) element$iv;
        if (uiElement != null && (name = uiElement.getName()) != null) {
            strReplace$default = StringsKt.replace$default(name, '\n', ' ', false, 4, (Object) null);
        }
        return new InputFields(arrayList, strReplace$default);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    public static final String screenText(ScreenSnapshot s) {
        String title;
        String where;
        PageDialog it;
        String it2;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        Iterator it3 = $this$filter$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv$iv = it3.next();
            UiElement it4 = (UiElement) element$iv$iv;
            if ((!it4.getMeaningful() || StringsKt.isBlank(it4.getName()) || it4.getSecret()) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(StringsKt.replace$default(((UiElement) item$iv$iv).getName(), '\n', ' ', false, 4, (Object) null));
        }
        List names = (List) destination$iv$iv2;
        WebInfo web = s.getWeb();
        String dialog = null;
        if (web == null || (it2 = web.getTitle()) == null) {
            title = null;
        } else {
            String it5 = !StringsKt.isBlank(it2) ? it2 : null;
            if (it5 != null) {
                title = "网页标题:" + StringsKt.replace$default(it5, '\n', ' ', false, 4, (Object) null);
            } else {
                title = null;
            }
        }
        WebInfo web2 = s.getWeb();
        if (web2 != null && (it = web2.getDialog()) != null) {
            dialog = "网页弹框(" + it.getKind() + "):" + StringsKt.replace$default(it.getMessage(), '\n', ' ', false, 4, (Object) null);
        }
        if (names.isEmpty() && title == null && dialog == null) {
            return "";
        }
        WebInfo it6 = s.getWeb();
        if (it6 == null || (where = "当前网页:" + it6.getUrl()) == null) {
            String packageName = s.getPackageName();
            if (packageName == null) {
                packageName = "未知";
            }
            where = Grounding.APP_HEADER + packageName;
        }
        return StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{where, title, dialog}), (Iterable) names), StringUtils.LF, null, null, 0, null, null, 62, null), 6000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String observationText(ScreenSnapshot s, List<VisibleTextLine> list) {
        String tree = screenText(s);
        if (list.isEmpty()) {
            return tree;
        }
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{tree, "屏幕可见文字(OCR):", CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.uistate.ScreenSessionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenSessionKt.observationText$lambda$9((VisibleTextLine) obj);
            }
        }, 30, null)});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p0 = (String) element$iv$iv;
            if (p0.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return StringsKt.take(CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null), 6000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence observationText$lambda$9(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static final int toPx(int n, int size) {
        return MathKt.roundToInt(((double) ((size - 1) * n)) / 999.0d);
    }

    public static final JsonObject dialogJson(PageDialog d) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "kind", d.getKind());
        JsonElementBuildersKt.put(builder$iv, "message", StringsKt.take(d.getMessage(), 500));
        String it = d.getDefaultText();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "defaultText", StringsKt.take(it, 500));
        }
        JsonElementBuildersKt.put(builder$iv, "hint", Feedback.INSTANCE.get("page_dialog"));
        return builder$iv.build();
    }
}
