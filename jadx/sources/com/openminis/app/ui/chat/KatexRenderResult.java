package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KatexWebViewPool.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/KatexRenderResult;", "", "bitmap", "Landroid/graphics/Bitmap;", "size", "Landroidx/compose/ui/unit/IntSize;", "<init>", "(Landroid/graphics/Bitmap;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getSize-YbymL2g", "()J", "J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KatexRenderResult {
    public static final int $stable = 8;
    private final Bitmap bitmap;
    private final long size;

    public /* synthetic */ KatexRenderResult(Bitmap bitmap, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, j);
    }

    private KatexRenderResult(Bitmap bitmap, long size) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.size = size;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name and from getter */
    public final long getSize() {
        return this.size;
    }
}
