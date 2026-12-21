package com.openminis.app.mikova.voice;

import android.util.Log;
import androidx.autofill.HintConstants;
import com.openminis.app.BuildConfig;
import com.openminis.app.data.model.VoiceRole;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SherpaVoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0007J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0001J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0001J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0001J\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fJ \u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0001J\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fJ$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0014\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0001J \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/mikova/voice/SherpaJni;", "", "<init>", "()V", "TAG", "", "loaded", "", "lock", "load", "buildOnlineRecognizer", "cfg", "", "createStream", "recognizer", "acceptWaveform", "stream", "samples", "", "sampleRate", "", "inputFinished", "isReady", "decode", "isEndpoint", "reset", "resultText", "buildOfflineRecognizer", "recognizeOffline", "releaseOffline", "buildOfflineTts", "generate", "Lkotlin/Pair;", VoiceRole.TTS, "text", "releaseTts", "setField", "", "target", HintConstants.AUTOFILL_HINT_NAME, "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SherpaJni {
    private static final String TAG = "SherpaJni";
    private static volatile boolean loaded;
    public static final SherpaJni INSTANCE = new SherpaJni();
    private static final Object lock = new Object();
    public static final int $stable = 8;

    private SherpaJni() {
    }

    public final boolean load() {
        Object objM13175constructorimpl;
        if (loaded) {
            return true;
        }
        synchronized (lock) {
            if (loaded) {
                return true;
            }
            SherpaJni sherpaJni = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                System.loadLibrary("sherpa-onnx-jni");
                Class.forName("com.k2fsa.sherpa.onnx.OnlineRecognizer");
                objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("com.k2fsa.sherpa.onnx.OfflineTts"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            boolean ok = Result.m13182isSuccessimpl(objM13175constructorimpl);
            if (ok) {
                loaded = true;
            } else {
                Log.w(TAG, "sherpa-onnx native not available; will fall back to platform engine");
            }
            return ok;
        }
    }

    public final Object buildOnlineRecognizer(Map<String, String> cfg) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni $this$buildOnlineRecognizer_u24lambda_u242 = this;
            Object transducer = Class.forName("com.k2fsa.sherpa.onnx.OnlineTransducerModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(transducer);
            String str = cfg.get("encoder");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            $this$buildOnlineRecognizer_u24lambda_u242.setField(transducer, "encoder", str);
            String str3 = cfg.get("decoder");
            if (str3 == null) {
                str3 = "";
            }
            $this$buildOnlineRecognizer_u24lambda_u242.setField(transducer, "decoder", str3);
            String str4 = cfg.get("joiner");
            if (str4 == null) {
                str4 = "";
            }
            $this$buildOnlineRecognizer_u24lambda_u242.setField(transducer, "joiner", str4);
            Object model = Class.forName("com.k2fsa.sherpa.onnx.OnlineModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(model);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(model, "transducer", transducer);
            String str5 = cfg.get("tokens");
            if (str5 != null) {
                str2 = str5;
            }
            $this$buildOnlineRecognizer_u24lambda_u242.setField(model, "tokens", str2);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(model, "numThreads", 2);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(model, BuildConfig.BUILD_TYPE, false);
            Object feat = Class.forName("com.k2fsa.sherpa.onnx.FeatureConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Class<?> cls = Class.forName("com.k2fsa.sherpa.onnx.OnlineRecognizerConfig");
            Object config = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNull(feat);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(config, "featConfig", feat);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(config, "modelConfig", model);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(config, "enableEndpoint", true);
            $this$buildOnlineRecognizer_u24lambda_u242.setField(config, "decodingMethod", "modified_beam_search");
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("com.k2fsa.sherpa.onnx.OnlineRecognizer").getDeclaredConstructor(cls).newInstance(config));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "buildOnlineRecognizer failed: " + it.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    public final Object createStream(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            objM13175constructorimpl = Result.m13175constructorimpl(recognizer.getClass().getMethod("createStream", new Class[0]).invoke(recognizer, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    public final boolean acceptWaveform(Object stream, float[] samples, int sampleRate) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(samples, "samples");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            stream.getClass().getMethod("acceptWaveform", float[].class, Integer.TYPE).invoke(stream, samples, Integer.valueOf(sampleRate));
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean inputFinished(Object stream) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(stream, "stream");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            stream.getClass().getMethod("inputFinished", new Class[0]).invoke(stream, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean isReady(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            Object objInvoke = recognizer.getClass().getMethod("isReady", new Class[0]).invoke(recognizer, new Object[0]);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(((Boolean) objInvoke).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean decode(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            recognizer.getClass().getMethod("decode", new Class[0]).invoke(recognizer, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean isEndpoint(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            Object objInvoke = recognizer.getClass().getMethod("isEndpoint", new Class[0]).invoke(recognizer, new Object[0]);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(((Boolean) objInvoke).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean reset(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            recognizer.getClass().getMethod("reset", new Class[0]).invoke(recognizer, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final String resultText(Object stream) {
        Object objM13175constructorimpl;
        Class<?> cls;
        Method method;
        Intrinsics.checkNotNullParameter(stream, "stream");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            Object result = stream.getClass().getMethod("getResult", new Class[0]).invoke(stream, new Object[0]);
            Object objInvoke = (result == null || (cls = result.getClass()) == null || (method = cls.getMethod("getText", new Class[0])) == null) ? null : method.invoke(result, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(objInvoke instanceof String ? (String) objInvoke : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final Object buildOfflineRecognizer(Map<String, String> cfg) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni $this$buildOfflineRecognizer_u24lambda_u2412 = this;
            Object transducer = Class.forName("com.k2fsa.sherpa.onnx.OfflineTransducerModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(transducer);
            String str = cfg.get("encoder");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(transducer, "encoder", str);
            String str3 = cfg.get("decoder");
            if (str3 == null) {
                str3 = "";
            }
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(transducer, "decoder", str3);
            String str4 = cfg.get("joiner");
            if (str4 == null) {
                str4 = "";
            }
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(transducer, "joiner", str4);
            Object model = Class.forName("com.k2fsa.sherpa.onnx.OfflineModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(model);
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(model, "transducer", transducer);
            String str5 = cfg.get("tokens");
            if (str5 != null) {
                str2 = str5;
            }
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(model, "tokens", str2);
            Class<?> cls = Class.forName("com.k2fsa.sherpa.onnx.OfflineRecognizerConfig");
            Object config = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(config);
            $this$buildOfflineRecognizer_u24lambda_u2412.setField(config, "modelConfig", model);
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("com.k2fsa.sherpa.onnx.OfflineRecognizer").getDeclaredConstructor(cls).newInstance(config));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "buildOfflineRecognizer failed: " + it.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    public final String recognizeOffline(Object recognizer, float[] samples, int sampleRate) {
        Object objM13175constructorimpl;
        Class<?> cls;
        Method method;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(samples, "samples");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            Object result = recognizer.getClass().getMethod("recognize", float[].class, Integer.TYPE).invoke(recognizer, samples, Integer.valueOf(sampleRate));
            Object objInvoke = (result == null || (cls = result.getClass()) == null || (method = cls.getMethod("getText", new Class[0])) == null) ? null : method.invoke(result, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(objInvoke instanceof String ? (String) objInvoke : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final boolean releaseOffline(Object recognizer) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            recognizer.getClass().getMethod("release", new Class[0]).invoke(recognizer, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final Object buildOfflineTts(Map<String, String> cfg) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni $this$buildOfflineTts_u24lambda_u2416 = this;
            Object vits = Class.forName("com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(vits);
            String str = cfg.get("model");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            $this$buildOfflineTts_u24lambda_u2416.setField(vits, "model", str);
            String str3 = cfg.get("tokens");
            if (str3 == null) {
                str3 = "";
            }
            $this$buildOfflineTts_u24lambda_u2416.setField(vits, "tokens", str3);
            String str4 = cfg.get("lexicon");
            if (str4 == null) {
                str4 = "";
            }
            $this$buildOfflineTts_u24lambda_u2416.setField(vits, "lexicon", str4);
            String str5 = cfg.get("dir");
            if (str5 != null) {
                str2 = str5;
            }
            $this$buildOfflineTts_u24lambda_u2416.setField(vits, "dataDir", str2);
            Object model = Class.forName("com.k2fsa.sherpa.onnx.OfflineTtsModelConfig").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(model);
            $this$buildOfflineTts_u24lambda_u2416.setField(model, "vits", vits);
            $this$buildOfflineTts_u24lambda_u2416.setField(model, "numThreads", 2);
            Class<?> cls = Class.forName("com.k2fsa.sherpa.onnx.OfflineTtsConfig");
            Object config = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(config);
            $this$buildOfflineTts_u24lambda_u2416.setField(config, "modelConfig", model);
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("com.k2fsa.sherpa.onnx.OfflineTts").getDeclaredConstructor(cls).newInstance(config));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "buildOfflineTts failed: " + it.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    public final Pair<float[], Integer> generate(Object tts, String text) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(tts, "tts");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            Object audio = tts.getClass().getMethod("generate", String.class, Integer.TYPE, Float.TYPE).invoke(tts, text, 0, Float.valueOf(1.0f));
            if (audio == null) {
                return null;
            }
            Object obj = audio.getClass().getField("samples").get(audio);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.FloatArray");
            float[] samples = (float[]) obj;
            int rate = audio.getClass().getField("sampleRate").getInt(audio);
            objM13175constructorimpl = Result.m13175constructorimpl(TuplesKt.to(samples, Integer.valueOf(rate)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Pair) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final boolean releaseTts(Object tts) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(tts, "tts");
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaJni sherpaJni = this;
            tts.getClass().getMethod("release", new Class[0]).invoke(tts, new Object[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final void setField(Object target, String name, Object value) throws IllegalAccessException {
        for (Class<?> superclass = target.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field f = superclass.getDeclaredField(name);
                f.setAccessible(true);
                f.set(target, value);
                return;
            } catch (NoSuchFieldException e) {
            }
        }
    }
}
