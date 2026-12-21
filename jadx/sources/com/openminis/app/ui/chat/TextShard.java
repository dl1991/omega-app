package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010!¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/TextShard;", "", "id", "Lcom/openminis/app/ui/chat/TextShardId;", "plainText", "", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "positionInWindow", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Offset;", "sizePx", "Landroidx/compose/ui/unit/IntSize;", "renderedToRawOffset", "Lkotlin/Function1;", "", "rawMarkdown", "isAtomicUnit", "", "<init>", "(Lcom/openminis/app/ui/chat/TextShardId;Ljava/lang/String;Landroidx/compose/ui/text/TextLayoutResult;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Z)V", "getId", "()Lcom/openminis/app/ui/chat/TextShardId;", "getPlainText", "()Ljava/lang/String;", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "getPositionInWindow", "()Lkotlin/jvm/functions/Function0;", "getSizePx", "getRenderedToRawOffset", "()Lkotlin/jvm/functions/Function1;", "getRawMarkdown", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextShard {
    public static final int $stable = TextLayoutResult.$stable;
    private final TextShardId id;
    private final boolean isAtomicUnit;
    private final String plainText;
    private final Function0<Offset> positionInWindow;
    private final String rawMarkdown;
    private final Function1<Integer, Integer> renderedToRawOffset;
    private final Function0<IntSize> sizePx;
    private final TextLayoutResult textLayoutResult;

    /* JADX WARN: Multi-variable type inference failed */
    public TextShard(TextShardId id, String plainText, TextLayoutResult textLayoutResult, Function0<Offset> positionInWindow, Function0<IntSize> sizePx, Function1<? super Integer, Integer> function1, String rawMarkdown, boolean isAtomicUnit) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        Intrinsics.checkNotNullParameter(positionInWindow, "positionInWindow");
        Intrinsics.checkNotNullParameter(sizePx, "sizePx");
        this.id = id;
        this.plainText = plainText;
        this.textLayoutResult = textLayoutResult;
        this.positionInWindow = positionInWindow;
        this.sizePx = sizePx;
        this.renderedToRawOffset = function1;
        this.rawMarkdown = rawMarkdown;
        this.isAtomicUnit = isAtomicUnit;
    }

    public /* synthetic */ TextShard(TextShardId textShardId, String str, TextLayoutResult textLayoutResult, Function0 function0, Function0 function1, Function1 function2, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textShardId, str, textLayoutResult, function0, function1, (i & 32) != 0 ? null : function2, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? false : z);
    }

    public final TextShardId getId() {
        return this.id;
    }

    public final String getPlainText() {
        return this.plainText;
    }

    public final TextLayoutResult getTextLayoutResult() {
        return this.textLayoutResult;
    }

    public final Function0<Offset> getPositionInWindow() {
        return this.positionInWindow;
    }

    public final Function0<IntSize> getSizePx() {
        return this.sizePx;
    }

    public final Function1<Integer, Integer> getRenderedToRawOffset() {
        return this.renderedToRawOffset;
    }

    public final String getRawMarkdown() {
        return this.rawMarkdown;
    }

    /* JADX INFO: renamed from: isAtomicUnit, reason: from getter */
    public final boolean getIsAtomicUnit() {
        return this.isAtomicUnit;
    }
}
