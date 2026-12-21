package com.mibot.core.cap.web.cdp;

import androidx.exifinterface.media.ExifInterface;
import com.google.mlkit.common.MlKitException;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.LaunchApp;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.SessionEnteringDots;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0002\b\u000bH\u0086@¢\u0006\u0002\u0010\f\u001aW\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0002\b\u000bH\u0086@¢\u0006\u0002\u0010\u000f\u001a\u0012\u0010\u0010\u001a\u00020\u0011*\u00020\bH\u0086@¢\u0006\u0002\u0010\u0012\u001a\"\u0010\u0013\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0019\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0017\u001a*\u0010\u001a\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001c\u001a*\u0010\u001d\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001c\u001aD\u0010\u001e\u001a\u00020\u001f*\u00020\b2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'\u001a\u001a\u0010(\u001a\u00020\u0014*\u00020\b2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+\u001a\u001a\u0010,\u001a\u00020\u0014*\u00020\b2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/\u001a\u001a\u00100\u001a\u00020\u0014*\u00020\b2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/\u001a.\u00105\u001a\u0002062\u0006\u00107\u001a\u00020.2\u0006\u00108\u001a\u00020.2\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0:2\u0006\u0010;\u001a\u00020\u001fH\u0002\u001a\u0010\u0010<\u001a\u0002062\u0006\u0010=\u001a\u000206H\u0002\u001a*\u0010>\u001a\u00020?*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010@\u001a\u00020.H\u0086@¢\u0006\u0002\u0010A\"\u000e\u00101\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00104\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"input", "Lcom/mibot/core/cap/web/cdp/InputOutcome;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mibot/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "block", "Lkotlin/Function2;", "Lcom/mibot/core/cap/web/cdp/InputTrack;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/mibot/core/cap/web/cdp/CdpSession;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pacing", "Lcom/mibot/core/cap/web/cdp/InputPacing;", "(Lcom/mibot/core/cap/web/cdp/CdpSession;JLcom/mibot/core/cap/web/cdp/InputPacing;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewportCssWidth", "", "(Lcom/mibot/core/cap/web/cdp/InputTrack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseClick", "", "x", "y", "(Lcom/mibot/core/cap/web/cdp/InputTrack;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseMove", "approach", "mouseWheel", "distance", "(Lcom/mibot/core/cap/web/cdp/InputTrack;DDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wheelInPlace", "mouseDrag", "", "fromX", "fromY", "toX", "toY", "steps", "", "stepDelayMs", "(Lcom/mibot/core/cap/web/cdp/InputTrack;DDDDIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressCombo", "combo", "Lcom/mibot/core/uistate/KeyCombo;", "(Lcom/mibot/core/cap/web/cdp/InputTrack;Lcom/mibot/core/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "text", "", "(Lcom/mibot/core/cap/web/cdp/InputTrack;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertText", "SELECT_OF", "SELECT_INFO", "SELECT_INDEX", "SELECT_SET", "callParams", "Lkotlinx/serialization/json/JsonObject;", "objectId", "fn", "args", "", "byValue", "callResult", "r", "selectOptionAt", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "wanted", "(Lcom/mibot/core/cap/web/cdp/InputTrack;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpInputKt {
    private static final String SELECT_INDEX = "function(i){return this.multiple?(this.options[i]&&this.options[i].selected?i:-1):this.selectedIndex;}";
    private static final String SELECT_INFO = "function(){return {disabled:!!this.disabled,multiple:!!this.multiple,index:this.selectedIndex,options:Array.prototype.slice.call(this.options,0,500).map(function(o){return {text:String(o.label||o.text||''),value:String(o.value),disabled:!!o.disabled};})};}";
    private static final String SELECT_OF = "function(){var n=this;while(n&&!(n.tagName&&n.tagName.toUpperCase()==='SELECT')){n=n.parentElement||(n.parentNode&&n.parentNode.host)||null;}return n;}";
    private static final String SELECT_SET = "function(i){if(this.multiple){this.options[i].selected=true;}else{Object.getOwnPropertyDescriptor(HTMLSelectElement.prototype,'selectedIndex').set.call(this,i);}this.dispatchEvent(new Event('input',{bubbles:true}));this.dispatchEvent(new Event('change',{bubbles:true}));return this.multiple?(this.options[i].selected?i:-1):this.selectedIndex;}";

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$approach$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1}, l = {213, 214}, m = "approach", n = {"$this$approach", "index$iv", "px", "py", "$this$approach", "index$iv"}, s = {"L$0", "I$0", "D$0", "D$1", "L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        int I$0;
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
            return CdpInputKt.approach(null, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$input$2, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 1, 2}, l = {173, 175, LaunchApp.MAX_WAIT_S}, m = "input", n = {"t", "e", "e"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.input(null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$mouseClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {198, 199, 200, 201, 202}, m = "mouseClick", n = {"$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y"}, s = {"L$0", "D$0", "D$1", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1"})
    static final class C11991 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11991(Continuation<? super C11991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.mouseClick(null, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$mouseWheel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {223, 225, 226}, m = "mouseWheel", n = {"$this$mouseWheel", "x", "y", "distance", "$this$mouseWheel", "x", "y", "index$iv", "d", "$this$mouseWheel", "x", "y", "index$iv"}, s = {"L$0", "D$0", "D$1", "D$2", "L$0", "D$0", "D$1", "I$0", "D$2", "L$0", "D$0", "D$1", "I$0"})
    static final class C12011 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12011(Continuation<? super C12011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.mouseWheel(null, 0.0d, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$pressCombo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6}, l = {SessionEnteringDots.EXIT_MS, 281, 285, 286, 287, 289, 291}, m = "pressCombo", n = {"$this$pressCombo", "combo", "held", "$this$pressCombo", "combo", "held", "$this$pressCombo", "combo", "k", "held", "$this$pressCombo", "combo", "k", "held", "$this$pressCombo", "combo", "held", "$this$pressCombo", "m", "held", "$this$pressCombo", "held"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
    static final class C12021 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12021(Continuation<? super C12021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.pressCombo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$selectOptionAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 9, 9, 9, 9, 9, 9, 9, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 15, 15, 15, 15}, l = {404, 405, 410, 412, 415, 451, 451, 451, 451, 433, 451, 435, 440, 442, 451, 448, 451, 451}, m = "selectOptionAt", n = {"$this$selectOptionAt", "wanted", "x", "y", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "selectId", "$this$selectOptionAt", "selectId", "options", "want", "multiple", "target", RootControl.KEY_START, "$this$selectOptionAt", "selectId", "options", "want", "target", RootControl.KEY_START, "$this$selectOptionAt", "selectId", "options", "want", "target", MainScreenWatch.KEY_AT, "presses", "$this$selectOptionAt", "selectId", "options", "want", "target", MainScreenWatch.KEY_AT, "presses", "$this$selectOptionAt", "selectId", "want", "target"}, s = {"L$0", "L$1", "D$0", "D$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0"})
    static final class C12031 extends ContinuationImpl {
        double D$0;
        double D$1;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12031(Continuation<? super C12031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.selectOptionAt(null, 0.0d, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {1, 1, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7}, l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 304, StatusLine.HTTP_TEMP_REDIRECT, 311, 313, 315, 316, 317}, m = "typeText", n = {"$this$typeText", "run", "$this$typeText", "first", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv", "c", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "k", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "k", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv"}, s = {"L$0", "L$2", "L$0", "I$0", "L$0", "L$2", "I$0", "I$1", "C$0", "L$0", "L$2", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$2", "I$0", "I$1"})
    static final class C12041 extends ContinuationImpl {
        char C$0;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12041(Continuation<? super C12041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.typeText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$viewportCssWidth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {}, l = {191}, m = "viewportCssWidth", n = {}, s = {})
    static final class C12051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12051(Continuation<? super C12051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.viewportCssWidth(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$wheelInPlace$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {237, 238}, m = "wheelInPlace", n = {"$this$wheelInPlace", "px", "py", "index$iv", "d", "$this$wheelInPlace", "px", "py", "index$iv"}, s = {"L$0", "D$0", "D$1", "I$0", "D$2", "L$0", "D$0", "D$1", "I$0"})
    static final class C12061 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12061(Continuation<? super C12061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.wheelInPlace(null, 0.0d, 0.0d, 0.0d, this);
        }
    }

    public static final /* synthetic */ Object access$approach(InputTrack $receiver, double x, double y, Continuation $completion) {
        return approach($receiver, x, y, $completion);
    }

    public static final <T> Object input(CdpSession $this$input, long timeoutMs, Function2<? super InputTrack, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super InputOutcome<? extends T>> continuation) {
        return input($this$input, timeoutMs, InputPacing.INSTANCE.getInstant(), function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object input(CdpSession $this$input, long timeoutMs, InputPacing pacing, Function2<? super InputTrack, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super InputOutcome<? extends T>> continuation) {
        AnonymousClass2 anonymousClass2;
        InputTrack t;
        Object objInvoke;
        Exception e;
        InputTrack t2;
        Exception e2;
        CancellationException e3;
        NonCancellable nonCancellable;
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                t = new InputTrack($this$input, timeoutMs, pacing);
                try {
                    anonymousClass2.L$0 = t;
                    anonymousClass2.label = 1;
                    objInvoke = function2.invoke(t, anonymousClass2);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return new InputOutcome.Done(objInvoke);
                } catch (CancellationException e4) {
                    e3 = e4;
                    t2 = t;
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass3 = new AnonymousClass3(t2, null);
                    anonymousClass2.L$0 = e3;
                    anonymousClass2.label = 2;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw e3;
                } catch (Exception e5) {
                    e = e5;
                    t2 = t;
                    if (!t2.getMayHaveDelivered()) {
                        return new InputOutcome.NotSent(e);
                    }
                    anonymousClass2.L$0 = e;
                    anonymousClass2.label = 3;
                    if (t2.release$core(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    e2 = e;
                    return new InputOutcome.Uncertain(e2);
                }
            case 1:
                t2 = (InputTrack) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    t = t2;
                    objInvoke = $result;
                    return new InputOutcome.Done(objInvoke);
                } catch (CancellationException e6) {
                    e3 = e6;
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass3 = new AnonymousClass3(t2, null);
                    anonymousClass2.L$0 = e3;
                    anonymousClass2.label = 2;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw e3;
                } catch (Exception e7) {
                    e = e7;
                    if (!t2.getMayHaveDelivered()) {
                        return new InputOutcome.NotSent(e);
                    }
                    anonymousClass2.L$0 = e;
                    anonymousClass2.label = 3;
                    if (t2.release$core(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    e2 = e;
                    return new InputOutcome.Uncertain(e2);
                }
            case 2:
                CancellationException e8 = (CancellationException) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                throw e8;
            case 3:
                e2 = (Exception) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                return new InputOutcome.Uncertain(e2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$input$3, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt$input$3", f = "CdpInput.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InputTrack $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(InputTrack inputTrack, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$t = inputTrack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (this.$t.release$core(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object viewportCssWidth(InputTrack $this$viewportCssWidth, Continuation<? super Double> continuation) {
        C12051 c12051;
        Object objQuery$core$default;
        double dDoubleValue;
        if (continuation instanceof C12051) {
            c12051 = (C12051) continuation;
            if ((c12051.label & Integer.MIN_VALUE) != 0) {
                c12051.label -= Integer.MIN_VALUE;
            } else {
                c12051 = new C12051(continuation);
            }
        } else {
            c12051 = new C12051(continuation);
        }
        Object $result = c12051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c12051.label = 1;
                objQuery$core$default = InputTrack.query$core$default($this$viewportCssWidth, "Page.getLayoutMetrics", null, c12051, 2, null);
                if (objQuery$core$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objQuery$core$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject m = (JsonObject) objQuery$core$default;
        Double dViewportCssWidth$width = viewportCssWidth$width(m, "cssVisualViewport");
        if (dViewportCssWidth$width != null) {
            dDoubleValue = dViewportCssWidth$width.doubleValue();
        } else {
            Double dViewportCssWidth$width2 = viewportCssWidth$width(m, "cssLayoutViewport");
            if (dViewportCssWidth$width2 == null) {
                throw new CdpException(0, "no viewport size", "Page.getLayoutMetrics", null, 8, null);
            }
            dDoubleValue = dViewportCssWidth$width2.doubleValue();
        }
        return Boxing.boxDouble(dDoubleValue);
    }

    private static final Double viewportCssWidth$width(JsonObject m, String k) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Double doubleOrNull;
        Object obj = m.get((Object) k);
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "clientWidth")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return null;
        }
        double it = doubleOrNull.doubleValue();
        if (it > 0.0d) {
            return doubleOrNull;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object mouseClick(InputTrack $this$mouseClick, double x, double y, Continuation<? super Unit> continuation) {
        C11991 c11991;
        InputTrack $this$mouseClick2;
        double x2;
        double y2;
        long jDwell;
        double y3;
        double x3;
        InputTrack $this$mouseClick3;
        InputTrack $this$mouseClick4;
        double x4;
        double y4;
        InputTrack $this$mouseClick5;
        double x5;
        long jPress;
        double y5;
        double x6;
        InputTrack $this$mouseClick6;
        if (continuation instanceof C11991) {
            c11991 = (C11991) continuation;
            if ((c11991.label & Integer.MIN_VALUE) != 0) {
                c11991.label -= Integer.MIN_VALUE;
            } else {
                c11991 = new C11991(continuation);
            }
        } else {
            c11991 = new C11991(continuation);
        }
        Object $result = c11991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c11991.L$0 = $this$mouseClick;
                c11991.D$0 = x;
                c11991.D$1 = y;
                c11991.label = 1;
                if (approach($this$mouseClick, x, y, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$mouseClick2 = $this$mouseClick;
                x2 = x;
                y2 = y;
                jDwell = $this$mouseClick2.getPacing().dwell();
                c11991.L$0 = $this$mouseClick2;
                c11991.D$0 = x2;
                c11991.D$1 = y2;
                c11991.label = 2;
                if ($this$mouseClick2.pause$core(jDwell, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y3 = y2;
                x3 = x2;
                $this$mouseClick3 = $this$mouseClick2;
                c11991.L$0 = $this$mouseClick3;
                c11991.D$0 = x3;
                c11991.D$1 = y3;
                c11991.label = 3;
                $this$mouseClick4 = $this$mouseClick3;
                x4 = x3;
                if ($this$mouseClick3.mouse$core("mousePressed", x3, y3, "left", 1, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y4 = y3;
                $this$mouseClick5 = $this$mouseClick4;
                x5 = x4;
                jPress = $this$mouseClick5.getPacing().press();
                c11991.L$0 = $this$mouseClick5;
                c11991.D$0 = x5;
                c11991.D$1 = y4;
                c11991.label = 4;
                if ($this$mouseClick5.pause$core(jPress, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y5 = y4;
                x6 = x5;
                $this$mouseClick6 = $this$mouseClick5;
                c11991.L$0 = null;
                c11991.label = 5;
                if ($this$mouseClick6.mouse$core("mouseReleased", x6, y5, "left", 0, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                y2 = c11991.D$1;
                x2 = c11991.D$0;
                $this$mouseClick2 = (InputTrack) c11991.L$0;
                ResultKt.throwOnFailure($result);
                jDwell = $this$mouseClick2.getPacing().dwell();
                c11991.L$0 = $this$mouseClick2;
                c11991.D$0 = x2;
                c11991.D$1 = y2;
                c11991.label = 2;
                if ($this$mouseClick2.pause$core(jDwell, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y3 = y2;
                x3 = x2;
                $this$mouseClick3 = $this$mouseClick2;
                c11991.L$0 = $this$mouseClick3;
                c11991.D$0 = x3;
                c11991.D$1 = y3;
                c11991.label = 3;
                $this$mouseClick4 = $this$mouseClick3;
                x4 = x3;
                if ($this$mouseClick3.mouse$core("mousePressed", x3, y3, "left", 1, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y4 = y3;
                $this$mouseClick5 = $this$mouseClick4;
                x5 = x4;
                jPress = $this$mouseClick5.getPacing().press();
                c11991.L$0 = $this$mouseClick5;
                c11991.D$0 = x5;
                c11991.D$1 = y4;
                c11991.label = 4;
                if ($this$mouseClick5.pause$core(jPress, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y5 = y4;
                x6 = x5;
                $this$mouseClick6 = $this$mouseClick5;
                c11991.L$0 = null;
                c11991.label = 5;
                if ($this$mouseClick6.mouse$core("mouseReleased", x6, y5, "left", 0, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                double y6 = c11991.D$1;
                double x7 = c11991.D$0;
                InputTrack $this$mouseClick7 = (InputTrack) c11991.L$0;
                ResultKt.throwOnFailure($result);
                y3 = y6;
                x3 = x7;
                $this$mouseClick3 = $this$mouseClick7;
                c11991.L$0 = $this$mouseClick3;
                c11991.D$0 = x3;
                c11991.D$1 = y3;
                c11991.label = 3;
                $this$mouseClick4 = $this$mouseClick3;
                x4 = x3;
                if ($this$mouseClick3.mouse$core("mousePressed", x3, y3, "left", 1, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y4 = y3;
                $this$mouseClick5 = $this$mouseClick4;
                x5 = x4;
                jPress = $this$mouseClick5.getPacing().press();
                c11991.L$0 = $this$mouseClick5;
                c11991.D$0 = x5;
                c11991.D$1 = y4;
                c11991.label = 4;
                if ($this$mouseClick5.pause$core(jPress, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y5 = y4;
                x6 = x5;
                $this$mouseClick6 = $this$mouseClick5;
                c11991.L$0 = null;
                c11991.label = 5;
                if ($this$mouseClick6.mouse$core("mouseReleased", x6, y5, "left", 0, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                y4 = c11991.D$1;
                x5 = c11991.D$0;
                $this$mouseClick5 = (InputTrack) c11991.L$0;
                ResultKt.throwOnFailure($result);
                jPress = $this$mouseClick5.getPacing().press();
                c11991.L$0 = $this$mouseClick5;
                c11991.D$0 = x5;
                c11991.D$1 = y4;
                c11991.label = 4;
                if ($this$mouseClick5.pause$core(jPress, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y5 = y4;
                x6 = x5;
                $this$mouseClick6 = $this$mouseClick5;
                c11991.L$0 = null;
                c11991.label = 5;
                if ($this$mouseClick6.mouse$core("mouseReleased", x6, y5, "left", 0, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                double y7 = c11991.D$1;
                double x8 = c11991.D$0;
                InputTrack $this$mouseClick8 = (InputTrack) c11991.L$0;
                ResultKt.throwOnFailure($result);
                y5 = y7;
                x6 = x8;
                $this$mouseClick6 = $this$mouseClick8;
                c11991.L$0 = null;
                c11991.label = 5;
                if ($this$mouseClick6.mouse$core("mouseReleased", x6, y5, "left", 0, 1, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final Object mouseMove(InputTrack $this$mouseMove, double x, double y, Continuation<? super Unit> continuation) {
        Object objApproach = approach($this$mouseMove, x, y, continuation);
        return objApproach == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objApproach : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:33:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0125 -> B:18:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object approach(com.mibot.core.cap.web.cdp.InputTrack r23, double r24, double r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.approach(com.mibot.core.cap.web.cdp.InputTrack, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:34:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0126  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0126 -> B:36:0x0131). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object mouseWheel(com.mibot.core.cap.web.cdp.InputTrack r19, double r20, double r22, double r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.mouseWheel(com.mibot.core.cap.web.cdp.InputTrack, double, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:33:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x012a -> B:35:0x0135). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object wheelInPlace(com.mibot.core.cap.web.cdp.InputTrack r19, double r20, double r22, double r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.wheelInPlace(com.mibot.core.cap.web.cdp.InputTrack, double, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$mouseDrag$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt$mouseDrag$2", f = "CdpInput.kt", i = {0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, l = {248, 251, 252, 253, 254, 257, 260, 262, 264, 266, 271, 271}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "n", "i", "$this$coroutineScope", "intercepted", "intercept", "n", "i", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "data", "intercept", "$this$coroutineScope", "intercepted", "data", "intercept"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C12002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fromX;
        final /* synthetic */ double $fromY;
        final /* synthetic */ long $stepDelayMs;
        final /* synthetic */ int $steps;
        final /* synthetic */ InputTrack $this_mouseDrag;
        final /* synthetic */ double $toX;
        final /* synthetic */ double $toY;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12002(InputTrack inputTrack, double d, double d2, int i, long j, double d3, double d4, Continuation<? super C12002> continuation) {
            super(2, continuation);
            this.$this_mouseDrag = inputTrack;
            this.$fromX = d;
            this.$fromY = d2;
            this.$steps = i;
            this.$stepDelayMs = j;
            this.$toX = d3;
            this.$toY = d4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12002 c12002 = new C12002(this.$this_mouseDrag, this.$fromX, this.$fromY, this.$steps, this.$stepDelayMs, this.$toX, this.$toY, continuation);
            c12002.L$0 = obj;
            return c12002;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C12002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Not initialized variable reg: 10, insn: 0x00df: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:36:0x00d9 */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:50:0x0140 */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x0141: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('intercept' boolean)]), block:B:50:0x0140 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x00da: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('intercept' boolean)]), block:B:36:0x00d9 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x0148: MOVE (r10 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r12 I:??[OBJECT, ARRAY] A[D('intercepted' kotlinx.coroutines.Deferred)]), block:B:50:0x0140 */
        /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e0: MOVE (r10 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r13 I:??[OBJECT, ARRAY] A[D('intercepted' kotlinx.coroutines.Deferred)]), block:B:36:0x00d9 */
        /* JADX WARN: Not initialized variable reg: 13, insn: 0x0142: MOVE (r11 I:??[OBJECT, ARRAY] A[D('intercept' boolean)]) = (r13 I:??[OBJECT, ARRAY] A[D('$this$coroutineScope' kotlinx.coroutines.CoroutineScope)]), block:B:50:0x0140 */
        /* JADX WARN: Not initialized variable reg: 14, insn: 0x00db: MOVE (r11 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('$this$coroutineScope' kotlinx.coroutines.CoroutineScope)]), block:B:36:0x00d9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x02cd -> B:110:0x02d0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: java.lang.Object
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 1306
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.C12002.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object mouseDrag(InputTrack $this$mouseDrag, double fromX, double fromY, double toX, double toY, int steps, long stepDelayMs, Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new C12002($this$mouseDrag, fromX, fromY, steps, stepDelayMs, toX, toY, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:28:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0114 -> B:20:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01f9 -> B:54:0x01ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object pressCombo(com.mibot.core.cap.web.cdp.InputTrack r23, com.mibot.core.uistate.KeyCombo r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.pressCombo(com.mibot.core.cap.web.cdp.InputTrack, com.mibot.core.uistate.KeyCombo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0125  */
    /* JADX WARN: Code duplicated, block: B:30:0x012d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0145  */
    /* JADX WARN: Code duplicated, block: B:37:0x014e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0161 -> B:26:0x011f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0165 -> B:42:0x0174). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x02b5 -> B:76:0x02c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object typeText(com.mibot.core.cap.web.cdp.InputTrack r22, java.lang.String r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instruction units count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.typeText(com.mibot.core.cap.web.cdp.InputTrack, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object insertText(InputTrack $this$insertText, String text, Continuation<? super Unit> continuation) throws Throwable {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "text", text);
        Unit unit = Unit.INSTANCE;
        Object objEffect$core = $this$insertText.effect$core("Input.insertText", builder$iv.build(), continuation);
        return objEffect$core == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEffect$core : Unit.INSTANCE;
    }

    private static final JsonObject callParams(String objectId, String fn, List<Integer> list, boolean byValue) {
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, "objectId", objectId);
        JsonElementBuildersKt.put(builder$iv, "functionDeclaration", fn);
        JsonElementBuildersKt.put(builder$iv, "returnByValue", Boolean.valueOf(byValue));
        if (!list.isEmpty()) {
            int $i$f$buildJsonArray = 0;
            JsonArrayBuilder builder$iv2 = new JsonArrayBuilder();
            List<Integer> $this$forEach$iv = list;
            for (Object element$iv : $this$forEach$iv) {
                int it = ((Number) element$iv).intValue();
                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
                JsonElementBuildersKt.put(builder$iv3, "value", Integer.valueOf(it));
                builder$iv2.add(builder$iv3.build());
                i = i;
                $i$f$buildJsonObject = $i$f$buildJsonObject2;
                $i$f$buildJsonArray = $i$f$buildJsonArray;
            }
            Unit unit = Unit.INSTANCE;
            builder$iv.put("arguments", builder$iv2.build());
        }
        return builder$iv.build();
    }

    private static final JsonObject callResult(JsonObject r) {
        JsonObject jsonObject;
        Object obj = r.get("exceptionDetails");
        JsonObject it = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (it != null) {
            throw new CdpEvaluationException(it);
        }
        JsonElement jsonElement = (JsonElement) r.get("result");
        return (jsonElement == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) ? new JsonObject(MapsKt.emptyMap()) : jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:283:0x064f A[Catch: all -> 0x06d4, TryCatch #26 {all -> 0x06d4, blocks: (B:281:0x0649, B:283:0x064f, B:287:0x065e, B:307:0x06dd), top: B:431:0x0649 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0659  */
    /* JADX WARN: Code duplicated, block: B:286:0x065c  */
    /* JADX WARN: Code duplicated, block: B:289:0x0680 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:290:0x0681  */
    /* JADX WARN: Code duplicated, block: B:294:0x06a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:295:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:298:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:431:0x0649 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0131: MOVE (r6 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('selectId' java.lang.String)]), block:B:54:0x0130 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0132: MOVE (r9 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY] A[D('$this$selectOptionAt' com.mibot.core.cap.web.cdp.InputTrack)]), block:B:54:0x0130 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x05f8: MOVE (r4 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:269:0x05f5 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:295:0x06a7 -> B:423:0x06af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object selectOptionAt(com.mibot.core.cap.web.cdp.InputTrack r25, double r26, double r28, java.lang.String r30, kotlin.coroutines.Continuation<? super com.mibot.core.cap.web.cdp.SelectOutcome> r31) {
        /*
            Method dump skipped, instruction units count: 2276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpInputKt.selectOptionAt(com.mibot.core.cap.web.cdp.InputTrack, double, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object selectOptionAt$current(InputTrack $this_selectOptionAt, String selectId, int target, Continuation<? super Integer> continuation) {
        CdpInputKt$selectOptionAt$current$1 cdpInputKt$selectOptionAt$current$1;
        Object objQuery$core;
        Integer intOrNull;
        if (continuation instanceof CdpInputKt$selectOptionAt$current$1) {
            cdpInputKt$selectOptionAt$current$1 = (CdpInputKt$selectOptionAt$current$1) continuation;
            if ((cdpInputKt$selectOptionAt$current$1.label & Integer.MIN_VALUE) != 0) {
                cdpInputKt$selectOptionAt$current$1.label -= Integer.MIN_VALUE;
            } else {
                cdpInputKt$selectOptionAt$current$1 = new CdpInputKt$selectOptionAt$current$1(continuation);
            }
        } else {
            cdpInputKt$selectOptionAt$current$1 = new CdpInputKt$selectOptionAt$current$1(continuation);
        }
        Object $result = cdpInputKt$selectOptionAt$current$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (cdpInputKt$selectOptionAt$current$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                JsonObject jsonObjectCallParams = callParams(selectId, SELECT_INDEX, CollectionsKt.listOf(Boxing.boxInt(target)), true);
                cdpInputKt$selectOptionAt$current$1.label = 1;
                objQuery$core = $this_selectOptionAt.query$core("Runtime.callFunctionOn", jsonObjectCallParams, cdpInputKt$selectOptionAt$current$1);
                if (objQuery$core == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objQuery$core = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = callResult((JsonObject) objQuery$core).get((Object) "value");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return Boxing.boxInt((jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? -1 : intOrNull.intValue());
    }
}
