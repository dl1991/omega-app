package com.mibot.core.vision;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.model.ModelError;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.ScreenDiagnosis;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.TreeAdequacy;
import com.mibot.core.uistate.TreeQuality;
import com.mibot.core.uistate.UiElement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002EFB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u0016J@\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J\u0016\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011H\u0080@¢\u0006\u0004\b'\u0010(J\u000e\u0010)\u001a\u00020*H\u0082@¢\u0006\u0002\u0010(J\u0010\u0010+\u001a\u0004\u0018\u00010,H\u0082@¢\u0006\u0002\u0010(J\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0082@¢\u0006\u0002\u0010(J\u0010\u00100\u001a\u0004\u0018\u000101H\u0082@¢\u0006\u0002\u0010(J \u00102\u001a\u0004\u0018\u00010/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J(\u00104\u001a\u0004\u0018\u00010/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J\u0012\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00106\u001a\u00020\u0011H\u0002J\u0010\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0002J\u0018\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0011H\u0002J\u0010\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020/H\u0002J\u0010\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011H\u0002J\u0018\u0010?\u001a\u00020\"2\u0006\u0010:\u001a\u00020\"2\u0006\u0010 \u001a\u00020\"H\u0002J\u001c\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0A2\u0006\u0010<\u001a\u00020/H\u0002J\u0010\u0010B\u001a\u00020C2\u0006\u0010<\u001a\u00020/H\u0002J\u0018\u0010D\u001a\u00020\u00152\u0006\u0010:\u001a\u00020/2\u0006\u0010 \u001a\u00020/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/mibot/core/vision/Locator;", "", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "vision", "Lcom/mibot/core/vision/VisionService;", "registry", "Lcom/mibot/core/vision/LocateRegistry;", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenPort;Lcom/mibot/core/vision/VisionService;Lcom/mibot/core/vision/LocateRegistry;Lcom/mibot/core/uistate/ScreenFamily;)V", "m", "Lcom/mibot/core/vision/LocateMessages;", "locate", "Lcom/mibot/core/vision/LocateResult;", "target", "", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nothingToCheckAgainst", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secondLook", "first", "Lcom/mibot/core/vision/Locator$Box;", "png", "", "locatePrompt", "confirmPrompt", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/vision/Locator$Box;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contains", "b", "x", "", "y", "describe", MainScreenWatch.KEY_TASK, "visionBlocker", "visionBlocker$core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capture", "Lcom/mibot/core/vision/Locator$Shot;", "clearForVision", "Lcom/mibot/core/vision/Locator$Shot$Missing;", "readElements", "", "Lcom/mibot/core/uistate/UiElement;", "peekOrNull", "Lcom/mibot/core/uistate/ScreenSnapshot;", "exactMatch", "elements", "elementAt", "parseBox", "reply", "unescape", "raw", "disagree", "a", "onScreen", "e", "norm", "s", "mid", "center", "Lkotlin/Pair;", "area", "", "nested", "Box", "Shot", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Locator {
    private final LocateMessages m;
    private final LocateRegistry registry;
    private final ScreenPort screen;
    private final VisionService vision;

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TreeQuality.values().length];
            try {
                iArr[TreeQuality.Unusable.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TreeQuality.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$capture$1, reason: invalid class name */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0, 1, 2, 3, 3}, l = {196, 197, 199, 207}, m = "capture", n = {"this", "this", "this", "this", "png"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"})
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
            return Locator.this.capture(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$clearForVision$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0}, l = {216}, m = "clearForVision", n = {"this"}, s = {"L$0"})
    static final class C13381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13381(Continuation<? super C13381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.clearForVision(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$describe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0, 0, 1, 1, 1}, l = {173, 174, 175}, m = "describe", n = {"this", MainScreenWatch.KEY_TASK, "this", MainScreenWatch.KEY_TASK, "shot"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C13391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13391(Continuation<? super C13391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.describe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$locate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7}, l = {84, DesktopProfile.WINDOW_CHROME_PX, 86, 99, 102, 119, 128, TarConstants.PREFIXLEN_XSTAR}, m = "locate", n = {"this", "target", "text", "this", "target", "text", "first", "this", "target", "text", "first", "elements", "this", "target", "text", "elements", "second", "synced", "this", "target", "text", "elements", "second", "locatePrompt", "confirmPrompt", "synced", "this", "target", "text", "second", "locatePrompt", "confirmPrompt", "box", "occupant", "boxArr", "x", "y", "this", "target", "text", "second", "locatePrompt", "confirmPrompt", "box", "boxArr", "x", "y", "nameChecked", "this", "second", "box", "boxArr", "x", "y", "nameChecked", "visionOnly"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3"})
    static final class C13401 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C13401(Continuation<? super C13401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.locate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$nothingToCheckAgainst$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0, 0}, l = {TarConstants.CHKSUM_OFFSET}, m = "nothingToCheckAgainst", n = {"this", "text"}, s = {"L$0", "L$1"})
    static final class C13411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13411(Continuation<? super C13411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.nothingToCheckAgainst(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$peekOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {}, l = {227}, m = "peekOrNull", n = {}, s = {})
    static final class C13421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13421(Continuation<? super C13421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.peekOrNull(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$readElements$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {}, l = {224}, m = "readElements", n = {}, s = {})
    static final class C13431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13431(Continuation<? super C13431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.readElements(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.vision.Locator$secondLook$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.vision.Locator", f = "Locator.kt", i = {0, 0, 0, 0, 0, 0}, l = {160, 166}, m = "secondLook", n = {"this", "target", "text", "first", "png", "confirmPrompt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C13441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C13441(Continuation<? super C13441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.secondLook(null, null, null, null, null, null, this);
        }
    }

    public Locator(ScreenPort screen, VisionService vision, LocateRegistry registry, ScreenFamily family) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(vision, "vision");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(family, "family");
        this.screen = screen;
        this.vision = vision;
        this.registry = registry;
        this.m = new LocateMessages(family);
    }

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/vision/Locator$Box;", "", "l", "", "t", "r", "b", "seen", "", "<init>", "(IIIILjava/lang/String;)V", "getL", "()I", "getT", "getR", "getB", "getSeen", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Box {
        private final int b;
        private final int l;
        private final int r;
        private final String seen;
        private final int t;

        public Box(int l, int t, int r, int b, String seen) {
            this.l = l;
            this.t = t;
            this.r = r;
            this.b = b;
            this.seen = seen;
        }

        public final int getB() {
            return this.b;
        }

        public final int getL() {
            return this.l;
        }

        public final int getR() {
            return this.r;
        }

        public final String getSeen() {
            return this.seen;
        }

        public final int getT() {
            return this.t;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x038f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0390  */
    /* JADX WARN: Code duplicated, block: B:105:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x0414  */
    /* JADX WARN: Code duplicated, block: B:118:0x0434 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x043e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0442  */
    /* JADX WARN: Code duplicated, block: B:127:0x045b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0522 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x0523  */
    /* JADX WARN: Code duplicated, block: B:138:0x0540  */
    /* JADX WARN: Code duplicated, block: B:140:0x0563  */
    /* JADX WARN: Code duplicated, block: B:142:0x0567  */
    /* JADX WARN: Code duplicated, block: B:144:0x0573  */
    /* JADX WARN: Code duplicated, block: B:145:0x0575  */
    /* JADX WARN: Code duplicated, block: B:147:0x0578  */
    /* JADX WARN: Code duplicated, block: B:148:0x057a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0583 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:159:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:163:0x05e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x063a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0648  */
    /* JADX WARN: Code duplicated, block: B:190:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:192:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:194:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x06da  */
    /* JADX WARN: Code duplicated, block: B:199:0x06de  */
    /* JADX WARN: Code duplicated, block: B:200:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:238:0x033e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:55:0x020b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0225 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x022d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0231  */
    /* JADX WARN: Code duplicated, block: B:64:0x0234  */
    /* JADX WARN: Code duplicated, block: B:66:0x023f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0242  */
    /* JADX WARN: Code duplicated, block: B:70:0x0253  */
    /* JADX WARN: Code duplicated, block: B:71:0x0255  */
    /* JADX WARN: Code duplicated, block: B:74:0x0259 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0301  */
    /* JADX WARN: Code duplicated, block: B:83:0x0318 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0319  */
    /* JADX WARN: Code duplicated, block: B:87:0x0322  */
    /* JADX WARN: Code duplicated, block: B:89:0x0329  */
    /* JADX WARN: Code duplicated, block: B:98:0x0369  */
    public final Object locate(String str, String str2, Continuation<? super LocateResult> continuation) {
        C13401 c13401;
        Locator locator;
        String text;
        String target;
        Object objCapture;
        Shot it;
        Shot.Ok ok;
        Shot.Ok first;
        Locator locator2;
        List<UiElement> list;
        String text2;
        Shot.Ok first2;
        String target2;
        Object elements;
        Locator locator3;
        Shot.Ok first3;
        Object objCapture2;
        Shot it2;
        Shot.Ok ok2;
        Shot.Ok second;
        C13401 c13402;
        int i;
        Object objClearForVision;
        List<UiElement> list2;
        int i2;
        Locator locator4;
        String target3;
        String text3;
        Shot.Missing it3;
        String locatePrompt;
        String confirmPrompt;
        Locator locator5;
        String str3;
        int i3;
        Object objAsk;
        Locator locator6;
        String text4;
        String locatePrompt2;
        Shot.Ok second2;
        String locatePrompt3;
        Box box;
        int x;
        String str4;
        int y;
        UiElement uiElementElementAt;
        UiElement occupant;
        int[] boxArr;
        String str5;
        String str6;
        Regex regex;
        String text5;
        String str7;
        Shot.Ok second3;
        String confirmPrompt2;
        Object objAsk2;
        UiElement occupant2;
        int y2;
        Regex regex2;
        int[] boxArr2;
        String text6;
        Box box2;
        String name;
        Locator locator7;
        boolean confirmed;
        int i4;
        Object objNothingToCheckAgainst;
        int x2;
        int i5;
        Locator locator8;
        boolean z;
        Box box3;
        String target4;
        String confirmPrompt3;
        String locatePrompt4;
        Shot.Ok second4;
        int i6;
        Locator locator9;
        int y3;
        int[] boxArr3;
        String str8;
        boolean z2;
        int y4;
        int i7;
        Shot.Ok second5;
        Object objSecondLook;
        int x3;
        int[] boxArr4;
        Box box4;
        int i8;
        Shot.Ok second6;
        String ref;
        String sid;
        String checkSeen;
        boolean z3;
        String str9;
        boolean again;
        if (continuation instanceof C13401) {
            c13401 = (C13401) continuation;
            if ((c13401.label & Integer.MIN_VALUE) != 0) {
                c13401.label -= Integer.MIN_VALUE;
            } else {
                c13401 = new C13401(continuation);
            }
        } else {
            c13401 = new C13401(continuation);
        }
        C13401 c13403 = c13401;
        Object $result = c13403.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13403.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                locator = this;
                text = str2;
                target = str;
                c13403.L$0 = locator;
                c13403.L$1 = target;
                c13403.L$2 = text;
                c13403.label = 1;
                objCapture = locator.capture(c13403);
                if (objCapture == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it = (Shot) objCapture;
                if (it instanceof Shot.Ok) {
                    ok = (Shot.Ok) it;
                } else {
                    ok = null;
                }
                if (ok == null) {
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it).asNotFound();
                }
                first = ok;
                if (text != null) {
                    c13403.L$0 = locator;
                    c13403.L$1 = target;
                    c13403.L$2 = text;
                    c13403.L$3 = first;
                    c13403.label = 2;
                    elements = locator.readElements(c13403);
                    if (elements == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    locator3 = locator;
                    first3 = first;
                    String str10 = text;
                    first2 = first3;
                    list = (List) elements;
                    locator2 = locator3;
                    target2 = target;
                    text2 = str10;
                } else {
                    locator2 = locator;
                    list = null;
                    String str11 = target;
                    text2 = text;
                    first2 = first;
                    target2 = str11;
                }
                c13403.L$0 = locator2;
                c13403.L$1 = target2;
                c13403.L$2 = text2;
                c13403.L$3 = first2;
                c13403.L$4 = list;
                c13403.label = 3;
                objCapture2 = locator2.capture(c13403);
                if (objCapture2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it2 = (Shot) objCapture2;
                if (it2 instanceof Shot.Ok) {
                    ok2 = (Shot.Ok) it2;
                } else {
                    ok2 = null;
                }
                if (ok2 == null) {
                    Intrinsics.checkNotNull(it2, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it2).asNotFound();
                }
                second = ok2;
                if (list != null) {
                    c13402 = c13403;
                    i = ImageOpsKt.hamming(first2.getHash(), second.getHash()) <= 8 ? 1 : 0;
                    if (text2 == null && i != 0) {
                        Intrinsics.checkNotNull(list);
                        UiElement hit = locator2.exactMatch(list, text2);
                        if (hit != null) {
                            List<Integer> bounds = hit.getBounds();
                            int x4 = locator2.mid(bounds.get(0).intValue(), bounds.get(2).intValue());
                            int y5 = locator2.mid(bounds.get(1).intValue(), bounds.get(3).intValue());
                            Pair<String, String> pairPut = locator2.registry.put(x4, y5, second.getHash());
                            return new LocateResult.Found(pairPut.component1(), pairPut.component2(), x4, y5, new int[]{bounds.get(0).intValue(), bounds.get(1).intValue(), bounds.get(2).intValue(), bounds.get(3).intValue()}, null, "elements", null, false, 256, null);
                        }
                    }
                    c13402.L$0 = locator2;
                    c13402.L$1 = target2;
                    c13402.L$2 = text2;
                    c13402.L$3 = list;
                    c13402.L$4 = second;
                    c13402.I$0 = i;
                    c13402.label = 4;
                    objClearForVision = locator2.clearForVision(c13402);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list;
                    i2 = i;
                    locator4 = locator2;
                    target3 = target2;
                    text3 = text2;
                    it3 = (Shot.Missing) objClearForVision;
                    if (it3 != null) {
                        return it3.asNotFound();
                    }
                    Pair prompts = LocatorKt.getPROMPTS();
                    locatePrompt = (String) prompts.component1();
                    confirmPrompt = (String) prompts.component2();
                    try {
                        VisionService visionService = locator4.vision;
                        if (text3 != null) {
                            try {
                                str3 = target3 + " (label: \"" + text3 + "\")";
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                locator5 = locator4;
                                return new LocateResult.NotFound("vision_unavailable", "Locating by sight failed this time. " + locator5.m.getNotFoundNext());
                            }
                        } else {
                            str3 = target3;
                        }
                        List<byte[]> listListOf = CollectionsKt.listOf(second.getPng());
                        c13402.L$0 = locator4;
                        c13402.L$1 = target3;
                        c13402.L$2 = text3;
                        c13402.L$3 = list2;
                        c13402.L$4 = second;
                        c13402.L$5 = locatePrompt;
                        c13402.L$6 = confirmPrompt;
                        c13402.L$7 = locator4;
                        c13402.I$0 = i2;
                        i3 = i2;
                        c13402.label = 5;
                        objAsk = visionService.ask(locatePrompt, str3, listListOf, c13402);
                        if (objAsk == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        locator6 = locator4;
                        text4 = confirmPrompt;
                        locatePrompt2 = locatePrompt;
                        String str12 = target3;
                        second2 = second;
                        locatePrompt3 = str12;
                        box = locator6.parseBox((String) objAsk);
                        if (box == null) {
                            return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                        }
                        if (text3 == null && box.getSeen() != null) {
                            if (locator4.disagree(box.getSeen(), text3)) {
                                return new LocateResult.NotFound("name_mismatch", "The closest match reads \"" + StringsKt.take(box.getSeen(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                            }
                        }
                        x = locator4.mid(box.getL(), box.getR());
                        str4 = "vision_unavailable";
                        y = locator4.mid(box.getT(), box.getB());
                        if (text3 != null || i3 == 0) {
                            uiElementElementAt = null;
                        } else {
                            Intrinsics.checkNotNull(list2);
                            uiElementElementAt = locator4.elementAt(list2, x, y);
                        }
                        occupant = uiElementElementAt;
                        if (occupant != null && !StringsKt.isBlank(occupant.getName())) {
                            name = occupant.getName();
                            Intrinsics.checkNotNull(text3);
                            if (locator4.disagree(name, text3)) {
                                return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                            }
                        }
                        boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                        try {
                            try {
                                byte[] framed = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                                regex = LocatorKt.YES;
                                VisionService visionService2 = locator4.vision;
                                String target5 = locatePrompt3;
                                text5 = text3;
                                str7 = "Locating by sight failed this time. ";
                                second3 = second2;
                                try {
                                    String strReplace$default = StringsKt.replace$default(text4, "{target}", target5, false, 4, (Object) null);
                                    List<byte[]> listListOf2 = CollectionsKt.listOf(framed);
                                    c13402.L$0 = locator4;
                                    confirmPrompt2 = target5;
                                    c13402.L$1 = confirmPrompt2;
                                    c13402.L$2 = text5;
                                    c13402.L$3 = second3;
                                    c13402.L$4 = locatePrompt2;
                                    c13402.L$5 = text4;
                                    c13402.L$6 = box;
                                    c13402.L$7 = occupant;
                                    c13402.L$8 = boxArr;
                                    c13402.L$9 = regex;
                                    c13402.I$0 = x;
                                    c13402.I$1 = y;
                                    c13402.label = 6;
                                    objAsk2 = visionService2.ask(strReplace$default, "Yes or no?", listListOf2, c13402);
                                    if (objAsk2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    occupant2 = occupant;
                                    y2 = y;
                                    regex2 = regex;
                                    boxArr2 = boxArr;
                                    text6 = text5;
                                    box2 = box;
                                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                                    if (!confirmed) {
                                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                                    }
                                    if (occupant2 == null) {
                                        i4 = 0;
                                    } else {
                                        if (StringsKt.isBlank(occupant2.getName())) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z) {
                                            i4 = 1;
                                        } else {
                                            i4 = 0;
                                        }
                                    }
                                    if (locator4.vision.getGroundingVerified() && i4 == 0) {
                                        c13402.L$0 = locator4;
                                        c13402.L$1 = confirmPrompt2;
                                        c13402.L$2 = text6;
                                        c13402.L$3 = second3;
                                        c13402.L$4 = locatePrompt2;
                                        c13402.L$5 = text4;
                                        c13402.L$6 = box2;
                                        c13402.L$7 = boxArr2;
                                        c13402.L$8 = null;
                                        c13402.L$9 = null;
                                        c13402.I$0 = x;
                                        c13402.I$1 = y2;
                                        c13402.I$2 = i4;
                                        c13402.label = 7;
                                        objNothingToCheckAgainst = locator4.nothingToCheckAgainst(text6, c13402);
                                        if (objNothingToCheckAgainst == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        x2 = x;
                                        Locator locator10 = locator4;
                                        i5 = i4;
                                        locator8 = locator10;
                                        x = x2;
                                        if (((Boolean) objNothingToCheckAgainst).booleanValue()) {
                                            box3 = box2;
                                            target4 = confirmPrompt2;
                                            confirmPrompt3 = text4;
                                            locatePrompt4 = locatePrompt2;
                                            second4 = second3;
                                            i6 = 1;
                                            locator9 = locator8;
                                            i4 = i5;
                                            y3 = y2;
                                            boxArr3 = boxArr2;
                                        } else {
                                            int i9 = i5;
                                            locator4 = locator8;
                                            i4 = i9;
                                            box3 = box2;
                                            target4 = confirmPrompt2;
                                            confirmPrompt3 = text4;
                                            locatePrompt4 = locatePrompt2;
                                            second4 = second3;
                                            i6 = 0;
                                            locator9 = locator4;
                                            y3 = y2;
                                            boxArr3 = boxArr2;
                                        }
                                    } else {
                                        box3 = box2;
                                        target4 = confirmPrompt2;
                                        confirmPrompt3 = text4;
                                        locatePrompt4 = locatePrompt2;
                                        second4 = second3;
                                        i6 = 0;
                                        locator9 = locator4;
                                        y3 = y2;
                                        boxArr3 = boxArr2;
                                    }
                                    if (locator9.vision.getGroundingVerified() && i4 == 0 && i6 == 0) {
                                        try {
                                            try {
                                                byte[] png = second4.getPng();
                                                c13402.L$0 = locator9;
                                                c13402.L$1 = second4;
                                                c13402.L$2 = box3;
                                                c13402.L$3 = boxArr3;
                                                c13402.L$4 = null;
                                                c13402.L$5 = null;
                                                c13402.L$6 = null;
                                                c13402.L$7 = null;
                                                c13402.L$8 = null;
                                                c13402.L$9 = null;
                                                c13402.I$0 = x;
                                                c13402.I$1 = y3;
                                                c13402.I$2 = i4;
                                                c13402.I$3 = i6;
                                                c13402.label = 8;
                                                int i10 = i6;
                                                str8 = null;
                                                Locator locator11 = locator9;
                                                Shot.Ok second7 = second4;
                                                z2 = true;
                                                try {
                                                    objSecondLook = locator9.secondLook(target4, text6, box3, png, locatePrompt4, confirmPrompt3, c13402);
                                                    if (objSecondLook == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    y4 = y3;
                                                    x3 = x;
                                                    boxArr4 = boxArr3;
                                                    box4 = box3;
                                                    locator9 = locator11;
                                                    i8 = i10;
                                                    second6 = second7;
                                                    try {
                                                        again = ((Boolean) objSecondLook).booleanValue();
                                                        if (!again) {
                                                            return new LocateResult.NotFound("unverified_grounding", locator9.m.getUncorroborated());
                                                        }
                                                        x = x3;
                                                        boxArr3 = boxArr4;
                                                        box3 = box4;
                                                        second5 = second6;
                                                        i7 = i8;
                                                    } catch (Exception e3) {
                                                        return new LocateResult.NotFound(str4, str7 + locator9.m.getNotFoundNext());
                                                    }
                                                } catch (Exception e4) {
                                                    locator9 = locator11;
                                                    return new LocateResult.NotFound(str4, str7 + locator9.m.getNotFoundNext());
                                                }
                                            } catch (Exception e5) {
                                            }
                                        } catch (CancellationException e6) {
                                            throw e6;
                                        }
                                    } else {
                                        str8 = null;
                                        z2 = true;
                                        y4 = y3;
                                        locator9 = locator9;
                                        i7 = i6;
                                        second5 = second4;
                                    }
                                    Pair<String, String> pairPut2 = locator9.registry.put(x, y4, second5.getHash());
                                    ref = pairPut2.component1();
                                    sid = pairPut2.component2();
                                    if (i7 != 0) {
                                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                                    }
                                    String seen = box3.getSeen();
                                    checkSeen = locator9.m.getCheckSeen();
                                    if (i4 != 0 || box3.getSeen() == null) {
                                        z3 = false;
                                    } else {
                                        z3 = z2;
                                    }
                                    if (z3) {
                                        str9 = str8;
                                    } else {
                                        str9 = checkSeen;
                                    }
                                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen, "vision", str9, false, 256, null);
                                } catch (Exception e7) {
                                    str6 = str4;
                                    str5 = str7;
                                    locator7 = locator4;
                                    return new LocateResult.NotFound(str6, str5 + locator7.m.getNotFoundNext());
                                }
                            } catch (Exception e8) {
                                str5 = "Locating by sight failed this time. ";
                                str6 = str4;
                                locator7 = locator4;
                                return new LocateResult.NotFound(str6, str5 + locator7.m.getNotFoundNext());
                            }
                        } catch (CancellationException e9) {
                            throw e9;
                        }
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        locator5 = locator4;
                    }
                    break;
                } else {
                    c13402 = c13403;
                }
                if (text2 == null) {
                }
                c13402.L$0 = locator2;
                c13402.L$1 = target2;
                c13402.L$2 = text2;
                c13402.L$3 = list;
                c13402.L$4 = second;
                c13402.I$0 = i;
                c13402.label = 4;
                objClearForVision = locator2.clearForVision(c13402);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                i2 = i;
                locator4 = locator2;
                target3 = target2;
                text3 = text2;
                it3 = (Shot.Missing) objClearForVision;
                if (it3 != null) {
                    return it3.asNotFound();
                }
                Pair prompts2 = LocatorKt.getPROMPTS();
                locatePrompt = (String) prompts2.component1();
                confirmPrompt = (String) prompts2.component2();
                VisionService visionService3 = locator4.vision;
                if (text3 != null) {
                    str3 = target3 + " (label: \"" + text3 + "\")";
                    break;
                } else {
                    str3 = target3;
                }
                List<byte[]> listListOf3 = CollectionsKt.listOf(second.getPng());
                c13402.L$0 = locator4;
                c13402.L$1 = target3;
                c13402.L$2 = text3;
                c13402.L$3 = list2;
                c13402.L$4 = second;
                c13402.L$5 = locatePrompt;
                c13402.L$6 = confirmPrompt;
                c13402.L$7 = locator4;
                c13402.I$0 = i2;
                i3 = i2;
                c13402.label = 5;
                objAsk = visionService3.ask(locatePrompt, str3, listListOf3, c13402);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator6 = locator4;
                text4 = confirmPrompt;
                locatePrompt2 = locatePrompt;
                String str13 = target3;
                second2 = second;
                locatePrompt3 = str13;
                box = locator6.parseBox((String) objAsk);
                if (box == null) {
                    return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                }
                if (text3 == null) {
                }
                x = locator4.mid(box.getL(), box.getR());
                str4 = "vision_unavailable";
                y = locator4.mid(box.getT(), box.getB());
                if (text3 != null) {
                    uiElementElementAt = null;
                } else {
                    uiElementElementAt = null;
                }
                occupant = uiElementElementAt;
                if (occupant != null) {
                    name = occupant.getName();
                    Intrinsics.checkNotNull(text3);
                    if (locator4.disagree(name, text3)) {
                        return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                    }
                }
                boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                byte[] framed2 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                regex = LocatorKt.YES;
                VisionService visionService4 = locator4.vision;
                String target6 = locatePrompt3;
                text5 = text3;
                str7 = "Locating by sight failed this time. ";
                second3 = second2;
                String strReplace$default2 = StringsKt.replace$default(text4, "{target}", target6, false, 4, (Object) null);
                List<byte[]> listListOf4 = CollectionsKt.listOf(framed2);
                c13402.L$0 = locator4;
                confirmPrompt2 = target6;
                c13402.L$1 = confirmPrompt2;
                c13402.L$2 = text5;
                c13402.L$3 = second3;
                c13402.L$4 = locatePrompt2;
                c13402.L$5 = text4;
                c13402.L$6 = box;
                c13402.L$7 = occupant;
                c13402.L$8 = boxArr;
                c13402.L$9 = regex;
                c13402.I$0 = x;
                c13402.I$1 = y;
                c13402.label = 6;
                objAsk2 = visionService4.ask(strReplace$default2, "Yes or no?", listListOf4, c13402);
                if (objAsk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                occupant2 = occupant;
                y2 = y;
                regex2 = regex;
                boxArr2 = boxArr;
                text6 = text5;
                box2 = box;
                confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                if (!confirmed) {
                    return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                }
                if (occupant2 == null) {
                    i4 = 0;
                } else {
                    if (StringsKt.isBlank(occupant2.getName())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (locator4.vision.getGroundingVerified()) {
                }
                box3 = box2;
                target4 = confirmPrompt2;
                confirmPrompt3 = text4;
                locatePrompt4 = locatePrompt2;
                second4 = second3;
                i6 = 0;
                locator9 = locator4;
                y3 = y2;
                boxArr3 = boxArr2;
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut3 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut3.component1();
                sid = pairPut3.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen2 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen2, "vision", str9, false, 256, null);
            case 1:
                String text7 = (String) c13403.L$2;
                String target7 = (String) c13403.L$1;
                Locator locator12 = (Locator) c13403.L$0;
                ResultKt.throwOnFailure($result);
                objCapture = $result;
                text = text7;
                locator = locator12;
                target = target7;
                it = (Shot) objCapture;
                if (it instanceof Shot.Ok) {
                    ok = (Shot.Ok) it;
                } else {
                    ok = null;
                }
                if (ok == null) {
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it).asNotFound();
                }
                first = ok;
                if (text != null) {
                    c13403.L$0 = locator;
                    c13403.L$1 = target;
                    c13403.L$2 = text;
                    c13403.L$3 = first;
                    c13403.label = 2;
                    elements = locator.readElements(c13403);
                    if (elements == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    locator3 = locator;
                    first3 = first;
                    String str14 = text;
                    first2 = first3;
                    list = (List) elements;
                    locator2 = locator3;
                    target2 = target;
                    text2 = str14;
                } else {
                    locator2 = locator;
                    list = null;
                    String str15 = target;
                    text2 = text;
                    first2 = first;
                    target2 = str15;
                }
                c13403.L$0 = locator2;
                c13403.L$1 = target2;
                c13403.L$2 = text2;
                c13403.L$3 = first2;
                c13403.L$4 = list;
                c13403.label = 3;
                objCapture2 = locator2.capture(c13403);
                if (objCapture2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it2 = (Shot) objCapture2;
                if (it2 instanceof Shot.Ok) {
                    ok2 = (Shot.Ok) it2;
                } else {
                    ok2 = null;
                }
                if (ok2 == null) {
                    Intrinsics.checkNotNull(it2, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it2).asNotFound();
                }
                second = ok2;
                if (list != null) {
                    c13402 = c13403;
                    if (ImageOpsKt.hamming(first2.getHash(), second.getHash()) <= 8) {
                    }
                    if (text2 == null) {
                    }
                    c13402.L$0 = locator2;
                    c13402.L$1 = target2;
                    c13402.L$2 = text2;
                    c13402.L$3 = list;
                    c13402.L$4 = second;
                    c13402.I$0 = i;
                    c13402.label = 4;
                    objClearForVision = locator2.clearForVision(c13402);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list;
                    i2 = i;
                    locator4 = locator2;
                    target3 = target2;
                    text3 = text2;
                    it3 = (Shot.Missing) objClearForVision;
                    if (it3 != null) {
                        return it3.asNotFound();
                    }
                    Pair prompts3 = LocatorKt.getPROMPTS();
                    locatePrompt = (String) prompts3.component1();
                    confirmPrompt = (String) prompts3.component2();
                    VisionService visionService5 = locator4.vision;
                    if (text3 != null) {
                        str3 = target3 + " (label: \"" + text3 + "\")";
                        break;
                    } else {
                        str3 = target3;
                    }
                    List<byte[]> listListOf5 = CollectionsKt.listOf(second.getPng());
                    c13402.L$0 = locator4;
                    c13402.L$1 = target3;
                    c13402.L$2 = text3;
                    c13402.L$3 = list2;
                    c13402.L$4 = second;
                    c13402.L$5 = locatePrompt;
                    c13402.L$6 = confirmPrompt;
                    c13402.L$7 = locator4;
                    c13402.I$0 = i2;
                    i3 = i2;
                    c13402.label = 5;
                    objAsk = visionService5.ask(locatePrompt, str3, listListOf5, c13402);
                    if (objAsk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    locator6 = locator4;
                    text4 = confirmPrompt;
                    locatePrompt2 = locatePrompt;
                    String str16 = target3;
                    second2 = second;
                    locatePrompt3 = str16;
                    box = locator6.parseBox((String) objAsk);
                    if (box == null) {
                        return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                    }
                    if (text3 == null) {
                    }
                    x = locator4.mid(box.getL(), box.getR());
                    str4 = "vision_unavailable";
                    y = locator4.mid(box.getT(), box.getB());
                    if (text3 != null) {
                        uiElementElementAt = null;
                    } else {
                        uiElementElementAt = null;
                    }
                    occupant = uiElementElementAt;
                    if (occupant != null) {
                        name = occupant.getName();
                        Intrinsics.checkNotNull(text3);
                        if (locator4.disagree(name, text3)) {
                            return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                        }
                    }
                    boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                    byte[] framed3 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                    regex = LocatorKt.YES;
                    VisionService visionService6 = locator4.vision;
                    String target8 = locatePrompt3;
                    text5 = text3;
                    str7 = "Locating by sight failed this time. ";
                    second3 = second2;
                    String strReplace$default3 = StringsKt.replace$default(text4, "{target}", target8, false, 4, (Object) null);
                    List<byte[]> listListOf6 = CollectionsKt.listOf(framed3);
                    c13402.L$0 = locator4;
                    confirmPrompt2 = target8;
                    c13402.L$1 = confirmPrompt2;
                    c13402.L$2 = text5;
                    c13402.L$3 = second3;
                    c13402.L$4 = locatePrompt2;
                    c13402.L$5 = text4;
                    c13402.L$6 = box;
                    c13402.L$7 = occupant;
                    c13402.L$8 = boxArr;
                    c13402.L$9 = regex;
                    c13402.I$0 = x;
                    c13402.I$1 = y;
                    c13402.label = 6;
                    objAsk2 = visionService6.ask(strReplace$default3, "Yes or no?", listListOf6, c13402);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    occupant2 = occupant;
                    y2 = y;
                    regex2 = regex;
                    boxArr2 = boxArr;
                    text6 = text5;
                    box2 = box;
                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                    if (!confirmed) {
                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                    }
                    if (occupant2 == null) {
                        i4 = 0;
                    } else {
                        if (StringsKt.isBlank(occupant2.getName())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (locator4.vision.getGroundingVerified()) {
                    }
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                    if (locator9.vision.getGroundingVerified()) {
                    }
                    str8 = null;
                    z2 = true;
                    y4 = y3;
                    locator9 = locator9;
                    i7 = i6;
                    second5 = second4;
                    Pair<String, String> pairPut4 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut4.component1();
                    sid = pairPut4.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen3 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen3, "vision", str9, false, 256, null);
                }
                c13402 = c13403;
                if (text2 == null) {
                }
                c13402.L$0 = locator2;
                c13402.L$1 = target2;
                c13402.L$2 = text2;
                c13402.L$3 = list;
                c13402.L$4 = second;
                c13402.I$0 = i;
                c13402.label = 4;
                objClearForVision = locator2.clearForVision(c13402);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                i2 = i;
                locator4 = locator2;
                target3 = target2;
                text3 = text2;
                it3 = (Shot.Missing) objClearForVision;
                if (it3 != null) {
                    return it3.asNotFound();
                }
                Pair prompts4 = LocatorKt.getPROMPTS();
                locatePrompt = (String) prompts4.component1();
                confirmPrompt = (String) prompts4.component2();
                VisionService visionService7 = locator4.vision;
                if (text3 != null) {
                    str3 = target3 + " (label: \"" + text3 + "\")";
                    break;
                } else {
                    str3 = target3;
                }
                List<byte[]> listListOf7 = CollectionsKt.listOf(second.getPng());
                c13402.L$0 = locator4;
                c13402.L$1 = target3;
                c13402.L$2 = text3;
                c13402.L$3 = list2;
                c13402.L$4 = second;
                c13402.L$5 = locatePrompt;
                c13402.L$6 = confirmPrompt;
                c13402.L$7 = locator4;
                c13402.I$0 = i2;
                i3 = i2;
                c13402.label = 5;
                objAsk = visionService7.ask(locatePrompt, str3, listListOf7, c13402);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator6 = locator4;
                text4 = confirmPrompt;
                locatePrompt2 = locatePrompt;
                String str17 = target3;
                second2 = second;
                locatePrompt3 = str17;
                box = locator6.parseBox((String) objAsk);
                if (box == null) {
                    return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                }
                if (text3 == null) {
                }
                x = locator4.mid(box.getL(), box.getR());
                str4 = "vision_unavailable";
                y = locator4.mid(box.getT(), box.getB());
                if (text3 != null) {
                    uiElementElementAt = null;
                } else {
                    uiElementElementAt = null;
                }
                occupant = uiElementElementAt;
                if (occupant != null) {
                    name = occupant.getName();
                    Intrinsics.checkNotNull(text3);
                    if (locator4.disagree(name, text3)) {
                        return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                    }
                }
                boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                byte[] framed4 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                regex = LocatorKt.YES;
                VisionService visionService8 = locator4.vision;
                String target9 = locatePrompt3;
                text5 = text3;
                str7 = "Locating by sight failed this time. ";
                second3 = second2;
                String strReplace$default4 = StringsKt.replace$default(text4, "{target}", target9, false, 4, (Object) null);
                List<byte[]> listListOf8 = CollectionsKt.listOf(framed4);
                c13402.L$0 = locator4;
                confirmPrompt2 = target9;
                c13402.L$1 = confirmPrompt2;
                c13402.L$2 = text5;
                c13402.L$3 = second3;
                c13402.L$4 = locatePrompt2;
                c13402.L$5 = text4;
                c13402.L$6 = box;
                c13402.L$7 = occupant;
                c13402.L$8 = boxArr;
                c13402.L$9 = regex;
                c13402.I$0 = x;
                c13402.I$1 = y;
                c13402.label = 6;
                objAsk2 = visionService8.ask(strReplace$default4, "Yes or no?", listListOf8, c13402);
                if (objAsk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                occupant2 = occupant;
                y2 = y;
                regex2 = regex;
                boxArr2 = boxArr;
                text6 = text5;
                box2 = box;
                confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                if (!confirmed) {
                    return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                }
                if (occupant2 == null) {
                    i4 = 0;
                } else {
                    if (StringsKt.isBlank(occupant2.getName())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (locator4.vision.getGroundingVerified()) {
                }
                box3 = box2;
                target4 = confirmPrompt2;
                confirmPrompt3 = text4;
                locatePrompt4 = locatePrompt2;
                second4 = second3;
                i6 = 0;
                locator9 = locator4;
                y3 = y2;
                boxArr3 = boxArr2;
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut5 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut5.component1();
                sid = pairPut5.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen4 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen4, "vision", str9, false, 256, null);
            case 2:
                first3 = (Shot.Ok) c13403.L$3;
                text = (String) c13403.L$2;
                target = (String) c13403.L$1;
                locator3 = (Locator) c13403.L$0;
                ResultKt.throwOnFailure($result);
                elements = $result;
                String str18 = text;
                first2 = first3;
                list = (List) elements;
                locator2 = locator3;
                target2 = target;
                text2 = str18;
                c13403.L$0 = locator2;
                c13403.L$1 = target2;
                c13403.L$2 = text2;
                c13403.L$3 = first2;
                c13403.L$4 = list;
                c13403.label = 3;
                objCapture2 = locator2.capture(c13403);
                if (objCapture2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it2 = (Shot) objCapture2;
                if (it2 instanceof Shot.Ok) {
                    ok2 = (Shot.Ok) it2;
                } else {
                    ok2 = null;
                }
                if (ok2 == null) {
                    Intrinsics.checkNotNull(it2, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it2).asNotFound();
                }
                second = ok2;
                if (list != null) {
                    c13402 = c13403;
                    if (ImageOpsKt.hamming(first2.getHash(), second.getHash()) <= 8) {
                    }
                    if (text2 == null) {
                    }
                    c13402.L$0 = locator2;
                    c13402.L$1 = target2;
                    c13402.L$2 = text2;
                    c13402.L$3 = list;
                    c13402.L$4 = second;
                    c13402.I$0 = i;
                    c13402.label = 4;
                    objClearForVision = locator2.clearForVision(c13402);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list;
                    i2 = i;
                    locator4 = locator2;
                    target3 = target2;
                    text3 = text2;
                    it3 = (Shot.Missing) objClearForVision;
                    if (it3 != null) {
                        return it3.asNotFound();
                    }
                    Pair prompts5 = LocatorKt.getPROMPTS();
                    locatePrompt = (String) prompts5.component1();
                    confirmPrompt = (String) prompts5.component2();
                    VisionService visionService9 = locator4.vision;
                    if (text3 != null) {
                        str3 = target3 + " (label: \"" + text3 + "\")";
                        break;
                    } else {
                        str3 = target3;
                    }
                    List<byte[]> listListOf9 = CollectionsKt.listOf(second.getPng());
                    c13402.L$0 = locator4;
                    c13402.L$1 = target3;
                    c13402.L$2 = text3;
                    c13402.L$3 = list2;
                    c13402.L$4 = second;
                    c13402.L$5 = locatePrompt;
                    c13402.L$6 = confirmPrompt;
                    c13402.L$7 = locator4;
                    c13402.I$0 = i2;
                    i3 = i2;
                    c13402.label = 5;
                    objAsk = visionService9.ask(locatePrompt, str3, listListOf9, c13402);
                    if (objAsk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    locator6 = locator4;
                    text4 = confirmPrompt;
                    locatePrompt2 = locatePrompt;
                    String str19 = target3;
                    second2 = second;
                    locatePrompt3 = str19;
                    box = locator6.parseBox((String) objAsk);
                    if (box == null) {
                        return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                    }
                    if (text3 == null) {
                    }
                    x = locator4.mid(box.getL(), box.getR());
                    str4 = "vision_unavailable";
                    y = locator4.mid(box.getT(), box.getB());
                    if (text3 != null) {
                        uiElementElementAt = null;
                    } else {
                        uiElementElementAt = null;
                    }
                    occupant = uiElementElementAt;
                    if (occupant != null) {
                        name = occupant.getName();
                        Intrinsics.checkNotNull(text3);
                        if (locator4.disagree(name, text3)) {
                            return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                        }
                    }
                    boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                    byte[] framed5 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                    regex = LocatorKt.YES;
                    VisionService visionService10 = locator4.vision;
                    String target10 = locatePrompt3;
                    text5 = text3;
                    str7 = "Locating by sight failed this time. ";
                    second3 = second2;
                    String strReplace$default5 = StringsKt.replace$default(text4, "{target}", target10, false, 4, (Object) null);
                    List<byte[]> listListOf10 = CollectionsKt.listOf(framed5);
                    c13402.L$0 = locator4;
                    confirmPrompt2 = target10;
                    c13402.L$1 = confirmPrompt2;
                    c13402.L$2 = text5;
                    c13402.L$3 = second3;
                    c13402.L$4 = locatePrompt2;
                    c13402.L$5 = text4;
                    c13402.L$6 = box;
                    c13402.L$7 = occupant;
                    c13402.L$8 = boxArr;
                    c13402.L$9 = regex;
                    c13402.I$0 = x;
                    c13402.I$1 = y;
                    c13402.label = 6;
                    objAsk2 = visionService10.ask(strReplace$default5, "Yes or no?", listListOf10, c13402);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    occupant2 = occupant;
                    y2 = y;
                    regex2 = regex;
                    boxArr2 = boxArr;
                    text6 = text5;
                    box2 = box;
                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                    if (!confirmed) {
                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                    }
                    if (occupant2 == null) {
                        i4 = 0;
                    } else {
                        if (StringsKt.isBlank(occupant2.getName())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (locator4.vision.getGroundingVerified()) {
                    }
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                    if (locator9.vision.getGroundingVerified()) {
                    }
                    str8 = null;
                    z2 = true;
                    y4 = y3;
                    locator9 = locator9;
                    i7 = i6;
                    second5 = second4;
                    Pair<String, String> pairPut6 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut6.component1();
                    sid = pairPut6.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen5 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen5, "vision", str9, false, 256, null);
                }
                c13402 = c13403;
                if (text2 == null) {
                }
                c13402.L$0 = locator2;
                c13402.L$1 = target2;
                c13402.L$2 = text2;
                c13402.L$3 = list;
                c13402.L$4 = second;
                c13402.I$0 = i;
                c13402.label = 4;
                objClearForVision = locator2.clearForVision(c13402);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                i2 = i;
                locator4 = locator2;
                target3 = target2;
                text3 = text2;
                it3 = (Shot.Missing) objClearForVision;
                if (it3 != null) {
                    return it3.asNotFound();
                }
                Pair prompts6 = LocatorKt.getPROMPTS();
                locatePrompt = (String) prompts6.component1();
                confirmPrompt = (String) prompts6.component2();
                VisionService visionService11 = locator4.vision;
                if (text3 != null) {
                    str3 = target3 + " (label: \"" + text3 + "\")";
                    break;
                } else {
                    str3 = target3;
                }
                List<byte[]> listListOf11 = CollectionsKt.listOf(second.getPng());
                c13402.L$0 = locator4;
                c13402.L$1 = target3;
                c13402.L$2 = text3;
                c13402.L$3 = list2;
                c13402.L$4 = second;
                c13402.L$5 = locatePrompt;
                c13402.L$6 = confirmPrompt;
                c13402.L$7 = locator4;
                c13402.I$0 = i2;
                i3 = i2;
                c13402.label = 5;
                objAsk = visionService11.ask(locatePrompt, str3, listListOf11, c13402);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator6 = locator4;
                text4 = confirmPrompt;
                locatePrompt2 = locatePrompt;
                String str110 = target3;
                second2 = second;
                locatePrompt3 = str110;
                box = locator6.parseBox((String) objAsk);
                if (box == null) {
                    return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                }
                if (text3 == null) {
                }
                x = locator4.mid(box.getL(), box.getR());
                str4 = "vision_unavailable";
                y = locator4.mid(box.getT(), box.getB());
                if (text3 != null) {
                    uiElementElementAt = null;
                } else {
                    uiElementElementAt = null;
                }
                occupant = uiElementElementAt;
                if (occupant != null) {
                    name = occupant.getName();
                    Intrinsics.checkNotNull(text3);
                    if (locator4.disagree(name, text3)) {
                        return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                    }
                }
                boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                byte[] framed6 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                regex = LocatorKt.YES;
                VisionService visionService12 = locator4.vision;
                String target11 = locatePrompt3;
                text5 = text3;
                str7 = "Locating by sight failed this time. ";
                second3 = second2;
                String strReplace$default6 = StringsKt.replace$default(text4, "{target}", target11, false, 4, (Object) null);
                List<byte[]> listListOf12 = CollectionsKt.listOf(framed6);
                c13402.L$0 = locator4;
                confirmPrompt2 = target11;
                c13402.L$1 = confirmPrompt2;
                c13402.L$2 = text5;
                c13402.L$3 = second3;
                c13402.L$4 = locatePrompt2;
                c13402.L$5 = text4;
                c13402.L$6 = box;
                c13402.L$7 = occupant;
                c13402.L$8 = boxArr;
                c13402.L$9 = regex;
                c13402.I$0 = x;
                c13402.I$1 = y;
                c13402.label = 6;
                objAsk2 = visionService12.ask(strReplace$default6, "Yes or no?", listListOf12, c13402);
                if (objAsk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                occupant2 = occupant;
                y2 = y;
                regex2 = regex;
                boxArr2 = boxArr;
                text6 = text5;
                box2 = box;
                confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                if (!confirmed) {
                    return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                }
                if (occupant2 == null) {
                    i4 = 0;
                } else {
                    if (StringsKt.isBlank(occupant2.getName())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (locator4.vision.getGroundingVerified()) {
                }
                box3 = box2;
                target4 = confirmPrompt2;
                confirmPrompt3 = text4;
                locatePrompt4 = locatePrompt2;
                second4 = second3;
                i6 = 0;
                locator9 = locator4;
                y3 = y2;
                boxArr3 = boxArr2;
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut7 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut7.component1();
                sid = pairPut7.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen6 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen6, "vision", str9, false, 256, null);
            case 3:
                list = (List) c13403.L$4;
                first2 = (Shot.Ok) c13403.L$3;
                text2 = (String) c13403.L$2;
                target2 = (String) c13403.L$1;
                locator2 = (Locator) c13403.L$0;
                ResultKt.throwOnFailure($result);
                objCapture2 = $result;
                it2 = (Shot) objCapture2;
                if (it2 instanceof Shot.Ok) {
                    ok2 = (Shot.Ok) it2;
                } else {
                    ok2 = null;
                }
                if (ok2 == null) {
                    Intrinsics.checkNotNull(it2, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) it2).asNotFound();
                }
                second = ok2;
                if (list != null) {
                    c13402 = c13403;
                    if (ImageOpsKt.hamming(first2.getHash(), second.getHash()) <= 8) {
                    }
                    if (text2 == null) {
                    }
                    c13402.L$0 = locator2;
                    c13402.L$1 = target2;
                    c13402.L$2 = text2;
                    c13402.L$3 = list;
                    c13402.L$4 = second;
                    c13402.I$0 = i;
                    c13402.label = 4;
                    objClearForVision = locator2.clearForVision(c13402);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list;
                    i2 = i;
                    locator4 = locator2;
                    target3 = target2;
                    text3 = text2;
                    it3 = (Shot.Missing) objClearForVision;
                    if (it3 != null) {
                        return it3.asNotFound();
                    }
                    Pair prompts7 = LocatorKt.getPROMPTS();
                    locatePrompt = (String) prompts7.component1();
                    confirmPrompt = (String) prompts7.component2();
                    VisionService visionService13 = locator4.vision;
                    if (text3 != null) {
                        str3 = target3 + " (label: \"" + text3 + "\")";
                        break;
                    } else {
                        str3 = target3;
                    }
                    List<byte[]> listListOf13 = CollectionsKt.listOf(second.getPng());
                    c13402.L$0 = locator4;
                    c13402.L$1 = target3;
                    c13402.L$2 = text3;
                    c13402.L$3 = list2;
                    c13402.L$4 = second;
                    c13402.L$5 = locatePrompt;
                    c13402.L$6 = confirmPrompt;
                    c13402.L$7 = locator4;
                    c13402.I$0 = i2;
                    i3 = i2;
                    c13402.label = 5;
                    objAsk = visionService13.ask(locatePrompt, str3, listListOf13, c13402);
                    if (objAsk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    locator6 = locator4;
                    text4 = confirmPrompt;
                    locatePrompt2 = locatePrompt;
                    String str111 = target3;
                    second2 = second;
                    locatePrompt3 = str111;
                    box = locator6.parseBox((String) objAsk);
                    if (box == null) {
                        return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                    }
                    if (text3 == null) {
                    }
                    x = locator4.mid(box.getL(), box.getR());
                    str4 = "vision_unavailable";
                    y = locator4.mid(box.getT(), box.getB());
                    if (text3 != null) {
                        uiElementElementAt = null;
                    } else {
                        uiElementElementAt = null;
                    }
                    occupant = uiElementElementAt;
                    if (occupant != null) {
                        name = occupant.getName();
                        Intrinsics.checkNotNull(text3);
                        if (locator4.disagree(name, text3)) {
                            return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                        }
                    }
                    boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                    byte[] framed7 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                    regex = LocatorKt.YES;
                    VisionService visionService14 = locator4.vision;
                    String target12 = locatePrompt3;
                    text5 = text3;
                    str7 = "Locating by sight failed this time. ";
                    second3 = second2;
                    String strReplace$default7 = StringsKt.replace$default(text4, "{target}", target12, false, 4, (Object) null);
                    List<byte[]> listListOf14 = CollectionsKt.listOf(framed7);
                    c13402.L$0 = locator4;
                    confirmPrompt2 = target12;
                    c13402.L$1 = confirmPrompt2;
                    c13402.L$2 = text5;
                    c13402.L$3 = second3;
                    c13402.L$4 = locatePrompt2;
                    c13402.L$5 = text4;
                    c13402.L$6 = box;
                    c13402.L$7 = occupant;
                    c13402.L$8 = boxArr;
                    c13402.L$9 = regex;
                    c13402.I$0 = x;
                    c13402.I$1 = y;
                    c13402.label = 6;
                    objAsk2 = visionService14.ask(strReplace$default7, "Yes or no?", listListOf14, c13402);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    occupant2 = occupant;
                    y2 = y;
                    regex2 = regex;
                    boxArr2 = boxArr;
                    text6 = text5;
                    box2 = box;
                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                    if (!confirmed) {
                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                    }
                    if (occupant2 == null) {
                        i4 = 0;
                    } else {
                        if (StringsKt.isBlank(occupant2.getName())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (locator4.vision.getGroundingVerified()) {
                    }
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                    if (locator9.vision.getGroundingVerified()) {
                    }
                    str8 = null;
                    z2 = true;
                    y4 = y3;
                    locator9 = locator9;
                    i7 = i6;
                    second5 = second4;
                    Pair<String, String> pairPut8 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut8.component1();
                    sid = pairPut8.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen7 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen7, "vision", str9, false, 256, null);
                }
                c13402 = c13403;
                if (text2 == null) {
                }
                c13402.L$0 = locator2;
                c13402.L$1 = target2;
                c13402.L$2 = text2;
                c13402.L$3 = list;
                c13402.L$4 = second;
                c13402.I$0 = i;
                c13402.label = 4;
                objClearForVision = locator2.clearForVision(c13402);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                i2 = i;
                locator4 = locator2;
                target3 = target2;
                text3 = text2;
                it3 = (Shot.Missing) objClearForVision;
                if (it3 != null) {
                    return it3.asNotFound();
                }
                Pair prompts8 = LocatorKt.getPROMPTS();
                locatePrompt = (String) prompts8.component1();
                confirmPrompt = (String) prompts8.component2();
                VisionService visionService15 = locator4.vision;
                if (text3 != null) {
                    str3 = target3 + " (label: \"" + text3 + "\")";
                    break;
                } else {
                    str3 = target3;
                }
                List<byte[]> listListOf15 = CollectionsKt.listOf(second.getPng());
                c13402.L$0 = locator4;
                c13402.L$1 = target3;
                c13402.L$2 = text3;
                c13402.L$3 = list2;
                c13402.L$4 = second;
                c13402.L$5 = locatePrompt;
                c13402.L$6 = confirmPrompt;
                c13402.L$7 = locator4;
                c13402.I$0 = i2;
                i3 = i2;
                c13402.label = 5;
                objAsk = visionService15.ask(locatePrompt, str3, listListOf15, c13402);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator6 = locator4;
                text4 = confirmPrompt;
                locatePrompt2 = locatePrompt;
                String str112 = target3;
                second2 = second;
                locatePrompt3 = str112;
                box = locator6.parseBox((String) objAsk);
                if (box == null) {
                    return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                }
                if (text3 == null) {
                }
                x = locator4.mid(box.getL(), box.getR());
                str4 = "vision_unavailable";
                y = locator4.mid(box.getT(), box.getB());
                if (text3 != null) {
                    uiElementElementAt = null;
                } else {
                    uiElementElementAt = null;
                }
                occupant = uiElementElementAt;
                if (occupant != null) {
                    name = occupant.getName();
                    Intrinsics.checkNotNull(text3);
                    if (locator4.disagree(name, text3)) {
                        return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                    }
                }
                boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                byte[] framed8 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                regex = LocatorKt.YES;
                VisionService visionService16 = locator4.vision;
                String target13 = locatePrompt3;
                text5 = text3;
                str7 = "Locating by sight failed this time. ";
                second3 = second2;
                String strReplace$default8 = StringsKt.replace$default(text4, "{target}", target13, false, 4, (Object) null);
                List<byte[]> listListOf16 = CollectionsKt.listOf(framed8);
                c13402.L$0 = locator4;
                confirmPrompt2 = target13;
                c13402.L$1 = confirmPrompt2;
                c13402.L$2 = text5;
                c13402.L$3 = second3;
                c13402.L$4 = locatePrompt2;
                c13402.L$5 = text4;
                c13402.L$6 = box;
                c13402.L$7 = occupant;
                c13402.L$8 = boxArr;
                c13402.L$9 = regex;
                c13402.I$0 = x;
                c13402.I$1 = y;
                c13402.label = 6;
                objAsk2 = visionService16.ask(strReplace$default8, "Yes or no?", listListOf16, c13402);
                if (objAsk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                occupant2 = occupant;
                y2 = y;
                regex2 = regex;
                boxArr2 = boxArr;
                text6 = text5;
                box2 = box;
                confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                if (!confirmed) {
                    return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                }
                if (occupant2 == null) {
                    i4 = 0;
                } else {
                    if (StringsKt.isBlank(occupant2.getName())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (locator4.vision.getGroundingVerified()) {
                }
                box3 = box2;
                target4 = confirmPrompt2;
                confirmPrompt3 = text4;
                locatePrompt4 = locatePrompt2;
                second4 = second3;
                i6 = 0;
                locator9 = locator4;
                y3 = y2;
                boxArr3 = boxArr2;
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut9 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut9.component1();
                sid = pairPut9.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen8 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen8, "vision", str9, false, 256, null);
            case 4:
                i2 = c13403.I$0;
                Shot.Ok second8 = (Shot.Ok) c13403.L$4;
                List<UiElement> list3 = (List) c13403.L$3;
                String text8 = (String) c13403.L$2;
                String target14 = (String) c13403.L$1;
                Locator locator13 = (Locator) c13403.L$0;
                ResultKt.throwOnFailure($result);
                text3 = text8;
                target3 = target14;
                c13402 = c13403;
                objClearForVision = $result;
                second = second8;
                locator4 = locator13;
                list2 = list3;
                it3 = (Shot.Missing) objClearForVision;
                if (it3 != null) {
                    return it3.asNotFound();
                }
                Pair prompts9 = LocatorKt.getPROMPTS();
                locatePrompt = (String) prompts9.component1();
                confirmPrompt = (String) prompts9.component2();
                VisionService visionService17 = locator4.vision;
                if (text3 != null) {
                    str3 = target3 + " (label: \"" + text3 + "\")";
                    break;
                } else {
                    str3 = target3;
                }
                List<byte[]> listListOf17 = CollectionsKt.listOf(second.getPng());
                c13402.L$0 = locator4;
                c13402.L$1 = target3;
                c13402.L$2 = text3;
                c13402.L$3 = list2;
                c13402.L$4 = second;
                c13402.L$5 = locatePrompt;
                c13402.L$6 = confirmPrompt;
                c13402.L$7 = locator4;
                c13402.I$0 = i2;
                i3 = i2;
                c13402.label = 5;
                objAsk = visionService17.ask(locatePrompt, str3, listListOf17, c13402);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator6 = locator4;
                text4 = confirmPrompt;
                locatePrompt2 = locatePrompt;
                String str113 = target3;
                second2 = second;
                locatePrompt3 = str113;
                box = locator6.parseBox((String) objAsk);
                if (box == null) {
                    return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                }
                if (text3 == null) {
                }
                x = locator4.mid(box.getL(), box.getR());
                str4 = "vision_unavailable";
                y = locator4.mid(box.getT(), box.getB());
                if (text3 != null) {
                    uiElementElementAt = null;
                } else {
                    uiElementElementAt = null;
                }
                occupant = uiElementElementAt;
                if (occupant != null) {
                    name = occupant.getName();
                    Intrinsics.checkNotNull(text3);
                    if (locator4.disagree(name, text3)) {
                        return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                    }
                }
                boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                byte[] framed9 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                regex = LocatorKt.YES;
                VisionService visionService18 = locator4.vision;
                String target15 = locatePrompt3;
                text5 = text3;
                str7 = "Locating by sight failed this time. ";
                second3 = second2;
                String strReplace$default9 = StringsKt.replace$default(text4, "{target}", target15, false, 4, (Object) null);
                List<byte[]> listListOf18 = CollectionsKt.listOf(framed9);
                c13402.L$0 = locator4;
                confirmPrompt2 = target15;
                c13402.L$1 = confirmPrompt2;
                c13402.L$2 = text5;
                c13402.L$3 = second3;
                c13402.L$4 = locatePrompt2;
                c13402.L$5 = text4;
                c13402.L$6 = box;
                c13402.L$7 = occupant;
                c13402.L$8 = boxArr;
                c13402.L$9 = regex;
                c13402.I$0 = x;
                c13402.I$1 = y;
                c13402.label = 6;
                objAsk2 = visionService18.ask(strReplace$default9, "Yes or no?", listListOf18, c13402);
                if (objAsk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                occupant2 = occupant;
                y2 = y;
                regex2 = regex;
                boxArr2 = boxArr;
                text6 = text5;
                box2 = box;
                confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                if (!confirmed) {
                    return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                }
                if (occupant2 == null) {
                    i4 = 0;
                } else {
                    if (StringsKt.isBlank(occupant2.getName())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (locator4.vision.getGroundingVerified()) {
                }
                box3 = box2;
                target4 = confirmPrompt2;
                confirmPrompt3 = text4;
                locatePrompt4 = locatePrompt2;
                second4 = second3;
                i6 = 0;
                locator9 = locator4;
                y3 = y2;
                boxArr3 = boxArr2;
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut10 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut10.component1();
                sid = pairPut10.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen9 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen9, "vision", str9, false, 256, null);
            case 5:
                int i11 = c13403.I$0;
                Locator locator14 = (Locator) c13403.L$7;
                String confirmPrompt4 = (String) c13403.L$6;
                String locatePrompt5 = (String) c13403.L$5;
                Shot.Ok second9 = (Shot.Ok) c13403.L$4;
                list2 = (List) c13403.L$3;
                text3 = (String) c13403.L$2;
                String target16 = (String) c13403.L$1;
                locator5 = (Locator) c13403.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    i3 = i11;
                    locator6 = locator14;
                    locator4 = locator5;
                    c13402 = c13403;
                    objAsk = $result;
                    text4 = confirmPrompt4;
                    locatePrompt2 = locatePrompt5;
                    locatePrompt3 = target16;
                    second2 = second9;
                    box = locator6.parseBox((String) objAsk);
                    if (box == null) {
                        return new LocateResult.NotFound("not_found", "The described element was not found on the screen. " + locator4.m.getNotFoundNext());
                    }
                    if (text3 == null) {
                    }
                    x = locator4.mid(box.getL(), box.getR());
                    str4 = "vision_unavailable";
                    y = locator4.mid(box.getT(), box.getB());
                    if (text3 != null) {
                        uiElementElementAt = null;
                    } else {
                        uiElementElementAt = null;
                    }
                    occupant = uiElementElementAt;
                    if (occupant != null) {
                        name = occupant.getName();
                        Intrinsics.checkNotNull(text3);
                        if (locator4.disagree(name, text3)) {
                            return new LocateResult.NotFound("name_mismatch", "The spot that looked like it is labelled \"" + StringsKt.take(occupant.getName(), 40) + "\", not \"" + text3 + "\", so it was not used. " + locator4.m.getNotFoundNext());
                        }
                    }
                    boxArr = new int[]{box.getL(), box.getT(), box.getR(), box.getB()};
                    byte[] framed10 = ImageOps.DefaultImpls.drawFrame$default(locator4.vision.getOps(), second2.getPng(), boxArr, 0, 0, 12, null);
                    regex = LocatorKt.YES;
                    VisionService visionService19 = locator4.vision;
                    String target17 = locatePrompt3;
                    text5 = text3;
                    str7 = "Locating by sight failed this time. ";
                    second3 = second2;
                    String strReplace$default10 = StringsKt.replace$default(text4, "{target}", target17, false, 4, (Object) null);
                    List<byte[]> listListOf19 = CollectionsKt.listOf(framed10);
                    c13402.L$0 = locator4;
                    confirmPrompt2 = target17;
                    c13402.L$1 = confirmPrompt2;
                    c13402.L$2 = text5;
                    c13402.L$3 = second3;
                    c13402.L$4 = locatePrompt2;
                    c13402.L$5 = text4;
                    c13402.L$6 = box;
                    c13402.L$7 = occupant;
                    c13402.L$8 = boxArr;
                    c13402.L$9 = regex;
                    c13402.I$0 = x;
                    c13402.I$1 = y;
                    c13402.label = 6;
                    objAsk2 = visionService19.ask(strReplace$default10, "Yes or no?", listListOf19, c13402);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    occupant2 = occupant;
                    y2 = y;
                    regex2 = regex;
                    boxArr2 = boxArr;
                    text6 = text5;
                    box2 = box;
                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                    if (!confirmed) {
                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                    }
                    if (occupant2 == null) {
                        i4 = 0;
                    } else {
                        if (StringsKt.isBlank(occupant2.getName())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (locator4.vision.getGroundingVerified()) {
                    }
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                    if (locator9.vision.getGroundingVerified()) {
                    }
                    str8 = null;
                    z2 = true;
                    y4 = y3;
                    locator9 = locator9;
                    i7 = i6;
                    second5 = second4;
                    Pair<String, String> pairPut11 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut11.component1();
                    sid = pairPut11.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen10 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen10, "vision", str9, false, 256, null);
                } catch (CancellationException e12) {
                    throw e12;
                } catch (Exception e13) {
                    return new LocateResult.NotFound("vision_unavailable", "Locating by sight failed this time. " + locator5.m.getNotFoundNext());
                }
            case 6:
                int y6 = c13403.I$1;
                int x5 = c13403.I$0;
                regex2 = (Regex) c13403.L$9;
                int[] boxArr5 = (int[]) c13403.L$8;
                occupant2 = (UiElement) c13403.L$7;
                Box box5 = (Box) c13403.L$6;
                String confirmPrompt5 = (String) c13403.L$5;
                String locatePrompt6 = (String) c13403.L$4;
                Shot.Ok second10 = (Shot.Ok) c13403.L$3;
                String text9 = (String) c13403.L$2;
                String target18 = (String) c13403.L$1;
                locator7 = (Locator) c13403.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    str7 = "Locating by sight failed this time. ";
                    str4 = "vision_unavailable";
                    text6 = text9;
                    x = x5;
                    second3 = second10;
                    c13402 = c13403;
                    locator4 = locator7;
                    text4 = confirmPrompt5;
                    locatePrompt2 = locatePrompt6;
                    objAsk2 = $result;
                    confirmPrompt2 = target18;
                    box2 = box5;
                    boxArr2 = boxArr5;
                    y2 = y6;
                    confirmed = regex2.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString());
                    if (!confirmed) {
                        return new LocateResult.NotFound("not_confirmed", "Something was marked, but a second look did not confirm it is the described element. " + locator4.m.getNotFoundNext());
                    }
                    if (occupant2 == null) {
                        i4 = 0;
                    } else {
                        if (StringsKt.isBlank(occupant2.getName())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (locator4.vision.getGroundingVerified()) {
                    }
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                    if (locator9.vision.getGroundingVerified()) {
                    }
                    str8 = null;
                    z2 = true;
                    y4 = y3;
                    locator9 = locator9;
                    i7 = i6;
                    second5 = second4;
                    Pair<String, String> pairPut12 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut12.component1();
                    sid = pairPut12.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen11 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen11, "vision", str9, false, 256, null);
                } catch (CancellationException e14) {
                    throw e14;
                } catch (Exception e15) {
                    str5 = "Locating by sight failed this time. ";
                    str6 = "vision_unavailable";
                    return new LocateResult.NotFound(str6, str5 + locator7.m.getNotFoundNext());
                }
            case 7:
                i5 = c13403.I$2;
                y2 = c13403.I$1;
                x2 = c13403.I$0;
                boxArr2 = (int[]) c13403.L$7;
                box2 = (Box) c13403.L$6;
                String confirmPrompt6 = (String) c13403.L$5;
                String locatePrompt7 = (String) c13403.L$4;
                Shot.Ok second11 = (Shot.Ok) c13403.L$3;
                String text10 = (String) c13403.L$2;
                String target19 = (String) c13403.L$1;
                locator8 = (Locator) c13403.L$0;
                ResultKt.throwOnFailure($result);
                text6 = text10;
                str7 = "Locating by sight failed this time. ";
                str4 = "vision_unavailable";
                second3 = second11;
                text4 = confirmPrompt6;
                objNothingToCheckAgainst = $result;
                confirmPrompt2 = target19;
                c13402 = c13403;
                locatePrompt2 = locatePrompt7;
                x = x2;
                if (((Boolean) objNothingToCheckAgainst).booleanValue()) {
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 1;
                    locator9 = locator8;
                    i4 = i5;
                    y3 = y2;
                    boxArr3 = boxArr2;
                } else {
                    int i12 = i5;
                    locator4 = locator8;
                    i4 = i12;
                    box3 = box2;
                    target4 = confirmPrompt2;
                    confirmPrompt3 = text4;
                    locatePrompt4 = locatePrompt2;
                    second4 = second3;
                    i6 = 0;
                    locator9 = locator4;
                    y3 = y2;
                    boxArr3 = boxArr2;
                }
                if (locator9.vision.getGroundingVerified()) {
                }
                str8 = null;
                z2 = true;
                y4 = y3;
                locator9 = locator9;
                i7 = i6;
                second5 = second4;
                Pair<String, String> pairPut13 = locator9.registry.put(x, y4, second5.getHash());
                ref = pairPut13.component1();
                sid = pairPut13.component2();
                if (i7 != 0) {
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                }
                String seen12 = box3.getSeen();
                checkSeen = locator9.m.getCheckSeen();
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str9 = checkSeen;
                } else {
                    str9 = str8;
                }
                return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen12, "vision", str9, false, 256, null);
            case 8:
                i8 = c13403.I$3;
                int i13 = c13403.I$2;
                y4 = c13403.I$1;
                x3 = c13403.I$0;
                boxArr4 = (int[]) c13403.L$3;
                box4 = (Box) c13403.L$2;
                second6 = (Shot.Ok) c13403.L$1;
                locator9 = (Locator) c13403.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    i4 = i13;
                    objSecondLook = $result;
                    str7 = "Locating by sight failed this time. ";
                    str4 = "vision_unavailable";
                    str8 = null;
                    z2 = true;
                    again = ((Boolean) objSecondLook).booleanValue();
                    if (!again) {
                        return new LocateResult.NotFound("unverified_grounding", locator9.m.getUncorroborated());
                    }
                    x = x3;
                    boxArr3 = boxArr4;
                    box3 = box4;
                    second5 = second6;
                    i7 = i8;
                    Pair<String, String> pairPut14 = locator9.registry.put(x, y4, second5.getHash());
                    ref = pairPut14.component1();
                    sid = pairPut14.component2();
                    if (i7 != 0) {
                        return new LocateResult.Found(ref, sid, x, y4, boxArr3, box3.getSeen(), "vision", locator9.m.getVisionOnly(), true);
                    }
                    String seen13 = box3.getSeen();
                    checkSeen = locator9.m.getCheckSeen();
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = checkSeen;
                    } else {
                        str9 = str8;
                    }
                    return new LocateResult.Found(ref, sid, x, y4, boxArr3, seen13, "vision", str9, false, 256, null);
                } catch (CancellationException e16) {
                    throw e16;
                } catch (Exception e17) {
                    str7 = "Locating by sight failed this time. ";
                    str4 = "vision_unavailable";
                    return new LocateResult.NotFound(str4, str7 + locator9.m.getNotFoundNext());
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object nothingToCheckAgainst(String text, Continuation<? super Boolean> continuation) {
        C13411 c13411;
        Object objPeekOrNull;
        Locator locator;
        boolean z;
        if (continuation instanceof C13411) {
            c13411 = (C13411) continuation;
            if ((c13411.label & Integer.MIN_VALUE) != 0) {
                c13411.label -= Integer.MIN_VALUE;
            } else {
                c13411 = new C13411(continuation);
            }
        } else {
            c13411 = new C13411(continuation);
        }
        Object $result = c13411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z2 = true;
        switch (c13411.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c13411.L$0 = this;
                c13411.L$1 = text;
                c13411.label = 1;
                objPeekOrNull = peekOrNull(c13411);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator = this;
                break;
                break;
            case 1:
                text = (String) c13411.L$1;
                locator = (Locator) c13411.L$0;
                ResultKt.throwOnFailure($result);
                objPeekOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot s = (ScreenSnapshot) objPeekOrNull;
        if (s == null) {
            return Boxing.boxBoolean(false);
        }
        TreeQuality quality = TreeAdequacy.INSTANCE.ofTree(s).getQuality();
        switch (quality == null ? -1 : WhenMappings.$EnumSwitchMapping$0[quality.ordinal()]) {
            case 1:
                break;
            case 2:
                if (text != null) {
                    Iterable $this$none$iv = s.getElements();
                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                UiElement it2 = (UiElement) element$iv;
                                if (!StringsKt.isBlank(it2.getName()) && StringsKt.contains$default((CharSequence) locator.norm(it2.getName()), (CharSequence) locator.norm(text), false, 2, (Object) null)) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                break;
            default:
                z2 = false;
                break;
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object secondLook(String target, String str, Box first, byte[] png, String str2, String str3, Continuation<? super Boolean> continuation) throws ModelError.BadResponse {
        C13441 c13441;
        Locator locator;
        String text;
        String confirmPrompt;
        Object objAsk;
        Locator locator2;
        String target2;
        byte[] bArr;
        Box first2;
        Box box;
        String seenA;
        String seenB;
        Object objAsk2;
        Regex regex;
        if (continuation instanceof C13441) {
            c13441 = (C13441) continuation;
            if ((c13441.label & Integer.MIN_VALUE) != 0) {
                c13441.label -= Integer.MIN_VALUE;
            } else {
                c13441 = new C13441(continuation);
            }
        } else {
            c13441 = new C13441(continuation);
        }
        Object $result = c13441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13441.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                locator = this;
                text = str;
                confirmPrompt = str3;
                VisionService visionService = locator.vision;
                String str4 = text != null ? target + " (label: \"" + text + "\")" : target;
                List<byte[]> listListOf = CollectionsKt.listOf(png);
                c13441.L$0 = locator;
                c13441.L$1 = target;
                c13441.L$2 = text;
                c13441.L$3 = first;
                c13441.L$4 = png;
                c13441.L$5 = confirmPrompt;
                c13441.L$6 = locator;
                c13441.label = 1;
                objAsk = visionService.ask(str2, str4, listListOf, c13441);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                target2 = target;
                bArr = png;
                first2 = first;
                box = locator.parseBox((String) objAsk);
                if (box == null && (seenA = first2.getSeen()) != null && (seenB = box.getSeen()) != null) {
                    if (!locator2.disagree(seenA, seenB) || (text != null && locator2.disagree(seenB, text))) {
                        return Boxing.boxBoolean(false);
                    }
                    if (!locator2.contains(first2, locator2.mid(box.getL(), box.getR()), locator2.mid(box.getT(), box.getB())) || !locator2.contains(box, locator2.mid(first2.getL(), first2.getR()), locator2.mid(first2.getT(), first2.getB()))) {
                        return Boxing.boxBoolean(false);
                    }
                    byte[] framed = ImageOps.DefaultImpls.drawFrame$default(locator2.vision.getOps(), bArr, new int[]{box.getL(), box.getT(), box.getR(), box.getB()}, 0, 0, 12, null);
                    Regex regex2 = LocatorKt.YES;
                    VisionService visionService2 = locator2.vision;
                    String strReplace$default = StringsKt.replace$default(confirmPrompt, "{target}", target2, false, 4, (Object) null);
                    List<byte[]> listListOf2 = CollectionsKt.listOf(framed);
                    c13441.L$0 = regex2;
                    c13441.L$1 = null;
                    c13441.L$2 = null;
                    c13441.L$3 = null;
                    c13441.L$4 = null;
                    c13441.L$5 = null;
                    c13441.L$6 = null;
                    c13441.label = 2;
                    objAsk2 = visionService2.ask(strReplace$default, "Yes or no?", listListOf2, c13441);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    regex = regex2;
                    return Boxing.boxBoolean(regex.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString()));
                }
                return Boxing.boxBoolean(false);
            case 1:
                locator = (Locator) c13441.L$6;
                confirmPrompt = (String) c13441.L$5;
                byte[] png2 = (byte[]) c13441.L$4;
                Box first3 = (Box) c13441.L$3;
                text = (String) c13441.L$2;
                String target3 = (String) c13441.L$1;
                Locator locator3 = (Locator) c13441.L$0;
                ResultKt.throwOnFailure($result);
                target2 = target3;
                locator2 = locator3;
                objAsk = $result;
                bArr = png2;
                first2 = first3;
                box = locator.parseBox((String) objAsk);
                if (box == null) {
                    return Boxing.boxBoolean(false);
                }
                if (!locator2.disagree(seenA, seenB)) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 2:
                regex = (Regex) c13441.L$0;
                ResultKt.throwOnFailure($result);
                objAsk2 = $result;
                return Boxing.boxBoolean(regex.containsMatchIn(StringsKt.trim((CharSequence) objAsk2).toString()));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean contains(Box b, int x, int y) {
        if (x <= b.getR() && b.getL() <= x) {
            if (y <= b.getB() && b.getT() <= y) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object describe(String task, Continuation<? super String> continuation) throws ModelError.BadResponse, ScreenUnavailable {
        C13391 c13391;
        Object objCapture;
        String task2;
        Locator locator;
        Shot it;
        Shot.Ok ok;
        Shot.Ok shot;
        Object objClearForVision;
        Locator locator2;
        Shot.Ok shot2;
        Shot.Missing it2;
        Object objAsk;
        if (continuation instanceof C13391) {
            c13391 = (C13391) continuation;
            if ((c13391.label & Integer.MIN_VALUE) != 0) {
                c13391.label -= Integer.MIN_VALUE;
            } else {
                c13391 = new C13391(continuation);
            }
        } else {
            c13391 = new C13391(continuation);
        }
        Object $result = c13391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13391.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c13391.L$0 = this;
                c13391.L$1 = task;
                c13391.label = 1;
                objCapture = capture(c13391);
                if (objCapture == coroutine_suspended) {
                    return coroutine_suspended;
                }
                task2 = task;
                locator = this;
                it = (Shot) objCapture;
                if (it instanceof Shot.Ok) {
                    ok = (Shot.Ok) it;
                } else {
                    ok = null;
                }
                if (ok != null) {
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    Shot.Missing m = (Shot.Missing) it;
                    throw new ScreenUnavailable(m.getReason(), m.getMessage());
                }
                shot = ok;
                c13391.L$0 = locator;
                c13391.L$1 = task2;
                c13391.L$2 = shot;
                c13391.label = 2;
                objClearForVision = locator.clearForVision(c13391);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                shot2 = shot;
                it2 = (Shot.Missing) objClearForVision;
                if (it2 != null) {
                    throw new ScreenUnavailable(it2.getReason(), it2.getMessage());
                }
                List<byte[]> listListOf = CollectionsKt.listOf(shot2.getPng());
                c13391.L$0 = null;
                c13391.L$1 = null;
                c13391.L$2 = null;
                c13391.label = 3;
                objAsk = locator2.vision.ask(LocatorKt.getDESCRIBE_PROMPT(), "What I want to do now: " + task2, listListOf, c13391);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAsk;
            case 1:
                String task3 = (String) c13391.L$1;
                Locator locator3 = (Locator) c13391.L$0;
                ResultKt.throwOnFailure($result);
                objCapture = $result;
                task2 = task3;
                locator = locator3;
                it = (Shot) objCapture;
                if (it instanceof Shot.Ok) {
                    ok = (Shot.Ok) it;
                } else {
                    ok = null;
                }
                if (ok != null) {
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type com.mibot.core.vision.Locator.Shot.Missing");
                    Shot.Missing m2 = (Shot.Missing) it;
                    throw new ScreenUnavailable(m2.getReason(), m2.getMessage());
                }
                shot = ok;
                c13391.L$0 = locator;
                c13391.L$1 = task2;
                c13391.L$2 = shot;
                c13391.label = 2;
                objClearForVision = locator.clearForVision(c13391);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                shot2 = shot;
                it2 = (Shot.Missing) objClearForVision;
                if (it2 != null) {
                    throw new ScreenUnavailable(it2.getReason(), it2.getMessage());
                }
                List<byte[]> listListOf2 = CollectionsKt.listOf(shot2.getPng());
                c13391.L$0 = null;
                c13391.L$1 = null;
                c13391.L$2 = null;
                c13391.label = 3;
                objAsk = locator2.vision.ask(LocatorKt.getDESCRIBE_PROMPT(), "What I want to do now: " + task2, listListOf2, c13391);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAsk;
            case 2:
                shot2 = (Shot.Ok) c13391.L$2;
                task2 = (String) c13391.L$1;
                locator2 = (Locator) c13391.L$0;
                ResultKt.throwOnFailure($result);
                objClearForVision = $result;
                it2 = (Shot.Missing) objClearForVision;
                if (it2 != null) {
                    throw new ScreenUnavailable(it2.getReason(), it2.getMessage());
                }
                List<byte[]> listListOf3 = CollectionsKt.listOf(shot2.getPng());
                c13391.L$0 = null;
                c13391.L$1 = null;
                c13391.L$2 = null;
                c13391.label = 3;
                objAsk = locator2.vision.ask(LocatorKt.getDESCRIBE_PROMPT(), "What I want to do now: " + task2, listListOf3, c13391);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAsk;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object visionBlocker$core(Continuation<? super String> continuation) {
        Locator$visionBlocker$1 locator$visionBlocker$1;
        Object objClearForVision;
        if (continuation instanceof Locator$visionBlocker$1) {
            locator$visionBlocker$1 = (Locator$visionBlocker$1) continuation;
            if ((locator$visionBlocker$1.label & Integer.MIN_VALUE) != 0) {
                locator$visionBlocker$1.label -= Integer.MIN_VALUE;
            } else {
                locator$visionBlocker$1 = new Locator$visionBlocker$1(this, continuation);
            }
        } else {
            locator$visionBlocker$1 = new Locator$visionBlocker$1(this, continuation);
        }
        Object $result = locator$visionBlocker$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (locator$visionBlocker$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                locator$visionBlocker$1.label = 1;
                objClearForVision = clearForVision(locator$visionBlocker$1);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objClearForVision = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Shot.Missing missing = (Shot.Missing) objClearForVision;
        if (missing != null) {
            return missing.getReason();
        }
        return null;
    }

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/vision/Locator$Shot;", "", "Ok", "Missing", "Lcom/mibot/core/vision/Locator$Shot$Missing;", "Lcom/mibot/core/vision/Locator$Shot$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Shot {

        /* JADX INFO: compiled from: Locator.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/vision/Locator$Shot$Ok;", "Lcom/mibot/core/vision/Locator$Shot;", "png", "", "hash", "", "<init>", "([BJ)V", "getPng", "()[B", "getHash", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Shot {
            private final long hash;
            private final byte[] png;

            public Ok(byte[] png, long hash) {
                Intrinsics.checkNotNullParameter(png, "png");
                this.png = png;
                this.hash = hash;
            }

            public final long getHash() {
                return this.hash;
            }

            public final byte[] getPng() {
                return this.png;
            }
        }

        /* JADX INFO: compiled from: Locator.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/mibot/core/vision/Locator$Shot$Missing;", "Lcom/mibot/core/vision/Locator$Shot;", HelperHandoff.KEY_REASON, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "asNotFound", "Lcom/mibot/core/vision/LocateResult$NotFound;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Missing implements Shot {
            private final String message;
            private final String reason;

            public Missing(String reason, String message) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(message, "message");
                this.reason = reason;
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getReason() {
                return this.reason;
            }

            public final LocateResult.NotFound asNotFound() {
                return new LocateResult.NotFound(this.reason, this.message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object capture(Continuation<? super Shot> continuation) {
        AnonymousClass1 anonymousClass1;
        Locator locator;
        Object objIsProtected;
        Object objScreenshotPng;
        byte[] png;
        Object objIsProtected2;
        byte[] png2;
        Object objPeekOrNull;
        Locator locator2;
        ScreenSnapshot s;
        String captureError;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                locator = this;
                ScreenPort screenPort = locator.screen;
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 1;
                objIsProtected = screenPort.isProtected(anonymousClass1);
                if (objIsProtected == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objIsProtected).booleanValue()) {
                    return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                }
                ScreenPort screenPort2 = locator.screen;
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 2;
                objScreenshotPng = screenPort2.screenshotPng(anonymousClass1);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                png = (byte[]) objScreenshotPng;
                if (png != null) {
                    if (locator.vision.getOps().isMostlyBlack(png)) {
                        ScreenPort screenPort3 = locator.screen;
                        anonymousClass1.L$0 = locator;
                        anonymousClass1.L$1 = png;
                        anonymousClass1.label = 4;
                        objIsProtected2 = screenPort3.isProtected(anonymousClass1);
                        if (objIsProtected2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png2 = png;
                        if (((Boolean) objIsProtected2).booleanValue()) {
                            return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                        }
                        png = png2;
                    }
                    return new Shot.Ok(png, locator.vision.getOps().aHash(png));
                }
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 3;
                objPeekOrNull = locator.peekOrNull(anonymousClass1);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                s = (ScreenSnapshot) objPeekOrNull;
                if (s != null) {
                    captureError = s.getCaptureError();
                } else {
                    captureError = null;
                }
                if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                    return new Shot.Missing(s.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                }
                boolean empty = s == null && s.getPackageName() == null && s.getElements().isEmpty() && !s.getHasWindow();
                return empty ? new Shot.Missing("no_app_open", locator2.m.getNoApp()) : new Shot.Missing("screenshot_unavailable", locator2.m.getNoShot());
            case 1:
                locator = (Locator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objIsProtected = $result;
                if (((Boolean) objIsProtected).booleanValue()) {
                    return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                }
                ScreenPort screenPort4 = locator.screen;
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 2;
                objScreenshotPng = screenPort4.screenshotPng(anonymousClass1);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                png = (byte[]) objScreenshotPng;
                if (png != null) {
                    if (locator.vision.getOps().isMostlyBlack(png)) {
                        ScreenPort screenPort5 = locator.screen;
                        anonymousClass1.L$0 = locator;
                        anonymousClass1.L$1 = png;
                        anonymousClass1.label = 4;
                        objIsProtected2 = screenPort5.isProtected(anonymousClass1);
                        if (objIsProtected2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png2 = png;
                        if (((Boolean) objIsProtected2).booleanValue()) {
                            return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                        }
                        png = png2;
                    }
                    return new Shot.Ok(png, locator.vision.getOps().aHash(png));
                }
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 3;
                objPeekOrNull = locator.peekOrNull(anonymousClass1);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                s = (ScreenSnapshot) objPeekOrNull;
                if (s != null) {
                    captureError = s.getCaptureError();
                } else {
                    captureError = null;
                }
                if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                    return new Shot.Missing(s.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                }
                boolean empty2 = s == null && s.getPackageName() == null && s.getElements().isEmpty() && !s.getHasWindow();
                if (empty2) {
                }
            case 2:
                locator = (Locator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objScreenshotPng = $result;
                png = (byte[]) objScreenshotPng;
                if (png != null) {
                    if (locator.vision.getOps().isMostlyBlack(png)) {
                        ScreenPort screenPort6 = locator.screen;
                        anonymousClass1.L$0 = locator;
                        anonymousClass1.L$1 = png;
                        anonymousClass1.label = 4;
                        objIsProtected2 = screenPort6.isProtected(anonymousClass1);
                        if (objIsProtected2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png2 = png;
                        if (((Boolean) objIsProtected2).booleanValue()) {
                            return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                        }
                        png = png2;
                    }
                    return new Shot.Ok(png, locator.vision.getOps().aHash(png));
                }
                anonymousClass1.L$0 = locator;
                anonymousClass1.label = 3;
                objPeekOrNull = locator.peekOrNull(anonymousClass1);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator2 = locator;
                s = (ScreenSnapshot) objPeekOrNull;
                if (s != null) {
                    captureError = s.getCaptureError();
                } else {
                    captureError = null;
                }
                if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                    return new Shot.Missing(s.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                }
                boolean empty3 = s == null && s.getPackageName() == null && s.getElements().isEmpty() && !s.getHasWindow();
                if (empty3) {
                }
            case 3:
                locator2 = (Locator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objPeekOrNull = $result;
                s = (ScreenSnapshot) objPeekOrNull;
                if (s != null) {
                    captureError = s.getCaptureError();
                } else {
                    captureError = null;
                }
                if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                    return new Shot.Missing(s.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                }
                boolean empty4 = s == null && s.getPackageName() == null && s.getElements().isEmpty() && !s.getHasWindow();
                if (empty4) {
                }
            case 4:
                png2 = (byte[]) anonymousClass1.L$1;
                locator = (Locator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objIsProtected2 = $result;
                if (((Boolean) objIsProtected2).booleanValue()) {
                    return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
                }
                png = png2;
                return new Shot.Ok(png, locator.vision.getOps().aHash(png));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object clearForVision(Continuation<? super Shot.Missing> continuation) {
        C13381 c13381;
        Object objPeekOrNull;
        Locator locator;
        if (continuation instanceof C13381) {
            c13381 = (C13381) continuation;
            if ((c13381.label & Integer.MIN_VALUE) != 0) {
                c13381.label -= Integer.MIN_VALUE;
            } else {
                c13381 = new C13381(continuation);
            }
        } else {
            c13381 = new C13381(continuation);
        }
        Object $result = c13381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c13381.L$0 = this;
                c13381.label = 1;
                objPeekOrNull = peekOrNull(c13381);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locator = this;
                break;
                break;
            case 1:
                locator = (Locator) c13381.L$0;
                ResultKt.throwOnFailure($result);
                objPeekOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot s = (ScreenSnapshot) objPeekOrNull;
        if (s == null) {
            return new Shot.Missing("vision_unavailable", locator.m.getUnchecked());
        }
        if (Intrinsics.areEqual(s.getCaptureError(), ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
            return new Shot.Missing(s.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
        }
        if (s.getProtected()) {
            return new Shot.Missing("protected_content", locator.m.getProtectedScreen());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readElements(Continuation<? super List<UiElement>> continuation) {
        C13431 c13431;
        Object objPeekOrNull;
        if (continuation instanceof C13431) {
            c13431 = (C13431) continuation;
            if ((c13431.label & Integer.MIN_VALUE) != 0) {
                c13431.label -= Integer.MIN_VALUE;
            } else {
                c13431 = new C13431(continuation);
            }
        } else {
            c13431 = new C13431(continuation);
        }
        Object $result = c13431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13431.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c13431.label = 1;
                objPeekOrNull = peekOrNull(c13431);
                if (objPeekOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objPeekOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot it = (ScreenSnapshot) objPeekOrNull;
        if (it == null) {
            return null;
        }
        if (!(it.getProtected() ? false : true)) {
            it = null;
        }
        if (it != null) {
            return it.getElements();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object peekOrNull(Continuation<? super ScreenSnapshot> continuation) {
        C13421 c13421;
        Object objPeek;
        if (continuation instanceof C13421) {
            c13421 = (C13421) continuation;
            if ((c13421.label & Integer.MIN_VALUE) != 0) {
                c13421.label -= Integer.MIN_VALUE;
            } else {
                c13421 = new C13421(continuation);
            }
        } else {
            c13421 = new C13421(continuation);
        }
        Object $result = c13421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c13421.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenPort screenPort = this.screen;
                    c13421.label = 1;
                    objPeek = screenPort.peek(c13421);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objPeek = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (ScreenSnapshot) objPeek;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    private final UiElement exactMatch(List<UiElement> elements, String text) throws IOException {
        Iterable $this$filterIndexed$iv;
        boolean z;
        boolean z2;
        String want = norm(text);
        List<UiElement> $this$filter$iv = elements;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement e = (UiElement) element$iv$iv;
            if (onScreen(e)) {
                if (!Intrinsics.areEqual(norm(e.getName()), want)) {
                    String it = e.getResourceId();
                    if (!(it != null && Intrinsics.areEqual(norm(it), want))) {
                        z2 = false;
                    }
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List hits = (List) destination$iv$iv;
        List $this$filterIndexed$iv2 = hits;
        Collection destination$iv$iv2 = new ArrayList();
        int index$iv$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$filterIndexed$iv2) {
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            if (index$iv$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement e2 = (UiElement) item$iv$iv$iv;
            int i = index$iv$iv$iv;
            String want2 = want;
            List hits2 = hits;
            Iterable $this$none$iv = CollectionsKt.take(hits, i);
            if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                $this$filterIndexed$iv = $this$filterIndexed$iv2;
                z = true;
            } else {
                Iterator it2 = $this$none$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        $this$filterIndexed$iv = $this$filterIndexed$iv2;
                        z = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    Iterable $this$none$iv2 = $this$none$iv;
                    UiElement o = (UiElement) element$iv;
                    Iterator it3 = it2;
                    $this$filterIndexed$iv = $this$filterIndexed$iv2;
                    if (Intrinsics.areEqual(center(o), center(e2)) || nested(o, e2)) {
                        z = false;
                        break;
                    }
                    $this$none$iv = $this$none$iv2;
                    it2 = it3;
                    $this$filterIndexed$iv2 = $this$filterIndexed$iv;
                }
            }
            if (z) {
                destination$iv$iv2.add(item$iv$iv$iv);
            }
            index$iv$iv$iv = index$iv$iv$iv2;
            want = want2;
            hits = hits2;
            $this$filterIndexed$iv2 = $this$filterIndexed$iv;
        }
        List distinct = (List) destination$iv$iv2;
        return (UiElement) CollectionsKt.singleOrNull(distinct);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    private final UiElement elementAt(List<UiElement> elements, int x, int y) {
        Object minElem$iv;
        boolean z;
        List<UiElement> $this$filter$iv = elements;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement e = (UiElement) element$iv$iv;
            List<Integer> bounds = e.getBounds();
            if (bounds.size() == 4) {
                if (x <= bounds.get(2).intValue() && bounds.get(0).intValue() <= x) {
                    z = (y <= bounds.get(3).intValue() && bounds.get(1).intValue() <= y) && area(e) < 499000;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UiElement p0 = (UiElement) minElem$iv;
                long minValue$iv = area(p0);
                do {
                    Object e$iv = iterator$iv.next();
                    UiElement p1 = (UiElement) e$iv;
                    long v$iv = area(p1);
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        return (UiElement) minElem$iv;
    }

    private final Box parseBox(String reply) {
        boolean z;
        String seen;
        List<String> groupValues;
        String p0;
        String string;
        String strTake;
        String t = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) reply).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
        if (Intrinsics.areEqual(t, AbstractJsonLexerKt.NULL)) {
            return null;
        }
        if (SequencesKt.count(Regex.findAll$default(new Regex("bbox_2d"), t, 0, 2, null)) > 1 || SequencesKt.count(Regex.findAll$default(LocatorKt.FOUR_NUMBERS, t, 0, 2, null)) > 1) {
            return null;
        }
        MatchResult m = Regex.find$default(LocatorKt.BBOX_2D, t, 0, 2, null);
        if (m == null && (m = Regex.find$default(LocatorKt.BARE_BOX, t, 0, 2, null)) == null) {
            return null;
        }
        Iterable $this$map$iv = CollectionsKt.drop(m.getGroupValues(), 1);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(Double.valueOf(Double.parseDouble(it)));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        double x1 = ((Number) arrayList.get(0)).doubleValue();
        double y1 = ((Number) arrayList.get(1)).doubleValue();
        double x2 = ((Number) arrayList.get(2)).doubleValue();
        double y2 = ((Number) arrayList.get(3)).doubleValue();
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(x1), Double.valueOf(y1), Double.valueOf(x2), Double.valueOf(y2)});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                double it3 = ((Number) element$iv).doubleValue();
                if (it3 > 1000.0d) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z || x2 <= x1) {
            return null;
        }
        if (y2 <= y1 || ComparisonsKt.maxOf(x1, y1, x2, y2) <= 1.0d) {
            return null;
        }
        MatchResult matchResultFind$default = Regex.find$default(LocatorKt.SEEN, t, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (p0 = groupValues.get(1)) != null) {
            String p1 = unescape(p0);
            if (p1 != null && (string = StringsKt.trim((CharSequence) p1).toString()) != null && (strTake = StringsKt.take(string, 120)) != null) {
                String str = strTake;
                if (str.length() == 0) {
                    str = null;
                }
                seen = str;
            }
            return new Box(parseBox$scale(x1), parseBox$scale(y1), parseBox$scale(x2), parseBox$scale(y2), seen);
        }
        seen = null;
        return new Box(parseBox$scale(x1), parseBox$scale(y1), parseBox$scale(x2), parseBox$scale(y2), seen);
    }

    private static final int parseBox$scale(double v) {
        return MathKt.roundToInt((((double) 999) * v) / ((double) 1000));
    }

    private final String unescape(String raw) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement("\"" + raw + "\"");
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            return ((JsonPrimitive) toJsonElement).getContent();
        } catch (Exception e) {
            return raw;
        }
    }

    private final boolean disagree(String a, String b) throws IOException {
        String x = norm(a);
        String y = norm(b);
        if (x.length() > 0) {
            if ((y.length() > 0) && !StringsKt.contains$default((CharSequence) x, (CharSequence) y, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) y, (CharSequence) x, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean onScreen(UiElement e) {
        List<Integer> bounds = e.getBounds();
        return bounds.size() == 4 && bounds.get(0).intValue() >= 0 && bounds.get(1).intValue() >= 0 && bounds.get(2).intValue() <= 999 && bounds.get(3).intValue() <= 999 && bounds.get(2).intValue() > bounds.get(0).intValue() && bounds.get(3).intValue() > bounds.get(1).intValue();
    }

    private final String norm(String s) throws IOException {
        String $this$filterNotTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String lowerCase = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final int mid(int a, int b) {
        return MathKt.roundToInt(((double) (a + b)) / 2.0d);
    }

    private final Pair<Integer, Integer> center(UiElement e) {
        return TuplesKt.to(Integer.valueOf(mid(e.getBounds().get(0).intValue(), e.getBounds().get(2).intValue())), Integer.valueOf(mid(e.getBounds().get(1).intValue(), e.getBounds().get(3).intValue())));
    }

    private final long area(UiElement e) {
        return ((long) (e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue())) * ((long) (e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue()));
    }

    private final boolean nested(UiElement a, UiElement b) {
        List<Integer> bounds = a.getBounds();
        List<Integer> bounds2 = b.getBounds();
        return (bounds.get(0).intValue() <= bounds2.get(0).intValue() && bounds.get(1).intValue() <= bounds2.get(1).intValue() && bounds.get(2).intValue() >= bounds2.get(2).intValue() && bounds.get(3).intValue() >= bounds2.get(3).intValue()) || (bounds2.get(0).intValue() <= bounds.get(0).intValue() && bounds2.get(1).intValue() <= bounds.get(1).intValue() && bounds2.get(2).intValue() >= bounds.get(2).intValue() && bounds2.get(3).intValue() >= bounds.get(3).intValue());
    }
}
