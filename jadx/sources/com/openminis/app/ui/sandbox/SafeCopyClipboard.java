package com.openminis.app.ui.sandbox;

import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.Clipboard;
import com.openminis.app.logging.AppLogger;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FilePreviewScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\u00060\tj\u0002`\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/sandbox/SafeCopyClipboard;", "Landroidx/compose/ui/platform/Clipboard;", "base", "onRefused", "Lkotlin/Function0;", "", "<init>", "(Landroidx/compose/ui/platform/Clipboard;Lkotlin/jvm/functions/Function0;)V", "nativeClipboard", "Landroid/content/ClipboardManager;", "Landroidx/compose/ui/platform/NativeClipboard;", "getNativeClipboard", "()Landroid/content/ClipboardManager;", "getClipEntry", "Landroidx/compose/ui/platform/ClipEntry;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setClipEntry", "clipEntry", "(Landroidx/compose/ui/platform/ClipEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SafeCopyClipboard implements Clipboard {
    public static final int MAX_COPY_CHARS = 400000;
    private final Clipboard base;
    private final Function0<Unit> onRefused;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.SafeCopyClipboard$setClipEntry$1, reason: invalid class name */
    /* JADX INFO: compiled from: FilePreviewScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.SafeCopyClipboard", f = "FilePreviewScreen.kt", i = {0}, l = {1572}, m = "setClipEntry", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return SafeCopyClipboard.this.setClipEntry(null, this);
        }
    }

    public SafeCopyClipboard(Clipboard base, Function0<Unit> onRefused) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(onRefused, "onRefused");
        this.base = base;
        this.onRefused = onRefused;
    }

    @Override // androidx.compose.ui.platform.Clipboard
    public ClipboardManager getNativeClipboard() {
        return this.base.getNativeClipboard();
    }

    @Override // androidx.compose.ui.platform.Clipboard
    public Object getClipEntry(Continuation<? super ClipEntry> continuation) {
        return this.base.getClipEntry(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.platform.Clipboard
    public Object setClipEntry(ClipEntry clipEntry, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SafeCopyClipboard safeCopyClipboard;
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
                ClipData clip = clipEntry != null ? clipEntry.getClipData() : null;
                int i = 0;
                if (clip != null) {
                    Iterator<Integer> it = RangesKt.until(0, clip.getItemCount()).iterator();
                    int length = 0;
                    while (it.hasNext()) {
                        int it2 = ((IntIterator) it).nextInt();
                        CharSequence text = clip.getItemAt(it2).getText();
                        length += text != null ? text.length() : 0;
                    }
                    i = length;
                }
                int chars = i;
                if (chars > 400000) {
                    AppLogger.INSTANCE.info("FilePreview", "copy refused: " + chars + " chars is over the clipboard limit");
                    this.onRefused.invoke();
                    return Unit.INSTANCE;
                }
                try {
                    Clipboard clipboard = this.base;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 1;
                    if (clipboard.setClipEntry(clipEntry, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                } catch (RuntimeException e) {
                    e = e;
                    safeCopyClipboard = this;
                    AppLogger.INSTANCE.warning("FilePreview", "copy failed: " + e.getClass().getSimpleName());
                    safeCopyClipboard.onRefused.invoke();
                }
                break;
            case 1:
                safeCopyClipboard = (SafeCopyClipboard) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    break;
                } catch (RuntimeException e2) {
                    e = e2;
                    AppLogger.INSTANCE.warning("FilePreview", "copy failed: " + e.getClass().getSimpleName());
                    safeCopyClipboard.onRefused.invoke();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
