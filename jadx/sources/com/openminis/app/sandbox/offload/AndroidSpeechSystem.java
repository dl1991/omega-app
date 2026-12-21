package com.openminis.app.sandbox.offload;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.speech.RecognitionListener;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import androidx.core.content.ContextCompat;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.speech.RecognitionState;
import com.openminis.app.speech.RecognizerErrorCodes;
import com.openminis.app.speech.RecognizerLocales;
import com.openminis.app.speech.SpeechRecognitionManager;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeechSystem.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 P2\u00020\u0001:\u0003NOPB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0012\u00100\u001a\u0004\u0018\u0001012\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00172\u0006\u0010.\u001a\u00020/H\u0003J\b\u00105\u001a\u00020\u0017H\u0016J\b\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0016J\n\u0010<\u001a\u0004\u0018\u00010#H\u0016J\u0018\u0010=\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u00104\u001a\u00020\u0017H\u0002J&\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020/2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\u0010\u0010C\u001a\u00020D2\u0006\u0010.\u001a\u00020/H\u0016J\u0012\u0010E\u001a\u0004\u0018\u00010\u001d2\u0006\u0010F\u001a\u00020#H\u0016J!\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u00142\b\u0010J\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0002\u0010KJ\n\u0010L\u001a\u0004\u0018\u00010MH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR#\u0010$\u001a\n &*\u0004\u0018\u00010%0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b'\u0010(¨\u0006Q"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem;", "Lcom/openminis/app/sandbox/offload/SpeechSystem;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mainHandler", "Landroid/os/Handler;", "provider", "Lcom/openminis/app/sandbox/offload/SpeechProviderBridge;", "getProvider", "()Lcom/openminis/app/sandbox/offload/SpeechProviderBridge;", "provider$delegate", "Lkotlin/Lazy;", "voiceInputModels", "", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "recordMic", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "seconds", "", "isCancelled", "Lkotlin/Function0;", "", "callerAlive", "pid", "decodeAudioFile", "Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "file", "Ljava/io/File;", "providerTranscribe", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "wav", "", "language", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "environment", "Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "voiceDetails", "Lcom/openminis/app/sandbox/offload/SpeechCli$VoiceDetails;", "timeoutMs", "", "recognitionSupport", "Lcom/openminis/app/sandbox/offload/SpeechCli$Support;", "querySupport", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "onDevice", "hasMicPermission", "requestMicPermission", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "recognize", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "request", "Lcom/openminis/app/sandbox/offload/RecognizeRequest;", "micBusyReason", "session", "awaitOrCancel", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$Wait;", "latch", "Ljava/util/concurrent/CountDownLatch;", "millis", "probe", "Lorg/json/JSONObject;", "resolveSourcePath", "source", "recordLastError", "", "code", "recognizer", "(Ljava/lang/Integer;Ljava/lang/String;)V", "lastError", "Lcom/openminis/app/sandbox/offload/SpeechCli$LastError;", "SupportAnswer", "Wait", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSpeechSystem implements SpeechSystem {
    private static final String KEY_LAST_AT = "last_error_at";
    private static final String KEY_LAST_CODE = "last_error_code";
    private static final String KEY_LAST_RECOGNIZER = "last_error_recognizer";
    private static final String PREFS = "android_speech_cli";
    private static final String RECOGNITION_SERVICE_ACTION = "android.speech.RecognitionService";
    private static final long RESULT_GRACE_SEC = 8;
    private static final String TAG = "SpeechOffload";
    private static final String VOICE_RECOGNITION_SERVICE = "voice_recognition_service";
    private final Context context;
    private final Handler mainHandler;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    private final Lazy provider;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RecognitionState.values().length];
            try {
                iArr[RecognitionState.STARTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RecognitionState.RECORDING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Wait.values().length];
            try {
                iArr2[Wait.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[Wait.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Wait.TIME_UP.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public AndroidSpeechSystem(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.provider = LazyKt.lazy(new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda9
            public final Object invoke() {
                return AndroidSpeechSystem.provider_delegate$lambda$0(this.f$0);
            }
        });
        this.prefs = LazyKt.lazy(new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda10
            public final Object invoke() {
                return AndroidSpeechSystem.prefs_delegate$lambda$4(this.f$0);
            }
        });
    }

    private final SpeechProviderBridge getProvider() {
        return (SpeechProviderBridge) this.provider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechProviderBridge provider_delegate$lambda$0(AndroidSpeechSystem this$0) {
        return new SpeechProviderBridge(this$0.context);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public List<SpeechEngines.VoiceModel> voiceInputModels() {
        Object objEmptyList;
        try {
            Result.Companion companion = Result.Companion;
            AndroidSpeechSystem $this$voiceInputModels_u24lambda_u241 = this;
            objEmptyList = Result.constructor-impl($this$voiceInputModels_u24lambda_u241.getProvider().models());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(objEmptyList);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "voice input models: " + it.getMessage());
            objEmptyList = CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public CaptureOutcome recordMic(int seconds, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        return getProvider().record(seconds, isCancelled);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public boolean callerAlive(int pid) {
        Object obj;
        if (pid > 0) {
            CallerStatus callerStatus = CallerStatus.INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                AndroidSpeechSystem androidSpeechSystem = this;
                obj = Result.constructor-impl(FilesKt.readText$default(new File("/proc/" + pid + "/status"), (Charset) null, 1, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return callerStatus.alive((String) (Result.isFailure-impl(obj) ? null : obj));
        }
        return true;
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public DecodeOutcome decodeAudioFile(File file, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        return getProvider().decode(file, isCancelled);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public ProviderOutcome providerTranscribe(byte[] wav, String language) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        return getProvider().transcribe(wav, language);
    }

    private final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$4(AndroidSpeechSystem this$0) {
        return this$0.context.getSharedPreferences(PREFS, 0);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public SpeechCli.Environment environment() {
        Object objEmptyList;
        Object obj;
        Object obj2;
        Boolean onDevice;
        try {
            Result.Companion companion = Result.Companion;
            AndroidSpeechSystem $this$environment_u24lambda_u247 = this;
            Iterable iterableQueryIntentServices = $this$environment_u24lambda_u247.context.getPackageManager().queryIntentServices(new Intent(RECOGNITION_SERVICE_ACTION), 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentServices, "queryIntentServices(...)");
            Iterable $this$mapNotNull$iv = iterableQueryIntentServices;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                ResolveInfo info = (ResolveInfo) element$iv$iv$iv;
                ServiceInfo it = info.serviceInfo;
                String str = it != null ? it.packageName + "/" + it.name : null;
                if (str != null) {
                    destination$iv$iv.add(str);
                }
                $this$environment_u24lambda_u247 = $this$environment_u24lambda_u247;
            }
            objEmptyList = Result.constructor-impl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.exceptionOrNull-impl(objEmptyList);
        if (it2 != null) {
            AppLogger.INSTANCE.warning(TAG, "queryIntentServices failed: " + it2.getMessage());
            objEmptyList = CollectionsKt.emptyList();
        }
        List services = (List) objEmptyList;
        try {
            Result.Companion companion3 = Result.Companion;
            AndroidSpeechSystem $this$environment_u24lambda_u249 = this;
            obj = Result.constructor-impl(Settings.Secure.getString($this$environment_u24lambda_u249.context.getContentResolver(), VOICE_RECOGNITION_SERVICE));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String it3 = (String) obj;
        String def = (it3 == null || StringsKt.isBlank(it3)) ? null : it3;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Result.Companion companion5 = Result.Companion;
                AndroidSpeechSystem $this$environment_u24lambda_u2411 = this;
                obj2 = Result.constructor-impl(Boolean.valueOf(SpeechRecognizer.isOnDeviceRecognitionAvailable($this$environment_u24lambda_u2411.context)));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            onDevice = (Boolean) obj2;
        } else {
            onDevice = null;
        }
        RecognizerLocales recognizerLocales = RecognizerLocales.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return new SpeechCli.Environment(services, def, onDevice, recognizerLocales.recognizerTag(locale), hasMicPermission(), Build.VERSION.SDK_INT, lastError());
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public SpeechCli.VoiceDetails voiceDetails(long timeoutMs) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            AndroidSpeechSystem $this$voiceDetails_u24lambda_u2412 = this;
            obj = Result.constructor-impl(RecognizerIntent.getVoiceDetailsIntent($this$voiceDetails_u24lambda_u2412.context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Intent intent = (Intent) obj;
        if (intent == null) {
            return new SpeechCli.VoiceDetails(null, "no voice-search app exposes a language-details receiver (getVoiceDetailsIntent returned null)");
        }
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference tags = new AtomicReference(null);
        try {
            this.context.sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$voiceDetails$receiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context c, Intent i) {
                    AtomicReference<List<String>> atomicReference = tags;
                    Bundle resultExtras = getResultExtras(true);
                    atomicReference.set(resultExtras != null ? resultExtras.getStringArrayList("android.speech.extra.SUPPORTED_LANGUAGES") : null);
                    latch.countDown();
                }
            }, this.mainHandler, 0, null, null);
            if (!latch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
                ComponentName component = intent.getComponent();
                return new SpeechCli.VoiceDetails(null, (component != null ? component.flattenToShortString() : null) + " did not answer within " + timeoutMs + "ms");
            }
            List got = (List) tags.get();
            ComponentName component2 = intent.getComponent();
            String target = component2 != null ? component2.flattenToShortString() : null;
            if (got == null) {
                return new SpeechCli.VoiceDetails(null, target + " answered without a language list");
            }
            return got.isEmpty() ? new SpeechCli.VoiceDetails(CollectionsKt.emptyList(), target + " answered with an empty language list") : new SpeechCli.VoiceDetails(got, String.valueOf(target));
        } catch (Throwable e) {
            ComponentName component3 = intent.getComponent();
            return new SpeechCli.VoiceDetails(null, "broadcast to " + (component3 != null ? component3.flattenToShortString() : null) + " failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0142  */
    /* JADX WARN: Code duplicated, block: B:42:0x0166  */
    /* JADX WARN: Code duplicated, block: B:44:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0190 A[SYNTHETIC] */
    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public SpeechCli.Support recognitionSupport(long timeoutMs) throws NoWhenBranchMatchedException, InterruptedException {
        Object obj;
        SupportAnswer r;
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        LinkedHashSet online = new LinkedHashSet();
        LinkedHashSet installed = new LinkedHashSet();
        LinkedHashSet supported = new LinkedHashSet();
        List notes = new ArrayList();
        boolean z = false;
        boolean z2 = true;
        Iterator it = CollectionsKt.listOf(new Boolean[]{false, true}).iterator();
        boolean onDeviceAnswered = false;
        boolean onDeviceAnswered2 = false;
        while (regularAnswered) {
            boolean onDevice = ((Boolean) it.next()).booleanValue();
            String label = onDevice ? Recognizers.ON_DEVICE : Recognizers.REGULAR;
            if (onDevice) {
                try {
                    Result.Companion companion = Result.Companion;
                    AndroidSpeechSystem $this$recognitionSupport_u24lambda_u2413 = this;
                    obj = Result.constructor-impl(Boolean.valueOf(!SpeechRecognizer.isOnDeviceRecognitionAvailable($this$recognitionSupport_u24lambda_u2413.context) ? z2 : z));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (Result.isFailure-impl(obj)) {
                    obj = boolValueOf;
                }
                if (((Boolean) obj).booleanValue()) {
                    notes.add(label + ": not available");
                } else {
                    r = querySupport(onDevice, timeoutMs);
                    if (r instanceof SupportAnswer.Ok) {
                        CollectionsKt.addAll(online, ((SupportAnswer.Ok) r).getOnline());
                        CollectionsKt.addAll(installed, ((SupportAnswer.Ok) r).getInstalled());
                        CollectionsKt.addAll(supported, ((SupportAnswer.Ok) r).getSupported());
                        if (onDevice) {
                            onDeviceAnswered = true;
                        } else {
                            onDeviceAnswered2 = true;
                        }
                        notes.add(label + ": ok");
                        z = false;
                    } else if (r instanceof SupportAnswer.Error) {
                        notes.add(label + ": " + RecognizerErrorCodes.INSTANCE.name(((SupportAnswer.Error) r).getCode()));
                    } else if (Intrinsics.areEqual(r, SupportAnswer.Timeout.INSTANCE)) {
                        notes.add(label + ": no answer within " + timeoutMs + "ms");
                    } else {
                        if (r instanceof SupportAnswer.Threw) {
                            throw new NoWhenBranchMatchedException();
                        }
                        notes.add(label + ": " + ((SupportAnswer.Threw) r).getMessage());
                    }
                }
                z = false;
                z2 = true;
            } else {
                r = querySupport(onDevice, timeoutMs);
                if (r instanceof SupportAnswer.Ok) {
                    CollectionsKt.addAll(online, ((SupportAnswer.Ok) r).getOnline());
                    CollectionsKt.addAll(installed, ((SupportAnswer.Ok) r).getInstalled());
                    CollectionsKt.addAll(supported, ((SupportAnswer.Ok) r).getSupported());
                    if (onDevice) {
                        onDeviceAnswered = true;
                    } else {
                        onDeviceAnswered2 = true;
                    }
                    notes.add(label + ": ok");
                    z = false;
                } else {
                    if (r instanceof SupportAnswer.Error) {
                        notes.add(label + ": " + RecognizerErrorCodes.INSTANCE.name(((SupportAnswer.Error) r).getCode()));
                    } else if (Intrinsics.areEqual(r, SupportAnswer.Timeout.INSTANCE)) {
                        notes.add(label + ": no answer within " + timeoutMs + "ms");
                    } else {
                        if (r instanceof SupportAnswer.Threw) {
                            throw new NoWhenBranchMatchedException();
                        }
                        notes.add(label + ": " + ((SupportAnswer.Threw) r).getMessage());
                    }
                    z = false;
                    z2 = true;
                }
            }
        }
        return new SpeechCli.Support(CollectionsKt.toList(online), CollectionsKt.toList(installed), CollectionsKt.toList(supported), CollectionsKt.joinToString$default(notes, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), onDeviceAnswered2, onDeviceAnswered);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "", "<init>", "()V", "Ok", "Error", "Timeout", "Threw", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Error;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Ok;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Threw;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Timeout;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static abstract class SupportAnswer {
        public /* synthetic */ SupportAnswer(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SpeechSystem.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Ok;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "online", "", "", "installed", "supported", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getOnline", "()Ljava/util/List;", "getInstalled", "getSupported", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok extends SupportAnswer {
            public static final int $stable = 8;
            private final List<String> installed;
            private final List<String> online;
            private final List<String> supported;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(List<String> list, List<String> list2, List<String> list3) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "online");
                Intrinsics.checkNotNullParameter(list2, "installed");
                Intrinsics.checkNotNullParameter(list3, "supported");
                this.online = list;
                this.installed = list2;
                this.supported = list3;
            }

            public final List<String> getInstalled() {
                return this.installed;
            }

            public final List<String> getOnline() {
                return this.online;
            }

            public final List<String> getSupported() {
                return this.supported;
            }
        }

        private SupportAnswer() {
        }

        /* JADX INFO: compiled from: SpeechSystem.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Error;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "code", "", "<init>", "(I)V", "getCode", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Error extends SupportAnswer {
            public static final int $stable = 0;
            private final int code;

            public Error(int code) {
                super(null);
                this.code = code;
            }

            public final int getCode() {
                return this.code;
            }
        }

        /* JADX INFO: compiled from: SpeechSystem.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Timeout;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Timeout extends SupportAnswer {
            public static final int $stable = 0;
            public static final Timeout INSTANCE = new Timeout();

            private Timeout() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: SpeechSystem.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer$Threw;", "Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$SupportAnswer;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Threw extends SupportAnswer {
            public static final int $stable = 0;
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Threw(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    private final SupportAnswer querySupport(final boolean onDevice, long timeoutMs) throws InterruptedException {
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference answer = new AtomicReference(SupportAnswer.Timeout.INSTANCE);
        final AtomicReference recognizerRef = new AtomicReference(null);
        final Executor executor = new Executor() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda11
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                AndroidSpeechSystem.querySupport$lambda$14(this.f$0, runnable);
            }
        };
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidSpeechSystem.querySupport$lambda$15(onDevice, this, recognizerRef, executor, answer, latch);
            }
        });
        latch.await(timeoutMs, TimeUnit.MILLISECONDS);
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidSpeechSystem.querySupport$lambda$17(this.f$0, recognizerRef);
            }
        });
        Object obj = answer.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (SupportAnswer) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void querySupport$lambda$14(AndroidSpeechSystem this$0, Runnable it) {
        this$0.mainHandler.post(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void querySupport$lambda$15(boolean $onDevice, AndroidSpeechSystem this$0, AtomicReference $recognizerRef, Executor $executor, final AtomicReference $answer, final CountDownLatch $latch) {
        SpeechRecognizer r;
        try {
            if ($onDevice) {
                r = SpeechRecognizer.createOnDeviceSpeechRecognizer(this$0.context);
            } else {
                r = SpeechRecognizer.createSpeechRecognizer(this$0.context);
            }
            $recognizerRef.set(r);
            r.checkRecognitionSupport(new Intent("android.speech.action.RECOGNIZE_SPEECH"), $executor, new RecognitionSupportCallback() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$querySupport$1$1
                @Override // android.speech.RecognitionSupportCallback
                public void onSupportResult(RecognitionSupport recognitionSupport) {
                    Intrinsics.checkNotNullParameter(recognitionSupport, "recognitionSupport");
                    AtomicReference<AndroidSpeechSystem.SupportAnswer> atomicReference = $answer;
                    List<String> onlineLanguages = recognitionSupport.getOnlineLanguages();
                    Intrinsics.checkNotNullExpressionValue(onlineLanguages, "getOnlineLanguages(...)");
                    List<String> installedOnDeviceLanguages = recognitionSupport.getInstalledOnDeviceLanguages();
                    Intrinsics.checkNotNullExpressionValue(installedOnDeviceLanguages, "getInstalledOnDeviceLanguages(...)");
                    List<String> supportedOnDeviceLanguages = recognitionSupport.getSupportedOnDeviceLanguages();
                    Intrinsics.checkNotNullExpressionValue(supportedOnDeviceLanguages, "getSupportedOnDeviceLanguages(...)");
                    atomicReference.set(new AndroidSpeechSystem.SupportAnswer.Ok(onlineLanguages, installedOnDeviceLanguages, supportedOnDeviceLanguages));
                    $latch.countDown();
                }

                @Override // android.speech.RecognitionSupportCallback
                public void onError(int error) {
                    $answer.set(new AndroidSpeechSystem.SupportAnswer.Error(error));
                    $latch.countDown();
                }
            });
        } catch (Throwable e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            Intrinsics.checkNotNull(message);
            $answer.set(new SupportAnswer.Threw(message));
            $latch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void querySupport$lambda$17(AndroidSpeechSystem this$0, AtomicReference $recognizerRef) {
        try {
            Result.Companion companion = Result.Companion;
            Unit unit = null;
            SpeechRecognizer speechRecognizer = (SpeechRecognizer) $recognizerRef.getAndSet(null);
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public boolean hasMicPermission() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.RECORD_AUDIO") == 0;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1", f = "SpeechSystem.kt", i = {1}, l = {307, 309, 315}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSpeechSystem.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0047  */
        /* JADX WARN: Code duplicated, block: B:17:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0065  */
        /* JADX WARN: Code duplicated, block: B:21:0x0070  */
        /* JADX WARN: Code duplicated, block: B:22:0x007c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0081  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
        public final Object invokeSuspend(Object $result) {
            OffloadPermissionManager.AndroidPermissionResult r;
            Object objPollForPermissionGrant$default;
            OffloadPermissionManager.AndroidPermissionResult r2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(CollectionsKt.listOf("android.permission.RECORD_AUDIO"), (Continuation) this);
                    if (objRequestAndroidPermission == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRequestAndroidPermission;
                    r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                    if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                        OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                        final AndroidSpeechSystem androidSpeechSystem = AndroidSpeechSystem.this;
                        this.L$0 = r;
                        this.label = 2;
                        objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager, new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Boolean.valueOf(androidSpeechSystem.hasMicPermission());
                            }
                        }, 0L, 0L, (Continuation) this, 6, null);
                        if (objPollForPermissionGrant$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r;
                        $result = objPollForPermissionGrant$default;
                        if (((Boolean) $result).booleanValue()) {
                            AppLogger.INSTANCE.info(AndroidSpeechSystem.TAG, "Mic permission granted during post-DENY poll");
                            r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                        } else {
                            r = r2;
                        }
                    }
                    if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                        return r;
                    }
                    OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                    OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest("android.permission.RECORD_AUDIO", "Microphone permission needed", "Omega needs microphone permission to transcribe speech. Open Settings to allow it.", "android.settings.APPLICATION_DETAILS_SETTINGS", true, "Open Settings", null, 64, null);
                    final AndroidSpeechSystem androidSpeechSystem2 = AndroidSpeechSystem.this;
                    this.L$0 = null;
                    this.label = 3;
                    $result = offloadPermissionManager2.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Boolean.valueOf(androidSpeechSystem2.hasMicPermission());
                        }
                    }, (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (OffloadPermissionManager.AndroidPermissionResult) $result;
                case 1:
                    ResultKt.throwOnFailure($result);
                    r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                    if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                        OffloadPermissionManager offloadPermissionManager3 = OffloadPermissionManager.INSTANCE;
                        final AndroidSpeechSystem androidSpeechSystem3 = AndroidSpeechSystem.this;
                        this.L$0 = r;
                        this.label = 2;
                        objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(offloadPermissionManager3, new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Boolean.valueOf(androidSpeechSystem3.hasMicPermission());
                            }
                        }, 0L, 0L, (Continuation) this, 6, null);
                        if (objPollForPermissionGrant$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r;
                        $result = objPollForPermissionGrant$default;
                        if (((Boolean) $result).booleanValue()) {
                            AppLogger.INSTANCE.info(AndroidSpeechSystem.TAG, "Mic permission granted during post-DENY poll");
                            r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                        } else {
                            r = r2;
                        }
                    }
                    if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                        return r;
                    }
                    OffloadPermissionManager offloadPermissionManager4 = OffloadPermissionManager.INSTANCE;
                    OffloadPermissionManager.SettingsGateRequest settingsGateRequest2 = new OffloadPermissionManager.SettingsGateRequest("android.permission.RECORD_AUDIO", "Microphone permission needed", "Omega needs microphone permission to transcribe speech. Open Settings to allow it.", "android.settings.APPLICATION_DETAILS_SETTINGS", true, "Open Settings", null, 64, null);
                    final AndroidSpeechSystem androidSpeechSystem4 = AndroidSpeechSystem.this;
                    this.L$0 = null;
                    this.label = 3;
                    $result = offloadPermissionManager4.requestSettingsGate(settingsGateRequest2, new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Boolean.valueOf(androidSpeechSystem4.hasMicPermission());
                        }
                    }, (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (OffloadPermissionManager.AndroidPermissionResult) $result;
                case 2:
                    OffloadPermissionManager.AndroidPermissionResult r3 = (OffloadPermissionManager.AndroidPermissionResult) this.L$0;
                    ResultKt.throwOnFailure($result);
                    r2 = r3;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info(AndroidSpeechSystem.TAG, "Mic permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                    if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                        return r;
                    }
                    OffloadPermissionManager offloadPermissionManager5 = OffloadPermissionManager.INSTANCE;
                    OffloadPermissionManager.SettingsGateRequest settingsGateRequest3 = new OffloadPermissionManager.SettingsGateRequest("android.permission.RECORD_AUDIO", "Microphone permission needed", "Omega needs microphone permission to transcribe speech. Open Settings to allow it.", "android.settings.APPLICATION_DETAILS_SETTINGS", true, "Open Settings", null, 64, null);
                    final AndroidSpeechSystem androidSpeechSystem5 = AndroidSpeechSystem.this;
                    this.L$0 = null;
                    this.label = 3;
                    $result = offloadPermissionManager5.requestSettingsGate(settingsGateRequest3, new Function0() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$requestMicPermission$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Boolean.valueOf(androidSpeechSystem5.hasMicPermission());
                        }
                    }, (Continuation) this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (OffloadPermissionManager.AndroidPermissionResult) $result;
                case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                    ResultKt.throwOnFailure($result);
                    return (OffloadPermissionManager.AndroidPermissionResult) $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public OffloadPermissionManager.AndroidPermissionResult requestMicPermission() {
        return (OffloadPermissionManager.AndroidPermissionResult) BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(null), 1, (Object) null);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public RecognizeOutcome recognize(RecognizeRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return session(request, request.getOnDevice() && Build.VERSION.SDK_INT >= 31);
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public String micBusyReason() {
        RecognitionState state = (RecognitionState) SpeechRecognitionManager.INSTANCE.getState().getValue();
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
            case 2:
                return "The chat voice input is using the microphone (state: " + state + ").";
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final RecognizeOutcome session(final RecognizeRequest request, final boolean onDevice) throws NoWhenBranchMatchedException {
        final String label = onDevice ? Recognizers.ON_DEVICE : Recognizers.REGULAR;
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference outcome = new AtomicReference(null);
        final AtomicReference recognizerRef = new AtomicReference(null);
        final AtomicBoolean destroyed = new AtomicBoolean(false);
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AndroidSpeechSystem.session$lambda$20(onDevice, this, label, recognizerRef, outcome, latch, destroyed, request);
            }
        });
        switch (WhenMappings.$EnumSwitchMapping$1[awaitOrCancel(latch, request.getDurationSec() * ((long) 1000), request.isCancelled()).ordinal()]) {
            case 1:
                break;
            case 2:
                return session$cancelled(this, label, recognizerRef, outcome, latch, destroyed);
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidSpeechSystem.session$lambda$24(destroyed, this, recognizerRef);
                    }
                });
                switch (WhenMappings.$EnumSwitchMapping$1[awaitOrCancel(latch, 8000L, request.isCancelled()).ordinal()]) {
                    case 1:
                        break;
                    case 2:
                        return session$cancelled(this, label, recognizerRef, outcome, latch, destroyed);
                    case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                AndroidSpeechSystem.session$lambda$26(this.f$0, request, label, recognizerRef, outcome, latch, destroyed);
                            }
                        });
                        return new RecognizeOutcome.Timeout(request.getDurationSec() + RESULT_GRACE_SEC, label);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        RecognizeOutcome recognizeOutcome = (RecognizeOutcome) outcome.get();
        return recognizeOutcome == null ? new RecognizeOutcome.Timeout(request.getDurationSec(), label) : recognizeOutcome;
    }

    private static final void session$destroyOnce(AtomicBoolean destroyed, AtomicReference<SpeechRecognizer> atomicReference) {
        SpeechRecognizer r;
        if (destroyed.compareAndSet(false, true) && (r = atomicReference.getAndSet(null)) != null) {
            try {
                r.destroy();
            } catch (Throwable e) {
                AppLogger.INSTANCE.warning(TAG, "recognizer destroy threw: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void session$finish(AtomicReference<RecognizeOutcome> atomicReference, CountDownLatch latch, AtomicBoolean destroyed, AtomicReference<SpeechRecognizer> atomicReference2, RecognizeOutcome o) {
        if (AndroidSpeechSystem$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, o)) {
            latch.countDown();
        }
        session$destroyOnce(destroyed, atomicReference2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void session$lambda$20(boolean $onDevice, AndroidSpeechSystem this$0, final String $label, final AtomicReference $recognizerRef, final AtomicReference $outcome, final CountDownLatch $latch, final AtomicBoolean $destroyed, RecognizeRequest $request) {
        SpeechRecognizer speechRecognizerCreateSpeechRecognizer;
        try {
            if ($onDevice) {
                try {
                    speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(this$0.context);
                } catch (Throwable th) {
                    speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this$0.context);
                }
            } else {
                speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this$0.context);
            }
            SpeechRecognizer recognizer = speechRecognizerCreateSpeechRecognizer;
            $recognizerRef.set(recognizer);
            Intent $this$session_u24lambda_u2420_u24lambda_u2419 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            $this$session_u24lambda_u2420_u24lambda_u2419.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            $this$session_u24lambda_u2420_u24lambda_u2419.putExtra("android.speech.extra.MAX_RESULTS", $request.getMaxResults());
            String it = $request.getLanguage();
            if (it != null) {
                $this$session_u24lambda_u2420_u24lambda_u2419.putExtra("android.speech.extra.LANGUAGE", it);
            }
            $this$session_u24lambda_u2420_u24lambda_u2419.putExtra("android.speech.extra.PARTIAL_RESULTS", false);
            recognizer.setRecognitionListener(new RecognitionListener() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$session$1$1
                @Override // android.speech.RecognitionListener
                public void onResults(Bundle results) {
                    float[] floatArray;
                    List confs = null;
                    ArrayList<String> matches = results != null ? results.getStringArrayList("results_recognition") : null;
                    if (matches == null) {
                        matches = CollectionsKt.emptyList();
                    }
                    if (results != null && (floatArray = results.getFloatArray("confidence_scores")) != null) {
                        confs = ArraysKt.toList(floatArray);
                    }
                    AndroidSpeechSystem.session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.Success(matches, confs, $label));
                }

                @Override // android.speech.RecognitionListener
                public void onError(int error) {
                    AndroidSpeechSystem.session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.Failure(error, $label));
                }

                @Override // android.speech.RecognitionListener
                public void onReadyForSpeech(Bundle params) {
                }

                @Override // android.speech.RecognitionListener
                public void onBeginningOfSpeech() {
                }

                @Override // android.speech.RecognitionListener
                public void onRmsChanged(float rmsdB) {
                }

                @Override // android.speech.RecognitionListener
                public void onBufferReceived(byte[] buffer) {
                }

                @Override // android.speech.RecognitionListener
                public void onEndOfSpeech() {
                }

                @Override // android.speech.RecognitionListener
                public void onPartialResults(Bundle partialResults) {
                }

                @Override // android.speech.RecognitionListener
                public void onEvent(int eventType, Bundle params) {
                }
            });
            try {
                recognizer.startListening($this$session_u24lambda_u2420_u24lambda_u2419);
            } catch (Throwable e) {
                session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.CreationFailed("startListening threw: " + e.getMessage(), $label));
            }
        } catch (Throwable e2) {
            session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.CreationFailed("Could not create SpeechRecognizer: " + e2.getMessage(), $label));
        }
    }

    private static final RecognizeOutcome session$cancelled(final AndroidSpeechSystem this$0, final String label, final AtomicReference<SpeechRecognizer> atomicReference, final AtomicReference<RecognizeOutcome> atomicReference2, final CountDownLatch latch, final AtomicBoolean destroyed) {
        this$0.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AndroidSpeechSystem.session$cancelled$lambda$22(this.f$0, label, atomicReference, atomicReference2, latch, destroyed);
            }
        });
        return new RecognizeOutcome.Cancelled(label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void session$cancelled$lambda$22(AndroidSpeechSystem this$0, String $label, AtomicReference $recognizerRef, AtomicReference $outcome, CountDownLatch $latch, AtomicBoolean $destroyed) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            SpeechRecognizer speechRecognizer = (SpeechRecognizer) $recognizerRef.get();
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.Cancelled($label));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void session$lambda$24(AtomicBoolean $destroyed, AndroidSpeechSystem this$0, AtomicReference $recognizerRef) {
        Unit unit;
        if (!$destroyed.get()) {
            try {
                Result.Companion companion = Result.Companion;
                SpeechRecognizer speechRecognizer = (SpeechRecognizer) $recognizerRef.get();
                if (speechRecognizer != null) {
                    speechRecognizer.stopListening();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void session$lambda$26(AndroidSpeechSystem this$0, RecognizeRequest $request, String $label, AtomicReference $recognizerRef, AtomicReference $outcome, CountDownLatch $latch, AtomicBoolean $destroyed) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            SpeechRecognizer speechRecognizer = (SpeechRecognizer) $recognizerRef.get();
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        session$finish($outcome, $latch, $destroyed, $recognizerRef, new RecognizeOutcome.Timeout($request.getDurationSec() + RESULT_GRACE_SEC, $label));
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/AndroidSpeechSystem$Wait;", "", "<init>", "(Ljava/lang/String;I)V", "DONE", "TIME_UP", "CANCELLED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Wait {
        DONE,
        TIME_UP,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Wait> getEntries() {
            return $ENTRIES;
        }
    }

    private final Wait awaitOrCancel(CountDownLatch latch, long millis, Function0<Boolean> isCancelled) {
        long end = System.currentTimeMillis() + millis;
        do {
            long left = end - System.currentTimeMillis();
            if (left <= 0) {
                return Wait.TIME_UP;
            }
            if (latch.await(Math.min(left, 250L), TimeUnit.MILLISECONDS)) {
                return Wait.DONE;
            }
        } while (!((Boolean) isCancelled.invoke()).booleanValue());
        return Wait.CANCELLED;
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public JSONObject probe(long timeoutMs) throws JSONException {
        long started = System.currentTimeMillis();
        final CountDownLatch ready = new CountDownLatch(1);
        final AtomicReference result = new AtomicReference(new JSONObject().put("ok", false).put("result", "no_callback"));
        final AtomicReference recognizerRef = new AtomicReference(null);
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AndroidSpeechSystem.probe$lambda$27(this.f$0, recognizerRef, result, ready);
            }
        });
        if (!ready.await(timeoutMs, TimeUnit.MILLISECONDS)) {
            result.set(new JSONObject().put("ok", false).put("result", "no_callback_within_" + timeoutMs + "ms"));
        }
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                AndroidSpeechSystem.probe$lambda$31(recognizerRef, this);
            }
        });
        JSONObject jSONObjectPut = ((JSONObject) result.get()).put("recognizer", Recognizers.REGULAR).put("ms", System.currentTimeMillis() - started);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$27(AndroidSpeechSystem this$0, AtomicReference $recognizerRef, final AtomicReference $result, final CountDownLatch $ready) throws JSONException {
        try {
            SpeechRecognizer r = SpeechRecognizer.createSpeechRecognizer(this$0.context);
            $recognizerRef.set(r);
            r.setRecognitionListener(new RecognitionListener() { // from class: com.openminis.app.sandbox.offload.AndroidSpeechSystem$probe$1$1
                @Override // android.speech.RecognitionListener
                public void onReadyForSpeech(Bundle params) {
                    $result.set(new JSONObject().put("ok", true).put("result", "ready_for_speech"));
                    $ready.countDown();
                }

                @Override // android.speech.RecognitionListener
                public void onError(int error) {
                    $result.set(new JSONObject().put("ok", false).put("result", "error").put("error_code", error).put("error_name", RecognizerErrorCodes.INSTANCE.name(error)));
                    $ready.countDown();
                }

                @Override // android.speech.RecognitionListener
                public void onResults(Bundle results) {
                    $ready.countDown();
                }

                @Override // android.speech.RecognitionListener
                public void onBeginningOfSpeech() {
                }

                @Override // android.speech.RecognitionListener
                public void onRmsChanged(float rmsdB) {
                }

                @Override // android.speech.RecognitionListener
                public void onBufferReceived(byte[] buffer) {
                }

                @Override // android.speech.RecognitionListener
                public void onEndOfSpeech() {
                }

                @Override // android.speech.RecognitionListener
                public void onPartialResults(Bundle partialResults) {
                }

                @Override // android.speech.RecognitionListener
                public void onEvent(int eventType, Bundle params) {
                }
            });
            r.startListening(new Intent("android.speech.action.RECOGNIZE_SPEECH"));
        } catch (Throwable e) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("result", "threw");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            $result.set(jSONObjectPut.put("message", message));
            $ready.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$31(AtomicReference $recognizerRef, AndroidSpeechSystem this$0) {
        SpeechRecognizer it = (SpeechRecognizer) $recognizerRef.getAndSet(null);
        if (it != null) {
            try {
                Result.Companion companion = Result.Companion;
                it.cancel();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                it.destroy();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public File resolveSourcePath(String source) {
        File file;
        Intrinsics.checkNotNullParameter(source, "source");
        String trimmed = StringsKt.trim(source).toString();
        if (trimmed.length() == 0) {
            return null;
        }
        try {
            if (!StringsKt.startsWith$default(trimmed, "/", false, 2, (Object) null) || (file = PRootKernel.INSTANCE.resolveHostPath(trimmed)) == null) {
                file = new File(trimmed);
            }
            return file;
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "resolveSourcePath('" + trimmed + "') failed: " + e.getMessage());
            return null;
        }
    }

    @Override // com.openminis.app.sandbox.offload.SpeechSystem
    public void recordLastError(Integer code, String recognizer) {
        SharedPreferences.Editor edit = getPrefs().edit();
        if (code == null) {
            edit.remove(KEY_LAST_CODE).remove(KEY_LAST_AT).remove(KEY_LAST_RECOGNIZER);
        } else {
            edit.putInt(KEY_LAST_CODE, code.intValue()).putLong(KEY_LAST_AT, System.currentTimeMillis()).putString(KEY_LAST_RECOGNIZER, recognizer);
        }
        edit.apply();
    }

    private final SpeechCli.LastError lastError() {
        if (getPrefs().contains(KEY_LAST_CODE)) {
            return new SpeechCli.LastError(getPrefs().getInt(KEY_LAST_CODE, 0), getPrefs().getLong(KEY_LAST_AT, 0L), getPrefs().getString(KEY_LAST_RECOGNIZER, null));
        }
        return null;
    }
}
