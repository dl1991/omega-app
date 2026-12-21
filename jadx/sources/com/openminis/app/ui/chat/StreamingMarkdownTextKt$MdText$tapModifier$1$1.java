package com.openminis.app.ui.chat;

import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class StreamingMarkdownTextKt$MdText$tapModifier$1$1 implements PointerInputEventHandler {
    final /* synthetic */ UsageTapBandRegistry $bandRegistry;
    final /* synthetic */ UsageTapBandRow $bandRow;
    final /* synthetic */ Function1<String, Unit> $blankTapHandler;
    final /* synthetic */ String $blankTapMessageId;
    final /* synthetic */ ClipboardManager $clipboardManager;
    final /* synthetic */ Context $context;
    final /* synthetic */ HapticFeedback $haptics;
    final /* synthetic */ LayoutCoordinates[] $layoutCoordinatesHolder;
    final /* synthetic */ TextLayoutResult[] $layoutResultHolder;
    final /* synthetic */ SelectionController $selectionController;
    final /* synthetic */ AnnotatedString $text;
    final /* synthetic */ State<TextToolbar> $textToolbar$delegate;
    final /* synthetic */ Function1<String, Unit> $urlClickHandler;
    final /* synthetic */ boolean $wantsBlankTap;

    /* JADX WARN: Multi-variable type inference failed */
    StreamingMarkdownTextKt$MdText$tapModifier$1$1(SelectionController selectionController, State<? extends TextToolbar> state, TextLayoutResult[] textLayoutResultArr, AnnotatedString annotatedString, UsageTapBandRegistry usageTapBandRegistry, UsageTapBandRow usageTapBandRow, LayoutCoordinates[] layoutCoordinatesArr, boolean z, String str, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, ClipboardManager clipboardManager, HapticFeedback hapticFeedback, Context context) {
        this.$selectionController = selectionController;
        this.$textToolbar$delegate = state;
        this.$layoutResultHolder = textLayoutResultArr;
        this.$text = annotatedString;
        this.$bandRegistry = usageTapBandRegistry;
        this.$bandRow = usageTapBandRow;
        this.$layoutCoordinatesHolder = layoutCoordinatesArr;
        this.$wantsBlankTap = z;
        this.$blankTapMessageId = str;
        this.$blankTapHandler = function1;
        this.$urlClickHandler = function2;
        this.$clipboardManager = clipboardManager;
        this.$haptics = hapticFeedback;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$selecting(SelectionController selectionController, State<? extends TextToolbar> state) {
        MutableState<TextSelection> selection;
        return ((selectionController == null || (selection = selectionController.getSelection()) == null) ? null : (TextSelection) selection.getValue()) != null || StreamingMarkdownTextKt.MdText_Pe0auvc$lambda$41(state).getStatus() == TextToolbarStatus.Shown;
    }

    public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Ref.LongRef pressStartMs = new Ref.LongRef();
        final Ref.BooleanRef selectingAtPress = new Ref.BooleanRef();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(pressStartMs, selectingAtPress, this.$selectionController, this.$textToolbar$delegate, null);
        final TextLayoutResult[] textLayoutResultArr = this.$layoutResultHolder;
        final AnnotatedString annotatedString = this.$text;
        final UsageTapBandRegistry usageTapBandRegistry = this.$bandRegistry;
        final UsageTapBandRow usageTapBandRow = this.$bandRow;
        final LayoutCoordinates[] layoutCoordinatesArr = this.$layoutCoordinatesHolder;
        final boolean z = this.$wantsBlankTap;
        final String str = this.$blankTapMessageId;
        final Function1<String, Unit> function1 = this.$blankTapHandler;
        final Function1<String, Unit> function2 = this.$urlClickHandler;
        final ClipboardManager clipboardManager = this.$clipboardManager;
        final HapticFeedback hapticFeedback = this.$haptics;
        final Context context = this.$context;
        final SelectionController selectionController = this.$selectionController;
        final State<TextToolbar> state = this.$textToolbar$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$pointerInput, (Function1) null, (Function1) null, anonymousClass1, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MdText$tapModifier$1$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return StreamingMarkdownTextKt$MdText$tapModifier$1$1.invoke$lambda$2(textLayoutResultArr, annotatedString, usageTapBandRegistry, usageTapBandRow, layoutCoordinatesArr, $this$pointerInput, selectingAtPress, pressStartMs, z, str, function1, function2, clipboardManager, hapticFeedback, context, selectionController, state, (Offset) obj);
            }
        }, continuation, 3, (Object) null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MdText$tapModifier$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MdText$tapModifier$1$1$1", f = "StreamingMarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.LongRef $pressStartMs;
        final /* synthetic */ Ref.BooleanRef $selectingAtPress;
        final /* synthetic */ SelectionController $selectionController;
        final /* synthetic */ State<TextToolbar> $textToolbar$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.LongRef longRef, Ref.BooleanRef booleanRef, SelectionController selectionController, State<? extends TextToolbar> state, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$pressStartMs = longRef;
            this.$selectingAtPress = booleanRef;
            this.$selectionController = selectionController;
            this.$textToolbar$delegate = state;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m737invoked4ec7I((PressGestureScope) obj, ((Offset) obj2).unbox-impl(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m737invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(this.$pressStartMs, this.$selectingAtPress, this.$selectionController, this.$textToolbar$delegate, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$pressStartMs.element = SystemClock.uptimeMillis();
                    this.$selectingAtPress.element = StreamingMarkdownTextKt$MdText$tapModifier$1$1.invoke$selecting(this.$selectionController, this.$textToolbar$delegate);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(TextLayoutResult[] $layoutResultHolder, AnnotatedString $text, UsageTapBandRegistry $bandRegistry, UsageTapBandRow $bandRow, LayoutCoordinates[] $layoutCoordinatesHolder, PointerInputScope $this_pointerInput, Ref.BooleanRef $selectingAtPress, Ref.LongRef $pressStartMs, boolean $wantsBlankTap, String $blankTapMessageId, Function1 $blankTapHandler, Function1 $urlClickHandler, ClipboardManager $clipboardManager, HapticFeedback $haptics, Context $context, SelectionController $selectionController, State $textToolbar$delegate, Offset pos) {
        Object element$iv;
        AnnotatedString.Range hit;
        Pair it;
        TextLayoutResult result = $layoutResultHolder[0];
        if (result == null) {
            return Unit.INSTANCE;
        }
        List<Pair<AnnotatedString.Range<String>, Rect>> listTapTargetSpans = StreamingMarkdownTextKt.tapTargetSpans($text, result);
        BlankTapGeometry.Band.Anywhere band = $bandRegistry == null ? BlankTapGeometry.Band.Anywhere.INSTANCE : $bandRegistry.bandFor($bandRow, $layoutCoordinatesHolder[0], result);
        BlankTapGeometry blankTapGeometry = BlankTapGeometry.INSTANCE;
        long j = pos.unbox-impl();
        List<Rect> listLineInkBoxes = StreamingMarkdownTextKt.lineInkBoxes(result);
        List<Pair<AnnotatedString.Range<String>, Rect>> $this$map$iv = listTapTargetSpans;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it2 = (Pair) item$iv$iv;
            destination$iv$iv.add((Rect) it2.getSecond());
            $this$map$iv = $this$map$iv;
        }
        BlankTapGeometry.Kind kind = blankTapGeometry.m91decide7362WCg(j, listLineInkBoxes, (List) destination$iv$iv, $this_pointerInput.getDensity(), $selectingAtPress.element || invoke$selecting($selectionController, $textToolbar$delegate), SystemClock.uptimeMillis() - $pressStartMs.element >= $this_pointerInput.getViewConfiguration().getLongPressTimeoutMillis(), band);
        AppLogger appLogger = AppLogger.INSTANCE;
        long arg0$iv = pos.unbox-impl();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        int iIntBitsToFloat = (int) Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = pos.unbox-impl();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        appLogger.info("BlankTap", "[BlankTap] kind=" + kind + " pos=" + iIntBitsToFloat + "," + ((int) Float.intBitsToFloat(bits$iv$iv$iv2)) + " lines=" + result.getLineCount() + " spans=" + listTapTargetSpans.size() + " selAtPress=" + $selectingAtPress.element + " sel=" + invoke$selecting($selectionController, $textToolbar$delegate) + " held=" + (SystemClock.uptimeMillis() - $pressStartMs.element) + "ms handler=" + $wantsBlankTap + " msg=" + ($blankTapMessageId != null ? StringsKt.take($blankTapMessageId, 8) : null) + " band=" + band);
        if (kind == BlankTapGeometry.Kind.BLANK) {
            if ($wantsBlankTap && $blankTapHandler != null) {
                Intrinsics.checkNotNull($blankTapMessageId);
                $blankTapHandler.invoke($blankTapMessageId);
            }
            return Unit.INSTANCE;
        }
        if (kind != BlankTapGeometry.Kind.TEXT) {
            return Unit.INSTANCE;
        }
        List<Pair<AnnotatedString.Range<String>, Rect>> $this$firstOrNull$iv = listTapTargetSpans;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            it = (Pair) element$iv;
        } while (!((Rect) it.getSecond()).contains-k-4lQ0M(pos.unbox-impl()));
        Pair pair = (Pair) element$iv;
        if (pair == null || (hit = (AnnotatedString.Range) pair.getFirst()) == null) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(hit.getTag(), "url")) {
            if ($urlClickHandler != null) {
                $urlClickHandler.invoke(hit.getItem());
            }
            return Unit.INSTANCE;
        }
        String snippet = $text.getText().substring(hit.getStart(), hit.getEnd());
        Intrinsics.checkNotNullExpressionValue(snippet, "substring(...)");
        if (snippet.length() > 0) {
            $clipboardManager.setText(new AnnotatedString(snippet, (List) null, 2, (DefaultConstructorMarker) null));
            $haptics.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getLongPress-5zf0vsI());
            String preview = snippet.length() > 40 ? StringsKt.take(snippet, 37) + ToolTextTail.ELLIPSIS : snippet;
            Toast.makeText($context, $context.getString(R.string.selection_copied_toast, preview), 0).show();
        }
        return Unit.INSTANCE;
    }
}
