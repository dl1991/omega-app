package com.mibot.cap.web;

import android.R;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.InputConnection;
import android.webkit.WebView;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: WebInput.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ8\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010!J\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002J6\u0010*\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\r2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u00020\u00192\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001901H\u0082@¢\u0006\u0002\u00103R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u00065"}, d2 = {"Lcom/mibot/cap/web/WebInput;", "", "tab", "Lcom/mibot/cap/web/WebTab;", "<init>", "(Lcom/mibot/cap/web/WebTab;)V", "view", "Landroid/webkit/WebView;", "getView", "()Landroid/webkit/WebView;", "tap", "", "xPx", "", "yPx", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commitText", "", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectAllAndDelete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectAllAndCommitEmpty", "meta", "keyEvent", "Landroid/view/KeyEvent;", "down", MainScreenWatch.KEY_AT, "action", "code", "touch", "x", "", "y", "(JJIFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withConnection", "block", "Lkotlin/Function1;", "Landroid/view/inputmethod/InputConnection;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebInput {

    @Deprecated
    public static final long MOVE_INTERVAL_MS = 16;

    @Deprecated
    public static final long TAP_HOLD_MS = 50;
    private final WebTab tab;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$selectAllAndDelete$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput", f = "WebInput.kt", i = {0}, l = {52, 53}, m = "selectAllAndDelete", n = {"this"}, s = {"L$0"})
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
            return WebInput.this.selectAllAndDelete(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput", f = "WebInput.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {36, MotionEventCompat.AXIS_GENERIC_7, 40, MotionEventCompat.AXIS_GENERIC_11}, m = "swipe", n = {"this", "x1", "y1", "x2", "y2", "durationMs", "steps", "down", "this", "x1", "y1", "x2", "y2", "durationMs", "steps", "down", "i", "this", "x1", "y1", "x2", "y2", "durationMs", "steps", "down", "i"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "L$0", "I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "I$5", "L$0", "I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "I$5"})
    static final class C10161 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10161(Continuation<? super C10161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$tap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput", f = "WebInput.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {MotionEventCompat.AXIS_RELATIVE_Y, 29, 30}, m = "tap", n = {"this", "xPx", "yPx", "down", "this", "xPx", "yPx", "down"}, s = {"L$0", "I$0", "I$1", "J$0", "L$0", "I$0", "I$1", "J$0"})
    static final class C10171 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10171(Continuation<? super C10171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.tap(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$withConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput", f = "WebInput.kt", i = {0, 0, 2, 2, 2, 2}, l = {88, 93, 103}, m = "withConnection", n = {"this", "block", "this", "block", "ic", "handler"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C10181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10181(Continuation<? super C10181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.withConnection(null, this);
        }
    }

    public WebInput(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView getView() {
        return this.tab.getView();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object tap(int xPx, int yPx, Continuation<? super Unit> continuation) {
        C10171 c10171;
        WebInput webInput;
        int yPx2;
        int xPx2;
        long down;
        long down2;
        int yPx3;
        int xPx3;
        WebInput webInput2;
        if (continuation instanceof C10171) {
            c10171 = (C10171) continuation;
            if ((c10171.label & Integer.MIN_VALUE) != 0) {
                c10171.label -= Integer.MIN_VALUE;
            } else {
                c10171 = new C10171(continuation);
            }
        } else {
            c10171 = new C10171(continuation);
        }
        Object $result = c10171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c10171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long down3 = SystemClock.uptimeMillis();
                c10171.L$0 = this;
                c10171.I$0 = xPx;
                c10171.I$1 = yPx;
                c10171.J$0 = down3;
                c10171.label = 1;
                if (touch(down3, down3, 0, xPx, yPx, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webInput = this;
                yPx2 = yPx;
                xPx2 = xPx;
                down = down3;
                c10171.L$0 = webInput;
                c10171.I$0 = xPx2;
                c10171.I$1 = yPx2;
                c10171.J$0 = down;
                c10171.label = 2;
                if (DelayKt.delay(50L, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                down2 = down;
                yPx3 = yPx2;
                xPx3 = xPx2;
                webInput2 = webInput;
                c10171.L$0 = null;
                c10171.label = 3;
                if (webInput2.touch(down2, SystemClock.uptimeMillis(), 1, xPx3, yPx3, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                down = c10171.J$0;
                yPx2 = c10171.I$1;
                xPx2 = c10171.I$0;
                webInput = (WebInput) c10171.L$0;
                ResultKt.throwOnFailure($result);
                c10171.L$0 = webInput;
                c10171.I$0 = xPx2;
                c10171.I$1 = yPx2;
                c10171.J$0 = down;
                c10171.label = 2;
                if (DelayKt.delay(50L, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                down2 = down;
                yPx3 = yPx2;
                xPx3 = xPx2;
                webInput2 = webInput;
                c10171.L$0 = null;
                c10171.label = 3;
                if (webInput2.touch(down2, SystemClock.uptimeMillis(), 1, xPx3, yPx3, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                long down4 = c10171.J$0;
                int yPx4 = c10171.I$1;
                int xPx4 = c10171.I$0;
                WebInput webInput3 = (WebInput) c10171.L$0;
                ResultKt.throwOnFailure($result);
                down2 = down4;
                yPx3 = yPx4;
                xPx3 = xPx4;
                webInput2 = webInput3;
                c10171.L$0 = null;
                c10171.label = 3;
                if (webInput2.touch(down2, SystemClock.uptimeMillis(), 1, xPx3, yPx3, c10171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x012b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0195  */
    /* JADX WARN: Code duplicated, block: B:32:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0195 -> B:31:0x01a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object swipe(int r34, int r35, int r36, int r37, long r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.WebInput.swipe(int, int, int, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean commitText$lambda$0(String $text, InputConnection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.commitText($text, 1);
    }

    public final Object commitText(final String text, Continuation<? super Boolean> continuation) {
        return withConnection(new Function1() { // from class: com.mibot.cap.web.WebInput$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebInput.commitText$lambda$0(text, (InputConnection) obj));
            }
        }, continuation);
    }

    public final Object key(int keyCode, Continuation<? super Unit> continuation) {
        Object objKey = key(keyCode, 0, continuation);
        return objKey == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objKey : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object selectAllAndDelete(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        WebInput webInput;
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
                webInput = this;
                anonymousClass1.L$0 = webInput;
                anonymousClass1.label = 1;
                if (webInput.key(29, 12288, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                if (webInput.key(67, 0, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                webInput = (WebInput) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                if (webInput.key(67, 0, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object selectAllAndCommitEmpty(Continuation<? super Boolean> continuation) {
        return withConnection(new Function1() { // from class: com.mibot.cap.web.WebInput$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebInput.selectAllAndCommitEmpty$lambda$1((InputConnection) obj));
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectAllAndCommitEmpty$lambda$1(InputConnection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.performContextMenuAction(R.id.selectAll);
        return it.commitText("", 1);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$key$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput$key$3", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $down;
        final /* synthetic */ int $keyCode;
        final /* synthetic */ int $meta;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, int i, int i2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$down = j;
            this.$keyCode = i;
            this.$meta = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebInput.this.new AnonymousClass3(this.$down, this.$keyCode, this.$meta, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebInput.this.getView().dispatchKeyEvent(WebInput.this.keyEvent(this.$down, this.$down, 0, this.$keyCode, this.$meta));
                    return Boxing.boxBoolean(WebInput.this.getView().dispatchKeyEvent(WebInput.this.keyEvent(this.$down, SystemClock.uptimeMillis(), 1, this.$keyCode, this.$meta)));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object key(int keyCode, int meta, Continuation<? super Unit> continuation) {
        long down = SystemClock.uptimeMillis();
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(down, keyCode, meta, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyEvent keyEvent(long down, long at, int action, int code, int meta) {
        return new KeyEvent(down, at, action, code, 0, meta, -1, 0, 0, 257);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$touch$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput$touch$2", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ int $action;
        final /* synthetic */ long $at;
        final /* synthetic */ long $down;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        int label;
        final /* synthetic */ WebInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, long j2, int i, WebInput webInput, float f, float f2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$down = j;
            this.$at = j2;
            this.$action = i;
            this.this$0 = webInput;
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$down, this.$at, this.$action, this.this$0, this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MotionEvent.PointerProperties props = new MotionEvent.PointerProperties();
                    props.id = 0;
                    props.toolType = 1;
                    MotionEvent.PointerCoords coords = new MotionEvent.PointerCoords();
                    float f = this.$x;
                    float f2 = this.$y;
                    coords.x = f;
                    coords.y = f2;
                    coords.pressure = 1.0f;
                    coords.size = 1.0f;
                    MotionEvent e = MotionEvent.obtain(this.$down, this.$at, this.$action, 1, new MotionEvent.PointerProperties[]{props}, new MotionEvent.PointerCoords[]{coords}, 0, 0, 1.0f, 1.0f, 0, 0, InputDeviceCompat.SOURCE_TOUCHSCREEN, 0);
                    try {
                        return Boxing.boxBoolean(this.this$0.getView().dispatchTouchEvent(e));
                    } finally {
                        e.recycle();
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object touch(long down, long at, int action, float x, float y, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(down, at, action, this, x, y, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object withConnection(final Function1<? super InputConnection, Boolean> function1, Continuation<? super Boolean> continuation) {
        C10181 c10181;
        final WebInput webInput;
        Object objWithContext;
        if (continuation instanceof C10181) {
            c10181 = (C10181) continuation;
            if ((c10181.label & Integer.MIN_VALUE) != 0) {
                c10181.label -= Integer.MIN_VALUE;
            } else {
                c10181 = new C10181(continuation);
            }
        } else {
            c10181 = new C10181(continuation);
        }
        Object $result = c10181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c10181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                webInput = this;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                WebInput$withConnection$ic$1 webInput$withConnection$ic$1 = new WebInput$withConnection$ic$1(webInput, null);
                c10181.L$0 = webInput;
                c10181.L$1 = function1;
                c10181.label = 1;
                objWithContext = BuildersKt.withContext(main, webInput$withConnection$ic$1, c10181);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                function1 = (Function1) c10181.L$1;
                webInput = (WebInput) c10181.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final InputConnection ic = (InputConnection) objWithContext;
        if (ic == null) {
            return Boxing.boxBoolean(false);
        }
        Handler handler = ic.getHandler();
        if (handler == null || Intrinsics.areEqual(handler.getLooper(), Looper.getMainLooper())) {
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            C10192 c10192 = new C10192(function1, ic, null);
            c10181.L$0 = null;
            c10181.L$1 = null;
            c10181.label = 2;
            Object objWithContext2 = BuildersKt.withContext(main2, c10192, c10181);
            return objWithContext2 == coroutine_suspended ? coroutine_suspended : objWithContext2;
        }
        c10181.L$0 = webInput;
        c10181.L$1 = function1;
        c10181.L$2 = ic;
        c10181.L$3 = handler;
        c10181.label = 3;
        Continuation uCont$iv = c10181;
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl c = cancellable$iv;
        handler.post(new Runnable() { // from class: com.mibot.cap.web.WebInput$withConnection$3$1
            @Override // java.lang.Runnable
            public final void run() {
                Object objM13175constructorimpl;
                CancellableContinuation<Boolean> cancellableContinuation = c;
                WebInput webInput2 = webInput;
                Function1<InputConnection, Boolean> function2 = function1;
                InputConnection inputConnection = ic;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(function2.invoke(inputConnection).booleanValue()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = false;
                }
                Result.Companion companion3 = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m13175constructorimpl(objM13175constructorimpl));
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c10181);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebInput$withConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebInput$withConnection$2", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<InputConnection, Boolean> $block;
        final /* synthetic */ InputConnection $ic;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10192(Function1<? super InputConnection, Boolean> function1, InputConnection inputConnection, Continuation<? super C10192> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$ic = inputConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10192(this.$block, this.$ic, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C10192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return this.$block.invoke(this.$ic);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/web/WebInput$Companion;", "", "<init>", "()V", "TAP_HOLD_MS", "", "MOVE_INTERVAL_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
