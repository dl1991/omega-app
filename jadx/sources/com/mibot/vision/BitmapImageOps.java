package com.mibot.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.internal.view.SupportMenu;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.vision.ImageOps;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BitmapImageOps.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J0\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u000e0\u0010H\u0082\b¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\f*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\f\u0010\u0016\u001a\u00020\f*\u00020\nH\u0002J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J(\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0016J\u0018\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010'\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0010\u0010)\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mibot/vision/BitmapImageOps;", "Lcom/mibot/core/vision/ImageOps;", "<init>", "()V", "BLACK_LUMA", "", "BLACK_SHARE", "", "SAMPLE_SIDE", "decode", "Landroid/graphics/Bitmap;", "img", "", "use", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "encode", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "png", "toPx", "n", "size", "luma", "c", "Lkotlin/Pair;", "aHash", "", "toJpeg", "maxSide", "drawFrame", "box", "", "expandPx", "strokePx", "crop", "scale", "factor", "pixels", "isMostlyBlack", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BitmapImageOps implements ImageOps {
    public static final int $stable = 0;
    private static final int BLACK_LUMA = 16;
    private static final double BLACK_SHARE = 0.98d;
    public static final BitmapImageOps INSTANCE = new BitmapImageOps();
    private static final int SAMPLE_SIDE = 64;

    private BitmapImageOps() {
    }

    private final Bitmap decode(byte[] img) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(img, 0, img.length);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new IllegalArgumentException("not a decodable image");
    }

    private final <T> T use(byte[] img, Function1<? super Bitmap, ? extends T> block) {
        Bitmap bmp = decode(img);
        try {
            return block.invoke(bmp);
        } finally {
            InlineMarker.finallyStart(1);
            bmp.recycle();
            InlineMarker.finallyEnd(1);
        }
    }

    private final byte[] encode(Bitmap $this$encode, Bitmap.CompressFormat format, int quality) {
        ByteArrayOutputStream it = new ByteArrayOutputStream();
        $this$encode.compress(format, quality, it);
        byte[] byteArray = it.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final byte[] png(Bitmap $this$png) {
        try {
            return encode($this$png, Bitmap.CompressFormat.PNG, 100);
        } finally {
            $this$png.recycle();
        }
    }

    private final int toPx(int n, int size) {
        return RangesKt.coerceIn(MathKt.roundToInt(((double) ((size - 1) * n)) / 999.0d), 0, size - 1);
    }

    private final int luma(int c) {
        return (((Color.red(c) * 299) + (Color.green(c) * 587)) + (Color.blue(c) * 114)) / 1000;
    }

    @Override // com.mibot.core.vision.ImageOps
    public Pair<Integer, Integer> size(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(img, 0, img.length, o);
        if (o.outWidth > 0 && o.outHeight > 0) {
            return TuplesKt.to(Integer.valueOf(o.outWidth), Integer.valueOf(o.outHeight));
        }
        throw new IllegalArgumentException("not a decodable image".toString());
    }

    @Override // com.mibot.core.vision.ImageOps
    public long aHash(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bmp$iv = decode(img);
        try {
            int w = bmp$iv.getWidth();
            int h = bmp$iv.getHeight();
            long[] sum = new long[64];
            int[] count = new int[64];
            int[] row = new int[w];
            int by = 0;
            while (by < h) {
                int y = by;
                bmp$iv.getPixels(row, 0, w, 0, by, w, 1);
                int by2 = ((y * 8) / h) * 8;
                for (int x = 0; x < w; x++) {
                    int i = ((x * 8) / w) + by2;
                    sum[i] = sum[i] + ((long) INSTANCE.luma(row[x]));
                    count[i] = count[i] + 1;
                }
                by = y + 1;
            }
            double[] gray = new double[64];
            for (int i2 = 0; i2 < 64; i2++) {
                gray[i2] = count[i2] == 0 ? 0.0d : sum[i2] / ((double) count[i2]);
            }
            double mean = ArraysKt.sum(gray) / 64.0d;
            int index$iv = 0;
            long accumulator$iv = 0;
            int length = gray.length;
            int i3 = 0;
            while (i3 < length) {
                double element$iv = gray[i3];
                int index$iv2 = index$iv + 1;
                long acc = accumulator$iv;
                if (element$iv >= mean) {
                    acc |= 1 << index$iv;
                }
                accumulator$iv = acc;
                i3++;
                index$iv = index$iv2;
            }
            return accumulator$iv;
        } finally {
            bmp$iv.recycle();
        }
    }

    @Override // com.mibot.core.vision.ImageOps
    public byte[] toJpeg(byte[] img, int maxSide, int quality) {
        Bitmap out;
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bmp$iv = decode(img);
        try {
            double f = ((double) maxSide) / ((double) Math.max(bmp$iv.getWidth(), bmp$iv.getHeight()));
            if (f >= 1.0d) {
                out = bmp$iv;
            } else {
                out = Bitmap.createScaledBitmap(bmp$iv, Math.max(1, MathKt.roundToInt(((double) bmp$iv.getWidth()) * f)), Math.max(1, MathKt.roundToInt(((double) bmp$iv.getHeight()) * f)), true);
            }
            Intrinsics.checkNotNull(out);
            try {
                byte[] bArrEncode = INSTANCE.encode(out, Bitmap.CompressFormat.JPEG, quality);
                if (out != bmp$iv) {
                    out.recycle();
                }
                bmp$iv.recycle();
                return bArrEncode;
            } catch (Throwable th) {
                if (out != bmp$iv) {
                    out.recycle();
                }
                throw th;
            }
        } catch (Throwable th2) {
            bmp$iv.recycle();
            throw th2;
        }
    }

    @Override // com.mibot.core.vision.ImageOps
    public byte[] drawFrame(byte[] img, int[] box, int expandPx, int strokePx) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(box, "box");
        Bitmap bmp$iv = decode(img);
        try {
            if (!(box.length == 4)) {
                throw new IllegalArgumentException("box must be [l, t, r, b]".toString());
            }
            Bitmap out = bmp$iv.copy(Bitmap.Config.ARGB_8888, true);
            float half = strokePx / 2.0f;
            RectF rect = new RectF((INSTANCE.toPx(box[0], out.getWidth()) - expandPx) + half, (INSTANCE.toPx(box[1], out.getHeight()) - expandPx) + half, ((INSTANCE.toPx(box[2], out.getWidth()) + 1) + expandPx) - half, ((INSTANCE.toPx(box[3], out.getHeight()) + 1) + expandPx) - half);
            Paint paint = new Paint();
            paint.setColor(SupportMenu.CATEGORY_MASK);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(strokePx);
            new Canvas(out).drawRect(rect, paint);
            BitmapImageOps bitmapImageOps = INSTANCE;
            Intrinsics.checkNotNull(out);
            byte[] bArrPng = bitmapImageOps.png(out);
            bmp$iv.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bmp$iv.recycle();
            throw th;
        }
    }

    @Override // com.mibot.core.vision.ImageOps
    public byte[] crop(byte[] img, int[] box) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(box, "box");
        Bitmap bmp$iv = decode(img);
        try {
            boolean z = false;
            if (!(box.length == 4)) {
                throw new IllegalArgumentException("box must be [l, t, r, b]".toString());
            }
            int l = INSTANCE.toPx(box[0], bmp$iv.getWidth());
            int t = INSTANCE.toPx(box[1], bmp$iv.getHeight());
            int r = INSTANCE.toPx(box[2], bmp$iv.getWidth());
            int b = INSTANCE.toPx(box[3], bmp$iv.getHeight());
            if (r >= l && b >= t) {
                z = true;
            }
            if (!z) {
                throw new IllegalArgumentException("empty box".toString());
            }
            BitmapImageOps bitmapImageOps = INSTANCE;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmp$iv, l, t, (r - l) + 1, (b - t) + 1);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            byte[] bArrPng = bitmapImageOps.png(bitmapCreateBitmap);
            bmp$iv.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bmp$iv.recycle();
            throw th;
        }
    }

    @Override // com.mibot.core.vision.ImageOps
    public byte[] scale(byte[] img, double factor) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bmp$iv = decode(img);
        try {
            if (!(factor > 0.0d)) {
                throw new IllegalArgumentException("factor must be positive".toString());
            }
            BitmapImageOps bitmapImageOps = INSTANCE;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bmp$iv, Math.max(1, MathKt.roundToInt(((double) bmp$iv.getWidth()) * factor)), Math.max(1, MathKt.roundToInt(((double) bmp$iv.getHeight()) * factor)), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            byte[] bArrPng = bitmapImageOps.png(bitmapCreateScaledBitmap);
            bmp$iv.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bmp$iv.recycle();
            throw th;
        }
    }

    @Override // com.mibot.core.vision.ImageOps
    public int[] pixels(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bmp$iv = decode(img);
        try {
            int[] it = new int[bmp$iv.getWidth() * bmp$iv.getHeight()];
            bmp$iv.getPixels(it, 0, bmp$iv.getWidth(), 0, 0, bmp$iv.getWidth(), bmp$iv.getHeight());
            return it;
        } finally {
            bmp$iv.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b A[LOOP:1: B:16:0x0073->B:23:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[LOOP:0: B:8:0x004a->B:28:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6 A[EDGE_INSN: B:44:0x00a6->B:30:0x00a6 BREAK  A[LOOP:0: B:8:0x004a->B:28:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[EDGE_INSN: B:46:0x0097->B:27:0x0097 BREAK  A[LOOP:1: B:16:0x0073->B:23:0x008b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[PHI: r7
      PHI (r7v5 'x' int) = (r7v9 'x' int), (r7v10 'x' int) binds: [B:15:0x0071, B:11:0x006a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // com.mibot.core.vision.ImageOps
    public boolean isMostlyBlack(byte[] img) throws Throwable {
        boolean z;
        int x;
        BitmapImageOps this_$iv;
        Intrinsics.checkNotNullParameter(img, "img");
        BitmapImageOps this_$iv2 = this;
        Bitmap bmp$iv = this_$iv2.decode(img);
        try {
            int sx = Math.max(1, bmp$iv.getWidth() / 64);
            int sy = Math.max(1, bmp$iv.getHeight() / 64);
            int total = 0;
            int black = 0;
            int i = 0;
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, bmp$iv.getHeight()), sy);
            int y = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && y <= last) || (step < 0 && last <= y)) {
                while (true) {
                    IntProgression intProgressionStep2 = RangesKt.step(RangesKt.until(i, bmp$iv.getWidth()), sx);
                    int x2 = intProgressionStep2.getFirst();
                    int last2 = intProgressionStep2.getLast();
                    int step2 = intProgressionStep2.getStep();
                    if (step2 > 0) {
                        x = x2;
                        if (x <= last2) {
                            while (true) {
                                z = true;
                                total++;
                                this_$iv = this_$iv2;
                                try {
                                    if (INSTANCE.luma(bmp$iv.getPixel(x, y)) < 16) {
                                        black++;
                                    }
                                    if (x != last2) {
                                        break;
                                    }
                                    x += step2;
                                    this_$iv2 = this_$iv;
                                } catch (Throwable th) {
                                    th = th;
                                    bmp$iv.recycle();
                                    throw th;
                                }
                            }
                        }
                        if (y != last) {
                            break;
                        }
                        y += step;
                        this_$iv2 = this_$iv;
                        i = 0;
                    } else {
                        x = x2;
                    }
                    if (step2 < 0 && last2 <= x) {
                        while (true) {
                            z = true;
                            total++;
                            this_$iv = this_$iv2;
                            if (INSTANCE.luma(bmp$iv.getPixel(x, y)) < 16) {
                                black++;
                            }
                            if (x != last2) {
                                break;
                                break;
                            }
                            x += step2;
                            this_$iv2 = this_$iv;
                        }
                    } else {
                        this_$iv = this_$iv2;
                        z = true;
                    }
                    if (y != last) {
                        break;
                        break;
                    }
                    y += step;
                    this_$iv2 = this_$iv;
                    i = 0;
                }
            } else {
                z = true;
            }
            boolean z2 = ((double) black) >= ((double) total) * BLACK_SHARE ? z : false;
            bmp$iv.recycle();
            return z2;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
