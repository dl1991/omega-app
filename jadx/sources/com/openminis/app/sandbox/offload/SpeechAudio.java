package com.openminis.app.sandbox.offload;

import com.mibot.core.eval.RunFacts;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SpeechCliEngine.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002 !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005J\u001e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechAudio;", "", "<init>", "()V", "SAMPLE_RATE", "", "MAX_FILE_BYTES", "", "MAX_UPLOAD_BYTES", "MAX_FILE_SECONDS", "MAX_MIC_SECONDS", "sniff", "Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;", "head", "", "wavSeconds", "", "sizeBytes", "([BJ)Ljava/lang/Double;", "passThrough", "", "format", "downmix", "", "interleaved", "channels", "resample", "mono", "fromRate", "toRate", "toLittleEndianBytes", "samples", "Format", "StreamingResampler", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechAudio {
    public static final int $stable = 0;
    public static final SpeechAudio INSTANCE = new SpeechAudio();
    public static final long MAX_FILE_BYTES = 104857600;
    public static final int MAX_FILE_SECONDS = 600;
    public static final int MAX_MIC_SECONDS = 60;
    public static final long MAX_UPLOAD_BYTES = 26214400;
    public static final int SAMPLE_RATE = 16000;

    private SpeechAudio() {
    }

    /* JADX INFO: compiled from: SpeechCliEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "WAV", "MP3", "MP4", "FLAC", "OGG", "AMR", "WEBM", "AAC", "UNKNOWN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Format {
        WAV("wav"),
        MP3("mp3"),
        MP4("m4a/mp4"),
        FLAC("flac"),
        OGG("ogg"),
        AMR("amr"),
        WEBM("webm"),
        AAC("aac"),
        UNKNOWN("unknown");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Format(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        public static EnumEntries<Format> getEntries() {
            return $ENTRIES;
        }
    }

    private static final boolean sniff$at(byte[] $head, int i, String s) {
        boolean z;
        if ($head.length < s.length() + i) {
            return false;
        }
        Iterable $this$all$iv = StringsKt.getIndices(s);
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            Iterator it = $this$all$iv.iterator();
            while (it.hasNext()) {
                int element$iv = ((IntIterator) it).nextInt();
                int it2 = $head[i + element$iv] == ((byte) s.charAt(element$iv)) ? 1 : 0;
                if (it2 == 0) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final Format sniff(byte[] head) {
        Intrinsics.checkNotNullParameter(head, "head");
        if (sniff$at(head, 0, "RIFF") && sniff$at(head, 8, "WAVE")) {
            return Format.WAV;
        }
        if (sniff$at(head, 0, "ID3")) {
            return Format.MP3;
        }
        if (head.length >= 2 && head[0] == -1 && (head[1] & 246) == 240) {
            return Format.AAC;
        }
        if (head.length >= 2 && head[0] == -1 && (head[1] & 224) == 224) {
            return Format.MP3;
        }
        if (sniff$at(head, 4, "ftyp")) {
            return Format.MP4;
        }
        if (sniff$at(head, 0, "fLaC")) {
            return Format.FLAC;
        }
        if (sniff$at(head, 0, "OggS")) {
            return Format.OGG;
        }
        if (sniff$at(head, 0, "#!AMR")) {
            return Format.AMR;
        }
        return (head.length >= 4 && head[0] == 26 && head[1] == 69 && head[2] == -33 && head[3] == -93) ? Format.WEBM : Format.UNKNOWN;
    }

    public final Double wavSeconds(byte[] head, long sizeBytes) {
        int byteRate;
        Intrinsics.checkNotNullParameter(head, "head");
        if (sniff(head) != Format.WAV || head.length < 44 || (byteRate = (head[28] & 255) | ((head[29] & 255) << 8) | ((head[30] & 255) << 16) | ((head[31] & 255) << 24)) <= 0) {
            return null;
        }
        return Double.valueOf(RangesKt.coerceAtLeast(sizeBytes - ((long) 44), 0L) / ((double) byteRate));
    }

    public final boolean passThrough(Format format, long sizeBytes) {
        Intrinsics.checkNotNullParameter(format, "format");
        return format == Format.WAV && sizeBytes <= 26214400;
    }

    public final short[] downmix(short[] interleaved, int channels) {
        Intrinsics.checkNotNullParameter(interleaved, "interleaved");
        if (channels <= 1) {
            return interleaved;
        }
        int frames = interleaved.length / channels;
        short[] sArr = new short[frames];
        for (int i = 0; i < frames; i++) {
            int sum = 0;
            for (int c = 0; c < channels; c++) {
                sum += interleaved[(i * channels) + c];
            }
            int c2 = sum / channels;
            sArr[i] = (short) c2;
        }
        return sArr;
    }

    public final short[] resample(short[] mono, int fromRate, int toRate) {
        Intrinsics.checkNotNullParameter(mono, "mono");
        if (fromRate != toRate) {
            int i = 0;
            int i2 = 1;
            if (!(mono.length == 0)) {
                int outLen = (int) ((((long) mono.length) * ((long) toRate)) / ((long) fromRate));
                short[] sArr = new short[outLen];
                while (i < outLen) {
                    double pos = (((double) i) * ((double) fromRate)) / ((double) toRate);
                    int i0 = RangesKt.coerceAtMost((int) pos, mono.length - i2);
                    int i1 = RangesKt.coerceAtMost(i0 + 1, mono.length - i2);
                    double frac = pos - ((double) i0);
                    short[] sArr2 = sArr;
                    sArr2[i] = (short) (((double) mono[i0]) + (((double) (mono[i1] - mono[i0])) * frac));
                    i++;
                    sArr = sArr2;
                    i2 = 1;
                }
                return sArr;
            }
        }
        return mono;
    }

    /* JADX INFO: compiled from: SpeechCliEngine.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechAudio$StreamingResampler;", "", "channels", "", "fromRate", "toRate", "maxOut", "<init>", "(IIILjava/lang/Integer;)V", "Ljava/lang/Integer;", "out", "", "outLen", "inCount", "", "prev", "", "nextOut", "size", "getSize", "()I", "emit", "", "v", "push", "interleaved", "length", RunFacts.LEGACY_FINISH, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StreamingResampler {
        public static final int $stable = 8;
        private final int channels;
        private final int fromRate;
        private long inCount;
        private final Integer maxOut;
        private long nextOut;
        private short[] out;
        private int outLen;
        private short prev;
        private final int toRate;

        public StreamingResampler(int channels, int fromRate, int toRate, Integer maxOut) {
            this.channels = channels;
            this.fromRate = fromRate;
            this.toRate = toRate;
            this.maxOut = maxOut;
            Integer num = this.maxOut;
            this.out = new short[RangesKt.coerceAtLeast(Math.min(num != null ? num.intValue() : 65536, 65536), 1)];
        }

        public /* synthetic */ StreamingResampler(int i, int i2, int i3, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, (i4 & 8) != 0 ? null : num);
        }

        /* JADX INFO: renamed from: getSize, reason: from getter */
        public final int getOutLen() {
            return this.outLen;
        }

        private final void emit(short v) {
            if (this.maxOut == null || this.outLen < this.maxOut.intValue()) {
                if (this.outLen == this.out.length) {
                    short[] sArr = this.out;
                    int it = Math.max(this.out.length * 2, 1);
                    if (this.maxOut != null) {
                        it = Math.min(it, this.maxOut.intValue());
                    }
                    short[] sArrCopyOf = Arrays.copyOf(sArr, it);
                    Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
                    this.out = sArrCopyOf;
                }
                short[] sArr2 = this.out;
                int i = this.outLen;
                this.outLen = i + 1;
                sArr2[i] = v;
            }
        }

        public static /* synthetic */ void push$default(StreamingResampler streamingResampler, short[] sArr, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = sArr.length;
            }
            streamingResampler.push(sArr, i);
        }

        public final void push(short[] interleaved, int length) {
            short s;
            short[] interleaved2 = interleaved;
            Intrinsics.checkNotNullParameter(interleaved2, "interleaved");
            int i = 1;
            int ch = Math.max(this.channels, 1);
            int frames = length / ch;
            int f = 0;
            while (f < frames) {
                if (ch == i) {
                    s = interleaved2[f];
                } else {
                    int sum = 0;
                    for (int c = 0; c < ch; c++) {
                        sum += interleaved2[(f * ch) + c];
                    }
                    int c2 = sum / ch;
                    s = (short) c2;
                }
                long g = this.inCount;
                long j = 1;
                if (this.fromRate == this.toRate) {
                    emit(s);
                } else if (g > 0) {
                    while (true) {
                        double pos = (this.nextOut * ((double) this.fromRate)) / ((double) this.toRate);
                        long i0 = (long) pos;
                        if (i0 <= g - j) {
                            double frac = pos - i0;
                            emit((short) (((double) this.prev) + (((double) (s - this.prev)) * frac)));
                            j = 1;
                            this.nextOut++;
                            frames = frames;
                            ch = ch;
                        }
                    }
                }
                this.prev = s;
                this.inCount += j;
                f++;
                interleaved2 = interleaved;
                frames = frames;
                ch = ch;
                i = 1;
            }
        }

        public final short[] finish() {
            if (this.fromRate != this.toRate && this.inCount > 0) {
                long total = (this.inCount * ((long) this.toRate)) / ((long) this.fromRate);
                if (this.outLen > total) {
                    this.outLen = (int) total;
                }
                while (this.nextOut < total) {
                    emit(this.prev);
                    this.nextOut++;
                }
            }
            short[] sArrCopyOf = Arrays.copyOf(this.out, this.outLen);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            return sArrCopyOf;
        }
    }

    public final byte[] toLittleEndianBytes(short[] samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        byte[] out = new byte[samples.length * 2];
        int length = samples.length;
        for (int i = 0; i < length; i++) {
            short s = samples[i];
            out[i * 2] = (byte) (s & 255);
            out[(i * 2) + 1] = (byte) ((s >> 8) & 255);
        }
        return out;
    }
}
