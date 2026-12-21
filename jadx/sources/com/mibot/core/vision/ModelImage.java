package com.mibot.core.vision;

import androidx.exifinterface.media.ExifInterface;
import coil.util.Utils;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import java.util.Base64;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ModelImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J$\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016H\u0082\b¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u001e\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/vision/ModelImage;", "", "<init>", "()V", "MAX_SIDE", "", "QUALITY", "part", "Lcom/mibot/core/model/Part$Image;", "img", "", "ops", "Lcom/mibot/core/vision/ImageOps;", "screenshotId", "([BLcom/mibot/core/vision/ImageOps;Ljava/lang/Integer;)Lcom/mibot/core/model/Part$Image;", "scaled", "Lkotlin/Pair;", "width", "height", "attempt", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "mimeOf", "", "b", "pngSize", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelImage {
    public static final ModelImage INSTANCE = new ModelImage();
    public static final int MAX_SIDE = 1280;
    public static final int QUALITY = 80;

    private ModelImage() {
    }

    public static /* synthetic */ Part.Image part$default(ModelImage modelImage, byte[] bArr, ImageOps imageOps, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        return modelImage.part(bArr, imageOps, num);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0038  */
    public final Part.Image part(byte[] img, ImageOps ops, Integer screenshotId) {
        byte[] jpeg;
        Intrinsics.checkNotNullParameter(img, "img");
        Pair<Integer, Integer> pairPngSize = null;
        if (ops != null) {
            ModelImage modelImage = INSTANCE;
            try {
                jpeg = ops.toJpeg(img, 1280, 80);
            } catch (CancellationException e$iv) {
                throw e$iv;
            } catch (Exception e) {
                jpeg = null;
            }
        } else {
            jpeg = null;
        }
        byte[] jpeg2 = jpeg;
        byte[] out = jpeg2 == null ? img : jpeg2;
        if (ops != null) {
            ModelImage modelImage2 = INSTANCE;
            try {
                pairPngSize = ops.size(out);
            } catch (CancellationException e$iv2) {
                throw e$iv2;
            } catch (Exception e2) {
            }
            if (pairPngSize == null) {
                pairPngSize = pngSize(out);
            }
        } else {
            pairPngSize = pngSize(out);
        }
        String strEncodeToString = Base64.getEncoder().encodeToString(out);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return new Part.Image(strEncodeToString, jpeg2 != null ? Utils.MIME_TYPE_JPEG : mimeOf(img), pairPngSize != null ? pairPngSize.getFirst().intValue() : 0, pairPngSize != null ? pairPngSize.getSecond().intValue() : 0, screenshotId);
    }

    public final Pair<Integer, Integer> scaled(int width, int height) {
        double f = 1280.0d / ((double) Math.max(width, height));
        return f >= 1.0d ? TuplesKt.to(Integer.valueOf(width), Integer.valueOf(height)) : TuplesKt.to(Integer.valueOf(Math.max(1, MathKt.roundToInt(((double) width) * f))), Integer.valueOf(Math.max(1, MathKt.roundToInt(((double) height) * f))));
    }

    private final <T> T attempt(Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    private final String mimeOf(byte[] b) {
        if (b.length >= 3 && b[0] == -1 && b[1] == -40 && b[2] == -1) {
            return Utils.MIME_TYPE_JPEG;
        }
        if (b.length >= 12 && Intrinsics.areEqual(new String(b, 0, 4, Charsets.ISO_8859_1), "RIFF") && Intrinsics.areEqual(new String(b, 8, 4, Charsets.ISO_8859_1), "WEBP")) {
            return Utils.MIME_TYPE_WEBP;
        }
        return (b.length < 4 || !Intrinsics.areEqual(new String(b, 0, 4, Charsets.ISO_8859_1), "GIF8")) ? "image/png" : "image/gif";
    }

    private final Pair<Integer, Integer> pngSize(byte[] b) {
        if (b.length < 24 || b[0] != -119 || b[1] != 80 || b[2] != 78 || b[3] != 71) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(pngSize$int(b, 16)), Integer.valueOf(pngSize$int(b, 20)));
    }

    private static final int pngSize$int(byte[] $b, int at) {
        return (($b[at] & 255) << 24) | (($b[at + 1] & 255) << 16) | (($b[at + 2] & 255) << 8) | ($b[at + 3] & 255);
    }
}
