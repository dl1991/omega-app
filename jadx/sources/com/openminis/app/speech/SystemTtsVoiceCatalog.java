package com.openminis.app.speech;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import androidx.autofill.HintConstants;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: SystemTtsVoiceCatalog.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/speech/SystemTtsVoiceCatalog;", "", "<init>", "()V", "TAG", "", "INIT_TIMEOUT_MS", "", "cache", "", "Lcom/openminis/app/speech/SystemTtsVoiceCatalog$SystemVoice;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "voices", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enumerate", "tier", "", "l", "Ljava/util/Locale;", "ui", "SystemVoice", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemTtsVoiceCatalog {
    private static final long INIT_TIMEOUT_MS = 4000;
    private static final String TAG = "SystemTtsVoiceCatalog";
    private static volatile List<SystemVoice> cache;
    public static final SystemTtsVoiceCatalog INSTANCE = new SystemTtsVoiceCatalog();
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.speech.SystemTtsVoiceCatalog$enumerate$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemTtsVoiceCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.SystemTtsVoiceCatalog", f = "SystemTtsVoiceCatalog.kt", i = {0, 0}, l = {71}, m = "enumerate", n = {"this", VoiceRole.TTS}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SystemTtsVoiceCatalog.this.enumerate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.SystemTtsVoiceCatalog$voices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SystemTtsVoiceCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.SystemTtsVoiceCatalog", f = "SystemTtsVoiceCatalog.kt", i = {0, 0, 1}, l = {123, 52}, m = "voices", n = {"context", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C17331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17331(Continuation<? super C17331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SystemTtsVoiceCatalog.this.voices(null, this);
        }
    }

    private SystemTtsVoiceCatalog() {
    }

    /* JADX INFO: compiled from: SystemTtsVoiceCatalog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/speech/SystemTtsVoiceCatalog$SystemVoice;", "", HintConstants.AUTOFILL_HINT_NAME, "", "label", "locale", "Ljava/util/Locale;", "networkRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Z)V", "getName", "()Ljava/lang/String;", "getLabel", "getLocale", "()Ljava/util/Locale;", "getNetworkRequired", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SystemVoice {
        public static final int $stable = 8;
        private final String label;
        private final Locale locale;
        private final String name;
        private final boolean networkRequired;

        public static /* synthetic */ SystemVoice copy$default(SystemVoice systemVoice, String str, String str2, Locale locale, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = systemVoice.name;
            }
            if ((i & 2) != 0) {
                str2 = systemVoice.label;
            }
            if ((i & 4) != 0) {
                locale = systemVoice.locale;
            }
            if ((i & 8) != 0) {
                z = systemVoice.networkRequired;
            }
            return systemVoice.copy(str, str2, locale, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Locale getLocale() {
            return this.locale;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getNetworkRequired() {
            return this.networkRequired;
        }

        public final SystemVoice copy(String name, String label, Locale locale, boolean networkRequired) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(locale, "locale");
            return new SystemVoice(name, label, locale, networkRequired);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SystemVoice)) {
                return false;
            }
            SystemVoice systemVoice = (SystemVoice) other;
            return Intrinsics.areEqual(this.name, systemVoice.name) && Intrinsics.areEqual(this.label, systemVoice.label) && Intrinsics.areEqual(this.locale, systemVoice.locale) && this.networkRequired == systemVoice.networkRequired;
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.label.hashCode()) * 31) + this.locale.hashCode()) * 31) + Boolean.hashCode(this.networkRequired);
        }

        public String toString() {
            return "SystemVoice(name=" + this.name + ", label=" + this.label + ", locale=" + this.locale + ", networkRequired=" + this.networkRequired + ")";
        }

        public SystemVoice(String name, String label, Locale locale, boolean networkRequired) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.name = name;
            this.label = label;
            this.locale = locale;
            this.networkRequired = networkRequired;
        }

        public final String getName() {
            return this.name;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final boolean getNetworkRequired() {
            return this.networkRequired;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:34:0x0093, B:36:0x009e), top: B:49:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object voices(Context context, Continuation<? super List<SystemVoice>> continuation) throws Throwable {
        C17331 c17331;
        Context context2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        int $i$f$withLock;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv2;
        Throwable th;
        List<SystemVoice> list;
        Object objEnumerate;
        Mutex $this$withLock_u24default$iv3;
        List<SystemVoice> list2;
        if (continuation instanceof C17331) {
            c17331 = (C17331) continuation;
            if ((c17331.label & Integer.MIN_VALUE) != 0) {
                c17331.label -= Integer.MIN_VALUE;
            } else {
                c17331 = new C17331(continuation);
            }
        } else {
            c17331 = new C17331(continuation);
        }
        Object $result = c17331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17331.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                context2 = context;
                List<SystemVoice> list3 = cache;
                if (list3 != null) {
                    return list3;
                }
                $this$withLock_u24default$iv = lock;
                owner$iv = null;
                $i$f$withLock = 0;
                c17331.L$0 = context2;
                c17331.L$1 = $this$withLock_u24default$iv;
                c17331.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c17331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                try {
                    list = cache;
                    if (list != null) {
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return list;
                    }
                    try {
                        SystemTtsVoiceCatalog systemTtsVoiceCatalog = INSTANCE;
                        Context applicationContext = context2.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        c17331.L$0 = $this$withLock_u24default$iv;
                        c17331.L$1 = null;
                        c17331.label = 2;
                        objEnumerate = systemTtsVoiceCatalog.enumerate(applicationContext, c17331);
                        if (objEnumerate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        owner$iv2 = owner$iv;
                        try {
                            list2 = (List) objEnumerate;
                            if (!list2.isEmpty()) {
                                cache = list2;
                                break;
                            }
                            $this$withLock_u24default$iv3.unlock(owner$iv2);
                            return list2;
                        } catch (Throwable th2) {
                            th = th2;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        owner$iv2 = owner$iv;
                        th = th3;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th4) {
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv2 = owner$iv;
                    th = th4;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = (Mutex) c17331.L$1;
                context2 = (Context) c17331.L$0;
                ResultKt.throwOnFailure($result);
                $i$f$withLock = 0;
                owner$iv = null;
                list = cache;
                if (list != null) {
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return list;
                }
                SystemTtsVoiceCatalog systemTtsVoiceCatalog2 = INSTANCE;
                Context applicationContext2 = context2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                c17331.L$0 = $this$withLock_u24default$iv;
                c17331.L$1 = null;
                c17331.label = 2;
                objEnumerate = systemTtsVoiceCatalog2.enumerate(applicationContext2, c17331);
                if (objEnumerate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                owner$iv2 = owner$iv;
                list2 = (List) objEnumerate;
                if (!list2.isEmpty()) {
                    cache = list2;
                    break;
                }
                $this$withLock_u24default$iv3.unlock(owner$iv2);
                return list2;
            case 2:
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) c17331.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                    objEnumerate = $result;
                    list2 = (List) objEnumerate;
                    if (!list2.isEmpty()) {
                        cache = list2;
                        break;
                    }
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    return list2;
                } catch (Throwable th5) {
                    th = th5;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [T, android.speech.tts.TextToSpeech] */
    public final Object enumerate(Context context, Continuation<? super List<SystemVoice>> continuation) {
        AnonymousClass1 anonymousClass1;
        SystemTtsVoiceCatalog systemTtsVoiceCatalog;
        Ref.ObjectRef tts;
        Object objWithTimeoutOrNull;
        Object objM13175constructorimpl;
        Set setEmptySet;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                systemTtsVoiceCatalog = this;
                final CompletableDeferred ready = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                tts = new Ref.ObjectRef();
                tts.element = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: com.openminis.app.speech.SystemTtsVoiceCatalog$$ExternalSyntheticLambda0
                    @Override // android.speech.tts.TextToSpeech.OnInitListener
                    public final void onInit(int i) {
                        SystemTtsVoiceCatalog.enumerate$lambda$3(ready, i);
                    }
                });
                SystemTtsVoiceCatalog$enumerate$ok$1 systemTtsVoiceCatalog$enumerate$ok$1 = new SystemTtsVoiceCatalog$enumerate$ok$1(ready, null);
                anonymousClass2.L$0 = systemTtsVoiceCatalog;
                anonymousClass2.L$1 = tts;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, systemTtsVoiceCatalog$enumerate$ok$1, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                Ref.ObjectRef tts2 = (Ref.ObjectRef) anonymousClass2.L$1;
                systemTtsVoiceCatalog = (SystemTtsVoiceCatalog) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                tts = tts2;
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        boolean ok = bool != null ? bool.booleanValue() : false;
        if (ok) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Set<Voice> voices = ((TextToSpeech) tts.element).getVoices();
                if (voices == null) {
                    voices = SetsKt.emptySet();
                }
                objM13175constructorimpl = Result.m13175constructorimpl(voices);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                objM13175constructorimpl = SetsKt.emptySet();
            }
            setEmptySet = (Set) objM13175constructorimpl;
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        Set raw = setEmptySet;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ((TextToSpeech) tts.element).shutdown();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (raw.isEmpty()) {
            AppLogger.INSTANCE.info(TAG, "no voices enumerated (initOk=" + (ok) + ")");
            return CollectionsKt.emptyList();
        }
        final Locale uiLocale = Locale.getDefault();
        Set $this$filterNotTo$iv$iv = raw;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            Voice it = (Voice) element$iv$iv;
            Set<String> features = it.getFeatures();
            if (!(features != null && features.contains("notInstalled"))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Voice v = (Voice) item$iv$iv;
            String name = v.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            AnonymousClass1 anonymousClass3 = anonymousClass2;
            String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringAfterLast(name, "-x-", ""), "-", (String) null, 2, (Object) null);
            if (StringsKt.isBlank(strSubstringBefore$default)) {
                strSubstringBefore$default = null;
            }
            String variant = strSubstringBefore$default;
            boolean net = v.isNetworkConnectionRequired();
            String displayName = v.getLocale().getDisplayName(uiLocale);
            if (StringsKt.isBlank(displayName)) {
                displayName = v.getLocale().toLanguageTag();
            }
            String base = displayName;
            StringBuilder $this$enumerate_u24lambda_u2411_u24lambda_u2410 = new StringBuilder();
            $this$enumerate_u24lambda_u2411_u24lambda_u2410.append(base);
            if (variant != null) {
                $this$enumerate_u24lambda_u2411_u24lambda_u2410.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(variant);
            }
            if (net) {
                $this$enumerate_u24lambda_u2411_u24lambda_u2410.append(" ☁");
            }
            String label = $this$enumerate_u24lambda_u2411_u24lambda_u2410.toString();
            String name2 = v.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            Locale locale = v.getLocale();
            Object $result2 = $result;
            Intrinsics.checkNotNullExpressionValue(locale, "getLocale(...)");
            destination$iv$iv2.add(new SystemVoice(name2, label, locale, net));
            anonymousClass2 = anonymousClass3;
            $result = $result2;
        }
        List mapped = CollectionsKt.sortedWith((List) destination$iv$iv2, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.speech.SystemTtsVoiceCatalog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemTtsVoiceCatalog.enumerate$lambda$12(uiLocale, (SystemTtsVoiceCatalog.SystemVoice) obj);
            }
        }, new Function1() { // from class: com.openminis.app.speech.SystemTtsVoiceCatalog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemTtsVoiceCatalog.enumerate$lambda$13((SystemTtsVoiceCatalog.SystemVoice) obj);
            }
        }, new Function1() { // from class: com.openminis.app.speech.SystemTtsVoiceCatalog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemTtsVoiceCatalog.enumerate$lambda$14((SystemTtsVoiceCatalog.SystemVoice) obj);
            }
        }));
        AppLogger.INSTANCE.info(TAG, "enumerated " + mapped.size() + " voices (raw=" + raw.size() + ")");
        return mapped;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enumerate$lambda$3(CompletableDeferred $ready, int status) {
        $ready.complete(Boolean.valueOf(status == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable enumerate$lambda$12(Locale $uiLocale, SystemVoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SystemTtsVoiceCatalog systemTtsVoiceCatalog = INSTANCE;
        Locale locale = it.getLocale();
        Intrinsics.checkNotNull($uiLocale);
        return Integer.valueOf(systemTtsVoiceCatalog.tier(locale, $uiLocale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable enumerate$lambda$13(SystemVoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLocale().toLanguageTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable enumerate$lambda$14(SystemVoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    private final int tier(Locale l, Locale ui) {
        if (Intrinsics.areEqual(l.getLanguage(), ui.getLanguage())) {
            return 0;
        }
        if (Intrinsics.areEqual(l.getLanguage(), "zh") || Intrinsics.areEqual(l.getLanguage(), "en")) {
            return 1;
        }
        return 2;
    }
}
