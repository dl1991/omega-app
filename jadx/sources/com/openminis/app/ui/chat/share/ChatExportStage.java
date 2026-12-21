package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.google.common.primitives.Ints;
import com.openminis.app.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0013\b\u0001\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0016J1\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00160\u001e¢\u0006\u0002\b\u001fH\u0086@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0018J\u001e\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportStage;", "", "host", "Landroid/view/ViewGroup;", "ownerSource", "Landroid/view/View;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/compose/runtime/CompositionContext;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "density", "", "getDensity", "()F", "layer", "com/openminis/app/ui/chat/share/ChatExportStage$layer$1", "Lcom/openminis/app/ui/chat/share/ChatExportStage$layer$1;", "dispose", "", "layOut", "Lcom/openminis/app/ui/chat/share/ChatExportStage$Laid;", "widthPx", "", "minSettleMs", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(IJLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discard", "laid", "settle", "view", "minMs", "(Landroid/view/View;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Laid", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatExportStage {

    @Deprecated
    public static final long MAX_SETTLE_MS = 4000;

    @Deprecated
    public static final long SETTLE_STEP_MS = 50;
    private final ViewGroup host;
    private final ChatExportStage$layer$1 layer;
    private final CompositionContext parentContext;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportStage$layOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportStage", f = "ChatExportRenderer.kt", i = {0, 0}, l = {184}, m = "layOut", n = {"this", "view"}, s = {"L$0", "L$1"})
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
            return ChatExportStage.this.layOut(0, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatExportStage$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportStage", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0}, l = {206}, m = "settle", n = {"view", "minMs", "last", BuildConfig.UPDATE_CHANNEL, "waited"}, s = {"L$0", "J$0", "I$0", "I$1", "J$1"})
    static final class C18721 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18721(Continuation<? super C18721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatExportStage.this.settle(null, 0L, this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.openminis.app.ui.chat.share.ChatExportStage$layer$1] */
    public ChatExportStage(ViewGroup host, View ownerSource, CompositionContext parentContext) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ownerSource, "ownerSource");
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        this.host = host;
        this.parentContext = parentContext;
        final Context context = this.host.getContext();
        this.layer = new ViewGroup(context) { // from class: com.openminis.app.ui.chat.share.ChatExportStage$layer$1
            @Override // android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View child = getChildAt(i);
                    child.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, child.getLayoutParams().width), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(0, 0));
                }
                setMeasuredDimension(1, 1);
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View child = getChildAt(i);
                    child.layout(0, 0, child.getMeasuredWidth(), child.getMeasuredHeight());
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void dispatchDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent ev) {
                return false;
            }
        };
        ViewTreeLifecycleOwner.set(this.layer, ViewTreeLifecycleOwner.get(ownerSource));
        ViewTreeViewModelStoreOwner.set(this.layer, ViewTreeViewModelStoreOwner.get(ownerSource));
        ViewTreeSavedStateRegistryOwner.set(this.layer, ViewTreeSavedStateRegistryOwner.get(ownerSource));
        this.host.addView(this.layer, new ViewGroup.LayoutParams(1, 1));
    }

    public final Context getContext() {
        Context context = this.host.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final float getDensity() {
        return this.host.getResources().getDisplayMetrics().density;
    }

    public final void dispose() {
        removeAllViews();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.ui.chat.share.ChatExportStage$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatExportStage.dispose$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispose$lambda$0(ChatExportStage this$0) {
        ViewParent parent = this$0.layer.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this$0.layer);
        }
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportStage$Laid;", "", "view", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "getView", "()Landroidx/compose/ui/platform/ComposeView;", "widthPx", "", "getWidthPx", "()I", "heightPx", "getHeightPx", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Laid {
        public static final int $stable = ComposeView.$stable;
        private final ComposeView view;

        public Laid(ComposeView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
        }

        public final ComposeView getView() {
            return this.view;
        }

        public final int getWidthPx() {
            return this.view.getWidth();
        }

        public final int getHeightPx() {
            return this.view.getHeight();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.platform.ComposeView] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.openminis.app.ui.chat.share.ChatExportStage, com.openminis.app.ui.chat.share.ChatExportStage$Laid, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    public final Object layOut(int i, long j, Function2<? super Composer, ? super Integer, Unit> function2, Continuation<? super Laid> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatExportStage chatExportStage;
        ?? laid;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = anonymousClass2.label;
        try {
            switch (r5) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    chatExportStage = this;
                    Context context = chatExportStage.host.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                    composeView.setParentCompositionContext(chatExportStage.parentContext);
                    composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow.INSTANCE);
                    composeView.setContent(function2);
                    ComposeView composeView2 = composeView;
                    chatExportStage.layer.addView(composeView2, new ViewGroup.LayoutParams(i, -2));
                    anonymousClass2.L$0 = chatExportStage;
                    anonymousClass2.L$1 = composeView2;
                    anonymousClass2.label = 1;
                    Object obj2 = chatExportStage.settle(composeView2, j, anonymousClass2);
                    r5 = composeView2;
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ComposeView composeView3 = (ComposeView) anonymousClass2.L$1;
                    chatExportStage = (ChatExportStage) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    r5 = composeView3;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            laid = new Laid(r5);
            return laid;
        } catch (Throwable th) {
            laid.layer.removeView((View) r5);
            throw th;
        }
    }

    public final void discard(Laid laid) {
        Intrinsics.checkNotNullParameter(laid, "laid");
        removeView(laid.getView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:19:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object settle(android.view.View r19, long r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatExportStage.settle(android.view.View, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportStage$Companion;", "", "<init>", "()V", "SETTLE_STEP_MS", "", "MAX_SETTLE_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
