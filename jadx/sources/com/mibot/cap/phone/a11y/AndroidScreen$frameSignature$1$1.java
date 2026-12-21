package com.mibot.cap.phone.a11y;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidScreen$frameSignature$1$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
    AndroidScreen$frameSignature$1$1(Object obj) {
        super(2, obj, Bitmap.class, "getPixel", "getPixel(II)I", 0);
    }

    public final Integer invoke(int p0, int p1) {
        return Integer.valueOf(((Bitmap) this.receiver).getPixel(p0, p1));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}
