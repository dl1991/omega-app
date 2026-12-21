package com.openminis.app.speech;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WavSegmentMerger.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/WavSegmentMerger;", "", "<init>", "()V", "HEADER", "", "OFFSET_RIFF_SIZE", "OFFSET_DATA_SIZE", "merge", "", "segments", "", "totalSeconds", "", "sampleRate", "putLeUInt32", "", "buf", "offset", "value", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WavSegmentMerger {
    public static final int $stable = 0;
    private static final int HEADER = 44;
    public static final WavSegmentMerger INSTANCE = new WavSegmentMerger();
    private static final int OFFSET_DATA_SIZE = 40;
    private static final int OFFSET_RIFF_SIZE = 4;

    private WavSegmentMerger() {
    }

    public final byte[] merge(List<byte[]> segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        List<byte[]> $this$filter$iv = segments;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            byte[] it2 = (byte[]) element$iv$iv;
            if (it2.length > 44) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<byte[]> valid = (List) destination$iv$iv;
        if (valid.isEmpty()) {
            return null;
        }
        if (valid.size() == 1) {
            return (byte[]) valid.get(0);
        }
        int length = 0;
        for (byte[] it3 : valid) {
            length += it3.length - 44;
        }
        int payloadBytes = length;
        byte[] out = new byte[payloadBytes + 44];
        System.arraycopy(valid.get(0), 0, out, 0, 44);
        int pos = 44;
        for (byte[] seg : valid) {
            int n = seg.length - 44;
            System.arraycopy(seg, 44, out, pos, n);
            pos += n;
        }
        putLeUInt32(out, 4, out.length - 8);
        putLeUInt32(out, 40, payloadBytes);
        return out;
    }

    public static /* synthetic */ float totalSeconds$default(WavSegmentMerger wavSegmentMerger, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16000;
        }
        return wavSegmentMerger.totalSeconds(list, i);
    }

    public final float totalSeconds(List<byte[]> segments, int sampleRate) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        if (sampleRate <= 0) {
            return 0.0f;
        }
        int iMax = 0;
        for (byte[] it : segments) {
            iMax += Math.max(0, it.length - 44);
        }
        int payload = iMax;
        return (payload / 2.0f) / sampleRate;
    }

    private final void putLeUInt32(byte[] buf, int offset, long value) {
        buf[offset] = (byte) (value & 255);
        buf[offset + 1] = (byte) ((value >> 8) & 255);
        buf[offset + 2] = (byte) ((value >> 16) & 255);
        buf[offset + 3] = (byte) (255 & (value >> 24));
    }
}
