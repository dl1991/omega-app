package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.voice.VoiceInputResponse;
import com.openminis.app.provider.voice.VoiceProvider;
import com.openminis.app.provider.voice.VoiceProviderFactory;
import com.openminis.app.speech.MicInUse;
import com.openminis.app.speech.RecognitionError;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\tJ \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J&\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechProviderBridge;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "repository", "Lcom/openminis/app/data/repository/ProviderRepository;", "candidates", "", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/data/model/ModelEntry;", "describe", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "instance", "entry", "models", "record", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "seconds", "", "isCancelled", "Lkotlin/Function0;", "", "micCode", "", "decode", "Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "file", "Ljava/io/File;", "decodeWithMediaCodec", "format", "Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;", "transcribe", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "wav", "", "language", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechProviderBridge {
    private static final String TAG = "SpeechOffload";
    private final Context context;
    public static final int $stable = 8;

    public SpeechProviderBridge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final ProviderRepository repository() {
        MinisApp applicationContext = this.context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp == null) {
            return null;
        }
        MinisApp it = minisApp;
        if (!it.subsystemsReady()) {
            minisApp = null;
        }
        if (minisApp != null) {
            return minisApp.getProviderRepository();
        }
        return null;
    }

    private final List<Pair<ProviderInstance, ModelEntry>> candidates() {
        ProviderRepository providerRepositoryRepository = repository();
        List<Pair<ProviderInstance, ModelEntry>> listResolveVoiceInputCandidates = providerRepositoryRepository != null ? providerRepositoryRepository.resolveVoiceInputCandidates(Random.Default.nextInt(Integer.MAX_VALUE)) : null;
        return listResolveVoiceInputCandidates == null ? CollectionsKt.emptyList() : listResolveVoiceInputCandidates;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    private final SpeechEngines.VoiceModel describe(ProviderInstance instance, ModelEntry entry) {
        Object obj;
        String it;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            SpeechProviderBridge speechProviderBridge = this;
            VoiceProvider voiceProviderMake = VoiceProviderFactory.INSTANCE.make(instance, (String) null);
            obj = Result.constructor-impl(voiceProviderMake != null ? voiceProviderMake.getBaseURL() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String base = (String) obj;
        if (base == null) {
            base = instance.getCustomBaseURL();
        }
        if (base != null) {
            it = base;
            try {
                Result.Companion companion3 = Result.Companion;
                SpeechProviderBridge speechProviderBridge2 = this;
                obj2 = Result.constructor-impl(new URI(it).getHost());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            String str = (String) (Result.isFailure-impl(obj2) ? null : obj2);
            if (str != null) {
                it = str;
            }
            if (it == null) {
                it = "unknown host";
            }
        } else {
            it = "unknown host";
        }
        String host = it;
        return new SpeechEngines.VoiceModel(instance.getLabel(), entry.getBaseModel().getId(), host);
    }

    public final List<SpeechEngines.VoiceModel> models() {
        Iterable $this$map$iv = candidates();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            ProviderInstance i = (ProviderInstance) pair.component1();
            ModelEntry e = (ModelEntry) pair.component2();
            destination$iv$iv.add(describe(i, e));
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CaptureOutcome record$default(SpeechProviderBridge speechProviderBridge, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechProviderBridge$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return Boolean.valueOf(SpeechProviderBridge.record$lambda$5());
                }
            };
        }
        return speechProviderBridge.record(i, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean record$lambda$5() {
        return false;
    }

    public final CaptureOutcome record(int seconds, Function0<Boolean> isCancelled) throws Exception {
        Exception exc;
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        int minBuf = AudioRecord.getMinBufferSize(SpeechAudio.SAMPLE_RATE, 16, 2);
        if (minBuf <= 0) {
            return new CaptureOutcome.Failed("audio_error", "AudioRecord reports no usable buffer size.");
        }
        try {
            AudioRecord recorder = new AudioRecord(1, SpeechAudio.SAMPLE_RATE, 16, 2, minBuf * 4);
            try {
                try {
                    if (recorder.getState() != 1) {
                        CaptureOutcome.Failed failed = new CaptureOutcome.Failed(micCode(), "The microphone could not be opened (AudioRecord not initialized).");
                        try {
                            Result.Companion companion = Result.Companion;
                            SpeechProviderBridge speechProviderBridge = this;
                            recorder.stop();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        recorder.release();
                        return failed;
                    }
                    ByteArrayOutputStream pcm = new ByteArrayOutputStream();
                    byte[] buf = new byte[minBuf];
                    int wantBytes = RangesKt.coerceIn(seconds, 1, 60) * SpeechAudio.SAMPLE_RATE * 2;
                    long j = 1000;
                    long deadline = System.currentTimeMillis() + (((long) seconds) * 1000) + 2000;
                    recorder.startRecording();
                    long nextSilenceCheck = System.currentTimeMillis() + 400;
                    long nextCancelCheck = System.currentTimeMillis() + 250;
                    while (pcm.size() < wantBytes && System.currentTimeMillis() < deadline) {
                        long now = System.currentTimeMillis();
                        if (now >= nextCancelCheck) {
                            nextCancelCheck = now + 250;
                            if (((Boolean) isCancelled.invoke()).booleanValue()) {
                                CaptureOutcome.Cancelled cancelled = CaptureOutcome.Cancelled.INSTANCE;
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    SpeechProviderBridge speechProviderBridge2 = this;
                                    recorder.stop();
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th2));
                                }
                                recorder.release();
                                return cancelled;
                            }
                        }
                        if (now >= nextSilenceCheck) {
                            nextSilenceCheck = now + j;
                            if (MicInUse.INSTANCE.isSilenced(this.context, recorder.getAudioSessionId())) {
                                CaptureOutcome.Failed failed2 = new CaptureOutcome.Failed("mic_in_use", "Another app or a call is using the microphone; the recording was silenced.");
                                try {
                                    Result.Companion companion5 = Result.Companion;
                                    SpeechProviderBridge speechProviderBridge3 = this;
                                    recorder.stop();
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th3));
                                }
                                recorder.release();
                                return failed2;
                            }
                        }
                        int n = recorder.read(buf, 0, Math.min(buf.length, wantBytes - pcm.size()));
                        if (n > 0) {
                            pcm.write(buf, 0, n);
                        }
                        j = 1000;
                    }
                    byte[] bytes = pcm.toByteArray();
                    VoiceProvider.Companion companion7 = VoiceProvider.Companion;
                    Intrinsics.checkNotNull(bytes);
                    try {
                        try {
                            CaptureOutcome.Ok ok = new CaptureOutcome.Ok(companion7.wrapPcm16InWav(bytes, SpeechAudio.SAMPLE_RATE), ((double) bytes.length) / (((double) SpeechAudio.SAMPLE_RATE) * 2.0d));
                            try {
                                Result.Companion companion8 = Result.Companion;
                                SpeechProviderBridge speechProviderBridge4 = this;
                                recorder.stop();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th4) {
                                Result.Companion companion9 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th4));
                            }
                            recorder.release();
                            return ok;
                        } catch (Exception e) {
                            e = e;
                            CaptureOutcome.Failed failed3 = new CaptureOutcome.Failed(micCode(), "Recording failed: " + e.getMessage());
                            Result.Companion companion10 = Result.Companion;
                            recorder.stop();
                            Result.constructor-impl(Unit.INSTANCE);
                            recorder.release();
                            return failed3;
                        }
                    } catch (Throwable e2) {
                        exc = e2;
                        try {
                            Result.Companion companion11 = Result.Companion;
                            recorder.stop();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion12 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th5));
                        }
                        recorder.release();
                        throw exc;
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th6) {
                    exc = th6;
                    Result.Companion companion13 = Result.Companion;
                    recorder.stop();
                    Result.constructor-impl(Unit.INSTANCE);
                    recorder.release();
                    throw exc;
                }
            } catch (Exception e4) {
                e = e4;
            } catch (Throwable th7) {
                exc = th7;
            }
            CaptureOutcome.Failed failed4 = new CaptureOutcome.Failed(micCode(), "Recording failed: " + e.getMessage());
            try {
                Result.Companion companion14 = Result.Companion;
                recorder.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th8) {
                Result.Companion companion15 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th8));
            }
            recorder.release();
            return failed4;
        } catch (Exception e5) {
            return new CaptureOutcome.Failed(micCode(), "The microphone could not be opened: " + e5.getMessage());
        }
    }

    private final String micCode() {
        return MicInUse.captureFailure$default(MicInUse.INSTANCE, this.context, (Integer) null, 2, (Object) null) == RecognitionError.MIC_IN_USE ? "mic_in_use" : "audio_error";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DecodeOutcome decode$default(SpeechProviderBridge speechProviderBridge, File file, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechProviderBridge$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Boolean.valueOf(SpeechProviderBridge.decode$lambda$7());
                }
            };
        }
        return speechProviderBridge.decode(file, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean decode$lambda$7() {
        return false;
    }

    public final DecodeOutcome decode(File file, Function0<Boolean> isCancelled) {
        Object obj;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        long size = file.length();
        if (size > SpeechAudio.MAX_FILE_BYTES) {
            return new DecodeOutcome.Failed("file_too_large", "The file is " + (size / ((long) 1048576)) + " MB; the limit is 100 MB.");
        }
        byte[] head = new byte[44];
        try {
            Result.Companion companion = Result.Companion;
            SpeechProviderBridge speechProviderBridge = this;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream it = fileInputStream;
                int i = it.read(head);
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                obj = Result.constructor-impl(Integer.valueOf(i));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            return new DecodeOutcome.Failed("file_unreadable", "The file could not be read: " + th4.getMessage());
        }
        int read = ((Number) obj).intValue();
        SpeechAudio speechAudio = SpeechAudio.INSTANCE;
        byte[] bArrCopyOf = Arrays.copyOf(head, Math.max(read, 0));
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        SpeechAudio.Format format = speechAudio.sniff(bArrCopyOf);
        if (!SpeechAudio.INSTANCE.passThrough(format, size)) {
            return decodeWithMediaCodec(file, format, isCancelled);
        }
        byte[] h = Arrays.copyOf(head, Math.max(read, 0));
        Intrinsics.checkNotNullExpressionValue(h, "copyOf(...)");
        return new DecodeOutcome.Ok(FilesKt.readBytes(file), SpeechAudio.INSTANCE.wavSeconds(h, size), format, false);
    }

    /* JADX WARN: Code duplicated, block: B:218:0x050e A[Catch: all -> 0x0519, TryCatch #44 {all -> 0x0519, blocks: (B:216:0x0504, B:218:0x050e, B:220:0x0515), top: B:308:0x0504 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0514  */
    /* JADX WARN: Code duplicated, block: B:226:0x052d A[Catch: all -> 0x0538, TryCatch #21 {all -> 0x0538, blocks: (B:224:0x0523, B:226:0x052d, B:228:0x0534), top: B:291:0x0523 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0533  */
    /* JADX WARN: Code duplicated, block: B:240:0x056d A[Catch: all -> 0x0578, TryCatch #20 {all -> 0x0578, blocks: (B:238:0x0563, B:240:0x056d, B:242:0x0574), top: B:289:0x0563 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0573  */
    /* JADX WARN: Code duplicated, block: B:248:0x058c A[Catch: all -> 0x0597, TryCatch #42 {all -> 0x0597, blocks: (B:246:0x0582, B:248:0x058c, B:250:0x0593), top: B:306:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0592  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[LOOP:0: B:5:0x0026->B:24:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x05b2 A[Catch: all -> 0x05bd, TryCatch #25 {all -> 0x05bd, blocks: (B:258:0x05a8, B:260:0x05b2, B:262:0x05b9), top: B:293:0x05a8 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:268:0x05d1 A[Catch: all -> 0x05dc, TryCatch #47 {all -> 0x05dc, blocks: (B:266:0x05c7, B:268:0x05d1, B:270:0x05d8), top: B:310:0x05c7 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x05d7  */
    private final DecodeOutcome decodeWithMediaCodec(File file, SpeechAudio.Format format, Function0<Boolean> isCancelled) {
        OutOfMemoryError outOfMemoryError;
        MediaCodec mediaCodecCreateDecoderByType;
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        MediaCodec mediaCodec3;
        MediaCodec mediaCodec4;
        String str;
        String str2;
        Object codec;
        String str3;
        Object codec2;
        MediaCodec mediaCodec5;
        Object obj;
        MediaCodec mediaCodec6;
        Object obj2;
        MediaCodec mediaCodec7;
        Object obj3;
        MediaCodec mediaCodec8;
        Object obj4;
        MediaCodec mediaCodec9;
        Object element$iv;
        short[] sArrFinish;
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        String str4;
        int rate;
        Unit unit5;
        Unit unit6;
        boolean z;
        String str5 = "channel-count";
        String str6 = "sample-rate";
        String str7 = TAG;
        String str8 = "unsupported_format";
        MediaExtractor extractor = new MediaExtractor();
        MediaCodec mediaCodec10 = null;
        try {
            try {
                try {
                    try {
                        extractor.setDataSource(file.getAbsolutePath());
                        int outIdx = 0;
                        Iterable $this$firstOrNull$iv = RangesKt.until(0, extractor.getTrackCount());
                        Iterator it = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                mediaCodec9 = mediaCodec10;
                                element$iv = null;
                                break;
                            }
                            try {
                                element$iv = it.next();
                                String string = extractor.getTrackFormat(((Number) element$iv).intValue()).getString("mime");
                                if (string != null) {
                                    mediaCodec9 = mediaCodec10;
                                    try {
                                        try {
                                            if (StringsKt.startsWith$default(string, "audio/", false, 2, (Object) null)) {
                                                z = true;
                                            }
                                            if (!z) {
                                                break;
                                            }
                                            mediaCodec10 = mediaCodec9;
                                        } catch (Throwable th) {
                                            outOfMemoryError = th;
                                            mediaCodecCreateDecoderByType = mediaCodec9;
                                            mediaCodec10 = null;
                                            try {
                                                Result.Companion companion = Result.Companion;
                                                mediaCodec3 = mediaCodecCreateDecoderByType;
                                                if (mediaCodec3 != null) {
                                                    mediaCodec3.stop();
                                                    mediaCodec4 = Unit.INSTANCE;
                                                } else {
                                                    mediaCodec4 = mediaCodec10;
                                                }
                                                Result.constructor-impl(mediaCodec4);
                                            } catch (Throwable th2) {
                                                Result.Companion companion2 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th2));
                                            }
                                            try {
                                                Result.Companion companion3 = Result.Companion;
                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                if (mediaCodec != null) {
                                                    mediaCodec.release();
                                                    mediaCodec2 = Unit.INSTANCE;
                                                } else {
                                                    mediaCodec2 = mediaCodec10;
                                                }
                                                Result.constructor-impl(mediaCodec2);
                                            } catch (Throwable th3) {
                                                Result.Companion companion4 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th3));
                                            }
                                            extractor.release();
                                            throw outOfMemoryError;
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        str = TAG;
                                        str2 = "unsupported_format";
                                        mediaCodecCreateDecoderByType = mediaCodec9;
                                        codec = null;
                                    } catch (OutOfMemoryError e2) {
                                        e = e2;
                                        str3 = TAG;
                                        str2 = "unsupported_format";
                                        mediaCodecCreateDecoderByType = mediaCodec9;
                                        codec2 = null;
                                        AppLogger.INSTANCE.warning(str3, "decode ran out of memory");
                                        DecodeOutcome.Failed failed = new DecodeOutcome.Failed(str2, "Android ran out of memory decoding this file; trim or split it.");
                                        try {
                                            Result.Companion companion5 = Result.Companion;
                                            mediaCodec6 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec6 != null) {
                                                mediaCodec6.stop();
                                                obj2 = Unit.INSTANCE;
                                            } else {
                                                obj2 = codec2;
                                            }
                                            Result.constructor-impl(obj2);
                                        } catch (Throwable th4) {
                                            Result.Companion companion6 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th4));
                                        }
                                        try {
                                            Result.Companion companion7 = Result.Companion;
                                            mediaCodec5 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec5 != null) {
                                                mediaCodec5.release();
                                                obj = Unit.INSTANCE;
                                            } else {
                                                obj = codec2;
                                            }
                                            Result.constructor-impl(obj);
                                        } catch (Throwable th5) {
                                            Result.Companion companion8 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th5));
                                        }
                                        extractor.release();
                                        return failed;
                                    }
                                } else {
                                    mediaCodec9 = mediaCodec10;
                                }
                                z = false;
                                if (!z) {
                                    break;
                                }
                                mediaCodec10 = mediaCodec9;
                            } catch (Exception e3) {
                                e = e3;
                                str = TAG;
                                str2 = "unsupported_format";
                                mediaCodecCreateDecoderByType = mediaCodec10;
                                codec = null;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                str3 = TAG;
                                str2 = "unsupported_format";
                                mediaCodecCreateDecoderByType = mediaCodec10;
                                codec2 = null;
                            } catch (Throwable th6) {
                                outOfMemoryError = th6;
                                mediaCodecCreateDecoderByType = mediaCodec10;
                                mediaCodec10 = null;
                                Result.Companion companion9 = Result.Companion;
                                mediaCodec3 = mediaCodecCreateDecoderByType;
                                if (mediaCodec3 != null) {
                                    mediaCodec3.stop();
                                    mediaCodec4 = Unit.INSTANCE;
                                } else {
                                    mediaCodec4 = mediaCodec10;
                                }
                                Result.constructor-impl(mediaCodec4);
                                Result.Companion companion10 = Result.Companion;
                                mediaCodec = mediaCodecCreateDecoderByType;
                                if (mediaCodec != null) {
                                    mediaCodec.release();
                                    mediaCodec2 = Unit.INSTANCE;
                                } else {
                                    mediaCodec2 = mediaCodec10;
                                }
                                Result.constructor-impl(mediaCodec2);
                                extractor.release();
                                throw outOfMemoryError;
                            }
                        }
                        try {
                            Integer num = (Integer) element$iv;
                            if (num != null) {
                                try {
                                    int track = num.intValue();
                                    extractor.selectTrack(track);
                                    MediaFormat inFormat = extractor.getTrackFormat(track);
                                    Intrinsics.checkNotNullExpressionValue(inFormat, "getTrackFormat(...)");
                                    String mime = inFormat.getString("mime");
                                    Intrinsics.checkNotNull(mime);
                                    int rate2 = inFormat.getInteger("sample-rate");
                                    int channels = inFormat.getInteger("channel-count");
                                    mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mime);
                                    try {
                                        try {
                                            mediaCodecCreateDecoderByType.configure(inFormat, (Surface) null, (MediaCrypto) null, 0);
                                            mediaCodecCreateDecoderByType.start();
                                            Ref.ObjectRef resampler = new Ref.ObjectRef();
                                            short[] scratch = new short[0];
                                            long totalFrames = 0;
                                            MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
                                            boolean inputDone = false;
                                            boolean outputDone = false;
                                            while (!outputDone) {
                                                try {
                                                    if (((Boolean) isCancelled.invoke()).booleanValue()) {
                                                        DecodeOutcome.Failed failed2 = new DecodeOutcome.Failed("cancelled", "The caller stopped before the audio was decoded.");
                                                        try {
                                                            Result.Companion companion11 = Result.Companion;
                                                            SpeechProviderBridge speechProviderBridge = this;
                                                            if (mediaCodecCreateDecoderByType != null) {
                                                                mediaCodecCreateDecoderByType.stop();
                                                                unit4 = Unit.INSTANCE;
                                                            } else {
                                                                unit4 = null;
                                                            }
                                                            Result.constructor-impl(unit4);
                                                        } catch (Throwable th7) {
                                                            Result.Companion companion12 = Result.Companion;
                                                            Result.constructor-impl(ResultKt.createFailure(th7));
                                                        }
                                                        try {
                                                            Result.Companion companion13 = Result.Companion;
                                                            SpeechProviderBridge speechProviderBridge2 = this;
                                                            if (mediaCodecCreateDecoderByType != null) {
                                                                mediaCodecCreateDecoderByType.release();
                                                                unit3 = Unit.INSTANCE;
                                                            } else {
                                                                unit3 = null;
                                                            }
                                                            Result.constructor-impl(unit3);
                                                        } catch (Throwable th8) {
                                                            Result.Companion companion14 = Result.Companion;
                                                            Result.constructor-impl(ResultKt.createFailure(th8));
                                                        }
                                                        extractor.release();
                                                        return failed2;
                                                    }
                                                    Ref.ObjectRef resampler2 = resampler;
                                                    if (!inputDone) {
                                                        try {
                                                            int inIdx = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                                                            if (inIdx >= 0) {
                                                                ByteBuffer buf = mediaCodecCreateDecoderByType.getInputBuffer(inIdx);
                                                                Intrinsics.checkNotNull(buf);
                                                                int n = extractor.readSampleData(buf, outIdx);
                                                                if (n < 0) {
                                                                    mediaCodecCreateDecoderByType.queueInputBuffer(inIdx, 0, 0, 0L, 4);
                                                                    inputDone = true;
                                                                } else {
                                                                    mediaCodecCreateDecoderByType.queueInputBuffer(inIdx, 0, n, extractor.getSampleTime(), 0);
                                                                    extractor.advance();
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            str = str7;
                                                            str2 = str8;
                                                            codec = null;
                                                        } catch (OutOfMemoryError e6) {
                                                            e = e6;
                                                            str3 = str7;
                                                            str2 = str8;
                                                            codec2 = null;
                                                            AppLogger.INSTANCE.warning(str3, "decode ran out of memory");
                                                            DecodeOutcome.Failed failed3 = new DecodeOutcome.Failed(str2, "Android ran out of memory decoding this file; trim or split it.");
                                                            Result.Companion companion15 = Result.Companion;
                                                            mediaCodec6 = mediaCodecCreateDecoderByType;
                                                            if (mediaCodec6 != null) {
                                                                mediaCodec6.stop();
                                                                obj2 = Unit.INSTANCE;
                                                            } else {
                                                                obj2 = codec2;
                                                            }
                                                            Result.constructor-impl(obj2);
                                                            Result.Companion companion16 = Result.Companion;
                                                            mediaCodec5 = mediaCodecCreateDecoderByType;
                                                            if (mediaCodec5 != null) {
                                                                mediaCodec5.release();
                                                                obj = Unit.INSTANCE;
                                                            } else {
                                                                obj = codec2;
                                                            }
                                                            Result.constructor-impl(obj);
                                                            extractor.release();
                                                            return failed3;
                                                        }
                                                    }
                                                    int rate3 = rate2;
                                                    info = info;
                                                    int outIdx2 = mediaCodecCreateDecoderByType.dequeueOutputBuffer(info, 10000L);
                                                    if (outIdx2 == -2) {
                                                        MediaFormat f = mediaCodecCreateDecoderByType.getOutputFormat();
                                                        Intrinsics.checkNotNullExpressionValue(f, "getOutputFormat(...)");
                                                        int rate4 = f.getInteger(str6);
                                                        int rate5 = f.getInteger(str5);
                                                        channels = rate5;
                                                        rate2 = rate4;
                                                        resampler = resampler2;
                                                        outIdx = 0;
                                                    } else if (outIdx2 >= 0) {
                                                        ByteBuffer out = mediaCodecCreateDecoderByType.getOutputBuffer(outIdx2);
                                                        Intrinsics.checkNotNull(out);
                                                        out.position(info.offset);
                                                        String str9 = str5;
                                                        out.limit(info.offset + info.size);
                                                        int count = info.size / 2;
                                                        if (scratch.length < count) {
                                                            scratch = new short[count];
                                                        }
                                                        String str10 = str6;
                                                        out.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(scratch, 0, count);
                                                        resampler = resampler2;
                                                        SpeechAudio.StreamingResampler it2 = (SpeechAudio.StreamingResampler) resampler.element;
                                                        if (it2 == null) {
                                                            str = str7;
                                                            try {
                                                                str4 = str8;
                                                                rate = rate3;
                                                                try {
                                                                    it2 = new SpeechAudio.StreamingResampler(channels, rate, SpeechAudio.SAMPLE_RATE, 9600000);
                                                                    resampler.element = it2;
                                                                } catch (Exception e7) {
                                                                    e = e7;
                                                                    str2 = str4;
                                                                    codec = null;
                                                                } catch (OutOfMemoryError e8) {
                                                                    e = e8;
                                                                    str3 = str;
                                                                    str2 = str4;
                                                                    codec2 = null;
                                                                    AppLogger.INSTANCE.warning(str3, "decode ran out of memory");
                                                                    DecodeOutcome.Failed failed4 = new DecodeOutcome.Failed(str2, "Android ran out of memory decoding this file; trim or split it.");
                                                                    Result.Companion companion17 = Result.Companion;
                                                                    mediaCodec6 = mediaCodecCreateDecoderByType;
                                                                    if (mediaCodec6 != null) {
                                                                        mediaCodec6.stop();
                                                                        obj2 = Unit.INSTANCE;
                                                                    } else {
                                                                        obj2 = codec2;
                                                                    }
                                                                    Result.constructor-impl(obj2);
                                                                    Result.Companion companion18 = Result.Companion;
                                                                    mediaCodec5 = mediaCodecCreateDecoderByType;
                                                                    if (mediaCodec5 != null) {
                                                                        mediaCodec5.release();
                                                                        obj = Unit.INSTANCE;
                                                                    } else {
                                                                        obj = codec2;
                                                                    }
                                                                    Result.constructor-impl(obj);
                                                                    extractor.release();
                                                                    return failed4;
                                                                }
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                str2 = str8;
                                                                codec = null;
                                                            } catch (OutOfMemoryError e10) {
                                                                e = e10;
                                                                str3 = str;
                                                                str2 = str8;
                                                                codec2 = null;
                                                            }
                                                        } else {
                                                            str = str7;
                                                            str4 = str8;
                                                            rate = rate3;
                                                        }
                                                        SpeechAudio.StreamingResampler r = it2;
                                                        r.push(scratch, count);
                                                        totalFrames += (long) (count / Math.max(channels, 1));
                                                        mediaCodecCreateDecoderByType.releaseOutputBuffer(outIdx2, false);
                                                        if ((info.flags & 4) != 0) {
                                                            outputDone = true;
                                                        }
                                                        if (totalFrames > ((long) rate) * ((long) SpeechAudio.MAX_FILE_SECONDS)) {
                                                            DecodeOutcome.Failed failed5 = new DecodeOutcome.Failed("audio_too_long", "The audio is longer than 10 minutes; trim it or split it.");
                                                            try {
                                                                Result.Companion companion19 = Result.Companion;
                                                                SpeechProviderBridge speechProviderBridge3 = this;
                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                    mediaCodecCreateDecoderByType.stop();
                                                                    unit6 = Unit.INSTANCE;
                                                                } else {
                                                                    unit6 = null;
                                                                }
                                                                Result.constructor-impl(unit6);
                                                            } catch (Throwable th9) {
                                                                Result.Companion companion20 = Result.Companion;
                                                                Result.constructor-impl(ResultKt.createFailure(th9));
                                                            }
                                                            try {
                                                                Result.Companion companion21 = Result.Companion;
                                                                SpeechProviderBridge speechProviderBridge4 = this;
                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                    mediaCodecCreateDecoderByType.release();
                                                                    unit5 = Unit.INSTANCE;
                                                                } else {
                                                                    unit5 = null;
                                                                }
                                                                Result.constructor-impl(unit5);
                                                            } catch (Throwable th10) {
                                                                Result.Companion companion22 = Result.Companion;
                                                                Result.constructor-impl(ResultKt.createFailure(th10));
                                                            }
                                                            extractor.release();
                                                            return failed5;
                                                        }
                                                        rate2 = rate;
                                                        str5 = str9;
                                                        str6 = str10;
                                                        str7 = str;
                                                        str8 = str4;
                                                        outIdx = 0;
                                                    } else {
                                                        resampler = resampler2;
                                                        rate2 = rate3;
                                                        str8 = str8;
                                                        outIdx = 0;
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    str = str7;
                                                    str2 = str8;
                                                    codec = null;
                                                } catch (OutOfMemoryError e12) {
                                                    e = e12;
                                                    str3 = str7;
                                                    str2 = str8;
                                                    codec2 = null;
                                                }
                                                Exception e13 = e;
                                                AppLogger.INSTANCE.warning(str, "decode failed: " + e13.getMessage());
                                                DecodeOutcome.Failed failed6 = new DecodeOutcome.Failed(str2, "Android could not decode this file (detected: " + format.getLabel() + "): " + e13.getMessage());
                                                try {
                                                    Result.Companion companion23 = Result.Companion;
                                                    mediaCodec8 = mediaCodecCreateDecoderByType;
                                                    if (mediaCodec8 != null) {
                                                        mediaCodec8.stop();
                                                        obj4 = Unit.INSTANCE;
                                                    } else {
                                                        obj4 = codec;
                                                    }
                                                    Result.constructor-impl(obj4);
                                                } catch (Throwable th11) {
                                                    Result.Companion companion24 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th11));
                                                }
                                                try {
                                                    Result.Companion companion25 = Result.Companion;
                                                    mediaCodec7 = mediaCodecCreateDecoderByType;
                                                    if (mediaCodec7 != null) {
                                                        mediaCodec7.release();
                                                        obj3 = Unit.INSTANCE;
                                                    } else {
                                                        obj3 = codec;
                                                    }
                                                    Result.constructor-impl(obj3);
                                                } catch (Throwable th12) {
                                                    Result.Companion companion26 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th12));
                                                }
                                                extractor.release();
                                                return failed6;
                                            }
                                            str = str7;
                                            String str11 = str8;
                                            SpeechAudio.StreamingResampler streamingResampler = (SpeechAudio.StreamingResampler) resampler.element;
                                            if (streamingResampler == null || (sArrFinish = streamingResampler.finish()) == null) {
                                                sArrFinish = new short[0];
                                            }
                                            short[] mono = sArrFinish;
                                            byte[] wav = VoiceProvider.Companion.wrapPcm16InWav(SpeechAudio.INSTANCE.toLittleEndianBytes(mono), SpeechAudio.SAMPLE_RATE);
                                            try {
                                                DecodeOutcome.Ok ok = new DecodeOutcome.Ok(wav, Double.valueOf(((double) mono.length) / 16000.0d), format, true);
                                                try {
                                                    Result.Companion companion27 = Result.Companion;
                                                    SpeechProviderBridge speechProviderBridge5 = this;
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        mediaCodecCreateDecoderByType.stop();
                                                        unit2 = Unit.INSTANCE;
                                                    } else {
                                                        unit2 = null;
                                                    }
                                                    Result.constructor-impl(unit2);
                                                } catch (Throwable th13) {
                                                    Result.Companion companion28 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th13));
                                                }
                                                try {
                                                    Result.Companion companion29 = Result.Companion;
                                                    SpeechProviderBridge speechProviderBridge6 = this;
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        mediaCodecCreateDecoderByType.release();
                                                        unit = Unit.INSTANCE;
                                                    } else {
                                                        unit = null;
                                                    }
                                                    Result.constructor-impl(unit);
                                                } catch (Throwable th14) {
                                                    Result.Companion companion30 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th14));
                                                }
                                                extractor.release();
                                                return ok;
                                            } catch (Exception e14) {
                                                e = e14;
                                                str2 = str11;
                                                codec = null;
                                            } catch (OutOfMemoryError e15) {
                                                e = e15;
                                                str3 = str;
                                                str2 = str11;
                                                codec2 = null;
                                                AppLogger.INSTANCE.warning(str3, "decode ran out of memory");
                                                DecodeOutcome.Failed failed7 = new DecodeOutcome.Failed(str2, "Android ran out of memory decoding this file; trim or split it.");
                                                Result.Companion companion110 = Result.Companion;
                                                mediaCodec6 = mediaCodecCreateDecoderByType;
                                                if (mediaCodec6 != null) {
                                                    mediaCodec6.stop();
                                                    obj2 = Unit.INSTANCE;
                                                } else {
                                                    obj2 = codec2;
                                                }
                                                Result.constructor-impl(obj2);
                                                Result.Companion companion111 = Result.Companion;
                                                mediaCodec5 = mediaCodecCreateDecoderByType;
                                                if (mediaCodec5 != null) {
                                                    mediaCodec5.release();
                                                    obj = Unit.INSTANCE;
                                                } else {
                                                    obj = codec2;
                                                }
                                                Result.constructor-impl(obj);
                                                extractor.release();
                                                return failed7;
                                            } catch (Throwable th15) {
                                                outOfMemoryError = th15;
                                                mediaCodec10 = null;
                                                Result.Companion companion31 = Result.Companion;
                                                mediaCodec3 = mediaCodecCreateDecoderByType;
                                                if (mediaCodec3 != null) {
                                                    mediaCodec3.stop();
                                                    mediaCodec4 = Unit.INSTANCE;
                                                } else {
                                                    mediaCodec4 = mediaCodec10;
                                                }
                                                Result.constructor-impl(mediaCodec4);
                                                Result.Companion companion112 = Result.Companion;
                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                if (mediaCodec != null) {
                                                    mediaCodec.release();
                                                    mediaCodec2 = Unit.INSTANCE;
                                                } else {
                                                    mediaCodec2 = mediaCodec10;
                                                }
                                                Result.constructor-impl(mediaCodec2);
                                                extractor.release();
                                                throw outOfMemoryError;
                                            }
                                        } catch (Throwable th16) {
                                            outOfMemoryError = th16;
                                            mediaCodec10 = null;
                                        }
                                    } catch (Exception e16) {
                                        e = e16;
                                        str = TAG;
                                        str2 = "unsupported_format";
                                        codec = null;
                                    } catch (OutOfMemoryError e17) {
                                        e = e17;
                                        str3 = TAG;
                                        str2 = "unsupported_format";
                                        codec2 = null;
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    str = TAG;
                                    mediaCodecCreateDecoderByType = mediaCodec9;
                                    str2 = "unsupported_format";
                                    codec = null;
                                } catch (OutOfMemoryError e19) {
                                    e = e19;
                                    mediaCodecCreateDecoderByType = mediaCodec9;
                                    str3 = TAG;
                                    str2 = "unsupported_format";
                                    codec2 = null;
                                }
                            } else {
                                str = TAG;
                                try {
                                    try {
                                        str2 = "unsupported_format";
                                        try {
                                            DecodeOutcome.Failed failed8 = new DecodeOutcome.Failed(str2, "No audio track Android can read was found (detected: " + format.getLabel() + ").");
                                            try {
                                                Result.Companion companion32 = Result.Companion;
                                                SpeechProviderBridge speechProviderBridge7 = this;
                                                Result.constructor-impl((Object) null);
                                            } catch (Throwable th17) {
                                                Result.Companion companion33 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th17));
                                            }
                                            try {
                                                Result.Companion companion34 = Result.Companion;
                                                SpeechProviderBridge speechProviderBridge8 = this;
                                                Result.constructor-impl((Object) null);
                                            } catch (Throwable th18) {
                                                Result.Companion companion35 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th18));
                                            }
                                            extractor.release();
                                            return failed8;
                                        } catch (Exception e20) {
                                            e = e20;
                                            codec = null;
                                            mediaCodecCreateDecoderByType = mediaCodec9;
                                            Exception e110 = e;
                                            AppLogger.INSTANCE.warning(str, "decode failed: " + e110.getMessage());
                                            DecodeOutcome.Failed failed9 = new DecodeOutcome.Failed(str2, "Android could not decode this file (detected: " + format.getLabel() + "): " + e110.getMessage());
                                            Result.Companion companion210 = Result.Companion;
                                            mediaCodec8 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec8 != null) {
                                                mediaCodec8.stop();
                                                obj4 = Unit.INSTANCE;
                                            } else {
                                                obj4 = codec;
                                            }
                                            Result.constructor-impl(obj4);
                                            Result.Companion companion211 = Result.Companion;
                                            mediaCodec7 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec7 != null) {
                                                mediaCodec7.release();
                                                obj3 = Unit.INSTANCE;
                                            } else {
                                                obj3 = codec;
                                            }
                                            Result.constructor-impl(obj3);
                                            extractor.release();
                                            return failed9;
                                        } catch (OutOfMemoryError e21) {
                                            e = e21;
                                            codec2 = null;
                                            mediaCodecCreateDecoderByType = mediaCodec9;
                                            str3 = str;
                                            AppLogger.INSTANCE.warning(str3, "decode ran out of memory");
                                            DecodeOutcome.Failed failed10 = new DecodeOutcome.Failed(str2, "Android ran out of memory decoding this file; trim or split it.");
                                            Result.Companion companion113 = Result.Companion;
                                            mediaCodec6 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec6 != null) {
                                                mediaCodec6.stop();
                                                obj2 = Unit.INSTANCE;
                                            } else {
                                                obj2 = codec2;
                                            }
                                            Result.constructor-impl(obj2);
                                            Result.Companion companion114 = Result.Companion;
                                            mediaCodec5 = mediaCodecCreateDecoderByType;
                                            if (mediaCodec5 != null) {
                                                mediaCodec5.release();
                                                obj = Unit.INSTANCE;
                                            } else {
                                                obj = codec2;
                                            }
                                            Result.constructor-impl(obj);
                                            extractor.release();
                                            return failed10;
                                        }
                                    } catch (Throwable th19) {
                                        th = th19;
                                        mediaCodec10 = null;
                                        outOfMemoryError = th;
                                        mediaCodecCreateDecoderByType = mediaCodec9;
                                        Result.Companion companion36 = Result.Companion;
                                        mediaCodec3 = mediaCodecCreateDecoderByType;
                                        if (mediaCodec3 != null) {
                                            mediaCodec3.stop();
                                            mediaCodec4 = Unit.INSTANCE;
                                        } else {
                                            mediaCodec4 = mediaCodec10;
                                        }
                                        Result.constructor-impl(mediaCodec4);
                                        Result.Companion companion115 = Result.Companion;
                                        mediaCodec = mediaCodecCreateDecoderByType;
                                        if (mediaCodec != null) {
                                            mediaCodec.release();
                                            mediaCodec2 = Unit.INSTANCE;
                                        } else {
                                            mediaCodec2 = mediaCodec10;
                                        }
                                        Result.constructor-impl(mediaCodec2);
                                        extractor.release();
                                        throw outOfMemoryError;
                                    }
                                } catch (Exception e22) {
                                    e = e22;
                                    str2 = "unsupported_format";
                                } catch (OutOfMemoryError e23) {
                                    e = e23;
                                    str2 = "unsupported_format";
                                }
                            }
                        } catch (Exception e24) {
                            e = e24;
                            str = TAG;
                            str2 = "unsupported_format";
                        } catch (OutOfMemoryError e25) {
                            e = e25;
                            str = TAG;
                            str2 = "unsupported_format";
                        } catch (Throwable th20) {
                            th = th20;
                        }
                    } catch (OutOfMemoryError e26) {
                        e = e26;
                        str2 = "unsupported_format";
                        MediaCodec mediaCodec11 = mediaCodec10;
                        codec2 = null;
                        mediaCodecCreateDecoderByType = mediaCodec11;
                        str3 = TAG;
                    }
                } catch (OutOfMemoryError e27) {
                    e = e27;
                    str3 = TAG;
                    str2 = "unsupported_format";
                    codec2 = null;
                    mediaCodecCreateDecoderByType = null;
                }
            } catch (Exception e28) {
                e = e28;
                str = TAG;
                str2 = "unsupported_format";
                MediaCodec mediaCodec12 = mediaCodec10;
                codec = null;
                mediaCodecCreateDecoderByType = mediaCodec12;
            } catch (Throwable th21) {
                MediaCodec mediaCodec13 = mediaCodec10;
                mediaCodec10 = null;
                outOfMemoryError = th21;
                mediaCodecCreateDecoderByType = mediaCodec13;
            }
        } catch (Throwable e29) {
            outOfMemoryError = e29;
        }
    }

    public final ProviderOutcome transcribe(byte[] wav, String language) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        ProviderRepository repo = repository();
        if (repo == null) {
            return ProviderOutcome.NoModel.INSTANCE;
        }
        List<Pair<ProviderInstance, ModelEntry>> listCandidates = candidates();
        if (listCandidates.isEmpty()) {
            return ProviderOutcome.NoModel.INSTANCE;
        }
        List errors = new ArrayList();
        for (Pair<ProviderInstance, ModelEntry> pair : listCandidates) {
            ProviderInstance instance = (ProviderInstance) pair.component1();
            ModelEntry entry = (ModelEntry) pair.component2();
            SpeechEngines.VoiceModel model = describe(instance, entry);
            String key = repo.loadApiKey(instance.getId());
            VoiceProvider provider = VoiceProviderFactory.INSTANCE.make(instance, key);
            if (provider == null) {
                errors.add(TuplesKt.to(model, "This provider type cannot serve voice input."));
            } else {
                try {
                    try {
                        VoiceInputResponse response = (VoiceInputResponse) BuildersKt.runBlocking$default((CoroutineContext) null, new SpeechProviderBridge$transcribe$response$1(provider, wav, entry, language, null), 1, (Object) null);
                        return new ProviderOutcome.Success(StringsKt.trim(response.getText()).toString(), model);
                    } catch (Exception e) {
                        e = e;
                        AppLogger.INSTANCE.warning(TAG, "provider " + instance.getLabel() + " failed: " + e.getClass().getSimpleName());
                        List list = errors;
                        SpeechAudioRedact speechAudioRedact = SpeechAudioRedact.INSTANCE;
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        list.add(TuplesKt.to(model, speechAudioRedact.redact(message, key)));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }
        return new ProviderOutcome.Failed(errors);
    }
}
