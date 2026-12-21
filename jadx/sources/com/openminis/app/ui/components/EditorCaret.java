package com.openminis.app.ui.components;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DocumentEditorField.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007J\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/components/EditorCaret;", "", "<init>", "()V", "imeOverlap", "", "editorBottomInWindow", "", "windowHeight", "imeBottom", "editorHeight", "minVisible", "revealRect", "Landroidx/compose/ui/geometry/Rect;", "cursor", "margin", "clamp", "Landroidx/compose/ui/text/TextRange;", "selection", "length", "clamp-xdX6-G0", "(JI)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditorCaret {
    public static final int $stable = 0;
    public static final EditorCaret INSTANCE = new EditorCaret();

    private EditorCaret() {
    }

    public final int imeOverlap(float editorBottomInWindow, int windowHeight, int imeBottom, int editorHeight, int minVisible) {
        if (imeBottom <= 0 || windowHeight <= 0 || editorHeight <= 0) {
            return 0;
        }
        int keyboardTop = windowHeight - imeBottom;
        int covered = (int) (editorBottomInWindow - keyboardTop);
        return RangesKt.coerceIn(covered, 0, RangesKt.coerceAtLeast(editorHeight - minVisible, 0));
    }

    public final Rect revealRect(Rect cursor, float margin) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return new Rect(cursor.getLeft(), RangesKt.coerceAtLeast(cursor.getTop() - margin, 0.0f), cursor.getRight(), cursor.getBottom() + margin);
    }

    /* JADX INFO: renamed from: clamp-xdX6-G0, reason: not valid java name */
    public final long m11095clampxdX6G0(long selection, int length) {
        return TextRangeKt.TextRange(RangesKt.coerceIn(TextRange.m7380getStartimpl(selection), 0, length), RangesKt.coerceIn(TextRange.m7375getEndimpl(selection), 0, length));
    }
}
