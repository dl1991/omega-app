package com.omegabot.ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.speech.SpeechRecognizer;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.speech.RecognitionError;
import com.openminis.app.speech.SpeechRecognitionEngine;
import com.openminis.app.speech.SpeechRecognitionManager;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002&'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002JB\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u001fJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010%\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/omegabot/ui/OmegaVoice;", "", "<init>", "()V", "hasMic", "", "ctx", "Landroid/content/Context;", "systemAvailable", "onDeviceAvailable", "engines", "Lkotlin/Pair;", "Lcom/openminis/app/speech/SpeechRecognitionEngine;", "providerAvailable", "activityOf", "Landroid/app/Activity;", "reclaimFocus", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "errorText", "", "e", "Lcom/openminis/app/speech/RecognitionError;", NotificationCompat.CATEGORY_MESSAGE, "fallThrough", RootControl.KEY_START, "Lkotlin/Function0;", "", "onState", "Lkotlin/Function1;", "Lcom/omegabot/ui/OmegaVoice$State;", "onText", "Lkotlin/Function2;", "Lcom/omegabot/ui/OmegaVoice$Engine;", "levelOf", "", "rmsDb", "openAppSettings", "VIRTUAL_DISPLAY_AUDIO_NOTE", "Engine", "State", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaVoice {
    public static final int $stable = 0;
    public static final OmegaVoice INSTANCE = new OmegaVoice();
    public static final String VIRTUAL_DISPLAY_AUDIO_NOTE = "虚拟屏里的应用没有独立的声音输出：它们的声音和主屏混在手机扬声器里，不能单独静音或录下来。虚拟屏里的应用占用麦克风（通话、录音）时，语音输入会提示“麦克风被占用”。";

    /* JADX INFO: compiled from: OmegaVoice.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecognitionError.values().length];
            try {
                iArr[RecognitionError.NO_MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RecognitionError.TRANSCRIPTION_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RecognitionError.NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[RecognitionError.PERMISSION_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[RecognitionError.OEM_NO_SERVICE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[RecognitionError.RECOGNIZER_BUSY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[RecognitionError.LANGUAGE_UNSUPPORTED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[RecognitionError.AUDIO_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[RecognitionError.MIC_IN_USE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[RecognitionError.TIMED_OUT.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[RecognitionError.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaVoice$reclaimFocus$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaVoice.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.ui.OmegaVoice", f = "OmegaVoice.kt", i = {0}, l = {128}, m = "reclaimFocus", n = {"act"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaVoice.this.reclaimFocus(null, this);
        }
    }

    /* JADX INFO: compiled from: OmegaVoice.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$Engine;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "SYSTEM", "PROVIDER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Engine {
        SYSTEM("系统语音识别"),
        PROVIDER("服务商云端识别");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Engine(String label) {
            this.label = label;
        }

        public static EnumEntries<Engine> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    private OmegaVoice() {
    }

    /* JADX INFO: compiled from: OmegaVoice.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$State;", "", "<init>", "()V", "Idle", "Listening", "Transcribing", "Error", "Lcom/omegabot/ui/OmegaVoice$State$Error;", "Lcom/omegabot/ui/OmegaVoice$State$Idle;", "Lcom/omegabot/ui/OmegaVoice$State$Listening;", "Lcom/omegabot/ui/OmegaVoice$State$Transcribing;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class State {
        public static final int $stable = 0;

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OmegaVoice.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$State$Idle;", "Lcom/omegabot/ui/OmegaVoice$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Idle extends State {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 104257551;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
                super(null);
            }
        }

        private State() {
        }

        /* JADX INFO: compiled from: OmegaVoice.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$State$Listening;", "Lcom/omegabot/ui/OmegaVoice$State;", "engine", "Lcom/omegabot/ui/OmegaVoice$Engine;", "level", "", RcloneChunkedUpload.PARTIAL_SUFFIX, "", "<init>", "(Lcom/omegabot/ui/OmegaVoice$Engine;FLjava/lang/String;)V", "getEngine", "()Lcom/omegabot/ui/OmegaVoice$Engine;", "getLevel", "()F", "getPartial", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Listening extends State {
            public static final int $stable = 0;
            private final Engine engine;
            private final float level;
            private final String partial;

            public static /* synthetic */ Listening copy$default(Listening listening, Engine engine, float f, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    engine = listening.engine;
                }
                if ((i & 2) != 0) {
                    f = listening.level;
                }
                if ((i & 4) != 0) {
                    str = listening.partial;
                }
                return listening.copy(engine, f, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Engine getEngine() {
                return this.engine;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getLevel() {
                return this.level;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPartial() {
                return this.partial;
            }

            public final Listening copy(Engine engine, float level, String partial) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(partial, "partial");
                return new Listening(engine, level, partial);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Listening)) {
                    return false;
                }
                Listening listening = (Listening) other;
                return this.engine == listening.engine && Float.compare(this.level, listening.level) == 0 && Intrinsics.areEqual(this.partial, listening.partial);
            }

            public int hashCode() {
                return (((this.engine.hashCode() * 31) + Float.hashCode(this.level)) * 31) + this.partial.hashCode();
            }

            public String toString() {
                return "Listening(engine=" + this.engine + ", level=" + this.level + ", partial=" + this.partial + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Listening(Engine engine, float level, String partial) {
                super(null);
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(partial, "partial");
                this.engine = engine;
                this.level = level;
                this.partial = partial;
            }

            public final Engine getEngine() {
                return this.engine;
            }

            public final float getLevel() {
                return this.level;
            }

            public final String getPartial() {
                return this.partial;
            }
        }

        /* JADX INFO: compiled from: OmegaVoice.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$State$Transcribing;", "Lcom/omegabot/ui/OmegaVoice$State;", "engine", "Lcom/omegabot/ui/OmegaVoice$Engine;", "<init>", "(Lcom/omegabot/ui/OmegaVoice$Engine;)V", "getEngine", "()Lcom/omegabot/ui/OmegaVoice$Engine;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Transcribing extends State {
            public static final int $stable = 0;
            private final Engine engine;

            public static /* synthetic */ Transcribing copy$default(Transcribing transcribing, Engine engine, int i, Object obj) {
                if ((i & 1) != 0) {
                    engine = transcribing.engine;
                }
                return transcribing.copy(engine);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Engine getEngine() {
                return this.engine;
            }

            public final Transcribing copy(Engine engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                return new Transcribing(engine);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Transcribing) && this.engine == ((Transcribing) other).engine;
            }

            public int hashCode() {
                return this.engine.hashCode();
            }

            public String toString() {
                return "Transcribing(engine=" + this.engine + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Transcribing(Engine engine) {
                super(null);
                Intrinsics.checkNotNullParameter(engine, "engine");
                this.engine = engine;
            }

            public final Engine getEngine() {
                return this.engine;
            }
        }

        /* JADX INFO: compiled from: OmegaVoice.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/omegabot/ui/OmegaVoice$State$Error;", "Lcom/omegabot/ui/OmegaVoice$State;", "message", "", "fixPermission", "", "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "getFixPermission", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends State {
            public static final int $stable = 0;
            private final boolean fixPermission;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                if ((i & 2) != 0) {
                    z = error.fixPermission;
                }
                return error.copy(str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getFixPermission() {
                return this.fixPermission;
            }

            public final Error copy(String message, boolean fixPermission) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message, fixPermission);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.message, error.message) && this.fixPermission == error.fixPermission;
            }

            public int hashCode() {
                return (this.message.hashCode() * 31) + Boolean.hashCode(this.fixPermission);
            }

            public String toString() {
                return "Error(message=" + this.message + ", fixPermission=" + this.fixPermission + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String message, boolean fixPermission) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
                this.fixPermission = fixPermission;
            }

            public /* synthetic */ Error(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }

            public final boolean getFixPermission() {
                return this.fixPermission;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    public final boolean hasMic(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ContextCompat.checkSelfPermission(ctx, "android.permission.RECORD_AUDIO") == 0;
    }

    public final boolean systemAvailable(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaVoice omegaVoice = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(SpeechRecognizer.isRecognitionAvailable(ctx)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean onDeviceAvailable(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaVoice omegaVoice = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(SpeechRecognizer.isOnDeviceRecognitionAvailable(ctx)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final Pair<SpeechRecognitionEngine, SpeechRecognitionEngine> engines(Context ctx) {
        Object obj;
        Object element$iv;
        SpeechRecognitionEngine it;
        SpeechRecognitionManager.INSTANCE.init(ctx);
        Iterable iterableAvailableEngines = SpeechRecognitionManager.INSTANCE.availableEngines();
        Iterable $this$firstOrNull$iv = iterableAvailableEngines;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SpeechRecognitionEngine) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), "system"));
        Iterable $this$firstOrNull$iv2 = iterableAvailableEngines;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            SpeechRecognitionEngine it3 = (SpeechRecognitionEngine) element$iv2;
            if (Intrinsics.areEqual(it3.getId(), "provider")) {
                obj = element$iv2;
                break;
            }
        }
        return TuplesKt.to(element$iv, obj);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final boolean providerAvailable(Context ctx) {
        Object objM13175constructorimpl;
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaVoice $this$providerAvailable_u24lambda_u244 = this;
            SpeechRecognitionEngine second = $this$providerAvailable_u24lambda_u244.engines(ctx).getSecond();
            if (second != null) {
                z = true;
                if (!second.isAvailable()) {
                    z = false;
                }
            } else {
                z = false;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final Activity activityOf(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        for (Context c = ctx; c instanceof ContextWrapper; c = ((ContextWrapper) c).getBaseContext()) {
            if (c instanceof Activity) {
                return (Activity) c;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00af -> B:35:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object reclaimFocus(android.content.Context r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.omegabot.ui.OmegaVoice.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            com.omegabot.ui.OmegaVoice$reclaimFocus$1 r0 = (com.omegabot.ui.OmegaVoice.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.omegabot.ui.OmegaVoice$reclaimFocus$1 r0 = new com.omegabot.ui.OmegaVoice$reclaimFocus$1
            r0.<init>(r13)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 1
            switch(r3) {
                case 0: goto L3b;
                case 1: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L2d:
            r12 = 0
            int r3 = r0.I$1
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$0
            android.app.Activity r6 = (android.app.Activity) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lb2
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r11
            android.app.Activity r12 = r3.activityOf(r12)
            r5 = 0
            if (r12 != 0) goto L4b
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r12
        L4b:
            boolean r6 = r12.hasWindowFocus()
            if (r6 == 0) goto L56
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r2
        L56:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L83
            com.omegabot.ui.OmegaVoice r3 = (com.omegabot.ui.OmegaVoice) r3     // Catch: java.lang.Throwable -> L83
            r3 = 0
            java.lang.String r6 = "activity"
            java.lang.Object r6 = r12.getSystemService(r6)     // Catch: java.lang.Throwable -> L83
            java.lang.String r7 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)     // Catch: java.lang.Throwable -> L83
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6     // Catch: java.lang.Throwable -> L83
            android.app.ActivityOptions r7 = android.app.ActivityOptions.makeBasic()     // Catch: java.lang.Throwable -> L83
            android.app.ActivityOptions r7 = r7.setLaunchDisplayId(r5)     // Catch: java.lang.Throwable -> L83
            int r8 = r12.getTaskId()     // Catch: java.lang.Throwable -> L83
            android.os.Bundle r9 = r7.toBundle()     // Catch: java.lang.Throwable -> L83
            r6.moveTaskToFront(r8, r5, r9)     // Catch: java.lang.Throwable -> L83
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L83
            kotlin.Result.m13175constructorimpl(r3)     // Catch: java.lang.Throwable -> L83
            goto L8d
        L83:
            r3 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m13175constructorimpl(r3)
        L8d:
            r3 = 10
            r6 = r12
            r10 = r5
            r5 = r3
            r3 = r10
        L93:
            if (r3 >= r5) goto Lb5
            r12 = 0
            boolean r7 = r6.hasWindowFocus()
            if (r7 == 0) goto La1
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r2
        La1:
            r0.L$0 = r6
            r0.I$0 = r5
            r0.I$1 = r3
            r0.label = r4
            r7 = 100
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r7 != r2) goto Lb2
            return r2
        Lb2:
            int r3 = r3 + r4
            goto L93
        Lb5:
            boolean r12 = r6.hasWindowFocus()
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaVoice.reclaimFocus(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    public final String errorText(RecognitionError e, String msg) {
        String str;
        String it;
        Intrinsics.checkNotNullParameter(e, "e");
        switch (WhenMappings.$EnumSwitchMapping$0[e.ordinal()]) {
            case 1:
                str = "没听到说话：请靠近麦克风再说一次";
                break;
            case 2:
                str = "听到了声音，但没识别出文字";
                break;
            case 3:
                str = "网络不通，识别服务连不上";
                break;
            case 4:
                str = "没有麦克风权限";
                break;
            case 5:
                str = "这台手机没有系统语音识别服务";
                break;
            case 6:
                str = "系统识别服务正忙";
                break;
            case 7:
                str = "系统识别不支持当前语言";
                break;
            case 8:
                str = "麦克风录音失败";
                break;
            case 9:
                str = "麦克风被其他应用占用（通话、录音或虚拟屏里的应用）";
                break;
            case 10:
                str = "识别超时";
                break;
            case 11:
                str = "识别失败";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (msg == null) {
            it = "";
        } else {
            String it2 = !StringsKt.isBlank(msg) ? msg : null;
            if (it2 != null) {
                it = "（" + StringsKt.take(it2, 80) + "）";
                if (it == null) {
                    it = "";
                }
            } else {
                it = "";
            }
        }
        return str + it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fallThrough(RecognitionError e) {
        return (e == RecognitionError.PERMISSION_DENIED || e == RecognitionError.MIC_IN_USE || e == RecognitionError.NO_MATCH) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [T, com.openminis.app.speech.SpeechRecognitionEngine] */
    public final Function0<Unit> start(Context ctx, final Function1<? super State, Unit> onState, final Function2<? super String, ? super Engine, Unit> onText) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(onState, "onState");
        Intrinsics.checkNotNullParameter(onText, "onText");
        Pair<SpeechRecognitionEngine, SpeechRecognitionEngine> pairEngines = engines(ctx);
        SpeechRecognitionEngine speechRecognitionEngineComponent1 = pairEngines.component1();
        final SpeechRecognitionEngine prov = pairEngines.component2();
        final Locale locale = Locale.getDefault();
        final Ref.ObjectRef active = new Ref.ObjectRef();
        final Ref.BooleanRef done = new Ref.BooleanRef();
        if (speechRecognitionEngineComponent1 != 0 && speechRecognitionEngineComponent1.isAvailable() && systemAvailable(ctx)) {
            active.element = speechRecognitionEngineComponent1;
            final Ref.ObjectRef retained = new Ref.ObjectRef();
            onState.invoke(new State.Listening(Engine.SYSTEM, 0.0f, ""));
            Intrinsics.checkNotNull(locale);
            speechRecognitionEngineComponent1.start(locale, new SpeechRecognitionEngine.Listener() { // from class: com.omegabot.ui.OmegaVoice.start.1
                private String partial = "";

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onReadyForSpeech() {
                    SpeechRecognitionEngine.Listener.DefaultImpls.onReadyForSpeech(this);
                }

                public final String getPartial() {
                    return this.partial;
                }

                public final void setPartial(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.partial = str;
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onPartial(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    this.partial = text;
                    if (done.element) {
                        return;
                    }
                    onState.invoke(new State.Listening(Engine.SYSTEM, 0.0f, text));
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onFinal(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (done.element) {
                        return;
                    }
                    if (!StringsKt.isBlank(text)) {
                        done.element = true;
                        onState.invoke(State.Idle.INSTANCE);
                        onText.invoke(StringsKt.trim((CharSequence) text).toString(), Engine.SYSTEM);
                    } else if (retained.element != null) {
                        OmegaVoice.start$runProvider(prov, active, onState, locale, done, onText, retained.element, null);
                    } else {
                        OmegaVoice.start$finishErr(done, onState, OmegaVoice.INSTANCE.errorText(RecognitionError.NO_MATCH, null));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onRetainedAudio(byte[] wav) {
                    Intrinsics.checkNotNullParameter(wav, "wav");
                    retained.element = wav;
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onError(RecognitionError error, String message) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (done.element) {
                        return;
                    }
                    if (OmegaVoice.INSTANCE.fallThrough(error)) {
                        OmegaVoice.start$runProvider(prov, active, onState, locale, done, onText, retained.element, "系统识别：" + OmegaVoice.INSTANCE.errorText(error, message));
                        return;
                    }
                    OmegaVoice.start$finishErr(done, onState, OmegaVoice.INSTANCE.errorText(error, message));
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onRmsDb(float rms) {
                    if (done.element) {
                        return;
                    }
                    onState.invoke(new State.Listening(Engine.SYSTEM, OmegaVoice.INSTANCE.levelOf(rms), this.partial));
                }
            });
        } else {
            start$runProvider(prov, active, onState, locale, done, onText, null, "这台手机没有系统语音识别服务");
        }
        return new Function0() { // from class: com.omegabot.ui.OmegaVoice$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OmegaVoice.start$lambda$10(active);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$finishErr(Ref.BooleanRef done, Function1<? super State, Unit> function1, String m) {
        if (done.element) {
            return;
        }
        done.element = true;
        function1.invoke(new State.Error(m, false, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void start$runProvider(SpeechRecognitionEngine speechRecognitionEngine, Ref.ObjectRef<SpeechRecognitionEngine> objectRef, final Function1<? super State, Unit> function1, Locale locale, final Ref.BooleanRef done, final Function2<? super String, ? super Engine, Unit> function2, final byte[] retained, String why) {
        if (speechRecognitionEngine == 0 || !speechRecognitionEngine.isAvailable()) {
            start$finishErr(done, function1, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{why, "也没有配置云端语音识别：到 我的 › 语音 里选一个支持转写的模型"}), "；", null, null, 0, null, null, 62, null));
            return;
        }
        objectRef.element = speechRecognitionEngine;
        SpeechRecognitionEngine.Listener listener = new SpeechRecognitionEngine.Listener() { // from class: com.omegabot.ui.OmegaVoice$start$runProvider$l$1
            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onRetainedAudio(byte[] wav) {
                SpeechRecognitionEngine.Listener.DefaultImpls.onRetainedAudio(this, wav);
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onPartial(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onFinal(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                if (done.element) {
                    return;
                }
                done.element = true;
                if (StringsKt.isBlank(text)) {
                    function1.invoke(new OmegaVoice.State.Error("云端识别没有返回文字", false, 2, null));
                } else {
                    function1.invoke(OmegaVoice.State.Idle.INSTANCE);
                    function2.invoke(StringsKt.trim((CharSequence) text).toString(), OmegaVoice.Engine.PROVIDER);
                }
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onError(RecognitionError error, String message) {
                Intrinsics.checkNotNullParameter(error, "error");
                OmegaVoice.start$finishErr(done, function1, "云端识别：" + OmegaVoice.INSTANCE.errorText(error, message));
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onRmsDb(float rms) {
                if (done.element || retained != null) {
                    return;
                }
                function1.invoke(new OmegaVoice.State.Listening(OmegaVoice.Engine.PROVIDER, OmegaVoice.INSTANCE.levelOf(rms), ""));
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onReadyForSpeech() {
                if (done.element) {
                    return;
                }
                function1.invoke(new OmegaVoice.State.Listening(OmegaVoice.Engine.PROVIDER, 0.0f, ""));
            }
        };
        if (retained != null) {
            function1.invoke(new State.Transcribing(Engine.PROVIDER));
            Intrinsics.checkNotNull(locale);
            speechRecognitionEngine.transcribeRetained(retained, locale, listener);
        } else {
            function1.invoke(new State.Listening(Engine.PROVIDER, 0.0f, ""));
            Intrinsics.checkNotNull(locale);
            speechRecognitionEngine.start(locale, listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$10(Ref.ObjectRef $active) {
        Unit unit;
        OmegaVoice omegaVoice = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechRecognitionEngine speechRecognitionEngine = (SpeechRecognitionEngine) $active.element;
            if (speechRecognitionEngine != null) {
                speechRecognitionEngine.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float levelOf(float rmsDb) {
        return RangesKt.coerceIn((2.0f + rmsDb) / 12.0f, 0.0f, 1.0f);
    }

    public final void openAppSettings(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaVoice omegaVoice = this;
            ctx.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, ctx.getPackageName(), null)).addFlags(268435456));
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
