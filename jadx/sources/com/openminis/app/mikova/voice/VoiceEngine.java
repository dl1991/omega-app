package com.openminis.app.mikova.voice;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\r\bf\u0018\u00002\u00020\u0001:\u0003%&'J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0010H&J\b\u0010\u0016\u001a\u00020\u0010H&J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0010H&J\b\u0010 \u001a\u00020\u0010H&J\b\u0010#\u001a\u00020\u0010H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010!\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\f¨\u0006("}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceEngine;", "", "id", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "getId", "()Lcom/openminis/app/mikova/voice/VoiceEngineId;", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "isAvailable", "", "()Z", "supportsPartialResults", "getSupportsPartialResults", "startListen", "", "locale", "Lcom/openminis/app/mikova/voice/VoiceEngine$LocaleCompat;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/mikova/voice/VoiceEngine$Listener;", "stopListen", "cancel", "transcribeFile", "wavPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "text", "play", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSpeaking", "shutdown", "degraded", "getDegraded", "markDegraded", "clearDegraded", "Listener", "LocaleCompat", "VoiceError", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceEngine {
    void cancel();

    void clearDegraded();

    boolean getDegraded();

    String getDisplayName();

    VoiceEngineId getId();

    boolean getSupportsPartialResults();

    boolean isAvailable();

    void markDegraded();

    void shutdown();

    void startListen(LocaleCompat locale, Listener listener);

    void stopListen();

    void stopSpeaking();

    Object synthesize(String str, boolean z, Continuation<? super byte[]> continuation);

    Object transcribeFile(String str, Continuation<? super String> continuation);

    /* JADX INFO: compiled from: VoiceEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object transcribeFile(VoiceEngine $this, String wavPath, Continuation<? super String> continuation) {
            return null;
        }

        public static /* synthetic */ Object synthesize$default(VoiceEngine voiceEngine, String str, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: synthesize");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return voiceEngine.synthesize(str, z, continuation);
        }

        public static boolean getDegraded(VoiceEngine $this) {
            return false;
        }

        public static void markDegraded(VoiceEngine $this) {
        }

        public static void clearDegraded(VoiceEngine $this) {
        }
    }

    /* JADX INFO: compiled from: VoiceEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceEngine$Listener;", "", "onPartial", "", "text", "", "onFinal", "onError", "code", "Lcom/openminis/app/mikova/voice/VoiceEngine$VoiceError;", "message", "onLevel", "db", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onError(VoiceError code, String message);

        void onFinal(String text);

        void onLevel(float db);

        void onPartial(String text);

        /* JADX INFO: compiled from: VoiceEngine.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void onError$default(Listener listener, VoiceError voiceError, String str, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                listener.onError(voiceError, str);
            }

            public static void onLevel(Listener $this, float db) {
            }
        }
    }

    /* JADX INFO: compiled from: VoiceEngine.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceEngine$LocaleCompat;", "", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "hashCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LocaleCompat {
        public static final int $stable = 0;
        private final String tag;

        /* JADX WARN: Multi-variable type inference failed */
        public LocaleCompat() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ LocaleCompat copy$default(LocaleCompat localeCompat, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = localeCompat.tag;
            }
            return localeCompat.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final LocaleCompat copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new LocaleCompat(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LocaleCompat) && Intrinsics.areEqual(this.tag, ((LocaleCompat) other).tag);
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public LocaleCompat(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public /* synthetic */ LocaleCompat(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "zh-CN" : str);
        }

        public final String getTag() {
            return this.tag;
        }

        public String toString() {
            return this.tag;
        }
    }

    /* JADX INFO: compiled from: VoiceEngine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceEngine$VoiceError;", "", "<init>", "(Ljava/lang/String;I)V", "NO_MATCH", "SPEECH_TIMEOUT", "NETWORK", "BUSY", "PERMISSION", "UNAVAILABLE", "UNKNOWN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum VoiceError {
        NO_MATCH,
        SPEECH_TIMEOUT,
        NETWORK,
        BUSY,
        PERMISSION,
        UNAVAILABLE,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<VoiceError> getEntries() {
            return $ENTRIES;
        }
    }
}
