package com.openminis.app.provider;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageBudget.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0016J \u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\nH\u0016¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/provider/AndroidImageCodec;", "Lcom/openminis/app/provider/ImageCodec;", "<init>", "()V", "bounds", "Lkotlin/Pair;", "", "input", "", "decode", "", "inSampleSize", "decodeFile", "path", "", "width", "bitmap", "height", "scale", "compress", "", "png", "", "quality", "out", "Ljava/io/OutputStream;", "recycle", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidImageCodec implements ImageCodec {
    public static final int $stable = 0;
    public static final AndroidImageCodec INSTANCE = new AndroidImageCodec();

    private AndroidImageCodec() {
    }

    @Override // com.openminis.app.provider.ImageCodec
    public Pair<Integer, Integer> bounds(byte[] input) {
        Intrinsics.checkNotNullParameter(input, "input");
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(input, 0, input.length, opts);
        return new Pair<>(Integer.valueOf(opts.outWidth), Integer.valueOf(opts.outHeight));
    }

    @Override // com.openminis.app.provider.ImageCodec
    public Object decode(byte[] input, int inSampleSize) {
        Intrinsics.checkNotNullParameter(input, "input");
        int length = input.length;
        BitmapFactory.Options $this$decode_u24lambda_u241 = new BitmapFactory.Options();
        $this$decode_u24lambda_u241.inSampleSize = inSampleSize;
        Unit unit = Unit.INSTANCE;
        return BitmapFactory.decodeByteArray(input, 0, length, $this$decode_u24lambda_u241);
    }

    @Override // com.openminis.app.provider.ImageCodec
    public Object decode(byte[] input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return BitmapFactory.decodeByteArray(input, 0, input.length);
    }

    @Override // com.openminis.app.provider.ImageCodec
    public Object decodeFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return BitmapFactory.decodeFile(path);
    }

    @Override // com.openminis.app.provider.ImageCodec
    public int width(Object bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return ((Bitmap) bitmap).getWidth();
    }

    @Override // com.openminis.app.provider.ImageCodec
    public int height(Object bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return ((Bitmap) bitmap).getHeight();
    }

    @Override // com.openminis.app.provider.ImageCodec
    public Object scale(Object bitmap, int width, int height) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) bitmap, width, height, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @Override // com.openminis.app.provider.ImageCodec
    public void compress(Object bitmap, boolean png, int quality, OutputStream out) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(out, "out");
        ((Bitmap) bitmap).compress(png ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, quality, out);
    }

    @Override // com.openminis.app.provider.ImageCodec
    public void recycle(Object bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ((Bitmap) bitmap).recycle();
    }
}
