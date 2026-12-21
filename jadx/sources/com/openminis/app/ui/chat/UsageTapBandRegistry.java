package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.window.reflection.WindowExtensionsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageTapBand.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0007J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000bJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000bJ\"\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u001bR*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\t\u001a>\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\u0005j\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/UsageTapBandRegistry;", "", "<init>", "()V", "lastRows", "Ljava/util/HashMap;", "", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Lkotlin/collections/HashMap;", "lastRowTexts", "Ljava/util/ArrayList;", "Lcom/openminis/app/ui/chat/UsageTapBandRegistry$TextNode;", "Lkotlin/collections/ArrayList;", "setLastRow", "", "messageId", "coords", "clearLastRow", "addText", "node", "removeText", "bandFor", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "row", "Lcom/openminis/app/ui/chat/UsageTapBandRow;", "tapped", "tappedLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "TextNode", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageTapBandRegistry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final HashMap<String, LayoutCoordinates> lastRows = new HashMap<>();
    private final HashMap<String, ArrayList<TextNode>> lastRowTexts = new HashMap<>();

    /* JADX INFO: compiled from: UsageTapBand.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/UsageTapBandRegistry$TextNode;", "", "coords", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroidx/compose/ui/text/TextLayoutResult;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getCoords", "()Lkotlin/jvm/functions/Function0;", "getLayout", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TextNode {
        public static final int $stable = 0;
        private final Function0<LayoutCoordinates> coords;
        private final Function0<TextLayoutResult> layout;

        /* JADX WARN: Multi-variable type inference failed */
        public TextNode(Function0<? extends LayoutCoordinates> coords, Function0<TextLayoutResult> layout) {
            Intrinsics.checkNotNullParameter(coords, "coords");
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.coords = coords;
            this.layout = layout;
        }

        public final Function0<LayoutCoordinates> getCoords() {
            return this.coords;
        }

        public final Function0<TextLayoutResult> getLayout() {
            return this.layout;
        }
    }

    public final void setLastRow(String messageId, LayoutCoordinates coords) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(coords, "coords");
        this.lastRows.put(messageId, coords);
    }

    public final void clearLastRow(String messageId, LayoutCoordinates coords) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (coords == null || this.lastRows.get(messageId) == coords) {
            this.lastRows.remove(messageId);
        }
    }

    public final void addText(String messageId, TextNode node) {
        ArrayList<TextNode> arrayList;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(node, "node");
        Map $this$getOrPut$iv = this.lastRowTexts;
        ArrayList<TextNode> arrayList2 = $this$getOrPut$iv.get(messageId);
        if (arrayList2 == null) {
            arrayList = new ArrayList<>();
            $this$getOrPut$iv.put(messageId, arrayList);
        } else {
            arrayList = arrayList2;
        }
        arrayList.add(node);
    }

    public final void removeText(String messageId, TextNode node) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(node, "node");
        ArrayList<TextNode> arrayList = this.lastRowTexts.get(messageId);
        if (arrayList == null) {
            return;
        }
        arrayList.remove(node);
        if (arrayList.isEmpty()) {
            this.lastRowTexts.remove(messageId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02a1 A[EDGE_INSN: B:127:0x02a1->B:94:0x02a1 BREAK  A[LOOP:1: B:66:0x01e8->B:99:0x02af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0284  */
    /* JADX WARN: Code duplicated, block: B:90:0x0294  */
    /* JADX WARN: Code duplicated, block: B:91:0x0299  */
    /* JADX WARN: Code duplicated, block: B:99:0x02af A[LOOP:1: B:66:0x01e8->B:99:0x02af, LOOP_END] */
    public final BlankTapGeometry.Band bandFor(UsageTapBandRow row, LayoutCoordinates tapped, TextLayoutResult tappedLayout) {
        Object objM13175constructorimpl;
        Object maxElem$iv;
        Object objM13175constructorimpl2;
        float maxValue$iv;
        float maxValue$iv2;
        Object objM13175constructorimpl3;
        Float fValueOf;
        float v$iv;
        float maxValue$iv3;
        Pair pair;
        Pair pair2;
        UsageTapBandRegistry usageTapBandRegistry = this;
        Intrinsics.checkNotNullParameter(tappedLayout, "tappedLayout");
        if (row == null || tapped == null || !tapped.isAttached()) {
            return BlankTapGeometry.Band.None.INSTANCE;
        }
        LayoutCoordinates it = usageTapBandRegistry.lastRows.get(row.getMessageId());
        if (it != null) {
            if (!it.isAttached()) {
                it = null;
            }
            if (it != null) {
                LayoutCoordinates last = it;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    long arg0$iv = last.mo6629getSizeYbymL2g();
                    float y$iv = (int) (arg0$iv & 4294967295L);
                    long v1$iv$iv = Float.floatToRawIntBits(0.0f);
                    long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                    long arg0$iv2 = tapped.mo6630localPositionOfR5De75A(last, Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)));
                    int bits$iv$iv$iv = (int) (arg0$iv2 & 4294967295L);
                    objM13175constructorimpl = Result.m13175constructorimpl(Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                Float f = (Float) objM13175constructorimpl;
                if (f == null) {
                    return BlankTapGeometry.Band.None.INSTANCE;
                }
                float anchorBottom = f.floatValue();
                Iterable iterable = (ArrayList) usageTapBandRegistry.lastRowTexts.get(row.getMessageId());
                if (iterable != null) {
                    Iterable $this$mapNotNull$iv = iterable;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        TextNode n = (TextNode) element$iv$iv$iv;
                        LayoutCoordinates it2 = n.getCoords().invoke();
                        if (it2 == null) {
                            pair2 = null;
                        } else {
                            if (!it2.isAttached()) {
                                it2 = null;
                            }
                            if (it2 != null) {
                                LayoutCoordinates c = it2;
                                TextLayoutResult l = n.getLayout().invoke();
                                pair2 = l != null ? TuplesKt.to(c, l) : null;
                            } else {
                                pair2 = null;
                            }
                        }
                        if (pair2 != null) {
                            destination$iv$iv.add(pair2);
                        }
                        $this$mapNotNull$iv = $this$mapNotNull$iv;
                    }
                    Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
                    Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                    if (iterator$iv.hasNext()) {
                        maxElem$iv = iterator$iv.next();
                        if (iterator$iv.hasNext()) {
                            LayoutCoordinates c2 = (LayoutCoordinates) ((Pair) maxElem$iv).component1();
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                long arg0$iv3 = c2.mo6629getSizeYbymL2g();
                                float y$iv2 = (int) (arg0$iv3 & 4294967295L);
                                try {
                                    long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
                                    long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                                    long arg0$iv4 = tapped.mo6630localPositionOfR5De75A(c2, Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
                                    int bits$iv$iv$iv2 = (int) (arg0$iv4 & 4294967295L);
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv2)));
                                    while (true) {
                                        Object e$iv = iterator$iv.next();
                                        LayoutCoordinates c3 = (LayoutCoordinates) ((Pair) e$iv).component1();
                                        try {
                                            Result.Companion companion4 = Result.INSTANCE;
                                            long arg0$iv5 = c3.mo6629getSizeYbymL2g();
                                            maxValue$iv2 = maxValue$iv;
                                            float y$iv3 = (int) (arg0$iv5 & 4294967295L);
                                            try {
                                                long v1$iv$iv3 = Float.floatToRawIntBits(0.0f);
                                                long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
                                                try {
                                                    long arg0$iv6 = tapped.mo6630localPositionOfR5De75A(c3, Offset.m4951constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)));
                                                    int bits$iv$iv$iv3 = (int) (arg0$iv6 & 4294967295L);
                                                    try {
                                                        objM13175constructorimpl3 = Result.m13175constructorimpl(Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv3)));
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        Result.Companion companion5 = Result.INSTANCE;
                                                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    Result.Companion companion6 = Result.INSTANCE;
                                                    objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                    fValueOf = Float.valueOf(Float.NEGATIVE_INFINITY);
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                                                        objM13175constructorimpl3 = fValueOf;
                                                    }
                                                    v$iv = ((Number) objM13175constructorimpl3).floatValue();
                                                    maxValue$iv3 = maxValue$iv2;
                                                    if (Float.compare(maxValue$iv3, v$iv) < 0) {
                                                        maxElem$iv = e$iv;
                                                        maxValue$iv = v$iv;
                                                    } else {
                                                        maxValue$iv = maxValue$iv3;
                                                    }
                                                    if (!iterator$iv.hasNext()) {
                                                        break;
                                                        pair = (Pair) maxElem$iv;
                                                        TextLayoutResult unitLayout = pair != null ? tappedLayout : tappedLayout;
                                                        return UsageTapBand.INSTANCE.band(Float.valueOf(anchorBottom), INSTANCE.lastLineHeightPx(unitLayout));
                                                    }
                                                    usageTapBandRegistry = this;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            maxValue$iv2 = maxValue$iv;
                                        }
                                        fValueOf = Float.valueOf(Float.NEGATIVE_INFINITY);
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                                            objM13175constructorimpl3 = fValueOf;
                                        }
                                        v$iv = ((Number) objM13175constructorimpl3).floatValue();
                                        maxValue$iv3 = maxValue$iv2;
                                        if (Float.compare(maxValue$iv3, v$iv) < 0) {
                                            maxElem$iv = e$iv;
                                            maxValue$iv = v$iv;
                                        } else {
                                            maxValue$iv = maxValue$iv3;
                                        }
                                        if (!iterator$iv.hasNext()) {
                                            break;
                                        }
                                        usageTapBandRegistry = this;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    Result.Companion companion7 = Result.INSTANCE;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                            Float fValueOf2 = Float.valueOf(Float.NEGATIVE_INFINITY);
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = fValueOf2;
                            }
                            maxValue$iv = ((Number) objM13175constructorimpl2).floatValue();
                        }
                    } else {
                        maxElem$iv = null;
                    }
                    pair = (Pair) maxElem$iv;
                    if (pair != null || (unitLayout = (TextLayoutResult) pair.getSecond()) == null) {
                    }
                    return UsageTapBand.INSTANCE.band(Float.valueOf(anchorBottom), INSTANCE.lastLineHeightPx(unitLayout));
                }
                return UsageTapBand.INSTANCE.band(Float.valueOf(anchorBottom), INSTANCE.lastLineHeightPx(unitLayout));
            }
        }
        return BlankTapGeometry.Band.None.INSTANCE;
    }

    /* JADX INFO: compiled from: UsageTapBand.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/UsageTapBandRegistry$Companion;", "", "<init>", "()V", "lastLineHeightPx", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroidx/compose/ui/text/TextLayoutResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float lastLineHeightPx(TextLayoutResult layout) {
            Float stylePx;
            Intrinsics.checkNotNullParameter(layout, "layout");
            int last = layout.getLineCount() - 1;
            long style = layout.getLayoutInput().getStyle().m7419getLineHeightXSAIIZE();
            if ((TextUnit.m8138getRawTypeimpl(style) == 0) || !TextUnit.m8143isSpimpl(style)) {
                stylePx = null;
            } else {
                Density $this$lastLineHeightPx_u24lambda_u240 = layout.getLayoutInput().getDensity();
                stylePx = Float.valueOf($this$lastLineHeightPx_u24lambda_u240.mo421toPxR2X_6o(style));
            }
            return UsageTapBand.INSTANCE.lastLineHeightPx(last >= 0 ? Float.valueOf(layout.getLineTop(last)) : null, last >= 0 ? Float.valueOf(layout.getLineBottom(last)) : null, stylePx);
        }
    }
}
