package com.openminis.app.mikova.voice;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.io.ByteArrayOutputStream;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: SherpaVoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mikova/voice/WavUtil;", "", "<init>", "()V", "RATE", "", "readMono16k", "", "path", "", "resample", "input", MainScreenWatch.KEY_FROM, "to", "pcmBytes", "", "samples", "encode", "sampleRate", "leInt", "b", "off", "leShort", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WavUtil {
    public static final int $stable = 0;
    public static final WavUtil INSTANCE = new WavUtil();
    private static final int RATE = 16000;

    private WavUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    public final float[] readMono16k(String path) {
        Object obj;
        Object objM13175constructorimpl;
        Object obj2;
        float[] fArr;
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Result.Companion companion = Result.INSTANCE;
            WavUtil $this$readMono16k_u24lambda_u240 = this;
            byte[] bytes = FilesKt.readBytes(new File(path));
            if (bytes.length < 44) {
                return null;
            }
            try {
                if (!Intrinsics.areEqual(new String(bytes, 0, 4, Charsets.UTF_8), "RIFF")) {
                    return null;
                }
                int i = 12;
                byte[] data = null;
                int rate = 16000;
                int channels = 1;
                int bits = 16;
                while (i + 8 <= bytes.length) {
                    String id = new String(bytes, i, 4, Charsets.UTF_8);
                    int size = $this$readMono16k_u24lambda_u240.leInt(bytes, i + 4);
                    if (Intrinsics.areEqual(id, "fmt ")) {
                        channels = $this$readMono16k_u24lambda_u240.leShort(bytes, i + 10);
                        rate = $this$readMono16k_u24lambda_u240.leInt(bytes, i + 12);
                        bits = $this$readMono16k_u24lambda_u240.leShort(bytes, i + 22);
                    } else if (Intrinsics.areEqual(id, "data")) {
                        data = ArraysKt.copyOfRange(bytes, i + 8, Math.min(i + 8 + size, bytes.length));
                        break;
                    }
                    i += size + 8 + (size & 1);
                }
                if (data == null) {
                    return null;
                }
                byte[] raw = data;
                if (bits == 16) {
                    int n = (raw.length / 2) / channels;
                    fArr = new float[n];
                    for (int i2 = 0; i2 < n; i2++) {
                        float sum = 0.0f;
                        for (int c = 0; c < channels; c++) {
                            int off = ((i2 * channels) + c) * 2;
                            int s = (raw[off] & 255) | (raw[off + 1] << 8);
                            sum += ((short) s) / 32768.0f;
                        }
                        fArr[i2] = sum / channels;
                    }
                } else {
                    fArr = null;
                }
                if (fArr != null) {
                    float[] mono = fArr;
                    if (rate != 16000) {
                        mono = $this$readMono16k_u24lambda_u240.resample(mono, rate, 16000);
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(mono);
                    obj = null;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        obj2 = obj;
                    } else {
                        obj2 = objM13175constructorimpl;
                    }
                    return (float[]) obj2;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                obj = null;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj2 = obj;
        } else {
            obj2 = objM13175constructorimpl;
        }
        return (float[]) obj2;
    }

    private final float[] resample(float[] input, int from, int to) {
        if (from > 0 && to > 0) {
            int i = 0;
            if (!(input.length == 0)) {
                double ratio = ((double) from) / ((double) to);
                int outLen = RangesKt.coerceAtLeast((int) (((double) input.length) / ratio), 1);
                float[] out = new float[outLen];
                int i2 = 0;
                while (i2 < outLen) {
                    double pos = ((double) i2) * ratio;
                    int i0 = RangesKt.coerceIn((int) pos, i, input.length - 1);
                    int i1 = RangesKt.coerceAtMost(i0 + 1, input.length - 1);
                    double frac = pos - ((double) i0);
                    out[i2] = input[i0] + ((input[i1] - input[i0]) * ((float) frac));
                    i2++;
                    i = 0;
                }
                return out;
            }
        }
        return input;
    }

    public final byte[] pcmBytes(float[] samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        byte[] out = new byte[samples.length * 2];
        int length = samples.length;
        for (int i = 0; i < length; i++) {
            int s = (int) (RangesKt.coerceIn(samples[i], -1.0f, 1.0f) * 32767.0f);
            out[i * 2] = (byte) (s & 255);
            out[(i * 2) + 1] = (byte) ((s >> 8) & 255);
        }
        return out;
    }

    public final byte[] encode(float[] samples, int sampleRate) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        byte[] pcm = pcmBytes(samples);
        ByteArrayOutputStream out = new ByteArrayOutputStream(pcm.length + 44);
        int sr = RangesKt.coerceAtLeast(sampleRate, 1);
        int byteRate = sr * 2;
        encode$ascii(out, "RIFF");
        encode$le32(out, pcm.length + 36);
        encode$ascii(out, "WAVE");
        encode$ascii(out, "fmt ");
        encode$le32(out, 16);
        encode$le16(out, 1);
        encode$le16(out, 1);
        encode$le32(out, sr);
        encode$le32(out, byteRate);
        encode$le16(out, 2);
        encode$le16(out, 16);
        encode$ascii(out, "data");
        encode$le32(out, pcm.length);
        out.write(pcm);
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final void encode$le32(ByteArrayOutputStream out, int v) {
        out.write(v & 255);
        out.write((v >> 8) & 255);
        out.write((v >> 16) & 255);
        out.write((v >> 24) & 255);
    }

    private static final void encode$le16(ByteArrayOutputStream out, int v) {
        out.write(v & 255);
        out.write((v >> 8) & 255);
    }

    private static final void encode$ascii(ByteArrayOutputStream out, String s) {
        byte[] bytes = s.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        out.write(bytes);
    }

    private final int leInt(byte[] b, int off) {
        return (b[off] & 255) | ((b[off + 1] & 255) << 8) | ((b[off + 2] & 255) << 16) | ((b[off + 3] & 255) << 24);
    }

    private final int leShort(byte[] b, int off) {
        return (b[off] & 255) | ((b[off + 1] & 255) << 8);
    }
}
