package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenText.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/uistate/ScreenText;", "", "<init>", "()V", "render", "", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "maxChars", "", "footer", "n", "line", "e", "Lcom/mibot/core/uistate/UiElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenText {
    public static final ScreenText INSTANCE = new ScreenText();

    private ScreenText() {
    }

    public static /* synthetic */ String render$default(ScreenText screenText, ScreenSnapshot screenSnapshot, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6000;
        }
        return screenText.render(screenSnapshot, i);
    }

    public final String render(ScreenSnapshot s, int maxChars) {
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((UiElement) element$iv$iv).getMeaningful()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(INSTANCE.line((UiElement) item$iv$iv, s));
        }
        List<String> lines = (List) destination$iv$iv2;
        StringBuilder out = new StringBuilder();
        int shown = 0;
        for (String l : lines) {
            int remaining = (lines.size() - shown) - 1;
            int reserve = remaining > 0 ? footer(remaining).length() + 1 : 0;
            if (out.length() + l.length() + 1 + reserve > maxChars) {
                break;
            }
            out.append(l).append('\n');
            shown++;
        }
        int hidden = lines.size() - shown;
        if (hidden > 0) {
            out.append(footer(hidden));
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String it = StringsKt.trimEnd(string, '\n');
        return it.length() > maxChars ? StringsKt.take(it, maxChars) : it;
    }

    private final String footer(int n) {
        return ToolTextTail.ELLIPSIS + n + " more nodes not shown; scroll or narrow the range";
    }

    private final String line(UiElement e, ScreenSnapshot s) {
        String name;
        if (StringsKt.isBlank(e.getName())) {
            name = "";
        } else {
            name = " \"" + StringsKt.replace$default(e.getName(), '\n', ' ', false, 4, (Object) null) + "\"";
        }
        return e.getRef() + StringUtils.SPACE + e.getRole() + name + (e.getHint() ? " hint" : "") + " (" + ScreenPortKt.normalize(e.getCenterX(), s.getWidth()) + "," + ScreenPortKt.normalize(e.getCenterY(), s.getHeight()) + ")";
    }
}
