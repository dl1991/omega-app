package com.mibot.cap.phone.a11y;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import androidx.core.text.util.LocalePreferences;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.VisibleTextLine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: PhoneOcr.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/mibot/cap/phone/a11y/PhoneOcr;", "", "<init>", "()V", "TAG", "", LocalePreferences.CalendarType.CHINESE, "Lcom/google/mlkit/vision/text/TextRecognizer;", "getChinese", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "chinese$delegate", "Lkotlin/Lazy;", "latin", "getLatin", "latin$delegate", "read", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneOcr {
    private static final String TAG = "PhoneOcr";
    public static final PhoneOcr INSTANCE = new PhoneOcr();

    /* JADX INFO: renamed from: chinese$delegate, reason: from kotlin metadata */
    private static final Lazy chinese = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.PhoneOcr$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneOcr.chinese_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: latin$delegate, reason: from kotlin metadata */
    private static final Lazy latin = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.PhoneOcr$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneOcr.latin_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private PhoneOcr() {
    }

    private final TextRecognizer getChinese() {
        return (TextRecognizer) chinese.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextRecognizer chinese_delegate$lambda$0() {
        TextRecognizer client = TextRecognition.getClient(new ChineseTextRecognizerOptions.Builder().build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    private final TextRecognizer getLatin() {
        return (TextRecognizer) latin.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextRecognizer latin_delegate$lambda$1() {
        TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    public final Object read(final Bitmap bitmap, Continuation<? super List<VisibleTextLine>> continuation) throws Exception {
        try {
            List<TextRecognizer> recognizers = CollectionsKt.listOf((Object[]) new TextRecognizer[]{getChinese(), getLatin()});
            try {
                InputImage image = InputImage.fromBitmap(bitmap, 0);
                Intrinsics.checkNotNull(image);
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl continuation2 = cancellable$iv;
                final AtomicInteger remaining = new AtomicInteger(recognizers.size());
                final AtomicInteger succeeded = new AtomicInteger(0);
                final List lines = Collections.synchronizedList(new ArrayList());
                for (TextRecognizer recognizer : recognizers) {
                    try {
                        Task<Text> taskProcess = recognizer.process(image);
                        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
                        Intrinsics.checkNotNull(taskProcess.addOnCompleteListener(new OnCompleteListener() { // from class: com.mibot.cap.phone.a11y.PhoneOcr$read$2$1
                            @Override // com.google.android.gms.tasks.OnCompleteListener
                            public final void onComplete(Task<Text> done) {
                                Intrinsics.checkNotNullParameter(done, "done");
                                if (!done.isSuccessful()) {
                                    Log.w("PhoneOcr", "recognizer failed", done.getException());
                                }
                                PhoneOcr.read$lambda$5$finish(succeeded, remaining, lines, bitmap, continuation2, done.isSuccessful() ? done.getResult() : null);
                            }
                        }));
                    } catch (Exception e) {
                        Log.w(TAG, "recognizer failed", e);
                        read$lambda$5$finish(succeeded, remaining, lines, bitmap, continuation2, null);
                    }
                }
                Object result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            } catch (Exception e2) {
                bitmap.recycle();
                throw e2;
            }
        } catch (Exception e3) {
            bitmap.recycle();
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void read$lambda$5$finish(AtomicInteger succeeded, AtomicInteger remaining, List<VisibleTextLine> list, Bitmap $bitmap, CancellableContinuation<? super List<VisibleTextLine>> cancellableContinuation, Text result) {
        Iterable textBlocks;
        if (result != null) {
            succeeded.incrementAndGet();
        }
        if (result != null && (textBlocks = result.getTextBlocks()) != null) {
            Iterable $this$forEach$iv = textBlocks;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Text.TextBlock block = (Text.TextBlock) element$iv;
                Iterable $this$forEach$iv2 = block.getLines();
                Intrinsics.checkNotNullExpressionValue($this$forEach$iv2, "getLines(...)");
                for (Object element$iv2 : $this$forEach$iv2) {
                    Text.Line line = (Text.Line) element$iv2;
                    Rect box = line.getBoundingBox();
                    if (box != null) {
                        String text = line.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        String value = StringsKt.trim((CharSequence) text).toString();
                        if (value.length() > 0) {
                            Intrinsics.checkNotNull(list);
                            List<VisibleTextLine> list2 = list;
                            int i = box.left;
                            int $i$f$forEach2 = $bitmap.getWidth();
                            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(i, $i$f$forEach2)), Integer.valueOf(ScreenPortKt.normalize(box.top, $bitmap.getHeight())), Integer.valueOf(ScreenPortKt.normalize(box.right, $bitmap.getWidth())), Integer.valueOf(ScreenPortKt.normalize(box.bottom, $bitmap.getHeight()))});
                            Float fValueOf = Float.valueOf(line.getConfidence());
                            float it = fValueOf.floatValue();
                            if (!(it > 0.0f)) {
                                fValueOf = null;
                            }
                            list2.add(new VisibleTextLine(value, listListOf, fValueOf));
                        }
                    }
                    $this$forEach$iv = $this$forEach$iv;
                    $i$f$forEach = $i$f$forEach;
                }
            }
        }
        if (remaining.decrementAndGet() == 0) {
            Intrinsics.checkNotNull(list);
            List complete = CollectionsKt.toList(list);
            $bitmap.recycle();
            if (cancellableContinuation.isActive()) {
                if (succeeded.get() == 0) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(new IllegalStateException("text recognition failed"))));
                } else {
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(complete));
                }
            }
        }
    }
}
