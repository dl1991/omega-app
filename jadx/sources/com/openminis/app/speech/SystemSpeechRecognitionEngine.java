package com.openminis.app.speech;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.provider.voice.VoiceProvider;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SystemSpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004*\u0001r\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u001e\u001a\u00020\u001f2\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u001f0!J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010>\u001a\u00020\u001fH\u0002J\b\u0010?\u001a\u00020\u001fH\u0002J\u0010\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\u001fH\u0002J\b\u0010C\u001a\u00020\u001fH\u0002J\b\u0010D\u001a\u00020\u001fH\u0002J\b\u0010E\u001a\u00020\u001fH\u0002J\u000e\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\rJ\u0018\u0010H\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\rH\u0002J\b\u0010L\u001a\u00020\u001fH\u0016J\b\u0010U\u001a\u00020\u001fH\u0002J\u0018\u0010X\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020RH\u0002J\b\u0010[\u001a\u00020RH\u0002J\b\u0010\\\u001a\u00020OH\u0002J\b\u0010]\u001a\u00020\u001fH\u0002J\u0010\u0010^\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020`H\u0002J\b\u0010a\u001a\u00020\u001fH\u0002J \u0010b\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020O2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J \u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020O2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\rH\u0002J\b\u0010f\u001a\u00020\u001fH\u0016J\b\u0010g\u001a\u00020\u001fH\u0016J\b\u0010h\u001a\u00020\u001fH\u0016J\b\u0010i\u001a\u00020\u001fH\u0002J\u0010\u0010o\u001a\u00020p2\u0006\u0010'\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001dR\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u00060<j\u0002`=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010M\u001a\u0012\u0012\u0004\u0012\u00020O0Nj\b\u0012\u0004\u0012\u00020O`PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010j\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010k\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u000f\"\u0004\bm\u0010nR\u0010\u0010q\u001a\u00020rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010s¨\u0006u"}, d2 = {"Lcom/openminis/app/speech/SystemSpeechRecognitionEngine;", "Lcom/openminis/app/speech/SpeechRecognitionEngine;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "id", "", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "supportsPartialResults", "", "getSupportsPartialResults", "()Z", "degraded", "cachedSupportedLocales", "", "Ljava/util/Locale;", "recognizer", "Landroid/speech/SpeechRecognizer;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "mainHandler", "Landroid/os/Handler;", "isAvailable", "supportedLocales", "getSupportedLocales", "()Ljava/util/List;", "fetchSupportedLocales", "", "onResult", "Lkotlin/Function1;", "fallbackLocales", "getFallbackLocales", "fallbackLocales$delegate", "Lkotlin/Lazy;", RootControl.KEY_START, "locale", "vad", "Lcom/openminis/app/speech/VoiceActivityDetector;", "speechStartedAt", "", "heardSpeech", "sessionCommitted", "stopRequested", "heldSpokenSeconds", "", "holdFlushRunnable", "Ljava/lang/Runnable;", "audioPipeWrite", "Landroid/os/ParcelFileDescriptor;", "audioPipeStream", "Ljava/io/OutputStream;", "audioPipeRead", "feedingAudio", "continuousSession", "continuousLocale", "segmentTranscript", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "startEndpointingVad", "finaliseSession", "joinedTranscript", "lastSegment", "restartRecogniserForNextSegment", "endContinuousSession", "closeAudioPipe", "stopVad", "setBackgrounded", "backgrounded", "startInternal", "allowOnDeviceRetry", "usingOnDevice", "pendingLocale", "stop", "sessionPcm", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "sessionPcmBytes", "", "sessionPcmLock", "", "resetSessionPcm", "replayPcm", "watchdogRunnable", "retainPcm", "bytes", "len", "retainedPcmSize", "retainedPcm", "handBackAudio", "armWatchdog", "audioSeconds", "", "cancelWatchdog", "transcribeRetained", "wav", "startReplay", "pcm", "cancel", "markDegraded", "clearDegraded", "tearDown", "bufferedPartial", "preferOffline", "getPreferOffline", "setPreferOffline", "(Z)V", "buildIntent", "Landroid/content/Intent;", "callbacks", "com/openminis/app/speech/SystemSpeechRecognitionEngine$callbacks$1", "Lcom/openminis/app/speech/SystemSpeechRecognitionEngine$callbacks$1;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSpeechRecognitionEngine implements SpeechRecognitionEngine {
    private static final long HOLD_FLUSH_MS = 5000;
    private static final int MAX_RETAINED_PCM_BYTES = 28800000;
    private static final float MIN_SEGMENT_SECONDS = 2.0f;
    private static final int PLATFORM_SILENCE_GUARD_MS = 15000;
    private static final int REPLAY_CHUNK_BYTES = 8192;
    private static final String TAG = "SystemSTT";
    private static final float TOO_SHORT_FLOOR_SECONDS = 0.3f;
    private final Context appContext;
    private volatile ParcelFileDescriptor audioPipeRead;
    private volatile OutputStream audioPipeStream;
    private volatile ParcelFileDescriptor audioPipeWrite;
    private volatile String bufferedPartial;
    private volatile List<Locale> cachedSupportedLocales;
    private final SystemSpeechRecognitionEngine$callbacks$1 callbacks;
    private volatile Locale continuousLocale;
    private volatile boolean continuousSession;
    private volatile boolean degraded;
    private final String displayName;

    /* JADX INFO: renamed from: fallbackLocales$delegate, reason: from kotlin metadata */
    private final Lazy fallbackLocales;
    private volatile boolean feedingAudio;
    private volatile boolean heardSpeech;
    private float heldSpokenSeconds;
    private Runnable holdFlushRunnable;
    private final String id;
    private SpeechRecognitionEngine.Listener listener;
    private final Handler mainHandler;
    private volatile Locale pendingLocale;
    private volatile boolean preferOffline;
    private SpeechRecognizer recognizer;
    private volatile byte[] replayPcm;
    private final StringBuilder segmentTranscript;
    private volatile boolean sessionCommitted;
    private final ArrayList<byte[]> sessionPcm;
    private int sessionPcmBytes;
    private final Object sessionPcmLock;
    private volatile long speechStartedAt;
    private volatile boolean stopRequested;
    private final boolean supportsPartialResults;
    private volatile boolean usingOnDevice;
    private volatile VoiceActivityDetector vad;
    private Runnable watchdogRunnable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Type inference failed for: r0v10, types: [com.openminis.app.speech.SystemSpeechRecognitionEngine$callbacks$1] */
    public SystemSpeechRecognitionEngine(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.id = "system";
        this.displayName = "System recognizer";
        this.supportsPartialResults = true;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.fallbackLocales = LazyKt.lazy(new Function0() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SystemSpeechRecognitionEngine.fallbackLocales_delegate$lambda$4();
            }
        });
        this.segmentTranscript = new StringBuilder();
        this.sessionPcm = new ArrayList<>();
        this.sessionPcmLock = new Object();
        this.callbacks = new RecognitionListener() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$callbacks$1
            @Override // android.speech.RecognitionListener
            public void onReadyForSpeech(Bundle params) {
                SpeechRecognitionEngine.Listener listener = this.this$0.listener;
                if (listener != null) {
                    listener.onReadyForSpeech();
                }
            }

            @Override // android.speech.RecognitionListener
            public void onBeginningOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public void onBufferReceived(byte[] buffer) {
            }

            @Override // android.speech.RecognitionListener
            public void onEndOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public void onEvent(int eventType, Bundle params) {
            }

            @Override // android.speech.RecognitionListener
            public void onRmsChanged(float rms) {
                SpeechRecognitionEngine.Listener listener = this.this$0.listener;
                if (listener != null) {
                    listener.onRmsDb(rms);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onPartialResults(Bundle partialResults) {
                ArrayList<String> stringArrayList;
                String text = (partialResults == null || (stringArrayList = partialResults.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                if (text == null) {
                    text = "";
                }
                if (text.length() == 0) {
                    return;
                }
                String prev = this.this$0.bufferedPartial;
                if (prev != null && prev.length() > text.length() * 2 && !StringsKt.startsWith$default(prev, text, false, 2, (Object) null)) {
                    Log.i("SystemSTT", "[partial] reset detected (" + prev.length() + "→" + text.length() + ") — folding previous into transcript");
                    if (this.this$0.segmentTranscript.length() > 0) {
                        this.this$0.segmentTranscript.append(' ');
                    }
                    this.this$0.segmentTranscript.append(prev);
                }
                this.this$0.bufferedPartial = text;
            }

            @Override // android.speech.RecognitionListener
            public void onResults(Bundle results) {
                ArrayList<String> stringArrayList;
                String text = (results == null || (stringArrayList = results.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                if (text == null) {
                    text = "";
                }
                String str = text;
                SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this.this$0;
                if (str.length() == 0) {
                    String str2 = systemSpeechRecognitionEngine.bufferedPartial;
                    str = str2 != null ? str2 : "";
                }
                String committed = str;
                int length = text.length();
                String str3 = this.this$0.bufferedPartial;
                Log.i("SystemSTT", "onResults finalLen=" + length + " bufferedLen=" + (str3 != null ? str3.length() : 0) + " committedLen=" + committed.length() + " hasListener=" + (this.this$0.listener != null));
                this.this$0.bufferedPartial = null;
                if (!this.this$0.continuousSession) {
                    commitFinal(this.this$0.joinedTranscript(committed));
                    return;
                }
                if (committed.length() > 0) {
                    if (this.this$0.segmentTranscript.length() > 0) {
                        this.this$0.segmentTranscript.append(' ');
                    }
                    this.this$0.segmentTranscript.append(committed);
                }
                Log.i("SystemSTT", "[continuous] segment done (+" + committed.length() + "), restarting recogniser");
                this.this$0.restartRecogniserForNextSegment();
            }

            @Override // android.speech.RecognitionListener
            public void onSegmentResults(Bundle segmentResults) {
                Intrinsics.checkNotNullParameter(segmentResults, "segmentResults");
                ArrayList<String> stringArrayList = segmentResults.getStringArrayList("results_recognition");
                String text = stringArrayList != null ? (String) CollectionsKt.firstOrNull((List) stringArrayList) : null;
                if (text == null) {
                    text = "";
                }
                Log.i("SystemSTT", "[segmented] segment result len=" + text.length());
                if (text.length() > 0) {
                    if (this.this$0.segmentTranscript.length() > 0) {
                        this.this$0.segmentTranscript.append(' ');
                    }
                    this.this$0.segmentTranscript.append(text);
                    this.this$0.bufferedPartial = null;
                }
            }

            @Override // android.speech.RecognitionListener
            public void onEndOfSegmentedSession() {
                String tail = this.this$0.bufferedPartial;
                if (tail == null) {
                    tail = "";
                }
                this.this$0.bufferedPartial = null;
                Log.i("SystemSTT", "[segmented] session end segLen=" + this.this$0.segmentTranscript.length() + " tailLen=" + tail.length());
                this.this$0.continuousSession = false;
                this.this$0.continuousLocale = null;
                commitFinal(this.this$0.joinedTranscript(tail));
            }

            private final void commitFinal(String text) {
                if (!this.this$0.sessionCommitted) {
                    this.this$0.sessionCommitted = true;
                    if (!StringsKt.isBlank(text) || !this.this$0.heardSpeech) {
                        SpeechRecognitionEngine.Listener listener = this.this$0.listener;
                        if (listener != null) {
                            listener.onFinal(text);
                        }
                        this.this$0.tearDown();
                        return;
                    }
                    Log.w("SystemSTT", "[commit] speech heard but zero text — surfacing TRANSCRIPTION_FAILED");
                    this.this$0.handBackAudio();
                    SpeechRecognitionEngine.Listener listener2 = this.this$0.listener;
                    if (listener2 != null) {
                        listener2.onError(RecognitionError.TRANSCRIPTION_FAILED, "Speech detected but nothing was transcribed. If this keeps happening, install the offline language pack in system voice-input settings, or switch to a provider recognizer.");
                    }
                    this.this$0.tearDown();
                    return;
                }
                Log.i("SystemSTT", "[commit] duplicate terminal callback ignored (len=" + text.length() + ")");
            }

            /* JADX WARN: Code duplicated, block: B:25:0x006c  */
            @Override // android.speech.RecognitionListener
            public void onError(int errorCode) {
                boolean beforeAnything;
                RecognitionError effErr;
                String effMsg;
                RecognitionError it = SystemSpeechRecognitionEngine.INSTANCE.mapError(errorCode);
                SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this.this$0;
                if (it == RecognitionError.AUDIO_ERROR) {
                    it = MicInUse.captureFailure$default(MicInUse.INSTANCE, systemSpeechRecognitionEngine.appContext, null, 2, null);
                }
                String msg = SystemSpeechRecognitionEngine.INSTANCE.errorMessage(errorCode);
                Locale retryLocale = this.this$0.pendingLocale;
                if (this.this$0.sessionCommitted || this.this$0.stopRequested || this.this$0.heardSpeech) {
                    beforeAnything = false;
                } else {
                    if (this.this$0.segmentTranscript.length() == 0) {
                        String str = this.this$0.bufferedPartial;
                        if (str == null || str.length() == 0) {
                            beforeAnything = true;
                        } else {
                            beforeAnything = false;
                        }
                    } else {
                        beforeAnything = false;
                    }
                }
                boolean mayFallBack = RecognizerErrorCodes.INSTANCE.isLanguageError(errorCode) || this.this$0.replayPcm != null || beforeAnything;
                if (RecognizerFallback.INSTANCE.shouldSwitch(errorCode) && mayFallBack && this.this$0.usingOnDevice && retryLocale != null) {
                    Log.i("SystemSTT", "on-device recognizer failed (" + RecognizerErrorCodes.INSTANCE.name(errorCode) + ") — retrying via the default recognizer");
                    this.this$0.usingOnDevice = false;
                    byte[] replay = this.this$0.replayPcm;
                    this.this$0.tearDown();
                    if (replay != null) {
                        this.this$0.startReplay(replay, retryLocale, false);
                        return;
                    } else {
                        this.this$0.startInternal(retryLocale, false);
                        return;
                    }
                }
                if (it == RecognitionError.OEM_NO_SERVICE || it == RecognitionError.PERMISSION_DENIED || it == RecognitionError.AUDIO_ERROR) {
                    this.this$0.markDegraded();
                }
                if (this.this$0.continuousSession && it == RecognitionError.NO_MATCH) {
                    Log.i("SystemSTT", "[continuous] pause (error " + errorCode + ") — restarting recogniser");
                    this.this$0.restartRecogniserForNextSegment();
                    return;
                }
                Log.w("SystemSTT", "recognizer error " + errorCode + " (" + msg + ")");
                if (!this.this$0.sessionCommitted) {
                    this.this$0.sessionCommitted = true;
                    this.this$0.continuousSession = false;
                    this.this$0.continuousLocale = null;
                    SystemSpeechRecognitionEngine systemSpeechRecognitionEngine2 = this.this$0;
                    String str2 = this.this$0.bufferedPartial;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String salvaged = systemSpeechRecognitionEngine2.joinedTranscript(str2);
                    this.this$0.segmentTranscript.setLength(0);
                    if (salvaged.length() > 0) {
                        Log.i("SystemSTT", "[continuous] salvaging " + salvaged.length() + " chars from error " + errorCode);
                        this.this$0.bufferedPartial = null;
                        SpeechRecognitionEngine.Listener listener = this.this$0.listener;
                        if (listener != null) {
                            listener.onFinal(salvaged);
                        }
                        this.this$0.tearDown();
                        return;
                    }
                    if (it == RecognitionError.NO_MATCH && this.this$0.heardSpeech) {
                        Log.w("SystemSTT", "[error] NO_MATCH but VAD heard speech — surfacing TRANSCRIPTION_FAILED");
                        effErr = RecognitionError.TRANSCRIPTION_FAILED;
                    } else {
                        effErr = it;
                    }
                    if (effErr == RecognitionError.TRANSCRIPTION_FAILED) {
                        effMsg = "Speech detected but nothing was transcribed. If this keeps happening, install the offline language pack in system voice-input settings, or switch to a provider recognizer.";
                    } else {
                        effMsg = msg;
                    }
                    if (effErr != RecognitionError.NO_MATCH) {
                        this.this$0.handBackAudio();
                    }
                    SpeechRecognitionEngine.Listener listener2 = this.this$0.listener;
                    if (listener2 != null) {
                        listener2.onError(effErr, effMsg);
                    }
                    this.this$0.tearDown();
                    return;
                }
                Log.i("SystemSTT", "[error] post-commit error " + errorCode + " ignored");
                this.this$0.tearDown();
            }
        };
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public String getId() {
        return this.id;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public boolean getSupportsPartialResults() {
        return this.supportsPartialResults;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public boolean isAvailable() {
        boolean systemSaysYes;
        List<ResolveInfo> listEmptyList;
        if (this.degraded) {
            return false;
        }
        try {
            systemSaysYes = SpeechRecognizer.isRecognitionAvailable(this.appContext);
        } catch (Throwable th) {
            systemSaysYes = false;
        }
        if (!systemSaysYes) {
            return false;
        }
        Intent intent = new Intent("android.speech.RecognitionService");
        try {
            listEmptyList = this.appContext.getPackageManager().queryIntentServices(intent, 0);
            Intrinsics.checkNotNull(listEmptyList);
        } catch (Throwable th2) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return !listEmptyList.isEmpty();
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public List<Locale> getSupportedLocales() {
        List<Locale> list = this.cachedSupportedLocales;
        return list == null ? getFallbackLocales() : list;
    }

    public final void fetchSupportedLocales(final Function1<? super List<Locale>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        List<Locale> list = this.cachedSupportedLocales;
        if (list != null) {
            onResult.invoke(list);
            return;
        }
        final AtomicBoolean fired = new AtomicBoolean(false);
        try {
            this.appContext.sendOrderedBroadcast(new Intent("android.speech.action.GET_LANGUAGE_DETAILS"), null, new BroadcastReceiver() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$fetchSupportedLocales$receiver$1
                /* JADX WARN: Code duplicated, block: B:31:0x0096  */
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Object objM13175constructorimpl;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    Bundle resultExtras = getResultExtras(true);
                    List stringArrayList = resultExtras != null ? resultExtras.getStringArrayList("android.speech.extra.SUPPORTED_LANGUAGES") : null;
                    if (stringArrayList == null) {
                        stringArrayList = CollectionsKt.emptyList();
                    }
                    List tags = stringArrayList;
                    List $this$mapNotNull$iv = tags;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        String tag = (String) element$iv$iv$iv;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            SystemSpeechRecognitionEngine$fetchSupportedLocales$receiver$1 systemSpeechRecognitionEngine$fetchSupportedLocales$receiver$1 = this;
                            objM13175constructorimpl = Result.m13175constructorimpl(Locale.forLanguageTag(tag));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        Locale it = (Locale) objM13175constructorimpl;
                        if (it == null) {
                            it = null;
                        } else {
                            String language = it.getLanguage();
                            if (language == null || language.length() == 0) {
                                it = null;
                            }
                        }
                        if (it != null) {
                            destination$iv$iv.add(it);
                        }
                    }
                    List locales = CollectionsKt.distinct((List) destination$iv$iv);
                    if (locales.isEmpty()) {
                        SystemSpeechRecognitionEngine.fetchSupportedLocales$deliver(fired, this.this$0, onResult, this.this$0.getFallbackLocales());
                    } else {
                        SystemSpeechRecognitionEngine.fetchSupportedLocales$deliver(fired, this.this$0, onResult, locales);
                    }
                }
            }, this.mainHandler, 0, null, null);
            this.mainHandler.postDelayed(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    SystemSpeechRecognitionEngine.fetchSupportedLocales$lambda$1(this.f$0, fired, onResult);
                }
            }, 2500L);
        } catch (Throwable e) {
            Log.w(TAG, "ACTION_GET_LANGUAGE_DETAILS failed: " + e.getMessage());
            fetchSupportedLocales$deliver(fired, this, onResult, getFallbackLocales());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchSupportedLocales$deliver(AtomicBoolean fired, SystemSpeechRecognitionEngine this$0, Function1<? super List<Locale>, Unit> function1, List<Locale> list) {
        if (fired.compareAndSet(false, true)) {
            this$0.cachedSupportedLocales = list;
            function1.invoke(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchSupportedLocales$lambda$1(SystemSpeechRecognitionEngine this$0, AtomicBoolean $fired, Function1 $onResult) {
        fetchSupportedLocales$deliver($fired, this$0, $onResult, this$0.getFallbackLocales());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Locale> getFallbackLocales() {
        return (List) this.fallbackLocales.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List fallbackLocales_delegate$lambda$4() {
        RecognizerLocales recognizerLocales = RecognizerLocales.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        List listListOf = CollectionsKt.listOf(Locale.forLanguageTag(recognizerLocales.recognizerTag(locale)));
        Iterable $this$map$iv = RecognizerLocales.INSTANCE.getBUILTIN_TAGS();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(Locale.forLanguageTag(it));
        }
        Iterable $this$distinctBy$iv = CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            Locale it2 = (Locale) e$iv;
            if (set$iv.add(it2.toLanguageTag())) {
                list$iv.add(e$iv);
            }
        }
        return list$iv;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void start(Locale locale, SpeechRecognitionEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.bufferedPartial = null;
        this.heardSpeech = false;
        this.sessionCommitted = false;
        this.stopRequested = false;
        this.heldSpokenSeconds = 0.0f;
        Runnable it = this.holdFlushRunnable;
        if (it != null) {
            this.mainHandler.removeCallbacks(it);
        }
        this.holdFlushRunnable = null;
        cancelWatchdog();
        resetSessionPcm();
        this.replayPcm = null;
        if (ContextCompat.checkSelfPermission(this.appContext, "android.permission.RECORD_AUDIO") == 0) {
            this.segmentTranscript.setLength(0);
            startEndpointingVad();
            this.continuousSession = this.feedingAudio;
            this.continuousLocale = this.feedingAudio ? locale : null;
            startInternal(locale, true);
            return;
        }
        listener.onError(RecognitionError.PERMISSION_DENIED, "RECORD_AUDIO not granted");
    }

    private final void startEndpointingVad() {
        if (Build.VERSION.SDK_INT < 33) {
            Log.i(TAG, "[vad] API " + Build.VERSION.SDK_INT + " < 33 — platform endpointing");
            return;
        }
        try {
            ParcelFileDescriptor[] pipe = ParcelFileDescriptor.createPipe();
            this.audioPipeRead = pipe[0];
            this.audioPipeWrite = pipe[1];
            this.audioPipeStream = new ParcelFileDescriptor.AutoCloseOutputStream(pipe[1]);
            VoiceActivityDetector det = new VoiceActivityDetector(this.appContext, new SystemSpeechRecognitionEngine$startEndpointingVad$det$1(this));
            det.setRawAudioSink(new Function2() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SystemSpeechRecognitionEngine.startEndpointingVad$lambda$6(this.f$0, (byte[]) obj, ((Integer) obj2).intValue());
                }
            });
            String err = det.start();
            if (err == null) {
                this.vad = det;
                this.feedingAudio = true;
                Log.i(TAG, "[vad] capture started, feeding recogniser via EXTRA_AUDIO_SOURCE");
            } else {
                Log.w(TAG, "[vad] could not start, platform endpointing applies: " + err);
                closeAudioPipe();
            }
        } catch (Throwable t) {
            Log.w(TAG, "[vad] pipe creation failed, platform endpointing: " + t.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startEndpointingVad$lambda$6(SystemSpeechRecognitionEngine this$0, byte[] bytes, int len) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this$0.retainPcm(bytes, len);
        OutputStream out = this$0.audioPipeStream;
        if (out != null) {
            try {
                out.write(bytes, 0, len);
            } catch (Throwable t) {
                Log.i(TAG, "[vad] audio pipe closed by reader: " + t.getClass().getSimpleName());
                this$0.audioPipeStream = null;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finaliseSession() {
        stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String joinedTranscript(String lastSegment) {
        if (this.segmentTranscript.length() == 0) {
            return lastSegment;
        }
        if (!(lastSegment.length() == 0)) {
            return ((Object) this.segmentTranscript) + StringUtils.SPACE + lastSegment;
        }
        String string = this.segmentTranscript.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartRecogniserForNextSegment() {
        Locale locale = this.continuousLocale;
        if (locale == null) {
            SystemSpeechRecognitionEngine $this$restartRecogniserForNextSegment_u24lambda_u247 = this;
            Log.w(TAG, "[continuous] no locale to restart with — ending dictation");
            $this$restartRecogniserForNextSegment_u24lambda_u247.endContinuousSession();
            return;
        }
        try {
            SpeechRecognizer speechRecognizer = this.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
        } catch (Throwable th) {
        }
        this.recognizer = null;
        closeAudioPipe();
        try {
            ParcelFileDescriptor[] pipe = ParcelFileDescriptor.createPipe();
            this.audioPipeRead = pipe[0];
            this.audioPipeWrite = pipe[1];
            this.audioPipeStream = new ParcelFileDescriptor.AutoCloseOutputStream(pipe[1]);
            this.feedingAudio = true;
            startInternal(locale, false);
        } catch (Throwable t) {
            Log.w(TAG, "[continuous] could not re-open pipe — ending dictation: " + t.getMessage());
            endContinuousSession();
        }
    }

    private final void endContinuousSession() {
        this.continuousSession = false;
        this.continuousLocale = null;
        String str = this.bufferedPartial;
        if (str == null) {
            str = "";
        }
        String all = joinedTranscript(str);
        this.segmentTranscript.setLength(0);
        this.bufferedPartial = null;
        if (all.length() > 0) {
            SpeechRecognitionEngine.Listener listener = this.listener;
            if (listener != null) {
                listener.onFinal(all);
            }
        } else {
            SpeechRecognitionEngine.Listener listener2 = this.listener;
            if (listener2 != null) {
                listener2.onFinal("");
            }
        }
        tearDown();
    }

    private final void closeAudioPipe() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        OutputStream it = this.audioPipeStream;
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this;
                it.close();
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl2);
        }
        this.audioPipeStream = null;
        this.audioPipeWrite = null;
        ParcelFileDescriptor it2 = this.audioPipeRead;
        if (it2 != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                SystemSpeechRecognitionEngine systemSpeechRecognitionEngine2 = this;
                it2.close();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.audioPipeRead = null;
        this.feedingAudio = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopVad() {
        Object objM13175constructorimpl;
        VoiceActivityDetector it = this.vad;
        if (it != null) {
            it.setRawAudioSink(null);
            try {
                Result.Companion companion = Result.INSTANCE;
                SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this;
                it.stop();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.vad = null;
        this.speechStartedAt = 0L;
    }

    public final void setBackgrounded(boolean backgrounded) {
        VoiceActivityDetector voiceActivityDetector = this.vad;
        if (voiceActivityDetector != null) {
            voiceActivityDetector.setBackgrounded(backgrounded);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInternal(final Locale locale, final boolean allowOnDeviceRetry) {
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine.startInternal$lambda$14(this.f$0, allowOnDeviceRetry, locale);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInternal$lambda$14(SystemSpeechRecognitionEngine this$0, boolean $allowOnDeviceRetry, Locale $locale) {
        SpeechRecognizer r;
        try {
            boolean wantOnDevice = this$0.preferOffline && Build.VERSION.SDK_INT >= 31 && $allowOnDeviceRetry;
            if (wantOnDevice) {
                try {
                    r = SpeechRecognizer.createOnDeviceSpeechRecognizer(this$0.appContext);
                } catch (Throwable th) {
                    r = SpeechRecognizer.createSpeechRecognizer(this$0.appContext);
                }
            } else {
                r = SpeechRecognizer.createSpeechRecognizer(this$0.appContext);
            }
            this$0.usingOnDevice = wantOnDevice;
            this$0.pendingLocale = $locale;
            this$0.recognizer = r;
            r.setRecognitionListener(this$0.callbacks);
            r.startListening(this$0.buildIntent($locale));
        } catch (Throwable e) {
            Log.w(TAG, "startListening threw: " + e.getMessage());
            SpeechRecognitionEngine.Listener listener = this$0.listener;
            if (listener != null) {
                listener.onError(RecognitionError.UNKNOWN, e.getMessage());
            }
            this$0.markDegraded();
            this$0.tearDown();
        }
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void stop() {
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine.stop$lambda$15(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$15(SystemSpeechRecognitionEngine this$0) {
        this$0.continuousSession = false;
        this$0.continuousLocale = null;
        this$0.stopRequested = true;
        this$0.stopVad();
        this$0.closeAudioPipe();
        try {
            SpeechRecognizer speechRecognizer = this$0.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.stopListening();
            }
        } catch (Throwable e) {
            Log.w(TAG, "stopListening: " + e.getMessage());
        }
        if (this$0.recognizer != null && !this$0.sessionCommitted) {
            this$0.armWatchdog(VoiceAsrWatchdog.INSTANCE.pcmSeconds(this$0.retainedPcmSize(), VoiceActivityDetector.SAMPLE_RATE));
        }
    }

    private final void resetSessionPcm() {
        synchronized (this.sessionPcmLock) {
            this.sessionPcm.clear();
            this.sessionPcmBytes = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void retainPcm(byte[] bytes, int len) {
        if (len <= 0) {
            return;
        }
        synchronized (this.sessionPcmLock) {
            if (this.sessionPcmBytes + len > MAX_RETAINED_PCM_BYTES) {
                return;
            }
            ArrayList<byte[]> arrayList = this.sessionPcm;
            byte[] bArrCopyOf = Arrays.copyOf(bytes, len);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            arrayList.add(bArrCopyOf);
            this.sessionPcmBytes += len;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final int retainedPcmSize() {
        int i;
        synchronized (this.sessionPcmLock) {
            i = this.sessionPcmBytes;
        }
        return i;
    }

    private final byte[] retainedPcm() {
        byte[] out;
        synchronized (this.sessionPcmLock) {
            out = new byte[this.sessionPcmBytes];
            int pos = 0;
            Iterator<byte[]> it = this.sessionPcm.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                byte[] c = it.next();
                System.arraycopy(c, 0, out, pos, c.length);
                pos += c.length;
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handBackAudio() {
        SpeechRecognitionEngine.Listener listener;
        byte[] pcm = retainedPcm();
        if (!(pcm.length == 0) && (listener = this.listener) != null) {
            listener.onRetainedAudio(VoiceProvider.INSTANCE.wrapPcm16InWav(pcm, VoiceActivityDetector.SAMPLE_RATE));
        }
    }

    private final void armWatchdog(double audioSeconds) {
        cancelWatchdog();
        final double seconds = VoiceAsrWatchdog.INSTANCE.seconds(audioSeconds);
        Runnable r = new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine.armWatchdog$lambda$20(this.f$0, seconds);
            }
        };
        this.watchdogRunnable = r;
        this.mainHandler.postDelayed(r, (long) (((double) 1000) * seconds));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void armWatchdog$lambda$20(SystemSpeechRecognitionEngine this$0, double $seconds) {
        this$0.watchdogRunnable = null;
        if (this$0.sessionCommitted || this$0.listener == null) {
            return;
        }
        this$0.sessionCommitted = true;
        String str = this$0.bufferedPartial;
        if (str == null) {
            str = "";
        }
        String salvage = this$0.joinedTranscript(str);
        try {
            SpeechRecognizer speechRecognizer = this$0.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
            }
        } catch (Throwable th) {
        }
        if (salvage.length() > 0) {
            Log.i(TAG, "[watchdog] fired after " + ((int) $seconds) + "s — committing " + salvage.length() + " salvaged chars");
            SpeechRecognitionEngine.Listener listener = this$0.listener;
            if (listener != null) {
                listener.onFinal(salvage);
            }
        } else {
            Log.w(TAG, "[watchdog] fired after " + ((int) $seconds) + "s with no text — reporting timeout");
            this$0.handBackAudio();
            SpeechRecognitionEngine.Listener listener2 = this$0.listener;
            if (listener2 != null) {
                listener2.onError(RecognitionError.TIMED_OUT, "Speech recognition timed out");
            }
        }
        this$0.tearDown();
    }

    private final void cancelWatchdog() {
        Runnable it = this.watchdogRunnable;
        if (it != null) {
            this.mainHandler.removeCallbacks(it);
        }
        this.watchdogRunnable = null;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void transcribeRetained(byte[] wav, final Locale locale, final SpeechRecognitionEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final byte[] pcm = wav.length > 44 ? ArraysKt.copyOfRange(wav, 44, wav.length) : new byte[0];
        if (Build.VERSION.SDK_INT >= 33) {
            if (!(pcm.length == 0)) {
                this.mainHandler.post(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        SystemSpeechRecognitionEngine.transcribeRetained$lambda$22(this.f$0, listener, pcm, locale);
                    }
                });
                return;
            }
        }
        listener.onRetainedAudio(wav);
        listener.onError(RecognitionError.UNKNOWN, "Re-transcribing saved audio needs Android 13 or later");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transcribeRetained$lambda$22(SystemSpeechRecognitionEngine this$0, SpeechRecognitionEngine.Listener $listener, byte[] $pcm, Locale $locale) {
        this$0.listener = $listener;
        this$0.bufferedPartial = null;
        this$0.heardSpeech = true;
        this$0.sessionCommitted = false;
        this$0.stopRequested = false;
        this$0.heldSpokenSeconds = 0.0f;
        this$0.segmentTranscript.setLength(0);
        this$0.continuousSession = false;
        this$0.continuousLocale = null;
        this$0.startReplay($pcm, $locale, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startReplay(final byte[] pcm, Locale locale, boolean allowOnDeviceRetry) {
        this.replayPcm = pcm;
        synchronized (this.sessionPcmLock) {
            this.sessionPcm.clear();
            this.sessionPcm.add(pcm);
            this.sessionPcmBytes = pcm.length;
            Unit unit = Unit.INSTANCE;
        }
        try {
            ParcelFileDescriptor[] pipe = ParcelFileDescriptor.createPipe();
            this.audioPipeRead = pipe[0];
            this.audioPipeWrite = pipe[1];
            final ParcelFileDescriptor.AutoCloseOutputStream out = new ParcelFileDescriptor.AutoCloseOutputStream(pipe[1]);
            this.audioPipeStream = out;
            this.feedingAudio = true;
            new Thread(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    SystemSpeechRecognitionEngine.startReplay$lambda$25(pcm, out, this);
                }
            }, "asr-replay").start();
            startInternal(locale, allowOnDeviceRetry);
            armWatchdog(VoiceAsrWatchdog.INSTANCE.pcmSeconds(pcm.length, VoiceActivityDetector.SAMPLE_RATE));
        } catch (Throwable t) {
            Log.w(TAG, "[replay] pipe creation failed: " + t.getMessage());
            this.sessionCommitted = true;
            handBackAudio();
            SpeechRecognitionEngine.Listener listener = this.listener;
            if (listener != null) {
                listener.onError(RecognitionError.UNKNOWN, t.getMessage());
            }
            tearDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReplay$lambda$25(byte[] $pcm, ParcelFileDescriptor.AutoCloseOutputStream $out, SystemSpeechRecognitionEngine this$0) {
        int pos = 0;
        while (pos < $pcm.length) {
            try {
                int n = Math.min(8192, $pcm.length - pos);
                $out.write($pcm, pos, n);
                pos += n;
            } catch (Throwable t) {
                try {
                    Log.i(TAG, "[replay] pipe closed early: " + t.getClass().getSimpleName());
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        $out.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        Object objCreateFailure = ResultKt.createFailure(th);
                    }
                } finally {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        $out.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            $out.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            th = th3;
            Result.Companion companion6 = Result.INSTANCE;
            Object objCreateFailure2 = ResultKt.createFailure(th);
        }
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void cancel() {
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine.cancel$lambda$26(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancel$lambda$26(SystemSpeechRecognitionEngine this$0) {
        try {
            SpeechRecognizer speechRecognizer = this$0.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
            }
        } catch (Throwable e) {
            Log.w(TAG, "cancel: " + e.getMessage());
        }
        this$0.tearDown();
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void markDegraded() {
        this.degraded = true;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void clearDegraded() {
        this.degraded = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tearDown() {
        try {
            SpeechRecognizer speechRecognizer = this.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
        } catch (Throwable th) {
        }
        this.recognizer = null;
        stopVad();
        closeAudioPipe();
        this.bufferedPartial = null;
        this.continuousSession = false;
        this.continuousLocale = null;
        this.segmentTranscript.setLength(0);
        Runnable it = this.holdFlushRunnable;
        if (it != null) {
            this.mainHandler.removeCallbacks(it);
        }
        this.holdFlushRunnable = null;
        this.heldSpokenSeconds = 0.0f;
        cancelWatchdog();
        resetSessionPcm();
        this.replayPcm = null;
    }

    public final boolean getPreferOffline() {
        return this.preferOffline;
    }

    public final void setPreferOffline(boolean z) {
        this.preferOffline = z;
    }

    private final Intent buildIntent(Locale locale) {
        Intent $this$buildIntent_u24lambda_u2429 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.LANGUAGE", RecognizerLocales.INSTANCE.recognizerTag(locale));
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        $this$buildIntent_u24lambda_u2429.putExtra("calling_package", this.appContext.getPackageName());
        if (this.preferOffline) {
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.PREFER_OFFLINE", true);
        }
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 15000);
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", 15000);
        $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 1500);
        ParcelFileDescriptor readEnd = this.audioPipeRead;
        if (readEnd != null) {
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.AUDIO_SOURCE", readEnd);
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.AUDIO_SOURCE_ENCODING", 2);
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.AUDIO_SOURCE_SAMPLING_RATE", VoiceActivityDetector.SAMPLE_RATE);
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.AUDIO_SOURCE_CHANNEL_COUNT", 1);
            $this$buildIntent_u24lambda_u2429.putExtra("android.speech.extra.SEGMENTED_SESSION", "android.speech.extra.AUDIO_SOURCE");
        }
        return $this$buildIntent_u24lambda_u2429;
    }

    /* JADX INFO: compiled from: SystemSpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/SystemSpeechRecognitionEngine$Companion;", "", "<init>", "()V", "TAG", "", "MIN_SEGMENT_SECONDS", "", "TOO_SHORT_FLOOR_SECONDS", "HOLD_FLUSH_MS", "", "PLATFORM_SILENCE_GUARD_MS", "", "MAX_RETAINED_PCM_BYTES", "REPLAY_CHUNK_BYTES", "mapError", "Lcom/openminis/app/speech/RecognitionError;", "code", "errorMessage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RecognitionError mapError(int code) {
            return RecognizerErrorCodes.INSTANCE.classify(code);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String errorMessage(int code) {
            return RecognizerErrorCodes.INSTANCE.describe(code);
        }
    }
}
