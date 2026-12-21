package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageTapBand.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0007J)\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/UsageTapBand;", "", "<init>", "()V", "LINES", "", "endsWithText", "", "lastKind", "", "lastHasContent", "lastLineHeightPx", "", "lastLineTop", "lastLineBottom", "styleLineHeightPx", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)F", "band", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "anchorBottomPx", "(Ljava/lang/Float;F)Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageTapBand {
    public static final int $stable = 0;
    public static final UsageTapBand INSTANCE = new UsageTapBand();
    public static final int LINES = 5;

    private UsageTapBand() {
    }

    public final boolean endsWithText(String lastKind, boolean lastHasContent) {
        return Intrinsics.areEqual(lastKind, "text") && lastHasContent;
    }

    public final float lastLineHeightPx(Float lastLineTop, Float lastLineBottom, Float styleLineHeightPx) {
        float fFloatValue = 0.0f;
        float box = (lastLineTop == null || lastLineBottom == null) ? 0.0f : lastLineBottom.floatValue() - lastLineTop.floatValue();
        if (styleLineHeightPx != null) {
            float it = styleLineHeightPx.floatValue();
            Float f = (it > 0.0f ? 1 : (it == 0.0f ? 0 : -1)) > 0 ? styleLineHeightPx : null;
            if (f != null) {
                fFloatValue = f.floatValue();
            }
        }
        return Math.max(box, fFloatValue);
    }

    public final BlankTapGeometry.Band band(Float anchorBottomPx, float lastLineHeightPx) {
        if (anchorBottomPx == null || Float.isNaN(anchorBottomPx.floatValue()) || lastLineHeightPx <= 0.0f) {
            return BlankTapGeometry.Band.None.INSTANCE;
        }
        return new BlankTapGeometry.Band.Range(anchorBottomPx.floatValue() - (5 * lastLineHeightPx), anchorBottomPx.floatValue());
    }
}
