package com.mibot.core.vision;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: ImageOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H&J$\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H&J,\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004H&J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/vision/ImageOps;", "", "size", "Lkotlin/Pair;", "", "img", "", "aHash", "", "toJpeg", "maxSide", "quality", "drawFrame", "box", "", "expandPx", "strokePx", "crop", "scale", "factor", "", "pixels", "isMostlyBlack", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageOps {
    long aHash(byte[] img);

    byte[] crop(byte[] img, int[] box);

    byte[] drawFrame(byte[] img, int[] box, int expandPx, int strokePx);

    boolean isMostlyBlack(byte[] img);

    int[] pixels(byte[] img);

    byte[] scale(byte[] img, double factor);

    Pair<Integer, Integer> size(byte[] img);

    byte[] toJpeg(byte[] img, int maxSide, int quality);

    /* JADX INFO: compiled from: ImageOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ byte[] toJpeg$default(ImageOps imageOps, byte[] bArr, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toJpeg");
            }
            if ((i3 & 2) != 0) {
                i = 1280;
            }
            if ((i3 & 4) != 0) {
                i2 = 80;
            }
            return imageOps.toJpeg(bArr, i, i2);
        }

        public static /* synthetic */ byte[] drawFrame$default(ImageOps imageOps, byte[] bArr, int[] iArr, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawFrame");
            }
            if ((i3 & 4) != 0) {
                i = 3;
            }
            if ((i3 & 8) != 0) {
                i2 = 4;
            }
            return imageOps.drawFrame(bArr, iArr, i, i2);
        }
    }
}
